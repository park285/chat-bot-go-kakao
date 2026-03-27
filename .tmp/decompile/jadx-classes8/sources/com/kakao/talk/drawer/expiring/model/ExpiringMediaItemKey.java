package com.kakao.talk.drawer.expiring.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.kakao.talk.drawer.model.DrawerKey;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ExpiringMediaItem.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\u000fJ$\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0001HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u0015\u0010\u000fJ\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0004\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"¨\u0006#"}, d2 = {"Lcom/kakao/talk/drawer/expiring/model/ExpiringMediaItemKey;", "Lcom/kakao/talk/drawer/model/DrawerKey;", "", "expiringLogId", "drawerKey", "<init>", "(JLcom/kakao/talk/drawer/model/DrawerKey;)V", "Landroid/os/Parcel;", "dest", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "i", "(JLcom/kakao/talk/drawer/model/DrawerKey;)Lcom/kakao/talk/drawer/expiring/model/ExpiringMediaItemKey;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "G", "J", "l", "()J", "H", "Lcom/kakao/talk/drawer/model/DrawerKey;", "k", "()Lcom/kakao/talk/drawer/model/DrawerKey;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ExpiringMediaItemKey extends DrawerKey {
    public static final Parcelable.Creator<ExpiringMediaItemKey> CREATOR = new a();

    /* JADX INFO: renamed from: G, reason: from kotlin metadata and from toString */
    public final long expiringLogId;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata and from toString */
    public final DrawerKey drawerKey;

    /* JADX INFO: compiled from: ExpiringMediaItem.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a implements Parcelable.Creator<ExpiringMediaItemKey> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ExpiringMediaItemKey createFromParcel(Parcel parcel) {
            Intrinsics.j(parcel, "parcel");
            return new ExpiringMediaItemKey(parcel.readLong(), (DrawerKey) parcel.readParcelable(ExpiringMediaItemKey.class.getClassLoader()));
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ExpiringMediaItemKey[] newArray(int i) {
            return new ExpiringMediaItemKey[i];
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExpiringMediaItemKey(long j, DrawerKey drawerKey) {
        super(drawerKey.getStrId(), drawerKey.getSortKey(), 0L, 4, null);
        Intrinsics.j(drawerKey, "drawerKey");
        this.expiringLogId = j;
        this.drawerKey = drawerKey;
    }

    public static /* synthetic */ ExpiringMediaItemKey j(ExpiringMediaItemKey expiringMediaItemKey, long j, DrawerKey drawerKey, int i, Object obj) {
        if ((i & 1) != 0) {
            j = expiringMediaItemKey.expiringLogId;
        }
        if ((i & 2) != 0) {
            drawerKey = expiringMediaItemKey.drawerKey;
        }
        return expiringMediaItemKey.i(j, drawerKey);
    }

    @Override // com.kakao.talk.drawer.model.DrawerKey, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.kakao.talk.drawer.model.DrawerKey
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExpiringMediaItemKey)) {
            return false;
        }
        ExpiringMediaItemKey expiringMediaItemKey = (ExpiringMediaItemKey) other;
        return this.expiringLogId == expiringMediaItemKey.expiringLogId && Intrinsics.e(this.drawerKey, expiringMediaItemKey.drawerKey);
    }

    @Override // com.kakao.talk.drawer.model.DrawerKey
    public int hashCode() {
        return (Long.hashCode(this.expiringLogId) * 31) + this.drawerKey.hashCode();
    }

    public final ExpiringMediaItemKey i(long expiringLogId, DrawerKey drawerKey) {
        Intrinsics.j(drawerKey, "drawerKey");
        return new ExpiringMediaItemKey(expiringLogId, drawerKey);
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final DrawerKey getDrawerKey() {
        return this.drawerKey;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final long getExpiringLogId() {
        return this.expiringLogId;
    }

    @Override // com.kakao.talk.drawer.model.DrawerKey
    public String toString() {
        return "ExpiringMediaItemKey(expiringLogId=" + this.expiringLogId + ", drawerKey=" + this.drawerKey + ")";
    }

    @Override // com.kakao.talk.drawer.model.DrawerKey, android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.j(dest, "dest");
        dest.writeLong(this.expiringLogId);
        dest.writeParcelable(this.drawerKey, flags);
    }
}
