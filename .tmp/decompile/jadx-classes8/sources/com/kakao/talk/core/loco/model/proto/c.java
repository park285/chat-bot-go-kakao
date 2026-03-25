package com.kakao.talk.core.loco.model.proto;

import com.google.protobuf.GeneratedMessageLite;
import com.kakao.talk.core.loco.model.proto.LocoGetConf;
import java.util.List;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LocoGetConfKt.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u001c\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0014\b\u0007\u0018\u0000 \u000e2\u00020\u0001:\u0001\u0007B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0007\u0010\bJ-\u0010\u000e\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\t2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\n0\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ-\u0010\u0010\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\t2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\n0\u000bH\u0007¢\u0006\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0011R$\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00128G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R$\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00128G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0019\u0010\u0015\"\u0004\b\u001a\u0010\u0017R\u001d\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\t8F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u001d\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\t8F¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u001dR$\u0010%\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\n8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$¨\u0006&"}, d2 = {"Lcom/kakao/talk/core/loco/model/proto/c;", "", "Lcom/kakao/talk/core/loco/model/proto/LocoGetConf$EtcInfo$a;", "_builder", "<init>", "(Lcom/kakao/talk/core/loco/model/proto/LocoGetConf$EtcInfo$a;)V", "Lcom/kakao/talk/core/loco/model/proto/LocoGetConf$EtcInfo;", "a", "()Lcom/kakao/talk/core/loco/model/proto/LocoGetConf$EtcInfo;", "LBb/b;", "", "", "values", "", "b", "(LBb/b;Ljava/lang/Iterable;)V", "c", "Lcom/kakao/talk/core/loco/model/proto/LocoGetConf$EtcInfo$a;", "", "value", "getWriteRetryTimeout", "()I", "h", "(I)V", "writeRetryTimeout", "getWakeLockTimeout", "g", "wakeLockTimeout", "d", "()LBb/b;", "traceRouteHost", "e", "traceRouteHost6", "getConnectivityCheckUrl", "()Ljava/lang/String;", "f", "(Ljava/lang/String;)V", "connectivityCheckUrl", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class c {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final LocoGetConf.EtcInfo.a _builder;

    /* JADX INFO: renamed from: com.kakao.talk.core.loco.model.proto.c$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: LocoGetConfKt.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/kakao/talk/core/loco/model/proto/c$a;", "", "<init>", "()V", "Lcom/kakao/talk/core/loco/model/proto/LocoGetConf$EtcInfo$a;", "builder", "Lcom/kakao/talk/core/loco/model/proto/c;", "a", "(Lcom/kakao/talk/core/loco/model/proto/LocoGetConf$EtcInfo$a;)Lcom/kakao/talk/core/loco/model/proto/c;", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @PublishedApi
        public final /* synthetic */ c a(LocoGetConf.EtcInfo.a builder) {
            Intrinsics.j(builder, "builder");
            return new c(builder, null);
        }

        public Companion() {
        }
    }

    public /* synthetic */ c(LocoGetConf.EtcInfo.a aVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar);
    }

    @PublishedApi
    public final /* synthetic */ LocoGetConf.EtcInfo a() {
        GeneratedMessageLite generatedMessageLiteJ = this._builder.j();
        Intrinsics.i(generatedMessageLiteJ, "build(...)");
        return (LocoGetConf.EtcInfo) generatedMessageLiteJ;
    }

    @JvmName
    public final /* synthetic */ void b(Bb.b bVar, Iterable iterable) {
        Intrinsics.j(bVar, "<this>");
        Intrinsics.j(iterable, "values");
        this._builder.u(iterable);
    }

    @JvmName
    public final /* synthetic */ void c(Bb.b bVar, Iterable iterable) {
        Intrinsics.j(bVar, "<this>");
        Intrinsics.j(iterable, "values");
        this._builder.v(iterable);
    }

    public final Bb.b<String, Object> d() {
        List<String> listX = this._builder.x();
        Intrinsics.i(listX, "getTraceRouteHostList(...)");
        return new Bb.b<>(listX);
    }

    public final Bb.b<String, Object> e() {
        List<String> listW = this._builder.w();
        Intrinsics.i(listW, "getTraceRouteHost6List(...)");
        return new Bb.b<>(listW);
    }

    @JvmName
    public final void f(String str) {
        Intrinsics.j(str, "value");
        this._builder.y(str);
    }

    @JvmName
    public final void g(int i) {
        this._builder.z(i);
    }

    @JvmName
    public final void h(int i) {
        this._builder.B(i);
    }

    public c(LocoGetConf.EtcInfo.a aVar) {
        this._builder = aVar;
    }
}
