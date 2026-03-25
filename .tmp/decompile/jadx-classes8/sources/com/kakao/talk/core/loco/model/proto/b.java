package com.kakao.talk.core.loco.model.proto;

import com.google.protobuf.GeneratedMessageLite;
import com.kakao.talk.core.loco.model.proto.LocoGetConf;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LocoGetConfKt.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/kakao/talk/core/loco/model/proto/b;", "", "<init>", "()V", "a", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class b {
    public static final b a = new b();

    /* JADX INFO: compiled from: LocoGetConfKt.kt */
    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0001\u0007B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\tR$\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR$\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u00118G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R$\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u000b\u001a\u00020\u00178G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR$\u0010\u001f\u001a\u00020\u00172\u0006\u0010\u000b\u001a\u00020\u00178G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001d\u0010\u0019\"\u0004\b\u001e\u0010\u001bR$\u0010%\u001a\u00020 2\u0006\u0010\u000b\u001a\u00020 8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R$\u0010+\u001a\u00020&2\u0006\u0010\u000b\u001a\u00020&8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R$\u00101\u001a\u00020,2\u0006\u0010\u000b\u001a\u00020,8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b-\u0010.\"\u0004\b/\u00100¨\u00062"}, d2 = {"Lcom/kakao/talk/core/loco/model/proto/b$a;", "", "Lcom/kakao/talk/core/loco/model/proto/LocoGetConf$b;", "_builder", "<init>", "(Lcom/kakao/talk/core/loco/model/proto/LocoGetConf$b;)V", "Lcom/kakao/talk/core/loco/model/proto/LocoGetConf;", "a", "()Lcom/kakao/talk/core/loco/model/proto/LocoGetConf;", "Lcom/kakao/talk/core/loco/model/proto/LocoGetConf$b;", "", "value", "getRevision", "()I", "e", "(I)V", "revision", "Lcom/kakao/talk/core/loco/model/proto/LocoGetConf$TicketInfo;", "getTicket", "()Lcom/kakao/talk/core/loco/model/proto/LocoGetConf$TicketInfo;", "f", "(Lcom/kakao/talk/core/loco/model/proto/LocoGetConf$TicketInfo;)V", "ticket", "Lcom/kakao/talk/core/loco/model/proto/LocoGetConf$ConnInfo;", "getConnInfoForCellular", "()Lcom/kakao/talk/core/loco/model/proto/LocoGetConf$ConnInfo;", "b", "(Lcom/kakao/talk/core/loco/model/proto/LocoGetConf$ConnInfo;)V", "connInfoForCellular", "getConnInfoForWifi", "c", "connInfoForWifi", "Lcom/kakao/talk/core/loco/model/proto/LocoGetConf$TrailerInfo;", "getTrailerInfo", "()Lcom/kakao/talk/core/loco/model/proto/LocoGetConf$TrailerInfo;", "h", "(Lcom/kakao/talk/core/loco/model/proto/LocoGetConf$TrailerInfo;)V", "trailerInfo", "Lcom/kakao/talk/core/loco/model/proto/LocoGetConf$EtcInfo;", "getEtc", "()Lcom/kakao/talk/core/loco/model/proto/LocoGetConf$EtcInfo;", "d", "(Lcom/kakao/talk/core/loco/model/proto/LocoGetConf$EtcInfo;)V", "etc", "Lcom/kakao/talk/core/loco/model/proto/LocoGetConf$TrailerHighInfo;", "getTrailerHighInfo", "()Lcom/kakao/talk/core/loco/model/proto/LocoGetConf$TrailerHighInfo;", "g", "(Lcom/kakao/talk/core/loco/model/proto/LocoGetConf$TrailerHighInfo;)V", "trailerHighInfo", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final LocoGetConf.b _builder;

        /* JADX INFO: renamed from: com.kakao.talk.core.loco.model.proto.b$a$a, reason: collision with other inner class name and from kotlin metadata */
        /* JADX INFO: compiled from: LocoGetConfKt.kt */
        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/kakao/talk/core/loco/model/proto/b$a$a;", "", "<init>", "()V", "Lcom/kakao/talk/core/loco/model/proto/LocoGetConf$b;", "builder", "Lcom/kakao/talk/core/loco/model/proto/b$a;", "a", "(Lcom/kakao/talk/core/loco/model/proto/LocoGetConf$b;)Lcom/kakao/talk/core/loco/model/proto/b$a;", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @PublishedApi
            public final /* synthetic */ a a(LocoGetConf.b builder) {
                Intrinsics.j(builder, "builder");
                return new a(builder, null);
            }

            public Companion() {
            }
        }

        public /* synthetic */ a(LocoGetConf.b bVar, DefaultConstructorMarker defaultConstructorMarker) {
            this(bVar);
        }

        @PublishedApi
        public final /* synthetic */ LocoGetConf a() {
            GeneratedMessageLite generatedMessageLiteJ = this._builder.j();
            Intrinsics.i(generatedMessageLiteJ, "build(...)");
            return (LocoGetConf) generatedMessageLiteJ;
        }

        @JvmName
        public final void b(LocoGetConf.ConnInfo connInfo) {
            Intrinsics.j(connInfo, "value");
            this._builder.u(connInfo);
        }

        @JvmName
        public final void c(LocoGetConf.ConnInfo connInfo) {
            Intrinsics.j(connInfo, "value");
            this._builder.v(connInfo);
        }

        @JvmName
        public final void d(LocoGetConf.EtcInfo etcInfo) {
            Intrinsics.j(etcInfo, "value");
            this._builder.w(etcInfo);
        }

        @JvmName
        public final void e(int i) {
            this._builder.x(i);
        }

        @JvmName
        public final void f(LocoGetConf.TicketInfo ticketInfo) {
            Intrinsics.j(ticketInfo, "value");
            this._builder.y(ticketInfo);
        }

        @JvmName
        public final void g(LocoGetConf.TrailerHighInfo trailerHighInfo) {
            Intrinsics.j(trailerHighInfo, "value");
            this._builder.z(trailerHighInfo);
        }

        @JvmName
        public final void h(LocoGetConf.TrailerInfo trailerInfo) {
            Intrinsics.j(trailerInfo, "value");
            this._builder.B(trailerInfo);
        }

        public a(LocoGetConf.b bVar) {
            this._builder = bVar;
        }
    }
}
