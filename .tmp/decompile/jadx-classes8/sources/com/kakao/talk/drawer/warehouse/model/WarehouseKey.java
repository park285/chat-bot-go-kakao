package com.kakao.talk.drawer.warehouse.model;

import My0.o;
import Py0.d;
import Qy0.T0;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: compiled from: WarehouseKey.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0017\u0018\u0000 .2\u00020\u0001:\u0002*.B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B-\b\u0016\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0006\u0010\fJ'\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0096\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001f\u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\bH\u0016¢\u0006\u0004\b!\u0010\u001bR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-¨\u0006/"}, d2 = {"Lcom/kakao/talk/drawer/warehouse/model/WarehouseKey;", "Landroid/os/Parcelable;", "", "strId", "", "sortKey", "<init>", "(Ljava/lang/String;J)V", "", "seen0", "LQy0/T0;", "serializationConstructorMarker", "(ILjava/lang/String;JLQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "c", "(Lcom/kakao/talk/drawer/warehouse/model/WarehouseKey;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "Landroid/os/Parcel;", "dest", "flags", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "C", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "setStrId", "(Ljava/lang/String;)V", "D", "J", "a", "()J", "setSortKey", "(J)V", "Companion", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class WarehouseKey implements Parcelable {

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public String strId;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public long sortKey;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int E = 8;
    public static final Parcelable.Creator<WarehouseKey> CREATOR = new b();

    /* JADX INFO: compiled from: WarehouseKey.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/drawer/warehouse/model/WarehouseKey$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/drawer/warehouse/model/WarehouseKey;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<WarehouseKey> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: WarehouseKey.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class b implements Parcelable.Creator<WarehouseKey> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final WarehouseKey createFromParcel(Parcel parcel) {
            Intrinsics.j(parcel, "parcel");
            return new WarehouseKey(parcel.readString(), parcel.readLong());
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final WarehouseKey[] newArray(int i) {
            return new WarehouseKey[i];
        }
    }

    public WarehouseKey() {
        this((String) null, 0L, 3, (DefaultConstructorMarker) null);
    }

    @JvmStatic
    public static final /* synthetic */ void c(WarehouseKey self, d output, SerialDescriptor serialDesc) {
        if (output.o(serialDesc, 0) || !Intrinsics.e(self.strId, "")) {
            output.n(serialDesc, 0, self.strId);
        }
        if (!output.o(serialDesc, 1) && self.sortKey == 0) {
            return;
        }
        output.s(serialDesc, 1, self.sortKey);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final long getSortKey() {
        return this.sortKey;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getStrId() {
        return this.strId;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (!(other instanceof WarehouseKey)) {
            return false;
        }
        WarehouseKey warehouseKey = (WarehouseKey) other;
        return Intrinsics.e(warehouseKey.strId, this.strId) && warehouseKey.sortKey == this.sortKey;
    }

    public int hashCode() {
        return ((527 + this.strId.hashCode()) * 31) + Long.hashCode(this.sortKey);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        Intrinsics.j(dest, "dest");
        dest.writeString(this.strId);
        dest.writeLong(this.sortKey);
    }

    public /* synthetic */ WarehouseKey(int i, String str, long j, T0 t0) {
        this.strId = (i & 1) == 0 ? "" : str;
        if ((i & 2) == 0) {
            this.sortKey = 0L;
        } else {
            this.sortKey = j;
        }
    }

    public WarehouseKey(String str, long j) {
        Intrinsics.j(str, "strId");
        this.strId = str;
        this.sortKey = j;
    }

    public /* synthetic */ WarehouseKey(String str, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? 0L : j);
    }
}
