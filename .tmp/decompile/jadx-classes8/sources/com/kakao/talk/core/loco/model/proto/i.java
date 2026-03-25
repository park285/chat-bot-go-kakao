package com.kakao.talk.core.loco.model.proto;

import com.google.protobuf.GeneratedMessageLite;
import com.kakao.talk.core.loco.model.proto.LocoPref;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LocoPrefKt.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u0000 \u000e2\u00020\u0001:\u0001\u0007B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\tR$\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/kakao/talk/core/loco/model/proto/i;", "", "Lcom/kakao/talk/core/loco/model/proto/LocoPref$b;", "_builder", "<init>", "(Lcom/kakao/talk/core/loco/model/proto/LocoPref$b;)V", "Lcom/kakao/talk/core/loco/model/proto/LocoPref;", "a", "()Lcom/kakao/talk/core/loco/model/proto/LocoPref;", "Lcom/kakao/talk/core/loco/model/proto/LocoPref$b;", "", "value", "getBookingRequired", "()Z", "b", "(Z)V", "bookingRequired", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class i {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final LocoPref.b _builder;

    /* JADX INFO: renamed from: com.kakao.talk.core.loco.model.proto.i$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: LocoPrefKt.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/kakao/talk/core/loco/model/proto/i$a;", "", "<init>", "()V", "Lcom/kakao/talk/core/loco/model/proto/LocoPref$b;", "builder", "Lcom/kakao/talk/core/loco/model/proto/i;", "a", "(Lcom/kakao/talk/core/loco/model/proto/LocoPref$b;)Lcom/kakao/talk/core/loco/model/proto/i;", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @PublishedApi
        public final /* synthetic */ i a(LocoPref.b builder) {
            Intrinsics.j(builder, "builder");
            return new i(builder, null);
        }

        public Companion() {
        }
    }

    public /* synthetic */ i(LocoPref.b bVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(bVar);
    }

    @PublishedApi
    public final /* synthetic */ LocoPref a() {
        GeneratedMessageLite generatedMessageLiteJ = this._builder.j();
        Intrinsics.i(generatedMessageLiteJ, "build(...)");
        return (LocoPref) generatedMessageLiteJ;
    }

    @JvmName
    public final void b(boolean z) {
        this._builder.u(z);
    }

    public i(LocoPref.b bVar) {
        this._builder = bVar;
    }
}
