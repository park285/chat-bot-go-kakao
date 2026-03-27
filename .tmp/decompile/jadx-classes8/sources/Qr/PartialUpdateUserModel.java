package Qr;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Qr.i, reason: from toString */
/* JADX INFO: compiled from: UserUpdateModels.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0013\b\u0087\b\u0018\u00002\u00020\u0001BQ\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\u000b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u0010R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001c\u001a\u0004\b\u001b\u0010\u0010R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001c\u001a\u0004\b\u001f\u0010\u0010R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001c\u001a\u0004\b\u001e\u0010\u0010R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b \u0010\u001c\u001a\u0004\b \u0010\u0010R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001c\u001a\u0004\b\u0017\u0010\u0010R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b!\u0010#¨\u0006$"}, d2 = {"LQr/i;", "", "", "id", "", "nickname", "friendNickname", "profileImageUrl", "fullProfileImageUrl", "originalProfileImageUrl", "accessPermit", "", "isMemorial", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "J", "d", "()J", "b", "Ljava/lang/String;", "e", "c", "g", "f", "h", "Z", "()Z", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PartialUpdateUserModel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final long id;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final String nickname;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final String friendNickname;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final String profileImageUrl;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final String fullProfileImageUrl;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    public final String originalProfileImageUrl;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    public final String accessPermit;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    public final boolean isMemorial;

    public PartialUpdateUserModel(long j, String str, String str2, String str3, String str4, String str5, String str6, boolean z) {
        Intrinsics.j(str, "nickname");
        this.id = j;
        this.nickname = str;
        this.friendNickname = str2;
        this.profileImageUrl = str3;
        this.fullProfileImageUrl = str4;
        this.originalProfileImageUrl = str5;
        this.accessPermit = str6;
        this.isMemorial = z;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getAccessPermit() {
        return this.accessPermit;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getFriendNickname() {
        return this.friendNickname;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getFullProfileImageUrl() {
        return this.fullProfileImageUrl;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final long getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getNickname() {
        return this.nickname;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PartialUpdateUserModel)) {
            return false;
        }
        PartialUpdateUserModel partialUpdateUserModel = (PartialUpdateUserModel) other;
        return this.id == partialUpdateUserModel.id && Intrinsics.e(this.nickname, partialUpdateUserModel.nickname) && Intrinsics.e(this.friendNickname, partialUpdateUserModel.friendNickname) && Intrinsics.e(this.profileImageUrl, partialUpdateUserModel.profileImageUrl) && Intrinsics.e(this.fullProfileImageUrl, partialUpdateUserModel.fullProfileImageUrl) && Intrinsics.e(this.originalProfileImageUrl, partialUpdateUserModel.originalProfileImageUrl) && Intrinsics.e(this.accessPermit, partialUpdateUserModel.accessPermit) && this.isMemorial == partialUpdateUserModel.isMemorial;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getOriginalProfileImageUrl() {
        return this.originalProfileImageUrl;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getProfileImageUrl() {
        return this.profileImageUrl;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final boolean getIsMemorial() {
        return this.isMemorial;
    }

    public int hashCode() {
        int iHashCode = ((Long.hashCode(this.id) * 31) + this.nickname.hashCode()) * 31;
        String str = this.friendNickname;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.profileImageUrl;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.fullProfileImageUrl;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.originalProfileImageUrl;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.accessPermit;
        return ((iHashCode5 + (str5 != null ? str5.hashCode() : 0)) * 31) + Boolean.hashCode(this.isMemorial);
    }

    public String toString() {
        return "PartialUpdateUserModel(id=" + this.id + ", nickname=" + this.nickname + ", friendNickname=" + this.friendNickname + ", profileImageUrl=" + this.profileImageUrl + ", fullProfileImageUrl=" + this.fullProfileImageUrl + ", originalProfileImageUrl=" + this.originalProfileImageUrl + ", accessPermit=" + this.accessPermit + ", isMemorial=" + this.isMemorial + ")";
    }
}
