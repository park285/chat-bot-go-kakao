package pA;

import iq.EnumC2825b;
import java.security.GeneralSecurityException;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: CookieContentEncryptor.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public class a {
    public static final byte[] c = {36, -22, 33, 40, 16, 3, 11, 14, 22, 18, -22, 27, 52, 37, 31, -37};
    public static final byte[] d = {70, 111, 114, 101, 118, 101, 114, 107, 97, 75, 65, 48, 84, 97, 49, 75};
    public static final char[] e = {'K', 'a', 'K', 'A', 'O', 't', 'a', 'l', 'k', 'F', 'o', 'r', 'e', 'v', 'e', 'r'};
    public Cipher a;
    public Cipher b;

    /* JADX INFO: renamed from: pA.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CookieContentEncryptor.java */
    public static class C0457a {
        public static char[] a = new char[64];
        public static byte[] b;

        static {
            char c = 'A';
            int i = 0;
            while (c <= 'Z') {
                a[i] = c;
                c = (char) (c + 1);
                i++;
            }
            char c2 = 'a';
            while (c2 <= 'z') {
                a[i] = c2;
                c2 = (char) (c2 + 1);
                i++;
            }
            char c3 = '0';
            while (c3 <= '9') {
                a[i] = c3;
                c3 = (char) (c3 + 1);
                i++;
            }
            char[] cArr = a;
            cArr[i] = '+';
            cArr[i + 1] = '/';
            b = new byte[EnumC2825b.GCM_TAG_BITS_LENGTH];
            int i2 = 0;
            while (true) {
                byte[] bArr = b;
                if (i2 >= bArr.length) {
                    break;
                }
                bArr[i2] = -1;
                i2++;
            }
            for (int i3 = 0; i3 < 64; i3++) {
                b[a[i3]] = (byte) i3;
            }
        }

        public static char[] a(byte[] bArr) {
            return b(bArr, 0, bArr.length);
        }

        public static char[] b(byte[] bArr, int i, int i2) {
            int i3;
            int i4;
            int i5;
            int i6;
            int i7 = ((i2 * 4) + 2) / 3;
            char[] cArr = new char[((i2 + 2) / 3) * 4];
            int i8 = i2 + i;
            int i9 = 0;
            while (i < i8) {
                int i10 = i + 1;
                byte b2 = bArr[i];
                int i11 = b2 & 255;
                if (i10 < i8) {
                    i3 = i + 2;
                    i4 = bArr[i10] & 255;
                } else {
                    i3 = i10;
                    i4 = 0;
                }
                if (i3 < i8) {
                    i5 = i3 + 1;
                    i6 = bArr[i3] & 255;
                } else {
                    i5 = i3;
                    i6 = 0;
                }
                int i12 = ((b2 & 3) << 4) | (i4 >>> 4);
                int i13 = ((i4 & 15) << 2) | (i6 >>> 6);
                int i14 = i6 & 63;
                char[] cArr2 = a;
                cArr[i9] = cArr2[i11 >>> 2];
                int i15 = i9 + 2;
                cArr[i9 + 1] = cArr2[i12];
                char c = '=';
                cArr[i15] = i15 < i7 ? cArr2[i13] : '=';
                int i16 = i9 + 3;
                if (i16 < i7) {
                    c = cArr2[i14];
                }
                cArr[i16] = c;
                i9 += 4;
                i = i5;
            }
            return cArr;
        }
    }

    public a() {
        this("PBEWITHSHAAND256BITAES-CBC-BC", "AES/CBC/PKCS5Padding", c);
    }

    public String a(String str) {
        if (str == null) {
            return null;
        }
        try {
            return new String(C0457a.a(this.a.doFinal(str.getBytes("UTF-8"))));
        } catch (Exception e2) {
            throw new RuntimeException(e2);
        }
    }

    public a(String str, String str2, byte[] bArr) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(SecretKeyFactory.getInstance(str).generateSecret(new PBEKeySpec(e, bArr, 2, 256)).getEncoded(), "AES");
            Cipher cipher = Cipher.getInstance(str2);
            this.a = cipher;
            byte[] bArr2 = d;
            cipher.init(1, secretKeySpec, new IvParameterSpec(bArr2));
            Cipher cipher2 = Cipher.getInstance(str2);
            this.b = cipher2;
            cipher2.init(2, secretKeySpec, new IvParameterSpec(bArr2));
        } catch (GeneralSecurityException e2) {
            throw new RuntimeException(e2);
        }
    }
}
