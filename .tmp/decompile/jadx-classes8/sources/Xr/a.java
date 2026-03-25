package Xr;

import Xr.d;
import com.kakao.talk.secret.LocoCipherHelper;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;
import javax.crypto.Mac;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import ry0.C1077b;

/* JADX INFO: compiled from: AESCTRHelper.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0007¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0013\u0010\u0014J/\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u0018H\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u0018H\u0007¢\u0006\u0004\b\u001e\u0010\u001dJ\u0017\u0010 \u001a\u00020\u001f2\u0006\u0010\u001b\u001a\u00020\u0018H\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\"2\u0006\u0010\u0017\u001a\u00020\u000bH\u0002¢\u0006\u0004\b#\u0010$J!\u0010&\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010%\u001a\u00020\u0006H\u0002¢\u0006\u0004\b&\u0010\u0014J'\u0010)\u001a\u00020\u00062\u0006\u0010'\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010(\u001a\u00020\bH\u0002¢\u0006\u0004\b)\u0010*J\u0019\u0010-\u001a\u00020,2\b\u0010+\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b-\u0010.J\u0017\u00100\u001a\u00020\u00062\u0006\u0010/\u001a\u00020\u0004H\u0002¢\u0006\u0004\b0\u00101J!\u00104\u001a\u00020\u00062\b\u00102\u001a\u0004\u0018\u00010\u00062\u0006\u00103\u001a\u00020,H\u0002¢\u0006\u0004\b4\u00105¨\u00066"}, d2 = {"LXr/a;", "", "<init>", "()V", "", "secret", "", "salt", "", "count", "length", "Ljavax/crypto/spec/PBEKeySpec;", "k", "(Ljava/lang/String;[BII)Ljavax/crypto/spec/PBEKeySpec;", "infoPrefix", "", "src", "i", "([BJ)[B", "j", "([B[B)[B", "info", "nonceLength", "keySpec", "LXr/b;", "c", "(Ljava/lang/String;[BILjavax/crypto/spec/PBEKeySpec;)LXr/b;", "derivedKeys", "f", "(Ljava/lang/String;LXr/b;)Ljava/lang/String;", "b", "LXr/d;", "l", "(LXr/b;)LXr/d;", "Ljavax/crypto/SecretKey;", "d", "(Ljavax/crypto/spec/PBEKeySpec;)Ljavax/crypto/SecretKey;", "ikm", "g", "prk", "len", "h", "([B[BI)[B", "key", "Ljavax/crypto/Mac;", "a", "([B)Ljavax/crypto/Mac;", "str", "m", "(Ljava/lang/String;)[B", "message", "mac", "e", "([BLjavax/crypto/Mac;)[B", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class a {
    public static final a a = new a();

    @JvmStatic
    public static final String b(String src, b derivedKeys) throws LocoCipherHelper.LocoCipherException {
        Intrinsics.j(src, "src");
        Intrinsics.j(derivedKeys, "derivedKeys");
        return new String(d.INSTANCE.a(C1077b.a(src), a.l(derivedKeys)), Charsets.b);
    }

    @JvmStatic
    public static final b c(String secret, byte[] info, int nonceLength, PBEKeySpec keySpec) throws InvalidKeySpecException, NoSuchAlgorithmException, InvalidKeyException {
        Intrinsics.j(secret, "secret");
        Intrinsics.j(info, "info");
        Intrinsics.j(keySpec, "keySpec");
        a aVar = a;
        byte[] encoded = aVar.d(keySpec).getEncoded();
        Intrinsics.g(encoded);
        byte[] bArrA = c.a(encoded, 0, 32);
        byte[] bArrA2 = c.a(encoded, kotlin.ranges.b.h(0, encoded.length - 32), encoded.length);
        byte[] bytes = secret.getBytes(Charsets.b);
        Intrinsics.i(bytes, "getBytes(...)");
        byte[] bArrH = aVar.h(aVar.g(bArrA2, bytes), info, 40);
        byte[] bArr = new byte[16];
        System.arraycopy(bArrH, 0, bArr, 0, nonceLength);
        return new b(bArrA, bArr, c.a(bArrH, 8, 40));
    }

    @JvmStatic
    public static final String f(String src, b derivedKeys) throws LocoCipherHelper.LocoCipherException {
        Intrinsics.j(src, "src");
        Intrinsics.j(derivedKeys, "derivedKeys");
        d.Companion companion = d.INSTANCE;
        byte[] bytes = src.getBytes(Charsets.b);
        Intrinsics.i(bytes, "getBytes(...)");
        return new String(C1077b.e(companion.d(bytes, a.l(derivedKeys))));
    }

    @JvmStatic
    public static final byte[] i(byte[] infoPrefix, long src) {
        Intrinsics.j(infoPrefix, "infoPrefix");
        byte[] bArr = new byte[infoPrefix.length + 8];
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        byteBufferWrap.put(infoPrefix, 0, infoPrefix.length);
        byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN).putLong(src);
        return bArr;
    }

    @JvmStatic
    public static final byte[] j(byte[] infoPrefix, byte[] src) {
        Intrinsics.j(infoPrefix, "infoPrefix");
        Intrinsics.j(src, "src");
        byte[] bArr = new byte[infoPrefix.length + 8];
        System.arraycopy(infoPrefix, 0, bArr, 0, infoPrefix.length);
        System.arraycopy(src, 0, bArr, infoPrefix.length, 8);
        return bArr;
    }

    @JvmStatic
    public static final PBEKeySpec k(String secret, byte[] salt, int count, int length) {
        Intrinsics.j(secret, "secret");
        char[] charArray = secret.toCharArray();
        Intrinsics.i(charArray, "toCharArray(...)");
        return new PBEKeySpec(charArray, salt, count, length);
    }

    public final Mac a(byte[] key) throws NoSuchAlgorithmException, InvalidKeyException {
        Mac mac = Mac.getInstance("HmacSHA256");
        mac.init(new SecretKeySpec(key, "HmacSHA256"));
        Intrinsics.i(mac, "apply(...)");
        return mac;
    }

    public final SecretKey d(PBEKeySpec keySpec) throws InvalidKeySpecException, NoSuchAlgorithmException {
        SecretKey secretKeyGenerateSecret = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA1").generateSecret(keySpec);
        Intrinsics.i(secretKeyGenerateSecret, "generateSecret(...)");
        return secretKeyGenerateSecret;
    }

    public final byte[] e(byte[] message, Mac mac) {
        mac.update(message);
        byte[] bArrDoFinal = mac.doFinal();
        mac.reset();
        Intrinsics.i(bArrDoFinal, "run(...)");
        return bArrDoFinal;
    }

    public final byte[] g(byte[] salt, byte[] ikm) throws NoSuchAlgorithmException, InvalidKeyException {
        return e(ikm, a(salt));
    }

    public final byte[] h(byte[] prk, byte[] info, int len) throws NoSuchAlgorithmException, InvalidKeyException {
        Mac macA = a(prk);
        byte[] bArrL = new byte[0];
        byte[] bArrE = new byte[0];
        int iCeil = (int) Math.ceil(((double) len) / ((double) 32));
        int i = 0;
        while (i < iCeil) {
            byte[] bArrL2 = ArraysKt___ArraysJvmKt.L(bArrE, info);
            i++;
            String hexString = Integer.toHexString(i);
            Intrinsics.i(hexString, "toHexString(...)");
            bArrE = e(ArraysKt___ArraysJvmKt.L(bArrL2, m(hexString)), macA);
            bArrL = ArraysKt___ArraysJvmKt.L(bArrL, bArrE);
        }
        return c.a(bArrL, 0, len);
    }

    public final d l(b derivedKeys) {
        return new d(derivedKeys.aesKey, derivedKeys.nonce, "AES", "AES/CTR/NoPadding");
    }

    public final byte[] m(String str) {
        if (str.length() % 2 == 1) {
            str = "0" + str;
        }
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            int i2 = i * 2;
            String strSubstring = str.substring(i2, i2 + 2);
            Intrinsics.i(strSubstring, "substring(...)");
            bArr[i] = (byte) Integer.parseInt(strSubstring, kotlin.text.a.a(16));
        }
        return bArr;
    }
}
