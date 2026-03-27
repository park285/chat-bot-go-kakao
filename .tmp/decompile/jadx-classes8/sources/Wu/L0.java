package Wu;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: DrawerItemViewType.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"LWu/L0;", "", "<init>", "(Ljava/lang/String;I)V", "PHOTO_VIEW", "MULTI_PHOTO_VIEW", "VIDEO_VIEW", "FILE_VIEW", "LINK_VIEW", "MEMO_VIEW", "FOLDER_VIEW", "DATE_VIEW", "INFO_VIEW", "CALL_VIEW", "UNDEFINED", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class L0 {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ L0[] $VALUES;
    public static final L0 PHOTO_VIEW = new L0("PHOTO_VIEW", 0);
    public static final L0 MULTI_PHOTO_VIEW = new L0("MULTI_PHOTO_VIEW", 1);
    public static final L0 VIDEO_VIEW = new L0("VIDEO_VIEW", 2);
    public static final L0 FILE_VIEW = new L0("FILE_VIEW", 3);
    public static final L0 LINK_VIEW = new L0("LINK_VIEW", 4);
    public static final L0 MEMO_VIEW = new L0("MEMO_VIEW", 5);
    public static final L0 FOLDER_VIEW = new L0("FOLDER_VIEW", 6);
    public static final L0 DATE_VIEW = new L0("DATE_VIEW", 7);
    public static final L0 INFO_VIEW = new L0("INFO_VIEW", 8);
    public static final L0 CALL_VIEW = new L0("CALL_VIEW", 9);
    public static final L0 UNDEFINED = new L0("UNDEFINED", 10);

    private static final /* synthetic */ L0[] $values() {
        return new L0[]{PHOTO_VIEW, MULTI_PHOTO_VIEW, VIDEO_VIEW, FILE_VIEW, LINK_VIEW, MEMO_VIEW, FOLDER_VIEW, DATE_VIEW, INFO_VIEW, CALL_VIEW, UNDEFINED};
    }

    static {
        L0[] l0Arr$values = $values();
        $VALUES = l0Arr$values;
        $ENTRIES = EnumEntriesKt.a(l0Arr$values);
    }

    private L0(String str, int i) {
    }

    public static EnumEntries<L0> getEntries() {
        return $ENTRIES;
    }

    public static L0 valueOf(String str) {
        return (L0) Enum.valueOf(L0.class, str);
    }

    public static L0[] values() {
        return (L0[]) $VALUES.clone();
    }
}
