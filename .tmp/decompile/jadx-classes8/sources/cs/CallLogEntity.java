package cs;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: cs.a, reason: case insensitive filesystem and from toString */
/* JADX INFO: compiled from: CallLogEntity.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0018\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\u0002¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\t2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u001a\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0019\u0010\u0017R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0018\u0010\u0011R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u000fR\u001a\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001a\u0010\u000b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001f\u0010\u0016\u001a\u0004\b\u001b\u0010\u0017¨\u0006!"}, d2 = {"Lcs/a;", "", "", "callLogId", "chatRoomId", "", "callNestedCount", "", "lastCallType", "", "isMyChatLog", "lastCallTime", "<init>", "(JJILjava/lang/String;ZJ)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "J", "()J", "b", "c", "I", "d", "Ljava/lang/String;", "e", "Z", "f", "()Z", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CallLogEntity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final long callLogId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final long chatRoomId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final int callNestedCount;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final String lastCallType;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final boolean isMyChatLog;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    public final long lastCallTime;

    public CallLogEntity(long j, long j2, int i, String str, boolean z, long j3) {
        Intrinsics.j(str, "lastCallType");
        this.callLogId = j;
        this.chatRoomId = j2;
        this.callNestedCount = i;
        this.lastCallType = str;
        this.isMyChatLog = z;
        this.lastCallTime = j3;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final long getCallLogId() {
        return this.callLogId;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getCallNestedCount() {
        return this.callNestedCount;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final long getChatRoomId() {
        return this.chatRoomId;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final long getLastCallTime() {
        return this.lastCallTime;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getLastCallType() {
        return this.lastCallType;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CallLogEntity)) {
            return false;
        }
        CallLogEntity callLogEntity = (CallLogEntity) other;
        return this.callLogId == callLogEntity.callLogId && this.chatRoomId == callLogEntity.chatRoomId && this.callNestedCount == callLogEntity.callNestedCount && Intrinsics.e(this.lastCallType, callLogEntity.lastCallType) && this.isMyChatLog == callLogEntity.isMyChatLog && this.lastCallTime == callLogEntity.lastCallTime;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final boolean getIsMyChatLog() {
        return this.isMyChatLog;
    }

    public int hashCode() {
        return (((((((((Long.hashCode(this.callLogId) * 31) + Long.hashCode(this.chatRoomId)) * 31) + Integer.hashCode(this.callNestedCount)) * 31) + this.lastCallType.hashCode()) * 31) + Boolean.hashCode(this.isMyChatLog)) * 31) + Long.hashCode(this.lastCallTime);
    }

    public String toString() {
        return "CallLogEntity(callLogId=" + this.callLogId + ", chatRoomId=" + this.chatRoomId + ", callNestedCount=" + this.callNestedCount + ", lastCallType=" + this.lastCallType + ", isMyChatLog=" + this.isMyChatLog + ", lastCallTime=" + this.lastCallTime + ")";
    }
}
