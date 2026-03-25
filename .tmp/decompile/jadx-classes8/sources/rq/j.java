package rq;

import android.content.Context;
import android.telephony.TelephonyManager;
import androidx.datastore.core.CorruptionException;
import com.kakao.talk.core.loco.model.proto.LocoGetConf;
import com.kakao.talk.core.loco.model.proto.LocoGetConfStore;
import java.io.File;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference2Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import ry0.M;

/* JADX INFO: compiled from: LocoGetConfDataSourceImpl.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u0000 $2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0010B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0002H\u0096@¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0096@¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\r\u001a\u00020\fH\u0096@¢\u0006\u0004\b\r\u0010\u000eR\u001b\u0010\u0014\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0017\u001a\u0004\u0018\u00010\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0016R%\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018*\u00020\u00038BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR!\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00190\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010\u0011\u001a\u0004\b!\u0010\"¨\u0006%"}, d2 = {"Lrq/j;", "Lc3/f;", "Lcom/kakao/talk/core/loco/model/proto/LocoGetConfStore;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "currentData", "", "n", "(Lcom/kakao/talk/core/loco/model/proto/LocoGetConfStore;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "m", "", "b", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "a", "Lkotlin/Lazy;", "i", "()Ljava/lang/String;", "mccmnc", "Ljava/io/File;", "Ljava/io/File;", "file", "Lc3/h;", "Lcom/kakao/talk/core/loco/model/proto/LocoGetConf;", "c", "Lkotlin/properties/ReadOnlyProperty;", "h", "(Landroid/content/Context;)Lc3/h;", "locoGetConf", "Luy0/g;", "d", "g", "()Luy0/g;", "lastLocoGetConf", "e", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class j implements c3.f<LocoGetConfStore> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Lazy mccmnc;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final File file;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final ReadOnlyProperty locoGetConf;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Lazy lastLocoGetConf;
    public static final /* synthetic */ KProperty<Object>[] f = {Reflection.m(new PropertyReference2Impl(j.class, "locoGetConf", "getLocoGetConf(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", 0))};

    /* JADX INFO: compiled from: LocoGetConfDataSourceImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.loco.setting.impl.LocoGetConfMigtation", f = "LocoGetConfDataSourceImpl.kt", l = {65}, m = "migrate")
    public static final class b extends ContinuationImpl {
        public Object C;
        public /* synthetic */ Object D;
        public int F;

        public b(Continuation<? super b> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.D = obj;
            this.F |= Integer.MIN_VALUE;
            return j.this.c(null, this);
        }
    }

    public j(final Context context) {
        Object objB;
        Intrinsics.j(context, "context");
        this.mccmnc = LazyKt__LazyJVMKt.b(new Function0() { // from class: rq.g
            public final Object invoke() {
                return j.l(context);
            }
        });
        try {
            Result.Companion companion = Result.D;
            objB = Result.b(b3.b.a(context, "loco_get_conf.pb"));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.D;
            objB = Result.b(ResultKt.a(th));
        }
        this.file = (File) (Result.g(objB) ? null : objB);
        this.locoGetConf = b3.a.b("loco_get_conf.pb", tq.a.a, new d3.b(new Function1() { // from class: rq.h
            public final Object invoke(Object obj) {
                return j.k((CorruptionException) obj);
            }
        }), (Function1) null, (M) null, 24, (Object) null);
        this.lastLocoGetConf = LazyKt__LazyJVMKt.b(new Function0() { // from class: rq.i
            public final Object invoke() {
                return j.j(this.C, context);
            }
        });
    }

    public static final uy0.g j(j jVar, Context context) {
        return jVar.h(context).getData();
    }

    public static final LocoGetConf k(CorruptionException corruptionException) {
        Intrinsics.j(corruptionException, "it");
        LocoGetConf defaultInstance = LocoGetConf.getDefaultInstance();
        Intrinsics.i(defaultInstance, "getDefaultInstance(...)");
        return defaultInstance;
    }

    public static final String l(Context context) {
        String networkOperator;
        TelephonyManager telephonyManager = (TelephonyManager) D2.b.getSystemService(context, TelephonyManager.class);
        return (telephonyManager == null || (networkOperator = telephonyManager.getNetworkOperator()) == null) ? "" : networkOperator;
    }

    public Object b(Continuation<? super Unit> continuation) {
        try {
            File file = this.file;
            if (file != null && file.exists()) {
                this.file.delete();
            }
        } catch (Throwable unused) {
        }
        return Unit.a;
    }

    public final uy0.g<LocoGetConf> g() {
        return (uy0.g) this.lastLocoGetConf.getValue();
    }

    public final c3.h<LocoGetConf> h(Context context) {
        return (c3.h) this.locoGetConf.getValue(context, f[0]);
    }

    public final String i() {
        return (String) this.mccmnc.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object c(com.kakao.talk.core.loco.model.proto.LocoGetConfStore r4, kotlin.coroutines.Continuation<? super com.kakao.talk.core.loco.model.proto.LocoGetConfStore> r5) {
        /*
            r3 = this;
            boolean r4 = r5 instanceof rq.j.b
            if (r4 == 0) goto L13
            r4 = r5
            rq.j$b r4 = (rq.j.b) r4
            int r0 = r4.F
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r0 & r1
            if (r2 == 0) goto L13
            int r0 = r0 - r1
            r4.F = r0
            goto L18
        L13:
            rq.j$b r4 = new rq.j$b
            r4.<init>(r5)
        L18:
            java.lang.Object r5 = r4.D
            java.lang.Object r0 = rx0.a.f()
            int r1 = r4.F
            r2 = 1
            if (r1 == 0) goto L35
            if (r1 != r2) goto L2d
            java.lang.Object r3 = r4.C
            rq.j r3 = (rq.j) r3
            kotlin.ResultKt.b(r5)     // Catch: java.lang.Throwable -> L78
            goto L49
        L2d:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            r3.<init>(r4)
            throw r3
        L35:
            kotlin.ResultKt.b(r5)
            kotlin.Result$Companion r5 = kotlin.Result.D     // Catch: java.lang.Throwable -> L78
            uy0.g r5 = r3.g()     // Catch: java.lang.Throwable -> L78
            r4.C = r3     // Catch: java.lang.Throwable -> L78
            r4.F = r2     // Catch: java.lang.Throwable -> L78
            java.lang.Object r5 = uy0.i.I(r5, r4)     // Catch: java.lang.Throwable -> L78
            if (r5 != r0) goto L49
            return r0
        L49:
            if (r5 == 0) goto L70
            com.kakao.talk.core.loco.model.proto.LocoGetConf r5 = (com.kakao.talk.core.loco.model.proto.LocoGetConf) r5     // Catch: java.lang.Throwable -> L78
            com.kakao.talk.core.loco.model.proto.g$a r4 = com.kakao.talk.core.loco.model.proto.g.INSTANCE     // Catch: java.lang.Throwable -> L78
            com.kakao.talk.core.loco.model.proto.LocoGetConfStore$b r0 = com.kakao.talk.core.loco.model.proto.LocoGetConfStore.newBuilder()     // Catch: java.lang.Throwable -> L78
            java.lang.String r1 = "newBuilder(...)"
            kotlin.jvm.internal.Intrinsics.i(r0, r1)     // Catch: java.lang.Throwable -> L78
            com.kakao.talk.core.loco.model.proto.g r4 = r4.a(r0)     // Catch: java.lang.Throwable -> L78
            Bb.c r0 = r4.b()     // Catch: java.lang.Throwable -> L78
            java.lang.String r3 = r3.i()     // Catch: java.lang.Throwable -> L78
            r4.d(r0, r3, r5)     // Catch: java.lang.Throwable -> L78
            com.kakao.talk.core.loco.model.proto.LocoGetConfStore r3 = r4.a()     // Catch: java.lang.Throwable -> L78
            java.lang.Object r3 = kotlin.Result.b(r3)     // Catch: java.lang.Throwable -> L78
            goto L83
        L70:
            java.lang.String r3 = "Required value was null."
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L78
            r4.<init>(r3)     // Catch: java.lang.Throwable -> L78
            throw r4     // Catch: java.lang.Throwable -> L78
        L78:
            r3 = move-exception
            kotlin.Result$Companion r4 = kotlin.Result.D
            java.lang.Object r3 = kotlin.ResultKt.a(r3)
            java.lang.Object r3 = kotlin.Result.b(r3)
        L83:
            com.kakao.talk.core.loco.model.proto.LocoGetConfStore r4 = com.kakao.talk.core.loco.model.proto.LocoGetConfStore.getDefaultInstance()
            boolean r5 = kotlin.Result.g(r3)
            if (r5 == 0) goto L8e
            r3 = r4
        L8e:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: rq.j.c(com.kakao.talk.core.loco.model.proto.LocoGetConfStore, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public Object a(LocoGetConfStore locoGetConfStore, Continuation<? super Boolean> continuation) {
        File file = this.file;
        boolean z = false;
        if (file != null && file.exists()) {
            z = true;
        }
        return Boxing.a(z);
    }
}
