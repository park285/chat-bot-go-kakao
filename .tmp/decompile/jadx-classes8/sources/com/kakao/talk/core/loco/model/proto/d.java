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
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u001c\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\b\u0007\u0018\u0000 \u000e2\u00020\u0001:\u0001\u0007B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0007\u0010\bJ-\u0010\u000e\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\t2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\n0\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ-\u0010\u0010\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\t2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\n0\u000bH\u0007¢\u0006\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0011R\u001d\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\t8F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\t8F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0013¨\u0006\u0017"}, d2 = {"Lcom/kakao/talk/core/loco/model/proto/d;", "", "Lcom/kakao/talk/core/loco/model/proto/LocoGetConf$TicketInfo$a;", "_builder", "<init>", "(Lcom/kakao/talk/core/loco/model/proto/LocoGetConf$TicketInfo$a;)V", "Lcom/kakao/talk/core/loco/model/proto/LocoGetConf$TicketInfo;", "a", "()Lcom/kakao/talk/core/loco/model/proto/LocoGetConf$TicketInfo;", "LBb/b;", "", "", "values", "", "b", "(LBb/b;Ljava/lang/Iterable;)V", "c", "Lcom/kakao/talk/core/loco/model/proto/LocoGetConf$TicketInfo$a;", "d", "()LBb/b;", "lsl", "e", "lsl6", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class d {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final LocoGetConf.TicketInfo.a _builder;

    /* JADX INFO: renamed from: com.kakao.talk.core.loco.model.proto.d$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: LocoGetConfKt.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/kakao/talk/core/loco/model/proto/d$a;", "", "<init>", "()V", "Lcom/kakao/talk/core/loco/model/proto/LocoGetConf$TicketInfo$a;", "builder", "Lcom/kakao/talk/core/loco/model/proto/d;", "a", "(Lcom/kakao/talk/core/loco/model/proto/LocoGetConf$TicketInfo$a;)Lcom/kakao/talk/core/loco/model/proto/d;", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @PublishedApi
        public final /* synthetic */ d a(LocoGetConf.TicketInfo.a builder) {
            Intrinsics.j(builder, "builder");
            return new d(builder, null);
        }

        public Companion() {
        }
    }

    public /* synthetic */ d(LocoGetConf.TicketInfo.a aVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar);
    }

    @PublishedApi
    public final /* synthetic */ LocoGetConf.TicketInfo a() {
        GeneratedMessageLite generatedMessageLiteJ = this._builder.j();
        Intrinsics.i(generatedMessageLiteJ, "build(...)");
        return (LocoGetConf.TicketInfo) generatedMessageLiteJ;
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
        Intrinsics.i(listX, "getLslList(...)");
        return new Bb.b<>(listX);
    }

    public final Bb.b<String, Object> e() {
        List<String> listW = this._builder.w();
        Intrinsics.i(listW, "getLsl6List(...)");
        return new Bb.b<>(listW);
    }

    public d(LocoGetConf.TicketInfo.a aVar) {
        this._builder = aVar;
    }
}
