package as;

import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: EmoticonItemDao.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H§@¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\bH'¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u0004\u0018\u00010\u00052\u0006\u0010\f\u001a\u00020\u000bH§@¢\u0006\u0004\b\r\u0010\u000eJ\u001e\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0010\u001a\u00020\u000fH§@¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\b2\u0006\u0010\u0010\u001a\u00020\u000fH'¢\u0006\u0004\b\u0013\u0010\u0014J\u0018\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0005H§@¢\u0006\u0004\b\u0017\u0010\u0018J\u001e\u0010\u001a\u001a\u00020\u00162\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H§@¢\u0006\u0004\b\u001a\u0010\u001bJ\u001e\u0010\u001d\u001a\u00020\u00162\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0004H§@¢\u0006\u0004\b\u001d\u0010\u001bJ\u0010\u0010\u001f\u001a\u00020\u001eH§@¢\u0006\u0004\b\u001f\u0010\u0007¨\u0006 "}, d2 = {"Las/E;", "", "<init>", "()V", "", "Lcs/u;", "d", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Luy0/g;", "e", "()Luy0/g;", "", "itemCode", "i", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "categories", "h", "([ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "c", "([I)Luy0/g;", "itemEntity", "", "f", "(Lcs/u;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "itemEntityList", "g", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "removeIds", "b", "", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class E {
    public abstract Object a(Continuation<? super Integer> continuation);

    public abstract Object b(List<String> list, Continuation<? super Unit> continuation);

    public abstract uy0.g<List<cs.u>> c(int[] categories);

    public abstract Object d(Continuation<? super List<cs.u>> continuation);

    public abstract uy0.g<List<cs.u>> e();

    public abstract Object f(cs.u uVar, Continuation<? super Unit> continuation);

    public abstract Object g(List<cs.u> list, Continuation<? super Unit> continuation);

    public abstract Object h(int[] iArr, Continuation<? super List<cs.u>> continuation);

    public abstract Object i(String str, Continuation<? super cs.u> continuation);
}
