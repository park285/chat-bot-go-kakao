package cq;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: cq.j, reason: from toString */
/* JADX INFO: compiled from: MemberDigest.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0013\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0015\u0010\u000eR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001a\u001a\u0004\b\u0019\u0010\u000eR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001a\u001a\u0004\b\u001c\u0010\u000eR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\u001a\u001a\u0004\b\u001b\u0010\u000e¨\u0006\""}, d2 = {"Lcq/j;", "", "", "userId", "", "nickname", "profileImageUrl", "fullProfileImageUrl", "", "suspended", "suspicion", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "J", "d", "()J", "b", "Ljava/lang/String;", "c", "getFullProfileImageUrl", "e", "Ljava/lang/Boolean;", "getSuspended", "()Ljava/lang/Boolean;", "f", "loco-model_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class MemberDigest {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final long userId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final String nickname;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final String profileImageUrl;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final String fullProfileImageUrl;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final Boolean suspended;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    public final String suspicion;

    public MemberDigest(long j, String str, String str2, String str3, Boolean bool, String str4) {
        Intrinsics.j(str, "nickname");
        this.userId = j;
        this.nickname = str;
        this.profileImageUrl = str2;
        this.fullProfileImageUrl = str3;
        this.suspended = bool;
        this.suspicion = str4;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getNickname() {
        return this.nickname;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getProfileImageUrl() {
        return this.profileImageUrl;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getSuspicion() {
        return this.suspicion;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final long getUserId() {
        return this.userId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MemberDigest)) {
            return false;
        }
        MemberDigest memberDigest = (MemberDigest) other;
        return this.userId == memberDigest.userId && Intrinsics.e(this.nickname, memberDigest.nickname) && Intrinsics.e(this.profileImageUrl, memberDigest.profileImageUrl) && Intrinsics.e(this.fullProfileImageUrl, memberDigest.fullProfileImageUrl) && Intrinsics.e(this.suspended, memberDigest.suspended) && Intrinsics.e(this.suspicion, memberDigest.suspicion);
    }

    public int hashCode() {
        int iHashCode = ((Long.hashCode(this.userId) * 31) + this.nickname.hashCode()) * 31;
        String str = this.profileImageUrl;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.fullProfileImageUrl;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.suspended;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str3 = this.suspicion;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "MemberDigest(userId=" + this.userId + ", nickname=" + this.nickname + ", profileImageUrl=" + this.profileImageUrl + ", fullProfileImageUrl=" + this.fullProfileImageUrl + ", suspended=" + this.suspended + ", suspicion=" + this.suspicion + ")";
    }
}
