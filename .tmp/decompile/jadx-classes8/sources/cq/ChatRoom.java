package cq;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: cq.g, reason: from toString */
/* JADX INFO: compiled from: ChatRoom.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b0\b\u0086\b\u0018\u00002\u00020\u0001BÅ\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007\u0012\b\b\u0002\u0010\f\u001a\u00020\u0002\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0004\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0007\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0004\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0007\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0015\u001a\u00020\u0013\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0017\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010 \u001a\u00020\u0017¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\"\u0010#J\r\u0010$\u001a\u00020\u0013¢\u0006\u0004\b$\u0010%J\r\u0010&\u001a\u00020\u0017¢\u0006\u0004\b&\u0010!J\r\u0010'\u001a\u00020\u0017¢\u0006\u0004\b'\u0010!J\u0010\u0010(\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b(\u0010#J\u0010\u0010)\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b)\u0010!J\u001a\u0010+\u001a\u00020\u00132\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b+\u0010,R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u0010\u001fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u0010#R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b2\u0010.\u001a\u0004\b3\u0010\u001fR\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\u00078\u0006¢\u0006\f\n\u0004\b&\u00105\u001a\u0004\b-\u00107R\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001e\u00105\u001a\u0004\b8\u00107R\u0014\u0010\f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010.R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b \u00100\u001a\u0004\b:\u0010#R\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00078\u0006¢\u0006\f\n\u0004\b6\u00105\u001a\u0004\b;\u00107R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b:\u00100\u001a\u0004\b<\u0010#R\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00078\u0006¢\u0006\f\n\u0004\b;\u00105\u001a\u0004\b4\u00107R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b'\u0010=\u001a\u0004\b>\u0010%R\u0017\u0010\u0015\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b?\u0010=\u001a\u0004\b2\u0010%R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b3\u00100\u001a\u0004\b@\u0010#R\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006¢\u0006\f\n\u0004\b1\u0010A\u001a\u0004\bB\u0010CR\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b8\u00100\u001a\u0004\b9\u0010#R\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00178\u0006¢\u0006\f\n\u0004\b$\u0010A\u001a\u0004\bD\u0010CR\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\b\"\u0010E\u001a\u0004\b?\u0010F¨\u0006G"}, d2 = {"Lcq/g;", "", "", "chatId", "", "type", "token", "", "Lcq/i;", "members", "activeMemberIds", "watermarks", "lastLogId", "metaRevisions", "Lcq/e;", "metas", "phoneNumberChangedAt", "Lcq/h;", "inviteInfos", "", "notiRead", "entranceFeed", "moimMetaRevisions", "", "lastUpdatedAt", "lastMessage", "newMessageCount", "pushAlert", "<init>", "(JLjava/lang/String;JLjava/util/List;Ljava/util/List;Ljava/util/List;JLjava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/util/List;ZZLjava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;)V", "f", "()J", "h", "()I", "r", "()Ljava/lang/String;", "q", "()Z", "e", "l", "toString", "hashCode", "other", "equals", "(Ljava/lang/Object;)Z", "a", "J", "b", "Ljava/lang/String;", "o", "c", "n", "d", "Ljava/util/List;", "i", "()Ljava/util/List;", "p", "g", "j", "k", "getPhoneNumberChangedAt", "Z", "getNotiRead", "m", "getMoimMetaRevisions", "Ljava/lang/Integer;", "getLastUpdatedAt", "()Ljava/lang/Integer;", "getNewMessageCount", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "loco-model_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ChatRoom {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final long chatId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final String type;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final long token;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final List<Member> members;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final List<Long> activeMemberIds;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    public final List<Long> watermarks;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    public final long lastLogId;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    public final String metaRevisions;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    public final List<ChatMeta> metas;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    public final String phoneNumberChangedAt;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
    public final List<InviteInfo> inviteInfos;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
    public final boolean notiRead;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
    public final boolean entranceFeed;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata and from toString */
    public final String moimMetaRevisions;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata and from toString */
    public final Integer lastUpdatedAt;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata and from toString */
    public final String lastMessage;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata and from toString */
    public final Integer newMessageCount;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata and from toString */
    public final Boolean pushAlert;

    public ChatRoom(long j, String str, long j2, List<Member> list, List<Long> list2, List<Long> list3, long j3, String str2, List<ChatMeta> list4, String str3, List<InviteInfo> list5, boolean z, boolean z2, String str4, Integer num, String str5, Integer num2, Boolean bool) {
        Intrinsics.j(str, "type");
        Intrinsics.j(list, "members");
        Intrinsics.j(list2, "activeMemberIds");
        Intrinsics.j(list3, "watermarks");
        Intrinsics.j(list4, "metas");
        Intrinsics.j(list5, "inviteInfos");
        this.chatId = j;
        this.type = str;
        this.token = j2;
        this.members = list;
        this.activeMemberIds = list2;
        this.watermarks = list3;
        this.lastLogId = j3;
        this.metaRevisions = str2;
        this.metas = list4;
        this.phoneNumberChangedAt = str3;
        this.inviteInfos = list5;
        this.notiRead = z;
        this.entranceFeed = z2;
        this.moimMetaRevisions = str4;
        this.lastUpdatedAt = num;
        this.lastMessage = str5;
        this.newMessageCount = num2;
        this.pushAlert = bool;
    }

    public final List<Long> a() {
        return this.activeMemberIds;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final long getChatId() {
        return this.chatId;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getEntranceFeed() {
        return this.entranceFeed;
    }

    public final List<InviteInfo> d() {
        return this.inviteInfos;
    }

    public final int e() {
        return 1;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChatRoom)) {
            return false;
        }
        ChatRoom chatRoom = (ChatRoom) other;
        return this.chatId == chatRoom.chatId && Intrinsics.e(this.type, chatRoom.type) && this.token == chatRoom.token && Intrinsics.e(this.members, chatRoom.members) && Intrinsics.e(this.activeMemberIds, chatRoom.activeMemberIds) && Intrinsics.e(this.watermarks, chatRoom.watermarks) && this.lastLogId == chatRoom.lastLogId && Intrinsics.e(this.metaRevisions, chatRoom.metaRevisions) && Intrinsics.e(this.metas, chatRoom.metas) && Intrinsics.e(this.phoneNumberChangedAt, chatRoom.phoneNumberChangedAt) && Intrinsics.e(this.inviteInfos, chatRoom.inviteInfos) && this.notiRead == chatRoom.notiRead && this.entranceFeed == chatRoom.entranceFeed && Intrinsics.e(this.moimMetaRevisions, chatRoom.moimMetaRevisions) && Intrinsics.e(this.lastUpdatedAt, chatRoom.lastUpdatedAt) && Intrinsics.e(this.lastMessage, chatRoom.lastMessage) && Intrinsics.e(this.newMessageCount, chatRoom.newMessageCount) && Intrinsics.e(this.pushAlert, chatRoom.pushAlert);
    }

    public final long f() {
        long j = this.lastLogId;
        if (j > 0) {
            return j;
        }
        return 0L;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getLastMessage() {
        return this.lastMessage;
    }

    public final int h() {
        int iIntValue;
        Integer num = this.lastUpdatedAt;
        if (num == null || (iIntValue = num.intValue()) <= 0) {
            return 0;
        }
        return iIntValue;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((Long.hashCode(this.chatId) * 31) + this.type.hashCode()) * 31) + Long.hashCode(this.token)) * 31) + this.members.hashCode()) * 31) + this.activeMemberIds.hashCode()) * 31) + this.watermarks.hashCode()) * 31) + Long.hashCode(this.lastLogId)) * 31;
        String str = this.metaRevisions;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.metas.hashCode()) * 31;
        String str2 = this.phoneNumberChangedAt;
        int iHashCode3 = (((((((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.inviteInfos.hashCode()) * 31) + Boolean.hashCode(this.notiRead)) * 31) + Boolean.hashCode(this.entranceFeed)) * 31;
        String str3 = this.moimMetaRevisions;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.lastUpdatedAt;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        String str4 = this.lastMessage;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num2 = this.newMessageCount;
        int iHashCode7 = (iHashCode6 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Boolean bool = this.pushAlert;
        return iHashCode7 + (bool != null ? bool.hashCode() : 0);
    }

    public final List<Member> i() {
        return this.members;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final String getMetaRevisions() {
        return this.metaRevisions;
    }

    public final List<ChatMeta> k() {
        return this.metas;
    }

    public final int l() {
        return -1;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final Boolean getPushAlert() {
        return this.pushAlert;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final long getToken() {
        return this.token;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final String getType() {
        return this.type;
    }

    public final List<Long> p() {
        return this.watermarks;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final boolean getNotiRead() {
        return this.notiRead;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final String getPhoneNumberChangedAt() {
        return this.phoneNumberChangedAt;
    }

    public String toString() {
        return "ChatRoom(chatId=" + this.chatId + ", type=" + this.type + ", token=" + this.token + ", members=" + this.members + ", activeMemberIds=" + this.activeMemberIds + ", watermarks=" + this.watermarks + ", lastLogId=" + this.lastLogId + ", metaRevisions=" + this.metaRevisions + ", metas=" + this.metas + ", phoneNumberChangedAt=" + this.phoneNumberChangedAt + ", inviteInfos=" + this.inviteInfos + ", notiRead=" + this.notiRead + ", entranceFeed=" + this.entranceFeed + ", moimMetaRevisions=" + this.moimMetaRevisions + ", lastUpdatedAt=" + this.lastUpdatedAt + ", lastMessage=" + this.lastMessage + ", newMessageCount=" + this.newMessageCount + ", pushAlert=" + this.pushAlert + ")";
    }
}
