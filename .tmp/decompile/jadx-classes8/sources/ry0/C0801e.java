package ry0;

import Op.b;
import java.util.Map;
import jp.EnumC2843a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.v;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import rx0.a;
import ry0.C2730t;
import ry0.EnumC1925a;
import ry0.N;
import ry0.O;
import ry0.d0;
import ry0.i;

/* JADX INFO: renamed from: Ko.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChatBotTracker.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ-\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0004¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"LKo/e;", "", "<init>", "()V", "", "isBotMode", "", "a", "(Z)V", "", "pfid", "b", "(J)V", "Lhp/t;", "chatRoom", "isInThreadDetail", "sendWithChatRoomInThread", "c", "(Lhp/t;ZZZ)V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C0801e {
    public static final C0801e a = new C0801e();

    /* JADX INFO: renamed from: Ko.e$a, reason: from Kotlin metadata */
    /* JADX INFO: compiled from: ChatBotTracker.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.chatbot.ChatBotTracker$trackSendMessage$1", f = "ChatBotTracker.kt", l = {}, m = "invokeSuspend")
    @SourceDebugExtension
    public static final class M extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ C2730t D;
        public final /* synthetic */ boolean E;
        public final /* synthetic */ boolean F;
        public final /* synthetic */ boolean G;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public M(C2730t c2730t, boolean z, boolean z2, boolean z3, Continuation<? super M> continuation) {
            super(2, continuation);
            this.D = c2730t;
            this.E = z;
            this.F = z2;
            this.G = z3;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new M(this.D, this.E, this.F, this.G, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            a.f();
            if (this.C != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
            C2730t c2730t = this.D;
            boolean z = this.E;
            boolean z2 = this.F;
            boolean z3 = this.G;
            Map mapC = v.c();
            String strD = EnumC2843a.INSTANCE.d(c2730t);
            if (strD != null) {
            }
            mapC.put("m", z ? "on" : "off");
            mapC.put("v", z2 ? "th" : "c");
            mapC.put("sc", String.valueOf(z2 ? z3 ? b.INSTANCE.a() : b.INSTANCE.c() : b.INSTANCE.b()));
            EnumC1925a.C002.action(363).f(v.b(mapC)).h();
            return Unit.a;
        }

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    public final void a(boolean isBotMode) {
        EnumC1925a.C002.action(361).e("m", isBotMode ? "on" : "off").h();
    }

    public final void b(long pfid) {
        EnumC1925a.C002.action(362).e("pfid", String.valueOf(pfid)).h();
    }

    public final void c(C2730t chatRoom, boolean isBotMode, boolean isInThreadDetail, boolean sendWithChatRoomInThread) {
        Intrinsics.j(chatRoom, "chatRoom");
        i.d(N.a(d0.b()), (CoroutineContext) null, (O) null, new M(chatRoom, isBotMode, isInThreadDetail, sendWithChatRoomInThread, null), 3, (Object) null);
    }
}
