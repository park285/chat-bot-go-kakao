package s90;

import android.util.Base64;
import java.nio.charset.Charset;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;
import java.util.ArrayList;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: Aes256Cipher.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0019\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\fJ\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\fJ%\u0010\u0011\u001a\u0004\u0018\u00010\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00042\u0006\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\fR\u0016\u0010\u0015\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0016\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0014R\u0014\u0010\u0019\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0018R\u0014\u0010\u001b\u001a\u00020\u00068\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u000f\u0010\u001aR\u0014\u0010\u001d\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u001cR\u0014\u0010!\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\"\u0010'\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u001c\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u0014\u0010+\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010-\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010*R\u0014\u00101\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100¨\u00062"}, d2 = {"Ls90/a;", "", "", "salt", "", "algorithm", "", "iterationCount", "<init>", "([BLjava/lang/String;Ljava/lang/Integer;)V", "source", "c", "(Ljava/lang/String;)Ljava/lang/String;", "b", "message", "d", "key", "e", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "a", "Ljava/lang/String;", "keyGenAlgorithm", "cipherAlgorithm", "Ljava/nio/charset/Charset;", "Ljava/nio/charset/Charset;", "UTF8", "I", "DEFAULT_ITERATION_COUNT", "[B", "IV", "", "f", "[C", "keyValue", "g", "getDefaultSalt", "()[B", "setDefaultSalt", "([B)V", "defaultSalt", "Ljavax/crypto/Cipher;", "h", "Ljavax/crypto/Cipher;", "encryptor", "i", "decryptor", "Ljavax/crypto/spec/IvParameterSpec;", "j", "Ljavax/crypto/spec/IvParameterSpec;", "ivParameterSpec", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final String keyGenAlgorithm;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final String cipherAlgorithm;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Charset UTF8;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final int DEFAULT_ITERATION_COUNT;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final byte[] IV;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final char[] keyValue;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public byte[] defaultSalt;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final Cipher encryptor;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final Cipher decryptor;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final IvParameterSpec ivParameterSpec;

    public a() {
        this(null, null, null, 7, null);
    }

    public final String a(String source) {
        byte[] bArrDecode = Base64.decode(source, 0);
        Intrinsics.i(bArrDecode, "decode(...)");
        return d(new String(bArrDecode, Charsets.b));
    }

    public synchronized String b(String source) {
        byte[] bArrDoFinal;
        Intrinsics.j(source, "source");
        bArrDoFinal = this.decryptor.doFinal(Base64.decode(source, 2));
        Intrinsics.i(bArrDoFinal, "doFinal(...)");
        return new String(bArrDoFinal, this.UTF8);
    }

    public synchronized String c(String source) {
        String strEncodeToString;
        Intrinsics.j(source, "source");
        Cipher cipher = this.encryptor;
        byte[] bytes = source.getBytes(this.UTF8);
        Intrinsics.i(bytes, "getBytes(...)");
        strEncodeToString = Base64.encodeToString(cipher.doFinal(bytes), 2);
        Intrinsics.i(strEncodeToString, "encodeToString(...)");
        return strEncodeToString;
    }

    public final String d(String message) {
        return e(message, "com.kakao.api");
    }

    public final String e(String message, String key) {
        if (message != null && key != null) {
            try {
                char[] charArray = key.toCharArray();
                Intrinsics.i(charArray, "toCharArray(...)");
                char[] charArray2 = message.toCharArray();
                Intrinsics.i(charArray2, "toCharArray(...)");
                int length = charArray2.length;
                int length2 = charArray.length;
                char[] cArr = new char[length];
                for (int i = 0; i < length; i++) {
                    cArr[i] = (char) ((byte) (((byte) charArray2[i]) ^ ((byte) charArray[i % length2])));
                }
                return new String(cArr);
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public a(byte[] bArr, String str, Integer num) throws InvalidKeySpecException, NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        this.keyGenAlgorithm = a("My0oeSI1IzInbyA+LVFaW2wiNSokPAMiMipOLS4=");
        this.cipherAlgorithm = a("Iio+ASgjKE4/ZSIjXDMOCUoCDww=");
        this.UTF8 = Charsets.b;
        this.DEFAULT_ITERATION_COUNT = 2;
        this.IV = new byte[]{10, 2, 3, -4, 20, 73, 47, -38, 27, -22, 11, -20, -22, 37, 36, 54};
        Integer[] numArr = {42, 10, 8, 120, 7, 55, 11, 33, 9, 33, 10, 13, 5, 2, 10, 7};
        ArrayList arrayList = new ArrayList(16);
        for (int i = 0; i < 16; i++) {
            arrayList.add(Character.valueOf((char) numArr[i].intValue()));
        }
        char[] charArray = CollectionsKt.toCharArray(arrayList);
        this.keyValue = charArray;
        this.defaultSalt = new byte[]{12, 10, -8, -43, -12, 44, 5, -8, -32, 7, 34, -24, -2, 3, 33, -33};
        IvParameterSpec ivParameterSpec = new IvParameterSpec(this.IV);
        this.ivParameterSpec = ivParameterSpec;
        SecretKey secretKeyGenerateSecret = SecretKeyFactory.getInstance(str == null ? this.keyGenAlgorithm : str).generateSecret(new PBEKeySpec(charArray, bArr == null ? this.defaultSalt : bArr, num != null ? num.intValue() : this.DEFAULT_ITERATION_COUNT, 256));
        SecretKeySpec secretKeySpec = new SecretKeySpec(secretKeyGenerateSecret.getEncoded(), "AES");
        Cipher cipher = Cipher.getInstance(this.cipherAlgorithm);
        this.encryptor = cipher;
        Cipher cipher2 = Cipher.getInstance(this.cipherAlgorithm);
        this.decryptor = cipher2;
        try {
            cipher.init(1, secretKeySpec, ivParameterSpec);
            cipher2.init(2, secretKeySpec, ivParameterSpec);
        } catch (InvalidKeyException unused) {
            SecretKeySpec secretKeySpec2 = new SecretKeySpec(Arrays.copyOfRange(secretKeyGenerateSecret.getEncoded(), 0, secretKeyGenerateSecret.getEncoded().length / 2), str);
            this.encryptor.init(1, secretKeySpec2, this.ivParameterSpec);
            this.decryptor.init(2, secretKeySpec2, this.ivParameterSpec);
        }
    }

    public /* synthetic */ a(byte[] bArr, String str, Integer num, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : bArr, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : num);
    }
}
