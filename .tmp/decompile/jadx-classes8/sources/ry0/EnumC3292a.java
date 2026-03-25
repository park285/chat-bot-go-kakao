package ry0;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: vp.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CommerceLiveViewEvent.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lvp/a;", "", "<init>", "(Ljava/lang/String;I)V", "EMIT_PIP_INFO", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EnumC3292a {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EnumC3292a[] $VALUES;
    public static final EnumC3292a EMIT_PIP_INFO = new EnumC3292a("EMIT_PIP_INFO", 0);

    private static final /* synthetic */ EnumC3292a[] $values() {
        return new EnumC3292a[]{EMIT_PIP_INFO};
    }

    static {
        EnumC3292a[] enumC3292aArr$values = $values();
        $VALUES = enumC3292aArr$values;
        $ENTRIES = EnumEntriesKt.a(enumC3292aArr$values);
    }

    private EnumC3292a(String str, int i) {
    }

    public static EnumEntries<EnumC3292a> getEntries() {
        return $ENTRIES;
    }

    public static EnumC3292a valueOf(String str) {
        return (EnumC3292a) Enum.valueOf(EnumC3292a.class, str);
    }

    public static EnumC3292a[] values() {
        return (EnumC3292a[]) $VALUES.clone();
    }
}
