package com.kakao.talk.drawer.routing;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: DrawerRouteParams.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014¨\u0006\u0015"}, d2 = {"Lcom/kakao/talk/drawer/routing/DrawerURLObject;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "NOT_USED", "TMS", "BTN", "BTN_INACTIVE", "BTN_SUSPENDED", "BTN_FREE", "MENU", "MENU_PAID", "POPUP", "LINK", "LINK_FREE", "LINK_MEMBER", "LINK_DATA", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DrawerURLObject {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ DrawerURLObject[] $VALUES;
    private final String value;
    public static final DrawerURLObject NOT_USED = new DrawerURLObject("NOT_USED", 0, "");
    public static final DrawerURLObject TMS = new DrawerURLObject("TMS", 1, "tms");
    public static final DrawerURLObject BTN = new DrawerURLObject("BTN", 2, "btn");
    public static final DrawerURLObject BTN_INACTIVE = new DrawerURLObject("BTN_INACTIVE", 3, "btn_inactive");
    public static final DrawerURLObject BTN_SUSPENDED = new DrawerURLObject("BTN_SUSPENDED", 4, "btn_suspended");
    public static final DrawerURLObject BTN_FREE = new DrawerURLObject("BTN_FREE", 5, "btn_free");
    public static final DrawerURLObject MENU = new DrawerURLObject("MENU", 6, "menu");
    public static final DrawerURLObject MENU_PAID = new DrawerURLObject("MENU_PAID", 7, "menu_paid");
    public static final DrawerURLObject POPUP = new DrawerURLObject("POPUP", 8, "popup");
    public static final DrawerURLObject LINK = new DrawerURLObject("LINK", 9, "link");
    public static final DrawerURLObject LINK_FREE = new DrawerURLObject("LINK_FREE", 10, "link_free");
    public static final DrawerURLObject LINK_MEMBER = new DrawerURLObject("LINK_MEMBER", 11, "link_member");
    public static final DrawerURLObject LINK_DATA = new DrawerURLObject("LINK_DATA", 12, "link_data");

    private static final /* synthetic */ DrawerURLObject[] $values() {
        return new DrawerURLObject[]{NOT_USED, TMS, BTN, BTN_INACTIVE, BTN_SUSPENDED, BTN_FREE, MENU, MENU_PAID, POPUP, LINK, LINK_FREE, LINK_MEMBER, LINK_DATA};
    }

    static {
        DrawerURLObject[] drawerURLObjectArr$values = $values();
        $VALUES = drawerURLObjectArr$values;
        $ENTRIES = EnumEntriesKt.a(drawerURLObjectArr$values);
    }

    private DrawerURLObject(String str, int i, String str2) {
        this.value = str2;
    }

    public static EnumEntries<DrawerURLObject> getEntries() {
        return $ENTRIES;
    }

    public static DrawerURLObject valueOf(String str) {
        return (DrawerURLObject) Enum.valueOf(DrawerURLObject.class, str);
    }

    public static DrawerURLObject[] values() {
        return (DrawerURLObject[]) $VALUES.clone();
    }

    public final String getValue() {
        return this.value;
    }
}
