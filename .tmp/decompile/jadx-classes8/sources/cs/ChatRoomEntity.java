package cs;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: cs.g, reason: case insensitive filesystem and from toString */
/* JADX INFO: compiled from: ChatRoomEntity.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b;\b\u0087\b\u0018\u00002\u00020\u0001Bµ\u0002\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010 \u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b#\u0010$J\u0010\u0010%\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b%\u0010&J\u0010\u0010'\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b'\u0010(J\u001a\u0010*\u001a\u00020\u00162\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b*\u0010+R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u001a\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u0010&R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b2\u00105\u001a\u0004\b7\u0010&R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b8\u00105\u001a\u0004\b0\u0010&R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b.\u0010-\u001a\u0004\b9\u0010/R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b:\u00105\u001a\u0004\b;\u0010&R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b<\u0010-\u001a\u0004\b=\u0010/R\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010AR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b9\u00105\u001a\u0004\bB\u0010&R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b;\u00105\u001a\u0004\bC\u0010&R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\bD\u00105\u001a\u0004\bE\u0010&R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\bF\u00105\u001a\u0004\b8\u0010&R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\bG\u0010-\u001a\u0004\bF\u0010/R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\bH\u0010-\u001a\u0004\bH\u0010/R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b=\u0010?\u001a\u0004\b,\u0010AR\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\bI\u00105\u001a\u0004\bJ\u0010&R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006X\u0087\u0004¢\u0006\f\n\u0004\b7\u0010K\u001a\u0004\bL\u0010MR\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\bJ\u00105\u001a\u0004\b\u0010\u0010&R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\bN\u0010?\u001a\u0004\b<\u0010AR\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\bO\u0010-\u001a\u0004\bP\u0010/R\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010-\u001a\u0004\bG\u0010/R\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\bP\u00105\u001a\u0004\bD\u0010&R\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\bC\u0010-\u001a\u0004\bI\u0010/R\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b6\u00105\u001a\u0004\bN\u0010&R\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b@\u00105\u001a\u0004\b:\u0010&R\u001c\u0010 \u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\bE\u00105\u001a\u0004\b4\u0010&R\u001c\u0010!\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\bB\u0010-\u001a\u0004\bO\u0010/R\u001c\u0010\"\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\bL\u0010-\u001a\u0004\b>\u0010/¨\u0006Q"}, d2 = {"Lcs/g;", "", "", "id", "chatId", "", "type", "members", "activeMemberIds", "lastLogId", "lastMessage", "lastUpdatedAt", "", "unreadCount", "watermarks", "temporaryMessage", "v", "ext", "lastReadLogId", "lastUpdateSeenId", "activeMemberCount", "meta", "", "isHint", "privateMeta", "lastChatLogType", "schatToken", "lastSkeyToken", "lastPkTokens", "linkId", "moimMeta", "inviteInfo", "blindedMemberIds", "muteUntilAt", "lastJoinedLogId", "<init>", "(Ljava/lang/Long;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/Long;", "f", "()Ljava/lang/Long;", "b", "J", "d", "()J", "c", "Ljava/lang/String;", "y", "r", "e", "j", "g", "k", "h", "p", "i", "Ljava/lang/Integer;", "z", "()Ljava/lang/Integer;", "B", "x", "l", "A", "m", "n", "o", "q", "s", "Ljava/lang/Boolean;", "C", "()Ljava/lang/Boolean;", "t", "u", "w", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ChatRoomEntity {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata and from toString */
    public final String blindedMemberIds;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata and from toString */
    public final Long muteUntilAt;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata and from toString */
    public final Long lastJoinedLogId;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final Long id;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final long chatId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final String type;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final String members;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final String activeMemberIds;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    public final Long lastLogId;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    public final String lastMessage;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    public final Long lastUpdatedAt;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    public final Integer unreadCount;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    public final String watermarks;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
    public final String temporaryMessage;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
    public final String v;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
    public final String ext;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata and from toString */
    public final Long lastReadLogId;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata and from toString */
    public final Long lastUpdateSeenId;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata and from toString */
    public final Integer activeMemberCount;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata and from toString */
    public final String meta;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata and from toString */
    public final Boolean isHint;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata and from toString */
    public final String privateMeta;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata and from toString */
    public final Integer lastChatLogType;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata and from toString */
    public final Long schatToken;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata and from toString */
    public final Long lastSkeyToken;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata and from toString */
    public final String lastPkTokens;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata and from toString */
    public final Long linkId;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata and from toString */
    public final String moimMeta;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata and from toString */
    public final String inviteInfo;

    public ChatRoomEntity(Long l, long j, String str, String str2, String str3, Long l2, String str4, Long l3, Integer num, String str5, String str6, String str7, String str8, Long l4, Long l5, Integer num2, String str9, Boolean bool, String str10, Integer num3, Long l6, Long l7, String str11, Long l8, String str12, String str13, String str14, Long l9, Long l10) {
        this.id = l;
        this.chatId = j;
        this.type = str;
        this.members = str2;
        this.activeMemberIds = str3;
        this.lastLogId = l2;
        this.lastMessage = str4;
        this.lastUpdatedAt = l3;
        this.unreadCount = num;
        this.watermarks = str5;
        this.temporaryMessage = str6;
        this.v = str7;
        this.ext = str8;
        this.lastReadLogId = l4;
        this.lastUpdateSeenId = l5;
        this.activeMemberCount = num2;
        this.meta = str9;
        this.isHint = bool;
        this.privateMeta = str10;
        this.lastChatLogType = num3;
        this.schatToken = l6;
        this.lastSkeyToken = l7;
        this.lastPkTokens = str11;
        this.linkId = l8;
        this.moimMeta = str12;
        this.inviteInfo = str13;
        this.blindedMemberIds = str14;
        this.muteUntilAt = l9;
        this.lastJoinedLogId = l10;
    }

    /* JADX INFO: renamed from: A, reason: from getter */
    public final String getV() {
        return this.v;
    }

    /* JADX INFO: renamed from: B, reason: from getter */
    public final String getWatermarks() {
        return this.watermarks;
    }

    /* JADX INFO: renamed from: C, reason: from getter */
    public final Boolean getIsHint() {
        return this.isHint;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Integer getActiveMemberCount() {
        return this.activeMemberCount;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getActiveMemberIds() {
        return this.activeMemberIds;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getBlindedMemberIds() {
        return this.blindedMemberIds;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final long getChatId() {
        return this.chatId;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getExt() {
        return this.ext;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChatRoomEntity)) {
            return false;
        }
        ChatRoomEntity chatRoomEntity = (ChatRoomEntity) other;
        return Intrinsics.e(this.id, chatRoomEntity.id) && this.chatId == chatRoomEntity.chatId && Intrinsics.e(this.type, chatRoomEntity.type) && Intrinsics.e(this.members, chatRoomEntity.members) && Intrinsics.e(this.activeMemberIds, chatRoomEntity.activeMemberIds) && Intrinsics.e(this.lastLogId, chatRoomEntity.lastLogId) && Intrinsics.e(this.lastMessage, chatRoomEntity.lastMessage) && Intrinsics.e(this.lastUpdatedAt, chatRoomEntity.lastUpdatedAt) && Intrinsics.e(this.unreadCount, chatRoomEntity.unreadCount) && Intrinsics.e(this.watermarks, chatRoomEntity.watermarks) && Intrinsics.e(this.temporaryMessage, chatRoomEntity.temporaryMessage) && Intrinsics.e(this.v, chatRoomEntity.v) && Intrinsics.e(this.ext, chatRoomEntity.ext) && Intrinsics.e(this.lastReadLogId, chatRoomEntity.lastReadLogId) && Intrinsics.e(this.lastUpdateSeenId, chatRoomEntity.lastUpdateSeenId) && Intrinsics.e(this.activeMemberCount, chatRoomEntity.activeMemberCount) && Intrinsics.e(this.meta, chatRoomEntity.meta) && Intrinsics.e(this.isHint, chatRoomEntity.isHint) && Intrinsics.e(this.privateMeta, chatRoomEntity.privateMeta) && Intrinsics.e(this.lastChatLogType, chatRoomEntity.lastChatLogType) && Intrinsics.e(this.schatToken, chatRoomEntity.schatToken) && Intrinsics.e(this.lastSkeyToken, chatRoomEntity.lastSkeyToken) && Intrinsics.e(this.lastPkTokens, chatRoomEntity.lastPkTokens) && Intrinsics.e(this.linkId, chatRoomEntity.linkId) && Intrinsics.e(this.moimMeta, chatRoomEntity.moimMeta) && Intrinsics.e(this.inviteInfo, chatRoomEntity.inviteInfo) && Intrinsics.e(this.blindedMemberIds, chatRoomEntity.blindedMemberIds) && Intrinsics.e(this.muteUntilAt, chatRoomEntity.muteUntilAt) && Intrinsics.e(this.lastJoinedLogId, chatRoomEntity.lastJoinedLogId);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final Long getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getInviteInfo() {
        return this.inviteInfo;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final Integer getLastChatLogType() {
        return this.lastChatLogType;
    }

    public int hashCode() {
        Long l = this.id;
        int iHashCode = (((l == null ? 0 : l.hashCode()) * 31) + Long.hashCode(this.chatId)) * 31;
        String str = this.type;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.members;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.activeMemberIds;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Long l2 = this.lastLogId;
        int iHashCode5 = (iHashCode4 + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str4 = this.lastMessage;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Long l3 = this.lastUpdatedAt;
        int iHashCode7 = (iHashCode6 + (l3 == null ? 0 : l3.hashCode())) * 31;
        Integer num = this.unreadCount;
        int iHashCode8 = (iHashCode7 + (num == null ? 0 : num.hashCode())) * 31;
        String str5 = this.watermarks;
        int iHashCode9 = (iHashCode8 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.temporaryMessage;
        int iHashCode10 = (iHashCode9 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.v;
        int iHashCode11 = (iHashCode10 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.ext;
        int iHashCode12 = (iHashCode11 + (str8 == null ? 0 : str8.hashCode())) * 31;
        Long l4 = this.lastReadLogId;
        int iHashCode13 = (iHashCode12 + (l4 == null ? 0 : l4.hashCode())) * 31;
        Long l5 = this.lastUpdateSeenId;
        int iHashCode14 = (iHashCode13 + (l5 == null ? 0 : l5.hashCode())) * 31;
        Integer num2 = this.activeMemberCount;
        int iHashCode15 = (iHashCode14 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str9 = this.meta;
        int iHashCode16 = (iHashCode15 + (str9 == null ? 0 : str9.hashCode())) * 31;
        Boolean bool = this.isHint;
        int iHashCode17 = (iHashCode16 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str10 = this.privateMeta;
        int iHashCode18 = (iHashCode17 + (str10 == null ? 0 : str10.hashCode())) * 31;
        Integer num3 = this.lastChatLogType;
        int iHashCode19 = (iHashCode18 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Long l6 = this.schatToken;
        int iHashCode20 = (iHashCode19 + (l6 == null ? 0 : l6.hashCode())) * 31;
        Long l7 = this.lastSkeyToken;
        int iHashCode21 = (iHashCode20 + (l7 == null ? 0 : l7.hashCode())) * 31;
        String str11 = this.lastPkTokens;
        int iHashCode22 = (iHashCode21 + (str11 == null ? 0 : str11.hashCode())) * 31;
        Long l8 = this.linkId;
        int iHashCode23 = (iHashCode22 + (l8 == null ? 0 : l8.hashCode())) * 31;
        String str12 = this.moimMeta;
        int iHashCode24 = (iHashCode23 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.inviteInfo;
        int iHashCode25 = (iHashCode24 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.blindedMemberIds;
        int iHashCode26 = (iHashCode25 + (str14 == null ? 0 : str14.hashCode())) * 31;
        Long l9 = this.muteUntilAt;
        int iHashCode27 = (iHashCode26 + (l9 == null ? 0 : l9.hashCode())) * 31;
        Long l10 = this.lastJoinedLogId;
        return iHashCode27 + (l10 != null ? l10.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final Long getLastJoinedLogId() {
        return this.lastJoinedLogId;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final Long getLastLogId() {
        return this.lastLogId;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final String getLastMessage() {
        return this.lastMessage;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final String getLastPkTokens() {
        return this.lastPkTokens;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final Long getLastReadLogId() {
        return this.lastReadLogId;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final Long getLastSkeyToken() {
        return this.lastSkeyToken;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final Long getLastUpdateSeenId() {
        return this.lastUpdateSeenId;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final Long getLastUpdatedAt() {
        return this.lastUpdatedAt;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final Long getLinkId() {
        return this.linkId;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final String getMembers() {
        return this.members;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final String getMeta() {
        return this.meta;
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final String getMoimMeta() {
        return this.moimMeta;
    }

    public String toString() {
        return "ChatRoomEntity(id=" + this.id + ", chatId=" + this.chatId + ", type=" + this.type + ", members=" + this.members + ", activeMemberIds=" + this.activeMemberIds + ", lastLogId=" + this.lastLogId + ", lastMessage=" + this.lastMessage + ", lastUpdatedAt=" + this.lastUpdatedAt + ", unreadCount=" + this.unreadCount + ", watermarks=" + this.watermarks + ", temporaryMessage=" + this.temporaryMessage + ", v=" + this.v + ", ext=" + this.ext + ", lastReadLogId=" + this.lastReadLogId + ", lastUpdateSeenId=" + this.lastUpdateSeenId + ", activeMemberCount=" + this.activeMemberCount + ", meta=" + this.meta + ", isHint=" + this.isHint + ", privateMeta=" + this.privateMeta + ", lastChatLogType=" + this.lastChatLogType + ", schatToken=" + this.schatToken + ", lastSkeyToken=" + this.lastSkeyToken + ", lastPkTokens=" + this.lastPkTokens + ", linkId=" + this.linkId + ", moimMeta=" + this.moimMeta + ", inviteInfo=" + this.inviteInfo + ", blindedMemberIds=" + this.blindedMemberIds + ", muteUntilAt=" + this.muteUntilAt + ", lastJoinedLogId=" + this.lastJoinedLogId + ")";
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final Long getMuteUntilAt() {
        return this.muteUntilAt;
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    public final String getPrivateMeta() {
        return this.privateMeta;
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public final Long getSchatToken() {
        return this.schatToken;
    }

    /* JADX INFO: renamed from: x, reason: from getter */
    public final String getTemporaryMessage() {
        return this.temporaryMessage;
    }

    /* JADX INFO: renamed from: y, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: z, reason: from getter */
    public final Integer getUnreadCount() {
        return this.unreadCount;
    }
}
