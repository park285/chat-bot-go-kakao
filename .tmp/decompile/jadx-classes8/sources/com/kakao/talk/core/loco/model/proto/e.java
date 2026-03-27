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
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\n\b\u0007\u0018\u0000 \u000e2\u00020\u0001:\u0001\u0007B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\tR$\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR$\u0010\u0013\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000f¨\u0006\u0014"}, d2 = {"Lcom/kakao/talk/core/loco/model/proto/e;", "", "Lcom/kakao/talk/core/loco/model/proto/LocoGetConf$TrailerHighInfo$a;", "_builder", "<init>", "(Lcom/kakao/talk/core/loco/model/proto/LocoGetConf$TrailerHighInfo$a;)V", "Lcom/kakao/talk/core/loco/model/proto/LocoGetConf$TrailerHighInfo;", "a", "()Lcom/kakao/talk/core/loco/model/proto/LocoGetConf$TrailerHighInfo;", "Lcom/kakao/talk/core/loco/model/proto/LocoGetConf$TrailerHighInfo$a;", "", "value", "getVideoTranscodingBitrate", "()I", "b", "(I)V", "videoTranscodingBitrate", "getVideoTranscodingResolution", "c", "videoTranscodingResolution", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class e {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final LocoGetConf.TrailerHighInfo.a _builder;

    /* JADX INFO: renamed from: com.kakao.talk.core.loco.model.proto.e$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: LocoGetConfKt.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/kakao/talk/core/loco/model/proto/e$a;", "", "<init>", "()V", "Lcom/kakao/talk/core/loco/model/proto/LocoGetConf$TrailerHighInfo$a;", "builder", "Lcom/kakao/talk/core/loco/model/proto/e;", "a", "(Lcom/kakao/talk/core/loco/model/proto/LocoGetConf$TrailerHighInfo$a;)Lcom/kakao/talk/core/loco/model/proto/e;", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @PublishedApi
        public final /* synthetic */ e a(LocoGetConf.TrailerHighInfo.a builder) {
            Intrinsics.j(builder, "builder");
            return new e(builder, null);
        }

        public Companion() {
        }
    }

    public /* synthetic */ e(LocoGetConf.TrailerHighInfo.a aVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar);
    }

    @PublishedApi
    public final /* synthetic */ LocoGetConf.TrailerHighInfo a() {
        GeneratedMessageLite generatedMessageLiteJ = this._builder.j();
        Intrinsics.i(generatedMessageLiteJ, "build(...)");
        return (LocoGetConf.TrailerHighInfo) generatedMessageLiteJ;
    }

    @JvmName
    public final void b(int i) {
        this._builder.u(i);
    }

    @JvmName
    public final void c(int i) {
        this._builder.v(i);
    }

    public e(LocoGetConf.TrailerHighInfo.a aVar) {
        this._builder = aVar;
    }
}
