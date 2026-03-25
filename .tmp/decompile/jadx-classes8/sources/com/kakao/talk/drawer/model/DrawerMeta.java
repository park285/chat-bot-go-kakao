package com.kakao.talk.drawer.model;

import Au.F;
import android.os.Parcel;
import android.os.Parcelable;
import jp.EnumC2843a;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DrawerMeta.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u0000\n\u0002\b4\b\u0087\b\u0018\u00002\u00020\u0001:\u0001QBI\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u0012¢\u0006\u0004\b\u0017\u0010\u0018JX\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u0018J\u001a\u0010 \u001a\u00020\u00022\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eHÖ\u0003¢\u0006\u0004\b \u0010!R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u0017\u0010\n\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b$\u00108\u001a\u0004\b9\u0010\u001cR\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b:\u0010#\u001a\u0004\b;\u0010%R\u0011\u0010<\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b4\u0010%R\u0011\u0010>\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b=\u0010%R\u0011\u0010@\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b?\u0010%R\u0011\u0010B\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\bA\u0010%R\u0011\u0010D\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\bC\u0010%R\u0011\u0010F\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\bE\u0010%R\u0011\u0010H\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\bG\u0010%R\u0011\u0010J\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\bI\u0010%R\u0011\u0010L\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\bK\u0010%R\u0011\u0010M\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b5\u0010%R\u0011\u0010N\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b&\u0010%R\u0011\u0010P\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\bO\u0010%¨\u0006R"}, d2 = {"Lcom/kakao/talk/drawer/model/DrawerMeta;", "Landroid/os/Parcelable;", "", "isPaid", "LAu/F;", "drawerType", "Lcom/kakao/talk/drawer/model/DrawerMeta$b;", "displayType", "", "threadId", "chatRoomId", "", "chatRoomType", "sendWithChatRoomInThread", "<init>", "(ZLAu/F;Lcom/kakao/talk/drawer/model/DrawerMeta$b;Ljava/lang/Long;JLjava/lang/String;Z)V", "Landroid/os/Parcel;", "dest", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "a", "(ZLAu/F;Lcom/kakao/talk/drawer/model/DrawerMeta$b;Ljava/lang/Long;JLjava/lang/String;Z)Lcom/kakao/talk/drawer/model/DrawerMeta;", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "C", "Z", "H", "()Z", "D", "LAu/F;", "j", "()LAu/F;", "E", "Lcom/kakao/talk/drawer/model/DrawerMeta$b;", "i", "()Lcom/kakao/talk/drawer/model/DrawerMeta$b;", "L", "(Lcom/kakao/talk/drawer/model/DrawerMeta$b;)V", "F", "Ljava/lang/Long;", "m", "()Ljava/lang/Long;", "G", "J", "c", "()J", "Ljava/lang/String;", "h", "I", "l", "isOpenChat", "u", "isDrawer", "w", "isDrawerHome", "x", "isDrawerSearch", "q", "isChatRoom", "v", "isDrawerBookmark", "K", "isServerApi", "k", "hasDrawerNavi", "z", "isFolderContents", "isSelectMode", "isMultiSelect", "A", "isFolderSelect", "b", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class DrawerMeta implements Parcelable {
    public static final Parcelable.Creator<DrawerMeta> CREATOR = new a();
    public static final int J = 8;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata and from toString */
    public final boolean isPaid;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata and from toString */
    public final F drawerType;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata and from toString */
    public b displayType;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata and from toString */
    public final Long threadId;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata and from toString */
    public final long chatRoomId;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata and from toString */
    public final String chatRoomType;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata and from toString */
    public final boolean sendWithChatRoomInThread;

    /* JADX INFO: compiled from: DrawerMeta.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a implements Parcelable.Creator<DrawerMeta> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final DrawerMeta createFromParcel(Parcel parcel) {
            boolean z;
            Intrinsics.j(parcel, "parcel");
            boolean z2 = false;
            if (parcel.readInt() != 0) {
                z = false;
                z2 = true;
            } else {
                z = false;
            }
            F fValueOf = F.valueOf(parcel.readString());
            b bVarValueOf = b.valueOf(parcel.readString());
            Long lValueOf = parcel.readInt() == 0 ? null : Long.valueOf(parcel.readLong());
            long j = parcel.readLong();
            boolean z3 = true;
            Long l = lValueOf;
            String string = parcel.readString();
            if (parcel.readInt() == 0) {
                z3 = z;
            }
            return new DrawerMeta(z2, fValueOf, bVarValueOf, l, j, string, z3);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final DrawerMeta[] newArray(int i) {
            return new DrawerMeta[i];
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: DrawerMeta.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/kakao/talk/drawer/model/DrawerMeta$b;", "", "<init>", "(Ljava/lang/String;I)V", "DrawerHome", "DrawerBookmark", "DrawerSearch", "DrawerChatRoom", "MultiSelect", "ChatRoom", "FolderContents", "FolderSelect", "DrivePicker", "DrawerPicker", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ b[] $VALUES;
        public static final b DrawerHome = new b("DrawerHome", 0);
        public static final b DrawerBookmark = new b("DrawerBookmark", 1);
        public static final b DrawerSearch = new b("DrawerSearch", 2);
        public static final b DrawerChatRoom = new b("DrawerChatRoom", 3);
        public static final b MultiSelect = new b("MultiSelect", 4);
        public static final b ChatRoom = new b("ChatRoom", 5);
        public static final b FolderContents = new b("FolderContents", 6);
        public static final b FolderSelect = new b("FolderSelect", 7);
        public static final b DrivePicker = new b("DrivePicker", 8);
        public static final b DrawerPicker = new b("DrawerPicker", 9);

        private static final /* synthetic */ b[] $values() {
            return new b[]{DrawerHome, DrawerBookmark, DrawerSearch, DrawerChatRoom, MultiSelect, ChatRoom, FolderContents, FolderSelect, DrivePicker, DrawerPicker};
        }

        static {
            b[] bVarArr$values = $values();
            $VALUES = bVarArr$values;
            $ENTRIES = EnumEntriesKt.a(bVarArr$values);
        }

        private b(String str, int i) {
        }

        public static EnumEntries<b> getEntries() {
            return $ENTRIES;
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) $VALUES.clone();
        }
    }

    public DrawerMeta(boolean z, F f, b bVar, Long l, long j, String str, boolean z2) {
        Intrinsics.j(f, "drawerType");
        Intrinsics.j(bVar, "displayType");
        Intrinsics.j(str, "chatRoomType");
        this.isPaid = z;
        this.drawerType = f;
        this.displayType = bVar;
        this.threadId = l;
        this.chatRoomId = j;
        this.chatRoomType = str;
        this.sendWithChatRoomInThread = z2;
    }

    public static /* synthetic */ DrawerMeta b(DrawerMeta drawerMeta, boolean z, F f, b bVar, Long l, long j, String str, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = drawerMeta.isPaid;
        }
        if ((i & 2) != 0) {
            f = drawerMeta.drawerType;
        }
        if ((i & 4) != 0) {
            bVar = drawerMeta.displayType;
        }
        if ((i & 8) != 0) {
            l = drawerMeta.threadId;
        }
        if ((i & 16) != 0) {
            j = drawerMeta.chatRoomId;
        }
        if ((i & 32) != 0) {
            str = drawerMeta.chatRoomType;
        }
        if ((i & 64) != 0) {
            z2 = drawerMeta.sendWithChatRoomInThread;
        }
        long j2 = j;
        b bVar2 = bVar;
        Long l2 = l;
        return drawerMeta.a(z, f, bVar2, l2, j2, str, z2);
    }

    public final boolean A() {
        return this.displayType == b.FolderSelect;
    }

    public final boolean D() {
        b bVar = this.displayType;
        return bVar == b.MultiSelect || bVar == b.DrivePicker;
    }

    public final boolean G() {
        if (q()) {
            return Intrinsics.e(this.chatRoomType, EnumC2843a.OpenDirect.getValue()) || Intrinsics.e(this.chatRoomType, EnumC2843a.OpenMulti.getValue());
        }
        return false;
    }

    /* JADX INFO: renamed from: H, reason: from getter */
    public final boolean getIsPaid() {
        return this.isPaid;
    }

    public final boolean J() {
        b bVar = this.displayType;
        return bVar == b.FolderSelect || bVar == b.DrivePicker || bVar == b.DrawerPicker;
    }

    public final boolean K() {
        return (this.isPaid && (w() || x() || z() || J() || D())) || this.drawerType == F.MEMO;
    }

    public final void L(b bVar) {
        Intrinsics.j(bVar, "<set-?>");
        this.displayType = bVar;
    }

    public final DrawerMeta a(boolean isPaid, F drawerType, b displayType, Long threadId, long chatRoomId, String chatRoomType, boolean sendWithChatRoomInThread) {
        Intrinsics.j(drawerType, "drawerType");
        Intrinsics.j(displayType, "displayType");
        Intrinsics.j(chatRoomType, "chatRoomType");
        return new DrawerMeta(isPaid, drawerType, displayType, threadId, chatRoomId, chatRoomType, sendWithChatRoomInThread);
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final long getChatRoomId() {
        return this.chatRoomId;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DrawerMeta)) {
            return false;
        }
        DrawerMeta drawerMeta = (DrawerMeta) other;
        return this.isPaid == drawerMeta.isPaid && this.drawerType == drawerMeta.drawerType && this.displayType == drawerMeta.displayType && Intrinsics.e(this.threadId, drawerMeta.threadId) && this.chatRoomId == drawerMeta.chatRoomId && Intrinsics.e(this.chatRoomType, drawerMeta.chatRoomType) && this.sendWithChatRoomInThread == drawerMeta.sendWithChatRoomInThread;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getChatRoomType() {
        return this.chatRoomType;
    }

    public int hashCode() {
        int iHashCode = ((((Boolean.hashCode(this.isPaid) * 31) + this.drawerType.hashCode()) * 31) + this.displayType.hashCode()) * 31;
        Long l = this.threadId;
        return ((((((iHashCode + (l == null ? 0 : l.hashCode())) * 31) + Long.hashCode(this.chatRoomId)) * 31) + this.chatRoomType.hashCode()) * 31) + Boolean.hashCode(this.sendWithChatRoomInThread);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final b getDisplayType() {
        return this.displayType;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final F getDrawerType() {
        return this.drawerType;
    }

    public final boolean k() {
        b bVar;
        return (w() || (bVar = this.displayType) == b.DrivePicker || bVar == b.DrawerPicker) && this.drawerType != F.MEMO;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final boolean getSendWithChatRoomInThread() {
        return this.sendWithChatRoomInThread;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final Long getThreadId() {
        return this.threadId;
    }

    public final boolean q() {
        b bVar = this.displayType;
        return bVar == b.ChatRoom || bVar == b.DrawerChatRoom;
    }

    public String toString() {
        return "DrawerMeta(isPaid=" + this.isPaid + ", drawerType=" + this.drawerType + ", displayType=" + this.displayType + ", threadId=" + this.threadId + ", chatRoomId=" + this.chatRoomId + ", chatRoomType=" + this.chatRoomType + ", sendWithChatRoomInThread=" + this.sendWithChatRoomInThread + ")";
    }

    public final boolean u() {
        return this.displayType != b.ChatRoom;
    }

    public final boolean v() {
        return !this.isPaid && this.displayType == b.DrawerBookmark;
    }

    public final boolean w() {
        b bVar = this.displayType;
        return bVar == b.DrawerHome || bVar == b.DrawerBookmark;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.j(dest, "dest");
        dest.writeInt(this.isPaid ? 1 : 0);
        dest.writeString(this.drawerType.name());
        dest.writeString(this.displayType.name());
        Long l = this.threadId;
        if (l == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l.longValue());
        }
        dest.writeLong(this.chatRoomId);
        dest.writeString(this.chatRoomType);
        dest.writeInt(this.sendWithChatRoomInThread ? 1 : 0);
    }

    public final boolean x() {
        return this.displayType == b.DrawerSearch;
    }

    public final boolean z() {
        return this.displayType == b.FolderContents;
    }

    public /* synthetic */ DrawerMeta(boolean z, F f, b bVar, Long l, long j, String str, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, f, bVar, (i & 8) != 0 ? null : l, (i & 16) != 0 ? -1L : j, (i & 32) != 0 ? "" : str, (i & 64) != 0 ? false : z2);
    }
}
