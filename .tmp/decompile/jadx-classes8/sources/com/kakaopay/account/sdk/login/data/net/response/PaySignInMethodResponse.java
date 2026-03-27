package com.kakaopay.account.sdk.login.data.net.response;

import My0.o;
import My0.p;
import Py0.c;
import Py0.d;
import Qy0.E0;
import Qy0.J;
import Qy0.J0;
import Qy0.N;
import Qy0.T0;
import com.kakaopay.account.sdk.login.data.net.response.PaySignInMethodAlertMessageResponse;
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
import p90.t;
import p90.u;

/* JADX INFO: compiled from: PaySignInMethodResponse.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Deprecated
@o
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0087\b\u0018\u0000 .2\u00020\u0001:\u0002\u001f.B9\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ'\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001f\u0010 \u0012\u0004\b#\u0010$\u001a\u0004\b!\u0010\"R \u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0014\u0010%\u0012\u0004\b(\u0010$\u001a\u0004\b&\u0010'R\"\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b)\u0010*\u0012\u0004\b-\u0010$\u001a\u0004\b+\u0010,¨\u0006/"}, d2 = {"Lcom/kakaopay/account/sdk/login/data/net/response/PaySignInMethodResponse;", "", "", "seen0", "Lp90/u;", "thirdParty", "Lp90/t;", "status", "Lcom/kakaopay/account/sdk/login/data/net/response/PaySignInMethodAlertMessageResponse;", "alertMessage", "LQy0/T0;", "serializationConstructorMarker", "<init>", "(ILp90/u;Lp90/t;Lcom/kakaopay/account/sdk/login/data/net/response/PaySignInMethodAlertMessageResponse;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "b", "(Lcom/kakaopay/account/sdk/login/data/net/response/PaySignInMethodResponse;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lp90/u;", "getThirdParty", "()Lp90/u;", "getThirdParty$annotations", "()V", "Lp90/t;", "getStatus", "()Lp90/t;", "getStatus$annotations", "c", "Lcom/kakaopay/account/sdk/login/data/net/response/PaySignInMethodAlertMessageResponse;", "getAlertMessage", "()Lcom/kakaopay/account/sdk/login/data/net/response/PaySignInMethodAlertMessageResponse;", "getAlertMessage$annotations", "Companion", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PaySignInMethodResponse {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @JvmField
    public static final KSerializer<Object>[] d = {J.c("com.kakaopay.account.sdk.login.data.model.PayThirdPartyType", u.values()), J.c("com.kakaopay.account.sdk.login.data.model.PaySignInMethodStatus", t.values()), null};

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final u thirdParty;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final t status;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final PaySignInMethodAlertMessageResponse alertMessage;

    /* JADX INFO: compiled from: PaySignInMethodResponse.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakaopay/account/sdk/login/data/net/response/PaySignInMethodResponse$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakaopay/account/sdk/login/data/net/response/PaySignInMethodResponse;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<PaySignInMethodResponse> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: PaySignInMethodResponse.kt */
    @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakaopay/account/sdk/login/data/net/response/PaySignInMethodResponse.$serializer", "LQy0/N;", "Lcom/kakaopay/account/sdk/login/data/net/response/PaySignInMethodResponse;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakaopay/account/sdk/login/data/net/response/PaySignInMethodResponse;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakaopay/account/sdk/login/data/net/response/PaySignInMethodResponse;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Deprecated
    public /* synthetic */ class a implements N<PaySignInMethodResponse> {
        public static final a a;
        public static final int b;
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            a = aVar;
            b = 8;
            J0 j0 = new J0("com.kakaopay.account.sdk.login.data.net.response.PaySignInMethodResponse", aVar, 3);
            j0.p("third_party", false);
            j0.p("status", false);
            j0.p("alert_message", false);
            descriptor = j0;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final PaySignInMethodResponse deserialize(Decoder decoder) throws UnknownFieldException {
            int i;
            u uVar;
            t tVar;
            PaySignInMethodAlertMessageResponse paySignInMethodAlertMessageResponse;
            Intrinsics.j(decoder, "decoder");
            SerialDescriptor serialDescriptor = descriptor;
            c cVarB = decoder.b(serialDescriptor);
            My0.c[] cVarArr = PaySignInMethodResponse.d;
            u uVar2 = null;
            if (cVarB.i()) {
                u uVar3 = (u) cVarB.s(serialDescriptor, 0, cVarArr[0], (Object) null);
                tVar = (t) cVarB.s(serialDescriptor, 1, cVarArr[1], (Object) null);
                uVar = uVar3;
                paySignInMethodAlertMessageResponse = (PaySignInMethodAlertMessageResponse) cVarB.y(serialDescriptor, 2, PaySignInMethodAlertMessageResponse.a.a, (Object) null);
                i = 7;
            } else {
                boolean z = true;
                int i2 = 0;
                t tVar2 = null;
                PaySignInMethodAlertMessageResponse paySignInMethodAlertMessageResponse2 = null;
                while (z) {
                    int iU = cVarB.u(serialDescriptor);
                    if (iU == -1) {
                        z = false;
                    } else if (iU == 0) {
                        uVar2 = (u) cVarB.s(serialDescriptor, 0, cVarArr[0], uVar2);
                        i2 |= 1;
                    } else if (iU == 1) {
                        tVar2 = (t) cVarB.s(serialDescriptor, 1, cVarArr[1], tVar2);
                        i2 |= 2;
                    } else {
                        if (iU != 2) {
                            throw new UnknownFieldException(iU);
                        }
                        paySignInMethodAlertMessageResponse2 = (PaySignInMethodAlertMessageResponse) cVarB.y(serialDescriptor, 2, PaySignInMethodAlertMessageResponse.a.a, paySignInMethodAlertMessageResponse2);
                        i2 |= 4;
                    }
                }
                i = i2;
                uVar = uVar2;
                tVar = tVar2;
                paySignInMethodAlertMessageResponse = paySignInMethodAlertMessageResponse2;
            }
            cVarB.c(serialDescriptor);
            return new PaySignInMethodResponse(i, uVar, tVar, paySignInMethodAlertMessageResponse, null);
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final void serialize(Encoder encoder, PaySignInMethodResponse value) {
            Intrinsics.j(encoder, "encoder");
            Intrinsics.j(value, "value");
            SerialDescriptor serialDescriptor = descriptor;
            d dVarB = encoder.b(serialDescriptor);
            PaySignInMethodResponse.b(value, dVarB, serialDescriptor);
            dVarB.c(serialDescriptor);
        }

        public final KSerializer<?>[] childSerializers() {
            KSerializer<?>[] kSerializerArr = PaySignInMethodResponse.d;
            return new KSerializer[]{kSerializerArr[0], kSerializerArr[1], Ny0.a.u(PaySignInMethodAlertMessageResponse.a.a)};
        }

        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }
    }

    public /* synthetic */ PaySignInMethodResponse(int i, u uVar, t tVar, PaySignInMethodAlertMessageResponse paySignInMethodAlertMessageResponse, T0 t0) {
        if (7 != (i & 7)) {
            E0.b(i, 7, a.a.getDescriptor());
        }
        this.thirdParty = uVar;
        this.status = tVar;
        this.alertMessage = paySignInMethodAlertMessageResponse;
    }

    @JvmStatic
    public static final /* synthetic */ void b(PaySignInMethodResponse self, d output, SerialDescriptor serialDesc) {
        p[] pVarArr = d;
        output.B(serialDesc, 0, pVarArr[0], self.thirdParty);
        output.B(serialDesc, 1, pVarArr[1], self.status);
        output.z(serialDesc, 2, PaySignInMethodAlertMessageResponse.a.a, self.alertMessage);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaySignInMethodResponse)) {
            return false;
        }
        PaySignInMethodResponse paySignInMethodResponse = (PaySignInMethodResponse) other;
        return this.thirdParty == paySignInMethodResponse.thirdParty && this.status == paySignInMethodResponse.status && Intrinsics.e(this.alertMessage, paySignInMethodResponse.alertMessage);
    }

    public int hashCode() {
        int iHashCode = ((this.thirdParty.hashCode() * 31) + this.status.hashCode()) * 31;
        PaySignInMethodAlertMessageResponse paySignInMethodAlertMessageResponse = this.alertMessage;
        return iHashCode + (paySignInMethodAlertMessageResponse == null ? 0 : paySignInMethodAlertMessageResponse.hashCode());
    }

    public String toString() {
        return "PaySignInMethodResponse(thirdParty=" + this.thirdParty + ", status=" + this.status + ", alertMessage=" + this.alertMessage + ")";
    }
}
