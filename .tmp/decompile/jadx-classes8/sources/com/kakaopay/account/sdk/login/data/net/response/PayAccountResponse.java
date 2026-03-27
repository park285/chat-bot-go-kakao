package com.kakaopay.account.sdk.login.data.net.response;

import My0.o;
import My0.p;
import Py0.c;
import Qy0.E0;
import Qy0.J;
import Qy0.J0;
import Qy0.N;
import Qy0.T0;
import Qy0.Y0;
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
import p90.d;

/* JADX INFO: compiled from: PayAccountResponse.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0087\b\u0018\u0000 22\u00020\u0001:\u0002\"2B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nBM\b\u0010\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\t\u0010\u000fJ'\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0001¢\u0006\u0004\b\u0016\u0010\u0017JD\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b \u0010!R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\"\u0010#\u0012\u0004\b%\u0010&\u001a\u0004\b$\u0010\u001bR\"\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0018\u0010#\u0012\u0004\b(\u0010&\u001a\u0004\b'\u0010\u001bR \u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b)\u0010#\u0012\u0004\b+\u0010&\u001a\u0004\b*\u0010\u001bR \u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b'\u0010,\u0012\u0004\b/\u0010&\u001a\u0004\b-\u0010.R \u0010\b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b*\u0010#\u0012\u0004\b1\u0010&\u001a\u0004\b0\u0010\u001b¨\u00063"}, d2 = {"Lcom/kakaopay/account/sdk/login/data/net/response/PayAccountResponse;", "", "", "payAccountId", "email", "lastAccessAt", "Lp90/d;", "payAccountStatusCode", "statusText", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lp90/d;Ljava/lang/String;)V", "", "seen0", "LQy0/T0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lp90/d;Ljava/lang/String;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "i", "(Lcom/kakaopay/account/sdk/login/data/net/response/PayAccountResponse;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "b", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lp90/d;Ljava/lang/String;)Lcom/kakaopay/account/sdk/login/data/net/response/PayAccountResponse;", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "f", "getPayAccountId$annotations", "()V", "d", "getEmail$annotations", "c", "e", "getLastAccessAt$annotations", "Lp90/d;", "g", "()Lp90/d;", "getPayAccountStatusCode$annotations", "h", "getStatusText$annotations", "Companion", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PayAccountResponse {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @JvmField
    public static final KSerializer<Object>[] f = {null, null, null, J.c("com.kakaopay.account.sdk.login.data.model.PayAccountStatusCode", d.values()), null};

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final String payAccountId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final String email;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final String lastAccessAt;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final d payAccountStatusCode;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final String statusText;

    /* JADX INFO: compiled from: PayAccountResponse.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakaopay/account/sdk/login/data/net/response/PayAccountResponse$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakaopay/account/sdk/login/data/net/response/PayAccountResponse;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<PayAccountResponse> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: PayAccountResponse.kt */
    @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakaopay/account/sdk/login/data/net/response/PayAccountResponse.$serializer", "LQy0/N;", "Lcom/kakaopay/account/sdk/login/data/net/response/PayAccountResponse;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakaopay/account/sdk/login/data/net/response/PayAccountResponse;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakaopay/account/sdk/login/data/net/response/PayAccountResponse;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Deprecated
    public /* synthetic */ class a implements N<PayAccountResponse> {
        public static final a a;
        public static final int b;
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            a = aVar;
            b = 8;
            J0 j0 = new J0("com.kakaopay.account.sdk.login.data.net.response.PayAccountResponse", aVar, 5);
            j0.p("pay_account_id", false);
            j0.p("email", false);
            j0.p("last_access_at", false);
            j0.p("status_code", false);
            j0.p("status_text", false);
            descriptor = j0;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final PayAccountResponse deserialize(Decoder decoder) throws UnknownFieldException {
            int i;
            String str;
            String str2;
            String str3;
            d dVar;
            String strH;
            Intrinsics.j(decoder, "decoder");
            SerialDescriptor serialDescriptor = descriptor;
            c cVarB = decoder.b(serialDescriptor);
            My0.c[] cVarArr = PayAccountResponse.f;
            String strH2 = null;
            if (cVarB.i()) {
                String strH3 = cVarB.h(serialDescriptor, 0);
                String str4 = (String) cVarB.y(serialDescriptor, 1, Y0.a, (Object) null);
                String strH4 = cVarB.h(serialDescriptor, 2);
                dVar = (d) cVarB.s(serialDescriptor, 3, cVarArr[3], (Object) null);
                str = strH3;
                strH = cVarB.h(serialDescriptor, 4);
                str3 = strH4;
                i = 31;
                str2 = str4;
            } else {
                boolean z = true;
                int i2 = 0;
                String str5 = null;
                String strH5 = null;
                d dVar2 = null;
                String strH6 = null;
                while (z) {
                    int iU = cVarB.u(serialDescriptor);
                    if (iU == -1) {
                        z = false;
                    } else if (iU == 0) {
                        strH2 = cVarB.h(serialDescriptor, 0);
                        i2 |= 1;
                    } else if (iU == 1) {
                        str5 = (String) cVarB.y(serialDescriptor, 1, Y0.a, str5);
                        i2 |= 2;
                    } else if (iU == 2) {
                        strH5 = cVarB.h(serialDescriptor, 2);
                        i2 |= 4;
                    } else if (iU == 3) {
                        dVar2 = (d) cVarB.s(serialDescriptor, 3, cVarArr[3], dVar2);
                        i2 |= 8;
                    } else {
                        if (iU != 4) {
                            throw new UnknownFieldException(iU);
                        }
                        strH6 = cVarB.h(serialDescriptor, 4);
                        i2 |= 16;
                    }
                }
                i = i2;
                str = strH2;
                str2 = str5;
                str3 = strH5;
                dVar = dVar2;
                strH = strH6;
            }
            cVarB.c(serialDescriptor);
            return new PayAccountResponse(i, str, str2, str3, dVar, strH, null);
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final void serialize(Encoder encoder, PayAccountResponse value) {
            Intrinsics.j(encoder, "encoder");
            Intrinsics.j(value, "value");
            SerialDescriptor serialDescriptor = descriptor;
            Py0.d dVarB = encoder.b(serialDescriptor);
            PayAccountResponse.i(value, dVarB, serialDescriptor);
            dVarB.c(serialDescriptor);
        }

        public final KSerializer<?>[] childSerializers() {
            KSerializer<?>[] kSerializerArr = PayAccountResponse.f;
            KSerializer<?> kSerializer = Y0.a;
            return new KSerializer[]{kSerializer, Ny0.a.u(kSerializer), kSerializer, kSerializerArr[3], kSerializer};
        }

        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }
    }

    public /* synthetic */ PayAccountResponse(int i, String str, String str2, String str3, d dVar, String str4, T0 t0) {
        if (31 != (i & 31)) {
            E0.b(i, 31, a.a.getDescriptor());
        }
        this.payAccountId = str;
        this.email = str2;
        this.lastAccessAt = str3;
        this.payAccountStatusCode = dVar;
        this.statusText = str4;
    }

    public static /* synthetic */ PayAccountResponse c(PayAccountResponse payAccountResponse, String str, String str2, String str3, d dVar, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = payAccountResponse.payAccountId;
        }
        if ((i & 2) != 0) {
            str2 = payAccountResponse.email;
        }
        if ((i & 4) != 0) {
            str3 = payAccountResponse.lastAccessAt;
        }
        if ((i & 8) != 0) {
            dVar = payAccountResponse.payAccountStatusCode;
        }
        if ((i & 16) != 0) {
            str4 = payAccountResponse.statusText;
        }
        String str5 = str4;
        String str6 = str3;
        return payAccountResponse.b(str, str2, str6, dVar, str5);
    }

    @JvmStatic
    public static final /* synthetic */ void i(PayAccountResponse self, Py0.d output, SerialDescriptor serialDesc) {
        p[] pVarArr = f;
        output.n(serialDesc, 0, self.payAccountId);
        output.z(serialDesc, 1, Y0.a, self.email);
        output.n(serialDesc, 2, self.lastAccessAt);
        output.B(serialDesc, 3, pVarArr[3], self.payAccountStatusCode);
        output.n(serialDesc, 4, self.statusText);
    }

    public final PayAccountResponse b(String payAccountId, String email, String lastAccessAt, d payAccountStatusCode, String statusText) {
        Intrinsics.j(payAccountId, "payAccountId");
        Intrinsics.j(lastAccessAt, "lastAccessAt");
        Intrinsics.j(payAccountStatusCode, "payAccountStatusCode");
        Intrinsics.j(statusText, "statusText");
        return new PayAccountResponse(payAccountId, email, lastAccessAt, payAccountStatusCode, statusText);
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getEmail() {
        return this.email;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getLastAccessAt() {
        return this.lastAccessAt;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PayAccountResponse)) {
            return false;
        }
        PayAccountResponse payAccountResponse = (PayAccountResponse) other;
        return Intrinsics.e(this.payAccountId, payAccountResponse.payAccountId) && Intrinsics.e(this.email, payAccountResponse.email) && Intrinsics.e(this.lastAccessAt, payAccountResponse.lastAccessAt) && this.payAccountStatusCode == payAccountResponse.payAccountStatusCode && Intrinsics.e(this.statusText, payAccountResponse.statusText);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getPayAccountId() {
        return this.payAccountId;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final d getPayAccountStatusCode() {
        return this.payAccountStatusCode;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getStatusText() {
        return this.statusText;
    }

    public int hashCode() {
        int iHashCode = this.payAccountId.hashCode() * 31;
        String str = this.email;
        return ((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.lastAccessAt.hashCode()) * 31) + this.payAccountStatusCode.hashCode()) * 31) + this.statusText.hashCode();
    }

    public String toString() {
        return "PayAccountResponse(payAccountId=" + this.payAccountId + ", email=" + this.email + ", lastAccessAt=" + this.lastAccessAt + ", payAccountStatusCode=" + this.payAccountStatusCode + ", statusText=" + this.statusText + ")";
    }

    public PayAccountResponse(String str, String str2, String str3, d dVar, String str4) {
        Intrinsics.j(str, "payAccountId");
        Intrinsics.j(str3, "lastAccessAt");
        Intrinsics.j(dVar, "payAccountStatusCode");
        Intrinsics.j(str4, "statusText");
        this.payAccountId = str;
        this.email = str2;
        this.lastAccessAt = str3;
        this.payAccountStatusCode = dVar;
        this.statusText = str4;
    }
}
