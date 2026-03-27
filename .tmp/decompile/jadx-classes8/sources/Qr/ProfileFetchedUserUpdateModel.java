package Qr;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Qr.j, reason: from toString */
/* JADX INFO: compiled from: UserAddOrUpdateModel.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0016\b\u0087\b\u0018\u00002\u00020\u0001Bg\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u000e\u001a\u00020\n\u0012\u0006\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0018\u001a\u00020\n2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001e\u0010\u0013R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b \u0010\u001f\u001a\u0004\b!\u0010\u0013R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\"\u0010\u001f\u001a\u0004\b\"\u0010\u0013R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b#\u0010\u001f\u001a\u0004\b\u001a\u0010\u0013R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\u001f\u001a\u0004\b \u0010\u0013R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u001c\u0010$\u001a\u0004\b%\u0010&R\u0017\u0010\f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b'\u0010$\u001a\u0004\b'\u0010&R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b%\u0010\u001b\u001a\u0004\b#\u0010\u001dR\u0017\u0010\u000e\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b(\u0010$\u001a\u0004\b)\u0010&R\u0017\u0010\u000f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b)\u0010$\u001a\u0004\b(\u0010&¨\u0006*"}, d2 = {"LQr/j;", "", "", "userId", "", "nickname", "statusMessage", "profileImageUrl", "fullProfileImageUrl", "originalProfileImageUrl", "", "isMemorial", "verifiedCreator", "screenToken", "isSuspended", "isSuspectedImpostor", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZJZZ)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "J", "g", "()J", "b", "Ljava/lang/String;", "c", "f", "d", "e", "Z", "i", "()Z", "h", "j", "k", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ProfileFetchedUserUpdateModel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final long userId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final String nickname;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final String statusMessage;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final String profileImageUrl;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final String fullProfileImageUrl;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    public final String originalProfileImageUrl;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    public final boolean isMemorial;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    public final boolean verifiedCreator;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    public final long screenToken;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    public final boolean isSuspended;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
    public final boolean isSuspectedImpostor;

    public ProfileFetchedUserUpdateModel(long j, String str, String str2, String str3, String str4, String str5, boolean z, boolean z2, long j2, boolean z3, boolean z4) {
        Intrinsics.j(str, "nickname");
        this.userId = j;
        this.nickname = str;
        this.statusMessage = str2;
        this.profileImageUrl = str3;
        this.fullProfileImageUrl = str4;
        this.originalProfileImageUrl = str5;
        this.isMemorial = z;
        this.verifiedCreator = z2;
        this.screenToken = j2;
        this.isSuspended = z3;
        this.isSuspectedImpostor = z4;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getFullProfileImageUrl() {
        return this.fullProfileImageUrl;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getNickname() {
        return this.nickname;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getOriginalProfileImageUrl() {
        return this.originalProfileImageUrl;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getProfileImageUrl() {
        return this.profileImageUrl;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final long getScreenToken() {
        return this.screenToken;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProfileFetchedUserUpdateModel)) {
            return false;
        }
        ProfileFetchedUserUpdateModel profileFetchedUserUpdateModel = (ProfileFetchedUserUpdateModel) other;
        return this.userId == profileFetchedUserUpdateModel.userId && Intrinsics.e(this.nickname, profileFetchedUserUpdateModel.nickname) && Intrinsics.e(this.statusMessage, profileFetchedUserUpdateModel.statusMessage) && Intrinsics.e(this.profileImageUrl, profileFetchedUserUpdateModel.profileImageUrl) && Intrinsics.e(this.fullProfileImageUrl, profileFetchedUserUpdateModel.fullProfileImageUrl) && Intrinsics.e(this.originalProfileImageUrl, profileFetchedUserUpdateModel.originalProfileImageUrl) && this.isMemorial == profileFetchedUserUpdateModel.isMemorial && this.verifiedCreator == profileFetchedUserUpdateModel.verifiedCreator && this.screenToken == profileFetchedUserUpdateModel.screenToken && this.isSuspended == profileFetchedUserUpdateModel.isSuspended && this.isSuspectedImpostor == profileFetchedUserUpdateModel.isSuspectedImpostor;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getStatusMessage() {
        return this.statusMessage;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final long getUserId() {
        return this.userId;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final boolean getVerifiedCreator() {
        return this.verifiedCreator;
    }

    public int hashCode() {
        int iHashCode = ((Long.hashCode(this.userId) * 31) + this.nickname.hashCode()) * 31;
        String str = this.statusMessage;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.profileImageUrl;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.fullProfileImageUrl;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.originalProfileImageUrl;
        return ((((((((((iHashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31) + Boolean.hashCode(this.isMemorial)) * 31) + Boolean.hashCode(this.verifiedCreator)) * 31) + Long.hashCode(this.screenToken)) * 31) + Boolean.hashCode(this.isSuspended)) * 31) + Boolean.hashCode(this.isSuspectedImpostor);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final boolean getIsMemorial() {
        return this.isMemorial;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final boolean getIsSuspectedImpostor() {
        return this.isSuspectedImpostor;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final boolean getIsSuspended() {
        return this.isSuspended;
    }

    public String toString() {
        return "ProfileFetchedUserUpdateModel(userId=" + this.userId + ", nickname=" + this.nickname + ", statusMessage=" + this.statusMessage + ", profileImageUrl=" + this.profileImageUrl + ", fullProfileImageUrl=" + this.fullProfileImageUrl + ", originalProfileImageUrl=" + this.originalProfileImageUrl + ", isMemorial=" + this.isMemorial + ", verifiedCreator=" + this.verifiedCreator + ", screenToken=" + this.screenToken + ", isSuspended=" + this.isSuspended + ", isSuspectedImpostor=" + this.isSuspectedImpostor + ")";
    }
}
