package ry0;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import retrofit2.d;
import retrofit2.w;
import ry0.M;
import ry0.d0;
import ry0.i;
import ry0.p;

/* JADX INFO: renamed from: n90.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PayOAuthExtensions.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a&\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0080@¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"T", "Lretrofit2/d;", "Lretrofit2/w;", "a", "(Lretrofit2/d;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sdk_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class C2991b {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: n90.b$a */
    /* JADX INFO: compiled from: PayOAuthExtensions.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Lry0/M;", "Lretrofit2/w;", "<anonymous>", "(Lry0/M;)Lretrofit2/w;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakaopay.account.sdk.login.PayOAuthExtensionsKt$suspendExecute$2", f = "PayOAuthExtensions.kt", l = {47}, m = "invokeSuspend")
    @SourceDebugExtension
    public static final class a<T> extends SuspendLambda implements Function2<M, Continuation<? super w<T>>, Object> {
        public Object C;
        public int D;
        public final /* synthetic */ d<T> E;

        /* JADX INFO: renamed from: n90.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: PayOAuthExtensions.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class C0443a implements Function1<Throwable, Unit> {
            public final /* synthetic */ d<T> C;

            public C0443a(d<T> dVar) {
                this.C = dVar;
            }

            public final void a(Throwable th) {
                this.C.cancel();
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((Throwable) obj);
                return Unit.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(d<T> dVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.E = dVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.E, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objB;
            Object objF = rx0.a.f();
            int i = this.D;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
                return obj;
            }
            ResultKt.b(obj);
            d<T> dVar = this.E;
            this.C = dVar;
            this.D = 1;
            p pVar = new p(IntrinsicsKt__IntrinsicsJvmKt.c(this), 1);
            pVar.A();
            pVar.P(new C0443a(dVar));
            try {
                Result.Companion companion = Result.D;
                objB = Result.b(dVar.execute());
            } catch (Throwable th) {
                Result.Companion companion2 = Result.D;
                objB = Result.b(ResultKt.a(th));
            }
            if (Result.h(objB)) {
                pVar.resumeWith(Result.b((w) objB));
            }
            Throwable thE = Result.e(objB);
            if (thE != null) {
                pVar.resumeWith(Result.b(ResultKt.a(thE)));
            }
            Object objT = pVar.t();
            if (objT == rx0.a.f()) {
                DebugProbesKt.c(this);
            }
            return objT == objF ? objF : objT;
        }

        public final Object invoke(M m, Continuation<? super w<T>> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    public static final <T> Object a(d<T> dVar, Continuation<? super w<T>> continuation) {
        return i.g(d0.b(), new a(dVar, null), continuation);
    }
}
