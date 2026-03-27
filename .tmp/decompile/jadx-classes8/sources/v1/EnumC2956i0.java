package v1;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: mr.i0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: TdProgressIndicator.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lmr/i0;", "", "<init>", "(Ljava/lang/String;I)V", "Circle", "Linear", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EnumC2956i0 {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EnumC2956i0[] $VALUES;
    public static final EnumC2956i0 Circle = new EnumC2956i0("Circle", 0);
    public static final EnumC2956i0 Linear = new EnumC2956i0("Linear", 1);

    private static final /* synthetic */ EnumC2956i0[] $values() {
        return new EnumC2956i0[]{Circle, Linear};
    }

    static {
        EnumC2956i0[] enumC2956i0Arr$values = $values();
        $VALUES = enumC2956i0Arr$values;
        $ENTRIES = EnumEntriesKt.a(enumC2956i0Arr$values);
    }

    private EnumC2956i0(String str, int i) {
    }

    public static EnumEntries<EnumC2956i0> getEntries() {
        return $ENTRIES;
    }

    public static EnumC2956i0 valueOf(String str) {
        return (EnumC2956i0) Enum.valueOf(EnumC2956i0.class, str);
    }

    public static EnumC2956i0[] values() {
        return (EnumC2956i0[]) $VALUES.clone();
    }
}
