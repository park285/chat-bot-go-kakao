package iq;

import java.security.Key;
import java.security.NoSuchAlgorithmException;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: iq.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SecureLayer.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Liq/b;", "encryption", "Ljava/security/Key;", "a", "(Liq/b;)Ljava/security/Key;", "loco_realRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class C2824a {
    public static final Key a(EnumC2825b enumC2825b) throws NoSuchAlgorithmException {
        Intrinsics.j(enumC2825b, "encryption");
        KeyGenerator keyGenerator = KeyGenerator.getInstance("AES");
        keyGenerator.init(enumC2825b.getKeySize());
        SecretKey secretKeyGenerateKey = keyGenerator.generateKey();
        Intrinsics.i(secretKeyGenerateKey, "run(...)");
        return secretKeyGenerateKey;
    }
}
