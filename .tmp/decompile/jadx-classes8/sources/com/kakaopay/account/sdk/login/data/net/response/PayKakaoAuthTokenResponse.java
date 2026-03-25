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

/* JADX INFO: compiled from: PayKakaoAuthTokenResponse.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0019\b\u0087\b\u0018\u0000 52\u00020\u0001:\u0002\u00165BS\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0016\u0010 \u0012\u0004\b\"\u0010#\u001a\u0004\b!\u0010\u0019R \u0010\u0006\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b$\u0010 \u0012\u0004\b&\u0010#\u001a\u0004\b%\u0010\u0019R \u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b'\u0010(\u0012\u0004\b+\u0010#\u001a\u0004\b)\u0010*R \u0010\t\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b,\u0010 \u0012\u0004\b.\u0010#\u001a\u0004\b-\u0010\u0019R \u0010\n\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b/\u0010(\u0012\u0004\b1\u0010#\u001a\u0004\b0\u0010*R\"\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b2\u0010 \u0012\u0004\b4\u0010#\u001a\u0004\b3\u0010\u0019¨\u00066"}, d2 = {"Lcom/kakaopay/account/sdk/login/data/net/response/PayKakaoAuthTokenResponse;", "", "", "seen0", "", "tokenType", "accessToken", "", "expiresIn", "refreshToken", "refreshTokenExpiresIn", "scope", "LQy0/T0;", "serializationConstructorMarker", "<init>", "(ILjava/lang/String;Ljava/lang/String;JLjava/lang/String;JLjava/lang/String;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "a", "(Lcom/kakaopay/account/sdk/login/data/net/response/PayKakaoAuthTokenResponse;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTokenType", "getTokenType$annotations", "()V", "b", "getAccessToken", "getAccessToken$annotations", "c", "J", "getExpiresIn", "()J", "getExpiresIn$annotations", "d", "getRefreshToken", "getRefreshToken$annotations", "e", "getRefreshTokenExpiresIn", "getRefreshTokenExpiresIn$annotations", "f", "getScope", "getScope$annotations", "Companion", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PayKakaoAuthTokenResponse {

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
    public final long refreshTokenExpiresIn;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    public final String scope;

    /* JADX INFO: compiled from: PayKakaoAuthTokenResponse.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakaopay/account/sdk/login/data/net/response/PayKakaoAuthTokenResponse$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakaopay/account/sdk/login/data/net/response/PayKakaoAuthTokenResponse;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<PayKakaoAuthTokenResponse> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: PayKakaoAuthTokenResponse.kt */
    @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakaopay/account/sdk/login/data/net/response/PayKakaoAuthTokenResponse.$serializer", "LQy0/N;", "Lcom/kakaopay/account/sdk/login/data/net/response/PayKakaoAuthTokenResponse;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakaopay/account/sdk/login/data/net/response/PayKakaoAuthTokenResponse;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakaopay/account/sdk/login/data/net/response/PayKakaoAuthTokenResponse;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Deprecated
    public /* synthetic */ class a implements N<PayKakaoAuthTokenResponse> {
        public static final a a;
        public static final int b;
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            a = aVar;
            b = 8;
            J0 j0 = new J0("com.kakaopay.account.sdk.login.data.net.response.PayKakaoAuthTokenResponse", aVar, 6);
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
        public final PayKakaoAuthTokenResponse deserialize(Decoder decoder) throws UnknownFieldException {
            int i;
            String str;
            long j;
            String str2;
            String str3;
            String str4;
            long j2;
            Intrinsics.j(decoder, "decoder");
            SerialDescriptor serialDescriptor = descriptor;
            c cVarB = decoder.b(serialDescriptor);
            String strH = null;
            if (cVarB.i()) {
                String strH2 = cVarB.h(serialDescriptor, 0);
                String strH3 = cVarB.h(serialDescriptor, 1);
                long jD = cVarB.d(serialDescriptor, 2);
                String strH4 = cVarB.h(serialDescriptor, 3);
                long jD2 = cVarB.d(serialDescriptor, 4);
                str = strH2;
                str4 = (String) cVarB.y(serialDescriptor, 5, Y0.a, (Object) null);
                str3 = strH4;
                j = jD2;
                str2 = strH3;
                i = 63;
                j2 = jD;
            } else {
                long jD3 = 0;
                boolean z = true;
                int i2 = 0;
                String strH5 = null;
                String strH6 = null;
                String str5 = null;
                long jD4 = 0;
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
                            strH5 = cVarB.h(serialDescriptor, 1);
                            i2 |= 2;
                            break;
                        case 2:
                            jD4 = cVarB.d(serialDescriptor, 2);
                            i2 |= 4;
                            break;
                        case 3:
                            strH6 = cVarB.h(serialDescriptor, 3);
                            i2 |= 8;
                            break;
                        case 4:
                            jD3 = cVarB.d(serialDescriptor, 4);
                            i2 |= 16;
                            break;
                        case 5:
                            str5 = (String) cVarB.y(serialDescriptor, 5, Y0.a, str5);
                            i2 |= 32;
                            break;
                        default:
                            throw new UnknownFieldException(iU);
                    }
                }
                i = i2;
                str = strH;
                j = jD3;
                str2 = strH5;
                str3 = strH6;
                str4 = str5;
                j2 = jD4;
            }
            cVarB.c(serialDescriptor);
            return new PayKakaoAuthTokenResponse(i, str, str2, j2, str3, j, str4, null);
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final void serialize(Encoder encoder, PayKakaoAuthTokenResponse value) {
            Intrinsics.j(encoder, "encoder");
            Intrinsics.j(value, "value");
            SerialDescriptor serialDescriptor = descriptor;
            d dVarB = encoder.b(serialDescriptor);
            PayKakaoAuthTokenResponse.a(value, dVarB, serialDescriptor);
            dVarB.c(serialDescriptor);
        }

        public final KSerializer<?>[] childSerializers() {
            KSerializer<?> kSerializer = Y0.a;
            KSerializer<?> kSerializerU = Ny0.a.u(kSerializer);
            i0 i0Var = i0.a;
            return new KSerializer[]{kSerializer, kSerializer, i0Var, kSerializer, i0Var, kSerializerU};
        }

        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }
    }

    public /* synthetic */ PayKakaoAuthTokenResponse(int i, String str, String str2, long j, String str3, long j2, String str4, T0 t0) {
        if (63 != (i & 63)) {
            E0.b(i, 63, a.a.getDescriptor());
        }
        this.tokenType = str;
        this.accessToken = str2;
        this.expiresIn = j;
        this.refreshToken = str3;
        this.refreshTokenExpiresIn = j2;
        this.scope = str4;
    }

    @JvmStatic
    public static final /* synthetic */ void a(PayKakaoAuthTokenResponse self, d output, SerialDescriptor serialDesc) {
        output.n(serialDesc, 0, self.tokenType);
        output.n(serialDesc, 1, self.accessToken);
        output.s(serialDesc, 2, self.expiresIn);
        output.n(serialDesc, 3, self.refreshToken);
        output.s(serialDesc, 4, self.refreshTokenExpiresIn);
        output.z(serialDesc, 5, Y0.a, self.scope);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PayKakaoAuthTokenResponse)) {
            return false;
        }
        PayKakaoAuthTokenResponse payKakaoAuthTokenResponse = (PayKakaoAuthTokenResponse) other;
        return Intrinsics.e(this.tokenType, payKakaoAuthTokenResponse.tokenType) && Intrinsics.e(this.accessToken, payKakaoAuthTokenResponse.accessToken) && this.expiresIn == payKakaoAuthTokenResponse.expiresIn && Intrinsics.e(this.refreshToken, payKakaoAuthTokenResponse.refreshToken) && this.refreshTokenExpiresIn == payKakaoAuthTokenResponse.refreshTokenExpiresIn && Intrinsics.e(this.scope, payKakaoAuthTokenResponse.scope);
    }

    public int hashCode() {
        int iHashCode = ((((((((this.tokenType.hashCode() * 31) + this.accessToken.hashCode()) * 31) + Long.hashCode(this.expiresIn)) * 31) + this.refreshToken.hashCode()) * 31) + Long.hashCode(this.refreshTokenExpiresIn)) * 31;
        String str = this.scope;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "PayKakaoAuthTokenResponse(tokenType=" + this.tokenType + ", accessToken=" + this.accessToken + ", expiresIn=" + this.expiresIn + ", refreshToken=" + this.refreshToken + ", refreshTokenExpiresIn=" + this.refreshTokenExpiresIn + ", scope=" + this.scope + ")";
    }
}
