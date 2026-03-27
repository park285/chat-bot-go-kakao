package cq;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: cq.i, reason: from toString */
/* JADX INFO: compiled from: Member.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b)\b\u0086\b\u0018\u00002\u00020\u0001B\u0097\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001c\u001a\u00020\u000e2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010\u001aR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b(\u0010#\u001a\u0004\b)\u0010\u0018R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b*\u0010#\u001a\u0004\b(\u0010\u0018R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b$\u0010#\u001a\u0004\b+\u0010\u0018R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b\"\u0010-R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b.\u0010#\u001a\u0004\b%\u0010\u0018R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b)\u00103\u001a\u0004\b4\u00105R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b4\u0010#\u001a\u0004\b6\u0010\u0018R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b6\u0010#\u001a\u0004\b\u001e\u0010\u0018R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b'\u0010,\u001a\u0004\b.\u0010-R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b \u00100\u001a\u0004\b*\u00102R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b1\u00100\u001a\u0004\b/\u00102¨\u00067"}, d2 = {"Lcq/i;", "", "", "userId", "", "nickName", "", "type", "profileUrl", "fullProfileUrl", "originalProfileUrl", "accountId", "countryIso", "userType", "", "suspended", "suspicion", "accessPermit", "profileLinkId", "memberType", "profileType", "<init>", "(JLjava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "J", "n", "()J", "b", "Ljava/lang/String;", "f", "c", "I", "m", "d", "j", "e", "g", "Ljava/lang/Long;", "()Ljava/lang/Long;", "h", "i", "Ljava/lang/Integer;", "o", "()Ljava/lang/Integer;", "Ljava/lang/Boolean;", "k", "()Ljava/lang/Boolean;", "l", "loco-model_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class Member {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final long userId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final String nickName;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final int type;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final String profileUrl;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final String fullProfileUrl;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    public final String originalProfileUrl;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    public final Long accountId;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    public final String countryIso;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    public final Integer userType;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    public final Boolean suspended;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
    public final String suspicion;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
    public final String accessPermit;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
    public final Long profileLinkId;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata and from toString */
    public final Integer memberType;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata and from toString */
    public final Integer profileType;

    public Member(long j, String str, int i, String str2, String str3, String str4, Long l, String str5, Integer num, Boolean bool, String str6, String str7, Long l2, Integer num2, Integer num3) {
        Intrinsics.j(str, "nickName");
        this.userId = j;
        this.nickName = str;
        this.type = i;
        this.profileUrl = str2;
        this.fullProfileUrl = str3;
        this.originalProfileUrl = str4;
        this.accountId = l;
        this.countryIso = str5;
        this.userType = num;
        this.suspended = bool;
        this.suspicion = str6;
        this.accessPermit = str7;
        this.profileLinkId = l2;
        this.memberType = num2;
        this.profileType = num3;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getAccessPermit() {
        return this.accessPermit;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Long getAccountId() {
        return this.accountId;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getCountryIso() {
        return this.countryIso;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getFullProfileUrl() {
        return this.fullProfileUrl;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final Integer getMemberType() {
        return this.memberType;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Member)) {
            return false;
        }
        Member member = (Member) other;
        return this.userId == member.userId && Intrinsics.e(this.nickName, member.nickName) && this.type == member.type && Intrinsics.e(this.profileUrl, member.profileUrl) && Intrinsics.e(this.fullProfileUrl, member.fullProfileUrl) && Intrinsics.e(this.originalProfileUrl, member.originalProfileUrl) && Intrinsics.e(this.accountId, member.accountId) && Intrinsics.e(this.countryIso, member.countryIso) && Intrinsics.e(this.userType, member.userType) && Intrinsics.e(this.suspended, member.suspended) && Intrinsics.e(this.suspicion, member.suspicion) && Intrinsics.e(this.accessPermit, member.accessPermit) && Intrinsics.e(this.profileLinkId, member.profileLinkId) && Intrinsics.e(this.memberType, member.memberType) && Intrinsics.e(this.profileType, member.profileType);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getNickName() {
        return this.nickName;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getOriginalProfileUrl() {
        return this.originalProfileUrl;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final Long getProfileLinkId() {
        return this.profileLinkId;
    }

    public int hashCode() {
        int iHashCode = ((((Long.hashCode(this.userId) * 31) + this.nickName.hashCode()) * 31) + Integer.hashCode(this.type)) * 31;
        String str = this.profileUrl;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.fullProfileUrl;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.originalProfileUrl;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Long l = this.accountId;
        int iHashCode5 = (iHashCode4 + (l == null ? 0 : l.hashCode())) * 31;
        String str4 = this.countryIso;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num = this.userType;
        int iHashCode7 = (iHashCode6 + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool = this.suspended;
        int iHashCode8 = (iHashCode7 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str5 = this.suspicion;
        int iHashCode9 = (iHashCode8 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.accessPermit;
        int iHashCode10 = (iHashCode9 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Long l2 = this.profileLinkId;
        int iHashCode11 = (iHashCode10 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Integer num2 = this.memberType;
        int iHashCode12 = (iHashCode11 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.profileType;
        return iHashCode12 + (num3 != null ? num3.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final Integer getProfileType() {
        return this.profileType;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final String getProfileUrl() {
        return this.profileUrl;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final Boolean getSuspended() {
        return this.suspended;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final String getSuspicion() {
        return this.suspicion;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final int getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final long getUserId() {
        return this.userId;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final Integer getUserType() {
        return this.userType;
    }

    public String toString() {
        return "Member(userId=" + this.userId + ", nickName=" + this.nickName + ", type=" + this.type + ", profileUrl=" + this.profileUrl + ", fullProfileUrl=" + this.fullProfileUrl + ", originalProfileUrl=" + this.originalProfileUrl + ", accountId=" + this.accountId + ", countryIso=" + this.countryIso + ", userType=" + this.userType + ", suspended=" + this.suspended + ", suspicion=" + this.suspicion + ", accessPermit=" + this.accessPermit + ", profileLinkId=" + this.profileLinkId + ", memberType=" + this.memberType + ", profileType=" + this.profileType + ")";
    }
}
