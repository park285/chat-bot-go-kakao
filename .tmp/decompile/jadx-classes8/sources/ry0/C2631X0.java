package ry0;

import android.content.Context;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: renamed from: hp.X0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LaunchPartnerChatUseCase.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ \u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0086B¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0017R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lhp/X0;", "", "Landroid/content/Context;", "context", "Lhp/V0;", "findPartnerChatUseCase", "Lhp/T0;", "findExpertProfileUseCase", "Lry0/M;", "scope", "<init>", "(Landroid/content/Context;Lhp/V0;Lhp/T0;Lry0/M;)V", "", "expertId", "", "clientId", "", "c", "(JLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Landroid/content/Context;", "b", "Lhp/V0;", "Lhp/T0;", "d", "Lry0/M;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C2631X0 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final C2627V0 findPartnerChatUseCase;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final C2623T0 findExpertProfileUseCase;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final ry0.M scope;

    /* JADX INFO: renamed from: hp.X0$a */
    /* JADX INFO: compiled from: LaunchPartnerChatUseCase.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.chatroom.LaunchPartnerChatUseCase", f = "LaunchPartnerChatUseCase.kt", l = {24}, m = "invoke")
    public static final class a extends ContinuationImpl {
        public Object C;
        public Object D;
        public long E;
        public /* synthetic */ Object F;
        public int H;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.F = obj;
            this.H |= Integer.MIN_VALUE;
            return C2631X0.this.c(0L, null, this);
        }
    }

    /* JADX INFO: renamed from: hp.X0$b, reason: from Kotlin metadata */
    /* JADX INFO: compiled from: LaunchPartnerChatUseCase.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lry0/M;", "Lkotlin/Result;", "Lhp/U0;", "<anonymous>", "(Lry0/M;)Lkotlin/Result;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.chatroom.LaunchPartnerChatUseCase$invoke$results$1", f = "LaunchPartnerChatUseCase.kt", l = {22}, m = "invokeSuspend")
    public static final class M extends SuspendLambda implements Function2<ry0.M, Continuation<? super Result<? extends AbstractC2625U0>>, Object> {
        public int C;
        public final /* synthetic */ long E;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public M(long j, Continuation<? super M> continuation) {
            super(2, continuation);
            this.E = j;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C2631X0.this.new M(this.E, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objA;
            Object objF = rx0.a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                C2627V0 c2627v0 = C2631X0.this.findPartnerChatUseCase;
                long j = this.E;
                this.C = 1;
                objA = c2627v0.a(j, this);
                if (objA == objF) {
                    return objF;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
                objA = ((Result) obj).j();
            }
            return Result.a(objA);
        }

        public final Object invoke(ry0.M m, Continuation<? super Result<? extends AbstractC2625U0>> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: hp.X0$c, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: LaunchPartnerChatUseCase.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lry0/M;", "Lkotlin/Result;", "", "<anonymous>", "(Lry0/M;)Lkotlin/Result;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.chatroom.LaunchPartnerChatUseCase$invoke$results$2", f = "LaunchPartnerChatUseCase.kt", l = {23}, m = "invokeSuspend")
    public static final class C2632c extends SuspendLambda implements Function2<ry0.M, Continuation<? super Result<? extends Unit>>, Object> {
        public int C;
        public final /* synthetic */ long E;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2632c(long j, Continuation<? super C2632c> continuation) {
            super(2, continuation);
            this.E = j;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C2631X0.this.new C2632c(this.E, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objA;
            Object objF = rx0.a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                C2623T0 c2623t0 = C2631X0.this.findExpertProfileUseCase;
                long j = this.E;
                this.C = 1;
                objA = c2623t0.a(j, this);
                if (objA == objF) {
                    return objF;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
                objA = ((Result) obj).j();
            }
            return Result.a(objA);
        }

        public final Object invoke(ry0.M m, Continuation<? super Result<Unit>> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    public C2631X0(Context context, C2627V0 c2627v0, C2623T0 c2623t0, ry0.M m) {
        Intrinsics.j(context, "context");
        Intrinsics.j(c2627v0, "findPartnerChatUseCase");
        Intrinsics.j(c2623t0, "findExpertProfileUseCase");
        Intrinsics.j(m, "scope");
        this.context = context;
        this.findPartnerChatUseCase = c2627v0;
        this.findExpertProfileUseCase = c2623t0;
        this.scope = m;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(long r23, java.lang.String r25, kotlin.coroutines.Continuation<? super kotlin.Unit> r26) {
        /*
            Method dump skipped, instruction units count: 292
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ry0.C2631X0.c(long, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
