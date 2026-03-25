package com.kakao.talk.drawer.warehouse;

import Xv.d;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kw.b;

/* JADX INFO: compiled from: WarehouseType.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0011\b\u0016\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0006\u0010\nJ\u001d\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\r¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/kakao/talk/drawer/warehouse/WarehouseMediaInfo;", "Landroid/os/Parcelable;", "", "contentId", "Lkw/b;", "contentType", "<init>", "(Ljava/lang/String;Lkw/b;)V", "LXv/d;", "item", "(LXv/d;)V", "Landroid/os/Parcel;", "dest", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "C", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "D", "Lkw/b;", "b", "()Lkw/b;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WarehouseMediaInfo implements Parcelable {
    public static final Parcelable.Creator<WarehouseMediaInfo> CREATOR = new a();

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public final String contentId;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public final b contentType;

    /* JADX INFO: compiled from: WarehouseType.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a implements Parcelable.Creator<WarehouseMediaInfo> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final WarehouseMediaInfo createFromParcel(Parcel parcel) {
            Intrinsics.j(parcel, "parcel");
            return new WarehouseMediaInfo(parcel.readString(), b.valueOf(parcel.readString()));
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final WarehouseMediaInfo[] newArray(int i) {
            return new WarehouseMediaInfo[i];
        }
    }

    public WarehouseMediaInfo(String str, b bVar) {
        Intrinsics.j(str, "contentId");
        Intrinsics.j(bVar, "contentType");
        this.contentId = str;
        this.contentType = bVar;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getContentId() {
        return this.contentId;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final b getContentType() {
        return this.contentType;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.j(dest, "dest");
        dest.writeString(this.contentId);
        dest.writeString(this.contentType.name());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WarehouseMediaInfo(d dVar) {
        this(dVar.Z(), dVar.b0());
        Intrinsics.j(dVar, "item");
    }
}
