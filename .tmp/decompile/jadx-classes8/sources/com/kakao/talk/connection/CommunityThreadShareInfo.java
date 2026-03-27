package com.kakao.talk.connection;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ConnectionCommunityThreadForward.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\u000b¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0011J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001b\u001a\u0004\b\u001f\u0010\u001dR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\u0013¨\u0006#"}, d2 = {"Lcom/kakao/talk/connection/CommunityThreadShareInfo;", "Landroid/os/Parcelable;", "", "chatId", "threadId", "", "referrer", "<init>", "(JJLjava/lang/String;)V", "Landroid/os/Parcel;", "dest", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "C", "J", "a", "()J", "D", "c", "E", "Ljava/lang/String;", "b", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CommunityThreadShareInfo implements Parcelable {
    public static final Parcelable.Creator<CommunityThreadShareInfo> CREATOR = new a();

    /* JADX INFO: renamed from: C, reason: from kotlin metadata and from toString */
    public final long chatId;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata and from toString */
    public final long threadId;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata and from toString */
    public final String referrer;

    /* JADX INFO: compiled from: ConnectionCommunityThreadForward.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a implements Parcelable.Creator<CommunityThreadShareInfo> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CommunityThreadShareInfo createFromParcel(Parcel parcel) {
            Intrinsics.j(parcel, "parcel");
            return new CommunityThreadShareInfo(parcel.readLong(), parcel.readLong(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final CommunityThreadShareInfo[] newArray(int i) {
            return new CommunityThreadShareInfo[i];
        }
    }

    public CommunityThreadShareInfo(long j, long j2, String str) {
        Intrinsics.j(str, "referrer");
        this.chatId = j;
        this.threadId = j2;
        this.referrer = str;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final long getChatId() {
        return this.chatId;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getReferrer() {
        return this.referrer;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final long getThreadId() {
        return this.threadId;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CommunityThreadShareInfo)) {
            return false;
        }
        CommunityThreadShareInfo communityThreadShareInfo = (CommunityThreadShareInfo) other;
        return this.chatId == communityThreadShareInfo.chatId && this.threadId == communityThreadShareInfo.threadId && Intrinsics.e(this.referrer, communityThreadShareInfo.referrer);
    }

    public int hashCode() {
        return (((Long.hashCode(this.chatId) * 31) + Long.hashCode(this.threadId)) * 31) + this.referrer.hashCode();
    }

    public String toString() {
        return "CommunityThreadShareInfo(chatId=" + this.chatId + ", threadId=" + this.threadId + ", referrer=" + this.referrer + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.j(dest, "dest");
        dest.writeLong(this.chatId);
        dest.writeLong(this.threadId);
        dest.writeString(this.referrer);
    }
}
