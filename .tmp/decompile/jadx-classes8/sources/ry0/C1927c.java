package ry0;

import Kp.b;
import Kp.o;
import Kp.r;
import java.util.Arrays;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt__StringsKt;
import rx0.a;
import ry0.N;
import ry0.O;
import ry0.d0;
import ry0.i;

/* JADX INFO: renamed from: dr.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: TrackerBuilder.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010%\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00102\u00020\u0001:\u0001\u001fB!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\f\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\f\u0010\rJ%\u0010\u0010\u001a\u00020\u00002\u0016\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0014\u001a\u00020\u00002\u0014\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\u001eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\u001f\u0010$R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b!\u0010%\u001a\u0004\b&\u0010'R\"\u0010*\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010)R%\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\f\u0010)\u001a\u0004\b\"\u0010+¨\u0006,"}, d2 = {"Ldr/c;", "", "", "pageId", "", "actionId", "", "timeStamp", "<init>", "(Ljava/lang/String;IJ)V", "key", "value", "e", "(Ljava/lang/String;Ljava/lang/String;)Ldr/c;", "", "metaDataMap", "f", "(Ljava/util/Map;)Ldr/c;", "Lkotlin/Pair;", "metaData", "g", "(Lkotlin/Pair;)Ldr/c;", "", "h", "()V", "other", "", "equals", "(Ljava/lang/Object;)Z", "toString", "()Ljava/lang/String;", "a", "Ljava/lang/String;", "c", "b", "I", "()I", "J", "d", "()J", "", "Ljava/util/Map;", "_metaData", "()Ljava/util/Map;", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C1927c {
    public static final int g = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final String pageId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final int actionId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final long timeStamp;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Map<String, String> _metaData;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Map<String, String> metaData;

    /* JADX INFO: renamed from: dr.c$b, reason: from Kotlin metadata */
    /* JADX INFO: compiled from: TrackerBuilder.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.core.tracker.TrackerBuilder$track$1", f = "TrackerBuilder.kt", l = {57}, m = "invokeSuspend")
    @SourceDebugExtension
    public static final class M extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;

        public M(Continuation<? super M> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C1927c.this.new M(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                b bVar = b.a;
                Object objInvoke = r.e(o.INSTANCE, InterfaceC1926b.class).invoke();
                if (objInvoke == null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.kakao.talk.core.tracker.Tracker");
                }
                InterfaceC1926b interfaceC1926b = (InterfaceC1926b) objInvoke;
                String pageId = C1927c.this.getPageId();
                int actionId = C1927c.this.getActionId();
                Map<String, String> mapB = C1927c.this.b();
                long timeStamp = C1927c.this.getTimeStamp();
                this.C = 1;
                if (interfaceC1926b.e(pageId, actionId, mapB, timeStamp, this) == objF) {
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

    public C1927c(String str, int i, long j) {
        Intrinsics.j(str, "pageId");
        this.pageId = str;
        this.actionId = i;
        this.timeStamp = j;
        TreeMap treeMap = new TreeMap();
        this._metaData = treeMap;
        this.metaData = treeMap;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getActionId() {
        return this.actionId;
    }

    public final Map<String, String> b() {
        return this.metaData;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getPageId() {
        return this.pageId;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final long getTimeStamp() {
        return this.timeStamp;
    }

    public final C1927c e(String key, String value) {
        Intrinsics.j(key, "key");
        if (key.length() > 0 && value != null && (!StringsKt__StringsKt.z0(value))) {
            this._metaData.put(key, value);
        }
        return this;
    }

    public boolean equals(Object other) {
        if (other instanceof C1927c) {
            C1927c c1927c = (C1927c) other;
            if (this.pageId.contentEquals(c1927c.pageId) && this.actionId == c1927c.actionId) {
                return true;
            }
        }
        return false;
    }

    public final C1927c f(Map<String, String> metaDataMap) {
        if (metaDataMap != null) {
            this._metaData.putAll(metaDataMap);
        }
        return this;
    }

    public final C1927c g(Pair<String, String> metaData) {
        Intrinsics.j(metaData, "metaData");
        e((String) metaData.g(), (String) metaData.h());
        return this;
    }

    public final void h() {
        if (StringsKt__StringsKt.z0(this.pageId) || this.actionId == -1) {
            return;
        }
        b bVar = b.a;
        Object objInvoke = r.e(o.INSTANCE, InterfaceC1926b.class).invoke();
        if (objInvoke == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.kakao.talk.core.tracker.Tracker");
        }
        ((InterfaceC1926b) objInvoke).f(this.pageId);
        i.d(N.a(d0.a()), (CoroutineContext) null, (O) null, new M(null), 3, (Object) null);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.pageId);
        sb.append('.');
        StringCompanionObject stringCompanionObject = StringCompanionObject.a;
        String str = String.format(Locale.US, "%02d", Arrays.copyOf(new Object[]{Integer.valueOf(this.actionId)}, 1));
        Intrinsics.i(str, "format(...)");
        sb.append(str);
        if (!this.metaData.isEmpty()) {
            StringBuilder sb2 = new StringBuilder();
            for (Map.Entry<String, String> entry : this.metaData.entrySet()) {
                sb2.append(entry.getKey() + "=" + entry.getValue() + ",");
            }
            sb2.deleteCharAt(sb2.length() - 1);
            sb.append("[" + sb2.toString() + "]");
        }
        return sb.toString();
    }

    public /* synthetic */ C1927c(String str, int i, long j, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i, (i2 & 4) != 0 ? System.currentTimeMillis() : j);
    }
}
