package vq;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: vq.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MediaPickerType.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lvq/a;", "", "<init>", "(Ljava/lang/String;I)V", "IMAGE", "VIDEO", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EnumC3303a {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EnumC3303a[] $VALUES;
    public static final EnumC3303a IMAGE = new EnumC3303a("IMAGE", 0);
    public static final EnumC3303a VIDEO = new EnumC3303a("VIDEO", 1);

    private static final /* synthetic */ EnumC3303a[] $values() {
        return new EnumC3303a[]{IMAGE, VIDEO};
    }

    static {
        EnumC3303a[] enumC3303aArr$values = $values();
        $VALUES = enumC3303aArr$values;
        $ENTRIES = EnumEntriesKt.a(enumC3303aArr$values);
    }

    private EnumC3303a(String str, int i) {
    }

    public static EnumEntries<EnumC3303a> getEntries() {
        return $ENTRIES;
    }

    public static EnumC3303a valueOf(String str) {
        return (EnumC3303a) Enum.valueOf(EnumC3303a.class, str);
    }

    public static EnumC3303a[] values() {
        return (EnumC3303a[]) $VALUES.clone();
    }
}
