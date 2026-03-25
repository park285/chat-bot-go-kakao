package iq;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: iq.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SecureLayer.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\b\u0080\u0081\u0002\u0018\u0000 \u00122\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0013B)\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\n\u001a\u0004\b\u0010\u0010\fR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\n\u001a\u0004\b\u0011\u0010\fj\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016¨\u0006\u0017"}, d2 = {"Liq/b;", "", "", "type", "", "algorithm", "keySize", "ivSize", "<init>", "(Ljava/lang/String;IILjava/lang/String;II)V", "I", "getType", "()I", "Ljava/lang/String;", "getAlgorithm", "()Ljava/lang/String;", "getKeySize", "getIvSize", "Companion", "a", "AES_CBC128", "AES_CFB128", "AES_GCM128", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EnumC2825b {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EnumC2825b[] $VALUES;
    public static final int MAX_BLOCK_SIZE = 131068;
    private final String algorithm;
    private final int ivSize;
    private final int keySize;
    private final int type;
    public static final int GCM_TAG_BITS_LENGTH = 128;
    private static final int GCM_TAG_LENGTH = 16;
    public static final EnumC2825b AES_CBC128 = new EnumC2825b("AES_CBC128", 0, 1, "AES/CBC/PKCS7Padding", GCM_TAG_BITS_LENGTH, GCM_TAG_LENGTH);
    public static final EnumC2825b AES_CFB128 = new EnumC2825b("AES_CFB128", 1, 2, "AES/CFB/NoPadding", GCM_TAG_BITS_LENGTH, GCM_TAG_LENGTH);
    public static final EnumC2825b AES_GCM128 = new EnumC2825b("AES_GCM128", 2, 3, "AES/GCM/NoPadding", GCM_TAG_BITS_LENGTH, 12);

    private static final /* synthetic */ EnumC2825b[] $values() {
        return new EnumC2825b[]{AES_CBC128, AES_CFB128, AES_GCM128};
    }

    static {
        EnumC2825b[] enumC2825bArr$values = $values();
        $VALUES = enumC2825bArr$values;
        $ENTRIES = EnumEntriesKt.a(enumC2825bArr$values);
        INSTANCE = new Companion(null);
    }

    private EnumC2825b(String str, int i, int i2, String str2, int i3, int i4) {
        this.type = i2;
        this.algorithm = str2;
        this.keySize = i3;
        this.ivSize = i4;
    }

    public static EnumEntries<EnumC2825b> getEntries() {
        return $ENTRIES;
    }

    public static EnumC2825b valueOf(String str) {
        return (EnumC2825b) Enum.valueOf(EnumC2825b.class, str);
    }

    public static EnumC2825b[] values() {
        return (EnumC2825b[]) $VALUES.clone();
    }

    public final String getAlgorithm() {
        return this.algorithm;
    }

    public final int getIvSize() {
        return this.ivSize;
    }

    public final int getKeySize() {
        return this.keySize;
    }

    public final int getType() {
        return this.type;
    }
}
