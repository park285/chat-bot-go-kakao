package vn;

import com.kakao.talk.bubble.universal.data.dto.UniversalContentDataDto;
import com.kakao.talk.bubble.universal.data.dto.UniversalElementDataDto;
import com.kakao.talk.bubble.universal.data.dto.UniversalLayoutDataDto;
import com.kakao.talk.bubble.universal.data.exception.InvalidUniversalDataException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.v;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import wn.UniversalElementData;
import wn.UniversalLayoutData;

/* JADX INFO: compiled from: UniversalElementDataMapper.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/kakao/talk/bubble/universal/data/dto/UniversalElementDataDto;", "Lwn/d;", "a", "(Lcom/kakao/talk/bubble/universal/data/dto/UniversalElementDataDto;)Lwn/d;", "app_realRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class b {
    public static final UniversalElementData a(UniversalElementDataDto universalElementDataDto) {
        UniversalLayoutData universalLayoutDataU;
        Intrinsics.j(universalElementDataDto, "<this>");
        String tid = universalElementDataDto.getTid();
        if (tid == null) {
            throw new InvalidUniversalDataException("TID field is required");
        }
        UniversalLayoutDataDto ld = universalElementDataDto.getLd();
        if (ld == null || (universalLayoutDataU = c.u(ld)) == null) {
            throw new InvalidUniversalDataException("L field is required");
        }
        Map<String, UniversalContentDataDto> mapA = universalElementDataDto.a();
        if (mapA == null) {
            throw new InvalidUniversalDataException("C field is required");
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(v.e(mapA.size()));
        Iterator<T> it = mapA.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            linkedHashMap.put(entry.getKey(), a.b((UniversalContentDataDto) entry.getValue()));
        }
        return new UniversalElementData(tid, universalLayoutDataU, linkedHashMap);
    }
}
