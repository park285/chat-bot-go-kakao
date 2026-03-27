package ry0;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: bu.D0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ExpiringMediaAlarmBubble.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\n\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0013\b\u0002\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lbu/D0;", "", "", "resId", "<init>", "(Ljava/lang/String;II)V", "I", "getResId", "()I", "LARGE", "MEDIUM", "SMALL", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EnumC1744D0 {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EnumC1744D0[] $VALUES;
    public static final EnumC1744D0 LARGE = new EnumC1744D0("LARGE", 0, 2131232703);
    public static final EnumC1744D0 MEDIUM = new EnumC1744D0("MEDIUM", 1, 2131232704);
    public static final EnumC1744D0 SMALL = new EnumC1744D0("SMALL", 2, 2131232705);
    private final int resId;

    private static final /* synthetic */ EnumC1744D0[] $values() {
        return new EnumC1744D0[]{LARGE, MEDIUM, SMALL};
    }

    static {
        EnumC1744D0[] enumC1744D0Arr$values = $values();
        $VALUES = enumC1744D0Arr$values;
        $ENTRIES = EnumEntriesKt.a(enumC1744D0Arr$values);
    }

    private EnumC1744D0(String str, int i, int i2) {
        this.resId = i2;
    }

    public static EnumEntries<EnumC1744D0> getEntries() {
        return $ENTRIES;
    }

    public static EnumC1744D0 valueOf(String str) {
        return (EnumC1744D0) Enum.valueOf(EnumC1744D0.class, str);
    }

    public static EnumC1744D0[] values() {
        return (EnumC1744D0[]) $VALUES.clone();
    }

    public final int getResId() {
        return this.resId;
    }
}
