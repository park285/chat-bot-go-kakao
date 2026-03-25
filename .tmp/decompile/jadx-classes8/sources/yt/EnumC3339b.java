package yt;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: yt.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CloudDownloadInfo.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lyt/b;", "", "<init>", "(Ljava/lang/String;I)V", "Original", "Viewer", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EnumC3339b {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EnumC3339b[] $VALUES;
    public static final EnumC3339b Original = new EnumC3339b("Original", 0);
    public static final EnumC3339b Viewer = new EnumC3339b("Viewer", 1);

    private static final /* synthetic */ EnumC3339b[] $values() {
        return new EnumC3339b[]{Original, Viewer};
    }

    static {
        EnumC3339b[] enumC3339bArr$values = $values();
        $VALUES = enumC3339bArr$values;
        $ENTRIES = EnumEntriesKt.a(enumC3339bArr$values);
    }

    private EnumC3339b(String str, int i) {
    }

    public static EnumEntries<EnumC3339b> getEntries() {
        return $ENTRIES;
    }

    public static EnumC3339b valueOf(String str) {
        return (EnumC3339b) Enum.valueOf(EnumC3339b.class, str);
    }

    public static EnumC3339b[] values() {
        return (EnumC3339b[]) $VALUES.clone();
    }
}
