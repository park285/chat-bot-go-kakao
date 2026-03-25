package ry0;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: So.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChatBotServiceInfoFragment.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"LSo/f;", "", "<init>", "(Ljava/lang/String;I)V", "SERVICE_GUIDE", "OPERATION_POLICY", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EnumC1003f {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EnumC1003f[] $VALUES;
    public static final EnumC1003f SERVICE_GUIDE = new EnumC1003f("SERVICE_GUIDE", 0);
    public static final EnumC1003f OPERATION_POLICY = new EnumC1003f("OPERATION_POLICY", 1);

    private static final /* synthetic */ EnumC1003f[] $values() {
        return new EnumC1003f[]{SERVICE_GUIDE, OPERATION_POLICY};
    }

    static {
        EnumC1003f[] enumC1003fArr$values = $values();
        $VALUES = enumC1003fArr$values;
        $ENTRIES = EnumEntriesKt.a(enumC1003fArr$values);
    }

    private EnumC1003f(String str, int i) {
    }

    public static EnumEntries<EnumC1003f> getEntries() {
        return $ENTRIES;
    }

    public static EnumC1003f valueOf(String str) {
        return (EnumC1003f) Enum.valueOf(EnumC1003f.class, str);
    }

    public static EnumC1003f[] values() {
        return (EnumC1003f[]) $VALUES.clone();
    }
}
