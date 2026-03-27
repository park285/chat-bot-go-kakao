package com.kakao.talk.core.tracker.data.model;

import My0.o;
import My0.p;
import Py0.c;
import Py0.d;
import Qy0.E0;
import Qy0.J0;
import Qy0.N;
import Qy0.T0;
import Qy0.Y0;
import Qy0.c0;
import java.util.Map;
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

/* JADX INFO: compiled from: EventRequest.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0081\b\u0018\u0000 .2\u00020\u0001:\u0002\u001f.B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0006¢\u0006\u0004\b\b\u0010\tBO\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0006\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\b\u0010\u000eJ'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001f\u0010 \u0012\u0004\b\"\u0010#\u001a\u0004\b!\u0010\u0018R\"\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0015\u0010 \u0012\u0004\b%\u0010#\u001a\u0004\b$\u0010\u0018R \u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b&\u0010 \u0012\u0004\b(\u0010#\u001a\u0004\b'\u0010\u0018R,\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b)\u0010*\u0012\u0004\b-\u0010#\u001a\u0004\b+\u0010,¨\u0006/"}, d2 = {"Lcom/kakao/talk/core/tracker/data/model/Props;", "", "", "to_field", "page", "action", "", "meta", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "", "seen0", "LQy0/T0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "b", "(Lcom/kakao/talk/core/tracker/data/model/Props;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getTo_field", "getTo_field$annotations", "()V", "getPage", "getPage$annotations", "c", "getAction", "getAction$annotations", "d", "Ljava/util/Map;", "getMeta", "()Ljava/util/Map;", "getMeta$annotations", "Companion", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class Props {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int e = 8;

    @JvmField
    public static final KSerializer<Object>[] f;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final String to_field;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final String page;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final String action;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final Map<String, String> meta;

    /* JADX INFO: compiled from: EventRequest.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/core/tracker/data/model/Props$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/core/tracker/data/model/Props;", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<Props> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: EventRequest.kt */
    @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakao/talk/core/tracker/data/model/Props.$serializer", "LQy0/N;", "Lcom/kakao/talk/core/tracker/data/model/Props;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/core/tracker/data/model/Props;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/core/tracker/data/model/Props;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Deprecated
    public /* synthetic */ class a implements N<Props> {
        public static final a a;
        public static final int b;
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            a = aVar;
            b = 8;
            J0 j0 = new J0("com.kakao.talk.core.tracker.data.model.Props", aVar, 4);
            j0.p("to_field", false);
            j0.p("page", false);
            j0.p("action", false);
            j0.p("meta", false);
            descriptor = j0;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Props deserialize(Decoder decoder) throws UnknownFieldException {
            int i;
            String str;
            String str2;
            String str3;
            Map map;
            Intrinsics.j(decoder, "decoder");
            SerialDescriptor serialDescriptor = descriptor;
            c cVarB = decoder.b(serialDescriptor);
            My0.c[] cVarArr = Props.f;
            String strH = null;
            if (cVarB.i()) {
                String strH2 = cVarB.h(serialDescriptor, 0);
                String str4 = (String) cVarB.y(serialDescriptor, 1, Y0.a, (Object) null);
                String strH3 = cVarB.h(serialDescriptor, 2);
                map = (Map) cVarB.s(serialDescriptor, 3, cVarArr[3], (Object) null);
                str = strH2;
                str3 = strH3;
                i = 15;
                str2 = str4;
            } else {
                boolean z = true;
                int i2 = 0;
                String str5 = null;
                String strH4 = null;
                Map map2 = null;
                while (z) {
                    int iU = cVarB.u(serialDescriptor);
                    if (iU == -1) {
                        z = false;
                    } else if (iU == 0) {
                        strH = cVarB.h(serialDescriptor, 0);
                        i2 |= 1;
                    } else if (iU == 1) {
                        str5 = (String) cVarB.y(serialDescriptor, 1, Y0.a, str5);
                        i2 |= 2;
                    } else if (iU == 2) {
                        strH4 = cVarB.h(serialDescriptor, 2);
                        i2 |= 4;
                    } else {
                        if (iU != 3) {
                            throw new UnknownFieldException(iU);
                        }
                        map2 = (Map) cVarB.s(serialDescriptor, 3, cVarArr[3], map2);
                        i2 |= 8;
                    }
                }
                i = i2;
                str = strH;
                str2 = str5;
                str3 = strH4;
                map = map2;
            }
            cVarB.c(serialDescriptor);
            return new Props(i, str, str2, str3, map, null);
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final void serialize(Encoder encoder, Props value) {
            Intrinsics.j(encoder, "encoder");
            Intrinsics.j(value, "value");
            SerialDescriptor serialDescriptor = descriptor;
            d dVarB = encoder.b(serialDescriptor);
            Props.b(value, dVarB, serialDescriptor);
            dVarB.c(serialDescriptor);
        }

        public final KSerializer<?>[] childSerializers() {
            KSerializer<?>[] kSerializerArr = Props.f;
            KSerializer<?> kSerializer = Y0.a;
            return new KSerializer[]{kSerializer, Ny0.a.u(kSerializer), kSerializer, kSerializerArr[3]};
        }

        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }
    }

    static {
        Y0 y0 = Y0.a;
        f = new KSerializer[]{null, null, null, new c0<>(y0, y0)};
    }

    public /* synthetic */ Props(int i, String str, String str2, String str3, Map map, T0 t0) {
        if (15 != (i & 15)) {
            E0.b(i, 15, a.a.getDescriptor());
        }
        this.to_field = str;
        this.page = str2;
        this.action = str3;
        this.meta = map;
    }

    @JvmStatic
    public static final /* synthetic */ void b(Props self, d output, SerialDescriptor serialDesc) {
        p[] pVarArr = f;
        output.n(serialDesc, 0, self.to_field);
        output.z(serialDesc, 1, Y0.a, self.page);
        output.n(serialDesc, 2, self.action);
        output.B(serialDesc, 3, pVarArr[3], self.meta);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Props)) {
            return false;
        }
        Props props = (Props) other;
        return Intrinsics.e(this.to_field, props.to_field) && Intrinsics.e(this.page, props.page) && Intrinsics.e(this.action, props.action) && Intrinsics.e(this.meta, props.meta);
    }

    public int hashCode() {
        int iHashCode = this.to_field.hashCode() * 31;
        String str = this.page;
        return ((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.action.hashCode()) * 31) + this.meta.hashCode();
    }

    public String toString() {
        return "Props(to_field=" + this.to_field + ", page=" + this.page + ", action=" + this.action + ", meta=" + this.meta + ")";
    }

    public Props(String str, String str2, String str3, Map<String, String> map) {
        Intrinsics.j(str, "to_field");
        Intrinsics.j(str3, "action");
        Intrinsics.j(map, "meta");
        this.to_field = str;
        this.page = str2;
        this.action = str3;
        this.meta = map;
    }
}
