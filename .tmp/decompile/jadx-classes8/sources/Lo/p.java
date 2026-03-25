package Lo;

import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: BotCommandLogDao.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\t\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH§@¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0097@¢\u0006\u0004\b\r\u0010\fJ \u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\t0\u000e2\b\b\u0002\u0010\u0005\u001a\u00020\u0002H§@¢\u0006\u0004\b\u000f\u0010\bJ%\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000e0\u00102\b\b\u0002\u0010\u0005\u001a\u00020\u0002H'¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0013\u001a\u00020\u00062\b\b\u0002\u0010\u0005\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0013\u0010\bJ\u0018\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0014H§@¢\u0006\u0004\b\u0016\u0010\u0017J\u0018\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0014H\u0097@¢\u0006\u0004\b\u0018\u0010\u0017J\u0018\u0010\u0019\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH§@¢\u0006\u0004\b\u0019\u0010\fJ\u0018\u0010\u001a\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0097@¢\u0006\u0004\b\u001a\u0010\fJ\u0018\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u0014H§@¢\u0006\u0004\b\u001c\u0010\u0017¨\u0006\u001d"}, d2 = {"LLo/p;", "", "", "k", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "count", "", "i", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "LLo/u;", "log", "l", "(LLo/u;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "d", "", "e", "Luy0/g;", "f", "(I)Luy0/g;", "c", "", "id", "j", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "b", "g", "excludeId", "h", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface p {

    /* JADX INFO: compiled from: BotCommandLogDao.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class a {

        /* JADX INFO: renamed from: Lo.p$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: BotCommandLogDao.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.kakao.talk.chatbot.data.BotCommandLogDao$DefaultImpls", f = "BotCommandLogDao.kt", l = {24, 26, 28, 33, 35}, m = "addUserSentCommandLog")
        public static final class C0076a extends ContinuationImpl {
            public Object C;
            public Object D;
            public /* synthetic */ Object E;
            public int F;

            public C0076a(Continuation<? super C0076a> continuation) {
                super(continuation);
            }

            public final Object invokeSuspend(Object obj) {
                this.E = obj;
                this.F |= Integer.MIN_VALUE;
                return a.a(null, null, this);
            }
        }

        /* JADX INFO: compiled from: BotCommandLogDao.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.kakao.talk.chatbot.data.BotCommandLogDao$DefaultImpls", f = "BotCommandLogDao.kt", l = {53, 54}, m = "deleteUserSentCommendLogById")
        public static final class b extends ContinuationImpl {
            public Object C;
            public long D;
            public /* synthetic */ Object E;
            public int F;

            public b(Continuation<? super b> continuation) {
                super(continuation);
            }

            public final Object invokeSuspend(Object obj) {
                this.E = obj;
                this.F |= Integer.MIN_VALUE;
                return a.c(null, 0L, this);
            }
        }

        /* JADX INFO: compiled from: BotCommandLogDao.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.kakao.talk.chatbot.data.BotCommandLogDao$DefaultImpls", f = "BotCommandLogDao.kt", l = {63, 64}, m = "updateUserSentCommendLogById")
        public static final class c extends ContinuationImpl {
            public Object C;
            public Object D;
            public /* synthetic */ Object E;
            public int F;

            public c(Continuation<? super c> continuation) {
                super(continuation);
            }

            public final Object invokeSuspend(Object obj) {
                this.E = obj;
                this.F |= Integer.MIN_VALUE;
                return a.f(null, null, this);
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:51:0x00f2, code lost:
        
            if (r13.l(r12, r0) != r1) goto L53;
         */
        /* JADX WARN: Removed duplicated region for block: B:39:0x00b8  */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static java.lang.Object a(Lo.p r12, Lo.u r13, kotlin.coroutines.Continuation<? super kotlin.Unit> r14) {
            /*
                Method dump skipped, instruction units count: 248
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: Lo.p.a.a(Lo.p, Lo.u, kotlin.coroutines.Continuation):java.lang.Object");
        }

        public static /* synthetic */ Object b(p pVar, int i, Continuation continuation, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: deleteLogsExceedingMaxUiCount");
            }
            if ((i2 & 1) != 0) {
                i = 8;
            }
            return pVar.c(i, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x0058, code lost:
        
            if (r6.j(r7, r0) == r1) goto L21;
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static java.lang.Object c(Lo.p r6, long r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
            /*
                boolean r0 = r9 instanceof Lo.p.a.b
                if (r0 == 0) goto L13
                r0 = r9
                Lo.p$a$b r0 = (Lo.p.a.b) r0
                int r1 = r0.F
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.F = r1
                goto L18
            L13:
                Lo.p$a$b r0 = new Lo.p$a$b
                r0.<init>(r9)
            L18:
                java.lang.Object r9 = r0.E
                java.lang.Object r1 = rx0.a.f()
                int r2 = r0.F
                r3 = 0
                r4 = 2
                r5 = 1
                if (r2 == 0) goto L3f
                if (r2 == r5) goto L35
                if (r2 != r4) goto L2d
                kotlin.ResultKt.b(r9)
                goto L5b
            L2d:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L35:
                long r7 = r0.D
                java.lang.Object r6 = r0.C
                Lo.p r6 = (Lo.p) r6
                kotlin.ResultKt.b(r9)
                goto L50
            L3f:
                kotlin.ResultKt.b(r9)
                r0.C = r6
                r0.D = r7
                r0.F = r5
                r9 = 0
                java.lang.Object r9 = b(r6, r9, r0, r5, r3)
                if (r9 != r1) goto L50
                goto L5a
            L50:
                r0.C = r3
                r0.F = r4
                java.lang.Object r6 = r6.j(r7, r0)
                if (r6 != r1) goto L5b
            L5a:
                return r1
            L5b:
                kotlin.Unit r6 = kotlin.Unit.a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: Lo.p.a.c(Lo.p, long, kotlin.coroutines.Continuation):java.lang.Object");
        }

        public static /* synthetic */ Object d(p pVar, int i, Continuation continuation, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getUserSentCommandLog");
            }
            if ((i2 & 1) != 0) {
                i = 8;
            }
            return pVar.e(i, continuation);
        }

        public static /* synthetic */ uy0.g e(p pVar, int i, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getUserSentCommandLogByFlow");
            }
            if ((i2 & 1) != 0) {
                i = 8;
            }
            return pVar.f(i);
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x005d, code lost:
        
            if (r6.b(r7, r0) == r1) goto L21;
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static java.lang.Object f(Lo.p r6, Lo.u r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
            /*
                boolean r0 = r8 instanceof Lo.p.a.c
                if (r0 == 0) goto L13
                r0 = r8
                Lo.p$a$c r0 = (Lo.p.a.c) r0
                int r1 = r0.F
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.F = r1
                goto L18
            L13:
                Lo.p$a$c r0 = new Lo.p$a$c
                r0.<init>(r8)
            L18:
                java.lang.Object r8 = r0.E
                java.lang.Object r1 = rx0.a.f()
                int r2 = r0.F
                r3 = 2
                r4 = 0
                r5 = 1
                if (r2 == 0) goto L42
                if (r2 == r5) goto L35
                if (r2 != r3) goto L2d
                kotlin.ResultKt.b(r8)
                goto L60
            L2d:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L35:
                java.lang.Object r6 = r0.D
                r7 = r6
                Lo.u r7 = (Lo.u) r7
                java.lang.Object r6 = r0.C
                Lo.p r6 = (Lo.p) r6
                kotlin.ResultKt.b(r8)
                goto L53
            L42:
                kotlin.ResultKt.b(r8)
                r0.C = r6
                r0.D = r7
                r0.F = r5
                r8 = 0
                java.lang.Object r8 = b(r6, r8, r0, r5, r4)
                if (r8 != r1) goto L53
                goto L5f
            L53:
                r0.C = r4
                r0.D = r4
                r0.F = r3
                java.lang.Object r6 = r6.b(r7, r0)
                if (r6 != r1) goto L60
            L5f:
                return r1
            L60:
                kotlin.Unit r6 = kotlin.Unit.a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: Lo.p.a.f(Lo.p, Lo.u, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    Object a(long j, Continuation<? super Unit> continuation);

    Object b(u uVar, Continuation<? super Unit> continuation);

    Object c(int i, Continuation<? super Unit> continuation);

    Object d(u uVar, Continuation<? super Unit> continuation);

    Object e(int i, Continuation<? super List<u>> continuation);

    uy0.g<List<u>> f(int count);

    Object g(u uVar, Continuation<? super Unit> continuation);

    Object h(long j, Continuation<? super Integer> continuation);

    Object i(int i, Continuation<? super Unit> continuation);

    Object j(long j, Continuation<? super Unit> continuation);

    Object k(Continuation<? super Integer> continuation);

    Object l(u uVar, Continuation<? super Unit> continuation);
}
