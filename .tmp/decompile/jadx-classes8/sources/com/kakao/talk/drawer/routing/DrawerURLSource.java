package com.kakao.talk.drawer.routing;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: DrawerRouteParams.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/kakao/talk/drawer/routing/DrawerURLSource;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "NOT_USED", "KAKAOTALK", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DrawerURLSource {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ DrawerURLSource[] $VALUES;
    private final String value;
    public static final DrawerURLSource NOT_USED = new DrawerURLSource("NOT_USED", 0, "");
    public static final DrawerURLSource KAKAOTALK = new DrawerURLSource("KAKAOTALK", 1, "kakaotalk");

    private static final /* synthetic */ DrawerURLSource[] $values() {
        return new DrawerURLSource[]{NOT_USED, KAKAOTALK};
    }

    static {
        DrawerURLSource[] drawerURLSourceArr$values = $values();
        $VALUES = drawerURLSourceArr$values;
        $ENTRIES = EnumEntriesKt.a(drawerURLSourceArr$values);
    }

    private DrawerURLSource(String str, int i, String str2) {
        this.value = str2;
    }

    public static EnumEntries<DrawerURLSource> getEntries() {
        return $ENTRIES;
    }

    public static DrawerURLSource valueOf(String str) {
        return (DrawerURLSource) Enum.valueOf(DrawerURLSource.class, str);
    }

    public static DrawerURLSource[] values() {
        return (DrawerURLSource[]) $VALUES.clone();
    }

    public final String getValue() {
        return this.value;
    }
}
