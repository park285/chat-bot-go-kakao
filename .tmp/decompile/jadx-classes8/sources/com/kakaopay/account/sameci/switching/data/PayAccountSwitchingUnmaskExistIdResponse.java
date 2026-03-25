package com.kakaopay.account.sameci.switching.data;

import My0.o;
import Py0.c;
import Py0.d;
import Qy0.E0;
import Qy0.J0;
import Qy0.N;
import Qy0.T0;
import Qy0.Y0;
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

/* JADX INFO: compiled from: PayAccountSwitchingResponse.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\n\b\u0081\b\u0018\u0000 !2\u00020\u0001:\u0002\u001b!B/\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ'\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u0012\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001b\u0010\u0014R \u0010\u0006\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001f\u0010\u001c\u0012\u0004\b \u0010\u001e\u001a\u0004\b\u001f\u0010\u0014¨\u0006\""}, d2 = {"Lcom/kakaopay/account/sameci/switching/data/PayAccountSwitchingUnmaskExistIdResponse;", "", "", "seen0", "", "displayId", "lastAccessAt", "LQy0/T0;", "serializationConstructorMarker", "<init>", "(ILjava/lang/String;Ljava/lang/String;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "c", "(Lcom/kakaopay/account/sameci/switching/data/PayAccountSwitchingUnmaskExistIdResponse;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getDisplayId$annotations", "()V", "b", "getLastAccessAt$annotations", "Companion", "sameci_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PayAccountSwitchingUnmaskExistIdResponse {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final String displayId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final String lastAccessAt;

    /* JADX INFO: compiled from: PayAccountSwitchingResponse.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakaopay/account/sameci/switching/data/PayAccountSwitchingUnmaskExistIdResponse$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakaopay/account/sameci/switching/data/PayAccountSwitchingUnmaskExistIdResponse;", "sameci_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<PayAccountSwitchingUnmaskExistIdResponse> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: PayAccountSwitchingResponse.kt */
    @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakaopay/account/sameci/switching/data/PayAccountSwitchingUnmaskExistIdResponse.$serializer", "LQy0/N;", "Lcom/kakaopay/account/sameci/switching/data/PayAccountSwitchingUnmaskExistIdResponse;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakaopay/account/sameci/switching/data/PayAccountSwitchingUnmaskExistIdResponse;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakaopay/account/sameci/switching/data/PayAccountSwitchingUnmaskExistIdResponse;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "sameci_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Deprecated
    public /* synthetic */ class a implements N<PayAccountSwitchingUnmaskExistIdResponse> {
        public static final a a;
        public static final int b;
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            a = aVar;
            J0 j0 = new J0("com.kakaopay.account.sameci.switching.data.PayAccountSwitchingUnmaskExistIdResponse", aVar, 2);
            j0.p("display_id", false);
            j0.p("last_access_at", false);
            descriptor = j0;
            b = 8;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final PayAccountSwitchingUnmaskExistIdResponse deserialize(Decoder decoder) throws UnknownFieldException {
            String strH;
            String strH2;
            int i;
            Intrinsics.j(decoder, "decoder");
            SerialDescriptor serialDescriptor = descriptor;
            c cVarB = decoder.b(serialDescriptor);
            T0 t0 = null;
            if (cVarB.i()) {
                strH = cVarB.h(serialDescriptor, 0);
                strH2 = cVarB.h(serialDescriptor, 1);
                i = 3;
            } else {
                boolean z = true;
                int i2 = 0;
                strH = null;
                String strH3 = null;
                while (z) {
                    int iU = cVarB.u(serialDescriptor);
                    if (iU == -1) {
                        z = false;
                    } else if (iU == 0) {
                        strH = cVarB.h(serialDescriptor, 0);
                        i2 |= 1;
                    } else {
                        if (iU != 1) {
                            throw new UnknownFieldException(iU);
                        }
                        strH3 = cVarB.h(serialDescriptor, 1);
                        i2 |= 2;
                    }
                }
                strH2 = strH3;
                i = i2;
            }
            cVarB.c(serialDescriptor);
            return new PayAccountSwitchingUnmaskExistIdResponse(i, strH, strH2, t0);
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final void serialize(Encoder encoder, PayAccountSwitchingUnmaskExistIdResponse value) {
            Intrinsics.j(encoder, "encoder");
            Intrinsics.j(value, "value");
            SerialDescriptor serialDescriptor = descriptor;
            d dVarB = encoder.b(serialDescriptor);
            PayAccountSwitchingUnmaskExistIdResponse.c(value, dVarB, serialDescriptor);
            dVarB.c(serialDescriptor);
        }

        public final KSerializer<?>[] childSerializers() {
            Y0 y0 = Y0.a;
            return new KSerializer[]{y0, y0};
        }

        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }
    }

    public /* synthetic */ PayAccountSwitchingUnmaskExistIdResponse(int i, String str, String str2, T0 t0) {
        if (3 != (i & 3)) {
            E0.b(i, 3, a.a.getDescriptor());
        }
        this.displayId = str;
        this.lastAccessAt = str2;
    }

    @JvmStatic
    public static final /* synthetic */ void c(PayAccountSwitchingUnmaskExistIdResponse self, d output, SerialDescriptor serialDesc) {
        output.n(serialDesc, 0, self.displayId);
        output.n(serialDesc, 1, self.lastAccessAt);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getDisplayId() {
        return this.displayId;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getLastAccessAt() {
        return this.lastAccessAt;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PayAccountSwitchingUnmaskExistIdResponse)) {
            return false;
        }
        PayAccountSwitchingUnmaskExistIdResponse payAccountSwitchingUnmaskExistIdResponse = (PayAccountSwitchingUnmaskExistIdResponse) other;
        return Intrinsics.e(this.displayId, payAccountSwitchingUnmaskExistIdResponse.displayId) && Intrinsics.e(this.lastAccessAt, payAccountSwitchingUnmaskExistIdResponse.lastAccessAt);
    }

    public int hashCode() {
        return (this.displayId.hashCode() * 31) + this.lastAccessAt.hashCode();
    }

    public String toString() {
        return "PayAccountSwitchingUnmaskExistIdResponse(displayId=" + this.displayId + ", lastAccessAt=" + this.lastAccessAt + ")";
    }
}
