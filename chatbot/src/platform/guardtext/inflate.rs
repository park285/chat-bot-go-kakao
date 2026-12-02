const MAX_CODE_LEN: usize = 16;
const MAX_NUM_LIT: usize = 286;
const MAX_NUM_DIST: usize = 30;
const NUM_CODES: usize = 19;
const CHUNK_BITS: u32 = 9;
const NUM_CHUNKS: usize = 1 << CHUNK_BITS;
const COUNT_MASK: u32 = 15;
const VALUE_SHIFT: u32 = 4;
const END_BLOCK: usize = 256;
const CODE_ORDER: [usize; NUM_CODES] = [
    16, 17, 18, 0, 8, 7, 9, 6, 10, 5, 11, 4, 12, 3, 13, 2, 14, 1, 15,
];
const GZIP_HEADER_STRING_MAX: usize = 512;
const GZIP_FLAG_HEADER_CRC: u8 = 1 << 1;
const GZIP_FLAG_EXTRA: u8 = 1 << 2;
const GZIP_FLAG_NAME: u8 = 1 << 3;
const GZIP_FLAG_COMMENT: u8 = 1 << 4;
const ADLER_MODULUS: u32 = 65_521;
const CRC_TABLE: [u32; 256] = crc_table();

#[derive(Debug)]
struct Failure;

type Step<T = ()> = Result<T, Failure>;

pub(super) struct Inflated {
    pub content: Vec<u8>,
    pub complete: bool,
}

const fn crc_table() -> [u32; 256] {
    let mut table = [0u32; 256];
    let mut index = 0;
    while index < 256 {
        let mut value = index as u32;
        let mut bit = 0;
        while bit < 8 {
            value = if value & 1 == 1 {
                0xedb8_8320 ^ (value >> 1)
            } else {
                value >> 1
            };
            bit += 1;
        }
        table[index] = value;
        index += 1;
    }
    table
}

fn crc32_update(crc: u32, bytes: &[u8]) -> u32 {
    !bytes.iter().fold(!crc, |value, &byte| {
        CRC_TABLE[((value ^ u32::from(byte)) & 0xff) as usize] ^ (value >> 8)
    })
}

fn adler32(bytes: &[u8]) -> u32 {
    let (low, high) = bytes.iter().fold((1u32, 0u32), |(low, high), &byte| {
        let low = (low + u32::from(byte)) % ADLER_MODULUS;
        (low, (high + low) % ADLER_MODULUS)
    });
    high << 16 | low
}

struct Huffman {
    min: u32,
    chunks: Vec<u32>,
    links: Vec<Vec<u32>>,
    link_mask: u32,
}

struct CodeShape {
    min: usize,
    max: usize,
    next_code: [usize; MAX_CODE_LEN],
}

fn code_shape(lengths: &[usize]) -> Option<CodeShape> {
    let mut count = [0usize; MAX_CODE_LEN];
    let (mut min, mut max) = (0, 0);
    for &length in lengths.iter().filter(|&&length| length != 0) {
        if min == 0 || length < min {
            min = length;
        }
        max = max.max(length);
        count[length] += 1;
    }
    let mut next_code = [0usize; MAX_CODE_LEN];
    if max == 0 {
        return Some(CodeShape {
            min,
            max,
            next_code,
        });
    }
    let mut code = 0;
    for length in min..=max {
        code <<= 1;
        next_code[length] = code;
        code += count[length];
    }
    (code == 1 << max || (code == 1 && max == 1)).then_some(CodeShape {
        min,
        max,
        next_code,
    })
}

const fn reverse_bits(code: usize, length: usize) -> usize {
    ((code as u16).reverse_bits() >> (16 - length)) as usize
}

impl Huffman {
    fn new(lengths: &[usize]) -> Option<Self> {
        let mut shape = code_shape(lengths)?;
        let mut huffman = Self {
            min: shape.min as u32,
            chunks: vec![0; NUM_CHUNKS],
            links: Vec::new(),
            link_mask: 0,
        };
        if shape.max == 0 {
            return Some(huffman);
        }
        if shape.max > CHUNK_BITS as usize {
            huffman.allocate_links(&shape);
        }
        for (symbol, &length) in lengths
            .iter()
            .enumerate()
            .filter(|&(_, &length)| length != 0)
        {
            let code = shape.next_code[length];
            shape.next_code[length] += 1;
            huffman.place(symbol, length, reverse_bits(code, length));
        }
        Some(huffman)
    }

