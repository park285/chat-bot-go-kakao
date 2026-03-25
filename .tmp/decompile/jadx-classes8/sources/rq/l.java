package rq;

import android.content.Context;
import com.google.protobuf.GeneratedMessageLite;
import com.kakao.talk.core.loco.model.proto.LocoPref;
import com.kakao.talk.core.loco.model.proto.i;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LocoPrefDataSourceImpl.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\t\u0010\nR!\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\f0\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Lrq/l;", "Lqq/d;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "value", "", "d", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lc3/h;", "Lcom/kakao/talk/core/loco/model/proto/LocoPref;", "a", "Lkotlin/Lazy;", "h", "()Lc3/h;", "locoPref", "Luy0/g;", "c", "()Luy0/g;", "source", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class l implements qq.d {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Lazy locoPref;

    /* JADX INFO: compiled from: LocoPrefDataSourceImpl.kt */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/kakao/talk/core/loco/model/proto/LocoPref;", "it"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.loco.setting.impl.LocoPrefDataSourceImpl$updateBookingRequired$2", f = "LocoPrefDataSourceImpl.kt", l = {}, m = "invokeSuspend")
    @SourceDebugExtension
    public static final class a extends SuspendLambda implements Function2<LocoPref, Continuation<? super LocoPref>, Object> {
        public int C;
        public /* synthetic */ Object D;
        public final /* synthetic */ boolean E;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z, Continuation<? super a> continuation) {
            super(2, continuation);
            this.E = z;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(LocoPref locoPref, Continuation<? super LocoPref> continuation) {
            return create(locoPref, continuation).invokeSuspend(Unit.a);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.E, continuation);
            aVar.D = obj;
            return aVar;
        }

        public final Object invokeSuspend(Object obj) {
            rx0.a.f();
            if (this.C != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
            LocoPref locoPref = (LocoPref) this.D;
            boolean z = this.E;
            i.Companion companion = com.kakao.talk.core.loco.model.proto.i.INSTANCE;
            GeneratedMessageLite.b builder = locoPref.toBuilder();
            Intrinsics.i(builder, "toBuilder(...)");
            com.kakao.talk.core.loco.model.proto.i iVarA = companion.a((LocoPref.b) builder);
            iVarA.b(z);
            return iVarA.a();
        }
    }

    public l(final Context context) {
        Intrinsics.j(context, "context");
        this.locoPref = LazyKt__LazyJVMKt.b(new Function0() { // from class: rq.k
            public final Object invoke() {
                return l.i(context);
            }
        });
    }

    public static final c3.h i(Context context) {
        return n.b(context);
    }

    @Override // qq.b
    public uy0.g<LocoPref> c() {
        return h().getData();
    }

    @Override // qq.d
    public Object d(boolean z, Continuation<? super Unit> continuation) {
        Object objA = h().a(new a(z, null), continuation);
        return objA == rx0.a.f() ? objA : Unit.a;
    }

    public final c3.h<LocoPref> h() {
        return (c3.h) this.locoPref.getValue();
    }
}
