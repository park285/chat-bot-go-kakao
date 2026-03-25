package h3;

import c3.h;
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
import uy0.g;
import uy0.i;

/* JADX INFO: compiled from: CbtPreferenceType.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0001\u0010\u0002\u001a;\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00000\t2\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00000\u00062\u0006\u0010\b\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a3\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\f0\r2\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\f0\u0006H\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a;\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\f0\t2\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\f0\u00062\u0006\u0010\b\u001a\u00020\fH\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a;\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\t2\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00120\u00062\u0006\u0010\b\u001a\u00020\u0012H\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001a;\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\t2\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00150\u00062\u0006\u0010\b\u001a\u00020\u0015H\u0000¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"", "g", "()Z", "Lc3/h;", "Lh3/f;", "dataStore", "Lh3/f$a;", "key", "defaultValue", "LZ40/a;", "b", "(Lc3/h;Lh3/f$a;Z)LZ40/a;", "", "LZ40/b;", "f", "(Lc3/h;Lh3/f$a;)LZ40/b;", "e", "(Lc3/h;Lh3/f$a;Ljava/lang/String;)LZ40/a;", "", "c", "(Lc3/h;Lh3/f$a;I)LZ40/a;", "", "d", "(Lc3/h;Lh3/f$a;J)LZ40/a;", "core_realRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class a {

    /* JADX INFO: renamed from: Sq.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CbtPreferenceType.kt */
    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0004H\u0096@¢\u0006\u0004\b\u0007\u0010\bJ\u0016\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\tH\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bR \u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0015\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Sq/a$a", "LZ40/a;", "", "value", "", "d", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "b", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Luy0/g;", "invoke", "()Luy0/g;", "Lh3/f$a;", "a", "Lh3/f$a;", "getKey", "()Lh3/f$a;", "key", "Z", "c", "()Ljava/lang/Boolean;", "defaultValue", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class C0139a implements Z40.a<Boolean> {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final f.a<Boolean> key;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final boolean defaultValue;
        public final /* synthetic */ f.a<Boolean> c;
        public final /* synthetic */ boolean d;
        public final /* synthetic */ c3.h<f> e;

        /* JADX INFO: renamed from: Sq.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: SafeCollector.common.kt */
        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Luy0/g;", "Luy0/h;", "collector", "", "collect", "(Luy0/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class C0140a implements g<Boolean> {
            public final /* synthetic */ g C;
            public final /* synthetic */ C0139a D;

            /* JADX INFO: renamed from: Sq.a$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            @SourceDebugExtension
            public static final class C0141a<T> implements uy0.h {
                public final /* synthetic */ uy0.h C;
                public final /* synthetic */ C0139a D;

                /* JADX INFO: renamed from: Sq.a$a$a$a$a, reason: collision with other inner class name */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                @DebugMetadata(c = "com.kakao.talk.core.preferences.cbt.CbtPreferenceTypeKt$cbtBooleanPreference$2$invoke$$inlined$map$1$2", f = "CbtPreferenceType.kt", l = {50}, m = "emit")
                public static final class C0142a extends ContinuationImpl {
                    public /* synthetic */ Object C;
                    public int D;

                    public C0142a(Continuation continuation) {
                        super(continuation);
                    }

                    public final Object invokeSuspend(Object obj) {
                        this.C = obj;
                        this.D |= Integer.MIN_VALUE;
                        return C0141a.this.emit(null, this);
                    }
                }

                public C0141a(uy0.h hVar, C0139a c0139a) {
                    this.C = hVar;
                    this.D = c0139a;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                    /*
                        r4 = this;
                        boolean r0 = r6 instanceof h3.a.C0139a.C0140a.C0141a.C0142a
                        if (r0 == 0) goto L13
                        r0 = r6
                        Sq.a$a$a$a$a r0 = (h3.a.C0139a.C0140a.C0141a.C0142a) r0
                        int r1 = r0.D
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.D = r1
                        goto L18
                    L13:
                        Sq.a$a$a$a$a r0 = new Sq.a$a$a$a$a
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
                        Sq.a$a r4 = r4.D
                        java.lang.Object r4 = Z40.d.e(r5, r4)
                        r0.D = r3
                        java.lang.Object r4 = r6.emit(r4, r0)
                        if (r4 != r1) goto L47
                        return r1
                    L47:
                        kotlin.Unit r4 = kotlin.Unit.a
                        return r4
                    */
                    throw new UnsupportedOperationException("Method not decompiled: h3.a.C0139a.C0140a.C0141a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            public C0140a(g gVar, C0139a c0139a) {
                this.C = gVar;
                this.D = c0139a;
            }

            public Object collect(uy0.h hVar, Continuation continuation) {
                Object objCollect = this.C.collect(new C0141a(hVar, this.D), continuation);
                return objCollect == rx0.a.f() ? objCollect : Unit.a;
            }
        }

        /* JADX INFO: renamed from: Sq.a$a$b, reason: from Kotlin metadata */
        /* JADX INFO: compiled from: CbtPreferenceType.kt */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Luy0/h;", "", "", "<anonymous>", "(Luy0/h;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.core.preferences.cbt.CbtPreferenceTypeKt$cbtBooleanPreference$2$invoke$2", f = "CbtPreferenceType.kt", l = {76}, m = "invokeSuspend")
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

        /* JADX INFO: renamed from: Sq.a$a$c */
        /* JADX INFO: compiled from: CbtPreferenceType.kt */
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lh3/c;", "it", "", "<anonymous>", "(Lh3/c;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.core.preferences.cbt.CbtPreferenceTypeKt$cbtBooleanPreference$2$remove$2", f = "CbtPreferenceType.kt", l = {}, m = "invokeSuspend")
        public static final class c extends SuspendLambda implements Function2<h3.c, Continuation<? super Unit>, Object> {
            public int C;
            public /* synthetic */ Object D;
            public final /* synthetic */ f.a<Boolean> E;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(f.a<Boolean> aVar, Continuation<? super c> continuation) {
                super(2, continuation);
                this.E = aVar;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                c cVar = new c(this.E, continuation);
                cVar.D = obj;
                return cVar;
            }

            public final Object invoke(h3.c cVar, Continuation<? super Unit> continuation) {
                return create(cVar, continuation).invokeSuspend(Unit.a);
            }

            public final Object invokeSuspend(Object obj) {
                rx0.a.f();
                if (this.C != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
                ((h3.c) this.D).j(this.E);
                return Unit.a;
            }
        }

        /* JADX INFO: renamed from: Sq.a$a$d, reason: from Kotlin metadata and case insensitive filesystem */
        /* JADX INFO: compiled from: CbtPreferenceType.kt */
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lh3/c;", "it", "", "<anonymous>", "(Lh3/c;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.core.preferences.cbt.CbtPreferenceTypeKt$cbtBooleanPreference$2$set$2", f = "CbtPreferenceType.kt", l = {}, m = "invokeSuspend")
        public static final class C1004d extends SuspendLambda implements Function2<h3.c, Continuation<? super Unit>, Object> {
            public int C;
            public /* synthetic */ Object D;
            public final /* synthetic */ f.a<Boolean> E;
            public final /* synthetic */ boolean F;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C1004d(f.a<Boolean> aVar, boolean z, Continuation<? super C1004d> continuation) {
                super(2, continuation);
                this.E = aVar;
                this.F = z;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C1004d c1004d = new C1004d(this.E, this.F, continuation);
                c1004d.D = obj;
                return c1004d;
            }

            public final Object invoke(h3.c cVar, Continuation<? super Unit> continuation) {
                return create(cVar, continuation).invokeSuspend(Unit.a);
            }

            public final Object invokeSuspend(Object obj) {
                rx0.a.f();
                if (this.C != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
                ((h3.c) this.D).k(this.E, Boxing.a(this.F));
                return Unit.a;
            }
        }

        public C0139a(f.a<Boolean> aVar, boolean z, c3.h<f> hVar) {
            this.c = aVar;
            this.d = z;
            this.e = hVar;
            this.key = aVar;
            this.defaultValue = z;
        }

        public Object b(Continuation<? super Unit> continuation) {
            c3.h<f> hVar;
            if (!a.g() || (hVar = this.e) == null) {
                return Unit.a;
            }
            Object objA = j.a(hVar, new c(this.c, null), continuation);
            return objA == rx0.a.f() ? objA : Unit.a;
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Boolean a() {
            return Boolean.valueOf(this.defaultValue);
        }

        public Object d(boolean z, Continuation<? super Unit> continuation) {
            c3.h<f> hVar;
            if (!a.g() || (hVar = this.e) == null) {
                return Unit.a;
            }
            Object objA = j.a(hVar, new C1004d(this.c, z, null), continuation);
            return objA == rx0.a.f() ? objA : Unit.a;
        }

        public f.a<Boolean> getKey() {
            return this.key;
        }

        public g<Boolean> invoke() {
            c3.h<f> hVar;
            return (!a.g() || (hVar = this.e) == null) ? i.R(new h(this.d, null)) : i.v(new C0140a(hVar.getData(), this));
        }

        public /* bridge */ /* synthetic */ Object set(Object obj, Continuation continuation) {
            return d(((Boolean) obj).booleanValue(), continuation);
        }
    }

    /* JADX INFO: compiled from: CbtPreferenceType.kt */
    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0004H\u0096@¢\u0006\u0004\b\u0007\u0010\bJ\u0016\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\tH\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bR \u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0015\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Sq/a$b", "LZ40/a;", "", "value", "", "d", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "b", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Luy0/g;", "invoke", "()Luy0/g;", "Lh3/f$a;", "a", "Lh3/f$a;", "getKey", "()Lh3/f$a;", "key", "I", "c", "()Ljava/lang/Integer;", "defaultValue", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class b implements Z40.a<Integer> {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final f.a<Integer> key;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final int defaultValue;
        public final /* synthetic */ f.a<Integer> c;
        public final /* synthetic */ int d;
        public final /* synthetic */ c3.h<f> e;

        /* JADX INFO: renamed from: Sq.a$b$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: SafeCollector.common.kt */
        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Luy0/g;", "Luy0/h;", "collector", "", "collect", "(Luy0/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class C0143a implements g<Integer> {
            public final /* synthetic */ g C;
            public final /* synthetic */ b D;

            /* JADX INFO: renamed from: Sq.a$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            @SourceDebugExtension
            public static final class C0144a<T> implements uy0.h {
                public final /* synthetic */ uy0.h C;
                public final /* synthetic */ b D;

                /* JADX INFO: renamed from: Sq.a$b$a$a$a, reason: collision with other inner class name */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                @DebugMetadata(c = "com.kakao.talk.core.preferences.cbt.CbtPreferenceTypeKt$cbtIntPreference$2$invoke$$inlined$map$1$2", f = "CbtPreferenceType.kt", l = {50}, m = "emit")
                public static final class C0145a extends ContinuationImpl {
                    public /* synthetic */ Object C;
                    public int D;

                    public C0145a(Continuation continuation) {
                        super(continuation);
                    }

                    public final Object invokeSuspend(Object obj) {
                        this.C = obj;
                        this.D |= Integer.MIN_VALUE;
                        return C0144a.this.emit(null, this);
                    }
                }

                public C0144a(uy0.h hVar, b bVar) {
                    this.C = hVar;
                    this.D = bVar;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                    /*
                        r4 = this;
                        boolean r0 = r6 instanceof Sq.a.b.C0143a.C0144a.C0145a
                        if (r0 == 0) goto L13
                        r0 = r6
                        Sq.a$b$a$a$a r0 = (Sq.a.b.C0143a.C0144a.C0145a) r0
                        int r1 = r0.D
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.D = r1
                        goto L18
                    L13:
                        Sq.a$b$a$a$a r0 = new Sq.a$b$a$a$a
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
                        Sq.a$b r4 = r4.D
                        java.lang.Object r4 = Z40.d.e(r5, r4)
                        r0.D = r3
                        java.lang.Object r4 = r6.emit(r4, r0)
                        if (r4 != r1) goto L47
                        return r1
                    L47:
                        kotlin.Unit r4 = kotlin.Unit.a
                        return r4
                    */
                    throw new UnsupportedOperationException("Method not decompiled: Sq.a.b.C0143a.C0144a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            public C0143a(g gVar, b bVar) {
                this.C = gVar;
                this.D = bVar;
            }

            public Object collect(uy0.h hVar, Continuation continuation) {
                Object objCollect = this.C.collect(new C0144a(hVar, this.D), continuation);
                return objCollect == rx0.a.f() ? objCollect : Unit.a;
            }
        }

        /* JADX INFO: renamed from: Sq.a$b$b, reason: from Kotlin metadata */
        /* JADX INFO: compiled from: CbtPreferenceType.kt */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Luy0/h;", "", "", "<anonymous>", "(Luy0/h;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.core.preferences.cbt.CbtPreferenceTypeKt$cbtIntPreference$2$invoke$2", f = "CbtPreferenceType.kt", l = {204}, m = "invokeSuspend")
        public static final class h extends SuspendLambda implements Function2<uy0.h<? super Integer>, Continuation<? super Unit>, Object> {
            public int C;
            public /* synthetic */ Object D;
            public final /* synthetic */ int E;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public h(int i, Continuation<? super h> continuation) {
                super(2, continuation);
                this.E = i;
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
                    Integer numD = Boxing.d(this.E);
                    this.C = 1;
                    if (hVar.emit(numD, this) == objF) {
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

            public final Object invoke(uy0.h<? super Integer> hVar, Continuation<? super Unit> continuation) {
                return create(hVar, continuation).invokeSuspend(Unit.a);
            }
        }

        /* JADX INFO: compiled from: CbtPreferenceType.kt */
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lh3/c;", "it", "", "<anonymous>", "(Lh3/c;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.core.preferences.cbt.CbtPreferenceTypeKt$cbtIntPreference$2$remove$2", f = "CbtPreferenceType.kt", l = {}, m = "invokeSuspend")
        public static final class c extends SuspendLambda implements Function2<h3.c, Continuation<? super Unit>, Object> {
            public int C;
            public /* synthetic */ Object D;
            public final /* synthetic */ f.a<Integer> E;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(f.a<Integer> aVar, Continuation<? super c> continuation) {
                super(2, continuation);
                this.E = aVar;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                c cVar = new c(this.E, continuation);
                cVar.D = obj;
                return cVar;
            }

            public final Object invoke(h3.c cVar, Continuation<? super Unit> continuation) {
                return create(cVar, continuation).invokeSuspend(Unit.a);
            }

            public final Object invokeSuspend(Object obj) {
                rx0.a.f();
                if (this.C != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
                ((h3.c) this.D).j(this.E);
                return Unit.a;
            }
        }

        /* JADX INFO: renamed from: Sq.a$b$d, reason: from Kotlin metadata and case insensitive filesystem */
        /* JADX INFO: compiled from: CbtPreferenceType.kt */
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lh3/c;", "it", "", "<anonymous>", "(Lh3/c;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.core.preferences.cbt.CbtPreferenceTypeKt$cbtIntPreference$2$set$2", f = "CbtPreferenceType.kt", l = {}, m = "invokeSuspend")
        public static final class C1005d extends SuspendLambda implements Function2<h3.c, Continuation<? super Unit>, Object> {
            public int C;
            public /* synthetic */ Object D;
            public final /* synthetic */ f.a<Integer> E;
            public final /* synthetic */ int F;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C1005d(f.a<Integer> aVar, int i, Continuation<? super C1005d> continuation) {
                super(2, continuation);
                this.E = aVar;
                this.F = i;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C1005d c1005d = new C1005d(this.E, this.F, continuation);
                c1005d.D = obj;
                return c1005d;
            }

            public final Object invoke(h3.c cVar, Continuation<? super Unit> continuation) {
                return create(cVar, continuation).invokeSuspend(Unit.a);
            }

            public final Object invokeSuspend(Object obj) {
                rx0.a.f();
                if (this.C != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
                ((h3.c) this.D).k(this.E, Boxing.d(this.F));
                return Unit.a;
            }
        }

        public b(f.a<Integer> aVar, int i, c3.h<f> hVar) {
            this.c = aVar;
            this.d = i;
            this.e = hVar;
            this.key = aVar;
            this.defaultValue = i;
        }

        public Object b(Continuation<? super Unit> continuation) {
            c3.h<f> hVar;
            if (!a.g() || (hVar = this.e) == null) {
                return Unit.a;
            }
            Object objA = j.a(hVar, new c(this.c, null), continuation);
            return objA == rx0.a.f() ? objA : Unit.a;
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Integer a() {
            return Integer.valueOf(this.defaultValue);
        }

        public Object d(int i, Continuation<? super Unit> continuation) {
            c3.h<f> hVar;
            if (!a.g() || (hVar = this.e) == null) {
                return Unit.a;
            }
            Object objA = j.a(hVar, new C1005d(this.c, i, null), continuation);
            return objA == rx0.a.f() ? objA : Unit.a;
        }

        public f.a<Integer> getKey() {
            return this.key;
        }

        public g<Integer> invoke() {
            c3.h<f> hVar;
            return (!a.g() || (hVar = this.e) == null) ? i.R(new h(this.d, null)) : i.v(new C0143a(hVar.getData(), this));
        }

        public /* bridge */ /* synthetic */ Object set(Object obj, Continuation continuation) {
            return d(((Number) obj).intValue(), continuation);
        }
    }

    /* JADX INFO: compiled from: CbtPreferenceType.kt */
    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0004H\u0096@¢\u0006\u0004\b\u0007\u0010\bJ\u0016\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\tH\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bR \u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0015\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Sq/a$c", "LZ40/a;", "", "value", "", "d", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "b", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Luy0/g;", "invoke", "()Luy0/g;", "Lh3/f$a;", "a", "Lh3/f$a;", "getKey", "()Lh3/f$a;", "key", "J", "c", "()Ljava/lang/Long;", "defaultValue", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class c implements Z40.a<Long> {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final f.a<Long> key;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final long defaultValue;
        public final /* synthetic */ f.a<Long> c;
        public final /* synthetic */ long d;
        public final /* synthetic */ c3.h<f> e;

        /* JADX INFO: renamed from: Sq.a$c$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: SafeCollector.common.kt */
        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Luy0/g;", "Luy0/h;", "collector", "", "collect", "(Luy0/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class C0146a implements g<Long> {
            public final /* synthetic */ g C;
            public final /* synthetic */ c D;

            /* JADX INFO: renamed from: Sq.a$c$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            @SourceDebugExtension
            public static final class C0147a<T> implements uy0.h {
                public final /* synthetic */ uy0.h C;
                public final /* synthetic */ c D;

                /* JADX INFO: renamed from: Sq.a$c$a$a$a, reason: collision with other inner class name */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                @DebugMetadata(c = "com.kakao.talk.core.preferences.cbt.CbtPreferenceTypeKt$cbtLongPreference$2$invoke$$inlined$map$1$2", f = "CbtPreferenceType.kt", l = {50}, m = "emit")
                public static final class C0148a extends ContinuationImpl {
                    public /* synthetic */ Object C;
                    public int D;

                    public C0148a(Continuation continuation) {
                        super(continuation);
                    }

                    public final Object invokeSuspend(Object obj) {
                        this.C = obj;
                        this.D |= Integer.MIN_VALUE;
                        return C0147a.this.emit(null, this);
                    }
                }

                public C0147a(uy0.h hVar, c cVar) {
                    this.C = hVar;
                    this.D = cVar;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                    /*
                        r4 = this;
                        boolean r0 = r6 instanceof Sq.a.c.C0146a.C0147a.C0148a
                        if (r0 == 0) goto L13
                        r0 = r6
                        Sq.a$c$a$a$a r0 = (Sq.a.c.C0146a.C0147a.C0148a) r0
                        int r1 = r0.D
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.D = r1
                        goto L18
                    L13:
                        Sq.a$c$a$a$a r0 = new Sq.a$c$a$a$a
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
                        Sq.a$c r4 = r4.D
                        java.lang.Object r4 = Z40.d.e(r5, r4)
                        r0.D = r3
                        java.lang.Object r4 = r6.emit(r4, r0)
                        if (r4 != r1) goto L47
                        return r1
                    L47:
                        kotlin.Unit r4 = kotlin.Unit.a
                        return r4
                    */
                    throw new UnsupportedOperationException("Method not decompiled: Sq.a.c.C0146a.C0147a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            public C0146a(g gVar, c cVar) {
                this.C = gVar;
                this.D = cVar;
            }

            public Object collect(uy0.h hVar, Continuation continuation) {
                Object objCollect = this.C.collect(new C0147a(hVar, this.D), continuation);
                return objCollect == rx0.a.f() ? objCollect : Unit.a;
            }
        }

        /* JADX INFO: renamed from: Sq.a$c$b, reason: from Kotlin metadata */
        /* JADX INFO: compiled from: CbtPreferenceType.kt */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Luy0/h;", "", "", "<anonymous>", "(Luy0/h;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.core.preferences.cbt.CbtPreferenceTypeKt$cbtLongPreference$2$invoke$2", f = "CbtPreferenceType.kt", l = {268}, m = "invokeSuspend")
        public static final class h extends SuspendLambda implements Function2<uy0.h<? super Long>, Continuation<? super Unit>, Object> {
            public int C;
            public /* synthetic */ Object D;
            public final /* synthetic */ long E;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public h(long j, Continuation<? super h> continuation) {
                super(2, continuation);
                this.E = j;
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
                    Long lE = Boxing.e(this.E);
                    this.C = 1;
                    if (hVar.emit(lE, this) == objF) {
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

            public final Object invoke(uy0.h<? super Long> hVar, Continuation<? super Unit> continuation) {
                return create(hVar, continuation).invokeSuspend(Unit.a);
            }
        }

        /* JADX INFO: renamed from: Sq.a$c$c, reason: collision with other inner class name */
        /* JADX INFO: compiled from: CbtPreferenceType.kt */
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lh3/c;", "it", "", "<anonymous>", "(Lh3/c;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.core.preferences.cbt.CbtPreferenceTypeKt$cbtLongPreference$2$remove$2", f = "CbtPreferenceType.kt", l = {}, m = "invokeSuspend")
        public static final class C0149c extends SuspendLambda implements Function2<h3.c, Continuation<? super Unit>, Object> {
            public int C;
            public /* synthetic */ Object D;
            public final /* synthetic */ f.a<Long> E;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0149c(f.a<Long> aVar, Continuation<? super C0149c> continuation) {
                super(2, continuation);
                this.E = aVar;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C0149c c0149c = new C0149c(this.E, continuation);
                c0149c.D = obj;
                return c0149c;
            }

            public final Object invoke(h3.c cVar, Continuation<? super Unit> continuation) {
                return create(cVar, continuation).invokeSuspend(Unit.a);
            }

            public final Object invokeSuspend(Object obj) {
                rx0.a.f();
                if (this.C != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
                ((h3.c) this.D).j(this.E);
                return Unit.a;
            }
        }

        /* JADX INFO: renamed from: Sq.a$c$d, reason: from Kotlin metadata and collision with other inner class name */
        /* JADX INFO: compiled from: CbtPreferenceType.kt */
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lh3/c;", "it", "", "<anonymous>", "(Lh3/c;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.core.preferences.cbt.CbtPreferenceTypeKt$cbtLongPreference$2$set$2", f = "CbtPreferenceType.kt", l = {}, m = "invokeSuspend")
        public static final class C0150d extends SuspendLambda implements Function2<h3.c, Continuation<? super Unit>, Object> {
            public int C;
            public /* synthetic */ Object D;
            public final /* synthetic */ f.a<Long> E;
            public final /* synthetic */ long F;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0150d(f.a<Long> aVar, long j, Continuation<? super C0150d> continuation) {
                super(2, continuation);
                this.E = aVar;
                this.F = j;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C0150d c0150d = new C0150d(this.E, this.F, continuation);
                c0150d.D = obj;
                return c0150d;
            }

            public final Object invoke(h3.c cVar, Continuation<? super Unit> continuation) {
                return create(cVar, continuation).invokeSuspend(Unit.a);
            }

            public final Object invokeSuspend(Object obj) {
                rx0.a.f();
                if (this.C != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
                ((h3.c) this.D).k(this.E, Boxing.e(this.F));
                return Unit.a;
            }
        }

        public c(f.a<Long> aVar, long j, c3.h<f> hVar) {
            this.c = aVar;
            this.d = j;
            this.e = hVar;
            this.key = aVar;
            this.defaultValue = j;
        }

        public Object b(Continuation<? super Unit> continuation) {
            c3.h<f> hVar;
            if (!a.g() || (hVar = this.e) == null) {
                return Unit.a;
            }
            Object objA = j.a(hVar, new C0149c(this.c, null), continuation);
            return objA == rx0.a.f() ? objA : Unit.a;
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Long a() {
            return Long.valueOf(this.defaultValue);
        }

        public Object d(long j, Continuation<? super Unit> continuation) {
            c3.h<f> hVar;
            if (!a.g() || (hVar = this.e) == null) {
                return Unit.a;
            }
            Object objA = j.a(hVar, new C0150d(this.c, j, null), continuation);
            return objA == rx0.a.f() ? objA : Unit.a;
        }

        public f.a<Long> getKey() {
            return this.key;
        }

        public g<Long> invoke() {
            c3.h<f> hVar;
            return (!a.g() || (hVar = this.e) == null) ? i.R(new h(this.d, null)) : i.v(new C0146a(hVar.getData(), this));
        }

        public /* bridge */ /* synthetic */ Object set(Object obj, Continuation continuation) {
            return d(((Number) obj).longValue(), continuation);
        }
    }

    /* JADX INFO: compiled from: CbtPreferenceType.kt */
    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0004H\u0096@¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\tH\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bR \u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00020\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Sq/a$d", "LZ40/b;", "", "value", "", "a", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "b", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Luy0/g;", "invoke", "()Luy0/g;", "Lh3/f$a;", "Lh3/f$a;", "getKey", "()Lh3/f$a;", "key", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class d implements Z40.b<String> {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final f.a<String> key;
        public final /* synthetic */ f.a<String> b;
        public final /* synthetic */ c3.h<f> c;

        /* JADX INFO: renamed from: Sq.a$d$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: SafeCollector.common.kt */
        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Luy0/g;", "Luy0/h;", "collector", "", "collect", "(Luy0/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class C0151a implements g<String> {
            public final /* synthetic */ g C;
            public final /* synthetic */ d D;

            /* JADX INFO: renamed from: Sq.a$d$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            @SourceDebugExtension
            public static final class C0152a<T> implements uy0.h {
                public final /* synthetic */ uy0.h C;
                public final /* synthetic */ d D;

                /* JADX INFO: renamed from: Sq.a$d$a$a$a, reason: collision with other inner class name */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                @DebugMetadata(c = "com.kakao.talk.core.preferences.cbt.CbtPreferenceTypeKt$cbtStringPreference$1$invoke$$inlined$map$1$2", f = "CbtPreferenceType.kt", l = {50}, m = "emit")
                public static final class C0153a extends ContinuationImpl {
                    public /* synthetic */ Object C;
                    public int D;

                    public C0153a(Continuation continuation) {
                        super(continuation);
                    }

                    public final Object invokeSuspend(Object obj) {
                        this.C = obj;
                        this.D |= Integer.MIN_VALUE;
                        return C0152a.this.emit(null, this);
                    }
                }

                public C0152a(uy0.h hVar, d dVar) {
                    this.C = hVar;
                    this.D = dVar;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                    /*
                        r4 = this;
                        boolean r0 = r6 instanceof Sq.a.d.C0151a.C0152a.C0153a
                        if (r0 == 0) goto L13
                        r0 = r6
                        Sq.a$d$a$a$a r0 = (Sq.a.d.C0151a.C0152a.C0153a) r0
                        int r1 = r0.D
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.D = r1
                        goto L18
                    L13:
                        Sq.a$d$a$a$a r0 = new Sq.a$d$a$a$a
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
                        Sq.a$d r4 = r4.D
                        java.lang.Object r4 = Z40.d.f(r5, r4)
                        r0.D = r3
                        java.lang.Object r4 = r6.emit(r4, r0)
                        if (r4 != r1) goto L47
                        return r1
                    L47:
                        kotlin.Unit r4 = kotlin.Unit.a
                        return r4
                    */
                    throw new UnsupportedOperationException("Method not decompiled: Sq.a.d.C0151a.C0152a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            public C0151a(g gVar, d dVar) {
                this.C = gVar;
                this.D = dVar;
            }

            public Object collect(uy0.h hVar, Continuation continuation) {
                Object objCollect = this.C.collect(new C0152a(hVar, this.D), continuation);
                return objCollect == rx0.a.f() ? objCollect : Unit.a;
            }
        }

        /* JADX INFO: renamed from: Sq.a$d$b, reason: from Kotlin metadata */
        /* JADX INFO: compiled from: CbtPreferenceType.kt */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Luy0/h;", "", "", "<anonymous>", "(Luy0/h;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.core.preferences.cbt.CbtPreferenceTypeKt$cbtStringPreference$1$invoke$2", f = "CbtPreferenceType.kt", l = {107}, m = "invokeSuspend")
        public static final class h extends SuspendLambda implements Function2<uy0.h<? super String>, Continuation<? super Unit>, Object> {
            public int C;
            public /* synthetic */ Object D;

            public h(Continuation<? super h> continuation) {
                super(2, continuation);
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                h hVar = new h(continuation);
                hVar.D = obj;
                return hVar;
            }

            public final Object invokeSuspend(Object obj) {
                Object objF = rx0.a.f();
                int i = this.C;
                if (i == 0) {
                    ResultKt.b(obj);
                    uy0.h hVar = (uy0.h) this.D;
                    this.C = 1;
                    if (hVar.emit((Object) null, this) == objF) {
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

            public final Object invoke(uy0.h<? super String> hVar, Continuation<? super Unit> continuation) {
                return create(hVar, continuation).invokeSuspend(Unit.a);
            }
        }

        /* JADX INFO: compiled from: CbtPreferenceType.kt */
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lh3/c;", "it", "", "<anonymous>", "(Lh3/c;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.core.preferences.cbt.CbtPreferenceTypeKt$cbtStringPreference$1$remove$2", f = "CbtPreferenceType.kt", l = {}, m = "invokeSuspend")
        public static final class c extends SuspendLambda implements Function2<h3.c, Continuation<? super Unit>, Object> {
            public int C;
            public /* synthetic */ Object D;
            public final /* synthetic */ f.a<String> E;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(f.a<String> aVar, Continuation<? super c> continuation) {
                super(2, continuation);
                this.E = aVar;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                c cVar = new c(this.E, continuation);
                cVar.D = obj;
                return cVar;
            }

            public final Object invoke(h3.c cVar, Continuation<? super Unit> continuation) {
                return create(cVar, continuation).invokeSuspend(Unit.a);
            }

            public final Object invokeSuspend(Object obj) {
                rx0.a.f();
                if (this.C != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
                ((h3.c) this.D).j(this.E);
                return Unit.a;
            }
        }

        /* JADX INFO: renamed from: Sq.a$d$d, reason: from Kotlin metadata and case insensitive filesystem */
        /* JADX INFO: compiled from: CbtPreferenceType.kt */
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lh3/c;", "it", "", "<anonymous>", "(Lh3/c;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.core.preferences.cbt.CbtPreferenceTypeKt$cbtStringPreference$1$set$2", f = "CbtPreferenceType.kt", l = {}, m = "invokeSuspend")
        public static final class C1006d extends SuspendLambda implements Function2<h3.c, Continuation<? super Unit>, Object> {
            public int C;
            public /* synthetic */ Object D;
            public final /* synthetic */ f.a<String> E;
            public final /* synthetic */ String F;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C1006d(f.a<String> aVar, String str, Continuation<? super C1006d> continuation) {
                super(2, continuation);
                this.E = aVar;
                this.F = str;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C1006d c1006d = new C1006d(this.E, this.F, continuation);
                c1006d.D = obj;
                return c1006d;
            }

            public final Object invoke(h3.c cVar, Continuation<? super Unit> continuation) {
                return create(cVar, continuation).invokeSuspend(Unit.a);
            }

            public final Object invokeSuspend(Object obj) {
                rx0.a.f();
                if (this.C != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
                ((h3.c) this.D).k(this.E, this.F);
                return Unit.a;
            }
        }

        public d(f.a<String> aVar, c3.h<f> hVar) {
            this.b = aVar;
            this.c = hVar;
            this.key = aVar;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Object set(String str, Continuation<? super Unit> continuation) {
            c3.h<f> hVar;
            if (!a.g() || (hVar = this.c) == null) {
                return Unit.a;
            }
            Object objA = j.a(hVar, new C1006d(this.b, str, null), continuation);
            return objA == rx0.a.f() ? objA : Unit.a;
        }

        public Object b(Continuation<? super Unit> continuation) {
            c3.h<f> hVar;
            if (!a.g() || (hVar = this.c) == null) {
                return Unit.a;
            }
            Object objA = j.a(hVar, new c(this.b, null), continuation);
            return objA == rx0.a.f() ? objA : Unit.a;
        }

        public f.a<String> getKey() {
            return this.key;
        }

        public g<String> invoke() {
            c3.h<f> hVar;
            return (!a.g() || (hVar = this.c) == null) ? i.R(new h(null)) : i.v(new C0151a(hVar.getData(), this));
        }
    }

    /* JADX INFO: compiled from: CbtPreferenceType.kt */
    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0004H\u0096@¢\u0006\u0004\b\u0007\u0010\bJ\u0016\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\tH\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bR \u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0015\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Sq/a$e", "LZ40/a;", "", "value", "", "d", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "b", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Luy0/g;", "invoke", "()Luy0/g;", "Lh3/f$a;", "a", "Lh3/f$a;", "getKey", "()Lh3/f$a;", "key", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "defaultValue", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class e implements Z40.a<String> {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final f.a<String> key;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final String defaultValue;
        public final /* synthetic */ f.a<String> c;
        public final /* synthetic */ String d;
        public final /* synthetic */ c3.h<f> e;

        /* JADX INFO: renamed from: Sq.a$e$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: SafeCollector.common.kt */
        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Luy0/g;", "Luy0/h;", "collector", "", "collect", "(Luy0/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class C0154a implements g<String> {
            public final /* synthetic */ g C;
            public final /* synthetic */ e D;

            /* JADX INFO: renamed from: Sq.a$e$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            @SourceDebugExtension
            public static final class C0155a<T> implements uy0.h {
                public final /* synthetic */ uy0.h C;
                public final /* synthetic */ e D;

                /* JADX INFO: renamed from: Sq.a$e$a$a$a, reason: collision with other inner class name */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                @DebugMetadata(c = "com.kakao.talk.core.preferences.cbt.CbtPreferenceTypeKt$cbtStringPreference$2$invoke$$inlined$map$1$2", f = "CbtPreferenceType.kt", l = {50}, m = "emit")
                public static final class C0156a extends ContinuationImpl {
                    public /* synthetic */ Object C;
                    public int D;

                    public C0156a(Continuation continuation) {
                        super(continuation);
                    }

                    public final Object invokeSuspend(Object obj) {
                        this.C = obj;
                        this.D |= Integer.MIN_VALUE;
                        return C0155a.this.emit(null, this);
                    }
                }

                public C0155a(uy0.h hVar, e eVar) {
                    this.C = hVar;
                    this.D = eVar;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                    /*
                        r4 = this;
                        boolean r0 = r6 instanceof Sq.a.e.C0154a.C0155a.C0156a
                        if (r0 == 0) goto L13
                        r0 = r6
                        Sq.a$e$a$a$a r0 = (Sq.a.e.C0154a.C0155a.C0156a) r0
                        int r1 = r0.D
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.D = r1
                        goto L18
                    L13:
                        Sq.a$e$a$a$a r0 = new Sq.a$e$a$a$a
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
                        Sq.a$e r4 = r4.D
                        java.lang.Object r4 = Z40.d.e(r5, r4)
                        r0.D = r3
                        java.lang.Object r4 = r6.emit(r4, r0)
                        if (r4 != r1) goto L47
                        return r1
                    L47:
                        kotlin.Unit r4 = kotlin.Unit.a
                        return r4
                    */
                    throw new UnsupportedOperationException("Method not decompiled: Sq.a.e.C0154a.C0155a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            public C0154a(g gVar, e eVar) {
                this.C = gVar;
                this.D = eVar;
            }

            public Object collect(uy0.h hVar, Continuation continuation) {
                Object objCollect = this.C.collect(new C0155a(hVar, this.D), continuation);
                return objCollect == rx0.a.f() ? objCollect : Unit.a;
            }
        }

        /* JADX INFO: renamed from: Sq.a$e$b, reason: from Kotlin metadata */
        /* JADX INFO: compiled from: CbtPreferenceType.kt */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Luy0/h;", "", "", "<anonymous>", "(Luy0/h;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.core.preferences.cbt.CbtPreferenceTypeKt$cbtStringPreference$2$invoke$2", f = "CbtPreferenceType.kt", l = {140}, m = "invokeSuspend")
        public static final class h extends SuspendLambda implements Function2<uy0.h<? super String>, Continuation<? super Unit>, Object> {
            public int C;
            public /* synthetic */ Object D;
            public final /* synthetic */ String E;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public h(String str, Continuation<? super h> continuation) {
                super(2, continuation);
                this.E = str;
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
                    String str = this.E;
                    this.C = 1;
                    if (hVar.emit(str, this) == objF) {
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

            public final Object invoke(uy0.h<? super String> hVar, Continuation<? super Unit> continuation) {
                return create(hVar, continuation).invokeSuspend(Unit.a);
            }
        }

        /* JADX INFO: compiled from: CbtPreferenceType.kt */
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lh3/c;", "it", "", "<anonymous>", "(Lh3/c;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.core.preferences.cbt.CbtPreferenceTypeKt$cbtStringPreference$2$remove$2", f = "CbtPreferenceType.kt", l = {}, m = "invokeSuspend")
        public static final class c extends SuspendLambda implements Function2<h3.c, Continuation<? super Unit>, Object> {
            public int C;
            public /* synthetic */ Object D;
            public final /* synthetic */ f.a<String> E;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(f.a<String> aVar, Continuation<? super c> continuation) {
                super(2, continuation);
                this.E = aVar;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                c cVar = new c(this.E, continuation);
                cVar.D = obj;
                return cVar;
            }

            public final Object invoke(h3.c cVar, Continuation<? super Unit> continuation) {
                return create(cVar, continuation).invokeSuspend(Unit.a);
            }

            public final Object invokeSuspend(Object obj) {
                rx0.a.f();
                if (this.C != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
                ((h3.c) this.D).j(this.E);
                return Unit.a;
            }
        }

        /* JADX INFO: renamed from: Sq.a$e$d, reason: from Kotlin metadata and case insensitive filesystem */
        /* JADX INFO: compiled from: CbtPreferenceType.kt */
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lh3/c;", "it", "", "<anonymous>", "(Lh3/c;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.core.preferences.cbt.CbtPreferenceTypeKt$cbtStringPreference$2$set$2", f = "CbtPreferenceType.kt", l = {}, m = "invokeSuspend")
        public static final class C1007d extends SuspendLambda implements Function2<h3.c, Continuation<? super Unit>, Object> {
            public int C;
            public /* synthetic */ Object D;
            public final /* synthetic */ f.a<String> E;
            public final /* synthetic */ String F;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C1007d(f.a<String> aVar, String str, Continuation<? super C1007d> continuation) {
                super(2, continuation);
                this.E = aVar;
                this.F = str;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C1007d c1007d = new C1007d(this.E, this.F, continuation);
                c1007d.D = obj;
                return c1007d;
            }

            public final Object invoke(h3.c cVar, Continuation<? super Unit> continuation) {
                return create(cVar, continuation).invokeSuspend(Unit.a);
            }

            public final Object invokeSuspend(Object obj) {
                rx0.a.f();
                if (this.C != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
                ((h3.c) this.D).k(this.E, this.F);
                return Unit.a;
            }
        }

        public e(f.a<String> aVar, String str, c3.h<f> hVar) {
            this.c = aVar;
            this.d = str;
            this.e = hVar;
            this.key = aVar;
            this.defaultValue = str;
        }

        public Object b(Continuation<? super Unit> continuation) {
            c3.h<f> hVar;
            if (!a.g() || (hVar = this.e) == null) {
                return Unit.a;
            }
            Object objA = j.a(hVar, new c(this.c, null), continuation);
            return objA == rx0.a.f() ? objA : Unit.a;
        }

        /* JADX INFO: renamed from: c, reason: from getter and merged with bridge method [inline-methods] */
        public String a() {
            return this.defaultValue;
        }

        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Object set(String str, Continuation<? super Unit> continuation) {
            c3.h<f> hVar;
            if (!a.g() || (hVar = this.e) == null) {
                return Unit.a;
            }
            Object objA = j.a(hVar, new C1007d(this.c, str, null), continuation);
            return objA == rx0.a.f() ? objA : Unit.a;
        }

        public f.a<String> getKey() {
            return this.key;
        }

        public g<String> invoke() {
            c3.h<f> hVar;
            return (!a.g() || (hVar = this.e) == null) ? i.R(new h(this.d, null)) : i.v(new C0154a(hVar.getData(), this));
        }
    }

    public static final Z40.a<Boolean> b(h<f> hVar, f.a<Boolean> aVar, boolean z) {
        Intrinsics.j(aVar, "key");
        return new C0139a(aVar, z, hVar);
    }

    public static final Z40.a<Integer> c(h<f> hVar, f.a<Integer> aVar, int i) {
        Intrinsics.j(aVar, "key");
        return new b(aVar, i, hVar);
    }

    public static final Z40.a<Long> d(h<f> hVar, f.a<Long> aVar, long j) {
        Intrinsics.j(aVar, "key");
        return new c(aVar, j, hVar);
    }

    public static final Z40.a<String> e(h<f> hVar, f.a<String> aVar, String str) {
        Intrinsics.j(aVar, "key");
        Intrinsics.j(str, "defaultValue");
        return new e(aVar, str, hVar);
    }

    public static final Z40.b<String> f(h<f> hVar, f.a<String> aVar) {
        Intrinsics.j(aVar, "key");
        return new d(aVar, hVar);
    }

    public static final boolean g() {
        return Kp.d.INSTANCE.a() == Kp.d.Cbt;
    }
}