    fn allocate_links(&mut self, shape: &CodeShape) {
        let link_count = 1usize << (shape.max - CHUNK_BITS as usize);
        self.link_mask = (link_count - 1) as u32;
        let first = shape.next_code[CHUNK_BITS as usize + 1] >> 1;
        self.links = vec![vec![0; link_count]; NUM_CHUNKS - first];
        for index in first..NUM_CHUNKS {
            let reversed = reverse_bits(index, CHUNK_BITS as usize);
            let offset = (index - first) as u32;
            self.chunks[reversed] = offset << VALUE_SHIFT | (CHUNK_BITS + 1);
        }
    }

    fn place(&mut self, symbol: usize, length: usize, reversed: usize) {
        let chunk = (symbol as u32) << VALUE_SHIFT | length as u32;
        if length <= CHUNK_BITS as usize {
            for offset in (reversed..NUM_CHUNKS).step_by(1 << length) {
                self.chunks[offset] = chunk;
            }
            return;
        }
        let link = (self.chunks[reversed & (NUM_CHUNKS - 1)] >> VALUE_SHIFT) as usize;
        let table = &mut self.links[link];
        let table_len = table.len();
        for offset in
            ((reversed >> CHUNK_BITS)..table_len).step_by(1 << (length - CHUNK_BITS as usize))
        {
            table[offset] = chunk;
        }
    }
}

static FIXED: std::sync::LazyLock<Huffman> = std::sync::LazyLock::new(|| {
    let lengths: Vec<usize> = (0..288)
        .map(|symbol| match symbol {
            0..=143 | 280.. => 8,
            144..=255 => 9,
            _ => 7,
        })
        .collect();
    Huffman::new(&lengths).unwrap_or_else(|| panic!("fixed huffman table is complete"))
});

struct Reader<'a> {
    input: &'a [u8],
    position: usize,
    bits: u32,
    bit_count: u32,
}

impl Reader<'_> {
    fn byte(&mut self) -> Step<u8> {
        let byte = *self.input.get(self.position).ok_or(Failure)?;
        self.position += 1;
        Ok(byte)
    }

    fn take(&mut self, count: usize) -> Step<&[u8]> {
        let end = self
            .position
            .checked_add(count)
            .filter(|&end| end <= self.input.len());
        let Some(end) = end else {
            self.position = self.input.len();
            return Err(Failure);
        };
        let start = self.position;
        self.position = end;
        Ok(&self.input[start..end])
    }

    fn fill(&mut self, count: u32) -> Step {
        while self.bit_count < count {
            self.bits |= u32::from(self.byte()?) << self.bit_count;
            self.bit_count += 8;
        }
        Ok(())
    }

    fn bits(&mut self, count: u32) -> Step<u32> {
        self.fill(count)?;
        let value = self.bits & ((1 << count) - 1);
        self.bits >>= count;
        self.bit_count -= count;
        Ok(value)
    }

    fn symbol(&mut self, huffman: &Huffman) -> Step<usize> {
        let mut needed = huffman.min;
        loop {
            self.fill(needed)?;
            let mut chunk = huffman.chunks[(self.bits & (NUM_CHUNKS as u32 - 1)) as usize];
            needed = chunk & COUNT_MASK;
            if needed > CHUNK_BITS {
                let link = &huffman.links[(chunk >> VALUE_SHIFT) as usize];
                chunk = link[((self.bits >> CHUNK_BITS) & huffman.link_mask) as usize];
                needed = chunk & COUNT_MASK;
            }
            if needed > self.bit_count {
                continue;
            }
            if needed == 0 {
                return Err(Failure);
            }
            self.bits >>= needed;
            self.bit_count -= needed;
            return Ok((chunk >> VALUE_SHIFT) as usize);
        }
    }
}

struct Inflater<'a, 'o> {
    reader: Reader<'a>,
    output: &'o mut Vec<u8>,
    member_start: usize,
    limit: usize,
}

enum Flow {
    Continue,
    Stop,
}

impl Inflater<'_, '_> {
    const fn limited(&self) -> bool {
        self.output.len() >= self.limit
    }

    fn run(&mut self) -> Step<Flow> {
        loop {
            let header = self.reader.bits(3)?;
            let flow = match header >> 1 {
                0 => self.stored()?,
                1 => self.compressed(&FIXED, None)?,
                2 => {
                    let (literals, distances) = self.dynamic_tables()?;
                    self.compressed(&literals, Some(&distances))?
                }
                _ => return Err(Failure),
            };
            if matches!(flow, Flow::Stop) {
                return Ok(Flow::Stop);
            }
            if header & 1 == 1 {
                return Ok(Flow::Continue);
            }
        }
    }

