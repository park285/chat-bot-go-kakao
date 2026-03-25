package Xv;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: WarehouseType.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, d2 = {"LXv/g;", "", "", "selectable", "<init>", "(Ljava/lang/String;IZ)V", "Z", "getSelectable", "()Z", "CHAT_ROOM", "CHAT_SIDE", "CHAT_DRAWER", "TEAM_DRAWER", "SEARCH", "CONTENT_SELECT", "UNDEFINED", "MULTI_SELECT", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class g {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ g[] $VALUES;
    private final boolean selectable;
    public static final g CHAT_ROOM = new g("CHAT_ROOM", 0, false);
    public static final g CHAT_SIDE = new g("CHAT_SIDE", 1, false);
    public static final g CHAT_DRAWER = new g("CHAT_DRAWER", 2, false);
    public static final g TEAM_DRAWER = new g("TEAM_DRAWER", 3, true);
    public static final g SEARCH = new g("SEARCH", 4, false);
    public static final g CONTENT_SELECT = new g("CONTENT_SELECT", 5, true);
    public static final g UNDEFINED = new g("UNDEFINED", 6, false);
    public static final g MULTI_SELECT = new g("MULTI_SELECT", 7, true);

    private static final /* synthetic */ g[] $values() {
        return new g[]{CHAT_ROOM, CHAT_SIDE, CHAT_DRAWER, TEAM_DRAWER, SEARCH, CONTENT_SELECT, UNDEFINED, MULTI_SELECT};
    }

    static {
        g[] gVarArr$values = $values();
        $VALUES = gVarArr$values;
        $ENTRIES = EnumEntriesKt.a(gVarArr$values);
    }

    private g(String str, int i, boolean z) {
        this.selectable = z;
    }

    public static EnumEntries<g> getEntries() {
        return $ENTRIES;
    }

    public static g valueOf(String str) {
        return (g) Enum.valueOf(g.class, str);
    }

    public static g[] values() {
        return (g[]) $VALUES.clone();
    }

    public final boolean getSelectable() {
        return this.selectable;
    }
}
