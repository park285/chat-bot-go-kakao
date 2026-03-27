package ry0;

import Ao.d;
import Nl.y1;
import com.kakao.talk.bubble.reaction.model.Reaction;
import com.kakao.talk.db.model.chatlog.c;
import dL.l;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.temporal.ChronoUnit;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import mf.O3;
import rx0.a;
import ry0.A0;
import ry0.C1165d;
import ry0.C2730t;
import ry0.N;
import ry0.O;
import ry0.V0;
import ry0.d0;
import ry0.i;
import sT.g;
import zf.p1;

/* JADX INFO: renamed from: nn.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ReactionUtils.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a\u001d\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001aC\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\t2\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/kakao/talk/db/model/chatlog/c;", "chatLog", "Lhp/t;", "chatRoom", "", "a", "(Lcom/kakao/talk/db/model/chatlog/c;Lhp/t;)Z", "", "type", "", "chatroomId", "chatLogId", "linkId", "Lkotlin/Function0;", "", "onSuccess", "b", "(IJJLjava/lang/Long;Lkotlin/jvm/functions/Function0;)V", "app_realRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class C3000a {

    /* JADX INFO: renamed from: nn.a$a, reason: from Kotlin metadata */
    /* JADX INFO: compiled from: ReactionUtils.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.bubble.reaction.ReactionUtilsKt$doReaction$1", f = "ReactionUtils.kt", l = {49}, m = "invokeSuspend")
    public static final class M extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;
        public /* synthetic */ Object D;
        public final /* synthetic */ long E;
        public final /* synthetic */ long F;
        public final /* synthetic */ Long G;
        public final /* synthetic */ int H;
        public final /* synthetic */ Function0<Unit> I;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public M(long j, long j2, Long l, int i, Function0<Unit> function0, Continuation<? super M> continuation) {
            super(2, continuation);
            this.E = j;
            this.F = j2;
            this.G = l;
            this.H = i;
            this.I = function0;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            M m = new M(this.E, this.F, this.G, this.H, this.I, continuation);
            m.D = obj;
            return m;
        }

        public final Object invokeSuspend(Object obj) {
            ry0.M m;
            Object objF = a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                ry0.M m2 = (ry0.M) this.D;
                com.kakao.talk.net.retrofit.service.a aVarO = g.o();
                long j = this.E;
                Reaction reaction = new Reaction(this.F, this.G, 0L, this.H, 4, (DefaultConstructorMarker) null);
                this.D = m2;
                this.C = 1;
                if (aVarO.c(j, reaction, this) == objF) {
                    return objF;
                }
                m = m2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                m = (ry0.M) this.D;
                ResultKt.b(obj);
            }
            Function0<Unit> function0 = this.I;
            if (function0 != null) {
                function0.invoke();
            }
            Objects.toString(m);
            return Unit.a;
        }

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    public static final boolean a(c cVar, C2730t c2730t) {
        Intrinsics.j(cVar, "chatLog");
        Intrinsics.j(c2730t, "chatRoom");
        return !((l.g.f() ? p1.a.O(cVar.getId()) : y1.a.x(cVar.getId())) && cVar.K1()) && O3.E(c2730t) && !c2730t.R1() && d.h(cVar.v()) && ((long) cVar.getCreatedAt()) >= ZonedDateTime.now(ZoneId.systemDefault()).minusDays(7L).truncatedTo(ChronoUnit.DAYS).toEpochSecond();
    }

    public static final void b(int i, long j, long j2, Long l, Function0<Unit> function0) {
        i.d(N.a(d0.b().plus(V0.b((A0) null, 1, (Object) null))), C1165d.Companion.e(C1165d.INSTANCE, null, 1, null), (O) null, new M(j, j2, l, i, function0, null), 2, (Object) null);
    }

    public static /* synthetic */ void c(int i, long j, long j2, Long l, Function0 function0, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            l = null;
        }
        if ((i2 & 16) != 0) {
            function0 = null;
        }
        b(i, j, j2, l, function0);
    }
}
