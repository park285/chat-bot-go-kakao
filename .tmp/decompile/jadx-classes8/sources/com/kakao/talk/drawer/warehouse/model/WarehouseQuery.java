package com.kakao.talk.drawer.warehouse.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.kakao.talk.drawer.warehouse.repository.datasource.DataSourceType;
import iq.EnumC2825b;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kw.e;
import kw.i;

/* JADX INFO: compiled from: WarehouseQuery.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b(\b\u0007\u0018\u00002\u00020\u0001:\u0002!'BY\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u000b¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u000b¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R$\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b&\u0010;\u001a\u0004\b<\u0010=¨\u0006>"}, d2 = {"Lcom/kakao/talk/drawer/warehouse/model/WarehouseQuery;", "Landroid/os/Parcelable;", "Lcom/kakao/talk/drawer/warehouse/model/WarehouseQuery$c;", "type", "Lcom/kakao/talk/drawer/warehouse/repository/datasource/DataSourceType;", "dataSourceType", "", "chatId", "", "keyword", "authorId", "", "date", "Lkw/i;", "sortProperty", "Lkw/e;", "direction", "<init>", "(Lcom/kakao/talk/drawer/warehouse/model/WarehouseQuery$c;Lcom/kakao/talk/drawer/warehouse/repository/datasource/DataSourceType;JLjava/lang/String;Ljava/lang/Long;Ljava/lang/Integer;Lkw/i;Lkw/e;)V", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "C", "Lcom/kakao/talk/drawer/warehouse/model/WarehouseQuery$c;", "k", "()Lcom/kakao/talk/drawer/warehouse/model/WarehouseQuery$c;", "D", "Lcom/kakao/talk/drawer/warehouse/repository/datasource/DataSourceType;", "c", "()Lcom/kakao/talk/drawer/warehouse/repository/datasource/DataSourceType;", "setDataSourceType", "(Lcom/kakao/talk/drawer/warehouse/repository/datasource/DataSourceType;)V", "E", "J", "b", "()J", "F", "Ljava/lang/String;", "j", "()Ljava/lang/String;", "G", "Ljava/lang/Long;", "a", "()Ljava/lang/Long;", "H", "Ljava/lang/Integer;", "h", "()Ljava/lang/Integer;", "I", "Lkw/i;", "getSortProperty", "()Lkw/i;", "l", "(Lkw/i;)V", "Lkw/e;", "i", "()Lkw/e;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WarehouseQuery implements Parcelable {
    public static final Parcelable.Creator<WarehouseQuery> CREATOR = new a();

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public final c type;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public DataSourceType dataSourceType;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public final long chatId;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public final String keyword;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    public final Long authorId;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    public final Integer date;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    public i sortProperty;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    public final e direction;

    /* JADX INFO: compiled from: WarehouseQuery.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a implements Parcelable.Creator<WarehouseQuery> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final WarehouseQuery createFromParcel(Parcel parcel) {
            Intrinsics.j(parcel, "parcel");
            return new WarehouseQuery(c.valueOf(parcel.readString()), (DataSourceType) parcel.readParcelable(WarehouseQuery.class.getClassLoader()), parcel.readLong(), parcel.readString(), parcel.readInt() == 0 ? null : Long.valueOf(parcel.readLong()), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readInt() != 0 ? i.valueOf(parcel.readString()) : null, e.valueOf(parcel.readString()));
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final WarehouseQuery[] newArray(int i) {
            return new WarehouseQuery[i];
        }
    }

    /* JADX INFO: renamed from: com.kakao.talk.drawer.warehouse.model.WarehouseQuery$b, reason: from toString */
    /* JADX INFO: compiled from: WarehouseQuery.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0014\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u000e\"\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/kakao/talk/drawer/warehouse/model/WarehouseQuery$b;", "", "Lcom/kakao/talk/drawer/warehouse/model/WarehouseKey;", "key", "", "size", "", "isNext", "<init>", "(Lcom/kakao/talk/drawer/warehouse/model/WarehouseKey;IZ)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/kakao/talk/drawer/warehouse/model/WarehouseKey;", "()Lcom/kakao/talk/drawer/warehouse/model/WarehouseKey;", "setKey", "(Lcom/kakao/talk/drawer/warehouse/model/WarehouseKey;)V", "b", "I", "setSize", "(I)V", "c", "Z", "()Z", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class LoadParams {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public WarehouseKey key;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public int size;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final boolean isNext;

        public LoadParams(WarehouseKey warehouseKey, int i, boolean z) {
            this.key = warehouseKey;
            this.size = i;
            this.isNext = z;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final WarehouseKey getKey() {
            return this.key;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final int getSize() {
            return this.size;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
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
            return Intrinsics.e(this.key, loadParams.key) && this.size == loadParams.size && this.isNext == loadParams.isNext;
        }

        public int hashCode() {
            WarehouseKey warehouseKey = this.key;
            return ((((warehouseKey == null ? 0 : warehouseKey.hashCode()) * 31) + Integer.hashCode(this.size)) * 31) + Boolean.hashCode(this.isNext);
        }

        public String toString() {
            return "LoadParams(key=" + this.key + ", size=" + this.size + ", isNext=" + this.isNext + ")";
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: WarehouseQuery.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/kakao/talk/drawer/warehouse/model/WarehouseQuery$c;", "", "<init>", "(Ljava/lang/String;I)V", "All", "ChatRoom", "ChatSide", "User", "Date", "Keyword", "Detail", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ c[] $VALUES;
        public static final c All = new c("All", 0);
        public static final c ChatRoom = new c("ChatRoom", 1);
        public static final c ChatSide = new c("ChatSide", 2);
        public static final c User = new c("User", 3);
        public static final c Date = new c("Date", 4);
        public static final c Keyword = new c("Keyword", 5);
        public static final c Detail = new c("Detail", 6);

        private static final /* synthetic */ c[] $values() {
            return new c[]{All, ChatRoom, ChatSide, User, Date, Keyword, Detail};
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

    public WarehouseQuery(c cVar, DataSourceType dataSourceType, long j, String str, Long l, Integer num, i iVar, e eVar) {
        Intrinsics.j(cVar, "type");
        Intrinsics.j(dataSourceType, "dataSourceType");
        Intrinsics.j(eVar, "direction");
        this.type = cVar;
        this.dataSourceType = dataSourceType;
        this.chatId = j;
        this.keyword = str;
        this.authorId = l;
        this.date = num;
        this.sortProperty = iVar;
        this.direction = eVar;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Long getAuthorId() {
        return this.authorId;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final long getChatId() {
        return this.chatId;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final DataSourceType getDataSourceType() {
        return this.dataSourceType;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final Integer getDate() {
        return this.date;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final e getDirection() {
        return this.direction;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final String getKeyword() {
        return this.keyword;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final c getType() {
        return this.type;
    }

    public final void l(i iVar) {
        this.sortProperty = iVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.j(dest, "dest");
        dest.writeString(this.type.name());
        dest.writeParcelable(this.dataSourceType, flags);
        dest.writeLong(this.chatId);
        dest.writeString(this.keyword);
        Long l = this.authorId;
        if (l == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l.longValue());
        }
        Integer num = this.date;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        i iVar = this.sortProperty;
        if (iVar == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(iVar.name());
        }
        dest.writeString(this.direction.name());
    }

    public /* synthetic */ WarehouseQuery(c cVar, DataSourceType dataSourceType, long j, String str, Long l, Integer num, i iVar, e eVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(cVar, dataSourceType, j, (i & 8) != 0 ? null : str, (i & 16) != 0 ? null : l, (i & 32) != 0 ? null : num, (i & 64) != 0 ? null : iVar, (i & EnumC2825b.GCM_TAG_BITS_LENGTH) != 0 ? e.DESC : eVar);
    }
}
