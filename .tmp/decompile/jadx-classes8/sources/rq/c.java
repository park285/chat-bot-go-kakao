package rq;

import android.content.Context;
import com.google.protobuf.GeneratedMessageLite;
import com.kakao.talk.core.loco.model.proto.LocoGetConf;
import com.kakao.talk.core.loco.model.proto.LocoGetConfStore;
import com.kakao.talk.core.loco.model.proto.g;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LocoGetConfDataSourceImpl.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J \u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b\u000b\u0010\fJ(\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\u000fH\u0096@¢\u0006\u0004\b\u0010\u0010\u0011J \u0010\u0012\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u000fH\u0096@¢\u0006\u0004\b\u0012\u0010\u0013J\u0018\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\u0014\u0010\u0015R!\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00170\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00170\u001c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Lrq/c;", "Lqq/c;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "mccmnc", "Lcom/kakao/talk/core/loco/model/proto/LocoGetConf;", "value", "", "f", "(Ljava/lang/String;Lcom/kakao/talk/core/loco/model/proto/LocoGetConf;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "isIpV6", "", "a", "(Ljava/lang/String;ZILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "e", "(Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "b", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lc3/h;", "Lcom/kakao/talk/core/loco/model/proto/LocoGetConfStore;", "Lkotlin/Lazy;", "h", "()Lc3/h;", "locoGetConfStore", "Luy0/g;", "c", "()Luy0/g;", "source", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class c implements qq.c {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Lazy locoGetConfStore;

    /* JADX INFO: compiled from: LocoGetConfDataSourceImpl.kt */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/kakao/talk/core/loco/model/proto/LocoGetConfStore;", "store"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.loco.setting.impl.LocoGetConfDataSourceImpl$resetLastCheckInRotateAttempt$2", f = "LocoGetConfDataSourceImpl.kt", l = {}, m = "invokeSuspend")
    @SourceDebugExtension
    public static final class a extends SuspendLambda implements Function2<LocoGetConfStore, Continuation<? super LocoGetConfStore>, Object> {
        public int C;
        public /* synthetic */ Object D;
        public final /* synthetic */ String E;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, Continuation<? super a> continuation) {
            super(2, continuation);
            this.E = str;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(LocoGetConfStore locoGetConfStore, Continuation<? super LocoGetConfStore> continuation) {
            return create(locoGetConfStore, continuation).invokeSuspend(Unit.a);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.E, continuation);
            aVar.D = obj;
            return aVar;
        }

        public final Object invokeSuspend(Object obj) {
            rx0.a.f();
            if (this.C != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
            LocoGetConfStore locoGetConfStore = (LocoGetConfStore) this.D;
            String str = this.E;
            g.Companion companion = com.kakao.talk.core.loco.model.proto.g.INSTANCE;
            GeneratedMessageLite.b builder = locoGetConfStore.toBuilder();
            Intrinsics.i(builder, "toBuilder(...)");
            com.kakao.talk.core.loco.model.proto.g gVarA = companion.a((LocoGetConfStore.b) builder);
            gVarA.f(gVarA.c(), str);
            return gVarA.a();
        }
    }

    /* JADX INFO: compiled from: LocoGetConfDataSourceImpl.kt */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/kakao/talk/core/loco/model/proto/LocoGetConfStore;", "store"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.loco.setting.impl.LocoGetConfDataSourceImpl$updateGetConf$2", f = "LocoGetConfDataSourceImpl.kt", l = {}, m = "invokeSuspend")
    @SourceDebugExtension
    public static final class b extends SuspendLambda implements Function2<LocoGetConfStore, Continuation<? super LocoGetConfStore>, Object> {
        public int C;
        public /* synthetic */ Object D;
        public final /* synthetic */ String E;
        public final /* synthetic */ LocoGetConf F;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, LocoGetConf locoGetConf, Continuation<? super b> continuation) {
            super(2, continuation);
            this.E = str;
            this.F = locoGetConf;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(LocoGetConfStore locoGetConfStore, Continuation<? super LocoGetConfStore> continuation) {
            return create(locoGetConfStore, continuation).invokeSuspend(Unit.a);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.E, this.F, continuation);
            bVar.D = obj;
            return bVar;
        }

        public final Object invokeSuspend(Object obj) {
            rx0.a.f();
            if (this.C != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
            LocoGetConfStore locoGetConfStore = (LocoGetConfStore) this.D;
            String str = this.E;
            LocoGetConf locoGetConf = this.F;
            g.Companion companion = com.kakao.talk.core.loco.model.proto.g.INSTANCE;
            GeneratedMessageLite.b builder = locoGetConfStore.toBuilder();
            Intrinsics.i(builder, "toBuilder(...)");
            com.kakao.talk.core.loco.model.proto.g gVarA = companion.a((LocoGetConfStore.b) builder);
            gVarA.d(gVarA.b(), str, locoGetConf);
            return gVarA.a();
        }
    }

    /* JADX INFO: renamed from: rq.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: LocoGetConfDataSourceImpl.kt */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/kakao/talk/core/loco/model/proto/LocoGetConfStore;", "store"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.loco.setting.impl.LocoGetConfDataSourceImpl$updateLastCheckInRotateAttemptForCellular$2", f = "LocoGetConfDataSourceImpl.kt", l = {}, m = "invokeSuspend")
    @SourceDebugExtension
    public static final class C0471c extends SuspendLambda implements Function2<LocoGetConfStore, Continuation<? super LocoGetConfStore>, Object> {
        public int C;
        public /* synthetic */ Object D;
        public final /* synthetic */ String E;
        public final /* synthetic */ boolean F;
        public final /* synthetic */ int G;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0471c(String str, boolean z, int i, Continuation<? super C0471c> continuation) {
            super(2, continuation);
            this.E = str;
            this.F = z;
            this.G = i;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(LocoGetConfStore locoGetConfStore, Continuation<? super LocoGetConfStore> continuation) {
            return create(locoGetConfStore, continuation).invokeSuspend(Unit.a);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C0471c c0471c = new C0471c(this.E, this.F, this.G, continuation);
            c0471c.D = obj;
            return c0471c;
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x0055  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                rx0.a.f()
                int r0 = r6.C
                if (r0 != 0) goto L7b
                kotlin.ResultKt.b(r7)
                java.lang.Object r7 = r6.D
                com.kakao.talk.core.loco.model.proto.LocoGetConfStore r7 = (com.kakao.talk.core.loco.model.proto.LocoGetConfStore) r7
                java.lang.String r0 = r6.E
                boolean r1 = r6.F
                int r6 = r6.G
                com.kakao.talk.core.loco.model.proto.g$a r2 = com.kakao.talk.core.loco.model.proto.g.INSTANCE
                com.google.protobuf.GeneratedMessageLite$b r7 = r7.toBuilder()
                java.lang.String r3 = "toBuilder(...)"
                kotlin.jvm.internal.Intrinsics.i(r7, r3)
                com.kakao.talk.core.loco.model.proto.LocoGetConfStore$b r7 = (com.kakao.talk.core.loco.model.proto.LocoGetConfStore.b) r7
                com.kakao.talk.core.loco.model.proto.g r7 = r2.a(r7)
                Bb.c r2 = r7.c()
                Bb.c r4 = r7.c()
                java.lang.Object r4 = r4.get(r0)
                com.kakao.talk.core.loco.model.proto.LocoLastCheckInRotateAttempt r4 = (com.kakao.talk.core.loco.model.proto.LocoLastCheckInRotateAttempt) r4
                if (r4 == 0) goto L55
                com.kakao.talk.core.loco.model.proto.h$a r5 = com.kakao.talk.core.loco.model.proto.h.INSTANCE
                com.google.protobuf.GeneratedMessageLite$b r4 = r4.toBuilder()
                kotlin.jvm.internal.Intrinsics.i(r4, r3)
                com.kakao.talk.core.loco.model.proto.LocoLastCheckInRotateAttempt$b r4 = (com.kakao.talk.core.loco.model.proto.LocoLastCheckInRotateAttempt.b) r4
                com.kakao.talk.core.loco.model.proto.h r3 = r5.a(r4)
                if (r1 == 0) goto L4a
                r3.c(r6)
                goto L4d
            L4a:
                r3.b(r6)
            L4d:
                kotlin.Unit r4 = kotlin.Unit.a
                com.kakao.talk.core.loco.model.proto.LocoLastCheckInRotateAttempt r3 = r3.a()
                if (r3 != 0) goto L73
            L55:
                com.kakao.talk.core.loco.model.proto.h$a r3 = com.kakao.talk.core.loco.model.proto.h.INSTANCE
                com.kakao.talk.core.loco.model.proto.LocoLastCheckInRotateAttempt$b r4 = com.kakao.talk.core.loco.model.proto.LocoLastCheckInRotateAttempt.newBuilder()
                java.lang.String r5 = "newBuilder(...)"
                kotlin.jvm.internal.Intrinsics.i(r4, r5)
                com.kakao.talk.core.loco.model.proto.h r3 = r3.a(r4)
                if (r1 == 0) goto L6a
                r3.c(r6)
                goto L6d
            L6a:
                r3.b(r6)
            L6d:
                kotlin.Unit r6 = kotlin.Unit.a
                com.kakao.talk.core.loco.model.proto.LocoLastCheckInRotateAttempt r3 = r3.a()
            L73:
                r7.e(r2, r0, r3)
                com.kakao.talk.core.loco.model.proto.LocoGetConfStore r6 = r7.a()
                return r6
            L7b:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            */
            throw new UnsupportedOperationException("Method not decompiled: rq.c.C0471c.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: LocoGetConfDataSourceImpl.kt */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/kakao/talk/core/loco/model/proto/LocoGetConfStore;", "store"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.loco.setting.impl.LocoGetConfDataSourceImpl$updateLastCheckInRotateAttemptForWifi$2", f = "LocoGetConfDataSourceImpl.kt", l = {}, m = "invokeSuspend")
    @SourceDebugExtension
    public static final class d extends SuspendLambda implements Function2<LocoGetConfStore, Continuation<? super LocoGetConfStore>, Object> {
        public int C;
        public /* synthetic */ Object D;
        public final /* synthetic */ String E;
        public final /* synthetic */ int F;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str, int i, Continuation<? super d> continuation) {
            super(2, continuation);
            this.E = str;
            this.F = i;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(LocoGetConfStore locoGetConfStore, Continuation<? super LocoGetConfStore> continuation) {
            return create(locoGetConfStore, continuation).invokeSuspend(Unit.a);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            d dVar = new d(this.E, this.F, continuation);
            dVar.D = obj;
            return dVar;
        }

        /* JADX WARN: Removed duplicated region for block: B:8:0x004d  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                rx0.a.f()
                int r0 = r5.C
                if (r0 != 0) goto L6d
                kotlin.ResultKt.b(r6)
                java.lang.Object r6 = r5.D
                com.kakao.talk.core.loco.model.proto.LocoGetConfStore r6 = (com.kakao.talk.core.loco.model.proto.LocoGetConfStore) r6
                java.lang.String r0 = r5.E
                int r5 = r5.F
                com.kakao.talk.core.loco.model.proto.g$a r1 = com.kakao.talk.core.loco.model.proto.g.INSTANCE
                com.google.protobuf.GeneratedMessageLite$b r6 = r6.toBuilder()
                java.lang.String r2 = "toBuilder(...)"
                kotlin.jvm.internal.Intrinsics.i(r6, r2)
                com.kakao.talk.core.loco.model.proto.LocoGetConfStore$b r6 = (com.kakao.talk.core.loco.model.proto.LocoGetConfStore.b) r6
                com.kakao.talk.core.loco.model.proto.g r6 = r1.a(r6)
                Bb.c r1 = r6.c()
                Bb.c r3 = r6.c()
                java.lang.Object r3 = r3.get(r0)
                com.kakao.talk.core.loco.model.proto.LocoLastCheckInRotateAttempt r3 = (com.kakao.talk.core.loco.model.proto.LocoLastCheckInRotateAttempt) r3
                if (r3 == 0) goto L4d
                com.kakao.talk.core.loco.model.proto.h$a r4 = com.kakao.talk.core.loco.model.proto.h.INSTANCE
                com.google.protobuf.GeneratedMessageLite$b r3 = r3.toBuilder()
                kotlin.jvm.internal.Intrinsics.i(r3, r2)
                com.kakao.talk.core.loco.model.proto.LocoLastCheckInRotateAttempt$b r3 = (com.kakao.talk.core.loco.model.proto.LocoLastCheckInRotateAttempt.b) r3
                com.kakao.talk.core.loco.model.proto.h r2 = r4.a(r3)
                r2.d(r5)
                kotlin.Unit r3 = kotlin.Unit.a
                com.kakao.talk.core.loco.model.proto.LocoLastCheckInRotateAttempt r2 = r2.a()
                if (r2 != 0) goto L65
            L4d:
                com.kakao.talk.core.loco.model.proto.h$a r2 = com.kakao.talk.core.loco.model.proto.h.INSTANCE
                com.kakao.talk.core.loco.model.proto.LocoLastCheckInRotateAttempt$b r3 = com.kakao.talk.core.loco.model.proto.LocoLastCheckInRotateAttempt.newBuilder()
                java.lang.String r4 = "newBuilder(...)"
                kotlin.jvm.internal.Intrinsics.i(r3, r4)
                com.kakao.talk.core.loco.model.proto.h r2 = r2.a(r3)
                r2.d(r5)
                kotlin.Unit r5 = kotlin.Unit.a
                com.kakao.talk.core.loco.model.proto.LocoLastCheckInRotateAttempt r2 = r2.a()
            L65:
                r6.e(r1, r0, r2)
                com.kakao.talk.core.loco.model.proto.LocoGetConfStore r5 = r6.a()
                return r5
            L6d:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            */
            throw new UnsupportedOperationException("Method not decompiled: rq.c.d.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public c(final Context context) {
        Intrinsics.j(context, "context");
        this.locoGetConfStore = LazyKt__LazyJVMKt.b(new Function0() { // from class: rq.b
            public final Object invoke() {
                return c.i(context);
            }
        });
    }

    public static final c3.h i(Context context) {
        return f.c(context);
    }

    @Override // qq.c
    public Object a(String str, boolean z, int i, Continuation<? super Unit> continuation) {
        Object objA = h().a(new C0471c(str, z, i, null), continuation);
        return objA == rx0.a.f() ? objA : Unit.a;
    }

    @Override // qq.c
    public Object b(String str, Continuation<? super Unit> continuation) {
        Object objA = h().a(new a(str, null), continuation);
        return objA == rx0.a.f() ? objA : Unit.a;
    }

    @Override // qq.b
    public uy0.g<LocoGetConfStore> c() {
        return h().getData();
    }

    @Override // qq.c
    public Object e(String str, int i, Continuation<? super Unit> continuation) {
        Object objA = h().a(new d(str, i, null), continuation);
        return objA == rx0.a.f() ? objA : Unit.a;
    }

    @Override // qq.c
    public Object f(String str, LocoGetConf locoGetConf, Continuation<? super Unit> continuation) {
        Object objA = h().a(new b(str, locoGetConf, null), continuation);
        return objA == rx0.a.f() ? objA : Unit.a;
    }

    public final c3.h<LocoGetConfStore> h() {
        return (c3.h) this.locoGetConfStore.getValue();
    }
}
