package ry0;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: hp.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChatRoomListRepository.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lhp/g;", "", "<init>", "(Ljava/lang/String;I)V", "GENERAL", "UNREAD", "FOLDER_CHAT", "FOLDER", "MAIN_TAB", "OPEN_CHAT", "CHANNEL", "FAVORITE", "THREAD", "UNKNOWN", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EnumC2683g {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EnumC2683g[] $VALUES;
    public static final EnumC2683g GENERAL = new EnumC2683g("GENERAL", 0);
    public static final EnumC2683g UNREAD = new EnumC2683g("UNREAD", 1);
    public static final EnumC2683g FOLDER_CHAT = new EnumC2683g("FOLDER_CHAT", 2);
    public static final EnumC2683g FOLDER = new EnumC2683g("FOLDER", 3);
    public static final EnumC2683g MAIN_TAB = new EnumC2683g("MAIN_TAB", 4);
    public static final EnumC2683g OPEN_CHAT = new EnumC2683g("OPEN_CHAT", 5);
    public static final EnumC2683g CHANNEL = new EnumC2683g("CHANNEL", 6);
    public static final EnumC2683g FAVORITE = new EnumC2683g("FAVORITE", 7);
    public static final EnumC2683g THREAD = new EnumC2683g("THREAD", 8);
    public static final EnumC2683g UNKNOWN = new EnumC2683g("UNKNOWN", 9);

    private static final /* synthetic */ EnumC2683g[] $values() {
        return new EnumC2683g[]{GENERAL, UNREAD, FOLDER_CHAT, FOLDER, MAIN_TAB, OPEN_CHAT, CHANNEL, FAVORITE, THREAD, UNKNOWN};
    }

    static {
        EnumC2683g[] enumC2683gArr$values = $values();
        $VALUES = enumC2683gArr$values;
        $ENTRIES = EnumEntriesKt.a(enumC2683gArr$values);
    }

    private EnumC2683g(String str, int i) {
    }

    public static EnumEntries<EnumC2683g> getEntries() {
        return $ENTRIES;
    }

    public static EnumC2683g valueOf(String str) {
        return (EnumC2683g) Enum.valueOf(EnumC2683g.class, str);
    }

    public static EnumC2683g[] values() {
        return (EnumC2683g[]) $VALUES.clone();
    }
}
