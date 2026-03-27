package com.kakao.talk.drawer.repository;

import Au.F;
import Au.M;
import android.os.Parcel;
import android.os.Parcelable;
import com.kakao.talk.drawer.model.DrawerKey;
import com.kakao.talk.drawer.model.FolderSort;
import iq.EnumC2825b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DrawerQuery.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0005\u001a\u0012\u0016\u001c\u001dB#\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\u0082\u0001\u0002\u001e\u001f¨\u0006 "}, d2 = {"Lcom/kakao/talk/drawer/repository/DrawerQuery;", "Landroid/os/Parcelable;", "Lcom/kakao/talk/drawer/repository/DrawerQuery$c;", "type", "LAu/F;", "drawerType", "Lcom/kakao/talk/drawer/repository/DrawerQuery$b;", "order", "<init>", "(Lcom/kakao/talk/drawer/repository/DrawerQuery$c;LAu/F;Lcom/kakao/talk/drawer/repository/DrawerQuery$b;)V", "", "toString", "()Ljava/lang/String;", "", "h", "()Z", "C", "Lcom/kakao/talk/drawer/repository/DrawerQuery$c;", "c", "()Lcom/kakao/talk/drawer/repository/DrawerQuery$c;", "D", "LAu/F;", "a", "()LAu/F;", "E", "Lcom/kakao/talk/drawer/repository/DrawerQuery$b;", "b", "()Lcom/kakao/talk/drawer/repository/DrawerQuery$b;", "DrawerLocalQuery", "DrawerServerQuery", "Lcom/kakao/talk/drawer/repository/DrawerQuery$DrawerLocalQuery;", "Lcom/kakao/talk/drawer/repository/DrawerQuery$DrawerServerQuery;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class DrawerQuery implements Parcelable {

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public final c type;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public final F drawerType;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public final b order;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: DrawerQuery.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/kakao/talk/drawer/repository/DrawerQuery$b;", "", "<init>", "(Ljava/lang/String;I)V", "ASC", "DESC", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ b[] $VALUES;
        public static final b ASC = new b("ASC", 0);
        public static final b DESC = new b("DESC", 1);

        private static final /* synthetic */ b[] $values() {
            return new b[]{ASC, DESC};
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

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: DrawerQuery.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lcom/kakao/talk/drawer/repository/DrawerQuery$c;", "", "<init>", "(Ljava/lang/String;I)V", "All", "Bookmark", "ChatRoom", "Leave", "User", "Date", "Keyword", "Folder", "FolderKeyword", "FolderContents", "Local", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ c[] $VALUES;
        public static final c All = new c("All", 0);
        public static final c Bookmark = new c("Bookmark", 1);
        public static final c ChatRoom = new c("ChatRoom", 2);
        public static final c Leave = new c("Leave", 3);
        public static final c User = new c("User", 4);
        public static final c Date = new c("Date", 5);
        public static final c Keyword = new c("Keyword", 6);
        public static final c Folder = new c("Folder", 7);
        public static final c FolderKeyword = new c("FolderKeyword", 8);
        public static final c FolderContents = new c("FolderContents", 9);
        public static final c Local = new c("Local", 10);

        private static final /* synthetic */ c[] $values() {
            return new c[]{All, Bookmark, ChatRoom, Leave, User, Date, Keyword, Folder, FolderKeyword, FolderContents, Local};
        }

        static {
            c[] cVarArr$values = $values();
            $VALUES = cVarArr$values;
            $ENTRIES = EnumEntriesKt.a(cVarArr$values);
        }

        private c(String str, int i) {
        }

        public static EnumEntries<c> getEntries() {
            return $ENTRIES;
        }

        public static c valueOf(String str) {
            return (c) Enum.valueOf(c.class, str);
        }

        public static c[] values() {
            return (c[]) $VALUES.clone();
        }
    }

    /* JADX INFO: compiled from: DrawerQuery.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class d {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[c.values().length];
            try {
                iArr[c.User.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[c.Keyword.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[c.Date.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    public /* synthetic */ DrawerQuery(c cVar, F f, b bVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(cVar, f, bVar);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public F getDrawerType() {
        return this.drawerType;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public b getOrder() {
        return this.order;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public c getType() {
        return this.type;
    }

    public final boolean h() {
        if (!(this instanceof DrawerServerQuery)) {
            return false;
        }
        int i = d.a[((DrawerServerQuery) this).getType().ordinal()];
        return i == 1 || i == 2 || i == 3;
    }

    public String toString() {
        return "DrawerQuery type: " + getType() + ", drawerType: " + getDrawerType() + ", order: " + getOrder();
    }

    /* JADX INFO: compiled from: DrawerQuery.kt */
    @Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001b\b\u0087\b\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\f¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\f¢\u0006\u0004\b\u0018\u0010\u0019J^\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\b\u0002\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u0019J\u001a\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u001fHÖ\u0003¢\u0006\u0004\b\"\u0010#R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u0017\u0010\u000b\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b4\u00104\u001a\u0004\b5\u00106R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b7\u00100\u001a\u0004\b8\u0010\u0019R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010\u001d¨\u0006<"}, d2 = {"Lcom/kakao/talk/drawer/repository/DrawerQuery$DrawerLocalQuery;", "Lcom/kakao/talk/drawer/repository/DrawerQuery;", "Lcom/kakao/talk/drawer/repository/DrawerQuery$c;", "type", "LAu/F;", "drawerType", "Lcom/kakao/talk/drawer/repository/DrawerQuery$b;", "order", "", "", "chatRoomIds", "userId", "", "date", "", "keyword", "<init>", "(Lcom/kakao/talk/drawer/repository/DrawerQuery$c;LAu/F;Lcom/kakao/talk/drawer/repository/DrawerQuery$b;Ljava/util/List;JILjava/lang/String;)V", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "i", "(Lcom/kakao/talk/drawer/repository/DrawerQuery$c;LAu/F;Lcom/kakao/talk/drawer/repository/DrawerQuery$b;Ljava/util/List;JILjava/lang/String;)Lcom/kakao/talk/drawer/repository/DrawerQuery$DrawerLocalQuery;", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "F", "Lcom/kakao/talk/drawer/repository/DrawerQuery$c;", "c", "()Lcom/kakao/talk/drawer/repository/DrawerQuery$c;", "G", "LAu/F;", "a", "()LAu/F;", "H", "Lcom/kakao/talk/drawer/repository/DrawerQuery$b;", "b", "()Lcom/kakao/talk/drawer/repository/DrawerQuery$b;", "I", "Ljava/util/List;", "k", "()Ljava/util/List;", "J", "q", "()J", "K", "l", "L", "Ljava/lang/String;", "m", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class DrawerLocalQuery extends DrawerQuery {
        public static final Parcelable.Creator<DrawerLocalQuery> CREATOR = new a();

        /* JADX INFO: renamed from: F, reason: from kotlin metadata and from toString */
        public final c type;

        /* JADX INFO: renamed from: G, reason: from kotlin metadata and from toString */
        public final F drawerType;

        /* JADX INFO: renamed from: H, reason: from kotlin metadata and from toString */
        public final b order;

        /* JADX INFO: renamed from: I, reason: from kotlin metadata and from toString */
        public final List<Long> chatRoomIds;

        /* JADX INFO: renamed from: J, reason: from kotlin metadata and from toString */
        public final long userId;

        /* JADX INFO: renamed from: K, reason: from kotlin metadata and from toString */
        public final int date;

        /* JADX INFO: renamed from: L, reason: from kotlin metadata and from toString */
        public final String keyword;

        /* JADX INFO: compiled from: DrawerQuery.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a implements Parcelable.Creator<DrawerLocalQuery> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final DrawerLocalQuery createFromParcel(Parcel parcel) {
                Intrinsics.j(parcel, "parcel");
                c cVarValueOf = c.valueOf(parcel.readString());
                F fValueOf = F.valueOf(parcel.readString());
                b bVarValueOf = b.valueOf(parcel.readString());
                int i = parcel.readInt();
                ArrayList arrayList = new ArrayList(i);
                int i2 = 0;
                while (true) {
                    long j = parcel.readLong();
                    if (i2 == i) {
                        return new DrawerLocalQuery(cVarValueOf, fValueOf, bVarValueOf, arrayList, j, parcel.readInt(), parcel.readString());
                    }
                    arrayList.add(Long.valueOf(j));
                    i2++;
                }
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DrawerLocalQuery[] newArray(int i) {
                return new DrawerLocalQuery[i];
            }
        }

        public /* synthetic */ DrawerLocalQuery(c cVar, F f, b bVar, List list, long j, int i, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(cVar, f, (i2 & 4) != 0 ? b.DESC : bVar, list, (i2 & 16) != 0 ? -1L : j, (i2 & 32) != 0 ? -1 : i, (i2 & 64) != 0 ? null : str);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ DrawerLocalQuery j(DrawerLocalQuery drawerLocalQuery, c cVar, F f, b bVar, List list, long j, int i, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                cVar = drawerLocalQuery.type;
            }
            if ((i2 & 2) != 0) {
                f = drawerLocalQuery.drawerType;
            }
            if ((i2 & 4) != 0) {
                bVar = drawerLocalQuery.order;
            }
            if ((i2 & 8) != 0) {
                list = drawerLocalQuery.chatRoomIds;
            }
            if ((i2 & 16) != 0) {
                j = drawerLocalQuery.userId;
            }
            if ((i2 & 32) != 0) {
                i = drawerLocalQuery.date;
            }
            if ((i2 & 64) != 0) {
                str = drawerLocalQuery.keyword;
            }
            long j2 = j;
            b bVar2 = bVar;
            List list2 = list;
            return drawerLocalQuery.i(cVar, f, bVar2, list2, j2, i, str);
        }

        @Override // com.kakao.talk.drawer.repository.DrawerQuery
        /* JADX INFO: renamed from: a, reason: from getter */
        public F getDrawerType() {
            return this.drawerType;
        }

        @Override // com.kakao.talk.drawer.repository.DrawerQuery
        /* JADX INFO: renamed from: b, reason: from getter */
        public b getOrder() {
            return this.order;
        }

        @Override // com.kakao.talk.drawer.repository.DrawerQuery
        /* JADX INFO: renamed from: c, reason: from getter */
        public c getType() {
            return this.type;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DrawerLocalQuery)) {
                return false;
            }
            DrawerLocalQuery drawerLocalQuery = (DrawerLocalQuery) other;
            return this.type == drawerLocalQuery.type && this.drawerType == drawerLocalQuery.drawerType && this.order == drawerLocalQuery.order && Intrinsics.e(this.chatRoomIds, drawerLocalQuery.chatRoomIds) && this.userId == drawerLocalQuery.userId && this.date == drawerLocalQuery.date && Intrinsics.e(this.keyword, drawerLocalQuery.keyword);
        }

        public int hashCode() {
            int iHashCode = ((((((((((this.type.hashCode() * 31) + this.drawerType.hashCode()) * 31) + this.order.hashCode()) * 31) + this.chatRoomIds.hashCode()) * 31) + Long.hashCode(this.userId)) * 31) + Integer.hashCode(this.date)) * 31;
            String str = this.keyword;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public final DrawerLocalQuery i(c type, F drawerType, b order, List<Long> chatRoomIds, long userId, int date, String keyword) {
            Intrinsics.j(type, "type");
            Intrinsics.j(drawerType, "drawerType");
            Intrinsics.j(order, "order");
            Intrinsics.j(chatRoomIds, "chatRoomIds");
            return new DrawerLocalQuery(type, drawerType, order, chatRoomIds, userId, date, keyword);
        }

        public final List<Long> k() {
            return this.chatRoomIds;
        }

        /* JADX INFO: renamed from: l, reason: from getter */
        public final int getDate() {
            return this.date;
        }

        /* JADX INFO: renamed from: m, reason: from getter */
        public final String getKeyword() {
            return this.keyword;
        }

        /* JADX INFO: renamed from: q, reason: from getter */
        public final long getUserId() {
            return this.userId;
        }

        @Override // com.kakao.talk.drawer.repository.DrawerQuery
        public String toString() {
            return "DrawerLocalQuery(type=" + this.type + ", drawerType=" + this.drawerType + ", order=" + this.order + ", chatRoomIds=" + this.chatRoomIds + ", userId=" + this.userId + ", date=" + this.date + ", keyword=" + this.keyword + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.j(dest, "dest");
            dest.writeString(this.type.name());
            dest.writeString(this.drawerType.name());
            dest.writeString(this.order.name());
            List<Long> list = this.chatRoomIds;
            dest.writeInt(list.size());
            Iterator<Long> it = list.iterator();
            while (it.hasNext()) {
                dest.writeLong(it.next().longValue());
            }
            dest.writeLong(this.userId);
            dest.writeInt(this.date);
            dest.writeString(this.keyword);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DrawerLocalQuery(c cVar, F f, b bVar, List<Long> list, long j, int i, String str) {
            super(cVar, f, bVar, null);
            Intrinsics.j(cVar, "type");
            Intrinsics.j(f, "drawerType");
            Intrinsics.j(bVar, "order");
            Intrinsics.j(list, "chatRoomIds");
            this.type = cVar;
            this.drawerType = f;
            this.order = bVar;
            this.chatRoomIds = list;
            this.userId = j;
            this.date = i;
            this.keyword = str;
        }
    }

    /* JADX INFO: compiled from: DrawerQuery.kt */
    @Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b-\b\u0087\b\u0018\u00002\u00020\u0001B\u0099\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0014\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\t¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\t¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b#\u0010 J\u001a\u0010&\u001a\u00020\u00142\b\u0010%\u001a\u0004\u0018\u00010$HÖ\u0003¢\u0006\u0004\b&\u0010'R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b4\u00101\u001a\u0004\b5\u00103R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010\"R\u0019\u0010\r\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b=\u0010;\u001a\u0004\b>\u0010\"R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b?\u0010;\u001a\u0004\b@\u0010\"R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bC\u0010DR\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bG\u0010HR\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\bI\u0010;\u001a\u0004\bJ\u0010\"R\u0017\u0010\u0015\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\bK\u0010L\u001a\u0004\bM\u0010NR\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\bO\u00101\u001a\u0004\bP\u00103¨\u0006Q"}, d2 = {"Lcom/kakao/talk/drawer/repository/DrawerQuery$DrawerServerQuery;", "Lcom/kakao/talk/drawer/repository/DrawerQuery;", "Lcom/kakao/talk/drawer/repository/DrawerQuery$c;", "type", "LAu/F;", "drawerType", "", "chatRoomId", "userId", "", "date", "", "keyword", "labelId", "labelType", "LAu/M;", "folderType", "Lcom/kakao/talk/drawer/model/FolderSort;", "folderSort", "folderId", "", "joined", "offset", "<init>", "(Lcom/kakao/talk/drawer/repository/DrawerQuery$c;LAu/F;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LAu/M;Lcom/kakao/talk/drawer/model/FolderSort;Ljava/lang/String;ZLjava/lang/Long;)V", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "F", "Lcom/kakao/talk/drawer/repository/DrawerQuery$c;", "c", "()Lcom/kakao/talk/drawer/repository/DrawerQuery$c;", "G", "LAu/F;", "a", "()LAu/F;", "H", "Ljava/lang/Long;", "i", "()Ljava/lang/Long;", "I", "z", "J", "Ljava/lang/Integer;", "j", "()Ljava/lang/Integer;", "K", "Ljava/lang/String;", "u", "L", "v", "M", "w", "N", "LAu/M;", "m", "()LAu/M;", "O", "Lcom/kakao/talk/drawer/model/FolderSort;", "l", "()Lcom/kakao/talk/drawer/model/FolderSort;", "P", "k", "Q", "Z", "q", "()Z", "R", "x", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class DrawerServerQuery extends DrawerQuery {
        public static final Parcelable.Creator<DrawerServerQuery> CREATOR = new a();

        /* JADX INFO: renamed from: F, reason: from kotlin metadata and from toString */
        public final c type;

        /* JADX INFO: renamed from: G, reason: from kotlin metadata and from toString */
        public final F drawerType;

        /* JADX INFO: renamed from: H, reason: from kotlin metadata and from toString */
        public final Long chatRoomId;

        /* JADX INFO: renamed from: I, reason: from kotlin metadata and from toString */
        public final Long userId;

        /* JADX INFO: renamed from: J, reason: from kotlin metadata and from toString */
        public final Integer date;

        /* JADX INFO: renamed from: K, reason: from kotlin metadata and from toString */
        public final String keyword;

        /* JADX INFO: renamed from: L, reason: from kotlin metadata and from toString */
        public final String labelId;

        /* JADX INFO: renamed from: M, reason: from kotlin metadata and from toString */
        public final String labelType;

        /* JADX INFO: renamed from: N, reason: from kotlin metadata and from toString */
        public final M folderType;

        /* JADX INFO: renamed from: O, reason: from kotlin metadata and from toString */
        public final FolderSort folderSort;

        /* JADX INFO: renamed from: P, reason: from kotlin metadata and from toString */
        public final String folderId;

        /* JADX INFO: renamed from: Q, reason: from kotlin metadata and from toString */
        public final boolean joined;

        /* JADX INFO: renamed from: R, reason: from kotlin metadata and from toString */
        public final Long offset;

        /* JADX INFO: compiled from: DrawerQuery.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a implements Parcelable.Creator<DrawerServerQuery> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final DrawerServerQuery createFromParcel(Parcel parcel) {
                Intrinsics.j(parcel, "parcel");
                return new DrawerServerQuery(c.valueOf(parcel.readString()), F.valueOf(parcel.readString()), parcel.readInt() == 0 ? null : Long.valueOf(parcel.readLong()), parcel.readInt() == 0 ? null : Long.valueOf(parcel.readLong()), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : M.valueOf(parcel.readString()), parcel.readInt() == 0 ? null : FolderSort.CREATOR.createFromParcel(parcel), parcel.readString(), parcel.readInt() != 0, parcel.readInt() != 0 ? Long.valueOf(parcel.readLong()) : null);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DrawerServerQuery[] newArray(int i) {
                return new DrawerServerQuery[i];
            }
        }

        public /* synthetic */ DrawerServerQuery(c cVar, F f, Long l, Long l2, Integer num, String str, String str2, String str3, M m, FolderSort folderSort, String str4, boolean z, Long l3, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(cVar, f, (i & 4) != 0 ? null : l, (i & 8) != 0 ? null : l2, (i & 16) != 0 ? null : num, (i & 32) != 0 ? null : str, (i & 64) != 0 ? null : str2, (i & EnumC2825b.GCM_TAG_BITS_LENGTH) != 0 ? null : str3, (i & 256) != 0 ? M.UNDEFINED : m, (i & 512) != 0 ? null : folderSort, (i & 1024) != 0 ? null : str4, (i & 2048) != 0 ? true : z, (i & 4096) != 0 ? null : l3);
        }

        @Override // com.kakao.talk.drawer.repository.DrawerQuery
        /* JADX INFO: renamed from: a, reason: from getter */
        public F getDrawerType() {
            return this.drawerType;
        }

        @Override // com.kakao.talk.drawer.repository.DrawerQuery
        /* JADX INFO: renamed from: c, reason: from getter */
        public c getType() {
            return this.type;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DrawerServerQuery)) {
                return false;
            }
            DrawerServerQuery drawerServerQuery = (DrawerServerQuery) other;
            return this.type == drawerServerQuery.type && this.drawerType == drawerServerQuery.drawerType && Intrinsics.e(this.chatRoomId, drawerServerQuery.chatRoomId) && Intrinsics.e(this.userId, drawerServerQuery.userId) && Intrinsics.e(this.date, drawerServerQuery.date) && Intrinsics.e(this.keyword, drawerServerQuery.keyword) && Intrinsics.e(this.labelId, drawerServerQuery.labelId) && Intrinsics.e(this.labelType, drawerServerQuery.labelType) && this.folderType == drawerServerQuery.folderType && this.folderSort == drawerServerQuery.folderSort && Intrinsics.e(this.folderId, drawerServerQuery.folderId) && this.joined == drawerServerQuery.joined && Intrinsics.e(this.offset, drawerServerQuery.offset);
        }

        public int hashCode() {
            int iHashCode = ((this.type.hashCode() * 31) + this.drawerType.hashCode()) * 31;
            Long l = this.chatRoomId;
            int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
            Long l2 = this.userId;
            int iHashCode3 = (iHashCode2 + (l2 == null ? 0 : l2.hashCode())) * 31;
            Integer num = this.date;
            int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
            String str = this.keyword;
            int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.labelId;
            int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.labelType;
            int iHashCode7 = (iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31;
            M m = this.folderType;
            int iHashCode8 = (iHashCode7 + (m == null ? 0 : m.hashCode())) * 31;
            FolderSort folderSort = this.folderSort;
            int iHashCode9 = (iHashCode8 + (folderSort == null ? 0 : folderSort.hashCode())) * 31;
            String str4 = this.folderId;
            int iHashCode10 = (((iHashCode9 + (str4 == null ? 0 : str4.hashCode())) * 31) + Boolean.hashCode(this.joined)) * 31;
            Long l3 = this.offset;
            return iHashCode10 + (l3 != null ? l3.hashCode() : 0);
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final Long getChatRoomId() {
            return this.chatRoomId;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final Integer getDate() {
            return this.date;
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final String getFolderId() {
            return this.folderId;
        }

        /* JADX INFO: renamed from: l, reason: from getter */
        public final FolderSort getFolderSort() {
            return this.folderSort;
        }

        /* JADX INFO: renamed from: m, reason: from getter */
        public final M getFolderType() {
            return this.folderType;
        }

        /* JADX INFO: renamed from: q, reason: from getter */
        public final boolean getJoined() {
            return this.joined;
        }

        @Override // com.kakao.talk.drawer.repository.DrawerQuery
        public String toString() {
            return "DrawerServerQuery(type=" + this.type + ", drawerType=" + this.drawerType + ", chatRoomId=" + this.chatRoomId + ", userId=" + this.userId + ", date=" + this.date + ", keyword=" + this.keyword + ", labelId=" + this.labelId + ", labelType=" + this.labelType + ", folderType=" + this.folderType + ", folderSort=" + this.folderSort + ", folderId=" + this.folderId + ", joined=" + this.joined + ", offset=" + this.offset + ")";
        }

        /* JADX INFO: renamed from: u, reason: from getter */
        public final String getKeyword() {
            return this.keyword;
        }

        /* JADX INFO: renamed from: v, reason: from getter */
        public final String getLabelId() {
            return this.labelId;
        }

        /* JADX INFO: renamed from: w, reason: from getter */
        public final String getLabelType() {
            return this.labelType;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.j(dest, "dest");
            dest.writeString(this.type.name());
            dest.writeString(this.drawerType.name());
            Long l = this.chatRoomId;
            if (l == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                dest.writeLong(l.longValue());
            }
            Long l2 = this.userId;
            if (l2 == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                dest.writeLong(l2.longValue());
            }
            Integer num = this.date;
            if (num == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                dest.writeInt(num.intValue());
            }
            dest.writeString(this.keyword);
            dest.writeString(this.labelId);
            dest.writeString(this.labelType);
            M m = this.folderType;
            if (m == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                dest.writeString(m.name());
            }
            FolderSort folderSort = this.folderSort;
            if (folderSort == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                folderSort.writeToParcel(dest, flags);
            }
            dest.writeString(this.folderId);
            dest.writeInt(this.joined ? 1 : 0);
            Long l3 = this.offset;
            if (l3 == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                dest.writeLong(l3.longValue());
            }
        }

        /* JADX INFO: renamed from: x, reason: from getter */
        public final Long getOffset() {
            return this.offset;
        }

        /* JADX INFO: renamed from: z, reason: from getter */
        public final Long getUserId() {
            return this.userId;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DrawerServerQuery(c cVar, F f, Long l, Long l2, Integer num, String str, String str2, String str3, M m, FolderSort folderSort, String str4, boolean z, Long l3) {
            super(cVar, f, null, 4, null);
            Intrinsics.j(cVar, "type");
            Intrinsics.j(f, "drawerType");
            this.type = cVar;
            this.drawerType = f;
            this.chatRoomId = l;
            this.userId = l2;
            this.date = num;
            this.keyword = str;
            this.labelId = str2;
            this.labelType = str3;
            this.folderType = m;
            this.folderSort = folderSort;
            this.folderId = str4;
            this.joined = z;
            this.offset = l3;
        }
    }

    public DrawerQuery(c cVar, F f, b bVar) {
        this.type = cVar;
        this.drawerType = f;
        this.order = bVar;
    }

    public /* synthetic */ DrawerQuery(c cVar, F f, b bVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(cVar, f, (i & 4) != 0 ? b.DESC : bVar, null);
    }

    /* JADX INFO: renamed from: com.kakao.talk.drawer.repository.DrawerQuery$a, reason: from toString */
    /* JADX INFO: compiled from: DrawerQuery.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0016\b\u0087\b\u0018\u00002\u00020\u0001BA\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u001b\u001a\u0004\b\u001c\u0010\u0011\"\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010 \u001a\u0004\b\b\u0010\"R\u0017\u0010\t\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b!\u0010 \u001a\u0004\b\u001f\u0010\"R\u0017\u0010\n\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010 \u001a\u0004\b\u0015\u0010\"¨\u0006#"}, d2 = {"Lcom/kakao/talk/drawer/repository/DrawerQuery$a;", "", "Lcom/kakao/talk/drawer/model/DrawerKey;", "key", "", "size", "", "isNext", "isInitial", "needCount", "containEmpty", "<init>", "(Lcom/kakao/talk/drawer/model/DrawerKey;IZZZZ)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/kakao/talk/drawer/model/DrawerKey;", "b", "()Lcom/kakao/talk/drawer/model/DrawerKey;", "f", "(Lcom/kakao/talk/drawer/model/DrawerKey;)V", "I", "d", "g", "(I)V", "c", "Z", "e", "()Z", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class LoadParams {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public DrawerKey key;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public int size;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final boolean isNext;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final boolean isInitial;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public final boolean needCount;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
        public final boolean containEmpty;

        public LoadParams(DrawerKey drawerKey, int i, boolean z, boolean z2, boolean z3, boolean z4) {
            this.key = drawerKey;
            this.size = i;
            this.isNext = z;
            this.isInitial = z2;
            this.needCount = z3;
            this.containEmpty = z4;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getContainEmpty() {
            return this.containEmpty;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final DrawerKey getKey() {
            return this.key;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final boolean getNeedCount() {
            return this.needCount;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final int getSize() {
            return this.size;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final boolean getIsNext() {
            return this.isNext;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LoadParams)) {
                return false;
            }
            LoadParams loadParams = (LoadParams) other;
            return Intrinsics.e(this.key, loadParams.key) && this.size == loadParams.size && this.isNext == loadParams.isNext && this.isInitial == loadParams.isInitial && this.needCount == loadParams.needCount && this.containEmpty == loadParams.containEmpty;
        }

        public final void f(DrawerKey drawerKey) {
            this.key = drawerKey;
        }

        public final void g(int i) {
            this.size = i;
        }

        public int hashCode() {
            DrawerKey drawerKey = this.key;
            return ((((((((((drawerKey == null ? 0 : drawerKey.hashCode()) * 31) + Integer.hashCode(this.size)) * 31) + Boolean.hashCode(this.isNext)) * 31) + Boolean.hashCode(this.isInitial)) * 31) + Boolean.hashCode(this.needCount)) * 31) + Boolean.hashCode(this.containEmpty);
        }

        public String toString() {
            return "LoadParams(key=" + this.key + ", size=" + this.size + ", isNext=" + this.isNext + ", isInitial=" + this.isInitial + ", needCount=" + this.needCount + ", containEmpty=" + this.containEmpty + ")";
        }

        public /* synthetic */ LoadParams(DrawerKey drawerKey, int i, boolean z, boolean z2, boolean z3, boolean z4, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(drawerKey, i, (i2 & 4) != 0 ? true : z, (i2 & 8) != 0 ? false : z2, (i2 & 16) != 0 ? false : z3, (i2 & 32) != 0 ? true : z4);
        }
    }
}
