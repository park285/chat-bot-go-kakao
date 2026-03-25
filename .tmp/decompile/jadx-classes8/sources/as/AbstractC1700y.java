package as;

import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: renamed from: as.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: EmoticonFavoriteDao.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H§@¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\u000b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0005H§@¢\u0006\u0004\b\u000b\u0010\fJ\u0016\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H§@¢\u0006\u0004\b\r\u0010\u000eJ\u0016\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004H§@¢\u0006\u0004\b\u0010\u0010\u000eJ\u001b\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0011H'¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0007H§@¢\u0006\u0004\b\u0014\u0010\u000eJ \u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u0016H§@¢\u0006\u0004\b\u0018\u0010\u0019J\u001e\u0010\u001a\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0097@¢\u0006\u0004\b\u001a\u0010\t¨\u0006\u001b"}, d2 = {"Las/y;", "", "<init>", "()V", "", "Lcs/n;", "list", "", "h", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "favoriteEmoticonEntity", "i", "(Lcs/n;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "e", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "g", "Luy0/g;", "f", "()Luy0/g;", "a", "itemCode", "", "emotIdx", "d", "(Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "b", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class AbstractC1700y {

    /* JADX INFO: renamed from: as.y$a */
    /* JADX INFO: compiled from: EmoticonFavoriteDao.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.database.dao.EmoticonFavoriteDao", f = "EmoticonFavoriteDao.kt", l = {43, 44}, m = "deleteAndInsertList$suspendImpl")
    public static final class a extends ContinuationImpl {
        public Object C;
        public Object D;
        public /* synthetic */ Object E;
        public int G;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.E = obj;
            this.G |= Integer.MIN_VALUE;
            return AbstractC1700y.c(AbstractC1700y.this, null, this);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x005c, code lost:
    
        if (r5.h(r6, r0) == r1) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ java.lang.Object c(as.AbstractC1700y r5, java.util.List<cs.n> r6, kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
        /*
            boolean r0 = r7 instanceof as.AbstractC1700y.a
            if (r0 == 0) goto L13
            r0 = r7
            as.y$a r0 = (as.AbstractC1700y.a) r0
            int r1 = r0.G
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.G = r1
            goto L18
        L13:
            as.y$a r0 = new as.y$a
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.E
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.G
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L41
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            kotlin.ResultKt.b(r7)
            goto L5f
        L2c:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L34:
            java.lang.Object r5 = r0.D
            r6 = r5
            java.util.List r6 = (java.util.List) r6
            java.lang.Object r5 = r0.C
            as.y r5 = (as.AbstractC1700y) r5
            kotlin.ResultKt.b(r7)
            goto L51
        L41:
            kotlin.ResultKt.b(r7)
            r0.C = r5
            r0.D = r6
            r0.G = r4
            java.lang.Object r7 = r5.a(r0)
            if (r7 != r1) goto L51
            goto L5e
        L51:
            r7 = 0
            r0.C = r7
            r0.D = r7
            r0.G = r3
            java.lang.Object r5 = r5.h(r6, r0)
            if (r5 != r1) goto L5f
        L5e:
            return r1
        L5f:
            kotlin.Unit r5 = kotlin.Unit.a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: as.AbstractC1700y.c(as.y, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public abstract Object a(Continuation<? super Unit> continuation);

    public Object b(List<cs.n> list, Continuation<? super Unit> continuation) {
        return c(this, list, continuation);
    }

    public abstract Object d(String str, int i, Continuation<? super Unit> continuation);

    public abstract Object e(Continuation<? super List<cs.n>> continuation);

    public abstract uy0.g<List<cs.n>> f();

    public abstract Object g(Continuation<? super List<String>> continuation);

    public abstract Object h(List<cs.n> list, Continuation<? super Unit> continuation);

    public abstract Object i(cs.n nVar, Continuation<? super Unit> continuation);
}
