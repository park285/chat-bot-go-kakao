package rq;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LocoSettingImpl.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aI\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00010\u0006\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u001b\b\u0002\u0010\u0005\u001a\u0015\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0003¢\u0006\u0002\b\u0004H\u0082\u0002¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"T", "R", "Lqq/b;", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "transform", "Luy0/g;", "c", "(Lqq/b;Lkotlin/jvm/functions/Function1;)Luy0/g;", "loco_realRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class v {

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Luy0/g;", "Luy0/h;", "collector", "", "collect", "(Luy0/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class a<R> implements uy0.g<R> {
        public final /* synthetic */ uy0.g C;
        public final /* synthetic */ Function1 D;

        /* JADX INFO: renamed from: rq.v$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Emitters.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class C0476a<T> implements uy0.h {
            public final /* synthetic */ uy0.h C;
            public final /* synthetic */ Function1 D;

            /* JADX INFO: renamed from: rq.v$a$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            @DebugMetadata(c = "com.kakao.talk.core.loco.setting.impl.LocoSettingImplKt$invoke$$inlined$map$1$2", f = "LocoSettingImpl.kt", l = {50}, m = "emit")
            public static final class C0477a extends ContinuationImpl {
                public /* synthetic */ Object C;
                public int D;

                public C0477a(Continuation continuation) {
                    super(continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    this.C = obj;
                    this.D |= Integer.MIN_VALUE;
                    return C0476a.this.emit(null, this);
                }
            }

            public C0476a(uy0.h hVar, Function1 function1) {
                this.C = hVar;
                this.D = function1;
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                /*
                    r4 = this;
                    boolean r0 = r6 instanceof rq.v.a.C0476a.C0477a
                    if (r0 == 0) goto L13
                    r0 = r6
                    rq.v$a$a$a r0 = (rq.v.a.C0476a.C0477a) r0
                    int r1 = r0.D
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.D = r1
                    goto L18
                L13:
                    rq.v$a$a$a r0 = new rq.v$a$a$a
                    r0.<init>(r6)
                L18:
                    java.lang.Object r6 = r0.C
                    java.lang.Object r1 = rx0.a.f()
                    int r2 = r0.D
                    r3 = 1
                    if (r2 == 0) goto L31
                    if (r2 != r3) goto L29
                    kotlin.ResultKt.b(r6)
                    goto L45
                L29:
                    java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                    java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                    r4.<init>(r5)
                    throw r4
                L31:
                    kotlin.ResultKt.b(r6)
                    uy0.h r6 = r4.C
                    kotlin.jvm.functions.Function1 r4 = r4.D
                    java.lang.Object r4 = r4.invoke(r5)
                    r0.D = r3
                    java.lang.Object r4 = r6.emit(r4, r0)
                    if (r4 != r1) goto L45
                    return r1
                L45:
                    kotlin.Unit r4 = kotlin.Unit.a
                    return r4
                */
                throw new UnsupportedOperationException("Method not decompiled: rq.v.a.C0476a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public a(uy0.g gVar, Function1 function1) {
            this.C = gVar;
            this.D = function1;
        }

        public Object collect(uy0.h hVar, Continuation continuation) {
            Object objCollect = this.C.collect(new C0476a(hVar, this.D), continuation);
            return objCollect == rx0.a.f() ? objCollect : Unit.a;
        }
    }

    public static final <T, R> uy0.g<R> c(qq.b<T> bVar, Function1<? super T, ? extends R> function1) {
        Intrinsics.j(bVar, "<this>");
        uy0.g<T> gVarC = bVar.c();
        if (function1 == null) {
            function1 = new Function1() { // from class: rq.u
                public final Object invoke(Object obj) {
                    return v.d(obj);
                }
            };
        }
        return new a(gVarC, function1);
    }

    public static final Object d(Object obj) {
        return obj;
    }
}
