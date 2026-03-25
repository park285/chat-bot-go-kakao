package com.kakao.talk.drawer.routing;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: DrawerRouteParams.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, d2 = {"Lcom/kakao/talk/drawer/routing/DrawerURLType;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "NOT_USED", "GENERAL", "BACKUP", "EXPIRING", "STORAGE", "ENOUGH", "CHANGE", "VOICE", "FULL", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DrawerURLType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ DrawerURLType[] $VALUES;
    private final String value;
    public static final DrawerURLType NOT_USED = new DrawerURLType("NOT_USED", 0, "");
    public static final DrawerURLType GENERAL = new DrawerURLType("GENERAL", 1, "general");
    public static final DrawerURLType BACKUP = new DrawerURLType("BACKUP", 2, "backup");
    public static final DrawerURLType EXPIRING = new DrawerURLType("EXPIRING", 3, "expiring");
    public static final DrawerURLType STORAGE = new DrawerURLType("STORAGE", 4, "storage");
    public static final DrawerURLType ENOUGH = new DrawerURLType("ENOUGH", 5, "enough");
    public static final DrawerURLType CHANGE = new DrawerURLType("CHANGE", 6, "change");
    public static final DrawerURLType VOICE = new DrawerURLType("VOICE", 7, "voice");
    public static final DrawerURLType FULL = new DrawerURLType("FULL", 8, "full");

    private static final /* synthetic */ DrawerURLType[] $values() {
        return new DrawerURLType[]{NOT_USED, GENERAL, BACKUP, EXPIRING, STORAGE, ENOUGH, CHANGE, VOICE, FULL};
    }

    static {
        DrawerURLType[] drawerURLTypeArr$values = $values();
        $VALUES = drawerURLTypeArr$values;
        $ENTRIES = EnumEntriesKt.a(drawerURLTypeArr$values);
    }

    private DrawerURLType(String str, int i, String str2) {
        this.value = str2;
    }

    public static EnumEntries<DrawerURLType> getEntries() {
        return $ENTRIES;
    }

    public static DrawerURLType valueOf(String str) {
        return (DrawerURLType) Enum.valueOf(DrawerURLType.class, str);
    }

    public static DrawerURLType[] values() {
        return (DrawerURLType[]) $VALUES.clone();
    }

    public final String getValue() {
        return this.value;
    }
}
