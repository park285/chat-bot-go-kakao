package Kr;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Kr.a, reason: from toString */
/* JADX INFO: compiled from: BlockedUserEntity.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0018\b\u0087\b\u0018\u0000 !2\u00020\u0001:\u0001\u0015B=\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\n2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u000fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001a\u001a\u0004\b\u001b\u0010\u000fR\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u001c\u001a\u0004\b\u0015\u0010\u0011R\u001a\u0010\t\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001c\u001a\u0004\b\u001d\u0010\u0011R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001e\u0010 ¨\u0006\""}, d2 = {"LKr/a;", "", "", "userId", "", "nickname", "profileImageUrl", "", "blockType", "userType", "", "isSuspectedImpostor", "<init>", "(JLjava/lang/String;Ljava/lang/String;IILjava/lang/Boolean;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "J", "d", "()J", "b", "Ljava/lang/String;", "c", "I", "e", "f", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "g", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class BlockedUserEntity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final long userId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final String nickname;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final String profileImageUrl;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final int blockType;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final int userType;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    public final Boolean isSuspectedImpostor;

    public BlockedUserEntity(long j, String str, String str2, int i, int i2, Boolean bool) {
        this.userId = j;
        this.nickname = str;
        this.profileImageUrl = str2;
        this.blockType = i;
        this.userType = i2;
        this.isSuspectedImpostor = bool;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getBlockType() {
        return this.blockType;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getNickname() {
        return this.nickname;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getProfileImageUrl() {
        return this.profileImageUrl;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final long getUserId() {
        return this.userId;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final int getUserType() {
        return this.userType;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BlockedUserEntity)) {
            return false;
        }
        BlockedUserEntity blockedUserEntity = (BlockedUserEntity) other;
        return this.userId == blockedUserEntity.userId && Intrinsics.e(this.nickname, blockedUserEntity.nickname) && Intrinsics.e(this.profileImageUrl, blockedUserEntity.profileImageUrl) && this.blockType == blockedUserEntity.blockType && this.userType == blockedUserEntity.userType && Intrinsics.e(this.isSuspectedImpostor, blockedUserEntity.isSuspectedImpostor);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final Boolean getIsSuspectedImpostor() {
        return this.isSuspectedImpostor;
    }

    public int hashCode() {
        int iHashCode = Long.hashCode(this.userId) * 31;
        String str = this.nickname;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.profileImageUrl;
        int iHashCode3 = (((((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + Integer.hashCode(this.blockType)) * 31) + Integer.hashCode(this.userType)) * 31;
        Boolean bool = this.isSuspectedImpostor;
        return iHashCode3 + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        return "BlockedUserEntity(userId=" + this.userId + ", nickname=" + this.nickname + ", profileImageUrl=" + this.profileImageUrl + ", blockType=" + this.blockType + ", userType=" + this.userType + ", isSuspectedImpostor=" + this.isSuspectedImpostor + ")";
    }
}
