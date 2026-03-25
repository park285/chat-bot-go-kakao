package cq;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: cq.b, reason: case insensitive filesystem and from toString */
/* JADX INFO: compiled from: ChatInfo.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b(\b\u0086\b\u0018\u00002\u00020\u0001B\u0095\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0012\u001a\u00020\u0006\u0012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\r\u0012\u0006\u0010\u0015\u001a\u00020\u0002\u0012\u0006\u0010\u0016\u001a\u00020\u0006\u0012\u0006\u0010\u0017\u001a\u00020\u0002\u0012\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\r¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010 \u001a\u00020\u00102\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b \u0010!R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010\u001cR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b$\u0010)\u001a\u0004\b\"\u0010\u001eR\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b*\u0010)\u001a\u0004\b+\u0010\u001eR\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b,\u0010#\u001a\u0004\b-\u0010%R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b-\u0010#\u001a\u0004\b.\u0010%R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0006¢\u0006\f\n\u0004\b1\u00103\u001a\u0004\b,\u00104R\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b.\u00105\u001a\u0004\b6\u00107R\u0017\u0010\u0012\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b8\u0010)\u001a\u0004\b/\u0010\u001eR\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\r8\u0006¢\u0006\f\n\u0004\b+\u00103\u001a\u0004\b*\u00104R\u0017\u0010\u0015\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b9\u0010#\u001a\u0004\b8\u0010%R\u0017\u0010\u0016\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b6\u0010)\u001a\u0004\b9\u0010\u001eR\u0017\u0010\u0017\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b:\u0010#\u001a\u0004\b:\u0010%R\u001f\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b(\u00103\u001a\u0004\b&\u00104¨\u0006;"}, d2 = {"Lcq/b;", "", "", "chatId", "", "type", "", "activeMembersCount", "newMessageCount", "inviterId", "lastSeenLogId", "Lcq/d;", "lastChatLog", "", "Lcq/c;", "displayMembers", "", "pushAlert", "joinedAtForNewMem", "Lcq/e;", "chatMetas", "linkId", "openLinkToken", "token", "blindMemberIds", "<init>", "(JLjava/lang/String;IIJJLcq/d;Ljava/util/List;ZILjava/util/List;JIJLjava/util/List;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "J", "c", "()J", "b", "Ljava/lang/String;", "o", "I", "d", "k", "e", "f", "i", "g", "Lcq/d;", "h", "()Lcq/d;", "Ljava/util/List;", "()Ljava/util/List;", "Z", "m", "()Z", "j", "l", "n", "loco-model_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ChatInfo {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final long chatId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final String type;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final int activeMembersCount;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final int newMessageCount;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final long inviterId;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    public final long lastSeenLogId;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    public final ChatLog lastChatLog;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    public final List<ChatInfoMember> displayMembers;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    public final boolean pushAlert;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    public final int joinedAtForNewMem;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
    public final List<ChatMeta> chatMetas;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
    public final long linkId;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
    public final int openLinkToken;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata and from toString */
    public final long token;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata and from toString */
    public final List<Long> blindMemberIds;

    public ChatInfo(long j, String str, int i, int i2, long j2, long j3, ChatLog chatLog, List<ChatInfoMember> list, boolean z, int i3, List<ChatMeta> list2, long j4, int i4, long j5, List<Long> list3) {
        Intrinsics.j(str, "type");
        Intrinsics.j(list, "displayMembers");
        Intrinsics.j(list2, "chatMetas");
        this.chatId = j;
        this.type = str;
        this.activeMembersCount = i;
        this.newMessageCount = i2;
        this.inviterId = j2;
        this.lastSeenLogId = j3;
        this.lastChatLog = chatLog;
        this.displayMembers = list;
        this.pushAlert = z;
        this.joinedAtForNewMem = i3;
        this.chatMetas = list2;
        this.linkId = j4;
        this.openLinkToken = i4;
        this.token = j5;
        this.blindMemberIds = list3;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getActiveMembersCount() {
        return this.activeMembersCount;
    }

    public final List<Long> b() {
        return this.blindMemberIds;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final long getChatId() {
        return this.chatId;
    }

    public final List<ChatMeta> d() {
        return this.chatMetas;
    }

    public final List<ChatInfoMember> e() {
        return this.displayMembers;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChatInfo)) {
            return false;
        }
        ChatInfo chatInfo = (ChatInfo) other;
        return this.chatId == chatInfo.chatId && Intrinsics.e(this.type, chatInfo.type) && this.activeMembersCount == chatInfo.activeMembersCount && this.newMessageCount == chatInfo.newMessageCount && this.inviterId == chatInfo.inviterId && this.lastSeenLogId == chatInfo.lastSeenLogId && Intrinsics.e(this.lastChatLog, chatInfo.lastChatLog) && Intrinsics.e(this.displayMembers, chatInfo.displayMembers) && this.pushAlert == chatInfo.pushAlert && this.joinedAtForNewMem == chatInfo.joinedAtForNewMem && Intrinsics.e(this.chatMetas, chatInfo.chatMetas) && this.linkId == chatInfo.linkId && this.openLinkToken == chatInfo.openLinkToken && this.token == chatInfo.token && Intrinsics.e(this.blindMemberIds, chatInfo.blindMemberIds);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final long getInviterId() {
        return this.inviterId;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final int getJoinedAtForNewMem() {
        return this.joinedAtForNewMem;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final ChatLog getLastChatLog() {
        return this.lastChatLog;
    }

    public int hashCode() {
        int iHashCode = ((((((((((Long.hashCode(this.chatId) * 31) + this.type.hashCode()) * 31) + Integer.hashCode(this.activeMembersCount)) * 31) + Integer.hashCode(this.newMessageCount)) * 31) + Long.hashCode(this.inviterId)) * 31) + Long.hashCode(this.lastSeenLogId)) * 31;
        ChatLog chatLog = this.lastChatLog;
        int iHashCode2 = (((((((((((((((iHashCode + (chatLog == null ? 0 : chatLog.hashCode())) * 31) + this.displayMembers.hashCode()) * 31) + Boolean.hashCode(this.pushAlert)) * 31) + Integer.hashCode(this.joinedAtForNewMem)) * 31) + this.chatMetas.hashCode()) * 31) + Long.hashCode(this.linkId)) * 31) + Integer.hashCode(this.openLinkToken)) * 31) + Long.hashCode(this.token)) * 31;
        List<Long> list = this.blindMemberIds;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final long getLastSeenLogId() {
        return this.lastSeenLogId;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final long getLinkId() {
        return this.linkId;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final int getNewMessageCount() {
        return this.newMessageCount;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final int getOpenLinkToken() {
        return this.openLinkToken;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final boolean getPushAlert() {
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

    public String toString() {
        return "ChatInfo(chatId=" + this.chatId + ", type=" + this.type + ", activeMembersCount=" + this.activeMembersCount + ", newMessageCount=" + this.newMessageCount + ", inviterId=" + this.inviterId + ", lastSeenLogId=" + this.lastSeenLogId + ", lastChatLog=" + this.lastChatLog + ", displayMembers=" + this.displayMembers + ", pushAlert=" + this.pushAlert + ", joinedAtForNewMem=" + this.joinedAtForNewMem + ", chatMetas=" + this.chatMetas + ", linkId=" + this.linkId + ", openLinkToken=" + this.openLinkToken + ", token=" + this.token + ", blindMemberIds=" + this.blindMemberIds + ")";
    }
}
