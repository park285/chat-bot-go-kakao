package com.kakao.talk.core.tracker.data.model;

import My0.o;
import Py0.c;
import Py0.d;
import Qy0.E0;
import Qy0.J0;
import Qy0.N;
import Qy0.T0;
import Qy0.Y0;
import Qy0.i0;
import com.kakao.talk.core.tracker.data.model.Props;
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

/* JADX INFO: compiled from: EventRequest.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0081\b\u0018\u0000 -2\u00020\u0001:\u0002\u0015-B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tB7\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\b\u0010\u000eJ'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0015\u0010\u001f\u0012\u0004\b\"\u0010#\u001a\u0004\b \u0010!R \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b$\u0010%\u0012\u0004\b'\u0010#\u001a\u0004\b&\u0010\u0018R \u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b(\u0010)\u0012\u0004\b,\u0010#\u001a\u0004\b*\u0010+¨\u0006."}, d2 = {"Lcom/kakao/talk/core/tracker/data/model/EventRequest;", "", "", "timestamp", "", "to", "Lcom/kakao/talk/core/tracker/data/model/Props;", "props", "<init>", "(JLjava/lang/String;Lcom/kakao/talk/core/tracker/data/model/Props;)V", "", "seen0", "LQy0/T0;", "serializationConstructorMarker", "(IJLjava/lang/String;Lcom/kakao/talk/core/tracker/data/model/Props;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "a", "(Lcom/kakao/talk/core/tracker/data/model/EventRequest;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "J", "getTimestamp", "()J", "getTimestamp$annotations", "()V", "b", "Ljava/lang/String;", "getTo", "getTo$annotations", "c", "Lcom/kakao/talk/core/tracker/data/model/Props;", "getProps", "()Lcom/kakao/talk/core/tracker/data/model/Props;", "getProps$annotations", "Companion", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class EventRequest {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int d = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final long timestamp;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final String to;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final Props props;

    /* JADX INFO: compiled from: EventRequest.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/core/tracker/data/model/EventRequest$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/core/tracker/data/model/EventRequest;", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<EventRequest> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: EventRequest.kt */
    @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakao/talk/core/tracker/data/model/EventRequest.$serializer", "LQy0/N;", "Lcom/kakao/talk/core/tracker/data/model/EventRequest;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/core/tracker/data/model/EventRequest;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/core/tracker/data/model/EventRequest;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Deprecated
    public /* synthetic */ class a implements N<EventRequest> {
        public static final a a;
        public static final int b;
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            a = aVar;
            b = 8;
            J0 j0 = new J0("com.kakao.talk.core.tracker.data.model.EventRequest", aVar, 3);
            j0.p("timestamp", false);
            j0.p("to", false);
            j0.p("props", false);
            descriptor = j0;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final EventRequest deserialize(Decoder decoder) throws UnknownFieldException {
            int i;
            String strH;
            Props props;
            long j;
            Intrinsics.j(decoder, "decoder");
            SerialDescriptor serialDescriptor = descriptor;
            c cVarB = decoder.b(serialDescriptor);
            String strH2 = null;
            if (cVarB.i()) {
                long jD = cVarB.d(serialDescriptor, 0);
                strH = cVarB.h(serialDescriptor, 1);
                props = (Props) cVarB.s(serialDescriptor, 2, Props.a.a, (Object) null);
                i = 7;
                j = jD;
            } else {
                boolean z = true;
                int i2 = 0;
                long jD2 = 0;
                Props props2 = null;
                while (z) {
                    int iU = cVarB.u(serialDescriptor);
                    if (iU == -1) {
                        z = false;
                    } else if (iU == 0) {
                        jD2 = cVarB.d(serialDescriptor, 0);
                        i2 |= 1;
                    } else if (iU == 1) {
                        strH2 = cVarB.h(serialDescriptor, 1);
                        i2 |= 2;
                    } else {
                        if (iU != 2) {
                            throw new UnknownFieldException(iU);
                        }
                        props2 = (Props) cVarB.s(serialDescriptor, 2, Props.a.a, props2);
                        i2 |= 4;
                    }
                }
                i = i2;
                strH = strH2;
                props = props2;
                j = jD2;
            }
            cVarB.c(serialDescriptor);
            return new EventRequest(i, j, strH, props, null);
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final void serialize(Encoder encoder, EventRequest value) {
            Intrinsics.j(encoder, "encoder");
            Intrinsics.j(value, "value");
            SerialDescriptor serialDescriptor = descriptor;
            d dVarB = encoder.b(serialDescriptor);
            EventRequest.a(value, dVarB, serialDescriptor);
            dVarB.c(serialDescriptor);
        }

        public final KSerializer<?>[] childSerializers() {
            return new KSerializer[]{i0.a, Y0.a, Props.a.a};
        }

        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }
    }

    public /* synthetic */ EventRequest(int i, long j, String str, Props props, T0 t0) {
        if (7 != (i & 7)) {
            E0.b(i, 7, a.a.getDescriptor());
        }
        this.timestamp = j;
        this.to = str;
        this.props = props;
    }

    @JvmStatic
    public static final /* synthetic */ void a(EventRequest self, d output, SerialDescriptor serialDesc) {
        output.s(serialDesc, 0, self.timestamp);
        output.n(serialDesc, 1, self.to);
        output.B(serialDesc, 2, Props.a.a, self.props);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EventRequest)) {
            return false;
        }
        EventRequest eventRequest = (EventRequest) other;
        return this.timestamp == eventRequest.timestamp && Intrinsics.e(this.to, eventRequest.to) && Intrinsics.e(this.props, eventRequest.props);
    }

    public int hashCode() {
        return (((Long.hashCode(this.timestamp) * 31) + this.to.hashCode()) * 31) + this.props.hashCode();
    }

    public String toString() {
        return "EventRequest(timestamp=" + this.timestamp + ", to=" + this.to + ", props=" + this.props + ")";
    }

    public EventRequest(long j, String str, Props props) {
        Intrinsics.j(str, "to");
        Intrinsics.j(props, "props");
        this.timestamp = j;
        this.to = str;
        this.props = props;
    }
}
