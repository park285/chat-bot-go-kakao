package uy0;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ry0.C2730t;
import xs.a;

/* JADX INFO: compiled from: DummyWarehouseChatLogLoad.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0001\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0003J\u000f\u0010\u0010\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0010\u0010\u0003R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00118\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"LAs/q;", "Lxs/a;", "<init>", "()V", "Lhp/t;", "chatRoom", "", "from", "", "c", "(Lhp/t;J)V", "chatLogId", "Lxs/a$a;", "e", "(J)Lxs/a$a;", "destroy", "a", "", "b", "Ljava/lang/Void;", "d", "()Ljava/lang/Void;", "restoreAllChatLogsJob", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class q implements a {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Void restoreAllChatLogsJob = null;
    public static final q a = new q();
    public static final int c = 8;

    @Override // xs.a
    public void c(C2730t chatRoom, long from) {
        Intrinsics.j(chatRoom, "chatRoom");
    }

    @Override // xs.a
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public Void b() {
        return restoreAllChatLogsJob;
    }

    @Override // xs.a
    public a.EnumC0510a e(long chatLogId) {
        return a.EnumC0510a.FAILED;
    }

    @Override // xs.a
    public void a() {
    }

    @Override // xs.a
    public void destroy() {
    }
}
