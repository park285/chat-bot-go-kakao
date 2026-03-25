package Yt;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Yt.c, reason: from toString */
/* JADX INFO: compiled from: ExpiringChatRoomListItemInfo.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0018\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u0010R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0017\u0010\u001bR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0015\u001a\u0004\b\u001c\u0010\u000eR\u0017\u0010\t\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u001a\u001a\u0004\b\u0014\u0010\u001bR\u0017\u0010\n\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001a\u001a\u0004\b\u001d\u0010\u001b¨\u0006\u001e"}, d2 = {"LYt/c;", "", "", "title", "", "lastNotificationTimeSecond", "", "hasNew", "message", "enablePush", "isHide", "<init>", "(Ljava/lang/String;IZLjava/lang/String;ZZ)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "e", "b", "I", "c", "Z", "()Z", "d", "f", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ExpiringChatRoomListItemInfo {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final String title;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final int lastNotificationTimeSecond;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final boolean hasNew;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final String message;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final boolean enablePush;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    public final boolean isHide;

    public ExpiringChatRoomListItemInfo(String str, int i, boolean z, String str2, boolean z2, boolean z3) {
        Intrinsics.j(str, "title");
        Intrinsics.j(str2, "message");
        this.title = str;
        this.lastNotificationTimeSecond = i;
        this.hasNew = z;
        this.message = str2;
        this.enablePush = z2;
        this.isHide = z3;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final boolean getEnablePush() {
        return this.enablePush;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getHasNew() {
        return this.hasNew;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getLastNotificationTimeSecond() {
        return this.lastNotificationTimeSecond;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExpiringChatRoomListItemInfo)) {
            return false;
        }
        ExpiringChatRoomListItemInfo expiringChatRoomListItemInfo = (ExpiringChatRoomListItemInfo) other;
        return Intrinsics.e(this.title, expiringChatRoomListItemInfo.title) && this.lastNotificationTimeSecond == expiringChatRoomListItemInfo.lastNotificationTimeSecond && this.hasNew == expiringChatRoomListItemInfo.hasNew && Intrinsics.e(this.message, expiringChatRoomListItemInfo.message) && this.enablePush == expiringChatRoomListItemInfo.enablePush && this.isHide == expiringChatRoomListItemInfo.isHide;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final boolean getIsHide() {
        return this.isHide;
    }

    public int hashCode() {
        return (((((((((this.title.hashCode() * 31) + Integer.hashCode(this.lastNotificationTimeSecond)) * 31) + Boolean.hashCode(this.hasNew)) * 31) + this.message.hashCode()) * 31) + Boolean.hashCode(this.enablePush)) * 31) + Boolean.hashCode(this.isHide);
    }

    public String toString() {
        return "ExpiringChatRoomListItemInfo(title=" + this.title + ", lastNotificationTimeSecond=" + this.lastNotificationTimeSecond + ", hasNew=" + this.hasNew + ", message=" + this.message + ", enablePush=" + this.enablePush + ", isHide=" + this.isHide + ")";
    }
}
