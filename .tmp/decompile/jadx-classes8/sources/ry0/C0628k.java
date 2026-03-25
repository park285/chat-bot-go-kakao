package ry0;

import androidx.lifecycle.C;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.ProcessLifecycleOwner;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import ry0.O;
import ry0.i;
import uy0.B;
import uy0.G;
import uy0.I;

/* JADX INFO: renamed from: Ep.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CommerceLifecycleManager.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001:\u0002\u0006\u001aB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0003R\u0014\u0010\n\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0016\u0010\u000e\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\rR\u001c\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u001f\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001b"}, d2 = {"LEp/k;", "Landroidx/lifecycle/DefaultLifecycleObserver;", "<init>", "()V", "", "d", "b", "LEp/k$a;", "D", "LEp/k$a;", "commerceLifeCycleObserver", "", "E", "Z", "initialized", "Luy0/B;", "LEp/k$b;", "F", "Luy0/B;", "_lifeCycleEvent", "Luy0/G;", "G", "Luy0/G;", "c", "()Luy0/G;", "lifeCycleEvent", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C0628k implements DefaultLifecycleObserver {
    public static final C0628k C = new C0628k();

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public static final a commerceLifeCycleObserver = new a();

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public static boolean initialized;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public static final B<b> _lifeCycleEvent;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    public static final G<b> lifeCycleEvent;
    public static final int H;

    /* JADX INFO: renamed from: Ep.k$a */
    /* JADX INFO: compiled from: CommerceLifecycleManager.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"LEp/k$a;", "Landroidx/lifecycle/DefaultLifecycleObserver;", "<init>", "()V", "Landroidx/lifecycle/B;", "owner", "", "onStart", "(Landroidx/lifecycle/B;)V", "onStop", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a implements DefaultLifecycleObserver {

        /* JADX INFO: renamed from: Ep.k$a$a, reason: from Kotlin metadata */
        /* JADX INFO: compiled from: CommerceLifecycleManager.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.commerce.util.CommerceLifecycleManager$CommerceLifeCycleObserver$onStart$1", f = "CommerceLifecycleManager.kt", l = {48}, m = "invokeSuspend")
        public static final class M extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
            public int C;

            public M(Continuation<? super M> continuation) {
                super(2, continuation);
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new M(continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object objF = rx0.a.f();
                int i = this.C;
                if (i == 0) {
                    ResultKt.b(obj);
                    B b = C0628k._lifeCycleEvent;
                    b bVar = b.ON_START;
                    this.C = 1;
                    if (b.emit(bVar, this) == objF) {
                        return objF;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.b(obj);
                }
                return Unit.a;
            }

            public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
                return create(m, continuation).invokeSuspend(Unit.a);
            }
        }

        /* JADX INFO: renamed from: Ep.k$a$b, reason: from Kotlin metadata and case insensitive filesystem */
        /* JADX INFO: compiled from: CommerceLifecycleManager.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.commerce.util.CommerceLifecycleManager$CommerceLifeCycleObserver$onStop$1", f = "CommerceLifecycleManager.kt", l = {55}, m = "invokeSuspend")
        public static final class C0629b extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
            public int C;

            public C0629b(Continuation<? super C0629b> continuation) {
                super(2, continuation);
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0629b(continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object objF = rx0.a.f();
                int i = this.C;
                if (i == 0) {
                    ResultKt.b(obj);
                    B b = C0628k._lifeCycleEvent;
                    b bVar = b.ON_STOP;
                    this.C = 1;
                    if (b.emit(bVar, this) == objF) {
                        return objF;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.b(obj);
                }
                return Unit.a;
            }

            public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
                return create(m, continuation).invokeSuspend(Unit.a);
            }
        }

        public void onStart(androidx.lifecycle.B owner) {
            Intrinsics.j(owner, "owner");
            super.onStart(owner);
            i.d(C.a(owner), (CoroutineContext) null, (O) null, new M(null), 3, (Object) null);
        }

        public void onStop(androidx.lifecycle.B owner) {
            Intrinsics.j(owner, "owner");
            super.onStop(owner);
            i.d(C.a(owner), (CoroutineContext) null, (O) null, new C0629b(null), 3, (Object) null);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: Ep.k$b */
    /* JADX INFO: compiled from: CommerceLifecycleManager.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"LEp/k$b;", "", "<init>", "(Ljava/lang/String;I)V", "ON_START", "ON_STOP", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ b[] $VALUES;
        public static final b ON_START = new b("ON_START", 0);
        public static final b ON_STOP = new b("ON_STOP", 1);

        private static final /* synthetic */ b[] $values() {
            return new b[]{ON_START, ON_STOP};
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

    static {
        B<b> b2 = I.b(0, 0, (ty0.a) null, 7, (Object) null);
        _lifeCycleEvent = b2;
        lifeCycleEvent = uy0.i.c(b2);
        H = 8;
    }

    @JvmStatic
    public static final void b() {
        if (initialized) {
            ProcessLifecycleOwner.K.a().getLifecycle().g(commerceLifeCycleObserver);
        }
        initialized = false;
    }

    @JvmStatic
    public static final void d() {
        if (!initialized) {
            ProcessLifecycleOwner.K.a().getLifecycle().c(commerceLifeCycleObserver);
        }
        initialized = true;
    }

    public final G<b> c() {
        return lifeCycleEvent;
    }
}
