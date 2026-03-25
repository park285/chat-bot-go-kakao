package xu;

import Xd.n;
import androidx.lifecycle.DefaultLifecycleObserver;
import com.kakao.talk.db.model.chatlog.c;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DrawerBaseChatLogController.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0017\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lxu/a;", "Landroidx/lifecycle/DefaultLifecycleObserver;", "LXd/n;", "fragment", "<init>", "(LXd/n;)V", "Lcom/kakao/talk/db/model/chatlog/c;", "lostMarkChatLog", "", "a", "(Lcom/kakao/talk/db/model/chatlog/c;)V", "C", "LXd/n;", "getFragment", "()LXd/n;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class a implements DefaultLifecycleObserver {

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public final n fragment;

    public a(n nVar) {
        Intrinsics.j(nVar, "fragment");
        this.fragment = nVar;
    }

    public void a(c lostMarkChatLog) {
        Intrinsics.j(lostMarkChatLog, "lostMarkChatLog");
    }
}
