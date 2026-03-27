package Jo;

import com.kakao.talk.manager.send.sending.ChatSendingLog;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AbstractUploadProgressHandler.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\r\b'\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\nJ'\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0013\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0006H$¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0003\u001a\u00020\u00028\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\f\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0019\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0018R\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u001aR\u0016\u0010\u001b\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u001aR\u0016\u0010\u001c\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u001a¨\u0006\u001d"}, d2 = {"LJo/a;", "LJo/g;", "Lcom/kakao/talk/manager/send/sending/ChatSendingLog;", "sendingLog", "<init>", "(Lcom/kakao/talk/manager/send/sending/ChatSendingLog;)V", "", "totalSize", "", "b", "(J)V", "uploadedSize", "a", "uploaded", "total", "prevNotified", "", "e", "(JJJ)Z", "d", "(JJ)V", "Lcom/kakao/talk/manager/send/sending/ChatSendingLog;", "c", "()Lcom/kakao/talk/manager/send/sending/ChatSendingLog;", "Z", "notifiable", "J", "prevNotifiedUploadSize", "prevNotifiedTime", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class a implements g {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final ChatSendingLog sendingLog;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final boolean notifiable;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public long totalSize;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public long prevNotifiedUploadSize;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public long prevNotifiedTime;

    public a(ChatSendingLog chatSendingLog) {
        Intrinsics.j(chatSendingLog, "sendingLog");
        this.sendingLog = chatSendingLog;
        this.notifiable = chatSendingLog.M0();
    }

    @Override // Jo.g
    public void a(long uploadedSize) {
        this.sendingLog.P1(uploadedSize, this.totalSize);
        if (this.notifiable && e(uploadedSize, this.totalSize, this.prevNotifiedUploadSize)) {
            d(uploadedSize, this.totalSize);
            this.prevNotifiedUploadSize = uploadedSize;
            this.prevNotifiedTime = System.currentTimeMillis();
        }
    }

    @Override // Jo.g
    public void b(long totalSize) {
        this.totalSize = totalSize;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final ChatSendingLog getSendingLog() {
        return this.sendingLog;
    }

    public abstract void d(long uploaded, long total);

    public boolean e(long uploaded, long total, long prevNotified) {
        long j = uploaded - prevNotified;
        float f = (j * 100.0f) / total;
        if (this.prevNotifiedTime == 0 || uploaded == total || f > 3.0f) {
            return true;
        }
        if (f > 1.0f) {
            return j > 51200 || System.currentTimeMillis() - this.prevNotifiedTime > 500;
        }
        return false;
    }
}
