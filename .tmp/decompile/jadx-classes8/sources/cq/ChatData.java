package cq;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: cq.a, reason: case insensitive filesystem and from toString */
/* JADX INFO: compiled from: ChatData.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b1\b\u0086\b\u0018\u00002\u00020\u0001Bµ\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\r\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\r\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0012\u001a\u00020\u0004\u0012\u0006\u0010\u0013\u001a\u00020\u0002\u0012\u0006\u0010\u0014\u001a\u00020\u0006\u0012\u0006\u0010\u0015\u001a\u00020\u0002\u0012\u0006\u0010\u0016\u001a\u00020\u0006\u0012\u0006\u0010\u0017\u001a\u00020\u0002\u0012\u0006\u0010\u0018\u001a\u00020\u0002\u0012\u0006\u0010\u0019\u001a\u00020\u0006\u0012\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\r¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010\"\u001a\u00020\u00102\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\"\u0010#R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010\u001eR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b&\u0010+\u001a\u0004\b$\u0010 R\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b,\u0010+\u001a\u0004\b-\u0010 R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b.\u0010%\u001a\u0004\b/\u0010'R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b/\u0010%\u001a\u0004\b0\u0010'R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\r8\u0006¢\u0006\f\n\u0004\b3\u00105\u001a\u0004\b.\u00106R\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\r8\u0006¢\u0006\f\n\u0004\b7\u00105\u001a\u0004\b,\u00106R\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R\u0017\u0010\u0012\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b0\u0010)\u001a\u0004\b<\u0010\u001eR\u0017\u0010\u0013\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b=\u0010%\u001a\u0004\b>\u0010'R\u0017\u0010\u0014\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b<\u0010+\u001a\u0004\b8\u0010 R\u0017\u0010\u0015\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b>\u0010%\u001a\u0004\b7\u0010'R\u0017\u0010\u0016\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b?\u0010+\u001a\u0004\b1\u0010 R\u0017\u0010\u0017\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b-\u0010%\u001a\u0004\b?\u0010'R\u0017\u0010\u0018\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b@\u0010%\u001a\u0004\b=\u0010'R\u0017\u0010\u0019\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b:\u0010+\u001a\u0004\b@\u0010 R\u001f\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b*\u00105\u001a\u0004\b(\u00106¨\u0006A"}, d2 = {"Lcq/a;", "", "", "chatId", "", "type", "", "activeUserCount", "newMessageCount", "inviterId", "lastSeenLogId", "Lcq/d;", "lastChatLog", "", "displayUserIds", "displayNickNames", "", "pushAlert", "meta", "metaMaxRevision", "lastLogSendAt", "lastChatLogId", "joinedAtForNewMem", "minLogId", "linkId", "openlinkToken", "blindMemberIds", "<init>", "(JLjava/lang/String;IIJJLcq/d;Ljava/util/List;Ljava/util/List;ZLjava/lang/String;JIJIJJILjava/util/List;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "J", "c", "()J", "b", "Ljava/lang/String;", "s", "I", "d", "p", "e", "f", "k", "g", "Lcq/d;", "h", "()Lcq/d;", "Ljava/util/List;", "()Ljava/util/List;", "i", "j", "Z", "r", "()Z", "m", "l", "n", "o", "q", "loco-model_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ChatData {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final long chatId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final String type;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final int activeUserCount;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final int newMessageCount;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final long inviterId;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    public final long lastSeenLogId;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    public final ChatLog lastChatLog;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    public final List<Long> displayUserIds;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    public final List<String> displayNickNames;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    public final boolean pushAlert;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
    public final String meta;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
    public final long metaMaxRevision;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
    public final int lastLogSendAt;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata and from toString */
    public final long lastChatLogId;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata and from toString */
    public final int joinedAtForNewMem;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata and from toString */
    public final long minLogId;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata and from toString */
    public final long linkId;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata and from toString */
    public final int openlinkToken;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata and from toString */
    public final List<Long> blindMemberIds;

    public ChatData(long j, String str, int i, int i2, long j2, long j3, ChatLog chatLog, List<Long> list, List<String> list2, boolean z, String str2, long j4, int i3, long j5, int i4, long j6, long j7, int i5, List<Long> list3) {
        Intrinsics.j(str, "type");
        Intrinsics.j(list, "displayUserIds");
        Intrinsics.j(list2, "displayNickNames");
        Intrinsics.j(str2, "meta");
        this.chatId = j;
        this.type = str;
        this.activeUserCount = i;
        this.newMessageCount = i2;
        this.inviterId = j2;
        this.lastSeenLogId = j3;
        this.lastChatLog = chatLog;
        this.displayUserIds = list;
        this.displayNickNames = list2;
        this.pushAlert = z;
        this.meta = str2;
        this.metaMaxRevision = j4;
        this.lastLogSendAt = i3;
        this.lastChatLogId = j5;
        this.joinedAtForNewMem = i4;
        this.minLogId = j6;
        this.linkId = j7;
        this.openlinkToken = i5;
        this.blindMemberIds = list3;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getActiveUserCount() {
        return this.activeUserCount;
    }

    public final List<Long> b() {
        return this.blindMemberIds;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final long getChatId() {
        return this.chatId;
    }

    public final List<String> d() {
        return this.displayNickNames;
    }

    public final List<Long> e() {
        return this.displayUserIds;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChatData)) {
            return false;
        }
        ChatData chatData = (ChatData) other;
        return this.chatId == chatData.chatId && Intrinsics.e(this.type, chatData.type) && this.activeUserCount == chatData.activeUserCount && this.newMessageCount == chatData.newMessageCount && this.inviterId == chatData.inviterId && this.lastSeenLogId == chatData.lastSeenLogId && Intrinsics.e(this.lastChatLog, chatData.lastChatLog) && Intrinsics.e(this.displayUserIds, chatData.displayUserIds) && Intrinsics.e(this.displayNickNames, chatData.displayNickNames) && this.pushAlert == chatData.pushAlert && Intrinsics.e(this.meta, chatData.meta) && this.metaMaxRevision == chatData.metaMaxRevision && this.lastLogSendAt == chatData.lastLogSendAt && this.lastChatLogId == chatData.lastChatLogId && this.joinedAtForNewMem == chatData.joinedAtForNewMem && this.minLogId == chatData.minLogId && this.linkId == chatData.linkId && this.openlinkToken == chatData.openlinkToken && Intrinsics.e(this.blindMemberIds, chatData.blindMemberIds);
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
        int iHashCode = ((((((((((Long.hashCode(this.chatId) * 31) + this.type.hashCode()) * 31) + Integer.hashCode(this.activeUserCount)) * 31) + Integer.hashCode(this.newMessageCount)) * 31) + Long.hashCode(this.inviterId)) * 31) + Long.hashCode(this.lastSeenLogId)) * 31;
        ChatLog chatLog = this.lastChatLog;
        int iHashCode2 = (((((((((((((((((((((((iHashCode + (chatLog == null ? 0 : chatLog.hashCode())) * 31) + this.displayUserIds.hashCode()) * 31) + this.displayNickNames.hashCode()) * 31) + Boolean.hashCode(this.pushAlert)) * 31) + this.meta.hashCode()) * 31) + Long.hashCode(this.metaMaxRevision)) * 31) + Integer.hashCode(this.lastLogSendAt)) * 31) + Long.hashCode(this.lastChatLogId)) * 31) + Integer.hashCode(this.joinedAtForNewMem)) * 31) + Long.hashCode(this.minLogId)) * 31) + Long.hashCode(this.linkId)) * 31) + Integer.hashCode(this.openlinkToken)) * 31;
        List<Long> list = this.blindMemberIds;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final long getLastChatLogId() {
        return this.lastChatLogId;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final int getLastLogSendAt() {
        return this.lastLogSendAt;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final long getLastSeenLogId() {
        return this.lastSeenLogId;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final long getLinkId() {
        return this.linkId;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final String getMeta() {
        return this.meta;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final long getMetaMaxRevision() {
        return this.metaMaxRevision;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final long getMinLogId() {
        return this.minLogId;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final int getNewMessageCount() {
        return this.newMessageCount;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final int getOpenlinkToken() {
        return this.openlinkToken;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final boolean getPushAlert() {
        return this.pushAlert;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final String getType() {
        return this.type;
    }

    public String toString() {
        return "ChatData(chatId=" + this.chatId + ", type=" + this.type + ", activeUserCount=" + this.activeUserCount + ", newMessageCount=" + this.newMessageCount + ", inviterId=" + this.inviterId + ", lastSeenLogId=" + this.lastSeenLogId + ", lastChatLog=" + this.lastChatLog + ", displayUserIds=" + this.displayUserIds + ", displayNickNames=" + this.displayNickNames + ", pushAlert=" + this.pushAlert + ", meta=" + this.meta + ", metaMaxRevision=" + this.metaMaxRevision + ", lastLogSendAt=" + this.lastLogSendAt + ", lastChatLogId=" + this.lastChatLogId + ", joinedAtForNewMem=" + this.joinedAtForNewMem + ", minLogId=" + this.minLogId + ", linkId=" + this.linkId + ", openlinkToken=" + this.openlinkToken + ", blindMemberIds=" + this.blindMemberIds + ")";
    }
}
