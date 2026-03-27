package ry0;

import com.kakao.talk.activity.chatroom.c;
import com.kakao.talk.manager.send.m;
import kotlin.Deprecated;
import kotlin.Metadata;

/* JADX INFO: renamed from: Fp.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ConnectableToChatRoom.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0005\u0010\u0006J-\u0010\r\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\f\u001a\u00020\u000bH'¢\u0006\u0004\b\r\u0010\u000e\u0082\u0001\b\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016¨\u0006\u0017"}, d2 = {"LFp/j;", "LFp/c;", "Lcom/kakao/talk/activity/chatroom/c;", "chatRoom", "", "e", "(Lcom/kakao/talk/activity/chatroom/c;)V", "Lcom/kakao/talk/manager/send/m;", "listener", "", "reason", "", "fromFileChatLog", "f", "(Lcom/kakao/talk/manager/send/m;Ljava/lang/String;Z)V", "LFp/m;", "LFp/r;", "LFp/s;", "LFp/v;", "LFp/w;", "LFp/y;", "LFp/B;", "LFp/C;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface InterfaceC0670j extends InterfaceC0663c {

    /* JADX INFO: renamed from: Fp.j$a */
    /* JADX INFO: compiled from: ConnectableToChatRoom.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        public static /* synthetic */ void a(InterfaceC0670j interfaceC0670j, m mVar, String str, boolean z, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: connectToMemoChat");
            }
            if ((i & 4) != 0) {
                z = false;
            }
            interfaceC0670j.f(mVar, str, z);
        }
    }

    @Deprecated
    void e(c chatRoom);

    @Deprecated
    void f(m listener, String reason, boolean fromFileChatLog);
}