    fn stored(&mut self) -> Step<Flow> {
        self.reader.bits = 0;
        self.reader.bit_count = 0;
        let header = self.reader.take(4)?;
        let length = usize::from(u16::from_le_bytes([header[0], header[1]]));
        let complement = u16::from_le_bytes([header[2], header[3]]);
        if complement != !(length as u16) {
            return Err(Failure);
        }
        let available = self.reader.input.len() - self.reader.position;
        let copied = length.min(available);
        let start = self.reader.position;
        self.output
            .extend_from_slice(&self.reader.input[start..start + copied]);
        self.reader.position += copied;
        if self.limited() {
            return Ok(Flow::Stop);
        }
        if copied < length {
            return Err(Failure);
        }
        Ok(Flow::Continue)
    }

    fn compressed(&mut self, literals: &Huffman, distances: Option<&Huffman>) -> Step<Flow> {
        loop {
            let symbol = self.reader.symbol(literals)?;
            match symbol {
                0..=255 => self.output.push(symbol as u8),
                END_BLOCK => return Ok(Flow::Continue),
                _ => {
                    let length = self.copy_length(symbol)?;
                    let distance = self.copy_distance(distances)?;
                    self.copy(distance, length)?;
                }
            }
            if self.limited() {
                return Ok(Flow::Stop);
            }
        }
    }

    fn copy_length(&mut self, symbol: usize) -> Step<usize> {
        let (base, extra) = match symbol {
            257..=264 => (symbol - 254, 0),
            265..=268 => (symbol * 2 - 519, 1),
            269..=272 => (symbol * 4 - 1057, 2),
            273..=276 => (symbol * 8 - 2149, 3),
            277..=280 => (symbol * 16 - 4365, 4),
            281..=284 => (symbol * 32 - 8861, 5),
            285 => (258, 0),
            _ => return Err(Failure),
        };
        Ok(base + self.reader.bits(extra)? as usize)
    }

    fn copy_distance(&mut self, distances: Option<&Huffman>) -> Step<usize> {
        let code = match distances {
            None => (((self.reader.bits(5)? << 3) as u8).reverse_bits()) as usize,
            Some(table) => self.reader.symbol(table)?,
        };
        match code {
            0..=3 => Ok(code + 1),
            4..=29 => {
                let extra_bits = ((code - 2) >> 1) as u32;
                let extra = ((code & 1) << extra_bits) | self.reader.bits(extra_bits)? as usize;
                Ok((1 << (extra_bits + 1)) + 1 + extra)
            }
            _ => Err(Failure),
        }
    }

    fn copy(&mut self, distance: usize, length: usize) -> Step {
        let written = self.output.len() - self.member_start;
        if distance > written {
            return Err(Failure);
        }
        let start = self.output.len() - distance;
        for offset in 0..length {
            let byte = self.output[start + offset];
            self.output.push(byte);
        }
        Ok(())
    }

    fn dynamic_tables(&mut self) -> Step<(Huffman, Huffman)> {
        self.reader.fill(14)?;
        let literal_count = self.reader.bits(5)? as usize + 257;
        if literal_count > MAX_NUM_LIT {
            return Err(Failure);
        }
        let distance_count = self.reader.bits(5)? as usize + 1;
        if distance_count > MAX_NUM_DIST {
            return Err(Failure);
        }
        let code_count = self.reader.bits(4)? as usize + 4;
        let mut code_lengths = [0usize; NUM_CODES];
        for &symbol in &CODE_ORDER[..code_count] {
            code_lengths[symbol] = self.reader.bits(3)? as usize;
        }
        let code_table = Huffman::new(&code_lengths).ok_or(Failure)?;
        let lengths = self.read_lengths(&code_table, literal_count + distance_count)?;
        let mut literals = Huffman::new(&lengths[..literal_count]).ok_or(Failure)?;
        let distances = Huffman::new(&lengths[literal_count..]).ok_or(Failure)?;
        literals.min = literals.min.max(lengths[END_BLOCK] as u32);
        Ok((literals, distances))
    }

    fn read_lengths(&mut self, code_table: &Huffman, total: usize) -> Step<Vec<usize>> {
        let mut lengths = Vec::with_capacity(total);
        while lengths.len() < total {
            let symbol = self.reader.symbol(code_table)?;
            let (repeat, extra_bits, value) = match symbol {
                0..=15 => {
                    lengths.push(symbol);
                    continue;
                }
                16 => (3, 2, *lengths.last().ok_or(Failure)?),
                17 => (3, 3, 0),
                _ => (11, 7, 0),
            };
            let repeat = repeat + self.reader.bits(extra_bits)? as usize;
            if lengths.len() + repeat > total {
                return Err(Failure);
            }
            lengths.resize(lengths.len() + repeat, value);
        }
        Ok(lengths)
    }
}

