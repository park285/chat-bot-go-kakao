package ar;

import java.nio.charset.Charset;
import java.security.GeneralSecurityException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ry0.C1077b;

/* JADX INFO: renamed from: ar.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SimpleCipher.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00122\u00020\u0001:\u0001\rB+\b\u0007\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\r\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\fR\u0016\u0010\u0010\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000fR\u0016\u0010\u0011\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u000f¨\u0006\u0013"}, d2 = {"Lar/b;", "", "", "salt", "", "algorithm", "", "iterationCount", "<init>", "([BLjava/lang/String;I)V", "source", "b", "(Ljava/lang/String;)Ljava/lang/String;", "a", "Ljavax/crypto/Cipher;", "Ljavax/crypto/Cipher;", "encryptor", "decryptor", "c", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C1603b {
    public static final int d = 8;
    public static final byte[] e = {10, 2, 3, -4, 20, 73, 47, -38, 27, -22, 11, -20, -22, 37, 36, 54};
    public static final char[] f;
    public static byte[] g;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public Cipher encryptor;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public Cipher decryptor;

    static {
        Integer[] numArr = {42, 10, 8, 120, 7, 55, 11, 33, 9, 33, 10, 13, 5, 2, 10, 7};
        ArrayList arrayList = new ArrayList(16);
        for (int i = 0; i < 16; i++) {
            arrayList.add(Character.valueOf((char) numArr[i].intValue()));
        }
        f = CollectionsKt.toCharArray(arrayList);
        g = new byte[]{12, 10, -8, -43, -12, 44, 5, -8, -32, 7, 34, -24, -2, 3, 33, -33};
    }

    @JvmOverloads
    public C1603b() {
        this(null, null, 0, 7, null);
    }

    public final synchronized String a(String source) {
        byte[] bArrDoFinal;
        Charset charsetForName;
        Intrinsics.j(source, "source");
        try {
            bArrDoFinal = this.decryptor.doFinal(C1077b.a(source));
            Intrinsics.i(bArrDoFinal, "doFinal(...)");
            charsetForName = Charset.forName("UTF-8");
            Intrinsics.i(charsetForName, "forName(...)");
        } catch (Exception e2) {
            throw new RuntimeException(e2);
        }
        return new String(bArrDoFinal, charsetForName);
    }

    public final synchronized String b(String source) {
        byte[] bArrDoFinal;
        Intrinsics.j(source, "source");
        try {
            Cipher cipher = this.encryptor;
            Charset charsetForName = Charset.forName("UTF-8");
            Intrinsics.i(charsetForName, "forName(...)");
            byte[] bytes = source.getBytes(charsetForName);
            Intrinsics.i(bytes, "getBytes(...)");
            bArrDoFinal = cipher.doFinal(bytes);
            Intrinsics.i(bArrDoFinal, "doFinal(...)");
        } catch (Exception e2) {
            throw new RuntimeException(e2);
        }
        return new String(C1077b.e(bArrDoFinal));
    }

    @JvmOverloads
    public C1603b(byte[] bArr, String str, int i) throws NoSuchPaddingException, NoSuchAlgorithmException {
        C1602a c1602a = C1602a.a;
        Cipher cipher = Cipher.getInstance(c1602a.c());
        Intrinsics.i(cipher, "getInstance(...)");
        this.encryptor = cipher;
        Cipher cipher2 = Cipher.getInstance(c1602a.c());
        Intrinsics.i(cipher2, "getInstance(...)");
        this.decryptor = cipher2;
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(SecretKeyFactory.getInstance(str).generateSecret(new PBEKeySpec(f, bArr, i, 256)).getEncoded(), c1602a.b());
            Cipher cipher3 = this.encryptor;
            byte[] bArr2 = e;
            cipher3.init(1, secretKeySpec, new IvParameterSpec(bArr2));
            this.decryptor.init(2, secretKeySpec, new IvParameterSpec(bArr2));
        } catch (GeneralSecurityException e2) {
            throw new RuntimeException(e2);
        }
    }

    public /* synthetic */ C1603b(byte[] bArr, String str, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? g : bArr, (i2 & 2) != 0 ? C1602a.a.d() : str, (i2 & 4) != 0 ? 2 : i);
    }
}
