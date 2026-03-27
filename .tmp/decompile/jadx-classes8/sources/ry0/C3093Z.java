package ry0;

import Kp.b;
import Kp.c;
import android.annotation.SuppressLint;
import android.content.Context;
import android.widget.Toast;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import rx0.a;
import ry0.N;
import ry0.O;
import ry0.X;
import ry0.d0;
import ry0.i;

/* JADX INFO: renamed from: qr.Z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ToastUtil.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\fJ7\u0010\u0010\u001a\u00020\n2\b\b\u0001\u0010\r\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J-\u0010\u0013\u001a\u00020\n2\b\b\u0001\u0010\u0012\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u0013\u0010\u0014J-\u0010\u0016\u001a\u00020\u00152\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001b\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Lqr/Z;", "", "<init>", "()V", "", "message", "", "length", "Landroid/content/Context;", "context", "", "f", "(Ljava/lang/CharSequence;ILandroid/content/Context;)V", "resId", "", "delay", "d", "(IILandroid/content/Context;J)V", "messageId", "i", "(IILandroid/content/Context;)V", "Landroid/widget/Toast;", "a", "(Ljava/lang/CharSequence;ILandroid/content/Context;)Landroid/widget/Toast;", "Lry0/M;", "b", "Lry0/M;", "coroutineScope", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C3093Z {
    public static final C3093Z a = new C3093Z();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final ry0.M coroutineScope = N.a(d0.c());
    public static final int c = 8;

    /* JADX INFO: renamed from: qr.Z$a, reason: from Kotlin metadata */
    /* JADX INFO: compiled from: ToastUtil.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.core.ui.widget.ToastUtil$show$1", f = "ToastUtil.kt", l = {}, m = "invokeSuspend")
    public static final class M extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ CharSequence D;
        public final /* synthetic */ int E;
        public final /* synthetic */ Context F;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public M(CharSequence charSequence, int i, Context context, Continuation<? super M> continuation) {
            super(2, continuation);
            this.D = charSequence;
            this.E = i;
            this.F = context;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new M(this.D, this.E, this.F, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            a.f();
            if (this.C != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
            C3093Z.a.a(this.D, this.E, this.F).show();
            return Unit.a;
        }

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: qr.Z$b, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: ToastUtil.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.core.ui.widget.ToastUtil$show$2", f = "ToastUtil.kt", l = {51}, m = "invokeSuspend")
    public static final class C3094b extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ long D;
        public final /* synthetic */ String E;
        public final /* synthetic */ int F;
        public final /* synthetic */ Context G;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3094b(long j, String str, int i, Context context, Continuation<? super C3094b> continuation) {
            super(2, continuation);
            this.D = j;
            this.E = str;
            this.F = i;
            this.G = context;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C3094b(this.D, this.E, this.F, this.G, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                long j = this.D;
                this.C = 1;
                if (X.b(j, this) == objF) {
                    return objF;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
            }
            C3093Z.a.a(this.E, this.F, this.G).show();
            return Unit.a;
        }

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    public static /* synthetic */ Toast b(C3093Z c3093z, CharSequence charSequence, int i, Context context, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        if ((i2 & 4) != 0) {
            context = c.b(b.a);
        }
        return c3093z.a(charSequence, i, context);
    }

    @JvmStatic
    @JvmOverloads
    public static final void c(int i) {
        g(i, 0, null, 0L, 14, null);
    }

    @JvmStatic
    @JvmOverloads
    public static final void d(int resId, int length, Context context, long delay) {
        Intrinsics.j(context, "context");
        String string = context.getString(resId);
        Intrinsics.i(string, "getString(...)");
        i.d(coroutineScope, (CoroutineContext) null, (O) null, new C3094b(delay, string, length, context, null), 3, (Object) null);
    }

    @JvmStatic
    @JvmOverloads
    public static final void e(CharSequence charSequence) {
        h(charSequence, 0, null, 6, null);
    }

    @JvmStatic
    @JvmOverloads
    public static final void f(CharSequence message, int length, Context context) {
        Intrinsics.j(context, "context");
        i.d(coroutineScope, (CoroutineContext) null, (O) null, new M(message, length, context, null), 3, (Object) null);
    }

    public static /* synthetic */ void g(int i, int i2, Context context, long j, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i2 = 0;
        }
        if ((i3 & 4) != 0) {
            context = c.b(b.a);
        }
        if ((i3 & 8) != 0) {
            j = 0;
        }
        d(i, i2, context, j);
    }

    public static /* synthetic */ void h(CharSequence charSequence, int i, Context context, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        if ((i2 & 4) != 0) {
            context = c.b(b.a);
        }
        f(charSequence, i, context);
    }

    public static /* synthetic */ void j(C3093Z c3093z, int i, int i2, Context context, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i2 = 0;
        }
        if ((i3 & 4) != 0) {
            context = c.b(b.a);
        }
        c3093z.i(i, i2, context);
    }

    @SuppressLint({"ShowToast"})
    public final Toast a(CharSequence message, int length, Context context) {
        Intrinsics.j(context, "context");
        Toast toastMakeText = Toast.makeText(context, message, length);
        Intrinsics.i(toastMakeText, "makeText(...)");
        return toastMakeText;
    }

    public final void i(int messageId, int length, Context context) {
        Intrinsics.j(context, "context");
        String string = context.getString(messageId);
        Intrinsics.i(string, "getString(...)");
        a(string, length, context).show();
    }
}
