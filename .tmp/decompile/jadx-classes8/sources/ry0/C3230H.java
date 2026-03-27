package ry0;

import IZ.a2;
import Kp.e;
import Kp.h;
import Kp.j;
import Kp.m;
import W40.d;
import android.app.Activity;
import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Looper;
import android.view.Window;
import android.view.WindowManager;
import androidx.lifecycle.B;
import androidx.lifecycle.s;
import androidx.lifecycle.y;
import com.kakao.talk.activity.i;
import com.kakao.talk.core.exception.NonCrashLogException;
import com.kakao.talk.core.ui.widget.TdCircleProgressIndicator;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ry0.A0;
import ry0.C1074K;
import ry0.C1560c;
import ry0.InterfaceC1569i;
import ry0.J0;
import ry0.N;
import ry0.O;
import ry0.d0;

/* JADX INFO: renamed from: sr.H, reason: case insensitive filesystem */
/* JADX INFO: compiled from: WaitingDialog.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001:\u00025@B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\bJ+\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0010\u0010\bJ)\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u0017\u0010\u0018JT\u0010\u001e\u001a\u00020\u00162\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000b\u001a\u00020\n2%\u0010\u001d\u001a!\u0012\u0015\u0012\u0013\u0018\u00010\u001a¢\u0006\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0019H\u0007¢\u0006\u0004\b\u001e\u0010\u001fJE\u0010#\u001a\u00020\u00162\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010 2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!H\u0007¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0016H\u0007¢\u0006\u0004\b%\u0010\u0003J\u0019\u0010&\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u0016H\u0007¢\u0006\u0004\b(\u0010\u0003J\u0019\u0010)\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b)\u0010'J\u0017\u0010+\u001a\u00020\f2\u0006\u0010*\u001a\u00020\u0004H\u0002¢\u0006\u0004\b+\u0010,J\u001f\u0010-\u001a\u00020\u00162\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0006H\u0002¢\u0006\u0004\b-\u0010.J'\u0010/\u001a\u00020\u00162\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b/\u00100J\u000f\u00102\u001a\u000201H\u0002¢\u0006\u0004\b2\u00103R\u0014\u00107\u001a\u0002048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0018\u00109\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u00108R\u001b\u0010?\u001a\u00020:8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>¨\u0006A"}, d2 = {"Lsr/H;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/app/Dialog;", "r", "(Landroid/content/Context;)Landroid/app/Dialog;", "m", "Lsr/H$b;", "theme", "", "cancelable", "t", "(Landroid/content/Context;Lsr/H$b;Z)Landroid/app/Dialog;", "v", "", "statusBarColor", "w", "(Landroid/content/Context;Lsr/H$b;I)Landroid/app/Dialog;", "dialog", "", "z", "(Landroid/app/Dialog;Z)V", "Lkotlin/Function1;", "Landroid/content/DialogInterface;", "Lkotlin/ParameterName;", "name", "cancelListener", "C", "(Landroid/content/Context;ZLsr/H$b;Lkotlin/jvm/functions/Function1;)V", "Landroid/content/DialogInterface$OnCancelListener;", "Landroidx/lifecycle/B;", "lifecycleOwner", "B", "(Landroid/content/Context;ZLsr/H$b;Landroid/content/DialogInterface$OnCancelListener;Landroidx/lifecycle/B;)V", "k", "l", "(Landroid/app/Dialog;)V", "n", "o", "c", "s", "(Landroid/content/Context;)Z", "y", "(Landroid/content/Context;Landroid/app/Dialog;)V", "x", "(Landroid/content/Context;Landroid/app/Dialog;Lsr/H$b;)V", "Lry0/J0;", "p", "()Lry0/J0;", "Ljava/lang/Object;", "b", "Ljava/lang/Object;", "waitingDialogLock", "Landroid/app/Dialog;", "waitingDialog", "LIZ/a2;", "d", "Lkotlin/Lazy;", "q", "()LIZ/a2;", "themeManager", "a", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C3230H {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static Dialog waitingDialog;
    public static final C3230H a = new C3230H();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Object waitingDialogLock = new Object();

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public static final Lazy themeManager = LazyKt__LazyJVMKt.b(new Function0() { // from class: sr.F
        public final Object invoke() {
            return C3230H.H();
        }
    });
    public static final int e = 8;

    /* JADX INFO: renamed from: sr.H$a */
    /* JADX INFO: compiled from: WaitingDialog.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000e\u001a\u00020\r2\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u0018¨\u0006\u001a"}, d2 = {"Lsr/H$a;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/app/ProgressDialog;", "c", "()Landroid/app/ProgressDialog;", "", "message", "", "cancelable", "", "e", "(Ljava/lang/String;Z)V", "d", "()V", "a", "Landroid/content/Context;", "Ljava/lang/Object;", "b", "Ljava/lang/Object;", "initialLoadingDialogLock", "Landroid/app/ProgressDialog;", "initialLoadingDialog", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final Context context;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final Object initialLoadingDialogLock;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public ProgressDialog initialLoadingDialog;

        /* JADX INFO: renamed from: sr.H$a$a, reason: from Kotlin metadata */
        /* JADX INFO: compiled from: WaitingDialog.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.core.ui.widget.dialog.WaitingDialog$InitialProgressDialog$hide$1", f = "WaitingDialog.kt", l = {}, m = "invokeSuspend")
        @SourceDebugExtension
        public static final class M extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
            public int C;

            public M(Continuation<? super M> continuation) {
                super(2, continuation);
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return a.this.new M(continuation);
            }

            public final Object invokeSuspend(Object obj) {
                rx0.a.f();
                if (this.C != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
                try {
                    a.this.c().cancel();
                    Object obj2 = a.this.initialLoadingDialogLock;
                    a aVar = a.this;
                    synchronized (obj2) {
                        aVar.initialLoadingDialog = null;
                        Unit unit = Unit.a;
                    }
                } catch (Exception unused) {
                }
                return Unit.a;
            }

            public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
                return create(m, continuation).invokeSuspend(Unit.a);
            }
        }

        /* JADX INFO: renamed from: sr.H$a$b, reason: from Kotlin metadata and case insensitive filesystem */
        /* JADX INFO: compiled from: WaitingDialog.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.core.ui.widget.dialog.WaitingDialog$InitialProgressDialog$show$1", f = "WaitingDialog.kt", l = {}, m = "invokeSuspend")
        public static final class C3231b extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
            public int C;
            public final /* synthetic */ String E;
            public final /* synthetic */ boolean F;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C3231b(String str, boolean z, Continuation<? super C3231b> continuation) {
                super(2, continuation);
                this.E = str;
                this.F = z;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return a.this.new C3231b(this.E, this.F, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                rx0.a.f();
                if (this.C != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
                ProgressDialog progressDialogC = a.this.c();
                progressDialogC.setMessage(this.E);
                progressDialogC.setCancelable(this.F);
                if (progressDialogC.isShowing()) {
                    return Unit.a;
                }
                try {
                    progressDialogC.show();
                } catch (Exception unused) {
                }
                return Unit.a;
            }

            public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
                return create(m, continuation).invokeSuspend(Unit.a);
            }
        }

        public a(Context context) {
            Intrinsics.j(context, "context");
            this.context = context;
            this.initialLoadingDialogLock = new Object();
        }

        public final ProgressDialog c() {
            synchronized (this.initialLoadingDialogLock) {
                ProgressDialog progressDialog = this.initialLoadingDialog;
                if (progressDialog != null) {
                    Intrinsics.h(progressDialog, "null cannot be cast to non-null type android.app.ProgressDialog");
                    return progressDialog;
                }
                ProgressDialog progressDialog2 = new ProgressDialog(this.context);
                this.initialLoadingDialog = progressDialog2;
                Intrinsics.h(progressDialog2, "null cannot be cast to non-null type android.app.ProgressDialog");
                return progressDialog2;
            }
        }

        public final void d() {
            ry0.i.d(N.a(C3230H.a.p()), (CoroutineContext) null, (O) null, new M(null), 3, (Object) null);
        }

        public final void e(String message, boolean cancelable) {
            ry0.i.d(N.a(C3230H.a.p()), (CoroutineContext) null, (O) null, new C3231b(message, cancelable, null), 3, (Object) null);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: sr.H$b */
    /* JADX INFO: compiled from: WaitingDialog.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lsr/H$b;", "", "<init>", "(Ljava/lang/String;I)V", "Default", "DayOnly", "NightOnly", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ b[] $VALUES;
        public static final b Default = new b("Default", 0);
        public static final b DayOnly = new b("DayOnly", 1);
        public static final b NightOnly = new b("NightOnly", 2);

        private static final /* synthetic */ b[] $values() {
            return new b[]{Default, DayOnly, NightOnly};
        }

        static {
            b[] bVarArr$values = $values();
            $VALUES = bVarArr$values;
            $ENTRIES = EnumEntriesKt.a(bVarArr$values);
        }

        private b(String str, int i) {
        }

        public static EnumEntries<b> getEntries() {
            return $ENTRIES;
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) $VALUES.clone();
        }
    }

    /* JADX INFO: renamed from: sr.H$c */
    /* JADX INFO: compiled from: WaitingDialog.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class c {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[b.values().length];
            try {
                iArr[b.Default.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[b.DayOnly.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[b.NightOnly.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    /* JADX INFO: renamed from: sr.H$d, reason: from Kotlin metadata */
    /* JADX INFO: compiled from: WaitingDialog.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.core.ui.widget.dialog.WaitingDialog$cancelWaitingDialog$1", f = "WaitingDialog.kt", l = {}, m = "invokeSuspend")
    public static final class M extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;

        public M(Continuation<? super M> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new M(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            rx0.a.f();
            if (this.C != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
            try {
                if (C3230H.waitingDialog != null) {
                    synchronized (C3230H.waitingDialogLock) {
                        try {
                            Dialog dialog = C3230H.waitingDialog;
                            if (dialog != null) {
                                dialog.cancel();
                            }
                            C3230H.waitingDialog = null;
                            Unit unit = Unit.a;
                        } finally {
                        }
                    }
                }
            } catch (Exception unused) {
            }
            return Unit.a;
        }

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: sr.H$e, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: WaitingDialog.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.core.ui.widget.dialog.WaitingDialog$cancelWaitingDialog$2", f = "WaitingDialog.kt", l = {}, m = "invokeSuspend")
    public static final class C3232e extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ Dialog D;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3232e(Dialog dialog, Continuation<? super C3232e> continuation) {
            super(2, continuation);
            this.D = dialog;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C3232e(this.D, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            rx0.a.f();
            if (this.C != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
            try {
                Dialog dialog = this.D;
                if (dialog != null) {
                    dialog.cancel();
                }
            } catch (Exception unused) {
            }
            return Unit.a;
        }

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: sr.H$f, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: WaitingDialog.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.core.ui.widget.dialog.WaitingDialog$dismissWaitingDialog$1", f = "WaitingDialog.kt", l = {}, m = "invokeSuspend")
    public static final class C3233f extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;

        public C3233f(Continuation<? super C3233f> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C3233f(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            rx0.a.f();
            if (this.C != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
            try {
                if (C3230H.waitingDialog != null) {
                    synchronized (C3230H.waitingDialogLock) {
                        try {
                            Dialog dialog = C3230H.waitingDialog;
                            if (dialog != null) {
                                dialog.dismiss();
                            }
                            C3230H.waitingDialog = null;
                            Unit unit = Unit.a;
                        } finally {
                        }
                    }
                }
            } catch (Exception unused) {
            }
            return Unit.a;
        }

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: sr.H$g, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: WaitingDialog.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.core.ui.widget.dialog.WaitingDialog$dismissWaitingDialog$2", f = "WaitingDialog.kt", l = {}, m = "invokeSuspend")
    public static final class C3234g extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ Dialog D;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3234g(Dialog dialog, Continuation<? super C3234g> continuation) {
            super(2, continuation);
            this.D = dialog;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C3234g(this.D, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            rx0.a.f();
            if (this.C != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
            try {
                Dialog dialog = this.D;
                if (dialog != null) {
                    dialog.dismiss();
                }
            } catch (Exception unused) {
            }
            return Unit.a;
        }

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: sr.H$h, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: WaitingDialog.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.core.ui.widget.dialog.WaitingDialog$showWaitingDialog$1", f = "WaitingDialog.kt", l = {}, m = "invokeSuspend")
    public static final class C3235h extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ Dialog D;
        public final /* synthetic */ boolean E;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3235h(Dialog dialog, boolean z, Continuation<? super C3235h> continuation) {
            super(2, continuation);
            this.D = dialog;
            this.E = z;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C3235h(this.D, this.E, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            rx0.a.f();
            if (this.C != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
            Dialog dialog = this.D;
            if (dialog != null) {
                dialog.setCancelable(this.E);
                Context context = dialog.getContext();
                Intrinsics.i(context, "getContext(...)");
                C3230H c3230h = C3230H.a;
                if (c3230h.s(context)) {
                    c3230h.y(context, dialog);
                    try {
                        dialog.show();
                    } catch (WindowManager.BadTokenException e) {
                        InterfaceC1569i.a.a(C1560c.a.j(), new NonCrashLogException("Class=" + context.getClass().getName(), e), null, 2, null);
                    }
                }
            }
            return Unit.a;
        }

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: sr.H$i */
    /* JADX INFO: compiled from: WaitingDialog.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"sr/H$i", "Landroidx/lifecycle/y;", "Landroidx/lifecycle/B;", "source", "Landroidx/lifecycle/s$a;", "event", "", "onStateChanged", "(Landroidx/lifecycle/B;Landroidx/lifecycle/s$a;)V", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class i implements y {
        public final /* synthetic */ A0 C;

        public i(A0 a0) {
            this.C = a0;
        }

        public void onStateChanged(B source, s.a event) {
            Intrinsics.j(source, "source");
            Intrinsics.j(event, "event");
            if (event == s.a.ON_DESTROY) {
                A0.a.a(this.C, (CancellationException) null, 1, (Object) null);
                Dialog dialog = C3230H.waitingDialog;
                if (dialog != null) {
                    dialog.cancel();
                }
            }
        }
    }

    /* JADX INFO: renamed from: sr.H$j, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: WaitingDialog.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.core.ui.widget.dialog.WaitingDialog$showWaitingDialog$job$1", f = "WaitingDialog.kt", l = {}, m = "invokeSuspend")
    public static final class C3236j extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ Context D;
        public final /* synthetic */ boolean E;
        public final /* synthetic */ DialogInterface.OnCancelListener F;
        public final /* synthetic */ b G;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3236j(Context context, boolean z, DialogInterface.OnCancelListener onCancelListener, b bVar, Continuation<? super C3236j> continuation) {
            super(2, continuation);
            this.D = context;
            this.E = z;
            this.F = onCancelListener;
            this.G = bVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C3236j(this.D, this.E, this.F, this.G, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            rx0.a.f();
            if (this.C != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
            C3230H c3230h = C3230H.a;
            C3230H.waitingDialog = c3230h.r(this.D);
            Dialog dialog = C3230H.waitingDialog;
            if (dialog != null) {
                boolean z = this.E;
                DialogInterface.OnCancelListener onCancelListener = this.F;
                Context context = this.D;
                b bVar = this.G;
                dialog.setContentView(j.b);
                dialog.setCancelable(z);
                dialog.setOnCancelListener(onCancelListener);
                Context context2 = dialog.getContext();
                Intrinsics.i(context2, "getContext(...)");
                if (c3230h.s(context2)) {
                    Window window = dialog.getWindow();
                    if (window != null && !C1074K.a(window)) {
                        c3230h.y(context, dialog);
                    }
                    c3230h.x(context, dialog, bVar);
                    try {
                        dialog.show();
                    } catch (WindowManager.BadTokenException e) {
                        InterfaceC1569i.a.a(C1560c.a.j(), new NonCrashLogException("DialogClass=" + context2.getClass().getName() + ", ContextClass=" + context.getClass().getName(), e), null, 2, null);
                    }
                }
            }
            return Unit.a;
        }

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    @JvmStatic
    @JvmOverloads
    public static final void A(Context context, boolean z) {
        E(context, z, null, null, null, 28, null);
    }

    @JvmStatic
    @JvmOverloads
    public static final void B(Context context, boolean cancelable, b theme, DialogInterface.OnCancelListener cancelListener, B lifecycleOwner) {
        s lifecycle;
        Intrinsics.j(theme, "theme");
        if (context == null) {
            return;
        }
        k();
        A0 a0D = ry0.i.d(N.a(a.p()), (CoroutineContext) null, (O) null, new C3236j(context, cancelable, cancelListener, theme, null), 3, (Object) null);
        if (lifecycleOwner == null || (lifecycle = lifecycleOwner.getLifecycle()) == null) {
            return;
        }
        lifecycle.c(new i(a0D));
    }

    @JvmStatic
    public static final void C(Context context, boolean cancelable, b theme, final Function1<? super DialogInterface, Unit> cancelListener) {
        Intrinsics.j(theme, "theme");
        E(context, cancelable, theme, new DialogInterface.OnCancelListener() { // from class: sr.G
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                C3230H.G(cancelListener, dialogInterface);
            }
        }, null, 16, null);
    }

    public static /* synthetic */ void D(Dialog dialog, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        z(dialog, z);
    }

    public static /* synthetic */ void E(Context context, boolean z, b bVar, DialogInterface.OnCancelListener onCancelListener, B b2, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        if ((i2 & 4) != 0) {
            bVar = b.Default;
        }
        if ((i2 & 8) != 0) {
            onCancelListener = null;
        }
        if ((i2 & 16) != 0) {
            b2 = null;
        }
        B(context, z, bVar, onCancelListener, b2);
    }

    public static /* synthetic */ void F(Context context, boolean z, b bVar, Function1 function1, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        if ((i2 & 4) != 0) {
            bVar = b.Default;
        }
        C(context, z, bVar, function1);
    }

    public static final void G(Function1 function1, DialogInterface dialogInterface) {
        if (function1 != null) {
            function1.invoke(dialogInterface);
        }
    }

    public static final a2 H() {
        return a2.m.c();
    }

    @JvmStatic
    public static final void k() {
        ry0.i.d(N.a(a.p()), (CoroutineContext) null, (O) null, new M(null), 3, (Object) null);
    }

    @JvmStatic
    public static final void l(Dialog dialog) {
        ry0.i.d(N.a(a.p()), (CoroutineContext) null, (O) null, new C3232e(dialog, null), 3, (Object) null);
    }

    @JvmStatic
    public static final void n() {
        ry0.i.d(N.a(a.p()), (CoroutineContext) null, (O) null, new C3233f(null), 3, (Object) null);
    }

    @JvmStatic
    public static final void o(Dialog dialog) {
        ry0.i.d(N.a(a.p()), (CoroutineContext) null, (O) null, new C3234g(dialog, null), 3, (Object) null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @JvmStatic
    public static final Dialog t(Context context, b theme, boolean cancelable) throws NoWhenBranchMatchedException {
        Intrinsics.j(context, "context");
        Intrinsics.j(theme, "theme");
        C3230H c3230h = a;
        Dialog dialogM = c3230h.m(context);
        dialogM.setContentView(j.b);
        dialogM.setCancelable(cancelable);
        c3230h.y(context, dialogM);
        c3230h.x(context, dialogM, theme);
        return dialogM;
    }

    public static /* synthetic */ Dialog u(Context context, b bVar, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            bVar = b.Default;
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return t(context, bVar, z);
    }

    @JvmStatic
    public static final Dialog v(Context context) {
        Intrinsics.j(context, "context");
        Dialog dialogU = u(context, b.NightOnly, false, 4, null);
        Window window = dialogU.getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(context.getColor(e.a)));
        }
        return dialogU;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @JvmStatic
    public static final Dialog w(Context context, b theme, int statusBarColor) throws NoWhenBranchMatchedException {
        Intrinsics.j(context, "context");
        Intrinsics.j(theme, "theme");
        C3230H c3230h = a;
        Dialog dialogM = c3230h.m(context);
        dialogM.setContentView(j.b);
        Window window = dialogM.getWindow();
        if (window != null) {
            window.setStatusBarColor(D2.b.getColor(context, statusBarColor));
        }
        c3230h.x(context, dialogM, theme);
        return dialogM;
    }

    @JvmStatic
    @JvmOverloads
    public static final void z(Dialog dialog, boolean cancelable) {
        ry0.i.d(N.a(a.p()), (CoroutineContext) null, (O) null, new C3235h(dialog, cancelable, null), 3, (Object) null);
    }

    public final Dialog m(Context context) {
        Dialog dialog = new Dialog(context, m.a);
        Window window = context instanceof Activity ? ((Activity) context).getWindow() : null;
        Window window2 = dialog.getWindow();
        if (window2 != null && window != null) {
            C1074K.c(window2, C1074K.a(window));
            S2.c.c(window2, false, false, 3, null);
        }
        return dialog;
    }

    public final J0 p() {
        return Intrinsics.e(Thread.currentThread(), Looper.getMainLooper().getThread()) ? d0.c().m0() : d0.c();
    }

    public final a2 q() {
        return (a2) themeManager.getValue();
    }

    public final Dialog r(Context context) {
        synchronized (waitingDialogLock) {
            Dialog dialog = waitingDialog;
            if (dialog != null) {
                return dialog;
            }
            Dialog dialogM = a.m(context);
            waitingDialog = dialogM;
            return dialogM;
        }
    }

    public final boolean s(Context c2) {
        Activity activityD = d.d(c2);
        return (activityD == null || activityD.isFinishing() || activityD.isDestroyed()) ? false : true;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void x(Context context, Dialog dialog, b theme) throws NoWhenBranchMatchedException {
        TdCircleProgressIndicator tdCircleProgressIndicator = (TdCircleProgressIndicator) dialog.findViewById(h.n);
        if (theme == b.Default && q().X()) {
            tdCircleProgressIndicator.setIndicatorColor(new int[]{a2.B(q(), context, m00.b.l, 0, (i.a) null, 12, (Object) null)});
            return;
        }
        int i2 = c.a[theme.ordinal()];
        if (i2 == 1) {
            tdCircleProgressIndicator.setIndicatorColor(new int[]{context.getColor(S2.j.l0)});
        } else if (i2 == 2) {
            tdCircleProgressIndicator.setIndicatorColor(new int[]{context.getColor(S2.j.Y0)});
        } else {
            if (i2 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            tdCircleProgressIndicator.setIndicatorColor(new int[]{context.getColor(S2.j.L1)});
        }
    }

    public final void y(Context context, Dialog dialog) {
        Window window;
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity == null || (window = dialog.getWindow()) == null) {
            return;
        }
        window.addFlags(Integer.MIN_VALUE);
        window.setStatusBarColor(D2.b.getColor(context, e.e));
        Window window2 = activity.getWindow();
        if (window2 != null) {
            window.getDecorView().setSystemUiVisibility(window2.getDecorView().getSystemUiVisibility());
        }
    }
}
