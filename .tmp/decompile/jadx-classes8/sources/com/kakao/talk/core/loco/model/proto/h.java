package com.kakao.talk.core.loco.model.proto;

import com.google.protobuf.GeneratedMessageLite;
import com.kakao.talk.core.loco.model.proto.LocoLastCheckInRotateAttempt;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LocoLastCheckInRotateAttemptKt.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\r\b\u0007\u0018\u0000 \u00122\u00020\u0001:\u0001\u0007B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\tR$\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR$\u0010\u0013\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000fR$\u0010\u0016\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0014\u0010\r\"\u0004\b\u0015\u0010\u000f¨\u0006\u0017"}, d2 = {"Lcom/kakao/talk/core/loco/model/proto/h;", "", "Lcom/kakao/talk/core/loco/model/proto/LocoLastCheckInRotateAttempt$b;", "_builder", "<init>", "(Lcom/kakao/talk/core/loco/model/proto/LocoLastCheckInRotateAttempt$b;)V", "Lcom/kakao/talk/core/loco/model/proto/LocoLastCheckInRotateAttempt;", "a", "()Lcom/kakao/talk/core/loco/model/proto/LocoLastCheckInRotateAttempt;", "Lcom/kakao/talk/core/loco/model/proto/LocoLastCheckInRotateAttempt$b;", "", "value", "getCellularIpv6", "()I", "c", "(I)V", "cellularIpv6", "getCellularIpv4", "b", "cellularIpv4", "getWifi", "d", "wifi", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class h {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final LocoLastCheckInRotateAttempt.b _builder;

    /* JADX INFO: renamed from: com.kakao.talk.core.loco.model.proto.h$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: LocoLastCheckInRotateAttemptKt.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/kakao/talk/core/loco/model/proto/h$a;", "", "<init>", "()V", "Lcom/kakao/talk/core/loco/model/proto/LocoLastCheckInRotateAttempt$b;", "builder", "Lcom/kakao/talk/core/loco/model/proto/h;", "a", "(Lcom/kakao/talk/core/loco/model/proto/LocoLastCheckInRotateAttempt$b;)Lcom/kakao/talk/core/loco/model/proto/h;", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @PublishedApi
        public final /* synthetic */ h a(LocoLastCheckInRotateAttempt.b builder) {
            Intrinsics.j(builder, "builder");
            return new h(builder, null);
        }

        public Companion() {
        }
    }

    public /* synthetic */ h(LocoLastCheckInRotateAttempt.b bVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(bVar);
    }

    @PublishedApi
    public final /* synthetic */ LocoLastCheckInRotateAttempt a() {
        GeneratedMessageLite generatedMessageLiteJ = this._builder.j();
        Intrinsics.i(generatedMessageLiteJ, "build(...)");
        return (LocoLastCheckInRotateAttempt) generatedMessageLiteJ;
    }

    @JvmName
    public final void b(int i) {
        this._builder.u(i);
    }

    @JvmName
    public final void c(int i) {
        this._builder.v(i);
    }

    @JvmName
    public final void d(int i) {
        this._builder.w(i);
    }

    public h(LocoLastCheckInRotateAttempt.b bVar) {
        this._builder = bVar;
    }
}
