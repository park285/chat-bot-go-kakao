package ry0;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: Xp.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CheckInResult.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"LXp/b;", "", "<init>", "(Ljava/lang/String;I)V", "CHECKED", "CACHED", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EnumC1296b {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EnumC1296b[] $VALUES;
    public static final EnumC1296b CHECKED = new EnumC1296b("CHECKED", 0);
    public static final EnumC1296b CACHED = new EnumC1296b("CACHED", 1);

    private static final /* synthetic */ EnumC1296b[] $values() {
        return new EnumC1296b[]{CHECKED, CACHED};
    }

    static {
        EnumC1296b[] enumC1296bArr$values = $values();
        $VALUES = enumC1296bArr$values;
        $ENTRIES = EnumEntriesKt.a(enumC1296bArr$values);
    }

    private EnumC1296b(String str, int i) {
    }

    public static EnumEntries<EnumC1296b> getEntries() {
        return $ENTRIES;
    }

    public static EnumC1296b valueOf(String str) {
        return (EnumC1296b) Enum.valueOf(EnumC1296b.class, str);
    }

    public static EnumC1296b[] values() {
        return (EnumC1296b[]) $VALUES.clone();
    }
}
