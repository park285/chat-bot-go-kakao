package cq;

import iq.EnumC2825b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: cq.d, reason: case insensitive filesystem and from toString */
/* JADX INFO: compiled from: ChatLog.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u001c\b\u0086\b\u0018\u00002\u00020\u0001B\u0093\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u000e\u001a\u00020\u0007\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u0011\u001a\u00020\u0007\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\u0013\u001a\u00020\u0007\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0015\u0010\u0016J¼\u0001\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\u000e\u001a\u00020\u00072\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\u0011\u001a\u00020\u00072\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\u0013\u001a\u00020\u00072\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\fHÆ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b$\u0010!\u001a\u0004\b%\u0010#R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b&\u0010!\u001a\u0004\b'\u0010#R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b(\u0010!\u001a\u0004\b)\u0010#R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b'\u0010*\u001a\u0004\b+\u0010\u001cR\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010!\u001a\u0004\b(\u0010#R\u0017\u0010\n\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b,\u0010*\u001a\u0004\b-\u0010\u001cR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b%\u0010.\u001a\u0004\b/\u00100R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b,\u0010\u001aR\u0017\u0010\u000e\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b3\u0010\u001cR\u0019\u0010\u000f\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b4\u00102\u001a\u0004\b&\u0010\u001aR\u0019\u0010\u0010\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b5\u00102\u001a\u0004\b6\u0010\u001aR\u0017\u0010\u0011\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b-\u0010*\u001a\u0004\b4\u0010\u001cR\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b1\u00108R\u0017\u0010\u0013\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b3\u0010*\u001a\u0004\b5\u0010\u001cR\u0019\u0010\u0014\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b9\u00102\u001a\u0004\b9\u0010\u001a¨\u0006:"}, d2 = {"Lcq/d;", "", "", "logId", "msgId", "chatId", "prevId", "", "type", "authorId", "scope", "threadId", "", "message", "sendAt", "attachment", "secretInfo", "referer", "msgTtl", "revision", "supplement", "<init>", "(JJJJIJILjava/lang/Long;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;ILjava/lang/Integer;ILjava/lang/String;)V", "a", "(JJJJIJILjava/lang/Long;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;ILjava/lang/Integer;ILjava/lang/String;)Lcq/d;", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "J", "f", "()J", "b", "h", "c", "e", "d", "j", "I", "r", "g", "m", "Ljava/lang/Long;", "q", "()Ljava/lang/Long;", "i", "Ljava/lang/String;", "o", "k", "l", "n", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "p", "loco-model_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ChatLog {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final long logId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final long msgId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final long chatId;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final long prevId;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final int type;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    public final long authorId;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    public final int scope;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    public final Long threadId;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    public final String message;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    public final int sendAt;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
    public final String attachment;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
    public final String secretInfo;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
    public final int referer;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata and from toString */
    public final Integer msgTtl;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata and from toString */
    public final int revision;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata and from toString */
    public final String supplement;

    public ChatLog(long j, long j2, long j3, long j4, int i, long j5, int i2, Long l, String str, int i3, String str2, String str3, int i4, Integer num, int i5, String str4) {
        this.logId = j;
        this.msgId = j2;
        this.chatId = j3;
        this.prevId = j4;
        this.type = i;
        this.authorId = j5;
        this.scope = i2;
        this.threadId = l;
        this.message = str;
        this.sendAt = i3;
        this.attachment = str2;
        this.secretInfo = str3;
        this.referer = i4;
        this.msgTtl = num;
        this.revision = i5;
        this.supplement = str4;
    }

    public static /* synthetic */ ChatLog b(ChatLog chatLog, long j, long j2, long j3, long j4, int i, long j5, int i2, Long l, String str, int i3, String str2, String str3, int i4, Integer num, int i5, String str4, int i6, Object obj) {
        long j6 = (i6 & 1) != 0 ? chatLog.logId : j;
        return chatLog.a(j6, (i6 & 2) != 0 ? chatLog.msgId : j2, (i6 & 4) != 0 ? chatLog.chatId : j3, (i6 & 8) != 0 ? chatLog.prevId : j4, (i6 & 16) != 0 ? chatLog.type : i, (i6 & 32) != 0 ? chatLog.authorId : j5, (i6 & 64) != 0 ? chatLog.scope : i2, (i6 & EnumC2825b.GCM_TAG_BITS_LENGTH) != 0 ? chatLog.threadId : l, (i6 & 256) != 0 ? chatLog.message : str, (i6 & 512) != 0 ? chatLog.sendAt : i3, (i6 & 1024) != 0 ? chatLog.attachment : str2, (i6 & 2048) != 0 ? chatLog.secretInfo : str3, (i6 & 4096) != 0 ? chatLog.referer : i4, (i6 & 8192) != 0 ? chatLog.msgTtl : num, (i6 & Op.c.DELETED_ALL_CHAT_TYPE) != 0 ? chatLog.revision : i5, (i6 & Op.c.OPENLINK_ILLEGAL_BLIND) != 0 ? chatLog.supplement : str4);
    }

    public final ChatLog a(long logId, long msgId, long chatId, long prevId, int type, long authorId, int scope, Long threadId, String message, int sendAt, String attachment, String secretInfo, int referer, Integer msgTtl, int revision, String supplement) {
        return new ChatLog(logId, msgId, chatId, prevId, type, authorId, scope, threadId, message, sendAt, attachment, secretInfo, referer, msgTtl, revision, supplement);
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getAttachment() {
        return this.attachment;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final long getAuthorId() {
        return this.authorId;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final long getChatId() {
        return this.chatId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChatLog)) {
            return false;
        }
        ChatLog chatLog = (ChatLog) other;
        return this.logId == chatLog.logId && this.msgId == chatLog.msgId && this.chatId == chatLog.chatId && this.prevId == chatLog.prevId && this.type == chatLog.type && this.authorId == chatLog.authorId && this.scope == chatLog.scope && Intrinsics.e(this.threadId, chatLog.threadId) && Intrinsics.e(this.message, chatLog.message) && this.sendAt == chatLog.sendAt && Intrinsics.e(this.attachment, chatLog.attachment) && Intrinsics.e(this.secretInfo, chatLog.secretInfo) && this.referer == chatLog.referer && Intrinsics.e(this.msgTtl, chatLog.msgTtl) && this.revision == chatLog.revision && Intrinsics.e(this.supplement, chatLog.supplement);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final long getLogId() {
        return this.logId;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final long getMsgId() {
        return this.msgId;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((Long.hashCode(this.logId) * 31) + Long.hashCode(this.msgId)) * 31) + Long.hashCode(this.chatId)) * 31) + Long.hashCode(this.prevId)) * 31) + Integer.hashCode(this.type)) * 31) + Long.hashCode(this.authorId)) * 31) + Integer.hashCode(this.scope)) * 31;
        Long l = this.threadId;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        String str = this.message;
        int iHashCode3 = (((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31) + Integer.hashCode(this.sendAt)) * 31;
        String str2 = this.attachment;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.secretInfo;
        int iHashCode5 = (((iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31) + Integer.hashCode(this.referer)) * 31;
        Integer num = this.msgTtl;
        int iHashCode6 = (((iHashCode5 + (num == null ? 0 : num.hashCode())) * 31) + Integer.hashCode(this.revision)) * 31;
        String str4 = this.supplement;
        return iHashCode6 + (str4 != null ? str4.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final Integer getMsgTtl() {
        return this.msgTtl;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final long getPrevId() {
        return this.prevId;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final int getReferer() {
        return this.referer;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final int getRevision() {
        return this.revision;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final int getScope() {
        return this.scope;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final String getSecretInfo() {
        return this.secretInfo;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final int getSendAt() {
        return this.sendAt;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final String getSupplement() {
        return this.supplement;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final Long getThreadId() {
        return this.threadId;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final int getType() {
        return this.type;
    }

    public String toString() {
        return "ChatLog(logId=" + this.logId + ", msgId=" + this.msgId + ", chatId=" + this.chatId + ", prevId=" + this.prevId + ", type=" + this.type + ", authorId=" + this.authorId + ", scope=" + this.scope + ", threadId=" + this.threadId + ", message=" + this.message + ", sendAt=" + this.sendAt + ", attachment=" + this.attachment + ", secretInfo=" + this.secretInfo + ", referer=" + this.referer + ", msgTtl=" + this.msgTtl + ", revision=" + this.revision + ", supplement=" + this.supplement + ")";
    }
}
