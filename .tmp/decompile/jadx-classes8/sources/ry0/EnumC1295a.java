package ry0;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: Xp.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BookingResult.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"LXp/a;", "", "<init>", "(Ljava/lang/String;I)V", "BOOKED", "CACHED", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EnumC1295a {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EnumC1295a[] $VALUES;
    public static final EnumC1295a BOOKED = new EnumC1295a("BOOKED", 0);
    public static final EnumC1295a CACHED = new EnumC1295a("CACHED", 1);

    private static final /* synthetic */ EnumC1295a[] $values() {
        return new EnumC1295a[]{BOOKED, CACHED};
    }

    static {
        EnumC1295a[] enumC1295aArr$values = $values();
        $VALUES = enumC1295aArr$values;
        $ENTRIES = EnumEntriesKt.a(enumC1295aArr$values);
    }

    private EnumC1295a(String str, int i) {
    }

    public static EnumEntries<EnumC1295a> getEntries() {
        return $ENTRIES;
    }

    public static EnumC1295a valueOf(String str) {
        return (EnumC1295a) Enum.valueOf(EnumC1295a.class, str);
    }

    public static EnumC1295a[] values() {
        return (EnumC1295a[]) $VALUES.clone();
    }
}
