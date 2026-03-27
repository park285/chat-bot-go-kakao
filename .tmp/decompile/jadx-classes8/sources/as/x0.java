package as;

import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: RecommendedUserDao.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0016\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\b\u001a\u00020\u00072\u0012\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u0004\"\u00020\u0005H§@¢\u0006\u0004\b\b\u0010\tJ$\u0010\n\u001a\u00020\u00072\u0012\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u0004\"\u00020\u0005H\u0097@¢\u0006\u0004\b\n\u0010\tJ\u001b\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\f0\u000bH'¢\u0006\u0004\b\r\u0010\u000eJ\u0016\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\fH§@¢\u0006\u0004\b\u0010\u0010\u0011J\u001c\u0010\u0014\u001a\u00020\u00072\n\u0010\u0013\u001a\u00020\u0012\"\u00020\u000fH§@¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016H§@¢\u0006\u0004\b\u0017\u0010\u0011¨\u0006\u0018"}, d2 = {"Las/x0;", "", "<init>", "()V", "", "Lcs/F;", "entity", "", "g", "([Lcs/F;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "b", "Luy0/g;", "", "f", "()Luy0/g;", "", "e", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "ids", "d", "([JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class x0 {

    /* JADX INFO: compiled from: RecommendedUserDao.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.database.dao.RecommendedUserDao", f = "RecommendedUserDao.kt", l = {18, 19}, m = "deleteAndReplaceRecommendedUser$suspendImpl")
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
            return x0.c(x0.this, null, this);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0063, code lost:
    
        if (r5.g(r6, r0) == r1) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ java.lang.Object c(as.x0 r5, cs.F[] r6, kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
        /*
            boolean r0 = r7 instanceof as.x0.a
            if (r0 == 0) goto L13
            r0 = r7
            as.x0$a r0 = (as.x0.a) r0
            int r1 = r0.G
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.G = r1
            goto L18
        L13:
            as.x0$a r0 = new as.x0$a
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
            goto L66
        L2c:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L34:
            java.lang.Object r5 = r0.D
            r6 = r5
            cs.F[] r6 = (cs.F[]) r6
            java.lang.Object r5 = r0.C
            as.x0 r5 = (as.x0) r5
            kotlin.ResultKt.b(r7)
            goto L51
        L41:
            kotlin.ResultKt.b(r7)
            r0.C = r5
            r0.D = r6
            r0.G = r4
            java.lang.Object r7 = r5.a(r0)
            if (r7 != r1) goto L51
            goto L65
        L51:
            int r7 = r6.length
            java.lang.Object[] r6 = java.util.Arrays.copyOf(r6, r7)
            cs.F[] r6 = (cs.F[]) r6
            r7 = 0
            r0.C = r7
            r0.D = r7
            r0.G = r3
            java.lang.Object r5 = r5.g(r6, r0)
            if (r5 != r1) goto L66
        L65:
            return r1
        L66:
            kotlin.Unit r5 = kotlin.Unit.a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: as.x0.c(as.x0, cs.F[], kotlin.coroutines.Continuation):java.lang.Object");
    }

    public abstract Object a(Continuation<? super Integer> continuation);

    public Object b(cs.F[] fArr, Continuation<? super Unit> continuation) {
        return c(this, fArr, continuation);
    }

    public abstract Object d(long[] jArr, Continuation<? super Unit> continuation);

    public abstract Object e(Continuation<? super List<Long>> continuation);

    public abstract uy0.g<List<cs.F>> f();

    public abstract Object g(cs.F[] fArr, Continuation<? super Unit> continuation);
}
