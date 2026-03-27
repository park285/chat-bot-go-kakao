package ar;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: renamed from: ar.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SecurityConfig.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0012\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\n\u001a\u0004\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u0012\u0010\u000fR\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010\r\u001a\u0004\b\u0011\u0010\u000fR\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\r\u001a\u0004\b\f\u0010\u000f¨\u0006\u0016"}, d2 = {"Lar/a;", "", "<init>", "()V", "", "str", "a", "(Ljava/lang/String;)Ljava/lang/String;", "message", "key", "f", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "b", "Ljava/lang/String;", "e", "()Ljava/lang/String;", "DEFAULT_PUSH_KEYGEN_ALGORITHM", "c", "d", "DEFAULT_KEYGEN_ALGORITHM", "DEFAULT_CIPHER_ALGORITHM", "AES", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C1602a {
    public static final C1602a a;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final String DEFAULT_PUSH_KEYGEN_ALGORITHM;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final String DEFAULT_KEYGEN_ALGORITHM;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public static final String DEFAULT_CIPHER_ALGORITHM;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public static final String AES;

    static {
        C1602a c1602a = new C1602a();
        a = c1602a;
        DEFAULT_PUSH_KEYGEN_ALGORITHM = c1602a.a("7e29243c283b6630272c6f25255a53576c2a3b2c6b384c28232c03212c");
        DEFAULT_KEYGEN_ALGORITHM = c1602a.a("7e29243c283b6630272c6f25255954596c2a3b2c6b384c28232c03212c");
        DEFAULT_CIPHER_ALGORITHM = c1602a.a("6f2e3244222d6d4c3f266d38543b000b4a0a010a");
        AES = c1602a.a("6f2e32");
    }

    public final String a(String str) {
        Object objB;
        try {
            Result.Companion companion = Result.D;
            objB = Result.b(f(new String(n50.b.f(str), Charsets.b), ".kakao.com"));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.D;
            objB = Result.b(ResultKt.a(th));
        }
        Result.e(objB);
        if (Result.g(objB)) {
            objB = null;
        }
        return (String) objB;
    }

    public final String b() {
        return AES;
    }

    public final String c() {
        return DEFAULT_CIPHER_ALGORITHM;
    }

    public final String d() {
        return DEFAULT_KEYGEN_ALGORITHM;
    }

    public final String e() {
        return DEFAULT_PUSH_KEYGEN_ALGORITHM;
    }

    public final String f(String message, String key) {
        try {
            char[] charArray = key.toCharArray();
            Intrinsics.i(charArray, "toCharArray(...)");
            char[] charArray2 = message.toCharArray();
            Intrinsics.i(charArray2, "toCharArray(...)");
            int length = charArray2.length;
            int length2 = charArray.length;
            char[] cArr = new char[length];
            for (int i = 0; i < length; i++) {
                cArr[i] = (char) (charArray2[i] ^ charArray[i % length2]);
            }
            return new String(cArr);
        } catch (Exception unused) {
            return null;
        }
    }
}
