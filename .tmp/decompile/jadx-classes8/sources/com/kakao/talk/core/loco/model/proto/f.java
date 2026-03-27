package com.kakao.talk.core.loco.model.proto;

import com.google.protobuf.GeneratedMessageLite;
import com.kakao.talk.core.loco.model.proto.LocoGetConf;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LocoGetConfKt.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b.\b\u0007\u0018\u0000 \u00152\u00020\u0001:\u0001\u0007B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\tR$\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR$\u0010\u0013\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000fR$\u0010\u0016\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0014\u0010\r\"\u0004\b\u0015\u0010\u000fR$\u0010\u0019\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0017\u0010\r\"\u0004\b\u0018\u0010\u000fR$\u0010\u001c\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001a\u0010\r\"\u0004\b\u001b\u0010\u000fR$\u0010\u001f\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001d\u0010\r\"\u0004\b\u001e\u0010\u000fR$\u0010\"\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b \u0010\r\"\u0004\b!\u0010\u000fR$\u0010%\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b#\u0010\r\"\u0004\b$\u0010\u000fR$\u0010(\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b&\u0010\r\"\u0004\b'\u0010\u000fR$\u0010+\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b)\u0010\r\"\u0004\b*\u0010\u000fR$\u0010.\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b,\u0010\r\"\u0004\b-\u0010\u000fR$\u00101\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b/\u0010\r\"\u0004\b0\u0010\u000fR$\u00104\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b2\u0010\r\"\u0004\b3\u0010\u000fR$\u00107\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b5\u0010\r\"\u0004\b6\u0010\u000f¨\u00068"}, d2 = {"Lcom/kakao/talk/core/loco/model/proto/f;", "", "Lcom/kakao/talk/core/loco/model/proto/LocoGetConf$TrailerInfo$a;", "_builder", "<init>", "(Lcom/kakao/talk/core/loco/model/proto/LocoGetConf$TrailerInfo$a;)V", "Lcom/kakao/talk/core/loco/model/proto/LocoGetConf$TrailerInfo;", "a", "()Lcom/kakao/talk/core/loco/model/proto/LocoGetConf$TrailerInfo;", "Lcom/kakao/talk/core/loco/model/proto/LocoGetConf$TrailerInfo$a;", "", "value", "getTokenExpireTime", "()I", "k", "(I)V", "tokenExpireTime", "getResolution", "i", "resolution", "getCompRatio", "b", "compRatio", "getResolutionHd", "j", "resolutionHd", "getCompRatioHd", "c", "compRatioHd", "getConcurrentDownLimit", "d", "concurrentDownLimit", "getConcurrentUpLimit", "e", "concurrentUpLimit", "getMaxRelaySize", "h", "maxRelaySize", "getDownCheckSize", "g", "downCheckSize", "getUpMaxSize", "l", "upMaxSize", "getVideoUpMaxSize", "o", "videoUpMaxSize", "getVideoTranscodingBitrate", "m", "videoTranscodingBitrate", "getVideoTranscodingResolution", "n", "videoTranscodingResolution", "getContentExpireTime", "f", "contentExpireTime", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class f {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final LocoGetConf.TrailerInfo.a _builder;

    /* JADX INFO: renamed from: com.kakao.talk.core.loco.model.proto.f$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: LocoGetConfKt.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/kakao/talk/core/loco/model/proto/f$a;", "", "<init>", "()V", "Lcom/kakao/talk/core/loco/model/proto/LocoGetConf$TrailerInfo$a;", "builder", "Lcom/kakao/talk/core/loco/model/proto/f;", "a", "(Lcom/kakao/talk/core/loco/model/proto/LocoGetConf$TrailerInfo$a;)Lcom/kakao/talk/core/loco/model/proto/f;", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @PublishedApi
        public final /* synthetic */ f a(LocoGetConf.TrailerInfo.a builder) {
            Intrinsics.j(builder, "builder");
            return new f(builder, null);
        }

        public Companion() {
        }
    }

    public /* synthetic */ f(LocoGetConf.TrailerInfo.a aVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar);
    }

    @PublishedApi
    public final /* synthetic */ LocoGetConf.TrailerInfo a() {
        GeneratedMessageLite generatedMessageLiteJ = this._builder.j();
        Intrinsics.i(generatedMessageLiteJ, "build(...)");
        return (LocoGetConf.TrailerInfo) generatedMessageLiteJ;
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

    @JvmName
    public final void e(int i) {
        this._builder.x(i);
    }

    @JvmName
    public final void f(int i) {
        this._builder.y(i);
    }

    @JvmName
    public final void g(int i) {
        this._builder.z(i);
    }

    @JvmName
    public final void h(int i) {
        this._builder.B(i);
    }

    @JvmName
    public final void i(int i) {
        this._builder.C(i);
    }

    @JvmName
    public final void j(int i) {
        this._builder.D(i);
    }

    @JvmName
    public final void k(int i) {
        this._builder.E(i);
    }

    @JvmName
    public final void l(int i) {
        this._builder.F(i);
    }

    @JvmName
    public final void m(int i) {
        this._builder.G(i);
    }

    @JvmName
    public final void n(int i) {
        this._builder.H(i);
    }

    @JvmName
    public final void o(int i) {
        this._builder.I(i);
    }

    public f(LocoGetConf.TrailerInfo.a aVar) {
        this._builder = aVar;
    }
}
