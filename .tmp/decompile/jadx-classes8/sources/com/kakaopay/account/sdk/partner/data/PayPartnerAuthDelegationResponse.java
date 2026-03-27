package com.kakaopay.account.sdk.partner.data;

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
import Qy0.i;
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

/* JADX INFO: compiled from: PayPartnerAuthDelegationResponse.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0019\b\u0087\b\u0018\u0000 +2\u00020\u0001:\u0003,\u001e+B?\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001c\u001a\u00020\t2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u0012\u0004\b!\u0010\"\u001a\u0004\b \u0010\u0018R&\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0015\u0010#\u0012\u0004\b&\u0010\"\u001a\u0004\b$\u0010%R\"\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b'\u0010(\u0012\u0004\b*\u0010\"\u001a\u0004\b\n\u0010)¨\u0006-"}, d2 = {"Lcom/kakaopay/account/sdk/partner/data/PayPartnerAuthDelegationResponse;", "", "", "seen0", "", "termsAgreementSessionToken", "", "Lcom/kakaopay/account/sdk/partner/data/PayPartnerAuthDelegationResponse$PaySecurityDelegationTermsResponse;", "terms", "", "isConnectedService", "LQy0/T0;", "serializationConstructorMarker", "<init>", "(ILjava/lang/String;Ljava/util/List;Ljava/lang/Boolean;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "b", "(Lcom/kakaopay/account/sdk/partner/data/PayPartnerAuthDelegationResponse;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getTermsAgreementSessionToken", "getTermsAgreementSessionToken$annotations", "()V", "Ljava/util/List;", "getTerms", "()Ljava/util/List;", "getTerms$annotations", "c", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "isConnectedService$annotations", "Companion", "PaySecurityDelegationTermsResponse", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PayPartnerAuthDelegationResponse {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int d = 8;

    @JvmField
    public static final KSerializer<Object>[] e = {null, new f<>(PaySecurityDelegationTermsResponse.a.a), null};

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final String termsAgreementSessionToken;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final List<PaySecurityDelegationTermsResponse> terms;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final Boolean isConnectedService;

    /* JADX INFO: compiled from: PayPartnerAuthDelegationResponse.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakaopay/account/sdk/partner/data/PayPartnerAuthDelegationResponse$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakaopay/account/sdk/partner/data/PayPartnerAuthDelegationResponse;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<PayPartnerAuthDelegationResponse> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: PayPartnerAuthDelegationResponse.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0017\b\u0087\b\u0018\u0000 (2\u00020\u0001:\u0002\u0013(B7\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001a\u001a\u00020\u00062\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0013\u0010\u001c\u0012\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001d\u0010\u0016R \u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b \u0010!\u0012\u0004\b$\u0010\u001f\u001a\u0004\b\"\u0010#R\"\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b%\u0010\u001c\u0012\u0004\b'\u0010\u001f\u001a\u0004\b&\u0010\u0016¨\u0006)"}, d2 = {"Lcom/kakaopay/account/sdk/partner/data/PayPartnerAuthDelegationResponse$PaySecurityDelegationTermsResponse;", "", "", "seen0", "", "termsId", "", "optional", "agreementStatus", "LQy0/T0;", "serializationConstructorMarker", "<init>", "(ILjava/lang/String;ZLjava/lang/String;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "a", "(Lcom/kakaopay/account/sdk/partner/data/PayPartnerAuthDelegationResponse$PaySecurityDelegationTermsResponse;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTermsId", "getTermsId$annotations", "()V", "b", "Z", "getOptional", "()Z", "getOptional$annotations", "c", "getAgreementStatus", "getAgreementStatus$annotations", "Companion", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @o
    public static final /* data */ class PaySecurityDelegationTermsResponse {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final String termsId;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final boolean optional;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final String agreementStatus;

        /* JADX INFO: compiled from: PayPartnerAuthDelegationResponse.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakaopay/account/sdk/partner/data/PayPartnerAuthDelegationResponse$PaySecurityDelegationTermsResponse$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakaopay/account/sdk/partner/data/PayPartnerAuthDelegationResponse$PaySecurityDelegationTermsResponse;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            public Companion() {
            }

            public final KSerializer<PaySecurityDelegationTermsResponse> serializer() {
                return a.a;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        /* JADX INFO: compiled from: PayPartnerAuthDelegationResponse.kt */
        @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakaopay/account/sdk/partner/data/PayPartnerAuthDelegationResponse.PaySecurityDelegationTermsResponse.$serializer", "LQy0/N;", "Lcom/kakaopay/account/sdk/partner/data/PayPartnerAuthDelegationResponse$PaySecurityDelegationTermsResponse;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakaopay/account/sdk/partner/data/PayPartnerAuthDelegationResponse$PaySecurityDelegationTermsResponse;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakaopay/account/sdk/partner/data/PayPartnerAuthDelegationResponse$PaySecurityDelegationTermsResponse;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @Deprecated
        public /* synthetic */ class a implements N<PaySecurityDelegationTermsResponse> {
            public static final a a;
            public static final int b;
            private static final SerialDescriptor descriptor;

            static {
                a aVar = new a();
                a = aVar;
                b = 8;
                J0 j0 = new J0("com.kakaopay.account.sdk.partner.data.PayPartnerAuthDelegationResponse.PaySecurityDelegationTermsResponse", aVar, 3);
                j0.p("terms_id", false);
                j0.p("optional", false);
                j0.p("agreement_status", false);
                descriptor = j0;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final PaySecurityDelegationTermsResponse deserialize(Decoder decoder) throws UnknownFieldException {
                boolean z;
                int i;
                String str;
                String str2;
                Intrinsics.j(decoder, "decoder");
                SerialDescriptor serialDescriptor = descriptor;
                c cVarB = decoder.b(serialDescriptor);
                if (cVarB.i()) {
                    String strH = cVarB.h(serialDescriptor, 0);
                    boolean zC = cVarB.C(serialDescriptor, 1);
                    str = strH;
                    str2 = (String) cVarB.y(serialDescriptor, 2, Y0.a, (Object) null);
                    z = zC;
                    i = 7;
                } else {
                    boolean z2 = true;
                    boolean zC2 = false;
                    String strH2 = null;
                    String str3 = null;
                    int i2 = 0;
                    while (z2) {
                        int iU = cVarB.u(serialDescriptor);
                        if (iU == -1) {
                            z2 = false;
                        } else if (iU == 0) {
                            strH2 = cVarB.h(serialDescriptor, 0);
                            i2 |= 1;
                        } else if (iU == 1) {
                            zC2 = cVarB.C(serialDescriptor, 1);
                            i2 |= 2;
                        } else {
                            if (iU != 2) {
                                throw new UnknownFieldException(iU);
                            }
                            str3 = (String) cVarB.y(serialDescriptor, 2, Y0.a, str3);
                            i2 |= 4;
                        }
                    }
                    z = zC2;
                    i = i2;
                    str = strH2;
                    str2 = str3;
                }
                cVarB.c(serialDescriptor);
                return new PaySecurityDelegationTermsResponse(i, str, z, str2, null);
            }

            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final void serialize(Encoder encoder, PaySecurityDelegationTermsResponse value) {
                Intrinsics.j(encoder, "encoder");
                Intrinsics.j(value, "value");
                SerialDescriptor serialDescriptor = descriptor;
                d dVarB = encoder.b(serialDescriptor);
                PaySecurityDelegationTermsResponse.a(value, dVarB, serialDescriptor);
                dVarB.c(serialDescriptor);
            }

            public final KSerializer<?>[] childSerializers() {
                KSerializer<?> kSerializer = Y0.a;
                return new KSerializer[]{kSerializer, i.a, Ny0.a.u(kSerializer)};
            }

            public final SerialDescriptor getDescriptor() {
                return descriptor;
            }
        }

        public /* synthetic */ PaySecurityDelegationTermsResponse(int i, String str, boolean z, String str2, T0 t0) {
            if (7 != (i & 7)) {
                E0.b(i, 7, a.a.getDescriptor());
            }
            this.termsId = str;
            this.optional = z;
            this.agreementStatus = str2;
        }

        @JvmStatic
        public static final /* synthetic */ void a(PaySecurityDelegationTermsResponse self, d output, SerialDescriptor serialDesc) {
            output.n(serialDesc, 0, self.termsId);
            output.m(serialDesc, 1, self.optional);
            output.z(serialDesc, 2, Y0.a, self.agreementStatus);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PaySecurityDelegationTermsResponse)) {
                return false;
            }
            PaySecurityDelegationTermsResponse paySecurityDelegationTermsResponse = (PaySecurityDelegationTermsResponse) other;
            return Intrinsics.e(this.termsId, paySecurityDelegationTermsResponse.termsId) && this.optional == paySecurityDelegationTermsResponse.optional && Intrinsics.e(this.agreementStatus, paySecurityDelegationTermsResponse.agreementStatus);
        }

        public int hashCode() {
            int iHashCode = ((this.termsId.hashCode() * 31) + Boolean.hashCode(this.optional)) * 31;
            String str = this.agreementStatus;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "PaySecurityDelegationTermsResponse(termsId=" + this.termsId + ", optional=" + this.optional + ", agreementStatus=" + this.agreementStatus + ")";
        }
    }

    /* JADX INFO: compiled from: PayPartnerAuthDelegationResponse.kt */
    @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakaopay/account/sdk/partner/data/PayPartnerAuthDelegationResponse.$serializer", "LQy0/N;", "Lcom/kakaopay/account/sdk/partner/data/PayPartnerAuthDelegationResponse;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakaopay/account/sdk/partner/data/PayPartnerAuthDelegationResponse;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakaopay/account/sdk/partner/data/PayPartnerAuthDelegationResponse;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Deprecated
    public /* synthetic */ class a implements N<PayPartnerAuthDelegationResponse> {
        public static final a a;
        public static final int b;
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            a = aVar;
            b = 8;
            J0 j0 = new J0("com.kakaopay.account.sdk.partner.data.PayPartnerAuthDelegationResponse", aVar, 3);
            j0.p("terms_agreement_session_token", false);
            j0.p("terms", false);
            j0.p("is_connected_service", false);
            descriptor = j0;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final PayPartnerAuthDelegationResponse deserialize(Decoder decoder) throws UnknownFieldException {
            int i;
            String str;
            List list;
            Boolean bool;
            Intrinsics.j(decoder, "decoder");
            SerialDescriptor serialDescriptor = descriptor;
            c cVarB = decoder.b(serialDescriptor);
            My0.c[] cVarArr = PayPartnerAuthDelegationResponse.e;
            String strH = null;
            if (cVarB.i()) {
                String strH2 = cVarB.h(serialDescriptor, 0);
                list = (List) cVarB.s(serialDescriptor, 1, cVarArr[1], (Object) null);
                str = strH2;
                bool = (Boolean) cVarB.y(serialDescriptor, 2, i.a, (Object) null);
                i = 7;
            } else {
                boolean z = true;
                int i2 = 0;
                List list2 = null;
                Boolean bool2 = null;
                while (z) {
                    int iU = cVarB.u(serialDescriptor);
                    if (iU == -1) {
                        z = false;
                    } else if (iU == 0) {
                        strH = cVarB.h(serialDescriptor, 0);
                        i2 |= 1;
                    } else if (iU == 1) {
                        list2 = (List) cVarB.s(serialDescriptor, 1, cVarArr[1], list2);
                        i2 |= 2;
                    } else {
                        if (iU != 2) {
                            throw new UnknownFieldException(iU);
                        }
                        bool2 = (Boolean) cVarB.y(serialDescriptor, 2, i.a, bool2);
                        i2 |= 4;
                    }
                }
                i = i2;
                str = strH;
                list = list2;
                bool = bool2;
            }
            cVarB.c(serialDescriptor);
            return new PayPartnerAuthDelegationResponse(i, str, list, bool, null);
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final void serialize(Encoder encoder, PayPartnerAuthDelegationResponse value) {
            Intrinsics.j(encoder, "encoder");
            Intrinsics.j(value, "value");
            SerialDescriptor serialDescriptor = descriptor;
            d dVarB = encoder.b(serialDescriptor);
            PayPartnerAuthDelegationResponse.b(value, dVarB, serialDescriptor);
            dVarB.c(serialDescriptor);
        }

        public final KSerializer<?>[] childSerializers() {
            return new KSerializer[]{Y0.a, PayPartnerAuthDelegationResponse.e[1], Ny0.a.u(i.a)};
        }

        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }
    }

    public /* synthetic */ PayPartnerAuthDelegationResponse(int i, String str, List list, Boolean bool, T0 t0) {
        if (7 != (i & 7)) {
            E0.b(i, 7, a.a.getDescriptor());
        }
        this.termsAgreementSessionToken = str;
        this.terms = list;
        this.isConnectedService = bool;
    }

    @JvmStatic
    public static final /* synthetic */ void b(PayPartnerAuthDelegationResponse self, d output, SerialDescriptor serialDesc) {
        p[] pVarArr = e;
        output.n(serialDesc, 0, self.termsAgreementSessionToken);
        output.B(serialDesc, 1, pVarArr[1], self.terms);
        output.z(serialDesc, 2, i.a, self.isConnectedService);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PayPartnerAuthDelegationResponse)) {
            return false;
        }
        PayPartnerAuthDelegationResponse payPartnerAuthDelegationResponse = (PayPartnerAuthDelegationResponse) other;
        return Intrinsics.e(this.termsAgreementSessionToken, payPartnerAuthDelegationResponse.termsAgreementSessionToken) && Intrinsics.e(this.terms, payPartnerAuthDelegationResponse.terms) && Intrinsics.e(this.isConnectedService, payPartnerAuthDelegationResponse.isConnectedService);
    }

    public int hashCode() {
        int iHashCode = ((this.termsAgreementSessionToken.hashCode() * 31) + this.terms.hashCode()) * 31;
        Boolean bool = this.isConnectedService;
        return iHashCode + (bool == null ? 0 : bool.hashCode());
    }

    public String toString() {
        return "PayPartnerAuthDelegationResponse(termsAgreementSessionToken=" + this.termsAgreementSessionToken + ", terms=" + this.terms + ", isConnectedService=" + this.isConnectedService + ")";
    }
}
