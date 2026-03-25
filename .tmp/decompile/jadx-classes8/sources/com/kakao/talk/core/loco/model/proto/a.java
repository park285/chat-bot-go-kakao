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
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u001c\n\u0000\n\u0002\u0010\u0002\n\u0002\b%\b\u0007\u0018\u0000 \u000e2\u00020\u0001:\u0001\u0007B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0007\u0010\bJ-\u0010\u000e\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\t2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\n0\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0010R$\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\n8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R$\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\n8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0017\u0010\u0013\"\u0004\b\u0018\u0010\u0015R$\u0010\u001c\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\n8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001a\u0010\u0013\"\u0004\b\u001b\u0010\u0015R$\u0010\u001f\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\n8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001d\u0010\u0013\"\u0004\b\u001e\u0010\u0015R$\u0010\"\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\n8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b \u0010\u0013\"\u0004\b!\u0010\u0015R$\u0010%\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\n8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b#\u0010\u0013\"\u0004\b$\u0010\u0015R$\u0010(\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\n8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b&\u0010\u0013\"\u0004\b'\u0010\u0015R$\u0010+\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\n8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b)\u0010\u0013\"\u0004\b*\u0010\u0015R\u001d\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\t8F¢\u0006\u0006\u001a\u0004\b,\u0010-R$\u00101\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\n8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b/\u0010\u0013\"\u0004\b0\u0010\u0015¨\u00062"}, d2 = {"Lcom/kakao/talk/core/loco/model/proto/a;", "", "Lcom/kakao/talk/core/loco/model/proto/LocoGetConf$ConnInfo$a;", "_builder", "<init>", "(Lcom/kakao/talk/core/loco/model/proto/LocoGetConf$ConnInfo$a;)V", "Lcom/kakao/talk/core/loco/model/proto/LocoGetConf$ConnInfo;", "a", "()Lcom/kakao/talk/core/loco/model/proto/LocoGetConf$ConnInfo;", "LBb/b;", "", "", "values", "", "b", "(LBb/b;Ljava/lang/Iterable;)V", "Lcom/kakao/talk/core/loco/model/proto/LocoGetConf$ConnInfo$a;", "value", "getBgKeepItv", "()I", "d", "(I)V", "bgKeepItv", "getBgReconnItv", "f", "bgReconnItv", "getBgPingItv", "e", "bgPingItv", "getFgPingItv", "i", "fgPingItv", "getConnTimeout", "h", "connTimeout", "getRecvHeaderTimeout", "l", "recvHeaderTimeout", "getInSegTimeout", "j", "inSegTimeout", "getOutSegTimeout", "k", "outSegTimeout", "c", "()LBb/b;", "ports", "getBlockSendBufSize", "g", "blockSendBufSize", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class a {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final LocoGetConf.ConnInfo.a _builder;

    /* JADX INFO: renamed from: com.kakao.talk.core.loco.model.proto.a$a, reason: collision with other inner class name and from kotlin metadata */
    /* JADX INFO: compiled from: LocoGetConfKt.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/kakao/talk/core/loco/model/proto/a$a;", "", "<init>", "()V", "Lcom/kakao/talk/core/loco/model/proto/LocoGetConf$ConnInfo$a;", "builder", "Lcom/kakao/talk/core/loco/model/proto/a;", "a", "(Lcom/kakao/talk/core/loco/model/proto/LocoGetConf$ConnInfo$a;)Lcom/kakao/talk/core/loco/model/proto/a;", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @PublishedApi
        public final /* synthetic */ a a(LocoGetConf.ConnInfo.a builder) {
            Intrinsics.j(builder, "builder");
            return new a(builder, null);
        }

        public Companion() {
        }
    }

    public /* synthetic */ a(LocoGetConf.ConnInfo.a aVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar);
    }

    @PublishedApi
    public final /* synthetic */ LocoGetConf.ConnInfo a() {
        GeneratedMessageLite generatedMessageLiteJ = this._builder.j();
        Intrinsics.i(generatedMessageLiteJ, "build(...)");
        return (LocoGetConf.ConnInfo) generatedMessageLiteJ;
    }

    @JvmName
    public final /* synthetic */ void b(Bb.b bVar, Iterable iterable) {
        Intrinsics.j(bVar, "<this>");
        Intrinsics.j(iterable, "values");
        this._builder.u(iterable);
    }

    public final /* synthetic */ Bb.b c() {
        List<Integer> listV = this._builder.v();
        Intrinsics.i(listV, "getPortsList(...)");
        return new Bb.b(listV);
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

    public a(LocoGetConf.ConnInfo.a aVar) {
        this._builder = aVar;
    }
}
