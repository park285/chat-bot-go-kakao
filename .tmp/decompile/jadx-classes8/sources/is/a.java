package is;

import Bf.y;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatThreadChatLog.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0017\u0018\u0000 \u00072\u00020\u0001:\u0001\bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lis/a;", "Lcom/kakao/talk/db/model/chatlog/c;", "<init>", "()V", "LOp/c;", "v", "()LOp/c;", "i2", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class a extends com.kakao.talk.db.model.chatlog.c {

    /* JADX INFO: renamed from: i2, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: is.a$a, reason: collision with other inner class name and from kotlin metadata */
    /* JADX INFO: compiled from: ChatThreadChatLog.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lis/a$a;", "", "<init>", "()V", "Lis/a;", "chatLog", "LBf/y;", "a", "(Lis/a;)LBf/y;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final y a(a chatLog) {
            Intrinsics.j(chatLog, "chatLog");
            if (chatLog instanceof b) {
                return y.THREAD_DETAIL_COUNT;
            }
            if (chatLog instanceof c) {
                return y.THREAD_ORIGIN_NOT_FOUND;
            }
            throw new IllegalArgumentException("Unsupported ChatThreadChatLog type: " + chatLog.getClass().getSimpleName());
        }

        public Companion() {
        }
    }

    @Override // com.kakao.talk.db.model.chatlog.c
    public Op.c v() {
        return Op.c.Feed;
    }
}
