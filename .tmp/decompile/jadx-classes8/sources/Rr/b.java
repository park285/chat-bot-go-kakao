package Rr;

import Qr.FeedHiddenUser;
import Qr.FeedHiddenUserUpdateModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import uy0.g;

/* JADX INFO: compiled from: FeedHiddenUserRepository.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001b\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J$\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0003H¦@¢\u0006\u0004\b\u000b\u0010\fJ$\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H¦@¢\u0006\u0004\b\u000e\u0010\fJ$\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\t2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0003H¦@¢\u0006\u0004\b\u0011\u0010\fJ\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00022\u0006\u0010\u0012\u001a\u00020\u0004H&¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"LRr/b;", "", "Luy0/g;", "", "", "c", "()Luy0/g;", "LQr/c;", "users", "Lkotlin/Result;", "", "d", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "userIds", "b", "LQr/e;", "models", "a", "userId", "", "k", "(J)Luy0/g;", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface b {
    Object a(List<FeedHiddenUserUpdateModel> list, Continuation<? super Result<Unit>> continuation);

    Object b(List<Long> list, Continuation<? super Result<Unit>> continuation);

    g<List<Long>> c();

    Object d(List<FeedHiddenUser> list, Continuation<? super Result<Unit>> continuation);

    g<Boolean> k(long userId);
}
