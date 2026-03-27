package vs;

import com.kakao.talk.db.model.chatlog.c;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import vs.b;

/* JADX INFO: compiled from: IDrawerTalkDataAddBookmark.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J8\u0010\n\u001a\u00020\u00062\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\t\u001a\u00020\bH¦B¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lvs/b;", "", "", "Lcom/kakao/talk/db/model/chatlog/c;", "chatLogs", "Lkotlin/Function0;", "", "onSuccess", "", "onlyActivate", "a", "(Ljava/util/List;Lkotlin/jvm/functions/Function0;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface b {

    /* JADX INFO: compiled from: IDrawerTalkDataAddBookmark.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Object b(b bVar, List list, Function0 function0, boolean z, Continuation continuation, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: invoke");
            }
            if ((i & 2) != 0) {
                function0 = new Function0() { // from class: vs.a
                    public final Object invoke() {
                        return b.a.c();
                    }
                };
            }
            if ((i & 4) != 0) {
                z = false;
            }
            return bVar.a(list, function0, z, continuation);
        }

        public static Unit c() {
            return Unit.a;
        }
    }

    Object a(List<? extends c> list, Function0<Unit> function0, boolean z, Continuation<? super Unit> continuation);
}
