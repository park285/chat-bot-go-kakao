package ry0;

import Tp.a;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Handler;
import com.kakao.talk.loco.exception.LocoStatusException;
import com.kakao.talk.loco.net.exception.LocoException;
import com.kakao.talk.openlink.exception.IllegalOpenLinkUrlException;
import com.kakao.talk.util.IntentUtils;
import eA.C1930a;
import java.util.concurrent.ExecutionException;
import jp.EnumC2843a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import r50.j;
import ry0.A;
import ry0.A0;
import ry0.C0667g;
import ry0.C1165d;
import ry0.C2603J0;
import ry0.C2730t;
import ry0.C3093Z;
import ry0.N;
import ry0.O;
import ry0.V0;
import ry0.d0;
import ry0.i;
import sP.s;

/* JADX INFO: renamed from: Fp.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChatAsynchronousConnectable.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u00162\u00020\u0001:\u0001\u000bB\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0015\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0017"}, d2 = {"LFp/g;", "LFp/a;", "Landroid/content/Intent;", "intent", "<init>", "(Landroid/content/Intent;)V", "Landroid/content/Context;", "context", "LsP/s;", "chain", "", "a", "(Landroid/content/Context;LsP/s;)V", "Landroid/content/Intent;", "i", "()Landroid/content/Intent;", "Lry0/A;", "b", "Lry0/A;", "getJob", "()Lry0/A;", "job", "c", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C0667g implements InterfaceC0661a {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int d = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Intent intent;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final A job;

    /* JADX INFO: renamed from: Fp.g$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ChatAsynchronousConnectable.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"LFp/g$a;", "", "<init>", "()V", "Landroid/content/Intent;", "intent", "", "a", "(Landroid/content/Intent;)Z", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean a(Intent intent) {
            Intrinsics.j(intent, "intent");
            Uri data = intent.getData();
            if (data == null) {
                return false;
            }
            return Intrinsics.e(data.getScheme(), "kakaotalk") && Intrinsics.e(data.getHost(), "chat");
        }

        public Companion() {
        }
    }

    /* JADX INFO: renamed from: Fp.g$b, reason: from Kotlin metadata */
    /* JADX INFO: compiled from: ChatAsynchronousConnectable.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.connection.ChatAsynchronousConnectable$executeAndRedirect$4", f = "ChatAsynchronousConnectable.kt", l = {52}, m = "invokeSuspend")
    public static final class M extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public long C;
        public int D;
        public final /* synthetic */ Context F;
        public final /* synthetic */ s G;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public M(Context context, s sVar, Continuation<? super M> continuation) {
            super(2, continuation);
            this.F = context;
            this.G = sVar;
        }

        public static final void b(Context context, Intent intent) {
            context.startActivity(intent);
            a.a.b(new C1930a(2));
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C0667g.this.new M(this.F, this.G, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.kakao.talk.loco.exception.LocoStatusException */
        /* JADX INFO: Thrown type has an unknown type hierarchy: com.kakao.talk.loco.net.exception.LocoException */
        public final Object invokeSuspend(Object obj) throws ExecutionException, LocoStatusException, LocoException, InterruptedException {
            M m;
            long j;
            Object objF = rx0.a.f();
            int i = this.D;
            if (i == 0) {
                ResultKt.b(obj);
                Uri data = C0667g.this.getIntent().getData();
                long jD = j.d(data != null ? data.getQueryParameter("id") : null, 0L);
                C2603J0 c2603j0J = C2603J0.INSTANCE.j();
                this.C = jD;
                this.D = 1;
                m = this;
                obj = C2603J0.k0(c2603j0J, jD, false, m, 2, null);
                if (obj == objF) {
                    return objF;
                }
                j = jD;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                long j2 = this.C;
                ResultKt.b(obj);
                m = this;
                j = j2;
            }
            if (((C2730t) obj) == null) {
                throw new IllegalStateException("not found chat");
            }
            final Intent intentH = IntentUtils.b.a.h(IntentUtils.b.a, m.F, j, (EnumC2843a) null, false, 12, (Object) null);
            m.G.q(2);
            Handler handler = new Handler(m.F.getMainLooper());
            final Context context = m.F;
            handler.post(new Runnable() { // from class: Fp.h
                @Override // java.lang.Runnable
                public final void run() {
                    C0667g.M.b(context, intentH);
                }
            });
            return Unit.a;
        }

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    public C0667g(Intent intent) {
        Intrinsics.j(intent, "intent");
        this.intent = intent;
        this.job = V0.b((A0) null, 1, (Object) null);
    }

    public static final boolean f(Throwable th) {
        Intrinsics.j(th, "it");
        return true;
    }

    public static final boolean g(Throwable th) {
        Intrinsics.j(th, "it");
        return true;
    }

    public static final boolean h(s sVar, Throwable th) {
        Intrinsics.j(th, "throwable");
        sVar.r(1, th);
        if (th instanceof LocoStatusException) {
            LocoStatusException locoStatusException = (LocoStatusException) th;
            String message = locoStatusException.getMessage();
            if (message != null && !StringsKt__StringsKt.z0(message)) {
                C3093Z.h(locoStatusException.getMessage(), 1, null, 4, null);
            }
            return true;
        }
        if (!(th instanceof IllegalOpenLinkUrlException)) {
            return false;
        }
        String message2 = th.getMessage();
        if (message2 != null && !StringsKt__StringsKt.z0(message2)) {
            C3093Z.h(th.getMessage(), 1, null, 4, null);
        }
        return true;
    }

    @Override // ry0.InterfaceC0661a
    public void a(Context context, final s chain) {
        Intrinsics.j(context, "context");
        Intrinsics.j(chain, "chain");
        chain.q(0);
        i.d(N.a(d0.b().plus(this.job)), C1165d.INSTANCE.g(new Function1() { // from class: Fp.d
            public final Object invoke(Object obj) {
                return Boolean.valueOf(C0667g.f((Throwable) obj));
            }
        }, new Function1() { // from class: Fp.e
            public final Object invoke(Object obj) {
                return Boolean.valueOf(C0667g.g((Throwable) obj));
            }
        }, new Function1() { // from class: Fp.f
            public final Object invoke(Object obj) {
                return Boolean.valueOf(C0667g.h(chain, (Throwable) obj));
            }
        }), (O) null, new M(context, chain, null), 2, (Object) null);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final Intent getIntent() {
        return this.intent;
    }
}
