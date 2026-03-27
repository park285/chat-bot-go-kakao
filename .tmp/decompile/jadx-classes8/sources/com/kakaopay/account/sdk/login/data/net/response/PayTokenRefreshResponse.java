package com.kakaopay.account.sdk.login.data.net.response;

import My0.o;
import My0.p;
import Py0.c;
import Py0.d;
import Qy0.E0;
import Qy0.J0;
import Qy0.N;
import Qy0.T0;
import Qy0.Y0;
import Qy0.f;
import com.kakaopay.account.sdk.login.data.net.response.PayTokenResponse;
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

/* JADX INFO: compiled from: PayTokenRefreshResponse.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0087\b\u0018\u0000 .2\u00020\u0001:\u0002\u001f.BI\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001f\u0010 \u0012\u0004\b\"\u0010#\u001a\u0004\b!\u0010\u0018R \u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b$\u0010%\u0012\u0004\b'\u0010#\u001a\u0004\b$\u0010&R \u0010\b\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b!\u0010%\u0012\u0004\b)\u0010#\u001a\u0004\b(\u0010&R(\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b(\u0010*\u0012\u0004\b-\u0010#\u001a\u0004\b+\u0010,¨\u0006/"}, d2 = {"Lcom/kakaopay/account/sdk/login/data/net/response/PayTokenRefreshResponse;", "", "", "seen0", "", "payAccountId", "Lcom/kakaopay/account/sdk/login/data/net/response/PayTokenResponse;", "payAccessToken", "payRefreshToken", "", "triggers", "LQy0/T0;", "serializationConstructorMarker", "<init>", "(ILjava/lang/String;Lcom/kakaopay/account/sdk/login/data/net/response/PayTokenResponse;Lcom/kakaopay/account/sdk/login/data/net/response/PayTokenResponse;Ljava/util/List;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "f", "(Lcom/kakaopay/account/sdk/login/data/net/response/PayTokenRefreshResponse;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "c", "getPayAccountId$annotations", "()V", "b", "Lcom/kakaopay/account/sdk/login/data/net/response/PayTokenResponse;", "()Lcom/kakaopay/account/sdk/login/data/net/response/PayTokenResponse;", "getPayAccessToken$annotations", "d", "getPayRefreshToken$annotations", "Ljava/util/List;", "e", "()Ljava/util/List;", "getTriggers$annotations", "Companion", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PayTokenRefreshResponse {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int e = 8;

    @JvmField
    public static final KSerializer<Object>[] f = {null, null, null, new f<>(Y0.a)};

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final String payAccountId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final PayTokenResponse payAccessToken;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final PayTokenResponse payRefreshToken;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final List<String> triggers;

    /* JADX INFO: compiled from: PayTokenRefreshResponse.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakaopay/account/sdk/login/data/net/response/PayTokenRefreshResponse$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakaopay/account/sdk/login/data/net/response/PayTokenRefreshResponse;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<PayTokenRefreshResponse> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: PayTokenRefreshResponse.kt */
    @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakaopay/account/sdk/login/data/net/response/PayTokenRefreshResponse.$serializer", "LQy0/N;", "Lcom/kakaopay/account/sdk/login/data/net/response/PayTokenRefreshResponse;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakaopay/account/sdk/login/data/net/response/PayTokenRefreshResponse;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakaopay/account/sdk/login/data/net/response/PayTokenRefreshResponse;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Deprecated
    public /* synthetic */ class a implements N<PayTokenRefreshResponse> {
        public static final a a;
        public static final int b;
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            a = aVar;
            b = 8;
            J0 j0 = new J0("com.kakaopay.account.sdk.login.data.net.response.PayTokenRefreshResponse", aVar, 4);
            j0.p("pay_account_id", false);
            j0.p("pay_access_token", false);
            j0.p("refresh_token", false);
            j0.p("triggers", false);
            descriptor = j0;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final PayTokenRefreshResponse deserialize(Decoder decoder) throws UnknownFieldException {
            int i;
            String str;
            PayTokenResponse payTokenResponse;
            PayTokenResponse payTokenResponse2;
            List list;
            Intrinsics.j(decoder, "decoder");
            SerialDescriptor serialDescriptor = descriptor;
            c cVarB = decoder.b(serialDescriptor);
            My0.c[] cVarArr = PayTokenRefreshResponse.f;
            String strH = null;
            if (cVarB.i()) {
                String strH2 = cVarB.h(serialDescriptor, 0);
                PayTokenResponse.a aVar = PayTokenResponse.a.a;
                PayTokenResponse payTokenResponse3 = (PayTokenResponse) cVarB.s(serialDescriptor, 1, aVar, (Object) null);
                PayTokenResponse payTokenResponse4 = (PayTokenResponse) cVarB.s(serialDescriptor, 2, aVar, (Object) null);
                list = (List) cVarB.y(serialDescriptor, 3, cVarArr[3], (Object) null);
                str = strH2;
                payTokenResponse2 = payTokenResponse4;
                i = 15;
                payTokenResponse = payTokenResponse3;
            } else {
                boolean z = true;
                int i2 = 0;
                PayTokenResponse payTokenResponse5 = null;
                PayTokenResponse payTokenResponse6 = null;
                List list2 = null;
                while (z) {
                    int iU = cVarB.u(serialDescriptor);
                    if (iU == -1) {
                        z = false;
                    } else if (iU == 0) {
                        strH = cVarB.h(serialDescriptor, 0);
                        i2 |= 1;
                    } else if (iU == 1) {
                        payTokenResponse5 = (PayTokenResponse) cVarB.s(serialDescriptor, 1, PayTokenResponse.a.a, payTokenResponse5);
                        i2 |= 2;
                    } else if (iU == 2) {
                        payTokenResponse6 = (PayTokenResponse) cVarB.s(serialDescriptor, 2, PayTokenResponse.a.a, payTokenResponse6);
                        i2 |= 4;
                    } else {
                        if (iU != 3) {
                            throw new UnknownFieldException(iU);
                        }
                        list2 = (List) cVarB.y(serialDescriptor, 3, cVarArr[3], list2);
                        i2 |= 8;
                    }
                }
                i = i2;
                str = strH;
                payTokenResponse = payTokenResponse5;
                payTokenResponse2 = payTokenResponse6;
                list = list2;
            }
            cVarB.c(serialDescriptor);
            return new PayTokenRefreshResponse(i, str, payTokenResponse, payTokenResponse2, list, null);
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final void serialize(Encoder encoder, PayTokenRefreshResponse value) {
            Intrinsics.j(encoder, "encoder");
            Intrinsics.j(value, "value");
            SerialDescriptor serialDescriptor = descriptor;
            d dVarB = encoder.b(serialDescriptor);
            PayTokenRefreshResponse.f(value, dVarB, serialDescriptor);
            dVarB.c(serialDescriptor);
        }

        public final KSerializer<?>[] childSerializers() {
            KSerializer<?> kSerializerU = Ny0.a.u(PayTokenRefreshResponse.f[3]);
            PayTokenResponse.a aVar = PayTokenResponse.a.a;
            return new KSerializer[]{Y0.a, aVar, aVar, kSerializerU};
        }

        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }
    }

    public /* synthetic */ PayTokenRefreshResponse(int i, String str, PayTokenResponse payTokenResponse, PayTokenResponse payTokenResponse2, List list, T0 t0) {
        if (15 != (i & 15)) {
            E0.b(i, 15, a.a.getDescriptor());
        }
        this.payAccountId = str;
        this.payAccessToken = payTokenResponse;
        this.payRefreshToken = payTokenResponse2;
        this.triggers = list;
    }

    @JvmStatic
    public static final /* synthetic */ void f(PayTokenRefreshResponse self, d output, SerialDescriptor serialDesc) {
        p[] pVarArr = f;
        output.n(serialDesc, 0, self.payAccountId);
        PayTokenResponse.a aVar = PayTokenResponse.a.a;
        output.B(serialDesc, 1, aVar, self.payAccessToken);
        output.B(serialDesc, 2, aVar, self.payRefreshToken);
        output.z(serialDesc, 3, pVarArr[3], self.triggers);
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final PayTokenResponse getPayAccessToken() {
        return this.payAccessToken;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getPayAccountId() {
        return this.payAccountId;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final PayTokenResponse getPayRefreshToken() {
        return this.payRefreshToken;
    }

    public final List<String> e() {
        return this.triggers;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PayTokenRefreshResponse)) {
            return false;
        }
        PayTokenRefreshResponse payTokenRefreshResponse = (PayTokenRefreshResponse) other;
        return Intrinsics.e(this.payAccountId, payTokenRefreshResponse.payAccountId) && Intrinsics.e(this.payAccessToken, payTokenRefreshResponse.payAccessToken) && Intrinsics.e(this.payRefreshToken, payTokenRefreshResponse.payRefreshToken) && Intrinsics.e(this.triggers, payTokenRefreshResponse.triggers);
    }

    public int hashCode() {
        int iHashCode = ((((this.payAccountId.hashCode() * 31) + this.payAccessToken.hashCode()) * 31) + this.payRefreshToken.hashCode()) * 31;
        List<String> list = this.triggers;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    public String toString() {
        return "PayTokenRefreshResponse(payAccountId=" + this.payAccountId + ", payAccessToken=" + this.payAccessToken + ", payRefreshToken=" + this.payRefreshToken + ", triggers=" + this.triggers + ")";
    }
}
