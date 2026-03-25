package Qr;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Qr.a, reason: from toString */
/* JADX INFO: compiled from: BlockedUser.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0014\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u000b\u0010\fJR\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\u00072\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u0010R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001b\u001a\u0004\b\u001d\u0010\u0010R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\t\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001e\u001a\u0004\b!\u0010 R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001f\u0010\"\u001a\u0004\b#\u0010$¨\u0006%"}, d2 = {"LQr/a;", "", "", "userId", "", "nickname", "profileImageUrl", "", "isProfileBlock", "isTalkChannel", "isSuspectedImpostor", "<init>", "(JLjava/lang/String;Ljava/lang/String;ZZLjava/lang/Boolean;)V", "a", "(JLjava/lang/String;Ljava/lang/String;ZZLjava/lang/Boolean;)LQr/a;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "J", "e", "()J", "b", "Ljava/lang/String;", "c", "d", "Z", "f", "()Z", "h", "Ljava/lang/Boolean;", "g", "()Ljava/lang/Boolean;", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class BlockedUser {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final long userId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final String nickname;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final String profileImageUrl;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final boolean isProfileBlock;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final boolean isTalkChannel;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    public final Boolean isSuspectedImpostor;

    public BlockedUser(long j, String str, String str2, boolean z, boolean z2, Boolean bool) {
        this.userId = j;
        this.nickname = str;
        this.profileImageUrl = str2;
        this.isProfileBlock = z;
        this.isTalkChannel = z2;
        this.isSuspectedImpostor = bool;
    }

    public static /* synthetic */ BlockedUser b(BlockedUser blockedUser, long j, String str, String str2, boolean z, boolean z2, Boolean bool, int i, Object obj) {
        if ((i & 1) != 0) {
            j = blockedUser.userId;
        }
        long j2 = j;
        if ((i & 2) != 0) {
            str = blockedUser.nickname;
        }
        String str3 = str;
        if ((i & 4) != 0) {
            str2 = blockedUser.profileImageUrl;
        }
        String str4 = str2;
        if ((i & 8) != 0) {
            z = blockedUser.isProfileBlock;
        }
        boolean z3 = z;
        if ((i & 16) != 0) {
            z2 = blockedUser.isTalkChannel;
        }
        boolean z4 = z2;
        if ((i & 32) != 0) {
            bool = blockedUser.isSuspectedImpostor;
        }
        return blockedUser.a(j2, str3, str4, z3, z4, bool);
    }

    public final BlockedUser a(long userId, String nickname, String profileImageUrl, boolean isProfileBlock, boolean isTalkChannel, Boolean isSuspectedImpostor) {
        return new BlockedUser(userId, nickname, profileImageUrl, isProfileBlock, isTalkChannel, isSuspectedImpostor);
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getNickname() {
        return this.nickname;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getProfileImageUrl() {
        return this.profileImageUrl;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final long getUserId() {
        return this.userId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BlockedUser)) {
            return false;
        }
        BlockedUser blockedUser = (BlockedUser) other;
        return this.userId == blockedUser.userId && Intrinsics.e(this.nickname, blockedUser.nickname) && Intrinsics.e(this.profileImageUrl, blockedUser.profileImageUrl) && this.isProfileBlock == blockedUser.isProfileBlock && this.isTalkChannel == blockedUser.isTalkChannel && Intrinsics.e(this.isSuspectedImpostor, blockedUser.isSuspectedImpostor);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final boolean getIsProfileBlock() {
        return this.isProfileBlock;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final Boolean getIsSuspectedImpostor() {
        return this.isSuspectedImpostor;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final boolean getIsTalkChannel() {
        return this.isTalkChannel;
    }

    public int hashCode() {
        int iHashCode = Long.hashCode(this.userId) * 31;
        String str = this.nickname;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.profileImageUrl;
        int iHashCode3 = (((((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + Boolean.hashCode(this.isProfileBlock)) * 31) + Boolean.hashCode(this.isTalkChannel)) * 31;
        Boolean bool = this.isSuspectedImpostor;
        return iHashCode3 + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        return "BlockedUser(userId=" + this.userId + ", nickname=" + this.nickname + ", profileImageUrl=" + this.profileImageUrl + ", isProfileBlock=" + this.isProfileBlock + ", isTalkChannel=" + this.isTalkChannel + ", isSuspectedImpostor=" + this.isSuspectedImpostor + ")";
    }
}
