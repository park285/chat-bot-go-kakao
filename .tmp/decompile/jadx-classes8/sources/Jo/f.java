package Jo;

import com.kakao.talk.manager.send.sending.ChatSendingLog;
import eA.ChatLogRelayFileTransferEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SingleUploadProgressHandler.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"LJo/f;", "LJo/a;", "Lcom/kakao/talk/manager/send/sending/ChatSendingLog;", "sendingLog", "<init>", "(Lcom/kakao/talk/manager/send/sending/ChatSendingLog;)V", "", "uploaded", "total", "", "d", "(JJ)V", "onComplete", "()V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class f extends a {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(ChatSendingLog chatSendingLog) {
        super(chatSendingLog);
        Intrinsics.j(chatSendingLog, "sendingLog");
    }

    @Override // Jo.a
    public void d(long uploaded, long total) {
        Tp.a.a.b(new ChatLogRelayFileTransferEvent(2, getSendingLog().getChatRoomId(), getSendingLog().getId(), uploaded, total));
    }

    @Override // Jo.g
    public void onComplete() {
    }
}
