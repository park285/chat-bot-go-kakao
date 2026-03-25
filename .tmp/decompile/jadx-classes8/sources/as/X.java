package as;

import cs.InAppBrowserUrlTitle;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: InAppBrowserUrlDao.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\u0005\bg\u0018\u00002\u00020\u0001J*\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0097@¢\u0006\u0004\b\b\u0010\tJ \u0010\n\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0097@¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\u000e\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\fH§@¢\u0006\u0004\b\u000e\u0010\u000fJ\u0018\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H§@¢\u0006\u0004\b\u0013\u0010\u0014J$\u0010\u0016\u001a\u00020\u00072\u0012\u0010\r\u001a\n\u0012\u0006\b\u0001\u0012\u00020\f0\u0015\"\u00020\fH§@¢\u0006\u0004\b\u0016\u0010\u0017J\u0018\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u0018H§@¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0007H§@¢\u0006\u0004\b\u001c\u0010\u001dJ\u0018\u0010\u001f\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u0012H§@¢\u0006\u0004\b\u001f\u0010 J\u001e\u0010\"\u001a\b\u0012\u0004\u0012\u00020\f0!2\u0006\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\"\u0010#J\u001e\u0010%\u001a\b\u0012\u0004\u0012\u00020\f0!2\u0006\u0010$\u001a\u00020\u0012H§@¢\u0006\u0004\b%\u0010 ¨\u0006&"}, d2 = {"Las/X;", "", "", "url", "title", "", "isUniqueInsertion", "", "d", "(Ljava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "e", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcs/s;", "inAppBrowserUrlEntry", "j", "(Lcs/s;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcs/t;", "inAppBrowserUrlTitle", "", "h", "(Lcs/t;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "g", "([Lcs/s;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "id", "b", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "recentCount", "f", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "c", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "limit", "i", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface X {

    /* JADX INFO: compiled from: InAppBrowserUrlDao.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class a {

        /* JADX INFO: renamed from: as.X$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: InAppBrowserUrlDao.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.kakao.talk.database.dao.InAppBrowserUrlDao$DefaultImpls", f = "InAppBrowserUrlDao.kt", l = {20, 21, 25}, m = "insert")
        public static final class C0207a extends ContinuationImpl {
            public Object C;
            public Object D;
            public Object E;
            public /* synthetic */ Object F;
            public int G;

            public C0207a(Continuation<? super C0207a> continuation) {
                super(continuation);
            }

            public final Object invokeSuspend(Object obj) {
                this.F = obj;
                this.G |= Integer.MIN_VALUE;
                return a.a(null, null, null, false, this);
            }
        }

        /* JADX INFO: compiled from: InAppBrowserUrlDao.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.kakao.talk.database.dao.InAppBrowserUrlDao$DefaultImpls", f = "InAppBrowserUrlDao.kt", l = {30, 33}, m = "update")
        public static final class b extends ContinuationImpl {
            public Object C;
            public Object D;
            public /* synthetic */ Object E;
            public int F;

            public b(Continuation<? super b> continuation) {
                super(continuation);
            }

            public final Object invokeSuspend(Object obj) {
                this.E = obj;
                this.F |= Integer.MIN_VALUE;
                return a.b(null, null, null, this);
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:29:0x00bd, code lost:
        
            if (r11.j(r4, r0) != r1) goto L31;
         */
        /* JADX WARN: Removed duplicated region for block: B:25:0x007b  */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static java.lang.Object a(as.X r11, java.lang.String r12, java.lang.String r13, boolean r14, kotlin.coroutines.Continuation<? super kotlin.Unit> r15) {
            /*
                boolean r0 = r15 instanceof as.X.a.C0207a
                if (r0 == 0) goto L13
                r0 = r15
                as.X$a$a r0 = (as.X.a.C0207a) r0
                int r1 = r0.G
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.G = r1
                goto L18
            L13:
                as.X$a$a r0 = new as.X$a$a
                r0.<init>(r15)
            L18:
                java.lang.Object r15 = r0.F
                java.lang.Object r1 = rx0.a.f()
                int r2 = r0.G
                r3 = 3
                r4 = 2
                r5 = 1
                if (r2 == 0) goto L5d
                if (r2 == r5) goto L4b
                if (r2 == r4) goto L38
                if (r2 != r3) goto L30
                kotlin.ResultKt.b(r15)
                goto Lc0
            L30:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r12)
                throw r11
            L38:
                java.lang.Object r11 = r0.E
                java.lang.String r11 = (java.lang.String) r11
                java.lang.Object r12 = r0.D
                java.lang.String r12 = (java.lang.String) r12
                java.lang.Object r13 = r0.C
                as.X r13 = (as.X) r13
                kotlin.ResultKt.b(r15)
                r10 = r13
                r13 = r11
                r11 = r10
                goto L9a
            L4b:
                java.lang.Object r11 = r0.E
                r13 = r11
                java.lang.String r13 = (java.lang.String) r13
                java.lang.Object r11 = r0.D
                r12 = r11
                java.lang.String r12 = (java.lang.String) r12
                java.lang.Object r11 = r0.C
                as.X r11 = (as.X) r11
                kotlin.ResultKt.b(r15)
                goto L71
            L5d:
                kotlin.ResultKt.b(r15)
                if (r14 == 0) goto L9a
                r0.C = r11
                r0.D = r12
                r0.E = r13
                r0.G = r5
                java.lang.Object r15 = r11.c(r12, r0)
                if (r15 != r1) goto L71
                goto Lbf
            L71:
                java.util.List r15 = (java.util.List) r15
                java.util.Collection r15 = (java.util.Collection) r15
                boolean r14 = r15.isEmpty()
                if (r14 != 0) goto L9a
                r14 = 0
                cs.s[] r14 = new cs.s[r14]
                java.lang.Object[] r14 = r15.toArray(r14)
                cs.s[] r14 = (cs.s[]) r14
                int r15 = r14.length
                java.lang.Object[] r14 = java.util.Arrays.copyOf(r14, r15)
                cs.s[] r14 = (cs.s[]) r14
                r0.C = r11
                r0.D = r12
                r0.E = r13
                r0.G = r4
                java.lang.Object r14 = r11.g(r14, r0)
                if (r14 != r1) goto L9a
                goto Lbf
            L9a:
                r7 = r12
                r6 = r13
                long r12 = java.lang.System.currentTimeMillis()
                r14 = 1000(0x3e8, float:1.401E-42)
                long r14 = (long) r14
                long r12 = r12 / r14
                cs.s r4 = new cs.s
                java.lang.Long r8 = kotlin.coroutines.jvm.internal.Boxing.e(r12)
                java.lang.String r9 = ""
                r5 = 0
                r4.<init>(r5, r6, r7, r8, r9)
                r12 = 0
                r0.C = r12
                r0.D = r12
                r0.E = r12
                r0.G = r3
                java.lang.Object r11 = r11.j(r4, r0)
                if (r11 != r1) goto Lc0
            Lbf:
                return r1
            Lc0:
                kotlin.Unit r11 = kotlin.Unit.a
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: as.X.a.a(as.X, java.lang.String, java.lang.String, boolean, kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX WARN: Code restructure failed: missing block: B:24:0x007d, code lost:
        
            if (r11 == r1) goto L25;
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static java.lang.Object b(as.X r8, java.lang.String r9, java.lang.String r10, kotlin.coroutines.Continuation<? super java.lang.Boolean> r11) {
            /*
                boolean r0 = r11 instanceof as.X.a.b
                if (r0 == 0) goto L13
                r0 = r11
                as.X$a$b r0 = (as.X.a.b) r0
                int r1 = r0.F
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.F = r1
                goto L18
            L13:
                as.X$a$b r0 = new as.X$a$b
                r0.<init>(r11)
            L18:
                java.lang.Object r11 = r0.E
                java.lang.Object r1 = rx0.a.f()
                int r2 = r0.F
                r3 = 2
                r4 = 0
                r5 = 1
                if (r2 == 0) goto L42
                if (r2 == r5) goto L35
                if (r2 != r3) goto L2d
                kotlin.ResultKt.b(r11)
                goto L80
            L2d:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r9)
                throw r8
            L35:
                java.lang.Object r8 = r0.D
                r10 = r8
                java.lang.String r10 = (java.lang.String) r10
                java.lang.Object r8 = r0.C
                as.X r8 = (as.X) r8
                kotlin.ResultKt.b(r11)
                goto L52
            L42:
                kotlin.ResultKt.b(r11)
                r0.C = r8
                r0.D = r10
                r0.F = r5
                java.lang.Object r11 = r8.c(r9, r0)
                if (r11 != r1) goto L52
                goto L7f
            L52:
                java.util.List r11 = (java.util.List) r11
                r9 = r11
                java.util.Collection r9 = (java.util.Collection) r9
                boolean r9 = r9.isEmpty()
                if (r9 != 0) goto L89
                java.lang.Object r9 = kotlin.collections.CollectionsKt.first(r11)
                cs.s r9 = (cs.s) r9
                java.lang.Long r9 = r9.getId()
                if (r9 == 0) goto L89
                long r6 = r9.longValue()
                cs.t r9 = new cs.t
                r9.<init>(r6, r10)
                r10 = 0
                r0.C = r10
                r0.D = r10
                r0.F = r3
                java.lang.Object r11 = r8.h(r9, r0)
                if (r11 != r1) goto L80
            L7f:
                return r1
            L80:
                java.lang.Number r11 = (java.lang.Number) r11
                int r8 = r11.intValue()
                if (r8 <= 0) goto L89
                r4 = r5
            L89:
                java.lang.Boolean r8 = kotlin.coroutines.jvm.internal.Boxing.a(r4)
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: as.X.a.b(as.X, java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    Object a(Continuation<? super Unit> continuation);

    Object b(long j, Continuation<? super Integer> continuation);

    Object c(String str, Continuation<? super List<cs.s>> continuation);

    Object d(String str, String str2, boolean z, Continuation<? super Unit> continuation);

    Object e(String str, String str2, Continuation<? super Boolean> continuation);

    Object f(int i, Continuation<? super Unit> continuation);

    Object g(cs.s[] sVarArr, Continuation<? super Unit> continuation);

    Object h(InAppBrowserUrlTitle inAppBrowserUrlTitle, Continuation<? super Integer> continuation);

    Object i(int i, Continuation<? super List<cs.s>> continuation);

    Object j(cs.s sVar, Continuation<? super Unit> continuation);
}
