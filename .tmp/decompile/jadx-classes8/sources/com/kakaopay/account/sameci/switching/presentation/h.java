package com.kakaopay.account.sameci.switching.presentation;

import Il0.a;
import O80.SameCiAccountCheckEntity;
import W80.PayAccountSwitchingCheckConditionEntity;
import androidx.lifecycle.H;
import androidx.lifecycle.X;
import androidx.lifecycle.i0;
import androidx.lifecycle.j0;
import com.kakaopay.account.sameci.switching.presentation.d;
import com.kakaopay.account.sameci.switching.presentation.f;
import com.kakaopay.shared.error.exception.PayException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ry0.A0;
import ry0.ExistAccountUiState;
import ry0.M;
import ry0.O;
import ry0.SwitchingLoadingUiState;
import ty0.j;
import uy0.C;
import uy0.Q;
import uy0.T;

/* JADX INFO: compiled from: PayAccountSwitchingViewModel.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000Ä\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u0000 y2\u00020\u00012\u00020\u0002:\u0001kB\u0019\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0082@¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0010J\r\u0010\u0012\u001a\u00020\u000e¢\u0006\u0004\b\u0012\u0010\u0010J\r\u0010\u0013\u001a\u00020\u000e¢\u0006\u0004\b\u0013\u0010\u0010J\u0015\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0018\u0010\u0017J\r\u0010\u0019\u001a\u00020\u000e¢\u0006\u0004\b\u0019\u0010\u0010JE\u0010\"\u001a\u00020\u000e*\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001b2'\u0010!\u001a#\b\u0001\u0012\u0004\u0012\u00020\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u001e\u0012\u0006\u0012\u0004\u0018\u00010\u001f0\u001d¢\u0006\u0002\b H\u0096\u0001¢\u0006\u0004\b\"\u0010#J\u0018\u0010&\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020$H\u0096\u0001¢\u0006\u0004\b&\u0010'JM\u0010,\u001a\u00020\u000e*\u00020\u001a2\u0006\u0010)\u001a\u00020(2\u0006\u0010+\u001a\u00020*2'\u0010!\u001a#\b\u0001\u0012\u0004\u0012\u00020\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u001e\u0012\u0006\u0012\u0004\u0018\u00010\u001f0\u001d¢\u0006\u0002\b H\u0096\u0001¢\u0006\u0004\b,\u0010-JU\u0010/\u001a\u00020\u000e*\u00020\u001a2\u0006\u0010.\u001a\u00020\u00142\u0006\u0010)\u001a\u00020(2\u0006\u0010+\u001a\u00020*2'\u0010!\u001a#\b\u0001\u0012\u0004\u0012\u00020\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u001e\u0012\u0006\u0012\u0004\u0018\u00010\u001f0\u001d¢\u0006\u0002\b H\u0096\u0001¢\u0006\u0004\b/\u00100R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0017\u00109\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R\u001a\u0010>\u001a\b\u0012\u0004\u0012\u00020;0:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u001d\u0010D\u001a\b\u0012\u0004\u0012\u00020;0?8\u0006¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010CR\u001a\u0010I\u001a\b\u0012\u0004\u0012\u00020F0E8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010HR\u001d\u0010O\u001a\b\u0012\u0004\u0012\u00020F0J8\u0006¢\u0006\f\n\u0004\bK\u0010L\u001a\u0004\bM\u0010NR\u001a\u0010R\u001a\b\u0012\u0004\u0012\u00020P0E8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010HR\u001d\u0010U\u001a\b\u0012\u0004\u0012\u00020P0J8\u0006¢\u0006\f\n\u0004\bS\u0010L\u001a\u0004\bT\u0010NR\u001a\u0010W\u001a\b\u0012\u0004\u0012\u00020\t0E8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010HR\u001d\u0010Z\u001a\b\u0012\u0004\u0012\u00020\t0J8\u0006¢\u0006\f\n\u0004\bX\u0010L\u001a\u0004\bY\u0010NR\u001a\u0010]\u001a\b\u0012\u0004\u0012\u00020[0E8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\\\u0010HR\u001d\u0010`\u001a\b\u0012\u0004\u0012\u00020[0J8\u0006¢\u0006\f\n\u0004\b^\u0010L\u001a\u0004\b_\u0010NR$\u0010g\u001a\u00020a2\u0006\u0010b\u001a\u00020a8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bc\u0010d\u001a\u0004\be\u0010fR\u0016\u0010j\u001a\u0004\u0018\u00010a8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bh\u0010iR\u001a\u0010l\u001a\b\u0012\u0004\u0012\u00020a0?8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\bk\u0010CR\u001a\u0010m\u001a\b\u0012\u0004\u0012\u00020\u001b0J8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b@\u0010NR\u001a\u0010o\u001a\b\u0012\u0004\u0012\u00020a0J8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\bn\u0010NR \u0010u\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020r0q0p8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\bs\u0010tR \u0010x\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020v0q0p8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\bw\u0010t¨\u0006z"}, d2 = {"Lcom/kakaopay/account/sameci/switching/presentation/h;", "Landroidx/lifecycle/i0;", "LPt0/a;", "Landroidx/lifecycle/X;", "savedStateHandle", "LW80/h;", "repository", "<init>", "(Landroidx/lifecycle/X;LW80/h;)V", "LX80/F1;", "state", "", "w2", "(LX80/F1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lry0/A0;", "s2", "()Lry0/A0;", "v2", "u2", "t2", "", "authTransactionId", "q2", "(Ljava/lang/String;)Lry0/A0;", "p2", "r2", "Lry0/M;", "LQt0/f;", "loadingStyle", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "block", "J2", "(Lry0/M;LQt0/f;Lkotlin/jvm/functions/Function2;)Lry0/A0;", "LQt0/e;", "loadingRequest", "u0", "(LQt0/e;)V", "Lkotlin/coroutines/CoroutineContext;", "context", "Lry0/O;", "start", "payLaunch", "(Lry0/M;Lkotlin/coroutines/CoroutineContext;Lry0/O;Lkotlin/jvm/functions/Function2;)Lry0/A0;", "jobName", "payLaunchWithJobName", "(Lry0/M;Ljava/lang/String;Lkotlin/coroutines/CoroutineContext;Lry0/O;Lkotlin/jvm/functions/Function2;)Lry0/A0;", "D", "Landroidx/lifecycle/X;", "E", "LW80/h;", "F", "Ljava/lang/String;", "n2", "()Ljava/lang/String;", "tokenTransactionId", "Lty0/g;", "Lcom/kakaopay/account/sameci/switching/presentation/d;", "G", "Lty0/g;", "_event", "Luy0/g;", "H", "Luy0/g;", "b", "()Luy0/g;", "event", "Luy0/C;", "Lcom/kakaopay/account/sameci/switching/presentation/f;", "I", "Luy0/C;", "_uiState", "Luy0/Q;", "J", "Luy0/Q;", "getUiState", "()Luy0/Q;", "uiState", "LX80/i;", "K", "_existAccount", "L", "j2", "existAccount", "M", "_switchingLoading", "N", "m2", "switchingLoading", "Lcom/kakaopay/account/sameci/switching/presentation/i;", "O", "_unavailableServices", "P", "o2", "unavailableServices", "", "value", "Q", "Z", "k2", "()Z", "pendingPopStack", "l2", "()Ljava/lang/Boolean;", "quickSwitching", "a", "isLoading", "style", "F1", "touchEnabled", "Landroidx/lifecycle/H;", "LHl0/a;", "Lcom/kakaopay/shared/error/exception/PayException;", "getLiveException", "()Landroidx/lifecycle/H;", "liveException", "LIl0/d;", "getLiveCoroutineState", "liveCoroutineState", "R", "sameci_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class h extends i0 implements Pt0.a {
    public static final int S = 8;
    public final /* synthetic */ Pt0.b C;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public final X savedStateHandle;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public final W80.h repository;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public final String tokenTransactionId;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    public final ty0.g<com.kakaopay.account.sameci.switching.presentation.d> _event;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    public final uy0.g<com.kakaopay.account.sameci.switching.presentation.d> event;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    public final C<com.kakaopay.account.sameci.switching.presentation.f> _uiState;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    public final Q<com.kakaopay.account.sameci.switching.presentation.f> uiState;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    public final C<ExistAccountUiState> _existAccount;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    public final Q<ExistAccountUiState> existAccount;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    public final C<SwitchingLoadingUiState> _switchingLoading;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    public final Q<SwitchingLoadingUiState> switchingLoading;

    /* JADX INFO: renamed from: O, reason: from kotlin metadata */
    public final C<UnavailableConditionUiState> _unavailableServices;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    public final Q<UnavailableConditionUiState> unavailableServices;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    public boolean pendingPopStack;

    /* JADX INFO: compiled from: PayAccountSwitchingViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakaopay.account.sameci.switching.presentation.PayAccountSwitchingViewModel$onAuthForLoginCurrentAccount$1", f = "PayAccountSwitchingViewModel.kt", l = {188, 189, 206}, m = "invokeSuspend")
    public static final class b extends SuspendLambda implements Function2<M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ String E;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, Continuation<? super b> continuation) {
            super(2, continuation);
            this.E = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return h.this.new b(this.E, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:30:0x0075, code lost:
        
            if (r7.w2(r1, r6) != r0) goto L32;
         */
        /* JADX WARN: Removed duplicated region for block: B:20:0x0052  */
        /* JADX WARN: Removed duplicated region for block: B:21:0x0057  */
        /* JADX WARN: Removed duplicated region for block: B:24:0x005e  */
        /* JADX WARN: Removed duplicated region for block: B:25:0x0061  */
        /* JADX WARN: Removed duplicated region for block: B:27:0x0065  */
        /* JADX WARN: Removed duplicated region for block: B:28:0x0068  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = rx0.a.f()
                int r1 = r6.C
                r2 = 3
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L25
                if (r1 == r4) goto L21
                if (r1 == r3) goto L1d
                if (r1 != r2) goto L15
                kotlin.ResultKt.b(r7)
                goto L78
            L15:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L1d:
                kotlin.ResultKt.b(r7)
                goto L4a
            L21:
                kotlin.ResultKt.b(r7)
                goto L39
            L25:
                kotlin.ResultKt.b(r7)
                com.kakaopay.account.sameci.switching.presentation.h r7 = com.kakaopay.account.sameci.switching.presentation.h.this
                W80.h r7 = com.kakaopay.account.sameci.switching.presentation.h.b2(r7)
                java.lang.String r1 = r6.E
                r6.C = r4
                java.lang.Object r7 = r7.i(r1, r6)
                if (r7 != r0) goto L39
                goto L77
            L39:
                com.kakaopay.account.sameci.switching.presentation.h r7 = com.kakaopay.account.sameci.switching.presentation.h.this
                ty0.g r7 = com.kakaopay.account.sameci.switching.presentation.h.d2(r7)
                com.kakaopay.account.sameci.switching.presentation.d$b r1 = com.kakaopay.account.sameci.switching.presentation.d.b.a
                r6.C = r3
                java.lang.Object r7 = r7.w(r1, r6)
                if (r7 != r0) goto L4a
                goto L77
            L4a:
                com.kakaopay.account.sameci.switching.presentation.h r7 = com.kakaopay.account.sameci.switching.presentation.h.this
                java.lang.Boolean r7 = com.kakaopay.account.sameci.switching.presentation.h.a2(r7)
                if (r7 == 0) goto L57
                boolean r7 = r7.booleanValue()
                goto L58
            L57:
                r7 = 0
            L58:
                X80.F1 r1 = new X80.F1
                int r3 = ry0.C0761g.E
                if (r7 == 0) goto L61
                int r5 = ry0.C0761g.D
                goto L63
            L61:
                int r5 = ry0.C0761g.A
            L63:
                if (r7 == 0) goto L68
                int r7 = ry0.C0761g.C
                goto L6a
            L68:
                int r7 = ry0.C0761g.z
            L6a:
                r1.<init>(r4, r3, r5, r7)
                com.kakaopay.account.sameci.switching.presentation.h r7 = com.kakaopay.account.sameci.switching.presentation.h.this
                r6.C = r2
                java.lang.Object r6 = com.kakaopay.account.sameci.switching.presentation.h.i2(r7, r1, r6)
                if (r6 != r0) goto L78
            L77:
                return r0
            L78:
                kotlin.Unit r6 = kotlin.Unit.a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.kakaopay.account.sameci.switching.presentation.h.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: compiled from: PayAccountSwitchingViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakaopay.account.sameci.switching.presentation.PayAccountSwitchingViewModel$onAuthForLoginExistAccount$1", f = "PayAccountSwitchingViewModel.kt", l = {163, 164, 184}, m = "invokeSuspend")
    public static final class c extends SuspendLambda implements Function2<M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ String E;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str, Continuation<? super c> continuation) {
            super(2, continuation);
            this.E = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return h.this.new c(this.E, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:32:0x008f, code lost:
        
            if (r12.w(r1, r11) != r0) goto L34;
         */
        /* JADX WARN: Removed duplicated region for block: B:21:0x0057  */
        /* JADX WARN: Removed duplicated region for block: B:24:0x006b  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x006f  */
        /* JADX WARN: Removed duplicated region for block: B:28:0x0074  */
        /* JADX WARN: Removed duplicated region for block: B:30:0x0078  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                r11 = this;
                java.lang.Object r0 = rx0.a.f()
                int r1 = r11.C
                r2 = 3
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L26
                if (r1 == r4) goto L22
                if (r1 == r3) goto L1e
                if (r1 != r2) goto L16
                kotlin.ResultKt.b(r12)
                goto L92
            L16:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r12)
                throw r11
            L1e:
                kotlin.ResultKt.b(r12)
                goto L49
            L22:
                kotlin.ResultKt.b(r12)
                goto L3a
            L26:
                kotlin.ResultKt.b(r12)
                com.kakaopay.account.sameci.switching.presentation.h r12 = com.kakaopay.account.sameci.switching.presentation.h.this
                W80.h r12 = com.kakaopay.account.sameci.switching.presentation.h.b2(r12)
                java.lang.String r1 = r11.E
                r11.C = r4
                java.lang.Object r12 = r12.h(r1, r11)
                if (r12 != r0) goto L3a
                goto L91
            L3a:
                com.kakaopay.account.sameci.switching.presentation.h r12 = com.kakaopay.account.sameci.switching.presentation.h.this
                W80.h r12 = com.kakaopay.account.sameci.switching.presentation.h.b2(r12)
                r11.C = r3
                java.lang.Object r12 = r12.g(r11)
                if (r12 != r0) goto L49
                goto L91
            L49:
                W80.f r12 = (W80.PayAccountSwitchingExistAccountEntity) r12
                El0.d r1 = El0.d.a
                El0.f r1 = r1.f()
                El0.f r3 = El0.f.TALK
                if (r1 != r3) goto L57
            L55:
                r10 = r4
                goto L59
            L57:
                r4 = 0
                goto L55
            L59:
                com.kakaopay.account.sameci.switching.presentation.h r1 = com.kakaopay.account.sameci.switching.presentation.h.this
                uy0.C r1 = com.kakaopay.account.sameci.switching.presentation.h.e2(r1)
                X80.i r5 = new X80.i
                java.lang.String r6 = r12.getDisplayId()
                java.lang.String r7 = r12.getLastAccessAt()
                if (r10 == 0) goto L6f
                int r12 = ry0.C0761g.o
            L6d:
                r8 = r12
                goto L72
            L6f:
                int r12 = ry0.C0761g.n
                goto L6d
            L72:
                if (r10 == 0) goto L78
                int r12 = ry0.C0761g.K0
            L76:
                r9 = r12
                goto L7b
            L78:
                int r12 = ry0.C0761g.F
                goto L76
            L7b:
                r5.<init>(r6, r7, r8, r9, r10)
                r1.setValue(r5)
                com.kakaopay.account.sameci.switching.presentation.h r12 = com.kakaopay.account.sameci.switching.presentation.h.this
                ty0.g r12 = com.kakaopay.account.sameci.switching.presentation.h.d2(r12)
                com.kakaopay.account.sameci.switching.presentation.d$a r1 = com.kakaopay.account.sameci.switching.presentation.d.a.a
                r11.C = r2
                java.lang.Object r11 = r12.w(r1, r11)
                if (r11 != r0) goto L92
            L91:
                return r0
            L92:
                kotlin.Unit r11 = kotlin.Unit.a
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: com.kakaopay.account.sameci.switching.presentation.h.c.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: compiled from: PayAccountSwitchingViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakaopay.account.sameci.switching.presentation.PayAccountSwitchingViewModel$popStack$1", f = "PayAccountSwitchingViewModel.kt", l = {233}, m = "invokeSuspend")
    public static final class d extends SuspendLambda implements Function2<M, Continuation<? super Unit>, Object> {
        public int C;

        public d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return h.this.new d(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = rx0.a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                ty0.g gVar = h.this._event;
                d.e eVar = d.e.a;
                this.C = 1;
                if (gVar.w(eVar, this) == objF) {
                    return objF;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
            }
            h.this.pendingPopStack = false;
            return Unit.a;
        }

        public final Object invoke(M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: compiled from: PayAccountSwitchingViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakaopay.account.sameci.switching.presentation.PayAccountSwitchingViewModel$start$1", f = "PayAccountSwitchingViewModel.kt", l = {62, 79}, m = "invokeSuspend")
    public static final class e extends SuspendLambda implements Function2<M, Continuation<? super Unit>, Object> {
        public int C;
        public /* synthetic */ Object D;

        public e(Continuation<? super e> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            e eVar = h.this.new e(continuation);
            eVar.D = obj;
            return eVar;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x0076, code lost:
        
            if (r7 == r1) goto L30;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) throws java.lang.Throwable {
            /*
                r6 = this;
                java.lang.Object r1 = rx0.a.f()
                int r0 = r6.C
                r2 = 2
                r3 = 1
                if (r0 == 0) goto L21
                if (r0 == r3) goto L1a
                if (r0 != r2) goto L12
                kotlin.ResultKt.b(r7)
                goto L79
            L12:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L1a:
                kotlin.ResultKt.b(r7)     // Catch: java.lang.Throwable -> L1e
                goto L39
            L1e:
                r0 = move-exception
                r7 = r0
                goto L48
            L21:
                kotlin.ResultKt.b(r7)
                java.lang.Object r7 = r6.D
                ry0.M r7 = (ry0.M) r7
                com.kakaopay.account.sameci.switching.presentation.h r7 = com.kakaopay.account.sameci.switching.presentation.h.this
                kotlin.Result$Companion r0 = kotlin.Result.D     // Catch: java.lang.Throwable -> L1e
                W80.h r7 = com.kakaopay.account.sameci.switching.presentation.h.b2(r7)     // Catch: java.lang.Throwable -> L1e
                r6.C = r3     // Catch: java.lang.Throwable -> L1e
                java.lang.Object r7 = r7.j(r6)     // Catch: java.lang.Throwable -> L1e
                if (r7 != r1) goto L39
                goto L78
            L39:
                W80.d r7 = (W80.PayAccountSwitchingAvailabilityEntity) r7     // Catch: java.lang.Throwable -> L1e
                boolean r7 = r7.getAvailability()     // Catch: java.lang.Throwable -> L1e
                java.lang.Boolean r7 = kotlin.coroutines.jvm.internal.Boxing.a(r7)     // Catch: java.lang.Throwable -> L1e
                java.lang.Object r7 = kotlin.Result.b(r7)     // Catch: java.lang.Throwable -> L1e
                goto L52
            L48:
                kotlin.Result$Companion r0 = kotlin.Result.D
                java.lang.Object r7 = kotlin.ResultKt.a(r7)
                java.lang.Object r7 = kotlin.Result.b(r7)
            L52:
                java.lang.Throwable r0 = kotlin.Result.e(r7)
                if (r0 != 0) goto L59
                goto L62
            L59:
                boolean r7 = r0 instanceof com.kakaopay.shared.error.exception.PayUnsupportedSwitchAccount
                if (r7 == 0) goto Lbd
                r7 = 0
                java.lang.Boolean r7 = kotlin.coroutines.jvm.internal.Boxing.a(r7)
            L62:
                java.lang.Boolean r7 = (java.lang.Boolean) r7
                boolean r7 = r7.booleanValue()
                if (r7 != r3) goto La7
                com.kakaopay.account.sameci.switching.presentation.h r7 = com.kakaopay.account.sameci.switching.presentation.h.this
                W80.h r7 = com.kakaopay.account.sameci.switching.presentation.h.b2(r7)
                r6.C = r2
                java.lang.Object r7 = r7.f(r6)
                if (r7 != r1) goto L79
            L78:
                return r1
            L79:
                W80.a r7 = (W80.AccountSwitchingDisplayIdEntity) r7
                com.kakaopay.account.sameci.switching.presentation.h r6 = com.kakaopay.account.sameci.switching.presentation.h.this
                uy0.C r6 = com.kakaopay.account.sameci.switching.presentation.h.f2(r6)
                java.lang.String r1 = r7.getFromAccountId()
                java.lang.String r3 = r7.getToAccountId()
                java.lang.String r0 = r7.getFromAccountProfileUrl()
                java.lang.String r2 = ""
                if (r0 != 0) goto L92
                r0 = r2
            L92:
                java.lang.String r4 = r7.getToAccountProfileUrl()
                if (r4 != 0) goto L99
                r4 = r2
            L99:
                boolean r5 = r7.getIsKakaoForceDeactivated()
                r2 = r0
                com.kakaopay.account.sameci.switching.presentation.f$a r0 = new com.kakaopay.account.sameci.switching.presentation.f$a
                r0.<init>(r1, r2, r3, r4, r5)
                r6.setValue(r0)
                goto Lb4
            La7:
                if (r7 != 0) goto Lb7
                com.kakaopay.account.sameci.switching.presentation.h r6 = com.kakaopay.account.sameci.switching.presentation.h.this
                uy0.C r6 = com.kakaopay.account.sameci.switching.presentation.h.f2(r6)
                com.kakaopay.account.sameci.switching.presentation.f$c r7 = com.kakaopay.account.sameci.switching.presentation.f.c.a
                r6.setValue(r7)
            Lb4:
                kotlin.Unit r6 = kotlin.Unit.a
                return r6
            Lb7:
                kotlin.NoWhenBranchMatchedException r6 = new kotlin.NoWhenBranchMatchedException
                r6.<init>()
                throw r6
            Lbd:
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.kakaopay.account.sameci.switching.presentation.h.e.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: compiled from: PayAccountSwitchingViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakaopay.account.sameci.switching.presentation.PayAccountSwitchingViewModel$startAuthForLoginCurrentAccount$1", f = "PayAccountSwitchingViewModel.kt", l = {158, 159}, m = "invokeSuspend")
    public static final class f extends SuspendLambda implements Function2<M, Continuation<? super Unit>, Object> {
        public int C;

        public f(Continuation<? super f> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return h.this.new f(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0047, code lost:
        
            if (r1.w(r3, r4) == r0) goto L15;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                r4 = this;
                java.lang.Object r0 = rx0.a.f()
                int r1 = r4.C
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.b(r5)
                goto L4a
            L12:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L1a:
                kotlin.ResultKt.b(r5)
                goto L30
            L1e:
                kotlin.ResultKt.b(r5)
                com.kakaopay.account.sameci.switching.presentation.h r5 = com.kakaopay.account.sameci.switching.presentation.h.this
                W80.h r5 = com.kakaopay.account.sameci.switching.presentation.h.b2(r5)
                r4.C = r3
                java.lang.Object r5 = r5.c(r4)
                if (r5 != r0) goto L30
                goto L49
            L30:
                W80.c r5 = (W80.PayAccountSwitchingAuthRequestEntity) r5
                java.lang.String r5 = r5.getAuthTransactionId()
                com.kakaopay.account.sameci.switching.presentation.h r1 = com.kakaopay.account.sameci.switching.presentation.h.this
                ty0.g r1 = com.kakaopay.account.sameci.switching.presentation.h.d2(r1)
                com.kakaopay.account.sameci.switching.presentation.d$f r3 = new com.kakaopay.account.sameci.switching.presentation.d$f
                r3.<init>(r5)
                r4.C = r2
                java.lang.Object r4 = r1.w(r3, r4)
                if (r4 != r0) goto L4a
            L49:
                return r0
            L4a:
                kotlin.Unit r4 = kotlin.Unit.a
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.kakaopay.account.sameci.switching.presentation.h.f.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: compiled from: PayAccountSwitchingViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakaopay.account.sameci.switching.presentation.PayAccountSwitchingViewModel$startLoginCurrentAccount$1", f = "PayAccountSwitchingViewModel.kt", l = {108, 116, 124, 126, 136, 153}, m = "invokeSuspend")
    @SourceDebugExtension
    public static final class g extends SuspendLambda implements Function2<M, Continuation<? super Unit>, Object> {
        public int C;
        public /* synthetic */ Object D;

        /* JADX INFO: compiled from: PayAccountSwitchingViewModel.kt */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lry0/M;", "Lkotlin/Result;", "", "<anonymous>", "(Lry0/M;)Lkotlin/Result;"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakaopay.account.sameci.switching.presentation.PayAccountSwitchingViewModel$startLoginCurrentAccount$1$checkDuplicatedAccount$1", f = "PayAccountSwitchingViewModel.kt", l = {134}, m = "invokeSuspend")
        public static final class a extends SuspendLambda implements Function2<M, Continuation<? super Result<? extends Boolean>>, Object> {
            public int C;
            public /* synthetic */ Object D;
            public final /* synthetic */ h E;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(h hVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.E = hVar;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.E, continuation);
                aVar.D = obj;
                return aVar;
            }

            public final Object invokeSuspend(Object obj) {
                Object objB;
                Object objF = rx0.a.f();
                int i = this.C;
                try {
                    if (i == 0) {
                        ResultKt.b(obj);
                        h hVar = this.E;
                        Result.Companion companion = Result.D;
                        W80.h hVar2 = hVar.repository;
                        this.C = 1;
                        obj = hVar2.d(this);
                        if (obj == objF) {
                            return objF;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.b(obj);
                    }
                    objB = Result.b(Boxing.a(((SameCiAccountCheckEntity) obj).getCanDeactivate()));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.D;
                    objB = Result.b(ResultKt.a(th));
                }
                return Result.a(objB);
            }

            public final Object invoke(M m, Continuation<? super Result<Boolean>> continuation) {
                return create(m, continuation).invokeSuspend(Unit.a);
            }
        }

        /* JADX INFO: compiled from: PayAccountSwitchingViewModel.kt */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lry0/M;", "Lkotlin/Result;", "LW80/e;", "<anonymous>", "(Lry0/M;)Lkotlin/Result;"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakaopay.account.sameci.switching.presentation.PayAccountSwitchingViewModel$startLoginCurrentAccount$1$checkUnavailabilityServices$1", f = "PayAccountSwitchingViewModel.kt", l = {104}, m = "invokeSuspend")
        public static final class b extends SuspendLambda implements Function2<M, Continuation<? super Result<? extends PayAccountSwitchingCheckConditionEntity>>, Object> {
            public int C;
            public /* synthetic */ Object D;
            public final /* synthetic */ h E;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(h hVar, Continuation<? super b> continuation) {
                super(2, continuation);
                this.E = hVar;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                b bVar = new b(this.E, continuation);
                bVar.D = obj;
                return bVar;
            }

            public final Object invokeSuspend(Object obj) {
                Object objB;
                Object objF = rx0.a.f();
                int i = this.C;
                try {
                    if (i == 0) {
                        ResultKt.b(obj);
                        h hVar = this.E;
                        Result.Companion companion = Result.D;
                        W80.h hVar2 = hVar.repository;
                        this.C = 1;
                        obj = hVar2.b(this);
                        if (obj == objF) {
                            return objF;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.b(obj);
                    }
                    objB = Result.b((PayAccountSwitchingCheckConditionEntity) obj);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.D;
                    objB = Result.b(ResultKt.a(th));
                }
                return Result.a(objB);
            }

            public final Object invoke(M m, Continuation<? super Result<PayAccountSwitchingCheckConditionEntity>> continuation) {
                return create(m, continuation).invokeSuspend(Unit.a);
            }
        }

        public g(Continuation<? super g> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            g gVar = h.this.new g(continuation);
            gVar.D = obj;
            return gVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:21:0x00a9, code lost:
        
            if (r1.w2(r14, r13) != r0) goto L46;
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x00be, code lost:
        
            if (r14.w(r1, r13) == r0) goto L45;
         */
        /* JADX WARN: Code restructure failed: missing block: B:44:0x0164, code lost:
        
            if (r14.w(r1, r13) != r0) goto L46;
         */
        /* JADX WARN: Removed duplicated region for block: B:15:0x007a  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x00c2  */
        /* JADX WARN: Removed duplicated region for block: B:32:0x0105  */
        /* JADX WARN: Removed duplicated region for block: B:42:0x0144  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r14) {
            /*
                Method dump skipped, instruction units count: 380
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.kakaopay.account.sameci.switching.presentation.h.g.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.kakaopay.account.sameci.switching.presentation.h$h, reason: collision with other inner class name */
    /* JADX INFO: compiled from: PayAccountSwitchingViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakaopay.account.sameci.switching.presentation.PayAccountSwitchingViewModel$startLoginExistAccount$1", f = "PayAccountSwitchingViewModel.kt", l = {96, 97}, m = "invokeSuspend")
    public static final class C0338h extends SuspendLambda implements Function2<M, Continuation<? super Unit>, Object> {
        public int C;

        public C0338h(Continuation<? super C0338h> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return h.this.new C0338h(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0047, code lost:
        
            if (r1.w(r3, r4) == r0) goto L15;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                r4 = this;
                java.lang.Object r0 = rx0.a.f()
                int r1 = r4.C
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.b(r5)
                goto L4a
            L12:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L1a:
                kotlin.ResultKt.b(r5)
                goto L30
            L1e:
                kotlin.ResultKt.b(r5)
                com.kakaopay.account.sameci.switching.presentation.h r5 = com.kakaopay.account.sameci.switching.presentation.h.this
                W80.h r5 = com.kakaopay.account.sameci.switching.presentation.h.b2(r5)
                r4.C = r3
                java.lang.Object r5 = r5.a(r4)
                if (r5 != r0) goto L30
                goto L49
            L30:
                W80.c r5 = (W80.PayAccountSwitchingAuthRequestEntity) r5
                java.lang.String r5 = r5.getAuthTransactionId()
                com.kakaopay.account.sameci.switching.presentation.h r1 = com.kakaopay.account.sameci.switching.presentation.h.this
                ty0.g r1 = com.kakaopay.account.sameci.switching.presentation.h.d2(r1)
                com.kakaopay.account.sameci.switching.presentation.d$g r3 = new com.kakaopay.account.sameci.switching.presentation.d$g
                r3.<init>(r5)
                r4.C = r2
                java.lang.Object r4 = r1.w(r3, r4)
                if (r4 != r0) goto L4a
            L49:
                return r0
            L4a:
                kotlin.Unit r4 = kotlin.Unit.a
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.kakaopay.account.sameci.switching.presentation.h.C0338h.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: compiled from: PayAccountSwitchingViewModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakaopay.account.sameci.switching.presentation.PayAccountSwitchingViewModel", f = "PayAccountSwitchingViewModel.kt", l = {219}, m = "switching")
    public static final class i extends ContinuationImpl {
        public Object C;
        public Object D;
        public /* synthetic */ Object E;
        public int G;

        public i(Continuation<? super i> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.E = obj;
            this.G |= Integer.MIN_VALUE;
            return h.this.w2(null, this);
        }
    }

    public h(X x, W80.h hVar) {
        Intrinsics.j(x, "savedStateHandle");
        Intrinsics.j(hVar, "repository");
        this.C = new Pt0.b();
        this.savedStateHandle = x;
        this.repository = hVar;
        String str = (String) x.f("ACCOUNT_SWITCHING_REQUEST_TOKEN_TRANSACTION_ID");
        this.tokenTransactionId = str == null ? "" : str;
        ty0.g<com.kakaopay.account.sameci.switching.presentation.d> gVarB = j.b(0, (ty0.a) null, (Function1) null, 7, (Object) null);
        this._event = gVarB;
        this.event = uy0.i.i0(gVarB);
        C<com.kakaopay.account.sameci.switching.presentation.f> cA = T.a(f.b.a);
        this._uiState = cA;
        this.uiState = uy0.i.d(cA);
        C<ExistAccountUiState> cA2 = T.a(new ExistAccountUiState(null, null, 0, 0, false, 31, null));
        this._existAccount = cA2;
        this.existAccount = uy0.i.d(cA2);
        C<SwitchingLoadingUiState> cA3 = T.a(new SwitchingLoadingUiState(false, 0, 0, 0, 15, null));
        this._switchingLoading = cA3;
        this.switchingLoading = uy0.i.d(cA3);
        C<UnavailableConditionUiState> cA4 = T.a(new UnavailableConditionUiState(null, false, 3, null));
        this._unavailableServices = cA4;
        this.unavailableServices = uy0.i.d(cA4);
    }

    public Q<Boolean> F1() {
        return this.C.F1();
    }

    public Q<Qt0.f> H() {
        return this.C.H();
    }

    public A0 J2(M m, Qt0.f fVar, Function2<? super M, ? super Continuation<? super Unit>, ? extends Object> function2) {
        Intrinsics.j(m, "<this>");
        Intrinsics.j(fVar, "loadingStyle");
        Intrinsics.j(function2, "block");
        return this.C.J2(m, fVar, function2);
    }

    public uy0.g<Boolean> a() {
        return this.C.a();
    }

    public final uy0.g<com.kakaopay.account.sameci.switching.presentation.d> b() {
        return this.event;
    }

    public H<Hl0.a<Il0.d>> getLiveCoroutineState() {
        return this.C.getLiveCoroutineState();
    }

    public H<Hl0.a<PayException>> getLiveException() {
        return this.C.getLiveException();
    }

    public final Q<com.kakaopay.account.sameci.switching.presentation.f> getUiState() {
        return this.uiState;
    }

    public final Q<ExistAccountUiState> j2() {
        return this.existAccount;
    }

    /* JADX INFO: renamed from: k2, reason: from getter */
    public final boolean getPendingPopStack() {
        return this.pendingPopStack;
    }

    public final Boolean l2() {
        return (Boolean) this.savedStateHandle.f("QUICK_SWITCH");
    }

    public final Q<SwitchingLoadingUiState> m2() {
        return this.switchingLoading;
    }

    /* JADX INFO: renamed from: n2, reason: from getter */
    public final String getTokenTransactionId() {
        return this.tokenTransactionId;
    }

    public final Q<UnavailableConditionUiState> o2() {
        return this.unavailableServices;
    }

    public final A0 p2(String authTransactionId) {
        Intrinsics.j(authTransactionId, "authTransactionId");
        return a.a.a(this, j0.a(this), (CoroutineContext) null, (O) null, new b(authTransactionId, null), 3, (Object) null);
    }

    public A0 payLaunch(M m, CoroutineContext coroutineContext, O o, Function2<? super M, ? super Continuation<? super Unit>, ? extends Object> function2) {
        Intrinsics.j(m, "<this>");
        Intrinsics.j(coroutineContext, "context");
        Intrinsics.j(o, "start");
        Intrinsics.j(function2, "block");
        return this.C.payLaunch(m, coroutineContext, o, function2);
    }

    public A0 payLaunchWithJobName(M m, String str, CoroutineContext coroutineContext, O o, Function2<? super M, ? super Continuation<? super Unit>, ? extends Object> function2) {
        Intrinsics.j(m, "<this>");
        Intrinsics.j(str, "jobName");
        Intrinsics.j(coroutineContext, "context");
        Intrinsics.j(o, "start");
        Intrinsics.j(function2, "block");
        return this.C.payLaunchWithJobName(m, str, coroutineContext, o, function2);
    }

    public final A0 q2(String authTransactionId) {
        Intrinsics.j(authTransactionId, "authTransactionId");
        return a.a.a(this, j0.a(this), (CoroutineContext) null, (O) null, new c(authTransactionId, null), 3, (Object) null);
    }

    public final A0 r2() {
        return a.a.a(this, j0.a(this), (CoroutineContext) null, (O) null, new d(null), 3, (Object) null);
    }

    public final A0 s2() {
        return a.a.a(this, j0.a(this), (CoroutineContext) null, (O) null, new e(null), 3, (Object) null);
    }

    public final A0 t2() {
        return a.a.a(this, j0.a(this), (CoroutineContext) null, (O) null, new f(null), 3, (Object) null);
    }

    public void u0(Qt0.e loadingRequest) {
        Intrinsics.j(loadingRequest, "loadingRequest");
        this.C.u0(loadingRequest);
    }

    public final A0 u2() {
        return a.a.a(this, j0.a(this), (CoroutineContext) null, (O) null, new g(null), 3, (Object) null);
    }

    public final A0 v2() {
        return a.a.a(this, j0.a(this), (CoroutineContext) null, (O) null, new C0338h(null), 3, (Object) null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object w2(ry0.SwitchingLoadingUiState r13, kotlin.coroutines.Continuation<? super kotlin.Unit> r14) throws java.lang.Throwable {
        /*
            r12 = this;
            boolean r0 = r14 instanceof com.kakaopay.account.sameci.switching.presentation.h.i
            if (r0 == 0) goto L13
            r0 = r14
            com.kakaopay.account.sameci.switching.presentation.h$i r0 = (com.kakaopay.account.sameci.switching.presentation.h.i) r0
            int r1 = r0.G
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.G = r1
            goto L18
        L13:
            com.kakaopay.account.sameci.switching.presentation.h$i r0 = new com.kakaopay.account.sameci.switching.presentation.h$i
            r0.<init>(r14)
        L18:
            java.lang.Object r14 = r0.E
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.G
            r3 = 1
            if (r2 == 0) goto L42
            if (r2 != r3) goto L3a
            java.lang.Object r12 = r0.D
            X80.F1 r12 = (ry0.SwitchingLoadingUiState) r12
            java.lang.Object r13 = r0.C
            com.kakaopay.account.sameci.switching.presentation.h r13 = (com.kakaopay.account.sameci.switching.presentation.h) r13
            kotlin.ResultKt.b(r14)     // Catch: java.lang.Throwable -> L34
            r11 = r13
            r13 = r12
            r12 = r11
            goto L67
        L34:
            r0 = move-exception
            r14 = r0
            r11 = r13
            r13 = r12
            r12 = r11
            goto L71
        L3a:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L42:
            kotlin.ResultKt.b(r14)
            r9 = 14
            r10 = 0
            r5 = 1
            r6 = 0
            r7 = 0
            r8 = 0
            r4 = r13
            X80.F1 r13 = ry0.SwitchingLoadingUiState.b(r4, r5, r6, r7, r8, r9, r10)
            uy0.C<X80.F1> r14 = r12._switchingLoading
            r14.setValue(r13)
            kotlin.Result$Companion r14 = kotlin.Result.D     // Catch: java.lang.Throwable -> L6f
            W80.h r14 = r12.repository     // Catch: java.lang.Throwable -> L6f
            r0.C = r12     // Catch: java.lang.Throwable -> L6f
            r0.D = r13     // Catch: java.lang.Throwable -> L6f
            r0.G = r3     // Catch: java.lang.Throwable -> L6f
            java.lang.Object r14 = r14.e(r0)     // Catch: java.lang.Throwable -> L6f
            if (r14 != r1) goto L67
            return r1
        L67:
            W80.i r14 = (W80.PayAccountSwitchingRequestEntity) r14     // Catch: java.lang.Throwable -> L6f
            java.lang.Object r14 = kotlin.Result.b(r14)     // Catch: java.lang.Throwable -> L6f
        L6d:
            r4 = r13
            goto L7c
        L6f:
            r0 = move-exception
            r14 = r0
        L71:
            kotlin.Result$Companion r0 = kotlin.Result.D
            java.lang.Object r14 = kotlin.ResultKt.a(r14)
            java.lang.Object r14 = kotlin.Result.b(r14)
            goto L6d
        L7c:
            boolean r13 = kotlin.Result.h(r14)
            if (r13 == 0) goto L95
            r13 = r14
            W80.i r13 = (W80.PayAccountSwitchingRequestEntity) r13
            uy0.C<X80.F1> r13 = r12._switchingLoading
            r9 = 14
            r10 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            X80.F1 r0 = ry0.SwitchingLoadingUiState.b(r4, r5, r6, r7, r8, r9, r10)
            r13.setValue(r0)
        L95:
            java.lang.Throwable r13 = kotlin.Result.e(r14)
            if (r13 != 0) goto L9e
            kotlin.Unit r12 = kotlin.Unit.a
            return r12
        L9e:
            r12.pendingPopStack = r3
            Y80.l r12 = new Y80.l
            r12.<init>()
            r12.b()
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kakaopay.account.sameci.switching.presentation.h.w2(X80.F1, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