fn inflate_member(reader: &mut Reader<'_>, output: &mut Vec<u8>, limit: usize) -> Step<Flow> {
    let mut inflater = Inflater {
        reader: Reader {
            input: reader.input,
            position: reader.position,
            bits: 0,
            bit_count: 0,
        },
        member_start: output.len(),
        output,
        limit,
    };
    let flow = inflater.run();
    reader.position = inflater.reader.position;
    flow
}

fn zlib_header(reader: &mut Reader<'_>) -> Step {
    let header = reader.take(2)?;
    let (method, flags) = (header[0], header[1]);
    let check = u16::from_be_bytes([method, flags]);
    if method & 0x0f != 8 || method >> 4 > 7 || check % 31 != 0 {
        return Err(Failure);
    }
    if flags & 0x20 != 0 {
        let dictionary = reader.take(4)?;
        if u32::from_be_bytes([dictionary[0], dictionary[1], dictionary[2], dictionary[3]])
            != adler32(&[])
        {
            return Err(Failure);
        }
    }
    Ok(())
}

fn zlib_body(reader: &mut Reader<'_>, output: &mut Vec<u8>, limit: usize) -> Step {
    if matches!(inflate_member(reader, output, limit)?, Flow::Stop) {
        return Ok(());
    }
    let trailer = reader.take(4)?;
    let checksum = u32::from_be_bytes([trailer[0], trailer[1], trailer[2], trailer[3]]);
    if checksum != adler32(output) {
        return Err(Failure);
    }
    Ok(())
}

fn gzip_string(reader: &mut Reader<'_>, crc: &mut u32) -> Step {
    for index in 0..GZIP_HEADER_STRING_MAX {
        let byte = reader.byte()?;
        if byte == 0 {
            let start = reader.position - index - 1;
            *crc = crc32_update(*crc, &reader.input[start..reader.position]);
            return Ok(());
        }
    }
    Err(Failure)
}

fn gzip_header(reader: &mut Reader<'_>) -> Step {
    let fixed = reader.take(10)?;
    if fixed[..3] != [0x1f, 0x8b, 8] {
        return Err(Failure);
    }
    let flags = fixed[3];
    let mut crc = crc32_update(0, fixed);
    if flags & GZIP_FLAG_EXTRA != 0 {
        let size = reader.take(2)?;
        crc = crc32_update(crc, size);
        let length = usize::from(u16::from_le_bytes([size[0], size[1]]));
        crc = crc32_update(crc, reader.take(length)?);
    }
    if flags & GZIP_FLAG_NAME != 0 {
        gzip_string(reader, &mut crc)?;
    }
    if flags & GZIP_FLAG_COMMENT != 0 {
        gzip_string(reader, &mut crc)?;
    }
    if flags & GZIP_FLAG_HEADER_CRC != 0 {
        let digest = reader.take(2)?;
        if u16::from_le_bytes([digest[0], digest[1]]) != crc as u16 {
            return Err(Failure);
        }
    }
    Ok(())
}

fn gzip_body(reader: &mut Reader<'_>, output: &mut Vec<u8>, limit: usize) -> Step {
    loop {
        let member_start = output.len();
        if matches!(inflate_member(reader, output, limit)?, Flow::Stop) {
            return Ok(());
        }
        let trailer = reader.take(8)?;
        let digest = u32::from_le_bytes([trailer[0], trailer[1], trailer[2], trailer[3]]);
        let size = u32::from_le_bytes([trailer[4], trailer[5], trailer[6], trailer[7]]);
        let member = &output[member_start..];
        if digest != crc32_update(0, member) || size != member.len() as u32 {
            return Err(Failure);
        }
        if reader.position == reader.input.len() {
            return Ok(());
        }
        gzip_header(reader)?;
    }
}

type Body = fn(&mut Reader<'_>, &mut Vec<u8>, usize) -> Step;

pub(super) fn decompress(data: &[u8], limit: usize) -> Option<Inflated> {
    let mut reader = Reader {
        input: data,
        position: 0,
        bits: 0,
        bit_count: 0,
    };
    let body: Body = if zlib_header(&mut reader).is_ok() {
        zlib_body
    } else {
        reader.position = 0;
        gzip_header(&mut reader).ok()?;
        gzip_body
    };
    let mut content = Vec::new();
    let complete = body(&mut reader, &mut content, limit).is_ok();
    content.truncate(limit);
    Some(Inflated { content, complete })
}

#[cfg(test)]
mod tests;
