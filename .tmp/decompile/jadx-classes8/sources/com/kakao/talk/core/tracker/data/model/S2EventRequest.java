package com.kakao.talk.core.tracker.data.model;

import My0.o;
import My0.p;
import Py0.c;
import Py0.d;
import Qy0.E0;
import Qy0.J0;
import Qy0.N;
import Qy0.T0;
import Qy0.f;
import com.kakao.talk.core.tracker.data.model.CommonRequest;
import com.kakao.talk.core.tracker.data.model.EventRequest;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: S2EventRequest.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0081\b\u0018\u0000 )2\u00020\u0001:\u0002\u001f)B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bB5\b\u0010\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0007\u0010\rJ'\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001f\u0010 \u0012\u0004\b#\u0010$\u001a\u0004\b!\u0010\"R&\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0014\u0010%\u0012\u0004\b(\u0010$\u001a\u0004\b&\u0010'¨\u0006*"}, d2 = {"Lcom/kakao/talk/core/tracker/data/model/S2EventRequest;", "", "Lcom/kakao/talk/core/tracker/data/model/CommonRequest;", "common", "", "Lcom/kakao/talk/core/tracker/data/model/EventRequest;", "events", "<init>", "(Lcom/kakao/talk/core/tracker/data/model/CommonRequest;Ljava/util/List;)V", "", "seen0", "LQy0/T0;", "serializationConstructorMarker", "(ILcom/kakao/talk/core/tracker/data/model/CommonRequest;Ljava/util/List;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "b", "(Lcom/kakao/talk/core/tracker/data/model/S2EventRequest;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/kakao/talk/core/tracker/data/model/CommonRequest;", "getCommon", "()Lcom/kakao/talk/core/tracker/data/model/CommonRequest;", "getCommon$annotations", "()V", "Ljava/util/List;", "getEvents", "()Ljava/util/List;", "getEvents$annotations", "Companion", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class S2EventRequest {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int c = 8;

    @JvmField
    public static final KSerializer<Object>[] d = {null, new f<>(EventRequest.a.a)};

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final CommonRequest common;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final List<EventRequest> events;

    /* JADX INFO: compiled from: S2EventRequest.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/core/tracker/data/model/S2EventRequest$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/core/tracker/data/model/S2EventRequest;", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<S2EventRequest> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: S2EventRequest.kt */
    @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakao/talk/core/tracker/data/model/S2EventRequest.$serializer", "LQy0/N;", "Lcom/kakao/talk/core/tracker/data/model/S2EventRequest;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/core/tracker/data/model/S2EventRequest;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/core/tracker/data/model/S2EventRequest;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Deprecated
    public /* synthetic */ class a implements N<S2EventRequest> {
        public static final a a;
        public static final int b;
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            a = aVar;
            b = 8;
            J0 j0 = new J0("com.kakao.talk.core.tracker.data.model.S2EventRequest", aVar, 2);
            j0.p("common", false);
            j0.p("events", false);
            descriptor = j0;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final S2EventRequest deserialize(Decoder decoder) throws UnknownFieldException {
            List list;
            CommonRequest commonRequest;
            int i;
            Intrinsics.j(decoder, "decoder");
            SerialDescriptor serialDescriptor = descriptor;
            c cVarB = decoder.b(serialDescriptor);
            My0.c[] cVarArr = S2EventRequest.d;
            T0 t0 = null;
            if (cVarB.i()) {
                commonRequest = (CommonRequest) cVarB.s(serialDescriptor, 0, CommonRequest.a.a, (Object) null);
                list = (List) cVarB.s(serialDescriptor, 1, cVarArr[1], (Object) null);
                i = 3;
            } else {
                boolean z = true;
                int i2 = 0;
                List list2 = null;
                CommonRequest commonRequest2 = null;
                while (z) {
                    int iU = cVarB.u(serialDescriptor);
                    if (iU == -1) {
                        z = false;
                    } else if (iU == 0) {
                        commonRequest2 = (CommonRequest) cVarB.s(serialDescriptor, 0, CommonRequest.a.a, commonRequest2);
                        i2 |= 1;
                    } else {
                        if (iU != 1) {
                            throw new UnknownFieldException(iU);
                        }
                        list2 = (List) cVarB.s(serialDescriptor, 1, cVarArr[1], list2);
                        i2 |= 2;
                    }
                }
                list = list2;
                commonRequest = commonRequest2;
                i = i2;
            }
            cVarB.c(serialDescriptor);
            return new S2EventRequest(i, commonRequest, list, t0);
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final void serialize(Encoder encoder, S2EventRequest value) {
            Intrinsics.j(encoder, "encoder");
            Intrinsics.j(value, "value");
            SerialDescriptor serialDescriptor = descriptor;
            d dVarB = encoder.b(serialDescriptor);
            S2EventRequest.b(value, dVarB, serialDescriptor);
            dVarB.c(serialDescriptor);
        }

        public final KSerializer<?>[] childSerializers() {
            return new KSerializer[]{CommonRequest.a.a, S2EventRequest.d[1]};
        }

        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }
    }

    public /* synthetic */ S2EventRequest(int i, CommonRequest commonRequest, List list, T0 t0) {
        if (3 != (i & 3)) {
            E0.b(i, 3, a.a.getDescriptor());
        }
        this.common = commonRequest;
        this.events = list;
    }

    @JvmStatic
    public static final /* synthetic */ void b(S2EventRequest self, d output, SerialDescriptor serialDesc) {
        p[] pVarArr = d;
        output.B(serialDesc, 0, CommonRequest.a.a, self.common);
        output.B(serialDesc, 1, pVarArr[1], self.events);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof S2EventRequest)) {
            return false;
        }
        S2EventRequest s2EventRequest = (S2EventRequest) other;
        return Intrinsics.e(this.common, s2EventRequest.common) && Intrinsics.e(this.events, s2EventRequest.events);
    }

    public int hashCode() {
        return (this.common.hashCode() * 31) + this.events.hashCode();
    }

    public String toString() {
        return "S2EventRequest(common=" + this.common + ", events=" + this.events + ")";
    }

    public S2EventRequest(CommonRequest commonRequest, List<EventRequest> list) {
        Intrinsics.j(commonRequest, "common");
        Intrinsics.j(list, "events");
        this.common = commonRequest;
        this.events = list;
    }
}
