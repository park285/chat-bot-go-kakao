package iq;

import java.math.BigInteger;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.RSAPublicKeySpec;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: iq.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SecureLayer.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR#\u0010\u0010\u001a\n \u000b*\u0004\u0018\u00010\n0\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Liq/d;", "", "<init>", "()V", "", "data", "Liq/b;", "encryption", "c", "([BLiq/b;)[B", "Ljavax/crypto/Cipher;", "kotlin.jvm.PlatformType", "b", "Lkotlin/Lazy;", "d", "()Ljavax/crypto/Cipher;", "cipher", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C2827d {
    public static final C2827d a = new C2827d();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Lazy cipher = LazyKt__LazyJVMKt.b(new Function0() { // from class: iq.c
        public final Object invoke() {
            return C2827d.b();
        }
    });

    public static final Cipher b() throws InvalidKeySpecException, NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException {
        PublicKey publicKeyGeneratePublic = KeyFactory.getInstance("RSA").generatePublic(new RSAPublicKeySpec(new BigInteger("A3B076E8C445851F19A670C231AAC6DB42EFD09717D06048A5CC56906CD1AB27B9DF37FFD5017E7C13A1405B5D1C3E4879A6A499D3C618A72472B0B50CA5EF1EF6EEA70369D9413FE662D8E2B479A9F72142EE70CEE6C2AD12045D52B25C4A204A28968E37F0BA6A49EE3EC9F2AC7A65184160F22F62C43A4067CD8D2A6F13D9B8298AB002763D236C9D1879D7FCE5B8FA910882B21E15247E0D0A24791308E51983614402E9FA03057C57E9E178B1CC39FE67288EFC461945CBCAA11D1FCC123E750B861F0D447EBE3C115F411A42DC95DDB21DA42774A5BCB1DDF7FA5F10628010C74F36F31C40EFCFE289FD81BABA44A6556A6C301210414B6023C3F46371", 16), new BigInteger("03", 16)));
        Cipher cipher2 = Cipher.getInstance("RSA/NONE/OAEPWithSHA1AndMGF1Padding");
        cipher2.init(1, publicKeyGeneratePublic);
        return cipher2;
    }

    public final byte[] c(byte[] data, EnumC2825b encryption) {
        byte[] bArrDoFinal;
        Intrinsics.j(data, "data");
        Intrinsics.j(encryption, "encryption");
        synchronized (C2827d.class) {
            bArrDoFinal = a.d().doFinal(data);
        }
        Kz0.e eVarG0 = new Kz0.e().g0(bArrDoFinal.length).g0(16).g0(encryption.getType());
        Intrinsics.g(bArrDoFinal);
        return eVarG0.R(bArrDoFinal).a1();
    }

    public final Cipher d() {
        return (Cipher) cipher.getValue();
    }
}
