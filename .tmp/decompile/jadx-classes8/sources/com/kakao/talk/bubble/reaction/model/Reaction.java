package com.kakao.talk.bubble.reaction.model;

import My0.o;
import Py0.c;
import Py0.d;
import Qy0.E0;
import Qy0.J0;
import Qy0.N;
import Qy0.T0;
import Qy0.X;
import Qy0.i0;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: Reaction.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0087\b\u0018\u0000 02\u00020\u0001:\u0002\u00140B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tB=\b\u0010\u0012\u0006\u0010\n\u001a\u00020\u0006\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\b\u0010\rJ'\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0014\u0010\u001f\u0012\u0004\b\"\u0010#\u001a\u0004\b \u0010!R\"\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b$\u0010%\u0012\u0004\b(\u0010#\u001a\u0004\b&\u0010'R \u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b)\u0010\u001f\u0012\u0004\b+\u0010#\u001a\u0004\b*\u0010!R \u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b,\u0010-\u0012\u0004\b/\u0010#\u001a\u0004\b.\u0010\u001a¨\u00061"}, d2 = {"Lcom/kakao/talk/bubble/reaction/model/Reaction;", "", "", "logId", "linkId", "reqId", "", "type", "<init>", "(JLjava/lang/Long;JI)V", "seen0", "LQy0/T0;", "serializationConstructorMarker", "(IJLjava/lang/Long;JILQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "a", "(Lcom/kakao/talk/bubble/reaction/model/Reaction;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "J", "getLogId", "()J", "getLogId$annotations", "()V", "b", "Ljava/lang/Long;", "getLinkId", "()Ljava/lang/Long;", "getLinkId$annotations", "c", "getReqId", "getReqId$annotations", "d", "I", "getType", "getType$annotations", "Companion", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class Reaction {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final long logId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final Long linkId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final long reqId;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final int type;

    /* JADX INFO: compiled from: Reaction.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/bubble/reaction/model/Reaction$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/bubble/reaction/model/Reaction;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<Reaction> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: Reaction.kt */
    @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakao/talk/bubble/reaction/model/Reaction.$serializer", "LQy0/N;", "Lcom/kakao/talk/bubble/reaction/model/Reaction;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/bubble/reaction/model/Reaction;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/bubble/reaction/model/Reaction;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Deprecated
    public /* synthetic */ class a implements N<Reaction> {
        public static final a a;
        public static final int b;
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            a = aVar;
            b = 8;
            J0 j0 = new J0("com.kakao.talk.bubble.reaction.model.Reaction", aVar, 4);
            j0.p("logId", false);
            j0.p("linkId", true);
            j0.p("reqId", true);
            j0.p("type", false);
            descriptor = j0;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Reaction deserialize(Decoder decoder) throws UnknownFieldException {
            int iE;
            int i;
            long j;
            Long l;
            long j2;
            Intrinsics.j(decoder, "decoder");
            SerialDescriptor serialDescriptor = descriptor;
            c cVarB = decoder.b(serialDescriptor);
            if (cVarB.i()) {
                long jD = cVarB.d(serialDescriptor, 0);
                Long l2 = (Long) cVarB.y(serialDescriptor, 1, i0.a, (Object) null);
                long jD2 = cVarB.d(serialDescriptor, 2);
                l = l2;
                iE = cVarB.e(serialDescriptor, 3);
                j = jD2;
                i = 15;
                j2 = jD;
            } else {
                long jD3 = 0;
                boolean z = true;
                int iE2 = 0;
                Long l3 = null;
                long jD4 = 0;
                int i2 = 0;
                while (z) {
                    int iU = cVarB.u(serialDescriptor);
                    if (iU == -1) {
                        z = false;
                    } else if (iU == 0) {
                        jD4 = cVarB.d(serialDescriptor, 0);
                        i2 |= 1;
                    } else if (iU == 1) {
                        l3 = (Long) cVarB.y(serialDescriptor, 1, i0.a, l3);
                        i2 |= 2;
                    } else if (iU == 2) {
                        jD3 = cVarB.d(serialDescriptor, 2);
                        i2 |= 4;
                    } else {
                        if (iU != 3) {
                            throw new UnknownFieldException(iU);
                        }
                        iE2 = cVarB.e(serialDescriptor, 3);
                        i2 |= 8;
                    }
                }
                iE = iE2;
                i = i2;
                j = jD3;
                l = l3;
                j2 = jD4;
            }
            cVarB.c(serialDescriptor);
            return new Reaction(i, j2, l, j, iE, (T0) null);
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final void serialize(Encoder encoder, Reaction value) {
            Intrinsics.j(encoder, "encoder");
            Intrinsics.j(value, "value");
            SerialDescriptor serialDescriptor = descriptor;
            d dVarB = encoder.b(serialDescriptor);
            Reaction.a(value, dVarB, serialDescriptor);
            dVarB.c(serialDescriptor);
        }

        public final KSerializer<?>[] childSerializers() {
            KSerializer<?> kSerializer = i0.a;
            return new KSerializer[]{kSerializer, Ny0.a.u(kSerializer), kSerializer, X.a};
        }

        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }
    }

    public /* synthetic */ Reaction(int i, long j, Long l, long j2, int i2, T0 t0) {
        if (9 != (i & 9)) {
            E0.b(i, 9, a.a.getDescriptor());
        }
        this.logId = j;
        if ((i & 2) == 0) {
            this.linkId = null;
        } else {
            this.linkId = l;
        }
        if ((i & 4) == 0) {
            this.reqId = System.currentTimeMillis();
        } else {
            this.reqId = j2;
        }
        this.type = i2;
    }

    @JvmStatic
    public static final /* synthetic */ void a(Reaction self, d output, SerialDescriptor serialDesc) {
        output.s(serialDesc, 0, self.logId);
        if (output.o(serialDesc, 1) || self.linkId != null) {
            output.z(serialDesc, 1, i0.a, self.linkId);
        }
        if (output.o(serialDesc, 2) || self.reqId != System.currentTimeMillis()) {
            output.s(serialDesc, 2, self.reqId);
        }
        output.l(serialDesc, 3, self.type);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Reaction)) {
            return false;
        }
        Reaction reaction = (Reaction) other;
        return this.logId == reaction.logId && Intrinsics.e(this.linkId, reaction.linkId) && this.reqId == reaction.reqId && this.type == reaction.type;
    }

    public int hashCode() {
        int iHashCode = Long.hashCode(this.logId) * 31;
        Long l = this.linkId;
        return ((((iHashCode + (l == null ? 0 : l.hashCode())) * 31) + Long.hashCode(this.reqId)) * 31) + Integer.hashCode(this.type);
    }

    public String toString() {
        return "Reaction(logId=" + this.logId + ", linkId=" + this.linkId + ", reqId=" + this.reqId + ", type=" + this.type + ")";
    }

    public Reaction(long j, Long l, long j2, int i) {
        this.logId = j;
        this.linkId = l;
        this.reqId = j2;
        this.type = i;
    }

    public /* synthetic */ Reaction(long j, Long l, long j2, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, (i2 & 2) != 0 ? null : l, (i2 & 4) != 0 ? System.currentTimeMillis() : j2, i);
    }
}
