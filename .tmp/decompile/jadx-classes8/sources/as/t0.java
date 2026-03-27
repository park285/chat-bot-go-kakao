package as;

import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: RecentlyEmoticonDao.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H§@¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H§@¢\u0006\u0004\b\n\u0010\u000bJ\u001b\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\fH'¢\u0006\u0004\b\r\u0010\u000eJ+\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H'¢\u0006\u0004\b\u0013\u0010\u0014J\u001e\u0010\u0017\u001a\u00020\u00072\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0004H§@¢\u0006\u0004\b\u0017\u0010\tJ\u0010\u0010\u0018\u001a\u00020\u0007H§@¢\u0006\u0004\b\u0018\u0010\u000bJ\u0018\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH§@¢\u0006\u0004\b\u0019\u0010\u001aJ \u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH§@¢\u0006\u0004\b\u001c\u0010\u001dJ&\u0010 \u001a\u00020\u00072\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u001e0\u00042\u0006\u0010\u001f\u001a\u00020\u0011H\u0097@¢\u0006\u0004\b \u0010!J4\u0010#\u001a\u00020\u00072\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u001e0\u00042\u0006\u0010\u001f\u001a\u00020\u0011H\u0097@¢\u0006\u0004\b#\u0010$¨\u0006%"}, d2 = {"Las/t0;", "", "<init>", "()V", "", "Lcs/E;", "recentlyEmoticonEntity", "", "j", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "f", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Luy0/g;", "g", "()Luy0/g;", "", "categories", "", "limit", "i", "([II)Luy0/g;", "", "removeItemCodes", "b", "a", "h", "([ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "exceedCount", "e", "(I[ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "LHM/s;", "maxCount", "c", "(Ljava/util/List;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "entities", "k", "(Ljava/util/List;Ljava/util/List;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public abstract class t0 {
    public static final int a = 0;

    /* JADX INFO: compiled from: RecentlyEmoticonDao.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.database.dao.RecentlyEmoticonDao", f = "RecentlyEmoticonDao.kt", l = {59, 61}, m = "deleteOldestIfNeeded$suspendImpl")
    public static final class a extends ContinuationImpl {
        public Object C;
        public Object D;
        public int E;
        public /* synthetic */ Object F;
        public int H;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.F = obj;
            this.H |= Integer.MIN_VALUE;
            return t0.d(t0.this, null, 0, this);
        }
    }

    /* JADX INFO: compiled from: RecentlyEmoticonDao.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.database.dao.RecentlyEmoticonDao", f = "RecentlyEmoticonDao.kt", l = {71, 72}, m = "insertAndTrim$suspendImpl")
    public static final class b extends ContinuationImpl {
        public Object C;
        public Object D;
        public int E;
        public /* synthetic */ Object F;
        public int H;

        public b(Continuation<? super b> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.F = obj;
            this.H |= Integer.MIN_VALUE;
            return t0.l(t0.this, null, null, 0, this);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0099, code lost:
    
        if (r6.e(r9 - r8, r7, r0) == r1) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ java.lang.Object d(as.t0 r6, java.util.List<? extends HM.s> r7, int r8, kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
        /*
            boolean r0 = r9 instanceof as.t0.a
            if (r0 == 0) goto L13
            r0 = r9
            as.t0$a r0 = (as.t0.a) r0
            int r1 = r0.H
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.H = r1
            goto L18
        L13:
            as.t0$a r0 = new as.t0$a
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.F
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.H
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L46
            if (r2 == r4) goto L35
            if (r2 != r3) goto L2d
            kotlin.ResultKt.b(r9)
            goto L9c
        L2d:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L35:
            int r8 = r0.E
            java.lang.Object r6 = r0.D
            int[] r6 = (int[]) r6
            java.lang.Object r7 = r0.C
            as.t0 r7 = (as.t0) r7
            kotlin.ResultKt.b(r9)
            r5 = r7
            r7 = r6
            r6 = r5
            goto L85
        L46:
            kotlin.ResultKt.b(r9)
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            java.util.ArrayList r9 = new java.util.ArrayList
            r2 = 10
            int r2 = kotlin.collections.CollectionsKt__IterablesKt.collectionSizeOrDefault(r7, r2)
            r9.<init>(r2)
            java.util.Iterator r7 = r7.iterator()
        L5a:
            boolean r2 = r7.hasNext()
            if (r2 == 0) goto L72
            java.lang.Object r2 = r7.next()
            HM.s r2 = (HM.s) r2
            int r2 = r2.value()
            java.lang.Integer r2 = kotlin.coroutines.jvm.internal.Boxing.d(r2)
            r9.add(r2)
            goto L5a
        L72:
            int[] r7 = kotlin.collections.CollectionsKt.toIntArray(r9)
            r0.C = r6
            r0.D = r7
            r0.E = r8
            r0.H = r4
            java.lang.Object r9 = r6.h(r7, r0)
            if (r9 != r1) goto L85
            goto L9b
        L85:
            java.lang.Number r9 = (java.lang.Number) r9
            int r9 = r9.intValue()
            if (r9 <= r8) goto L9f
            int r9 = r9 - r8
            r8 = 0
            r0.C = r8
            r0.D = r8
            r0.H = r3
            java.lang.Object r6 = r6.e(r9, r7, r0)
            if (r6 != r1) goto L9c
        L9b:
            return r1
        L9c:
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        L9f:
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: as.t0.d(as.t0, java.util.List, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0060, code lost:
    
        if (r5.c(r7, r8, r0) == r1) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ java.lang.Object l(as.t0 r5, java.util.List<cs.E> r6, java.util.List<? extends HM.s> r7, int r8, kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
        /*
            boolean r0 = r9 instanceof as.t0.b
            if (r0 == 0) goto L13
            r0 = r9
            as.t0$b r0 = (as.t0.b) r0
            int r1 = r0.H
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.H = r1
            goto L18
        L13:
            as.t0$b r0 = new as.t0$b
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.F
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.H
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L43
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            kotlin.ResultKt.b(r9)
            goto L63
        L2c:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L34:
            int r8 = r0.E
            java.lang.Object r5 = r0.D
            r7 = r5
            java.util.List r7 = (java.util.List) r7
            java.lang.Object r5 = r0.C
            as.t0 r5 = (as.t0) r5
            kotlin.ResultKt.b(r9)
            goto L55
        L43:
            kotlin.ResultKt.b(r9)
            r0.C = r5
            r0.D = r7
            r0.E = r8
            r0.H = r4
            java.lang.Object r6 = r5.j(r6, r0)
            if (r6 != r1) goto L55
            goto L62
        L55:
            r6 = 0
            r0.C = r6
            r0.D = r6
            r0.H = r3
            java.lang.Object r5 = r5.c(r7, r8, r0)
            if (r5 != r1) goto L63
        L62:
            return r1
        L63:
            kotlin.Unit r5 = kotlin.Unit.a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: as.t0.l(as.t0, java.util.List, java.util.List, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public abstract Object a(Continuation<? super Unit> continuation);

    public abstract Object b(List<String> list, Continuation<? super Unit> continuation);

    public Object c(List<? extends HM.s> list, int i, Continuation<? super Unit> continuation) {
        return d(this, list, i, continuation);
    }

    public abstract Object e(int i, int[] iArr, Continuation<? super Unit> continuation);

    public abstract Object f(Continuation<? super List<cs.E>> continuation);

    public abstract uy0.g<List<cs.E>> g();

    public abstract Object h(int[] iArr, Continuation<? super Integer> continuation);

    public abstract uy0.g<List<cs.E>> i(int[] categories, int limit);

    public abstract Object j(List<cs.E> list, Continuation<? super Unit> continuation);

    public Object k(List<cs.E> list, List<? extends HM.s> list2, int i, Continuation<? super Unit> continuation) {
        return l(this, list, list2, i, continuation);
    }
}
