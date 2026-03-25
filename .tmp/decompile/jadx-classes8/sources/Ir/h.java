package Ir;

import Kr.UserContactEntity;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: UserContactDao.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\bg\u0018\u00002\u00020\u0001J\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H§@¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\u0006H§@¢\u0006\u0004\b\b\u0010\tJ$\u0010\r\u001a\u00020\f2\u0012\u0010\u000b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\n\"\u00020\u0003H§@¢\u0006\u0004\b\r\u0010\u000eJ\u001e\u0010\u0010\u001a\u00020\f2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0002H§@¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\fH§@¢\u0006\u0004\b\u0012\u0010\u0005¨\u0006\u0013"}, d2 = {"LIr/h;", "", "", "LKr/c;", "e", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "phoneNumber", "d", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "contacts", "", "a", "([LKr/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "phoneNumbers", "b", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "c", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface h {
    Object a(UserContactEntity[] userContactEntityArr, Continuation<? super Unit> continuation);

    Object b(List<String> list, Continuation<? super Unit> continuation);

    Object c(Continuation<? super Unit> continuation);

    Object d(String str, Continuation<? super String> continuation);

    Object e(Continuation<? super List<UserContactEntity>> continuation);
}
