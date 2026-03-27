package com.kakao.talk.core.loco.model.proto;

import com.google.protobuf.GeneratedMessageLite;
import com.kakao.talk.core.loco.model.proto.LocoGetConfStore;
import java.util.Map;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LocoGetConfStoreKt.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 \u00172\u00020\u0001:\u0001\u0007B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0007\u0010\bJ5\u0010\u000f\u001a\u00020\u000e*\u0014\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00010\t2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J5\u0010\u0012\u001a\u00020\u000e*\u0014\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00010\t2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0012\u0010\u0013J-\u0010\u0014\u001a\u00020\u000e*\u0014\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00010\t2\u0006\u0010\f\u001a\u00020\nH\u0007¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0016R#\u0010\u0019\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00010\t8G¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R#\u0010\u001b\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00010\t8G¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0018¨\u0006\u001c"}, d2 = {"Lcom/kakao/talk/core/loco/model/proto/g;", "", "Lcom/kakao/talk/core/loco/model/proto/LocoGetConfStore$b;", "_builder", "<init>", "(Lcom/kakao/talk/core/loco/model/proto/LocoGetConfStore$b;)V", "Lcom/kakao/talk/core/loco/model/proto/LocoGetConfStore;", "a", "()Lcom/kakao/talk/core/loco/model/proto/LocoGetConfStore;", "LBb/c;", "", "Lcom/kakao/talk/core/loco/model/proto/LocoGetConf;", "key", "value", "", "d", "(LBb/c;Ljava/lang/String;Lcom/kakao/talk/core/loco/model/proto/LocoGetConf;)V", "Lcom/kakao/talk/core/loco/model/proto/LocoLastCheckInRotateAttempt;", "e", "(LBb/c;Ljava/lang/String;Lcom/kakao/talk/core/loco/model/proto/LocoLastCheckInRotateAttempt;)V", "f", "(LBb/c;Ljava/lang/String;)V", "Lcom/kakao/talk/core/loco/model/proto/LocoGetConfStore$b;", "b", "()LBb/c;", "configurations", "c", "lastCheckInRotateAttempt", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class g {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final LocoGetConfStore.b _builder;

    /* JADX INFO: renamed from: com.kakao.talk.core.loco.model.proto.g$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: LocoGetConfStoreKt.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/kakao/talk/core/loco/model/proto/g$a;", "", "<init>", "()V", "Lcom/kakao/talk/core/loco/model/proto/LocoGetConfStore$b;", "builder", "Lcom/kakao/talk/core/loco/model/proto/g;", "a", "(Lcom/kakao/talk/core/loco/model/proto/LocoGetConfStore$b;)Lcom/kakao/talk/core/loco/model/proto/g;", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @PublishedApi
        public final /* synthetic */ g a(LocoGetConfStore.b builder) {
            Intrinsics.j(builder, "builder");
            return new g(builder, null);
        }

        public Companion() {
        }
    }

    public /* synthetic */ g(LocoGetConfStore.b bVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(bVar);
    }

    @PublishedApi
    public final /* synthetic */ LocoGetConfStore a() {
        GeneratedMessageLite generatedMessageLiteJ = this._builder.j();
        Intrinsics.i(generatedMessageLiteJ, "build(...)");
        return (LocoGetConfStore) generatedMessageLiteJ;
    }

    @JvmName
    public final /* synthetic */ Bb.c b() {
        Map<String, LocoGetConf> mapU = this._builder.u();
        Intrinsics.i(mapU, "getConfigurationsMap(...)");
        return new Bb.c(mapU);
    }

    @JvmName
    public final /* synthetic */ Bb.c c() {
        Map<String, LocoLastCheckInRotateAttempt> mapV = this._builder.v();
        Intrinsics.i(mapV, "getLastCheckInRotateAttemptMap(...)");
        return new Bb.c(mapV);
    }

    @JvmName
    public final void d(Bb.c<String, LocoGetConf, Object> cVar, String str, LocoGetConf locoGetConf) {
        Intrinsics.j(cVar, "<this>");
        Intrinsics.j(str, "key");
        Intrinsics.j(locoGetConf, "value");
        this._builder.w(str, locoGetConf);
    }

    @JvmName
    public final void e(Bb.c<String, LocoLastCheckInRotateAttempt, Object> cVar, String str, LocoLastCheckInRotateAttempt locoLastCheckInRotateAttempt) {
        Intrinsics.j(cVar, "<this>");
        Intrinsics.j(str, "key");
        Intrinsics.j(locoLastCheckInRotateAttempt, "value");
        this._builder.x(str, locoLastCheckInRotateAttempt);
    }

    @JvmName
    public final /* synthetic */ void f(Bb.c cVar, String str) {
        Intrinsics.j(cVar, "<this>");
        Intrinsics.j(str, "key");
        this._builder.y(str);
    }

    public g(LocoGetConfStore.b bVar) {
        this._builder = bVar;
    }
}
