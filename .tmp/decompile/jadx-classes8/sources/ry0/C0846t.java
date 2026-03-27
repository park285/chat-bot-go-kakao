package ry0;

import No.b;
import Ro.AiChatBotGuideUiModel;
import androidx.lifecycle.i0;
import androidx.lifecycle.j0;
import eA.C1938i;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineExceptionHandler;
import rx0.a;
import ry0.O;
import ry0.i;
import ty0.j;

/* JADX INFO: renamed from: Oo.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChatBotGuideViewModel.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ+\u0010\r\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00042\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\u000b¢\u0006\u0004\b\r\u0010\u000eJ+\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\u000b¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001d\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00160\u001a8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020\t0\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\u0018R\u001d\u0010$\u001a\b\u0012\u0004\u0012\u00020\t0\u001a8\u0006¢\u0006\f\n\u0004\b\"\u0010\u001c\u001a\u0004\b#\u0010\u001eR\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\t0\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010\u0018R\u001d\u0010)\u001a\b\u0012\u0004\u0012\u00020\t0\u001a8\u0006¢\u0006\f\n\u0004\b'\u0010\u001c\u001a\u0004\b(\u0010\u001eR\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020*0\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010\u0018R\u001d\u0010/\u001a\b\u0012\u0004\u0012\u00020*0\u001a8\u0006¢\u0006\f\n\u0004\b-\u0010\u001c\u001a\u0004\b.\u0010\u001eR\u001a\u00102\u001a\b\u0012\u0004\u0012\u0002000\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010\u0018R\u001d\u00105\u001a\b\u0012\u0004\u0012\u0002000\u001a8\u0006¢\u0006\f\n\u0004\b3\u0010\u001c\u001a\u0004\b4\u0010\u001eR\u0014\u00109\u001a\u0002068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0014\u0010;\u001a\u0002068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u00108¨\u0006<"}, d2 = {"LOo/t;", "Landroidx/lifecycle/i0;", "<init>", "()V", "", "chatBotProfileId", "", "m2", "(J)V", "", "chatRoomId", "Lkotlin/Function0;", "finishAction", "k2", "(Ljava/lang/String;JLkotlin/jvm/functions/Function0;)V", "l2", "(JJLkotlin/jvm/functions/Function0;)V", "LNo/b;", "C", "LNo/b;", "chatBotRepository", "Lty0/g;", "LRo/a;", "D", "Lty0/g;", "_chatBotGuide", "Luy0/g;", "E", "Luy0/g;", "g2", "()Luy0/g;", "chatBotGuide", "F", "_errorMessage", "G", "h2", "errorMessage", "H", "_simpleErrorMessage", "I", "j2", "simpleErrorMessage", "", "J", "_isLoading", "K", "a", "isLoading", "LOo/s;", "L", "_needToHideRefresh", "M", "i2", "needToHideRefresh", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "N", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "apiErrorHandler", "O", "addChatBotErrorHandler", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C0846t extends i0 {

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public final b chatBotRepository = b.a;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public final ty0.g<AiChatBotGuideUiModel> _chatBotGuide;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public final uy0.g<AiChatBotGuideUiModel> chatBotGuide;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public final ty0.g<String> _errorMessage;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    public final uy0.g<String> errorMessage;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    public final ty0.g<String> _simpleErrorMessage;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    public final uy0.g<String> simpleErrorMessage;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    public final ty0.g<Boolean> _isLoading;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    public final uy0.g<Boolean> isLoading;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    public final ty0.g<EnumC0845s> _needToHideRefresh;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    public final uy0.g<EnumC0845s> needToHideRefresh;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    public final CoroutineExceptionHandler apiErrorHandler;

    /* JADX INFO: renamed from: O, reason: from kotlin metadata */
    public final CoroutineExceptionHandler addChatBotErrorHandler;

    /* JADX INFO: renamed from: Oo.t$a, reason: from Kotlin metadata */
    /* JADX INFO: compiled from: ChatBotGuideViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.chatbot.guide.ChatBotGuideViewModel$addChatBotErrorHandler$1$1", f = "ChatBotGuideViewModel.kt", l = {60, 61}, m = "invokeSuspend")
    @SourceDebugExtension
    public static final class M extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ Throwable D;
        public final /* synthetic */ C0846t E;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public M(Throwable th, C0846t c0846t, Continuation<? super M> continuation) {
            super(2, continuation);
            this.D = th;
            this.E = c0846t;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new M(this.D, this.E, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:29:0x0083, code lost:
        
            if (r6.w(r1, r5) == r0) goto L30;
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
                r2 = 0
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L20
                if (r1 == r4) goto L1c
                if (r1 != r3) goto L14
                kotlin.ResultKt.b(r6)
                goto L86
            L14:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L1c:
                kotlin.ResultKt.b(r6)
                goto L73
            L20:
                kotlin.ResultKt.b(r6)
                java.lang.Throwable r6 = r5.D
                boolean r1 = r6 instanceof com.kakao.talk.net.okhttp.exception.TalkStatusError
                if (r1 == 0) goto L54
                com.kakao.talk.net.okhttp.exception.TalkStatusError r6 = (com.kakao.talk.net.okhttp.exception.TalkStatusError) r6
                java.lang.String r6 = r6.e()
                if (r6 == 0) goto L3a
                boolean r1 = kotlin.text.StringsKt__StringsKt.z0(r6)
                if (r1 == 0) goto L38
                goto L3a
            L38:
                r1 = r2
                goto L3b
            L3a:
                r1 = r4
            L3b:
                if (r1 != 0) goto L3e
                goto L3f
            L3e:
                r6 = 0
            L3f:
                if (r6 != 0) goto L64
                com.kakao.talk.application.App$a r6 = com.kakao.talk.application.App.I
                com.kakao.talk.application.App r6 = r6.a()
                r1 = 2132017784(0x7f140278, float:1.9673856E38)
                java.lang.String r6 = r6.getString(r1)
                java.lang.String r1 = "getString(...)"
                kotlin.jvm.internal.Intrinsics.i(r6, r1)
                goto L64
            L54:
                com.kakao.talk.application.App$a r6 = com.kakao.talk.application.App.I
                com.kakao.talk.application.App r6 = r6.a()
                r1 = 2132017773(0x7f14026d, float:1.9673834E38)
                java.lang.String r6 = r6.getString(r1)
                kotlin.jvm.internal.Intrinsics.g(r6)
            L64:
                Oo.t r1 = r5.E
                ty0.g r1 = ry0.C0846t.f2(r1)
                r5.C = r4
                java.lang.Object r6 = r1.w(r6, r5)
                if (r6 != r0) goto L73
                goto L85
            L73:
                Oo.t r6 = r5.E
                ty0.g r6 = ry0.C0846t.d2(r6)
                java.lang.Boolean r1 = kotlin.coroutines.jvm.internal.Boxing.a(r2)
                r5.C = r3
                java.lang.Object r5 = r6.w(r1, r5)
                if (r5 != r0) goto L86
            L85:
                return r0
            L86:
                kotlin.Unit r5 = kotlin.Unit.a
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: ry0.C0846t.M.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: Oo.t$b, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: ChatBotGuideViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.chatbot.guide.ChatBotGuideViewModel$apiErrorHandler$1$1", f = "ChatBotGuideViewModel.kt", l = {46, 47, 48}, m = "invokeSuspend")
    @SourceDebugExtension
    public static final class C0847b extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ Throwable D;
        public final /* synthetic */ C0846t E;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0847b(Throwable th, C0846t c0846t, Continuation<? super C0847b> continuation) {
            super(2, continuation);
            this.D = th;
            this.E = c0846t;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C0847b(this.D, this.E, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:34:0x009c, code lost:
        
            if (r7.w(r1, r6) != r0) goto L36;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = rx0.a.f()
                int r1 = r6.C
                r2 = 0
                r3 = 3
                r4 = 2
                r5 = 1
                if (r1 == 0) goto L28
                if (r1 == r5) goto L24
                if (r1 == r4) goto L1f
                if (r1 != r3) goto L17
                kotlin.ResultKt.b(r7)
                goto L9f
            L17:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L1f:
                kotlin.ResultKt.b(r7)
                goto L8e
            L24:
                kotlin.ResultKt.b(r7)
                goto L7b
            L28:
                kotlin.ResultKt.b(r7)
                java.lang.Throwable r7 = r6.D
                boolean r1 = r7 instanceof com.kakao.talk.net.okhttp.exception.HttpServerError
                if (r1 == 0) goto L5c
                com.kakao.talk.net.okhttp.exception.HttpServerError r7 = (com.kakao.talk.net.okhttp.exception.HttpServerError) r7
                java.lang.String r7 = r7.f()
                if (r7 == 0) goto L42
                boolean r1 = kotlin.text.StringsKt__StringsKt.z0(r7)
                if (r1 == 0) goto L40
                goto L42
            L40:
                r1 = r2
                goto L43
            L42:
                r1 = r5
            L43:
                if (r1 != 0) goto L46
                goto L47
            L46:
                r7 = 0
            L47:
                if (r7 != 0) goto L6c
                com.kakao.talk.application.App$a r7 = com.kakao.talk.application.App.I
                com.kakao.talk.application.App r7 = r7.a()
                r1 = 2132017784(0x7f140278, float:1.9673856E38)
                java.lang.String r7 = r7.getString(r1)
                java.lang.String r1 = "getString(...)"
                kotlin.jvm.internal.Intrinsics.i(r7, r1)
                goto L6c
            L5c:
                com.kakao.talk.application.App$a r7 = com.kakao.talk.application.App.I
                com.kakao.talk.application.App r7 = r7.a()
                r1 = 2132017773(0x7f14026d, float:1.9673834E38)
                java.lang.String r7 = r7.getString(r1)
                kotlin.jvm.internal.Intrinsics.g(r7)
            L6c:
                Oo.t r1 = r6.E
                ty0.g r1 = ry0.C0846t.c2(r1)
                r6.C = r5
                java.lang.Object r7 = r1.w(r7, r6)
                if (r7 != r0) goto L7b
                goto L9e
            L7b:
                Oo.t r7 = r6.E
                ty0.g r7 = ry0.C0846t.d2(r7)
                java.lang.Boolean r1 = kotlin.coroutines.jvm.internal.Boxing.a(r2)
                r6.C = r4
                java.lang.Object r7 = r7.w(r1, r6)
                if (r7 != r0) goto L8e
                goto L9e
            L8e:
                Oo.t r7 = r6.E
                ty0.g r7 = ry0.C0846t.e2(r7)
                Oo.s r1 = ry0.EnumC0845s.ERROR_RETRY
                r6.C = r3
                java.lang.Object r6 = r7.w(r1, r6)
                if (r6 != r0) goto L9f
            L9e:
                return r0
            L9f:
                kotlin.Unit r6 = kotlin.Unit.a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: ry0.C0846t.C0847b.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: Oo.t$c, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: ChatBotGuideViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.chatbot.guide.ChatBotGuideViewModel$inviteChatBot$1", f = "ChatBotGuideViewModel.kt", l = {82}, m = "invokeSuspend")
    public static final class C0848c extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ String E;
        public final /* synthetic */ long F;
        public final /* synthetic */ Function0<Unit> G;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0848c(String str, long j, Function0<Unit> function0, Continuation<? super C0848c> continuation) {
            super(2, continuation);
            this.E = str;
            this.F = j;
            this.G = function0;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C0846t.this.new C0848c(this.E, this.F, this.G, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            C0848c c0848c;
            Object objF = a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                b bVar = C0846t.this.chatBotRepository;
                String str = this.E;
                long j = this.F;
                this.C = 1;
                c0848c = this;
                if (b.g(bVar, str, j, null, c0848c, 4, null) == objF) {
                    return objF;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
                c0848c = this;
            }
            c0848c.G.invoke();
            Tp.a.a.b(new C1938i(116, null, 2, null));
            return Unit.a;
        }

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: Oo.t$d, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: ChatBotGuideViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.chatbot.guide.ChatBotGuideViewModel$leaveChatBot$1", f = "ChatBotGuideViewModel.kt", l = {91}, m = "invokeSuspend")
    public static final class C0849d extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ long E;
        public final /* synthetic */ long F;
        public final /* synthetic */ Function0<Unit> G;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0849d(long j, long j2, Function0<Unit> function0, Continuation<? super C0849d> continuation) {
            super(2, continuation);
            this.E = j;
            this.F = j2;
            this.G = function0;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C0846t.this.new C0849d(this.E, this.F, this.G, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            C0849d c0849d;
            Object objF = a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                b bVar = C0846t.this.chatBotRepository;
                long j = this.E;
                long j2 = this.F;
                this.C = 1;
                c0849d = this;
                if (bVar.h(j, j2, c0849d) == objF) {
                    return objF;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
                c0849d = this;
            }
            c0849d.G.invoke();
            Tp.a.a.b(new C1938i(116, null, 2, null));
            return Unit.a;
        }

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: Oo.t$e, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: ChatBotGuideViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.chatbot.guide.ChatBotGuideViewModel$loadChatBotGuide$1", f = "ChatBotGuideViewModel.kt", l = {67, 68, 70, 71, 74, 75, 76}, m = "invokeSuspend")
    public static final class C0850e extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public Object C;
        public int D;
        public final /* synthetic */ long F;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0850e(long j, Continuation<? super C0850e> continuation) {
            super(2, continuation);
            this.F = j;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C0846t.this.new C0850e(this.F, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:25:0x0090, code lost:
        
            if (r6.w(r1, r5) != r0) goto L27;
         */
        /* JADX WARN: Code restructure failed: missing block: B:36:0x00d2, code lost:
        
            if (r6.w(r1, r5) != r0) goto L38;
         */
        /* JADX WARN: Removed duplicated region for block: B:19:0x0060 A[PHI: r6
          0x0060: PHI (r6v7 java.lang.Object) = (r6v6 java.lang.Object), (r6v0 java.lang.Object) binds: [B:17:0x005c, B:11:0x002d] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:21:0x006d  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x0096  */
        /* JADX WARN: Removed duplicated region for block: B:35:0x00c1  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                Method dump skipped, instruction units count: 236
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: ry0.C0846t.C0850e.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: Oo.t$f */
    /* JADX INFO: compiled from: CoroutineExceptionHandler.kt */
    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Oo/t$f", "Lkotlin/coroutines/AbstractCoroutineContextElement;", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "Lkotlin/coroutines/CoroutineContext;", "context", "", "exception", "", "handleException", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Throwable;)V", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class f extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
        public final /* synthetic */ C0846t C;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(CoroutineExceptionHandler.a aVar, C0846t c0846t) {
            super(aVar);
            this.C = c0846t;
        }

        public void handleException(CoroutineContext context, Throwable exception) {
            i.d(j0.a(this.C), (CoroutineContext) null, (O) null, new C0847b(exception, this.C, null), 3, (Object) null);
        }
    }

    /* JADX INFO: renamed from: Oo.t$g */
    /* JADX INFO: compiled from: CoroutineExceptionHandler.kt */
    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Oo/t$g", "Lkotlin/coroutines/AbstractCoroutineContextElement;", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "Lkotlin/coroutines/CoroutineContext;", "context", "", "exception", "", "handleException", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Throwable;)V", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class g extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
        public final /* synthetic */ C0846t C;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(CoroutineExceptionHandler.a aVar, C0846t c0846t) {
            super(aVar);
            this.C = c0846t;
        }

        public void handleException(CoroutineContext context, Throwable exception) {
            i.d(j0.a(this.C), (CoroutineContext) null, (O) null, new M(exception, this.C, null), 3, (Object) null);
        }
    }

    public C0846t() {
        ty0.g<AiChatBotGuideUiModel> gVarB = j.b(0, (ty0.a) null, (Function1) null, 7, (Object) null);
        this._chatBotGuide = gVarB;
        this.chatBotGuide = uy0.i.i0(gVarB);
        ty0.g<String> gVarB2 = j.b(0, (ty0.a) null, (Function1) null, 7, (Object) null);
        this._errorMessage = gVarB2;
        this.errorMessage = uy0.i.i0(gVarB2);
        ty0.g<String> gVarB3 = j.b(0, (ty0.a) null, (Function1) null, 7, (Object) null);
        this._simpleErrorMessage = gVarB3;
        this.simpleErrorMessage = uy0.i.i0(gVarB3);
        ty0.g<Boolean> gVarB4 = j.b(0, (ty0.a) null, (Function1) null, 7, (Object) null);
        this._isLoading = gVarB4;
        this.isLoading = uy0.i.i0(gVarB4);
        ty0.g<EnumC0845s> gVarB5 = j.b(0, (ty0.a) null, (Function1) null, 7, (Object) null);
        this._needToHideRefresh = gVarB5;
        this.needToHideRefresh = uy0.i.i0(gVarB5);
        CoroutineExceptionHandler.a aVar = CoroutineExceptionHandler.M0;
        this.apiErrorHandler = new f(aVar, this);
        this.addChatBotErrorHandler = new g(aVar, this);
    }

    public final uy0.g<Boolean> a() {
        return this.isLoading;
    }

    public final uy0.g<AiChatBotGuideUiModel> g2() {
        return this.chatBotGuide;
    }

    public final uy0.g<String> h2() {
        return this.errorMessage;
    }

    public final uy0.g<EnumC0845s> i2() {
        return this.needToHideRefresh;
    }

    public final uy0.g<String> j2() {
        return this.simpleErrorMessage;
    }

    public final void k2(String chatBotProfileId, long chatRoomId, Function0<Unit> finishAction) {
        Intrinsics.j(chatBotProfileId, "chatBotProfileId");
        Intrinsics.j(finishAction, "finishAction");
        i.d(j0.a(this), this.addChatBotErrorHandler, (O) null, new C0848c(chatBotProfileId, chatRoomId, finishAction, null), 2, (Object) null);
    }

    public final void l2(long chatBotProfileId, long chatRoomId, Function0<Unit> finishAction) {
        Intrinsics.j(finishAction, "finishAction");
        i.d(j0.a(this), this.addChatBotErrorHandler, (O) null, new C0849d(chatBotProfileId, chatRoomId, finishAction, null), 2, (Object) null);
    }

    public final void m2(long chatBotProfileId) {
        i.d(j0.a(this), this.apiErrorHandler, (O) null, new C0850e(chatBotProfileId, null), 2, (Object) null);
    }
}
