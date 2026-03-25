package eA;

import eA.ChatLogRelayFileTransferEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: eA.l, reason: case insensitive filesystem and from toString */
/* JADX INFO: compiled from: ChatLogRelayMultiFileTransferEvent.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001BE\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\b\b\u0001\u0010\t\u001a\u00020\u0002\u0012\b\b\u0001\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\fBG\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\b\b\u0001\u0010\t\u001a\u00020\u0002\u0012\b\b\u0001\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\u000fBO\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\b\b\u0001\u0010\t\u001a\u00020\u0002\u0012\b\b\u0001\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\u0012B%\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\t\u001a\u00020\u0002\u0012\b\b\u0001\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u001a\u0010\t\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\n\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u0016\u0010\u0019¨\u0006\u001b"}, d2 = {"LeA/l;", "LeA/k;", "", "type", "", "chatRoomId", "sendingLogId", "downloadedSize", "totalSize", "currentFileSequence", "totalFileCount", "<init>", "(IJJJJII)V", "", "relayToken", "(IJLjava/lang/String;JJII)V", "LeA/k$b;", "downloadType", "(ILeA/k$b;JLjava/lang/String;JJII)V", "(III)V", "toString", "()Ljava/lang/String;", "k", "I", "j", "()I", "l", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ChatLogRelayMultiFileTransferEvent extends ChatLogRelayFileTransferEvent {

    /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
    public final int currentFileSequence;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
    public final int totalFileCount;

    public ChatLogRelayMultiFileTransferEvent(int i, long j, long j2, long j3, long j4, int i2, int i3) {
        super(i, j, j2, j3, j4);
        this.currentFileSequence = i2;
        this.totalFileCount = i3;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final int getCurrentFileSequence() {
        return this.currentFileSequence;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final int getTotalFileCount() {
        return this.totalFileCount;
    }

    @Override // eA.ChatLogRelayFileTransferEvent
    public String toString() {
        return "ChatLogRelayMultiFileTransferEvent(type=" + getType() + ", chatRoomId=" + getChatRoomId() + ", relayToken='" + getRelayToken() + "', transferredSize=" + getTransferredSize() + ", totalSize=" + getTotalSize() + ", sending=" + getSending() + ", sendingLogId=" + getSendingLogId() + ", downloadType=" + getDownloadType() + ", chatLogId=" + getChatLogId() + ", currentFileSequence=" + this.currentFileSequence + ", totalFileCount=" + this.totalFileCount + ")";
    }

    public ChatLogRelayMultiFileTransferEvent(int i, long j, String str, long j2, long j3, int i2, int i3) {
        super(i, j, str, j2, j3);
        this.currentFileSequence = i2;
        this.totalFileCount = i3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatLogRelayMultiFileTransferEvent(int i, ChatLogRelayFileTransferEvent.b bVar, long j, String str, long j2, long j3, int i2, int i3) {
        super(i, bVar, j, str, j2, j3);
        Intrinsics.j(bVar, "downloadType");
        this.currentFileSequence = i2;
        this.totalFileCount = i3;
    }

    public ChatLogRelayMultiFileTransferEvent(int i, int i2, int i3) {
        super(i, 0L, 0L, 0L, 0L);
        this.currentFileSequence = i2;
        this.totalFileCount = i3;
    }
}
