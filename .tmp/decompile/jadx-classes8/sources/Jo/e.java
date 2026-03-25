package Jo;

import com.kakao.talk.manager.send.sending.ChatSendingLog;
import eA.ChatLogRelayMultiFileTransferEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MultiUploadProgressManager.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0018B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010\n\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001bR\u0016\u0010\u000b\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010\u001d¨\u0006 "}, d2 = {"LJo/e;", "", "Lcom/kakao/talk/manager/send/sending/ChatSendingLog;", "sendingLog", "", "totalCount", "", "totalPackageSize", "<init>", "(Lcom/kakao/talk/manager/send/sending/ChatSendingLog;IJ)V", "sequence", "totalCompletedSize", "", "i", "(IJ)V", "uploadingSize", "LJo/g;", "f", "(J)LJo/g;", "h", "(I)V", "uploaded", "g", "(J)V", "a", "Lcom/kakao/talk/manager/send/sending/ChatSendingLog;", "b", "I", "c", "J", "d", "e", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class e {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final ChatSendingLog sendingLog;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final int totalCount;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final long totalPackageSize;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public int sequence;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public long totalCompletedSize;

    /* JADX INFO: compiled from: MultiUploadProgressManager.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0010\b\u0082\u0004\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\fJ\u000f\u0010\u000f\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0006\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0018¨\u0006\u001a"}, d2 = {"LJo/e$a;", "LJo/a;", "", "sequence", "", "uploadingSize", "totalCompletedSize", "<init>", "(LJo/e;IJJ)V", "totalSize", "", "b", "(J)V", "uploadedSize", "a", "onComplete", "()V", "uploaded", "total", "d", "(JJ)V", "f", "I", "g", "J", "h", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class a extends Jo.a {

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        public final int sequence;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final long uploadingSize;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final long totalCompletedSize;

        public a(int i, long j, long j2) {
            super(e.this.sendingLog);
            this.sequence = i;
            this.uploadingSize = j;
            this.totalCompletedSize = j2;
        }

        @Override // Jo.a, Jo.g
        public void a(long uploadedSize) {
            super.a(this.totalCompletedSize + uploadedSize);
        }

        @Override // Jo.a, Jo.g
        public void b(long totalSize) {
            super.b(e.this.totalPackageSize);
            e.this.h(this.sequence);
        }

        @Override // Jo.a
        public void d(long uploaded, long total) {
            Tp.a.a.b(new ChatLogRelayMultiFileTransferEvent(2, getSendingLog().getChatRoomId(), getSendingLog().getId(), uploaded, total, this.sequence, e.this.totalCount));
        }

        @Override // Jo.g
        public void onComplete() {
            e.this.g(this.uploadingSize);
        }
    }

    public e(ChatSendingLog chatSendingLog, int i, long j) {
        Intrinsics.j(chatSendingLog, "sendingLog");
        this.sendingLog = chatSendingLog;
        this.totalCount = i;
        this.totalPackageSize = j;
    }

    public final g f(long uploadingSize) {
        int i = this.sequence + 1;
        this.sequence = i;
        if (i <= this.totalCount) {
            return new a(this.sequence, uploadingSize, this.totalCompletedSize);
        }
        throw new IllegalStateException("Could not prepare the handler: " + this.sequence + " / " + this.totalCount);
    }

    public final void g(long uploaded) {
        this.totalCompletedSize += uploaded;
    }

    public final void h(int sequence) {
        if (this.sequence == sequence) {
            this.sendingLog.D1(sequence);
            return;
        }
        throw new IllegalStateException("Invalid sequence: exp=" + this.sequence + ", got=" + sequence);
    }

    public final void i(int sequence, long totalCompletedSize) {
        this.sequence = sequence - 1;
        this.totalCompletedSize = totalCompletedSize;
    }
}
