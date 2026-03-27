package as;

import cs.EmoticonInstantKeywordEntity;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: EmoticonInstantKeywordDao.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004H§@¢\u0006\u0004\b\b\u0010\tJ\u001e\u0010\f\u001a\u00020\u000b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0097@¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u000bH§@¢\u0006\u0004\b\u000e\u0010\u000fJ\u001e\u0010\u0010\u001a\u00020\u000b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H§@¢\u0006\u0004\b\u0010\u0010\r¨\u0006\u0011"}, d2 = {"Las/B;", "", "<init>", "()V", "", "cutoffTime", "", "Lcs/i;", "b", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "entities", "", "d", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "c", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class B {

    /* JADX INFO: compiled from: EmoticonInstantKeywordDao.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.database.dao.EmoticonInstantKeywordDao", f = "EmoticonInstantKeywordDao.kt", l = {17, 18}, m = "replaceAll$suspendImpl")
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
            return B.e(B.this, null, this);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x005c, code lost:
    
        if (r5.c(r6, r0) == r1) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ java.lang.Object e(as.B r5, java.util.List<cs.EmoticonInstantKeywordEntity> r6, kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
        /*
            boolean r0 = r7 instanceof as.B.a
            if (r0 == 0) goto L13
            r0 = r7
            as.B$a r0 = (as.B.a) r0
            int r1 = r0.G
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.G = r1
            goto L18
        L13:
            as.B$a r0 = new as.B$a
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
            as.B r5 = (as.B) r5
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
            java.lang.Object r5 = r5.c(r6, r0)
            if (r5 != r1) goto L5f
        L5e:
            return r1
        L5f:
            kotlin.Unit r5 = kotlin.Unit.a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: as.B.e(as.B, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public abstract Object a(Continuation<? super Unit> continuation);

    public abstract Object b(long j, Continuation<? super List<EmoticonInstantKeywordEntity>> continuation);

    public abstract Object c(List<EmoticonInstantKeywordEntity> list, Continuation<? super Unit> continuation);

    public Object d(List<EmoticonInstantKeywordEntity> list, Continuation<? super Unit> continuation) {
        return e(this, list, continuation);
    }
}
