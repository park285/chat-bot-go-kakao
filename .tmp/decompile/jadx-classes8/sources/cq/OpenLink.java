package cq;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: cq.l, reason: from toString */
/* JADX INFO: compiled from: OpenLink.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b;\b\u0086\b\u0018\u00002\u00020\u0001B×\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\u0005\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u000f\u001a\u00020\u0005\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\u0012\u001a\u00020\u0002\u0012\u0006\u0010\u0013\u001a\u00020\u0005\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\"\u0010#J\u001a\u0010%\u001a\u00020\r2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b%\u0010&R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b+\u0010(\u001a\u0004\b,\u0010*R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u0010#R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u0010!R\u0017\u0010\t\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b3\u00101\u001a\u0004\b4\u0010!R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b)\u00101\u001a\u0004\b5\u0010!R\u0017\u0010\u000b\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b5\u0010.\u001a\u0004\b6\u0010#R\u0017\u0010\f\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b2\u0010.\u001a\u0004\b-\u0010#R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R\u0017\u0010\u000f\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b4\u0010.\u001a\u0004\b'\u0010#R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b6\u00101\u001a\u0004\b;\u0010!R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b<\u00101\u001a\u0004\b+\u0010!R\u0017\u0010\u0012\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b=\u0010(\u001a\u0004\b>\u0010*R\u0017\u0010\u0013\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b?\u0010.\u001a\u0004\b7\u0010#R$\u0010\u0014\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b;\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR$\u0010\u0015\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b>\u0010@\u001a\u0004\bE\u0010B\"\u0004\bF\u0010DR$\u0010\u0016\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bG\u00101\u001a\u0004\b3\u0010!\"\u0004\bH\u0010IR$\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u0010J\u001a\u0004\b0\u0010K\"\u0004\bL\u0010MR$\u0010\u0019\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010@\u001a\u0004\bG\u0010B\"\u0004\bN\u0010DR$\u0010\u001a\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b9\u0010@\u001a\u0004\bO\u0010B\"\u0004\bP\u0010DR\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\bE\u00101\u001a\u0004\b<\u0010!R\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\bA\u00101\u001a\u0004\b=\u0010!R\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\bQ\u00101\u001a\u0004\b?\u0010!¨\u0006R"}, d2 = {"Lcq/l;", "", "", "linkId", "userId", "", "token", "", "linkName", "linkURL", "linkImageURL", "memberLimit", "directChatLimit", "", "isActive", "createdAt", "passCode", "desc", "privilege", "linkType", "isPushAlert", "isExpired", "iconURL", "Lcq/o;", "hostProfile", "searchable", "guestVoiceroom", "meta", "openCard", "openLinkOpenProfile", "<init>", "(JJILjava/lang/String;Ljava/lang/String;Ljava/lang/String;IIZILjava/lang/String;Ljava/lang/String;JILjava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Lcq/o;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "J", "f", "()J", "b", "s", "c", "I", "r", "d", "Ljava/lang/String;", "h", "e", "j", "g", "k", "i", "Z", "t", "()Z", "o", "l", "m", "p", "n", "Ljava/lang/Boolean;", "v", "()Ljava/lang/Boolean;", "setPushAlert", "(Ljava/lang/Boolean;)V", "u", "setExpired", "q", "setIconURL", "(Ljava/lang/String;)V", "Lcq/o;", "()Lcq/o;", "setHostProfile", "(Lcq/o;)V", "setSearchable", "getGuestVoiceroom", "setGuestVoiceroom", "w", "loco-model_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class OpenLink {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final long linkId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final long userId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final int token;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final String linkName;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final String linkURL;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    public final String linkImageURL;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    public final int memberLimit;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    public final int directChatLimit;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    public final boolean isActive;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    public final int createdAt;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
    public final String passCode;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
    public final String desc;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
    public final long privilege;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata and from toString */
    public final int linkType;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata and from toString */
    public Boolean isPushAlert;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata and from toString */
    public Boolean isExpired;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata and from toString */
    public String iconURL;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata and from toString */
    public OpenLinkUser hostProfile;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata and from toString */
    public Boolean searchable;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata and from toString */
    public Boolean guestVoiceroom;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata and from toString */
    public final String meta;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata and from toString */
    public final String openCard;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata and from toString */
    public final String openLinkOpenProfile;

    public OpenLink(long j, long j2, int i, String str, String str2, String str3, int i2, int i3, boolean z, int i4, String str4, String str5, long j3, int i5, Boolean bool, Boolean bool2, String str6, OpenLinkUser openLinkUser, Boolean bool3, Boolean bool4, String str7, String str8, String str9) {
        Intrinsics.j(str, "linkName");
        Intrinsics.j(str2, "linkURL");
        this.linkId = j;
        this.userId = j2;
        this.token = i;
        this.linkName = str;
        this.linkURL = str2;
        this.linkImageURL = str3;
        this.memberLimit = i2;
        this.directChatLimit = i3;
        this.isActive = z;
        this.createdAt = i4;
        this.passCode = str4;
        this.desc = str5;
        this.privilege = j3;
        this.linkType = i5;
        this.isPushAlert = bool;
        this.isExpired = bool2;
        this.iconURL = str6;
        this.hostProfile = openLinkUser;
        this.searchable = bool3;
        this.guestVoiceroom = bool4;
        this.meta = str7;
        this.openCard = str8;
        this.openLinkOpenProfile = str9;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getCreatedAt() {
        return this.createdAt;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getDesc() {
        return this.desc;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getDirectChatLimit() {
        return this.directChatLimit;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final OpenLinkUser getHostProfile() {
        return this.hostProfile;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getIconURL() {
        return this.iconURL;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OpenLink)) {
            return false;
        }
        OpenLink openLink = (OpenLink) other;
        return this.linkId == openLink.linkId && this.userId == openLink.userId && this.token == openLink.token && Intrinsics.e(this.linkName, openLink.linkName) && Intrinsics.e(this.linkURL, openLink.linkURL) && Intrinsics.e(this.linkImageURL, openLink.linkImageURL) && this.memberLimit == openLink.memberLimit && this.directChatLimit == openLink.directChatLimit && this.isActive == openLink.isActive && this.createdAt == openLink.createdAt && Intrinsics.e(this.passCode, openLink.passCode) && Intrinsics.e(this.desc, openLink.desc) && this.privilege == openLink.privilege && this.linkType == openLink.linkType && Intrinsics.e(this.isPushAlert, openLink.isPushAlert) && Intrinsics.e(this.isExpired, openLink.isExpired) && Intrinsics.e(this.iconURL, openLink.iconURL) && Intrinsics.e(this.hostProfile, openLink.hostProfile) && Intrinsics.e(this.searchable, openLink.searchable) && Intrinsics.e(this.guestVoiceroom, openLink.guestVoiceroom) && Intrinsics.e(this.meta, openLink.meta) && Intrinsics.e(this.openCard, openLink.openCard) && Intrinsics.e(this.openLinkOpenProfile, openLink.openLinkOpenProfile);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final long getLinkId() {
        return this.linkId;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getLinkImageURL() {
        return this.linkImageURL;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getLinkName() {
        return this.linkName;
    }

    public int hashCode() {
        int iHashCode = ((((((((Long.hashCode(this.linkId) * 31) + Long.hashCode(this.userId)) * 31) + Integer.hashCode(this.token)) * 31) + this.linkName.hashCode()) * 31) + this.linkURL.hashCode()) * 31;
        String str = this.linkImageURL;
        int iHashCode2 = (((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Integer.hashCode(this.memberLimit)) * 31) + Integer.hashCode(this.directChatLimit)) * 31) + Boolean.hashCode(this.isActive)) * 31) + Integer.hashCode(this.createdAt)) * 31;
        String str2 = this.passCode;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.desc;
        int iHashCode4 = (((((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + Long.hashCode(this.privilege)) * 31) + Integer.hashCode(this.linkType)) * 31;
        Boolean bool = this.isPushAlert;
        int iHashCode5 = (iHashCode4 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.isExpired;
        int iHashCode6 = (iHashCode5 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str4 = this.iconURL;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        OpenLinkUser openLinkUser = this.hostProfile;
        int iHashCode8 = (iHashCode7 + (openLinkUser == null ? 0 : openLinkUser.hashCode())) * 31;
        Boolean bool3 = this.searchable;
        int iHashCode9 = (iHashCode8 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.guestVoiceroom;
        int iHashCode10 = (iHashCode9 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        String str5 = this.meta;
        int iHashCode11 = (iHashCode10 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.openCard;
        int iHashCode12 = (iHashCode11 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.openLinkOpenProfile;
        return iHashCode12 + (str7 != null ? str7.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final int getLinkType() {
        return this.linkType;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final String getLinkURL() {
        return this.linkURL;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final int getMemberLimit() {
        return this.memberLimit;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final String getMeta() {
        return this.meta;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final String getOpenCard() {
        return this.openCard;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final String getOpenLinkOpenProfile() {
        return this.openLinkOpenProfile;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final String getPassCode() {
        return this.passCode;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final long getPrivilege() {
        return this.privilege;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final Boolean getSearchable() {
        return this.searchable;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final int getToken() {
        return this.token;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final long getUserId() {
        return this.userId;
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final boolean getIsActive() {
        return this.isActive;
    }

    public String toString() {
        return "OpenLink(linkId=" + this.linkId + ", userId=" + this.userId + ", token=" + this.token + ", linkName=" + this.linkName + ", linkURL=" + this.linkURL + ", linkImageURL=" + this.linkImageURL + ", memberLimit=" + this.memberLimit + ", directChatLimit=" + this.directChatLimit + ", isActive=" + this.isActive + ", createdAt=" + this.createdAt + ", passCode=" + this.passCode + ", desc=" + this.desc + ", privilege=" + this.privilege + ", linkType=" + this.linkType + ", isPushAlert=" + this.isPushAlert + ", isExpired=" + this.isExpired + ", iconURL=" + this.iconURL + ", hostProfile=" + this.hostProfile + ", searchable=" + this.searchable + ", guestVoiceroom=" + this.guestVoiceroom + ", meta=" + this.meta + ", openCard=" + this.openCard + ", openLinkOpenProfile=" + this.openLinkOpenProfile + ")";
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final Boolean getIsExpired() {
        return this.isExpired;
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    public final Boolean getIsPushAlert() {
        return this.isPushAlert;
    }
}
