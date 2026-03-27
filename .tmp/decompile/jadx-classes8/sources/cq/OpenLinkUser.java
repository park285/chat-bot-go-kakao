package cq;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: cq.o, reason: from toString */
/* JADX INFO: compiled from: OpenLinkUser.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0086\b\u0018\u00002\u00020\u0001Ba\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u000e\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\u0014R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R$\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010!\u001a\u0004\b\u001d\u0010#\"\u0004\b%\u0010&R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b \u0010\u0012R\u0019\u0010\n\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b)\u0010(\u001a\u0004\b)\u0010\u0012R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b*\u0010(\u001a\u0004\b\u0019\u0010\u0012R\u0019\u0010\f\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\"\u0010(\u001a\u0004\b$\u0010\u0012R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001a\u001a\u0004\b*\u0010\u001cR\"\u0010\u000e\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001a\u001a\u0004\b'\u0010\u001c\"\u0004\b+\u0010,¨\u0006-"}, d2 = {"Lcq/o;", "", "", "userId", "", "token", "profileType", "linkMemberType", "", "nickname", "profileImageURL", "fullProfileImageURL", "originalProfileImageURL", "profileLinkId", "privilege", "<init>", "(JILjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJ)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "j", "()J", "b", "I", "i", "c", "Ljava/lang/Integer;", "h", "()Ljava/lang/Integer;", "d", "setLinkMemberType", "(Ljava/lang/Integer;)V", "e", "Ljava/lang/String;", "f", "g", "setPrivilege", "(J)V", "loco-model_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class OpenLinkUser {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final long userId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final int token;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final Integer profileType;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public Integer linkMemberType;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final String nickname;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    public final String profileImageURL;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    public final String fullProfileImageURL;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    public final String originalProfileImageURL;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    public final long profileLinkId;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    public long privilege;

    public OpenLinkUser(long j, int i, Integer num, Integer num2, String str, String str2, String str3, String str4, long j2, long j3) {
        Intrinsics.j(str, "nickname");
        this.userId = j;
        this.token = i;
        this.profileType = num;
        this.linkMemberType = num2;
        this.nickname = str;
        this.profileImageURL = str2;
        this.fullProfileImageURL = str3;
        this.originalProfileImageURL = str4;
        this.profileLinkId = j2;
        this.privilege = j3;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getFullProfileImageURL() {
        return this.fullProfileImageURL;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Integer getLinkMemberType() {
        return this.linkMemberType;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getNickname() {
        return this.nickname;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getOriginalProfileImageURL() {
        return this.originalProfileImageURL;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final long getPrivilege() {
        return this.privilege;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OpenLinkUser)) {
            return false;
        }
        OpenLinkUser openLinkUser = (OpenLinkUser) other;
        return this.userId == openLinkUser.userId && this.token == openLinkUser.token && Intrinsics.e(this.profileType, openLinkUser.profileType) && Intrinsics.e(this.linkMemberType, openLinkUser.linkMemberType) && Intrinsics.e(this.nickname, openLinkUser.nickname) && Intrinsics.e(this.profileImageURL, openLinkUser.profileImageURL) && Intrinsics.e(this.fullProfileImageURL, openLinkUser.fullProfileImageURL) && Intrinsics.e(this.originalProfileImageURL, openLinkUser.originalProfileImageURL) && this.profileLinkId == openLinkUser.profileLinkId && this.privilege == openLinkUser.privilege;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getProfileImageURL() {
        return this.profileImageURL;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final long getProfileLinkId() {
        return this.profileLinkId;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final Integer getProfileType() {
        return this.profileType;
    }

    public int hashCode() {
        int iHashCode = ((Long.hashCode(this.userId) * 31) + Integer.hashCode(this.token)) * 31;
        Integer num = this.profileType;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.linkMemberType;
        int iHashCode3 = (((iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31) + this.nickname.hashCode()) * 31;
        String str = this.profileImageURL;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.fullProfileImageURL;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.originalProfileImageURL;
        return ((((iHashCode5 + (str3 != null ? str3.hashCode() : 0)) * 31) + Long.hashCode(this.profileLinkId)) * 31) + Long.hashCode(this.privilege);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final int getToken() {
        return this.token;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final long getUserId() {
        return this.userId;
    }

    public String toString() {
        return "OpenLinkUser(userId=" + this.userId + ", token=" + this.token + ", profileType=" + this.profileType + ", linkMemberType=" + this.linkMemberType + ", nickname=" + this.nickname + ", profileImageURL=" + this.profileImageURL + ", fullProfileImageURL=" + this.fullProfileImageURL + ", originalProfileImageURL=" + this.originalProfileImageURL + ", profileLinkId=" + this.profileLinkId + ", privilege=" + this.privilege + ")";
    }
}
