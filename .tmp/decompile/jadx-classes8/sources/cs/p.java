package cs;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: FriendEntity.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\bR\b\u0007\u0018\u0000 [2\u00020\u0001:\u00012B½\u0003\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\f\u001a\u00020\b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010 \u001a\u00020\u0013\u0012\b\b\u0002\u0010!\u001a\u00020\u0013\u0012\b\b\u0002\u0010\"\u001a\u00020\u0013\u0012\b\b\u0002\u0010#\u001a\u00020\u0006\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010,\u001a\u00020\u0013¢\u0006\u0004\b-\u0010.J\u0019\u00100\u001a\u0004\u0018\u00010\b2\b\u0010/\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b0\u00101R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b6\u00103\u001a\u0004\b7\u00105R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b8\u00103\u001a\u0004\b9\u00105R\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010AR\u001a\u0010\n\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\bB\u0010?\u001a\u0004\bC\u0010AR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b7\u0010?\u001a\u0004\bD\u0010AR\u001a\u0010\f\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\bE\u0010?\u001a\u0004\bF\u0010AR\u001c\u0010\r\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\bG\u0010?\u001a\u0004\bH\u0010AR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b0\u0010?\u001a\u0004\bI\u0010AR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\bJ\u0010?\u001a\u0004\bK\u0010AR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\bL\u0010?\u001a\u0004\bM\u0010AR\u001c\u0010\u0011\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\bN\u0010?\u001a\u0004\bO\u0010AR\u001a\u0010\u0012\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\bK\u0010P\u001a\u0004\bB\u0010QR\u001a\u0010\u0014\u001a\u00020\u00138\u0006X\u0087\u0004¢\u0006\f\n\u0004\bR\u0010S\u001a\u0004\b>\u0010TR \u0010\u0015\u001a\u00020\u00138\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bU\u0010S\u0012\u0004\bV\u0010W\u001a\u0004\b8\u0010TR\u001a\u0010\u0016\u001a\u00020\u00138\u0006X\u0087\u0004¢\u0006\f\n\u0004\bX\u0010S\u001a\u0004\bN\u0010TR\u001a\u0010\u0017\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\bY\u0010;\u001a\u0004\bZ\u0010=R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\bF\u0010?\u001a\u0004\b[\u0010AR\u001c\u0010\u0019\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\\\u0010?\u001a\u0004\b:\u0010AR\u001c\u0010\u001a\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b]\u0010?\u001a\u0004\bL\u0010AR\u001c\u0010\u001b\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010?\u001a\u0004\b\u0018\u0010AR\u001a\u0010\u001c\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\bM\u0010;\u001a\u0004\b^\u0010=R\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\bC\u00103\u001a\u0004\b_\u00105R\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\bH\u00103\u001a\u0004\b6\u00105R\u001c\u0010\u001f\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\bZ\u0010?\u001a\u0004\bX\u0010AR\u001a\u0010 \u001a\u00020\u00138\u0006X\u0087\u0004¢\u0006\f\n\u0004\b4\u0010S\u001a\u0004\bR\u0010TR\u001a\u0010!\u001a\u00020\u00138\u0006X\u0087\u0004¢\u0006\f\n\u0004\bI\u0010S\u001a\u0004\b`\u0010TR\u001a\u0010\"\u001a\u00020\u00138\u0006X\u0087\u0004¢\u0006\f\n\u0004\b`\u0010S\u001a\u0004\bP\u0010TR \u0010#\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bD\u0010;\u0012\u0004\ba\u0010W\u001a\u0004\bY\u0010=R\u001c\u0010$\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b<\u0010?\u001a\u0004\bU\u0010AR\u001c\u0010%\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\bb\u0010?\u001a\u0004\bE\u0010AR\u001c\u0010&\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\bO\u0010c\u001a\u0004\bJ\u0010dR\u001c\u0010'\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b_\u00103\u001a\u0004\bG\u00105R\u001c\u0010(\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b;\u00103\u001a\u0004\b]\u00105R\u001c\u0010)\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\bP\u00103\u001a\u0004\b\\\u00105R\u001c\u0010*\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b9\u00103\u001a\u0004\bb\u00105R\u001c\u0010+\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b^\u0010?\u001a\u0004\b2\u0010AR\u001a\u0010,\u001a\u00020\u00138\u0006X\u0087\u0004¢\u0006\f\n\u0004\b@\u0010S\u001a\u0004\b;\u0010T¨\u0006e"}, d2 = {"Lcs/p;", "", "", "primaryKey", "contactId", "userId", "", "relation", "", "uuid", "phoneNumber", "rawPhoneNumber", "name", "phoneticName", "profileImageUrl", "fullProfileImageUrl", "originalProfileImageUrl", "statusMessage", "chatId", "", "brandNew", "blocked", "favorite", "position", "v", "boardV", "ext", "nickname", "userType", "storyUserId", "accountId", "linkedServices", "hidden", "purged", "suspended", "memberType", "involvedChatIds", "contactName", "encryptType", "createdAt", "newBadgeUpdatedAt", "newBadgeSeenAt", "statusActionToken", "accessPermit", "suspectedImpostor", "<init>", "(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JZZZILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Long;Ljava/lang/Long;Ljava/lang/String;ZZZILjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Z)V", "encryptedString", "j", "(Ljava/lang/String;)Ljava/lang/String;", "a", "Ljava/lang/Long;", "A", "()Ljava/lang/Long;", "b", "g", "c", "K", "d", "I", "E", "()I", "e", "Ljava/lang/String;", "M", "()Ljava/lang/String;", "f", "x", "D", "h", "s", "i", "y", "B", "k", "n", "l", "w", "m", "G", "J", "()J", "o", "Z", "()Z", "p", "getBlocked$annotations", "()V", "q", "r", "z", "N", "t", "u", "L", "H", "C", "getMemberType$annotations", "F", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class p {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    public final boolean hidden;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    public final boolean purged;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public final boolean suspended;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public final int memberType;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public final String involvedChatIds;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public final String contactName;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    public final Integer encryptType;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    public final Long createdAt;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    public final Long newBadgeUpdatedAt;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    public final Long newBadgeSeenAt;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    public final Long statusActionToken;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    public final String accessPermit;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    public final boolean suspectedImpostor;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Long primaryKey;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Long contactId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Long userId;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final int relation;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final String uuid;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final String phoneNumber;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final String rawPhoneNumber;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final String name;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final String phoneticName;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final String profileImageUrl;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final String fullProfileImageUrl;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final String originalProfileImageUrl;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final String statusMessage;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final long chatId;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final boolean brandNew;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public final boolean blocked;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public final boolean favorite;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public final int position;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public final String v;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public final String boardV;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public final String ext;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public final String nickname;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public final int userType;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public final Long storyUserId;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    public final Long accountId;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    public final String linkedServices;

    public p(Long l, Long l2, Long l3, int i, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, long j, boolean z, boolean z2, boolean z3, int i2, String str10, String str11, String str12, String str13, int i3, Long l4, Long l5, String str14, boolean z4, boolean z5, boolean z6, int i4, String str15, String str16, Integer num, Long l6, Long l7, Long l8, Long l9, String str17, boolean z7) {
        Intrinsics.j(str2, "phoneNumber");
        Intrinsics.j(str4, "name");
        this.primaryKey = l;
        this.contactId = l2;
        this.userId = l3;
        this.relation = i;
        this.uuid = str;
        this.phoneNumber = str2;
        this.rawPhoneNumber = str3;
        this.name = str4;
        this.phoneticName = str5;
        this.profileImageUrl = str6;
        this.fullProfileImageUrl = str7;
        this.originalProfileImageUrl = str8;
        this.statusMessage = str9;
        this.chatId = j;
        this.brandNew = z;
        this.blocked = z2;
        this.favorite = z3;
        this.position = i2;
        this.v = str10;
        this.boardV = str11;
        this.ext = str12;
        this.nickname = str13;
        this.userType = i3;
        this.storyUserId = l4;
        this.accountId = l5;
        this.linkedServices = str14;
        this.hidden = z4;
        this.purged = z5;
        this.suspended = z6;
        this.memberType = i4;
        this.involvedChatIds = str15;
        this.contactName = str16;
        this.encryptType = num;
        this.createdAt = l6;
        this.newBadgeUpdatedAt = l7;
        this.newBadgeSeenAt = l8;
        this.statusActionToken = l9;
        this.accessPermit = str17;
        this.suspectedImpostor = z7;
    }

    /* JADX INFO: renamed from: A, reason: from getter */
    public final Long getPrimaryKey() {
        return this.primaryKey;
    }

    /* JADX INFO: renamed from: B, reason: from getter */
    public final String getProfileImageUrl() {
        return this.profileImageUrl;
    }

    /* JADX INFO: renamed from: C, reason: from getter */
    public final boolean getPurged() {
        return this.purged;
    }

    /* JADX INFO: renamed from: D, reason: from getter */
    public final String getRawPhoneNumber() {
        return this.rawPhoneNumber;
    }

    /* JADX INFO: renamed from: E, reason: from getter */
    public final int getRelation() {
        return this.relation;
    }

    /* JADX INFO: renamed from: F, reason: from getter */
    public final Long getStatusActionToken() {
        return this.statusActionToken;
    }

    /* JADX INFO: renamed from: G, reason: from getter */
    public final String getStatusMessage() {
        return this.statusMessage;
    }

    /* JADX INFO: renamed from: H, reason: from getter */
    public final Long getStoryUserId() {
        return this.storyUserId;
    }

    /* JADX INFO: renamed from: I, reason: from getter */
    public final boolean getSuspectedImpostor() {
        return this.suspectedImpostor;
    }

    /* JADX INFO: renamed from: J, reason: from getter */
    public final boolean getSuspended() {
        return this.suspended;
    }

    /* JADX INFO: renamed from: K, reason: from getter */
    public final Long getUserId() {
        return this.userId;
    }

    /* JADX INFO: renamed from: L, reason: from getter */
    public final int getUserType() {
        return this.userType;
    }

    /* JADX INFO: renamed from: M, reason: from getter */
    public final String getUuid() {
        return this.uuid;
    }

    /* JADX INFO: renamed from: N, reason: from getter */
    public final String getV() {
        return this.v;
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
    public final boolean getBlocked() {
        return this.blocked;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getBoardV() {
        return this.boardV;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final boolean getBrandNew() {
        return this.brandNew;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final long getChatId() {
        return this.chatId;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final Long getContactId() {
        return this.contactId;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getContactName() {
        return this.contactName;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final Long getCreatedAt() {
        return this.createdAt;
    }

    public final String j(String encryptedString) {
        Object objB;
        String str;
        Integer num = this.encryptType;
        if (num == null) {
            return encryptedString;
        }
        int iIntValue = num.intValue();
        if (this.encryptType.intValue() > 0) {
            try {
                Result.Companion companion = Result.D;
                objB = Result.b(com.kakao.talk.util.f.b.a(iIntValue).a(encryptedString));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.D;
                objB = Result.b(ResultKt.a(th));
            }
            Result.e(objB);
            if (Result.g(objB)) {
                objB = encryptedString;
            }
            str = (String) objB;
        } else {
            str = encryptedString;
        }
        return str == null ? encryptedString : str;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final Integer getEncryptType() {
        return this.encryptType;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final String getExt() {
        return this.ext;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final boolean getFavorite() {
        return this.favorite;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final String getFullProfileImageUrl() {
        return this.fullProfileImageUrl;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final boolean getHidden() {
        return this.hidden;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final String getInvolvedChatIds() {
        return this.involvedChatIds;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final String getLinkedServices() {
        return this.linkedServices;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final int getMemberType() {
        return this.memberType;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final Long getNewBadgeSeenAt() {
        return this.newBadgeSeenAt;
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final Long getNewBadgeUpdatedAt() {
        return this.newBadgeUpdatedAt;
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    public final String getNickname() {
        return this.nickname;
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public final String getOriginalProfileImageUrl() {
        return this.originalProfileImageUrl;
    }

    /* JADX INFO: renamed from: x, reason: from getter */
    public final String getPhoneNumber() {
        return this.phoneNumber;
    }

    /* JADX INFO: renamed from: y, reason: from getter */
    public final String getPhoneticName() {
        return this.phoneticName;
    }

    /* JADX INFO: renamed from: z, reason: from getter */
    public final int getPosition() {
        return this.position;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.getPhiList()" because "resultVar" is null
        	at jadx.core.dex.visitors.InitCodeVariables.collectConnectedVars(InitCodeVariables.java:119)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:82)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:48)
        	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:29)
        */
    public /* synthetic */ p(java.lang.Long r45, java.lang.Long r46, java.lang.Long r47, int r48, java.lang.String r49, java.lang.String r50, java.lang.String r51, java.lang.String r52, java.lang.String r53, java.lang.String r54, java.lang.String r55, java.lang.String r56, java.lang.String r57, long r58, boolean r60, boolean r61, boolean r62, int r63, java.lang.String r64, java.lang.String r65, java.lang.String r66, java.lang.String r67, int r68, java.lang.Long r69, java.lang.Long r70, java.lang.String r71, boolean r72, boolean r73, boolean r74, int r75, java.lang.String r76, java.lang.String r77, java.lang.Integer r78, java.lang.Long r79, java.lang.Long r80, java.lang.Long r81, java.lang.Long r82, java.lang.String r83, boolean r84, int r85, int r86, kotlin.jvm.internal.DefaultConstructorMarker r87) {
        /*
            Method dump skipped, instruction units count: 408
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cs.p.<init>(java.lang.Long, java.lang.Long, java.lang.Long, int, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, long, boolean, boolean, boolean, int, java.lang.String, java.lang.String, java.lang.String, java.lang.String, int, java.lang.Long, java.lang.Long, java.lang.String, boolean, boolean, boolean, int, java.lang.String, java.lang.String, java.lang.Integer, java.lang.Long, java.lang.Long, java.lang.Long, java.lang.Long, java.lang.String, boolean, int, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
