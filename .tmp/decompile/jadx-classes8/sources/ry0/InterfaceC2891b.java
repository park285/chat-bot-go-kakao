package ry0;

import android.content.Context;
import androidx.lifecycle.v;
import bs.C1736c;
import com.kakao.talk.db.model.chatlog.c;
import com.kakao.talk.db.model.chatlog.q;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import ry0.InterfaceC2890a;
import ry0.N;
import ry0.O;
import ry0.i;
import xT.b;

/* JADX INFO: renamed from: kn.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: InteractiveChild.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u001d\u0010\u0005\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006R\u001c\u0010\f\u001a\u00020\u00078&@&X¦\u000e¢\u0006\f\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lkn/b;", "Lkn/a;", "Lkotlin/Function0;", "", "block", "b", "(Lkotlin/jvm/functions/Function0;)V", "", "d", "()Z", "c", "(Z)V", "isBuild", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface InterfaceC2891b extends InterfaceC2890a {

    /* JADX INFO: renamed from: kn.b$a */
    /* JADX INFO: compiled from: InteractiveChild.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: kn.b$a$a, reason: from Kotlin metadata */
        /* JADX INFO: compiled from: InteractiveChild.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.bubble.plusleverage.view.content.interactive.InteractiveChild$updateSearchChatLog$1", f = "InteractiveChild.kt", l = {}, m = "invokeSuspend")
        public static final class M extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
            public int C;
            public final /* synthetic */ c D;
            public final /* synthetic */ Set<String> E;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public M(c cVar, Set<String> set, Continuation<? super M> continuation) {
                super(2, continuation);
                this.D = cVar;
                this.E = set;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new M(this.D, this.E, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                rx0.a.f();
                if (this.C != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
                c cVar = this.D;
                if (!(cVar instanceof q)) {
                    return Unit.a;
                }
                C1736c.a.r((q) cVar, this.E);
                b.j(this.D.getId());
                return Unit.a;
            }

            public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
                return create(m, continuation).invokeSuspend(Unit.a);
            }
        }

        public static void a(InterfaceC2891b interfaceC2891b, Function0<Unit> function0) {
            Intrinsics.j(function0, "block");
            if (interfaceC2891b.d()) {
                return;
            }
            function0.invoke();
            interfaceC2891b.c(true);
        }

        public static CoroutineContext b(InterfaceC2891b interfaceC2891b) {
            return InterfaceC2890a.C0432a.a(interfaceC2891b);
        }

        public static v c(InterfaceC2891b interfaceC2891b, Context context) {
            Intrinsics.j(context, "$receiver");
            return InterfaceC2890a.C0432a.b(interfaceC2891b, context);
        }

        public static void d(InterfaceC2891b interfaceC2891b, c cVar, Set<String> set) {
            Intrinsics.j(cVar, "chatLog");
            Intrinsics.j(set, "includedKeySet");
            if (b.d(cVar.getId())) {
                return;
            }
            i.d(N.a(interfaceC2891b.a()), (CoroutineContext) null, (O) null, new M(cVar, set, null), 3, (Object) null);
        }
    }

    void b(Function0<Unit> block);

    void c(boolean z);

    boolean d();
}
