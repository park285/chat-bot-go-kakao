package ry0;

import Kp.d;
import Xq.y2;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import rx0.a;
import uy0.g;
import uy0.i;

/* JADX INFO: renamed from: Mp.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Activity.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u0007\u0010\bR\u001e\u0010\f\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\f\n\u0004\b\t\u0010\n\u0012\u0004\b\u000b\u0010\u0003R\u0018\u0010\u000f\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048F¢\u0006\f\u0012\u0004\b\u0012\u0010\u0003\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0014\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\t\u0010\u0013¨\u0006\u0015"}, d2 = {"LMp/a;", "", "<init>", "()V", "", "screenMode", "", "c", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "b", "Ljava/lang/Integer;", "getCachedScreenMode$annotations", "cachedScreenMode", "", "Ljava/lang/Boolean;", "cachedIsCbtFadeTransitionEnabled", "a", "()I", "getScreenMode$annotations", "()Z", "isCbtFadeTransitionEnabled", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C0803a {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static Integer cachedScreenMode;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static Boolean cachedIsCbtFadeTransitionEnabled;
    public static final C0803a a = new C0803a();
    public static final int d = 8;

    /* JADX INFO: renamed from: Mp.a$a, reason: from Kotlin metadata */
    /* JADX INFO: compiled from: Activity.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)Z"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.core.activity.ActivityConfiguration$isCbtFadeTransitionEnabled$1$loadedIsCbtFadeTransitionEnabled$1", f = "Activity.kt", l = {47}, m = "invokeSuspend")
    public static final class M extends SuspendLambda implements Function2<ry0.M, Continuation<? super Boolean>, Object> {
        public int C;

        public M(Continuation<? super M> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new M(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = a.f();
            int i = this.C;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
                return obj;
            }
            ResultKt.b(obj);
            g gVarInvoke = h3.c.a.A().invoke();
            this.C = 1;
            Object objG = i.G(gVarInvoke, this);
            return objG == objF ? objF : objG;
        }

        public final Object invoke(ry0.M m, Continuation<? super Boolean> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: Mp.a$b, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: Activity.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)I"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.core.activity.ActivityConfiguration$screenMode$1$loadedScreenMode$1", f = "Activity.kt", l = {26}, m = "invokeSuspend")
    public static final class C0804b extends SuspendLambda implements Function2<ry0.M, Continuation<? super Integer>, Object> {
        public int C;

        public C0804b(Continuation<? super C0804b> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C0804b(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                g gVarInvoke = y2.C.L().w().invoke();
                this.C = 1;
                obj = i.G(gVarInvoke, this);
                if (obj == objF) {
                    return objF;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
            }
            Integer num = (Integer) obj;
            return Boxing.d(num != null ? num.intValue() : 0);
        }

        public final Object invoke(ry0.M m, Continuation<? super Integer> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: Mp.a$c */
    /* JADX INFO: compiled from: Activity.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.activity.ActivityConfiguration", f = "Activity.kt", l = {35}, m = "setScreenMode")
    public static final class c extends ContinuationImpl {
        public Object C;
        public int D;
        public /* synthetic */ Object E;
        public int G;

        public c(Continuation<? super c> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.E = obj;
            this.G |= Integer.MIN_VALUE;
            return C0803a.this.c(0, this);
        }
    }

    public final int a() {
        Integer num = cachedScreenMode;
        if (num != null) {
            return num.intValue();
        }
        int iIntValue = ((Number) i.f((CoroutineContext) null, new C0804b(null), 1, (Object) null)).intValue();
        cachedScreenMode = Integer.valueOf(iIntValue);
        return iIntValue;
    }

    public final boolean b() {
        Boolean bool = cachedIsCbtFadeTransitionEnabled;
        if (bool != null) {
            return bool.booleanValue();
        }
        boolean zBooleanValue = d.INSTANCE.a() != d.Cbt ? false : ((Boolean) i.f((CoroutineContext) null, new M(null), 1, (Object) null)).booleanValue();
        cachedIsCbtFadeTransitionEnabled = Boolean.valueOf(zBooleanValue);
        return zBooleanValue;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(int r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof ry0.C0803a.c
            if (r0 == 0) goto L13
            r0 = r6
            Mp.a$c r0 = (ry0.C0803a.c) r0
            int r1 = r0.G
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.G = r1
            goto L18
        L13:
            Mp.a$c r0 = new Mp.a$c
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.E
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.G
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            int r5 = r0.D
            java.lang.Object r4 = r0.C
            Mp.a r4 = (ry0.C0803a) r4
            kotlin.ResultKt.b(r6)
            goto L55
        L2f:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L37:
            kotlin.ResultKt.b(r6)
            Xq.y2 r6 = Xq.y2.C
            Xq.l2 r6 = r6.L()
            Z40.b r6 = r6.w()
            java.lang.Integer r2 = kotlin.coroutines.jvm.internal.Boxing.d(r5)
            r0.C = r4
            r0.D = r5
            r0.G = r3
            java.lang.Object r4 = r6.set(r2, r0)
            if (r4 != r1) goto L55
            return r1
        L55:
            java.lang.Integer r4 = kotlin.coroutines.jvm.internal.Boxing.d(r5)
            ry0.C0803a.cachedScreenMode = r4
            kotlin.Unit r4 = kotlin.Unit.a
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: ry0.C0803a.c(int, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
