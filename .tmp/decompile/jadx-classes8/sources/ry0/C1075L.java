package ry0;

import java.nio.charset.Charset;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: renamed from: Ur.L, reason: case insensitive filesystem */
/* JADX INFO: compiled from: XorEncryptor.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"LUr/L;", "", "<init>", "()V", "", "encrypted", "salt", "a", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "", "key", "b", "([B[B)[B", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C1075L {
    public static final C1075L a = new C1075L();

    @JvmStatic
    public static final String a(String encrypted, String salt) {
        Intrinsics.j(encrypted, "encrypted");
        Intrinsics.j(salt, "salt");
        C1075L c1075l = a;
        byte[] bArrA = C1077b.a(encrypted);
        Charset charset = Charsets.b;
        byte[] bytes = salt.getBytes(charset);
        Intrinsics.i(bytes, "getBytes(...)");
        return new String(c1075l.b(bArrA, bytes), charset);
    }

    public final byte[] b(byte[] a2, byte[] key) {
        byte[] bArr = new byte[a2.length];
        int length = a2.length;
        for (int i = 0; i < length; i++) {
            bArr[i] = (byte) (a2[i] ^ key[i % key.length]);
        }
        return bArr;
    }
}
