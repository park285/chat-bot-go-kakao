package com.kakaopay.account.sdk.login.data.net.response;

import My0.o;
import Py0.c;
import Py0.d;
import Qy0.E0;
import Qy0.J0;
import Qy0.N;
import Qy0.T0;
import Qy0.Y0;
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

/* JADX INFO: compiled from: PayKakaoAuthCodeTokenResponse.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0016\b\u0087\b\u0018\u0000 22\u00020\u0001:\u0002 2BU\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b \u0010!\u0012\u0004\b#\u0010$\u001a\u0004\b\"\u0010\u0019R \u0010\u0006\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b%\u0010!\u0012\u0004\b&\u0010$\u001a\u0004\b \u0010\u0019R \u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b'\u0010(\u0012\u0004\b*\u0010$\u001a\u0004\b%\u0010)R\"\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b+\u0010!\u0012\u0004\b,\u0010$\u001a\u0004\b'\u0010\u0019R\"\u0010\n\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b-\u0010.\u0012\u0004\b0\u0010$\u001a\u0004\b+\u0010/R\"\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\"\u0010!\u0012\u0004\b1\u0010$\u001a\u0004\b-\u0010\u0019¨\u00063"}, d2 = {"Lcom/kakaopay/account/sdk/login/data/net/response/PayKakaoAuthCodeTokenResponse;", "", "", "seen0", "", "tokenType", "accessToken", "", "expiresIn", "refreshToken", "refreshTokenExpiresIn", "scope", "LQy0/T0;", "serializationConstructorMarker", "<init>", "(ILjava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/Long;Ljava/lang/String;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "g", "(Lcom/kakaopay/account/sdk/login/data/net/response/PayKakaoAuthCodeTokenResponse;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "f", "getTokenType$annotations", "()V", "b", "getAccessToken$annotations", "c", "J", "()J", "getExpiresIn$annotations", "d", "getRefreshToken$annotations", "e", "Ljava/lang/Long;", "()Ljava/lang/Long;", "getRefreshTokenExpiresIn$annotations", "getScope$annotations", "Companion", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PayKakaoAuthCodeTokenResponse {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final String tokenType;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final String accessToken;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final long expiresIn;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final String refreshToken;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final Long refreshTokenExpiresIn;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    public final String scope;

    /* JADX INFO: compiled from: PayKakaoAuthCodeTokenResponse.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakaopay/account/sdk/login/data/net/response/PayKakaoAuthCodeTokenResponse$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakaopay/account/sdk/login/data/net/response/PayKakaoAuthCodeTokenResponse;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<PayKakaoAuthCodeTokenResponse> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: PayKakaoAuthCodeTokenResponse.kt */
    @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakaopay/account/sdk/login/data/net/response/PayKakaoAuthCodeTokenResponse.$serializer", "LQy0/N;", "Lcom/kakaopay/account/sdk/login/data/net/response/PayKakaoAuthCodeTokenResponse;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakaopay/account/sdk/login/data/net/response/PayKakaoAuthCodeTokenResponse;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakaopay/account/sdk/login/data/net/response/PayKakaoAuthCodeTokenResponse;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Deprecated
    public /* synthetic */ class a implements N<PayKakaoAuthCodeTokenResponse> {
        public static final a a;
        public static final int b;
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            a = aVar;
            b = 8;
            J0 j0 = new J0("com.kakaopay.account.sdk.login.data.net.response.PayKakaoAuthCodeTokenResponse", aVar, 6);
            j0.p("token_type", false);
            j0.p("access_token", false);
            j0.p("expires_in", false);
            j0.p("refresh_token", false);
            j0.p("refresh_token_expires_in", false);
            j0.p("scope", false);
            descriptor = j0;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final PayKakaoAuthCodeTokenResponse deserialize(Decoder decoder) throws UnknownFieldException {
            int i;
            String str;
            String str2;
            String str3;
            Long l;
            String str4;
            long j;
            Intrinsics.j(decoder, "decoder");
            SerialDescriptor serialDescriptor = descriptor;
            c cVarB = decoder.b(serialDescriptor);
            String strH = null;
            if (cVarB.i()) {
                String strH2 = cVarB.h(serialDescriptor, 0);
                String strH3 = cVarB.h(serialDescriptor, 1);
                long jD = cVarB.d(serialDescriptor, 2);
                Y0 y0 = Y0.a;
                String str5 = (String) cVarB.y(serialDescriptor, 3, y0, (Object) null);
                Long l2 = (Long) cVarB.y(serialDescriptor, 4, i0.a, (Object) null);
                str = strH2;
                str4 = (String) cVarB.y(serialDescriptor, 5, y0, (Object) null);
                str3 = str5;
                l = l2;
                i = 63;
                str2 = strH3;
                j = jD;
            } else {
                boolean z = true;
                int i2 = 0;
                Long l3 = null;
                String str6 = null;
                long jD2 = 0;
                String strH4 = null;
                String str7 = null;
                while (z) {
                    int iU = cVarB.u(serialDescriptor);
                    switch (iU) {
                        case -1:
                            z = false;
                            continue;
                        case 0:
                            strH = cVarB.h(serialDescriptor, 0);
                            i2 |= 1;
                            continue;
                        case 1:
                            strH4 = cVarB.h(serialDescriptor, 1);
                            i2 |= 2;
                            break;
                        case 2:
                            jD2 = cVarB.d(serialDescriptor, 2);
                            i2 |= 4;
                            break;
                        case 3:
                            str7 = (String) cVarB.y(serialDescriptor, 3, Y0.a, str7);
                            i2 |= 8;
                            break;
                        case 4:
                            l3 = (Long) cVarB.y(serialDescriptor, 4, i0.a, l3);
                            i2 |= 16;
                            break;
                        case 5:
                            str6 = (String) cVarB.y(serialDescriptor, 5, Y0.a, str6);
                            i2 |= 32;
                            break;
                        default:
                            throw new UnknownFieldException(iU);
                    }
                }
                i = i2;
                str = strH;
                str2 = strH4;
                str3 = str7;
                l = l3;
                str4 = str6;
                j = jD2;
            }
            cVarB.c(serialDescriptor);
            return new PayKakaoAuthCodeTokenResponse(i, str, str2, j, str3, l, str4, null);
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final void serialize(Encoder encoder, PayKakaoAuthCodeTokenResponse value) {
            Intrinsics.j(encoder, "encoder");
            Intrinsics.j(value, "value");
            SerialDescriptor serialDescriptor = descriptor;
            d dVarB = encoder.b(serialDescriptor);
            PayKakaoAuthCodeTokenResponse.g(value, dVarB, serialDescriptor);
            dVarB.c(serialDescriptor);
        }

        public final KSerializer<?>[] childSerializers() {
            KSerializer<?> kSerializer = Y0.a;
            KSerializer<?> kSerializer2 = i0.a;
            return new KSerializer[]{kSerializer, kSerializer, kSerializer2, Ny0.a.u(kSerializer), Ny0.a.u(kSerializer2), Ny0.a.u(kSerializer)};
        }

        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }
    }

    public /* synthetic */ PayKakaoAuthCodeTokenResponse(int i, String str, String str2, long j, String str3, Long l, String str4, T0 t0) {
        if (63 != (i & 63)) {
            E0.b(i, 63, a.a.getDescriptor());
        }
        this.tokenType = str;
        this.accessToken = str2;
        this.expiresIn = j;
        this.refreshToken = str3;
        this.refreshTokenExpiresIn = l;
        this.scope = str4;
    }

    @JvmStatic
    public static final /* synthetic */ void g(PayKakaoAuthCodeTokenResponse self, d output, SerialDescriptor serialDesc) {
        output.n(serialDesc, 0, self.tokenType);
        output.n(serialDesc, 1, self.accessToken);
        output.s(serialDesc, 2, self.expiresIn);
        Y0 y0 = Y0.a;
        output.z(serialDesc, 3, y0, self.refreshToken);
        output.z(serialDesc, 4, i0.a, self.refreshTokenExpiresIn);
        output.z(serialDesc, 5, y0, self.scope);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getAccessToken() {
        return this.accessToken;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final long getExpiresIn() {
        return this.expiresIn;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getRefreshToken() {
        return this.refreshToken;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Long getRefreshTokenExpiresIn() {
        return this.refreshTokenExpiresIn;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getScope() {
        return this.scope;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PayKakaoAuthCodeTokenResponse)) {
            return false;
        }
        PayKakaoAuthCodeTokenResponse payKakaoAuthCodeTokenResponse = (PayKakaoAuthCodeTokenResponse) other;
        return Intrinsics.e(this.tokenType, payKakaoAuthCodeTokenResponse.tokenType) && Intrinsics.e(this.accessToken, payKakaoAuthCodeTokenResponse.accessToken) && this.expiresIn == payKakaoAuthCodeTokenResponse.expiresIn && Intrinsics.e(this.refreshToken, payKakaoAuthCodeTokenResponse.refreshToken) && Intrinsics.e(this.refreshTokenExpiresIn, payKakaoAuthCodeTokenResponse.refreshTokenExpiresIn) && Intrinsics.e(this.scope, payKakaoAuthCodeTokenResponse.scope);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getTokenType() {
        return this.tokenType;
    }

    public int hashCode() {
        int iHashCode = ((((this.tokenType.hashCode() * 31) + this.accessToken.hashCode()) * 31) + Long.hashCode(this.expiresIn)) * 31;
        String str = this.refreshToken;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Long l = this.refreshTokenExpiresIn;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        String str2 = this.scope;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "PayKakaoAuthCodeTokenResponse(tokenType=" + this.tokenType + ", accessToken=" + this.accessToken + ", expiresIn=" + this.expiresIn + ", refreshToken=" + this.refreshToken + ", refreshTokenExpiresIn=" + this.refreshTokenExpiresIn + ", scope=" + this.scope + ")";
    }
}
