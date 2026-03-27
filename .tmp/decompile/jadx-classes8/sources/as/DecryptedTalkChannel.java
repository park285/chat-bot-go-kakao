package as;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: as.x, reason: case insensitive filesystem and from toString */
/* JADX INFO: compiled from: TalkChannelDao.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b9\b\u0087\b\u0018\u00002\u00020\u0001BÁ\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\u000b\u001a\u00020\u0004\u0012\b\u0010\f\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\r\u001a\u00020\u0004\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\u000f\u001a\u00020\t\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0004\u0012\u0006\u0010\u0013\u001a\u00020\u0007\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0004\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0017\u001a\u00020\u0007\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010!\u001a\u00020\u00042\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b!\u0010\"R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b#\u0010%R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b&\u0010(R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b)\u0010+R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b,\u0010.R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b/\u0010\u001dR\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b1\u0010'\u001a\u0004\b1\u0010(R\u0019\u0010\f\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b2\u00100\u001a\u0004\b2\u0010\u001dR\u0017\u0010\r\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b3\u0010'\u001a\u0004\b3\u0010(R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b4\u00100\u001a\u0004\b4\u0010\u001dR\u0017\u0010\u000f\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b5\u00100\u001a\u0004\b5\u0010\u001dR\u0019\u0010\u0010\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b6\u00100\u001a\u0004\b6\u0010\u001dR\u0019\u0010\u0011\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b7\u00100\u001a\u0004\b7\u0010\u001dR\u0017\u0010\u0012\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b8\u0010'\u001a\u0004\b9\u0010(R\u0017\u0010\u0013\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b8\u0010\u001fR\u0019\u0010\u0014\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b<\u00100\u001a\u0004\b:\u0010\u001dR\u0017\u0010\u0015\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b=\u0010'\u001a\u0004\b<\u0010(R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b>\u0010$\u001a\u0004\b=\u0010%R\u0017\u0010\u0017\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b?\u0010;\u001a\u0004\b>\u0010\u001fR\u0019\u0010\u0018\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b@\u00100\u001a\u0004\b?\u0010\u001dR\u0019\u0010\u0019\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\bA\u00100\u001a\u0004\b@\u0010\u001d¨\u0006B"}, d2 = {"Las/x;", "", "", "accountId", "", "brandNew", "chatId", "", "encType", "", "ext", "favorite", "fullProfileImageUrl", "hidden", "involvedChatIds", "name", "originalProfileImageUrl", "profileImageUrl", "purged", "relation", "statusMessage", "suspended", "userId", "userType", "uuid", "v", "<init>", "(Ljava/lang/Long;ZJLjava/lang/Integer;Ljava/lang/String;ZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;ZLjava/lang/Long;ILjava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/Long;", "()Ljava/lang/Long;", "b", "Z", "()Z", "c", "J", "()J", "d", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "e", "Ljava/lang/String;", "f", "g", "h", "i", "j", "k", "l", "m", "getPurged", "n", "I", "o", "p", "q", "r", "s", "t", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class DecryptedTalkChannel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final Long accountId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean brandNew;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final long chatId;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final Integer encType;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final String ext;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    public final boolean favorite;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    public final String fullProfileImageUrl;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    public final boolean hidden;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    public final String involvedChatIds;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    public final String name;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
    public final String originalProfileImageUrl;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
    public final String profileImageUrl;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
    public final boolean purged;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata and from toString */
    public final int relation;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata and from toString */
    public final String statusMessage;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata and from toString */
    public final boolean suspended;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata and from toString */
    public final Long userId;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata and from toString */
    public final int userType;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata and from toString */
    public final String uuid;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata and from toString */
    public final String v;

    public DecryptedTalkChannel(Long l, boolean z, long j, Integer num, String str, boolean z2, String str2, boolean z3, String str3, String str4, String str5, String str6, boolean z4, int i, String str7, boolean z5, Long l2, int i2, String str8, String str9) {
        Intrinsics.j(str4, "name");
        this.accountId = l;
        this.brandNew = z;
        this.chatId = j;
        this.encType = num;
        this.ext = str;
        this.favorite = z2;
        this.fullProfileImageUrl = str2;
        this.hidden = z3;
        this.involvedChatIds = str3;
        this.name = str4;
        this.originalProfileImageUrl = str5;
        this.profileImageUrl = str6;
        this.purged = z4;
        this.relation = i;
        this.statusMessage = str7;
        this.suspended = z5;
        this.userId = l2;
        this.userType = i2;
        this.uuid = str8;
        this.v = str9;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Long getAccountId() {
        return this.accountId;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getBrandNew() {
        return this.brandNew;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final long getChatId() {
        return this.chatId;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Integer getEncType() {
        return this.encType;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getExt() {
        return this.ext;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DecryptedTalkChannel)) {
            return false;
        }
        DecryptedTalkChannel decryptedTalkChannel = (DecryptedTalkChannel) other;
        return Intrinsics.e(this.accountId, decryptedTalkChannel.accountId) && this.brandNew == decryptedTalkChannel.brandNew && this.chatId == decryptedTalkChannel.chatId && Intrinsics.e(this.encType, decryptedTalkChannel.encType) && Intrinsics.e(this.ext, decryptedTalkChannel.ext) && this.favorite == decryptedTalkChannel.favorite && Intrinsics.e(this.fullProfileImageUrl, decryptedTalkChannel.fullProfileImageUrl) && this.hidden == decryptedTalkChannel.hidden && Intrinsics.e(this.involvedChatIds, decryptedTalkChannel.involvedChatIds) && Intrinsics.e(this.name, decryptedTalkChannel.name) && Intrinsics.e(this.originalProfileImageUrl, decryptedTalkChannel.originalProfileImageUrl) && Intrinsics.e(this.profileImageUrl, decryptedTalkChannel.profileImageUrl) && this.purged == decryptedTalkChannel.purged && this.relation == decryptedTalkChannel.relation && Intrinsics.e(this.statusMessage, decryptedTalkChannel.statusMessage) && this.suspended == decryptedTalkChannel.suspended && Intrinsics.e(this.userId, decryptedTalkChannel.userId) && this.userType == decryptedTalkChannel.userType && Intrinsics.e(this.uuid, decryptedTalkChannel.uuid) && Intrinsics.e(this.v, decryptedTalkChannel.v);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final boolean getFavorite() {
        return this.favorite;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getFullProfileImageUrl() {
        return this.fullProfileImageUrl;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final boolean getHidden() {
        return this.hidden;
    }

    public int hashCode() {
        Long l = this.accountId;
        int iHashCode = (((((l == null ? 0 : l.hashCode()) * 31) + Boolean.hashCode(this.brandNew)) * 31) + Long.hashCode(this.chatId)) * 31;
        Integer num = this.encType;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.ext;
        int iHashCode3 = (((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.favorite)) * 31;
        String str2 = this.fullProfileImageUrl;
        int iHashCode4 = (((iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31) + Boolean.hashCode(this.hidden)) * 31;
        String str3 = this.involvedChatIds;
        int iHashCode5 = (((iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.name.hashCode()) * 31;
        String str4 = this.originalProfileImageUrl;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.profileImageUrl;
        int iHashCode7 = (((((iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31) + Boolean.hashCode(this.purged)) * 31) + Integer.hashCode(this.relation)) * 31;
        String str6 = this.statusMessage;
        int iHashCode8 = (((iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31) + Boolean.hashCode(this.suspended)) * 31;
        Long l2 = this.userId;
        int iHashCode9 = (((iHashCode8 + (l2 == null ? 0 : l2.hashCode())) * 31) + Integer.hashCode(this.userType)) * 31;
        String str7 = this.uuid;
        int iHashCode10 = (iHashCode9 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.v;
        return iHashCode10 + (str8 != null ? str8.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getInvolvedChatIds() {
        return this.involvedChatIds;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final String getOriginalProfileImageUrl() {
        return this.originalProfileImageUrl;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final String getProfileImageUrl() {
        return this.profileImageUrl;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final int getRelation() {
        return this.relation;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final String getStatusMessage() {
        return this.statusMessage;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final boolean getSuspended() {
        return this.suspended;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final Long getUserId() {
        return this.userId;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final int getUserType() {
        return this.userType;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final String getUuid() {
        return this.uuid;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final String getV() {
        return this.v;
    }

    public String toString() {
        return "DecryptedTalkChannel(accountId=" + this.accountId + ", brandNew=" + this.brandNew + ", chatId=" + this.chatId + ", encType=" + this.encType + ", ext=" + this.ext + ", favorite=" + this.favorite + ", fullProfileImageUrl=" + this.fullProfileImageUrl + ", hidden=" + this.hidden + ", involvedChatIds=" + this.involvedChatIds + ", name=" + this.name + ", originalProfileImageUrl=" + this.originalProfileImageUrl + ", profileImageUrl=" + this.profileImageUrl + ", purged=" + this.purged + ", relation=" + this.relation + ", statusMessage=" + this.statusMessage + ", suspended=" + this.suspended + ", userId=" + this.userId + ", userType=" + this.userType + ", uuid=" + this.uuid + ", v=" + this.v + ")";
    }

    public /* synthetic */ DecryptedTalkChannel(Long l, boolean z, long j, Integer num, String str, boolean z2, String str2, boolean z3, String str3, String str4, String str5, String str6, boolean z4, int i, String str7, boolean z5, Long l2, int i2, String str8, String str9, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(l, z, j, num, str, z2, str2, z3, str3, str4, str5, str6, (i3 & 4096) != 0 ? false : z4, i, str7, (i3 & Op.c.OPENLINK_ILLEGAL_BLIND) != 0 ? false : z5, l2, i2, str8, str9);
    }
}
