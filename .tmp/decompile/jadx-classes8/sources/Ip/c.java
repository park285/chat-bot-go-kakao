package Ip;

import kotlin.Metadata;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: StringKeySetObfuscator.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\b\n\u0002\u0010\u0019\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u000e\u001a\u0004\u0018\u00010\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u00042\u0006\u0010\r\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0013¨\u0006\u0015"}, d2 = {"LIp/c;", "", "<init>", "()V", "", "s", "b", "(Ljava/lang/String;)Ljava/lang/String;", "hex", "", "a", "(Ljava/lang/String;)[B", "message", "key", "c", "(Ljava/lang/String;[B)Ljava/lang/String;", "[B", "KEY", "", "[C", "hexChars", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class c {
    public static final c a = new c();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final byte[] KEY = {29, 29, 22, 33, 9, 4, 3, 8, 20, 11, 29, 20, 48, 30, 24, 44};

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final char[] hexChars = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    public static final int d = 8;

    public final byte[] a(String hex) {
        byte[] bArr = new byte[hex.length() / 2];
        int i = 0;
        int i2 = 0;
        while (true) {
            int i3 = i + 1;
            if (i3 >= hex.length()) {
                return bArr;
            }
            byte bDigit = (byte) (Character.digit(hex.charAt(i), 16) << 4);
            bArr[i2] = bDigit;
            bArr[i2] = (byte) (bDigit + Character.digit(hex.charAt(i3), 16));
            i += 2;
            i2++;
        }
    }

    public final String b(String s) {
        if (s == null) {
            return null;
        }
        return c(new String(a(s), Charsets.b), KEY);
    }

    public final String c(String message, byte[] key) {
        if (message == null) {
            return null;
        }
        try {
            int length = message.length();
            int length2 = key.length;
            char[] cArr = new char[length];
            for (int i = 0; i < length; i++) {
                cArr[i] = (char) ((byte) (key[i % length2] ^ ((byte) message.charAt(i))));
            }
            return new String(cArr);
        } catch (Exception unused) {
            return null;
        }
    }
}
