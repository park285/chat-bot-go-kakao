package ry0;

import Il0.a;
import Il0.d;
import O80.SameCiAccountAuthRequestEntity;
import Pt0.a;
import Qt0.e;
import Qt0.f;
import androidx.lifecycle.H;
import androidx.lifecycle.i0;
import androidx.lifecycle.j0;
import com.kakaopay.account.sameci.domain.entity.SameCiAccountMeEntity;
import com.kakaopay.shared.error.exception.PayException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ry0.A0;
import ry0.InterfaceC0879d;
import ry0.InterfaceC0941a;
import ry0.InterfaceC0997g;
import ry0.InterfaceC1011D;
import ry0.InterfaceC1012E;
import ry0.O;
import ty0.g;
import ty0.j;
import uy0.C;
import uy0.Q;
import uy0.T;
import uy0.i;

/* JADX INFO: renamed from: J80.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SameCiViewModel.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000Ö\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B%\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nH\u0082@¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0015\u001a\u00020\u000f2\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\n0\u0012¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u000f¢\u0006\u0004\b\u0017\u0010\u0018J#\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u00192\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\n0\u001b¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001f\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u0005¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u000fH\u0000¢\u0006\u0004\b!\u0010\u0018J\u000f\u0010\"\u001a\u00020\nH\u0000¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u000fH\u0000¢\u0006\u0004\b$\u0010\u0018JE\u0010-\u001a\u00020\u000f*\u00020%2\u0006\u0010'\u001a\u00020&2'\u0010,\u001a#\b\u0001\u0012\u0004\u0012\u00020%\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0)\u0012\u0006\u0012\u0004\u0018\u00010*0(¢\u0006\u0002\b+H\u0096\u0001¢\u0006\u0004\b-\u0010.J\u0018\u00101\u001a\u00020\n2\u0006\u00100\u001a\u00020/H\u0096\u0001¢\u0006\u0004\b1\u00102JM\u00107\u001a\u00020\u000f*\u00020%2\u0006\u00104\u001a\u0002032\u0006\u00106\u001a\u0002052'\u0010,\u001a#\b\u0001\u0012\u0004\u0012\u00020%\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0)\u0012\u0006\u0012\u0004\u0018\u00010*0(¢\u0006\u0002\b+H\u0096\u0001¢\u0006\u0004\b7\u00108JU\u0010:\u001a\u00020\u000f*\u00020%2\u0006\u00109\u001a\u00020\u00192\u0006\u00104\u001a\u0002032\u0006\u00106\u001a\u0002052'\u0010,\u001a#\b\u0001\u0012\u0004\u0012\u00020%\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0)\u0012\u0006\u0012\u0004\u0018\u00010*0(¢\u0006\u0002\b+H\u0096\u0001¢\u0006\u0004\b:\u0010;R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b@\u0010?\u001a\u0004\bA\u0010BR\u001a\u0010G\u001a\b\u0012\u0004\u0012\u00020D0C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u001d\u0010M\u001a\b\u0012\u0004\u0012\u00020D0H8\u0006¢\u0006\f\n\u0004\bI\u0010J\u001a\u0004\bK\u0010LR\u001a\u0010P\u001a\b\u0012\u0004\u0012\u00020N0C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010FR\u001d\u0010S\u001a\b\u0012\u0004\u0012\u00020N0H8\u0006¢\u0006\f\n\u0004\bQ\u0010J\u001a\u0004\bR\u0010LR\u001a\u0010V\u001a\b\u0012\u0004\u0012\u00020T0C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010FR\u001d\u0010Y\u001a\b\u0012\u0004\u0012\u00020T0H8\u0006¢\u0006\f\n\u0004\bW\u0010J\u001a\u0004\bX\u0010LR\u001a\u0010\\\u001a\b\u0012\u0004\u0012\u00020Z0C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010FR\u001d\u0010_\u001a\b\u0012\u0004\u0012\u00020Z0H8\u0006¢\u0006\f\n\u0004\b]\u0010J\u001a\u0004\b^\u0010LR\u001a\u0010d\u001a\b\u0012\u0004\u0012\u00020a0`8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u0010cR\u001d\u0010j\u001a\b\u0012\u0004\u0012\u00020a0e8\u0006¢\u0006\f\n\u0004\bf\u0010g\u001a\u0004\bh\u0010iR\u001a\u0010l\u001a\b\u0012\u0004\u0012\u00020\u00050e8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\bk\u0010iR\u001a\u0010m\u001a\b\u0012\u0004\u0012\u00020&0H8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\bI\u0010LR\u001a\u0010o\u001a\b\u0012\u0004\u0012\u00020\u00050H8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\bn\u0010LR \u0010u\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020r0q0p8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\bs\u0010tR \u0010x\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020v0q0p8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\bw\u0010t¨\u0006y"}, d2 = {"LJ80/q;", "Landroidx/lifecycle/i0;", "LPt0/a;", "LN80/a;", "sameCiRepository", "", "startContacts", "fromAccountSwitching", "<init>", "(LN80/a;ZZ)V", "", "i2", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/kakaopay/account/sameci/domain/entity/SameCiAccountMeEntity;", "sameCiAccountMeEntity", "Lry0/A0;", "w2", "(Lcom/kakaopay/account/sameci/domain/entity/SameCiAccountMeEntity;)Lry0/A0;", "Lkotlin/Function1;", "LO80/a;", "result", "u2", "(Lkotlin/jvm/functions/Function1;)Lry0/A0;", "j2", "()Lry0/A0;", "", "authTransactionId", "Lkotlin/Function0;", "v2", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Lry0/A0;", "type", "m2", "(Z)Lry0/A0;", "r2", "s2", "()V", "t2", "Lry0/M;", "LQt0/f;", "loadingStyle", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "block", "J2", "(Lry0/M;LQt0/f;Lkotlin/jvm/functions/Function2;)Lry0/A0;", "LQt0/e;", "loadingRequest", "u0", "(LQt0/e;)V", "Lkotlin/coroutines/CoroutineContext;", "context", "Lry0/O;", "start", "payLaunch", "(Lry0/M;Lkotlin/coroutines/CoroutineContext;Lry0/O;Lkotlin/jvm/functions/Function2;)Lry0/A0;", "jobName", "payLaunchWithJobName", "(Lry0/M;Ljava/lang/String;Lkotlin/coroutines/CoroutineContext;Lry0/O;Lkotlin/jvm/functions/Function2;)Lry0/A0;", "D", "LN80/a;", "E", "Z", "F", "o2", "()Z", "Luy0/C;", "LQ80/a;", "G", "Luy0/C;", "_anotherAccountNonMaskingUiState", "Luy0/Q;", "H", "Luy0/Q;", "k2", "()Luy0/Q;", "anotherAccountNonMaskingUiState", "LS80/g;", "I", "_deRegisterLoadingUiState", "J", "l2", "deRegisterLoadingUiState", "LT80/E;", "K", "_sameCiRegistrationUiState", "L", "q2", "sameCiRegistrationInfoUiState", "LP80/d;", "M", "_sameCiInitUiState", "N", "p2", "sameCiInitUiState", "Lty0/g;", "LT80/D;", "O", "Lty0/g;", "_event", "Luy0/g;", "P", "Luy0/g;", "n2", "()Luy0/g;", "eventFlow", "a", "isLoading", "style", "F1", "touchEnabled", "Landroidx/lifecycle/H;", "LHl0/a;", "Lcom/kakaopay/shared/error/exception/PayException;", "getLiveException", "()Landroidx/lifecycle/H;", "liveException", "LIl0/d;", "getLiveCoroutineState", "liveCoroutineState", "sameci_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C0771q extends i0 implements a {
    public final /* synthetic */ Pt0.b C;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public final N80.a sameCiRepository;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public final boolean startContacts;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public final boolean fromAccountSwitching;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    public final C<InterfaceC0941a> _anotherAccountNonMaskingUiState;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    public final Q<InterfaceC0941a> anotherAccountNonMaskingUiState;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    public final C<InterfaceC0997g> _deRegisterLoadingUiState;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    public final Q<InterfaceC0997g> deRegisterLoadingUiState;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    public final C<InterfaceC1012E> _sameCiRegistrationUiState;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    public final Q<InterfaceC1012E> sameCiRegistrationInfoUiState;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    public final C<InterfaceC0879d> _sameCiInitUiState;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    public final Q<InterfaceC0879d> sameCiInitUiState;

    /* JADX INFO: renamed from: O, reason: from kotlin metadata */
    public final g<InterfaceC1011D> _event;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    public final uy0.g<InterfaceC1011D> eventFlow;

    /* JADX INFO: renamed from: J80.q$a, reason: from Kotlin metadata */
    /* JADX INFO: compiled from: SameCiViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakaopay.account.sameci.SameCiViewModel$1", f = "SameCiViewModel.kt", l = {56, 57, 63, 67, 68, 78, 81}, m = "invokeSuspend")
    public static final class M extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;
        public /* synthetic */ Object D;

        public M(Continuation<? super M> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            M m = C0771q.this.new M(continuation);
            m.D = obj;
            return m;
        }

        /* JADX WARN: Code restructure failed: missing block: B:25:0x0074, code lost:
        
            if (r6.emit(r1, r5) != r0) goto L27;
         */
        /* JADX WARN: Code restructure failed: missing block: B:60:0x0137, code lost:
        
            if (r6.emit(r2, r5) == r0) goto L61;
         */
        /* JADX WARN: Removed duplicated region for block: B:41:0x00cb  */
        /* JADX WARN: Removed duplicated region for block: B:42:0x00cd  */
        /* JADX WARN: Removed duplicated region for block: B:45:0x00e5 A[Catch: all -> 0x0026, TryCatch #0 {all -> 0x0026, blocks: (B:9:0x0021, B:43:0x00d0, B:45:0x00e5, B:47:0x00f0, B:46:0x00eb, B:14:0x002d, B:39:0x00ba, B:15:0x0032, B:35:0x0094, B:30:0x007d, B:32:0x0085, B:36:0x00a9), top: B:65:0x0006 }] */
        /* JADX WARN: Removed duplicated region for block: B:46:0x00eb A[Catch: all -> 0x0026, TryCatch #0 {all -> 0x0026, blocks: (B:9:0x0021, B:43:0x00d0, B:45:0x00e5, B:47:0x00f0, B:46:0x00eb, B:14:0x002d, B:39:0x00ba, B:15:0x0032, B:35:0x0094, B:30:0x007d, B:32:0x0085, B:36:0x00a9), top: B:65:0x0006 }] */
        /* JADX WARN: Removed duplicated region for block: B:52:0x0109  */
        /* JADX WARN: Removed duplicated region for block: B:57:0x0124  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 338
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: ry0.C0771q.M.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: J80.q$b */
    /* JADX INFO: compiled from: SameCiViewModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakaopay.account.sameci.SameCiViewModel", f = "SameCiViewModel.kt", l = {160}, m = "deactivateDuplicatedAccount")
    public static final class b extends ContinuationImpl {
        public Object C;
        public /* synthetic */ Object D;
        public int F;

        public b(Continuation<? super b> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.D = obj;
            this.F |= Integer.MIN_VALUE;
            return C0771q.this.i2(this);
        }
    }

    /* JADX INFO: renamed from: J80.q$c, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: SameCiViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakaopay.account.sameci.SameCiViewModel$deleteDuplicatedAccountDeactivate$1", f = "SameCiViewModel.kt", l = {101, 102, 104}, m = "invokeSuspend")
    public static final class C0772c extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;
        public /* synthetic */ Object D;

        public C0772c(Continuation<? super C0772c> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C0772c c0772c = C0771q.this.new C0772c(continuation);
            c0772c.D = obj;
            return c0772c;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.kakaopay.shared.error.exception.PayDuplicatedAccountDeactivationFailedException */
        /* JADX WARN: Removed duplicated region for block: B:29:0x0073  */
        /* JADX WARN: Removed duplicated region for block: B:36:0x0091  */
        /* JADX WARN: Removed duplicated region for block: B:52:0x00bf  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) throws com.kakaopay.shared.error.exception.PayDuplicatedAccountDeactivationFailedException {
            /*
                r6 = this;
                java.lang.Object r0 = rx0.a.f()
                int r1 = r6.C
                r2 = 3
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L2e
                if (r1 == r4) goto L26
                if (r1 == r3) goto L20
                if (r1 != r2) goto L18
                java.lang.Object r0 = r6.D
                kotlin.ResultKt.b(r7)
                goto L88
            L18:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L20:
                kotlin.ResultKt.b(r7)     // Catch: java.lang.Throwable -> L24
                goto L5a
            L24:
                r7 = move-exception
                goto L61
            L26:
                java.lang.Object r1 = r6.D
                J80.q r1 = (ry0.C0771q) r1
                kotlin.ResultKt.b(r7)     // Catch: java.lang.Throwable -> L24
                goto L4a
            L2e:
                kotlin.ResultKt.b(r7)
                java.lang.Object r7 = r6.D
                ry0.M r7 = (ry0.M) r7
                J80.q r1 = ry0.C0771q.this
                kotlin.Result$Companion r7 = kotlin.Result.D     // Catch: java.lang.Throwable -> L24
                uy0.C r7 = ry0.C0771q.e2(r1)     // Catch: java.lang.Throwable -> L24
                S80.g$a r5 = ry0.InterfaceC0997g.a.a     // Catch: java.lang.Throwable -> L24
                r6.D = r1     // Catch: java.lang.Throwable -> L24
                r6.C = r4     // Catch: java.lang.Throwable -> L24
                java.lang.Object r7 = r7.emit(r5, r6)     // Catch: java.lang.Throwable -> L24
                if (r7 != r0) goto L4a
                goto L86
            L4a:
                N80.a r7 = ry0.C0771q.b2(r1)     // Catch: java.lang.Throwable -> L24
                r1 = 0
                r6.D = r1     // Catch: java.lang.Throwable -> L24
                r6.C = r3     // Catch: java.lang.Throwable -> L24
                java.lang.Object r7 = r7.d(r6)     // Catch: java.lang.Throwable -> L24
                if (r7 != r0) goto L5a
                goto L86
            L5a:
                kotlin.Unit r7 = kotlin.Unit.a     // Catch: java.lang.Throwable -> L24
                java.lang.Object r7 = kotlin.Result.b(r7)     // Catch: java.lang.Throwable -> L24
                goto L6b
            L61:
                kotlin.Result$Companion r1 = kotlin.Result.D
                java.lang.Object r7 = kotlin.ResultKt.a(r7)
                java.lang.Object r7 = kotlin.Result.b(r7)
            L6b:
                J80.q r1 = ry0.C0771q.this
                boolean r3 = kotlin.Result.h(r7)
                if (r3 == 0) goto L89
                r3 = r7
                kotlin.Unit r3 = (kotlin.Unit) r3
                uy0.C r1 = ry0.C0771q.e2(r1)
                S80.g$b r3 = ry0.InterfaceC0997g.b.a
                r6.D = r7
                r6.C = r2
                java.lang.Object r1 = r1.emit(r3, r6)
                if (r1 != r0) goto L87
            L86:
                return r0
            L87:
                r0 = r7
            L88:
                r7 = r0
            L89:
                J80.q r6 = ry0.C0771q.this
                java.lang.Throwable r7 = kotlin.Result.e(r7)
                if (r7 == 0) goto Lbf
                boolean r0 = r7 instanceof com.kakaopay.shared.error.exception.PayDuplicatedAccountDeactivationFailedException
                if (r0 == 0) goto Lbe
                boolean r6 = r6.getFromAccountSwitching()
                if (r6 == 0) goto La1
                Y80.m r6 = new Y80.m
                r6.<init>()
                goto La6
            La1:
                Z80.j r6 = new Z80.j
                r6.<init>()
            La6:
                r0 = r7
                com.kakaopay.shared.error.exception.PayDuplicatedAccountDeactivationFailedException r0 = (com.kakaopay.shared.error.exception.PayDuplicatedAccountDeactivationFailedException) r0
                java.lang.String r1 = r0.getMessage()
                java.lang.String r2 = ""
                if (r1 != 0) goto Lb2
                r1 = r2
            Lb2:
                java.lang.String r0 = r0.i()
                if (r0 != 0) goto Lb9
                goto Lba
            Lb9:
                r2 = r0
            Lba:
                r6.j(r1, r2)
                throw r7
            Lbe:
                throw r7
            Lbf:
                kotlin.Unit r6 = kotlin.Unit.a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: ry0.C0771q.C0772c.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: J80.q$d, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: SameCiViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakaopay.account.sameci.SameCiViewModel$getDuplicatedAccountSecureMe$1", f = "SameCiViewModel.kt", l = {129, 131, 133}, m = "invokeSuspend")
    public static final class C0773d extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ boolean E;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0773d(boolean z, Continuation<? super C0773d> continuation) {
            super(2, continuation);
            this.E = z;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C0771q.this.new C0773d(this.E, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:18:0x004b, code lost:
        
            if (r1.emit(r2, r5) == r0) goto L22;
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x005d, code lost:
        
            if (r1.emit(r3, r5) == r0) goto L22;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = rx0.a.f()
                int r1 = r5.C
                r2 = 3
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L22
                if (r1 == r4) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                goto L1a
            L12:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L1a:
                kotlin.ResultKt.b(r6)
                goto L60
            L1e:
                kotlin.ResultKt.b(r6)
                goto L34
            L22:
                kotlin.ResultKt.b(r6)
                J80.q r6 = ry0.C0771q.this
                N80.a r6 = ry0.C0771q.b2(r6)
                r5.C = r4
                java.lang.Object r6 = r6.h(r5)
                if (r6 != r0) goto L34
                goto L5f
            L34:
                boolean r1 = r5.E
                J80.q r4 = ry0.C0771q.this
                com.kakaopay.account.sameci.domain.entity.SameCiAccountMeEntity r6 = (com.kakaopay.account.sameci.domain.entity.SameCiAccountMeEntity) r6
                if (r1 == 0) goto L4e
                uy0.C r1 = ry0.C0771q.h2(r4)
                T80.E$d r2 = new T80.E$d
                r2.<init>(r6)
                r5.C = r3
                java.lang.Object r5 = r1.emit(r2, r5)
                if (r5 != r0) goto L60
                goto L5f
            L4e:
                uy0.C r1 = ry0.C0771q.d2(r4)
                Q80.a$b r3 = new Q80.a$b
                r3.<init>(r6)
                r5.C = r2
                java.lang.Object r5 = r1.emit(r3, r5)
                if (r5 != r0) goto L60
            L5f:
                return r0
            L60:
                kotlin.Unit r5 = kotlin.Unit.a
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: ry0.C0771q.C0773d.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: J80.q$e, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: SameCiViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakaopay.account.sameci.SameCiViewModel$onContinueClicked$1", f = "SameCiViewModel.kt", l = {139, 143, 144}, m = "invokeSuspend")
    @SourceDebugExtension
    public static final class C0774e extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public Object C;
        public Object D;
        public int E;

        public C0774e(Continuation<? super C0774e> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C0771q.this.new C0774e(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:26:0x0083, code lost:
        
            if (r1.i2(r7) != r0) goto L28;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = rx0.a.f()
                int r1 = r7.E
                r2 = 3
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L2c
                if (r1 == r4) goto L28
                if (r1 == r3) goto L1e
                if (r1 != r2) goto L16
                kotlin.ResultKt.b(r8)
                goto L86
            L16:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L1e:
                java.lang.Object r1 = r7.D
                J80.q r1 = (ry0.C0771q) r1
                java.lang.Object r3 = r7.C
                kotlin.ResultKt.b(r8)
                goto L78
            L28:
                kotlin.ResultKt.b(r8)
                goto L3e
            L2c:
                kotlin.ResultKt.b(r8)
                J80.q r8 = ry0.C0771q.this
                N80.a r8 = ry0.C0771q.b2(r8)
                r7.E = r4
                java.lang.Object r8 = r8.a(r7)
                if (r8 != r0) goto L3e
                goto L85
            L3e:
                J80.q r1 = ry0.C0771q.this
                r5 = r8
                O80.c r5 = (O80.SameCiSignupLimitEntity) r5
                boolean r6 = r5.getResult()
                if (r6 == 0) goto L64
                uy0.C r6 = ry0.C0771q.h2(r1)
            L4d:
                java.lang.Object r7 = r6.getValue()
                r8 = r7
                T80.E r8 = (ry0.InterfaceC1012E) r8
                T80.E$c r8 = new T80.E$c
                java.lang.String r0 = r5.getMessage()
                r8.<init>(r4, r0)
                boolean r7 = r6.compareAndSet(r7, r8)
                if (r7 == 0) goto L4d
                goto L86
            L64:
                ty0.g r4 = ry0.C0771q.f2(r1)
                T80.D$a r5 = ry0.InterfaceC1011D.a.a
                r7.C = r8
                r7.D = r1
                r7.E = r3
                java.lang.Object r3 = r4.w(r5, r7)
                if (r3 != r0) goto L77
                goto L85
            L77:
                r3 = r8
            L78:
                r7.C = r3
                r8 = 0
                r7.D = r8
                r7.E = r2
                java.lang.Object r7 = ry0.C0771q.a2(r1, r7)
                if (r7 != r0) goto L86
            L85:
                return r0
            L86:
                kotlin.Unit r7 = kotlin.Unit.a
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: ry0.C0771q.C0774e.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: J80.q$f, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: SameCiViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakaopay.account.sameci.SameCiViewModel$onSignupLimitGuideConfirmClicked$1", f = "SameCiViewModel.kt", l = {155}, m = "invokeSuspend")
    public static final class C0775f extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;

        public C0775f(Continuation<? super C0775f> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C0771q.this.new C0775f(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = rx0.a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                C0771q.this.s2();
                C0771q c0771q = C0771q.this;
                this.C = 1;
                if (c0771q.i2(this) == objF) {
                    return objF;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
            }
            return Unit.a;
        }

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: J80.q$g, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: SameCiViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakaopay.account.sameci.SameCiViewModel$postAccountAuthRequest$1", f = "SameCiViewModel.kt", l = {96}, m = "invokeSuspend")
    public static final class C0776g extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public Object C;
        public int D;
        public final /* synthetic */ Function1<SameCiAccountAuthRequestEntity, Unit> E;
        public final /* synthetic */ C0771q F;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C0776g(Function1<? super SameCiAccountAuthRequestEntity, Unit> function1, C0771q c0771q, Continuation<? super C0776g> continuation) {
            super(2, continuation);
            this.E = function1;
            this.F = c0771q;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C0776g(this.E, this.F, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Function1<SameCiAccountAuthRequestEntity, Unit> function1;
            Object objF = rx0.a.f();
            int i = this.D;
            if (i == 0) {
                ResultKt.b(obj);
                Function1<SameCiAccountAuthRequestEntity, Unit> function12 = this.E;
                N80.a aVar = this.F.sameCiRepository;
                this.C = function12;
                this.D = 1;
                Object objG = aVar.g(this);
                if (objG == objF) {
                    return objF;
                }
                obj = objG;
                function1 = function12;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                function1 = (Function1) this.C;
                ResultKt.b(obj);
            }
            function1.invoke(obj);
            return Unit.a;
        }

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: J80.q$h, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: SameCiViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakaopay.account.sameci.SameCiViewModel$postDuplicatedAccountAuthConfirm$1", f = "SameCiViewModel.kt", l = {123}, m = "invokeSuspend")
    public static final class C0777h extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ String E;
        public final /* synthetic */ Function0<Unit> F;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0777h(String str, Function0<Unit> function0, Continuation<? super C0777h> continuation) {
            super(2, continuation);
            this.E = str;
            this.F = function0;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C0771q.this.new C0777h(this.E, this.F, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = rx0.a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                N80.a aVar = C0771q.this.sameCiRepository;
                String str = this.E;
                this.C = 1;
                if (aVar.c(str, this) == objF) {
                    return objF;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
            }
            Unit unit = Unit.a;
            this.F.invoke();
            return Unit.a;
        }

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: J80.q$i, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: SameCiViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakaopay.account.sameci.SameCiViewModel$setAnotherAccountNonMaskingUiState$1", f = "SameCiViewModel.kt", l = {90}, m = "invokeSuspend")
    public static final class C0778i extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ SameCiAccountMeEntity E;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0778i(SameCiAccountMeEntity sameCiAccountMeEntity, Continuation<? super C0778i> continuation) {
            super(2, continuation);
            this.E = sameCiAccountMeEntity;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C0771q.this.new C0778i(this.E, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = rx0.a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                C c = C0771q.this._anotherAccountNonMaskingUiState;
                InterfaceC0941a.Success success = new InterfaceC0941a.Success(this.E);
                this.C = 1;
                if (c.emit(success, this) == objF) {
                    return objF;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
            }
            return Unit.a;
        }

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    public C0771q(N80.a aVar, boolean z, boolean z2) {
        Intrinsics.j(aVar, "sameCiRepository");
        this.C = new Pt0.b();
        this.sameCiRepository = aVar;
        this.startContacts = z;
        this.fromAccountSwitching = z2;
        C<InterfaceC0941a> cA = T.a(InterfaceC0941a.C0122a.a);
        this._anotherAccountNonMaskingUiState = cA;
        this.anotherAccountNonMaskingUiState = cA;
        C<InterfaceC0997g> cA2 = T.a(InterfaceC0997g.a.a);
        this._deRegisterLoadingUiState = cA2;
        this.deRegisterLoadingUiState = cA2;
        C<InterfaceC1012E> cA3 = T.a(InterfaceC1012E.b.a);
        this._sameCiRegistrationUiState = cA3;
        this.sameCiRegistrationInfoUiState = cA3;
        C<InterfaceC0879d> cA4 = T.a(InterfaceC0879d.a.a);
        this._sameCiInitUiState = cA4;
        this.sameCiInitUiState = cA4;
        g<InterfaceC1011D> gVarB = j.b(-2, (ty0.a) null, (Function1) null, 6, (Object) null);
        this._event = gVarB;
        this.eventFlow = i.i0(gVarB);
        a.a.a(this, j0.a(this), (CoroutineContext) null, (O) null, new M(null), 3, (Object) null);
    }

    public Q<Boolean> F1() {
        return this.C.F1();
    }

    public Q<f> H() {
        return this.C.H();
    }

    public A0 J2(ry0.M m, f fVar, Function2<? super ry0.M, ? super Continuation<? super Unit>, ? extends Object> function2) {
        Intrinsics.j(m, "<this>");
        Intrinsics.j(fVar, "loadingStyle");
        Intrinsics.j(function2, "block");
        return this.C.J2(m, fVar, function2);
    }

    public uy0.g<Boolean> a() {
        return this.C.a();
    }

    public H<Hl0.a<d>> getLiveCoroutineState() {
        return this.C.getLiveCoroutineState();
    }

    public H<Hl0.a<PayException>> getLiveException() {
        return this.C.getLiveException();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object i2(kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof ry0.C0771q.b
            if (r0 == 0) goto L13
            r0 = r7
            J80.q$b r0 = (ry0.C0771q.b) r0
            int r1 = r0.F
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.F = r1
            goto L18
        L13:
            J80.q$b r0 = new J80.q$b
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.D
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.F
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r6 = r0.C
            J80.q r6 = (ry0.C0771q) r6
            kotlin.ResultKt.b(r7)
            goto L5a
        L2d:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L35:
            kotlin.ResultKt.b(r7)
            uy0.C<T80.E> r7 = r6._sameCiRegistrationUiState
        L3a:
            java.lang.Object r2 = r7.getValue()
            r4 = r2
            T80.E r4 = (ry0.InterfaceC1012E) r4
            T80.E$a r4 = new T80.E$a
            r5 = 0
            r4.<init>(r5)
            boolean r2 = r7.compareAndSet(r2, r4)
            if (r2 == 0) goto L3a
            N80.a r7 = r6.sameCiRepository
            r0.C = r6
            r0.F = r3
            java.lang.Object r7 = r7.b(r0)
            if (r7 != r1) goto L5a
            return r1
        L5a:
            r2 = r7
            O80.a r2 = (O80.SameCiAccountAuthRequestEntity) r2
            uy0.C<T80.E> r4 = r6._sameCiRegistrationUiState
        L5f:
            java.lang.Object r6 = r4.getValue()
            r7 = r6
            T80.E r7 = (ry0.InterfaceC1012E) r7
            T80.E$a r7 = new T80.E$a
            r7.<init>(r2)
            boolean r6 = r4.compareAndSet(r6, r7)
            if (r6 == 0) goto L5f
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: ry0.C0771q.i2(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final A0 j2() {
        return a.a.a(this, j0.a(this), (CoroutineContext) null, (O) null, new C0772c(null), 3, (Object) null);
    }

    public final Q<InterfaceC0941a> k2() {
        return this.anotherAccountNonMaskingUiState;
    }

    public final Q<InterfaceC0997g> l2() {
        return this.deRegisterLoadingUiState;
    }

    public final A0 m2(boolean type) {
        return a.a.a(this, j0.a(this), (f) null, new C0773d(type, null), 1, (Object) null);
    }

    public final uy0.g<InterfaceC1011D> n2() {
        return this.eventFlow;
    }

    /* JADX INFO: renamed from: o2, reason: from getter */
    public final boolean getFromAccountSwitching() {
        return this.fromAccountSwitching;
    }

    public final Q<InterfaceC0879d> p2() {
        return this.sameCiInitUiState;
    }

    public A0 payLaunch(ry0.M m, CoroutineContext coroutineContext, O o, Function2<? super ry0.M, ? super Continuation<? super Unit>, ? extends Object> function2) {
        Intrinsics.j(m, "<this>");
        Intrinsics.j(coroutineContext, "context");
        Intrinsics.j(o, "start");
        Intrinsics.j(function2, "block");
        return this.C.payLaunch(m, coroutineContext, o, function2);
    }

    public A0 payLaunchWithJobName(ry0.M m, String str, CoroutineContext coroutineContext, O o, Function2<? super ry0.M, ? super Continuation<? super Unit>, ? extends Object> function2) {
        Intrinsics.j(m, "<this>");
        Intrinsics.j(str, "jobName");
        Intrinsics.j(coroutineContext, "context");
        Intrinsics.j(o, "start");
        Intrinsics.j(function2, "block");
        return this.C.payLaunchWithJobName(m, str, coroutineContext, o, function2);
    }

    public final Q<InterfaceC1012E> q2() {
        return this.sameCiRegistrationInfoUiState;
    }

    public final A0 r2() {
        return a.a.a(this, j0.a(this), (CoroutineContext) null, (O) null, new C0774e(null), 3, (Object) null);
    }

    public final void s2() {
        Object value;
        C<InterfaceC1012E> c = this._sameCiRegistrationUiState;
        do {
            value = c.getValue();
        } while (!c.compareAndSet(value, new InterfaceC1012E.SignupLimitGuide(false, null, 2, null)));
    }

    public final A0 t2() {
        return a.a.a(this, j0.a(this), (CoroutineContext) null, (O) null, new C0775f(null), 3, (Object) null);
    }

    public void u0(e loadingRequest) {
        Intrinsics.j(loadingRequest, "loadingRequest");
        this.C.u0(loadingRequest);
    }

    public final A0 u2(Function1<? super SameCiAccountAuthRequestEntity, Unit> result) {
        Intrinsics.j(result, "result");
        return a.a.a(this, j0.a(this), (CoroutineContext) null, (O) null, new C0776g(result, this, null), 3, (Object) null);
    }

    public final A0 v2(String authTransactionId, Function0<Unit> result) {
        Intrinsics.j(authTransactionId, "authTransactionId");
        Intrinsics.j(result, "result");
        return a.a.a(this, j0.a(this), (CoroutineContext) null, (O) null, new C0777h(authTransactionId, result, null), 3, (Object) null);
    }

    public final A0 w2(SameCiAccountMeEntity sameCiAccountMeEntity) {
        Intrinsics.j(sameCiAccountMeEntity, "sameCiAccountMeEntity");
        return a.a.a(this, j0.a(this), (f) null, new C0778i(sameCiAccountMeEntity, null), 1, (Object) null);
    }
}
