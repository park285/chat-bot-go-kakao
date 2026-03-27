package h3;

import c3.h;
import h3.c;
import h3.f;
import h3.j;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ry0.A0;
import ry0.N;
import ry0.V0;
import ry0.d0;
import uy0.M;
import uy0.g;
import uy0.i;

/* JADX INFO: renamed from: or.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: TdDebugPreferenceType.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0001\u0010\u0002\u001a;\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00000\t2\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00000\u00062\u0006\u0010\b\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a'\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e\"\b\b\u0000\u0010\r*\u00020\f*\b\u0012\u0004\u0012\u00028\u00000\t¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"", "c", "()Z", "Lc3/h;", "Lh3/f;", "dataStore", "Lh3/f$a;", "key", "defaultValue", "LZ40/a;", "b", "(Lc3/h;Lh3/f$a;Z)LZ40/a;", "", "T", "Luy0/g;", "d", "(LZ40/a;)Luy0/g;", "ui_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class C3037c {

    /* JADX INFO: renamed from: or.c$a */
    /* JADX INFO: compiled from: TdDebugPreferenceType.kt */
    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0004H\u0096@¢\u0006\u0004\b\u0007\u0010\bJ\u0016\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\tH\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bR \u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0015\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"or/c$a", "LZ40/a;", "", "value", "", "d", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "b", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Luy0/g;", "invoke", "()Luy0/g;", "Lh3/f$a;", "a", "Lh3/f$a;", "getKey", "()Lh3/f$a;", "key", "Z", "c", "()Ljava/lang/Boolean;", "defaultValue", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class a implements Z40.a<Boolean> {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final f.a<Boolean> key;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final boolean defaultValue;
        public final /* synthetic */ f.a<Boolean> c;
        public final /* synthetic */ boolean d;
        public final /* synthetic */ c3.h<f> e;

        /* JADX INFO: renamed from: or.c$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: SafeCollector.common.kt */
        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Luy0/g;", "Luy0/h;", "collector", "", "collect", "(Luy0/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class C0452a implements g<Boolean> {
            public final /* synthetic */ g C;
            public final /* synthetic */ a D;

            /* JADX INFO: renamed from: or.c$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            @SourceDebugExtension
            public static final class C0453a<T> implements uy0.h {
                public final /* synthetic */ uy0.h C;
                public final /* synthetic */ a D;

                /* JADX INFO: renamed from: or.c$a$a$a$a, reason: collision with other inner class name */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                @DebugMetadata(c = "com.kakao.talk.core.ui.debug.TdDebugPreferenceTypeKt$debugBooleanPreference$1$invoke$$inlined$map$1$2", f = "TdDebugPreferenceType.kt", l = {50}, m = "emit")
                public static final class C0454a extends ContinuationImpl {
                    public /* synthetic */ Object C;
                    public int D;

                    public C0454a(Continuation continuation) {
                        super(continuation);
                    }

                    public final Object invokeSuspend(Object obj) {
                        this.C = obj;
                        this.D |= Integer.MIN_VALUE;
                        return C0453a.this.emit(null, this);
                    }
                }

                public C0453a(uy0.h hVar, a aVar) {
                    this.C = hVar;
                    this.D = aVar;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                    /*
                        r4 = this;
                        boolean r0 = r6 instanceof h3.C3037c.a.C0452a.C0453a.C0454a
                        if (r0 == 0) goto L13
                        r0 = r6
                        or.c$a$a$a$a r0 = (h3.C3037c.a.C0452a.C0453a.C0454a) r0
                        int r1 = r0.D
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.D = r1
                        goto L18
                    L13:
                        or.c$a$a$a$a r0 = new or.c$a$a$a$a
                        r0.<init>(r6)
                    L18:
                        java.lang.Object r6 = r0.C
                        java.lang.Object r1 = rx0.a.f()
                        int r2 = r0.D
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.b(r6)
                        goto L47
                    L29:
                        java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                        java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                        r4.<init>(r5)
                        throw r4
                    L31:
                        kotlin.ResultKt.b(r6)
                        uy0.h r6 = r4.C
                        h3.f r5 = (h3.f) r5
                        or.c$a r4 = r4.D
                        java.lang.Object r4 = Z40.d.e(r5, r4)
                        r0.D = r3
                        java.lang.Object r4 = r6.emit(r4, r0)
                        if (r4 != r1) goto L47
                        return r1
                    L47:
                        kotlin.Unit r4 = kotlin.Unit.a
                        return r4
                    */
                    throw new UnsupportedOperationException("Method not decompiled: h3.C3037c.a.C0452a.C0453a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            public C0452a(g gVar, a aVar) {
                this.C = gVar;
                this.D = aVar;
            }

            public Object collect(uy0.h hVar, Continuation continuation) {
                Object objCollect = this.C.collect(new C0453a(hVar, this.D), continuation);
                return objCollect == rx0.a.f() ? objCollect : Unit.a;
            }
        }

        /* JADX INFO: renamed from: or.c$a$b, reason: from Kotlin metadata */
        /* JADX INFO: compiled from: TdDebugPreferenceType.kt */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Luy0/h;", "", "", "<anonymous>", "(Luy0/h;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.core.ui.debug.TdDebugPreferenceTypeKt$debugBooleanPreference$1$invoke$2", f = "TdDebugPreferenceType.kt", l = {49}, m = "invokeSuspend")
        public static final class h extends SuspendLambda implements Function2<uy0.h<? super Boolean>, Continuation<? super Unit>, Object> {
            public int C;
            public /* synthetic */ Object D;
            public final /* synthetic */ boolean E;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public h(boolean z, Continuation<? super h> continuation) {
                super(2, continuation);
                this.E = z;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                h hVar = new h(this.E, continuation);
                hVar.D = obj;
                return hVar;
            }

            public final Object invokeSuspend(Object obj) {
                Object objF = rx0.a.f();
                int i = this.C;
                if (i == 0) {
                    ResultKt.b(obj);
                    uy0.h hVar = (uy0.h) this.D;
                    Boolean boolA = Boxing.a(this.E);
                    this.C = 1;
                    if (hVar.emit(boolA, this) == objF) {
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

            public final Object invoke(uy0.h<? super Boolean> hVar, Continuation<? super Unit> continuation) {
                return create(hVar, continuation).invokeSuspend(Unit.a);
            }
        }

        /* JADX INFO: renamed from: or.c$a$c, reason: collision with other inner class name */
        /* JADX INFO: compiled from: TdDebugPreferenceType.kt */
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lh3/c;", "it", "", "<anonymous>", "(Lh3/c;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.core.ui.debug.TdDebugPreferenceTypeKt$debugBooleanPreference$1$remove$2", f = "TdDebugPreferenceType.kt", l = {}, m = "invokeSuspend")
        public static final class C0455c extends SuspendLambda implements Function2<c, Continuation<? super Unit>, Object> {
            public int C;
            public /* synthetic */ Object D;
            public final /* synthetic */ f.a<Boolean> E;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0455c(f.a<Boolean> aVar, Continuation<? super C0455c> continuation) {
                super(2, continuation);
                this.E = aVar;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C0455c c0455c = new C0455c(this.E, continuation);
                c0455c.D = obj;
                return c0455c;
            }

            public final Object invoke(c cVar, Continuation<? super Unit> continuation) {
                return create(cVar, continuation).invokeSuspend(Unit.a);
            }

            public final Object invokeSuspend(Object obj) {
                rx0.a.f();
                if (this.C != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
                ((c) this.D).j(this.E);
                return Unit.a;
            }
        }

        /* JADX INFO: renamed from: or.c$a$d, reason: from Kotlin metadata and collision with other inner class name */
        /* JADX INFO: compiled from: TdDebugPreferenceType.kt */
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lh3/c;", "it", "", "<anonymous>", "(Lh3/c;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.core.ui.debug.TdDebugPreferenceTypeKt$debugBooleanPreference$1$set$2", f = "TdDebugPreferenceType.kt", l = {}, m = "invokeSuspend")
        public static final class C0456d extends SuspendLambda implements Function2<c, Continuation<? super Unit>, Object> {
            public int C;
            public /* synthetic */ Object D;
            public final /* synthetic */ f.a<Boolean> E;
            public final /* synthetic */ boolean F;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0456d(f.a<Boolean> aVar, boolean z, Continuation<? super C0456d> continuation) {
                super(2, continuation);
                this.E = aVar;
                this.F = z;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C0456d c0456d = new C0456d(this.E, this.F, continuation);
                c0456d.D = obj;
                return c0456d;
            }

            public final Object invoke(c cVar, Continuation<? super Unit> continuation) {
                return create(cVar, continuation).invokeSuspend(Unit.a);
            }

            public final Object invokeSuspend(Object obj) {
                rx0.a.f();
                if (this.C != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
                ((c) this.D).k(this.E, Boxing.a(this.F));
                return Unit.a;
            }
        }

        public a(f.a<Boolean> aVar, boolean z, c3.h<f> hVar) {
            this.c = aVar;
            this.d = z;
            this.e = hVar;
            this.key = aVar;
            this.defaultValue = z;
        }

        public Object b(Continuation<? super Unit> continuation) {
            c3.h<f> hVar;
            if (!C3037c.c() || (hVar = this.e) == null) {
                return Unit.a;
            }
            Object objA = j.a(hVar, new C0455c(this.c, null), continuation);
            return objA == rx0.a.f() ? objA : Unit.a;
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Boolean a() {
            return Boolean.valueOf(this.defaultValue);
        }

        public Object d(boolean z, Continuation<? super Unit> continuation) {
            c3.h<f> hVar;
            if (!C3037c.c() || (hVar = this.e) == null) {
                return Unit.a;
            }
            Object objA = j.a(hVar, new C0456d(this.c, z, null), continuation);
            return objA == rx0.a.f() ? objA : Unit.a;
        }

        public f.a<Boolean> getKey() {
            return this.key;
        }

        public g<Boolean> invoke() {
            c3.h<f> hVar;
            return (!C3037c.c() || (hVar = this.e) == null) ? i.R(new h(this.d, null)) : i.v(new C0452a(hVar.getData(), this));
        }

        public /* bridge */ /* synthetic */ Object set(Object obj, Continuation continuation) {
            return d(((Boolean) obj).booleanValue(), continuation);
        }
    }

    public static final Z40.a<Boolean> b(h<f> hVar, f.a<Boolean> aVar, boolean z) {
        Intrinsics.j(aVar, "key");
        return new a(aVar, z, hVar);
    }

    public static final boolean c() {
        return false;
    }

    public static final <T> g<T> d(Z40.a<T> aVar) {
        Intrinsics.j(aVar, "<this>");
        return i.o0(aVar.invoke(), N.a(V0.b((A0) null, 1, (Object) null).plus(d0.b())), M.a.c(), 1);
    }
}
