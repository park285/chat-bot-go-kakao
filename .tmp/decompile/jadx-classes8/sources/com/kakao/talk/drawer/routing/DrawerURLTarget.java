package com.kakao.talk.drawer.routing;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import ry0.C0710j;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: DrawerRouteParams.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/kakao/talk/drawer/routing/DrawerURLTarget;", "", "value", "", "host", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getValue", "()Ljava/lang/String;", "getHost", "PRODUCT", "SUBSCRIPTION", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DrawerURLTarget {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ DrawerURLTarget[] $VALUES;
    public static final DrawerURLTarget PRODUCT = new DrawerURLTarget("PRODUCT", 0, "product", C0710j.M0);
    public static final DrawerURLTarget SUBSCRIPTION = new DrawerURLTarget("SUBSCRIPTION", 1, "subscription", C0710j.Y0);
    private final String host;
    private final String value;

    private static final /* synthetic */ DrawerURLTarget[] $values() {
        return new DrawerURLTarget[]{PRODUCT, SUBSCRIPTION};
    }

    static {
        DrawerURLTarget[] drawerURLTargetArr$values = $values();
        $VALUES = drawerURLTargetArr$values;
        $ENTRIES = EnumEntriesKt.a(drawerURLTargetArr$values);
    }

    private DrawerURLTarget(String str, int i, String str2, String str3) {
        this.value = str2;
        this.host = str3;
    }

    public static EnumEntries<DrawerURLTarget> getEntries() {
        return $ENTRIES;
    }

    public static DrawerURLTarget valueOf(String str) {
        return (DrawerURLTarget) Enum.valueOf(DrawerURLTarget.class, str);
    }

    public static DrawerURLTarget[] values() {
        return (DrawerURLTarget[]) $VALUES.clone();
    }

    public final String getHost() {
        return this.host;
    }

    public final String getValue() {
        return this.value;
    }
}
