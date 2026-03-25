package ry0;

import HU.f;
import com.kakao.talk.loco.exception.LocoStatusException;
import com.kakao.talk.net.okhttp.exception.HttpServerError;
import com.kakao.talk.secret.SecretChatException;
import jp.EnumC2845c;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineExceptionHandler;
import org.json.JSONException;
import org.json.JSONObject;
import rx0.a;
import ry0.C1165d;
import ry0.C1560c;
import ry0.C2635Z;
import ry0.C3093Z;
import ry0.InterfaceC1569i;
import ry0.N;
import ry0.O;
import ry0.d0;
import ry0.i;
import sP.g;

/* JADX INFO: renamed from: Wr.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ExceptionHandler.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"LWr/d;", "", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C1165d {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: Wr.d$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ExceptionHandler.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006Jv\u0010\u0010\u001a\u00020\u00042!\u0010\r\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u00072!\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u00072!\u0010\u000f\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u0007¢\u0006\u0004\b\u0010\u0010\u0011J4\u0010\u0015\u001a\u00020\u00042%\b\u0002\u0010\u0014\u001a\u001f\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0007¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\b2\b\b\u0003\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"LWr/d$a;", "", "<init>", "()V", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "f", "()Lkotlinx/coroutines/CoroutineExceptionHandler;", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "throwable", "", "onFailed", "onResponseWithError", "childHandleError", "g", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lkotlinx/coroutines/CoroutineExceptionHandler;", "status", "", "handler", "d", "(Lkotlin/jvm/functions/Function1;)Lkotlinx/coroutines/CoroutineExceptionHandler;", "", "errorResId", "k", "(Ljava/lang/Throwable;I)V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class Companion {

        /* JADX INFO: renamed from: Wr.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: CoroutineExceptionHandler.kt */
        @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Wr/d$a$a", "Lkotlin/coroutines/AbstractCoroutineContextElement;", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "Lkotlin/coroutines/CoroutineContext;", "context", "", "exception", "", "handleException", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Throwable;)V", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class C0182a extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
            public final /* synthetic */ Function1 C;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0182a(CoroutineExceptionHandler.a aVar, Function1 function1) {
                super(aVar);
                this.C = function1;
            }

            public void handleException(CoroutineContext context, Throwable exception) {
                Function1 function1 = this.C;
                if (function1 != null) {
                    function1.invoke(exception);
                } else {
                    C1165d.INSTANCE.k(exception, 2132019360);
                }
            }
        }

        /* JADX INFO: renamed from: Wr.d$a$b */
        /* JADX INFO: compiled from: CoroutineExceptionHandler.kt */
        @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Wr/d$a$b", "Lkotlin/coroutines/AbstractCoroutineContextElement;", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "Lkotlin/coroutines/CoroutineContext;", "context", "", "exception", "", "handleException", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Throwable;)V", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class b extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
            public final /* synthetic */ Function1 C;
            public final /* synthetic */ Function1 D;
            public final /* synthetic */ Function1 E;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(CoroutineExceptionHandler.a aVar, Function1 function1, Function1 function12, Function1 function13) {
                super(aVar);
                this.C = function1;
                this.D = function12;
                this.E = function13;
            }

            public void handleException(CoroutineContext context, Throwable exception) {
                if (((Boolean) this.C.invoke(exception)).booleanValue()) {
                    return;
                }
                if (exception instanceof LocoStatusException) {
                    i.d(N.a(d0.c()), (CoroutineContext) null, (O) null, new M(this.D, exception, null), 3, (Object) null);
                    return;
                }
                if (exception instanceof SecretChatException.LocoInsecureSecretChatError) {
                    if (f.a.s2()) {
                        InterfaceC1569i.a.a(C1560c.a.j(), exception, null, 2, null);
                    }
                    i.d(N.a(d0.c()), (CoroutineContext) null, (O) null, new C1166d(this.E, exception, null), 3, (Object) null);
                } else if (exception instanceof Exception) {
                    i.d(N.a(d0.c()), (CoroutineContext) null, (O) null, new C1167e(this.E, exception, null), 3, (Object) null);
                }
            }
        }

        /* JADX INFO: renamed from: Wr.d$a$c, reason: from Kotlin metadata */
        /* JADX INFO: compiled from: ExceptionHandler.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.coroutine.handler.ExceptionHandler$Companion$loco$4$1", f = "ExceptionHandler.kt", l = {}, m = "invokeSuspend")
        public static final class M extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
            public int C;
            public final /* synthetic */ Function1<Throwable, Boolean> D;
            public final /* synthetic */ Throwable E;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public M(Function1<? super Throwable, Boolean> function1, Throwable th, Continuation<? super M> continuation) {
                super(2, continuation);
                this.D = function1;
                this.E = th;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new M(this.D, this.E, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                a.f();
                if (this.C != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
                if (!((Boolean) this.D.invoke(this.E)).booleanValue()) {
                    g.a.n(this.E);
                }
                return Unit.a;
            }

            public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
                return create(m, continuation).invokeSuspend(Unit.a);
            }
        }

        /* JADX INFO: renamed from: Wr.d$a$d, reason: from Kotlin metadata and case insensitive filesystem */
        /* JADX INFO: compiled from: ExceptionHandler.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.coroutine.handler.ExceptionHandler$Companion$loco$4$2", f = "ExceptionHandler.kt", l = {}, m = "invokeSuspend")
        public static final class C1166d extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
            public int C;
            public final /* synthetic */ Function1<Throwable, Boolean> D;
            public final /* synthetic */ Throwable E;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C1166d(Function1<? super Throwable, Boolean> function1, Throwable th, Continuation<? super C1166d> continuation) {
                super(2, continuation);
                this.D = function1;
                this.E = th;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C1166d(this.D, this.E, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                a.f();
                if (this.C != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
                if (!((Boolean) this.D.invoke(this.E)).booleanValue()) {
                    C2635Z.INSTANCE.u0(this.E.c(), EnumC2845c.InsecureSecretChatError);
                }
                return Unit.a;
            }

            public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
                return create(m, continuation).invokeSuspend(Unit.a);
            }
        }

        /* JADX INFO: renamed from: Wr.d$a$e, reason: from Kotlin metadata and case insensitive filesystem */
        /* JADX INFO: compiled from: ExceptionHandler.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.coroutine.handler.ExceptionHandler$Companion$loco$4$3", f = "ExceptionHandler.kt", l = {}, m = "invokeSuspend")
        public static final class C1167e extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
            public int C;
            public final /* synthetic */ Function1<Throwable, Boolean> D;
            public final /* synthetic */ Throwable E;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C1167e(Function1<? super Throwable, Boolean> function1, Throwable th, Continuation<? super C1167e> continuation) {
                super(2, continuation);
                this.D = function1;
                this.E = th;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C1167e(this.D, this.E, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                a.f();
                if (this.C != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
                if (!((Boolean) this.D.invoke(this.E)).booleanValue()) {
                    g.j(false, this.E);
                }
                return Unit.a;
            }

            public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
                return create(m, continuation).invokeSuspend(Unit.a);
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ CoroutineExceptionHandler e(Companion companion, Function1 function1, int i, Object obj) {
            if ((i & 1) != 0) {
                function1 = null;
            }
            return companion.d(function1);
        }

        public static final boolean h(Throwable th) {
            Intrinsics.j(th, "it");
            return false;
        }

        public static final boolean i(Throwable th) {
            Intrinsics.j(th, "it");
            return false;
        }

        public static final boolean j(Throwable th) {
            Intrinsics.j(th, "it");
            return false;
        }

        public static /* synthetic */ void l(Companion companion, Throwable th, int i, int i2, Object obj) {
            if ((i2 & 2) != 0) {
                i = 2132019371;
            }
            companion.k(th, i);
        }

        public final CoroutineExceptionHandler d(Function1<? super Throwable, Unit> handler) {
            return new C0182a(CoroutineExceptionHandler.M0, handler);
        }

        public final CoroutineExceptionHandler f() {
            return g(new Function1() { // from class: Wr.a
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(C1165d.Companion.h((Throwable) obj));
                }
            }, new Function1() { // from class: Wr.b
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(C1165d.Companion.i((Throwable) obj));
                }
            }, new Function1() { // from class: Wr.c
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(C1165d.Companion.j((Throwable) obj));
                }
            });
        }

        public final CoroutineExceptionHandler g(Function1<? super Throwable, Boolean> onFailed, Function1<? super Throwable, Boolean> onResponseWithError, Function1<? super Throwable, Boolean> childHandleError) {
            Intrinsics.j(onFailed, "onFailed");
            Intrinsics.j(onResponseWithError, "onResponseWithError");
            Intrinsics.j(childHandleError, "childHandleError");
            return new b(CoroutineExceptionHandler.M0, childHandleError, onResponseWithError, onFailed);
        }

        public final void k(Throwable throwable, int errorResId) {
            Intrinsics.j(throwable, "throwable");
            try {
                if (throwable instanceof HttpServerError) {
                    String string = new JSONObject(((HttpServerError) throwable).d()).getString("message");
                    Intrinsics.g(string);
                    if (string.length() > 0) {
                        C3093Z.h(string, 0, null, 6, null);
                        return;
                    }
                }
            } catch (JSONException unused) {
            }
            C3093Z.g(errorResId, 0, null, 0L, 14, null);
        }

        public Companion() {
        }
    }
}
