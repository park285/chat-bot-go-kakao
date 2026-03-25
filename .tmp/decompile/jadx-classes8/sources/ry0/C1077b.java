package ry0;

import iq.EnumC2825b;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;

/* JADX INFO: renamed from: Ur.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Base64.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0019\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0013\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\fJ+\u0010\u0010\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\rH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0012\u0010\u0007J\u0017\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0013\u0010\u0014J+\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\n2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\rH\u0007¢\u0006\u0004\b\u0016\u0010\u0017R\u001c\u0010\u001a\u001a\n \u0018*\u0004\u0018\u00010\u00040\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0019R\u0014\u0010\u001d\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001f\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u001e¨\u0006 "}, d2 = {"LUr/b;", "", "<init>", "()V", "", "s", "g", "(Ljava/lang/String;)Ljava/lang/String;", "", "byteArray", "", "e", "([B)[C", "", "iOff", "iLen", "f", "([BII)[C", "d", "a", "(Ljava/lang/String;)[B", "charArray", "b", "([CII)[B", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "systemLineSeparator", "c", "[C", "map1", "[B", "map2", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C1077b {
    public static final C1077b a = new C1077b();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final String systemLineSeparator = System.getProperty("line.separator");

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final char[] map1 = new char[64];

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public static final byte[] map2 = new byte[EnumC2825b.GCM_TAG_BITS_LENGTH];
    public static final int e;

    static {
        char c = 'A';
        int i = 0;
        while (Intrinsics.l(c, 90) <= 0) {
            map1[i] = c;
            c = (char) (c + 1);
            i++;
        }
        char c2 = 'a';
        while (Intrinsics.l(c2, 122) <= 0) {
            map1[i] = c2;
            c2 = (char) (c2 + 1);
            i++;
        }
        char c3 = '0';
        while (Intrinsics.l(c3, 57) <= 0) {
            map1[i] = c3;
            c3 = (char) (c3 + 1);
            i++;
        }
        char[] cArr = map1;
        cArr[i] = '+';
        cArr[i + 1] = '/';
        int length = map2.length;
        for (int i2 = 0; i2 < length; i2++) {
            map2[i2] = -1;
        }
        for (int i3 = 0; i3 < 64; i3++) {
            map2[map1[i3]] = (byte) i3;
        }
        e = 8;
    }

    @JvmStatic
    public static final byte[] a(String s) {
        Intrinsics.j(s, "s");
        C1077b c1077b = a;
        char[] charArray = s.toCharArray();
        Intrinsics.i(charArray, "toCharArray(...)");
        return c(c1077b, charArray, 0, 0, 6, null);
    }

    public static /* synthetic */ byte[] c(C1077b c1077b, char[] cArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = cArr.length;
        }
        return c1077b.b(cArr, i, i2);
    }

    @JvmStatic
    public static final String d(String s) {
        Intrinsics.j(s, "s");
        return new String(a(s), Charsets.b);
    }

    @JvmStatic
    public static final char[] e(byte[] byteArray) {
        Intrinsics.j(byteArray, "byteArray");
        return f(byteArray, 0, byteArray.length);
    }

    @JvmStatic
    public static final char[] f(byte[] byteArray, int iOff, int iLen) {
        int i;
        int i2;
        int i3;
        int i4;
        Intrinsics.j(byteArray, "byteArray");
        int i5 = ((iLen * 4) + 2) / 3;
        char[] cArr = new char[((iLen + 2) / 3) * 4];
        int i6 = iLen + iOff;
        int i7 = 0;
        while (iOff < i6) {
            int i8 = iOff + 1;
            byte b = byteArray[iOff];
            int i9 = b & 255;
            if (i8 < i6) {
                i = iOff + 2;
                i2 = byteArray[i8] & 255;
            } else {
                i = i8;
                i2 = 0;
            }
            if (i < i6) {
                i3 = i + 1;
                i4 = byteArray[i] & 255;
            } else {
                i3 = i;
                i4 = 0;
            }
            int i10 = ((b & 3) << 4) | (i2 >>> 4);
            int i11 = ((i2 & 15) << 2) | (i4 >>> 6);
            int i12 = i4 & 63;
            char[] cArr2 = map1;
            cArr[i7] = cArr2[i9 >>> 2];
            int i13 = i7 + 2;
            cArr[i7 + 1] = cArr2[i10];
            char c = '=';
            cArr[i13] = i13 < i5 ? cArr2[i11] : '=';
            int i14 = i7 + 3;
            if (i14 < i5) {
                c = cArr2[i12];
            }
            cArr[i14] = c;
            i7 += 4;
            iOff = i3;
        }
        return cArr;
    }

    @JvmStatic
    public static final String g(String s) {
        Intrinsics.j(s, "s");
        byte[] bytes = s.getBytes(Charsets.b);
        Intrinsics.i(bytes, "getBytes(...)");
        return new String(e(bytes));
    }

    @JvmOverloads
    public final byte[] b(char[] charArray, int iOff, int iLen) {
        char c;
        Intrinsics.j(charArray, "charArray");
        if (iLen % 4 != 0) {
            throw new IllegalArgumentException("Length of Base64 encoded input string is not a multiple of 4.");
        }
        while (iLen > 0 && charArray[(iOff + iLen) - 1] == '=') {
            iLen--;
        }
        int i = (iLen * 3) / 4;
        byte[] bArr = new byte[i];
        int i2 = iLen + iOff;
        int i3 = 0;
        while (iOff < i2) {
            char c2 = charArray[iOff];
            int i4 = iOff + 2;
            char c3 = charArray[iOff + 1];
            char c4 = 'A';
            if (i4 < i2) {
                iOff += 3;
                c = charArray[i4];
            } else {
                iOff = i4;
                c = 'A';
            }
            if (iOff < i2) {
                c4 = charArray[iOff];
                iOff++;
            }
            if (c2 > 127 || c3 > 127 || c > 127 || c4 > 127) {
                throw new IllegalArgumentException("Illegal character in Base64 encoded data.");
            }
            byte[] bArr2 = map2;
            byte b = bArr2[c2];
            byte b2 = bArr2[c3];
            byte b3 = bArr2[c];
            byte b4 = bArr2[c4];
            if (b < 0 || b2 < 0 || b3 < 0 || b4 < 0) {
                throw new IllegalArgumentException("Illegal character in Base64 encoded data.");
            }
            int i5 = (b << 2) | (b2 >>> 4);
            int i6 = ((b2 & 15) << 4) | (b3 >>> 2);
            int i7 = ((b3 & 3) << 6) | b4;
            int i8 = i3 + 1;
            bArr[i3] = (byte) i5;
            if (i8 < i) {
                i3 += 2;
                bArr[i8] = (byte) i6;
            } else {
                i3 = i8;
            }
            if (i3 < i) {
                bArr[i3] = (byte) i7;
                i3++;
            }
        }
        return bArr;
    }
}
