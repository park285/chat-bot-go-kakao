package Qr;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Qr.r, reason: from toString */
/* JADX INFO: compiled from: UserAddOrUpdateModelFromMember.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b&\b\u0087\b\u0018\u00002\u00020\u0001B\u0091\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u000e\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\f\u0012\u000e\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\f\u0012\u000e\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u0011\u001a\u00020\b\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\n0\f\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001b\u001a\u00020\b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u001e\u001a\u0004\b!\u0010 R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010\u0019R\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b%\u0010#\u001a\u0004\b&\u0010\u0019R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001f\u0010'\u001a\u0004\b(\u0010)R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010\u0017R\u001f\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\f8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u001f\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\f8\u0006¢\u0006\f\n\u0004\b0\u0010-\u001a\u0004\b%\u0010/R\u001f\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\f8\u0006¢\u0006\f\n\u0004\b.\u0010-\u001a\u0004\b0\u0010/R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b&\u0010+\u001a\u0004\b\u001d\u0010\u0017R\u0017\u0010\u0011\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b$\u0010'\u001a\u0004\b1\u0010)R\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\n0\f8\u0006¢\u0006\f\n\u0004\b1\u0010-\u001a\u0004\b\"\u0010/R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b(\u0010+\u001a\u0004\b*\u0010\u0017¨\u00062"}, d2 = {"LQr/r;", "", "", "id", "accountId", "", "userType", "relation", "", "isSuspended", "", "nickName", "LQr/f;", "profileImageUrl", "fullProfileImageUrl", "originalProfileImageUrl", "accessPermit", "isSuspectedImpostor", "countryIso", "involvedChatIds", "<init>", "(JJIIZLjava/lang/String;LQr/f;LQr/f;LQr/f;Ljava/lang/String;ZLQr/f;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "J", "e", "()J", "b", "c", "I", "k", "d", "j", "Z", "m", "()Z", "f", "Ljava/lang/String;", "g", "LQr/f;", "i", "()LQr/f;", "h", "l", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UserAddOrUpdateModelFromMember {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final long id;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final long accountId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final int userType;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final int relation;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final boolean isSuspended;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    public final String nickName;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    public final f<String> profileImageUrl;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    public final f<String> fullProfileImageUrl;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    public final f<String> originalProfileImageUrl;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    public final String accessPermit;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
    public final boolean isSuspectedImpostor;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
    public final f<String> countryIso;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
    public final String involvedChatIds;

    public UserAddOrUpdateModelFromMember(long j, long j2, int i, int i2, boolean z, String str, f<String> fVar, f<String> fVar2, f<String> fVar3, String str2, boolean z2, f<String> fVar4, String str3) {
        Intrinsics.j(str, "nickName");
        Intrinsics.j(fVar, "profileImageUrl");
        Intrinsics.j(fVar2, "fullProfileImageUrl");
        Intrinsics.j(fVar3, "originalProfileImageUrl");
        Intrinsics.j(fVar4, "countryIso");
        this.id = j;
        this.accountId = j2;
        this.userType = i;
        this.relation = i2;
        this.isSuspended = z;
        this.nickName = str;
        this.profileImageUrl = fVar;
        this.fullProfileImageUrl = fVar2;
        this.originalProfileImageUrl = fVar3;
        this.accessPermit = str2;
        this.isSuspectedImpostor = z2;
        this.countryIso = fVar4;
        this.involvedChatIds = str3;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getAccessPermit() {
        return this.accessPermit;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final long getAccountId() {
        return this.accountId;
    }

    public final f<String> c() {
        return this.countryIso;
    }

    public final f<String> d() {
        return this.fullProfileImageUrl;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final long getId() {
        return this.id;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserAddOrUpdateModelFromMember)) {
            return false;
        }
        UserAddOrUpdateModelFromMember userAddOrUpdateModelFromMember = (UserAddOrUpdateModelFromMember) other;
        return this.id == userAddOrUpdateModelFromMember.id && this.accountId == userAddOrUpdateModelFromMember.accountId && this.userType == userAddOrUpdateModelFromMember.userType && this.relation == userAddOrUpdateModelFromMember.relation && this.isSuspended == userAddOrUpdateModelFromMember.isSuspended && Intrinsics.e(this.nickName, userAddOrUpdateModelFromMember.nickName) && Intrinsics.e(this.profileImageUrl, userAddOrUpdateModelFromMember.profileImageUrl) && Intrinsics.e(this.fullProfileImageUrl, userAddOrUpdateModelFromMember.fullProfileImageUrl) && Intrinsics.e(this.originalProfileImageUrl, userAddOrUpdateModelFromMember.originalProfileImageUrl) && Intrinsics.e(this.accessPermit, userAddOrUpdateModelFromMember.accessPermit) && this.isSuspectedImpostor == userAddOrUpdateModelFromMember.isSuspectedImpostor && Intrinsics.e(this.countryIso, userAddOrUpdateModelFromMember.countryIso) && Intrinsics.e(this.involvedChatIds, userAddOrUpdateModelFromMember.involvedChatIds);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getInvolvedChatIds() {
        return this.involvedChatIds;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getNickName() {
        return this.nickName;
    }

    public final f<String> h() {
        return this.originalProfileImageUrl;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((Long.hashCode(this.id) * 31) + Long.hashCode(this.accountId)) * 31) + Integer.hashCode(this.userType)) * 31) + Integer.hashCode(this.relation)) * 31) + Boolean.hashCode(this.isSuspended)) * 31) + this.nickName.hashCode()) * 31) + this.profileImageUrl.hashCode()) * 31) + this.fullProfileImageUrl.hashCode()) * 31) + this.originalProfileImageUrl.hashCode()) * 31;
        String str = this.accessPermit;
        int iHashCode2 = (((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.isSuspectedImpostor)) * 31) + this.countryIso.hashCode()) * 31;
        String str2 = this.involvedChatIds;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final f<String> i() {
        return this.profileImageUrl;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final int getRelation() {
        return this.relation;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final int getUserType() {
        return this.userType;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final boolean getIsSuspectedImpostor() {
        return this.isSuspectedImpostor;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final boolean getIsSuspended() {
        return this.isSuspended;
    }

    public String toString() {
        return "UserAddOrUpdateModelFromMember(id=" + this.id + ", accountId=" + this.accountId + ", userType=" + this.userType + ", relation=" + this.relation + ", isSuspended=" + this.isSuspended + ", nickName=" + this.nickName + ", profileImageUrl=" + this.profileImageUrl + ", fullProfileImageUrl=" + this.fullProfileImageUrl + ", originalProfileImageUrl=" + this.originalProfileImageUrl + ", accessPermit=" + this.accessPermit + ", isSuspectedImpostor=" + this.isSuspectedImpostor + ", countryIso=" + this.countryIso + ", involvedChatIds=" + this.involvedChatIds + ")";
    }
}
