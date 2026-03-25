package com.kakao.talk.drawer.warehouse.model;

import Kp.b;
import Xv.g;
import android.os.Parcel;
import android.os.Parcelable;
import com.kakao.talk.drawer.warehouse.repository.api.response.ChatItem;
import cs.J;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ry0.C0989d;

/* JADX INFO: compiled from: WarehouseMeta.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u0000\n\u0002\b\u001f\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tB\u001b\b\u0016\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\fB\u001b\b\u0016\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\u000fJ\r\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\u0015¢\u0006\u0004\b\u001a\u0010\u001bJ.\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b \u0010\u001bJ\u001a\u0010#\u001a\u00020\u00102\b\u0010\"\u001a\u0004\u0018\u00010!HÖ\u0003¢\u0006\u0004\b#\u0010$R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u0010\u001fR\u0011\u00101\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\b0\u0010\u0012R\u0011\u00103\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\b2\u0010\u0012R\u0011\u00105\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\b4\u0010\u0012R\u0011\u00107\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\b6\u0010\u0012R\u0011\u00109\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\b8\u0010\u0012R\u0011\u0010;\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\b:\u0010\u0012R\u0011\u0010=\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\b<\u0010\u0012R\u0011\u0010?\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\b>\u0010\u0012¨\u0006@"}, d2 = {"Lcom/kakao/talk/drawer/warehouse/model/WarehouseMeta;", "Landroid/os/Parcelable;", "LXv/g;", "pageType", "", "chatId", "", "hostId", "<init>", "(LXv/g;JLjava/lang/String;)V", "Lcom/kakao/talk/drawer/warehouse/repository/api/response/ChatItem;", "chatItem", "(Lcom/kakao/talk/drawer/warehouse/repository/api/response/ChatItem;LXv/g;)V", "Lcs/J;", "infoEntity", "(Lcs/J;LXv/g;)V", "", "v", "()Z", "Landroid/os/Parcel;", "dest", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "a", "(LXv/g;JLjava/lang/String;)Lcom/kakao/talk/drawer/warehouse/model/WarehouseMeta;", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "C", "LXv/g;", "i", "()LXv/g;", "D", "J", "c", "()J", "E", "Ljava/lang/String;", "h", "l", "isChatRoom", "m", "isChatSide", "u", "isDetailPage", "x", "isSearchPage", "q", "isContentSelectPage", "w", "isMultiSelectPage", "k", "isChatDrawer", "j", "isChatData", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class WarehouseMeta implements Parcelable {
    public static final Parcelable.Creator<WarehouseMeta> CREATOR = new a();
    public static final int F = 0;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata and from toString */
    public final g pageType;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata and from toString */
    public final long chatId;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata and from toString */
    public final String hostId;

    /* JADX INFO: compiled from: WarehouseMeta.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a implements Parcelable.Creator<WarehouseMeta> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final WarehouseMeta createFromParcel(Parcel parcel) {
            Intrinsics.j(parcel, "parcel");
            return new WarehouseMeta(g.valueOf(parcel.readString()), parcel.readLong(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final WarehouseMeta[] newArray(int i) {
            return new WarehouseMeta[i];
        }
    }

    public WarehouseMeta(g gVar, long j, String str) {
        Intrinsics.j(gVar, "pageType");
        Intrinsics.j(str, "hostId");
        this.pageType = gVar;
        this.chatId = j;
        this.hostId = str;
    }

    public static /* synthetic */ WarehouseMeta b(WarehouseMeta warehouseMeta, g gVar, long j, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            gVar = warehouseMeta.pageType;
        }
        if ((i & 2) != 0) {
            j = warehouseMeta.chatId;
        }
        if ((i & 4) != 0) {
            str = warehouseMeta.hostId;
        }
        return warehouseMeta.a(gVar, j, str);
    }

    public final WarehouseMeta a(g pageType, long chatId, String hostId) {
        Intrinsics.j(pageType, "pageType");
        Intrinsics.j(hostId, "hostId");
        return new WarehouseMeta(pageType, chatId, hostId);
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final long getChatId() {
        return this.chatId;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WarehouseMeta)) {
            return false;
        }
        WarehouseMeta warehouseMeta = (WarehouseMeta) other;
        return this.pageType == warehouseMeta.pageType && this.chatId == warehouseMeta.chatId && Intrinsics.e(this.hostId, warehouseMeta.hostId);
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getHostId() {
        return this.hostId;
    }

    public int hashCode() {
        return (((this.pageType.hashCode() * 31) + Long.hashCode(this.chatId)) * 31) + this.hostId.hashCode();
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final g getPageType() {
        return this.pageType;
    }

    public final boolean j() {
        return l() || m() || k();
    }

    public final boolean k() {
        return this.pageType == g.CHAT_DRAWER;
    }

    public final boolean l() {
        return this.pageType == g.CHAT_ROOM;
    }

    public final boolean m() {
        return this.pageType == g.CHAT_SIDE;
    }

    public final boolean q() {
        return this.pageType == g.CONTENT_SELECT;
    }

    public String toString() {
        return "WarehouseMeta(pageType=" + this.pageType + ", chatId=" + this.chatId + ", hostId=" + this.hostId + ")";
    }

    public final boolean u() {
        return this.pageType == g.TEAM_DRAWER;
    }

    public final boolean v() {
        return C0989d.a(b.a).h(Long.parseLong(this.hostId));
    }

    public final boolean w() {
        return this.pageType == g.MULTI_SELECT;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.j(dest, "dest");
        dest.writeString(this.pageType.name());
        dest.writeLong(this.chatId);
        dest.writeString(this.hostId);
    }

    public final boolean x() {
        return this.pageType == g.SEARCH;
    }

    public /* synthetic */ WarehouseMeta(ChatItem chatItem, g gVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(chatItem, (i & 2) != 0 ? g.UNDEFINED : gVar);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WarehouseMeta(ChatItem chatItem, g gVar) {
        this(gVar, chatItem.getChatId(), chatItem.getHostId());
        Intrinsics.j(chatItem, "chatItem");
        Intrinsics.j(gVar, "pageType");
    }

    public /* synthetic */ WarehouseMeta(J j, g gVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, (i & 2) != 0 ? g.UNDEFINED : gVar);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WarehouseMeta(J j, g gVar) {
        this(gVar, j.getChatId(), j.getHostId());
        Intrinsics.j(j, "infoEntity");
        Intrinsics.j(gVar, "pageType");
    }
}
