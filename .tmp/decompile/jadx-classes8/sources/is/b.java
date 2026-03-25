package is;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import zf.i0;

/* JADX INFO: compiled from: ChatThreadCountChatLog.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lis/b;", "Lis/a;", "", "count", "<init>", "(J)V", "Lzf/i0;", "target", "", "F", "(Lzf/i0;)Z", "x2", "J", "v2", "()J", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class b extends a {

    /* JADX INFO: renamed from: x2, reason: from kotlin metadata */
    public final long count;

    public b(long j) {
        this.count = j;
    }

    @Override // com.kakao.talk.db.model.chatlog.c
    public boolean F(i0 target) {
        Intrinsics.j(target, "target");
        return (target instanceof b) && this.count == ((b) target).count;
    }

    /* JADX INFO: renamed from: v2, reason: from getter */
    public final long getCount() {
        return this.count;
    }
}
