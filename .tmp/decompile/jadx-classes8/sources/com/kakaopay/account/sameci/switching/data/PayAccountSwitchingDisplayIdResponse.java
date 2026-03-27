package com.kakaopay.account.sameci.switching.data;

import My0.o;
import Py0.c;
import Py0.d;
import Qy0.E0;
import Qy0.J0;
import Qy0.N;
import Qy0.T0;
import Qy0.Y0;
import Qy0.i;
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
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0019\b\u0081\b\u0018\u0000 ,2\u00020\u0001:\u0002\u001e,BK\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001c\u001a\u00020\t2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u0012\u0004\b \u0010!\u001a\u0004\b\u001e\u0010\u0018R\"\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\"\u0010\u001f\u0012\u0004\b#\u0010!\u001a\u0004\b\"\u0010\u0018R \u0010\u0007\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b$\u0010\u001f\u0012\u0004\b%\u0010!\u001a\u0004\b$\u0010\u0018R\"\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b&\u0010\u001f\u0012\u0004\b'\u0010!\u001a\u0004\b&\u0010\u0018R \u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b(\u0010)\u0012\u0004\b+\u0010!\u001a\u0004\b(\u0010*¨\u0006-"}, d2 = {"Lcom/kakaopay/account/sameci/switching/data/PayAccountSwitchingDisplayIdResponse;", "", "", "seen0", "", "fromAccountDisplayId", "fromAccountProfileUrl", "toAccountDisplayId", "toAccountProfileUrl", "", "isKakaoForceDeactivated", "LQy0/T0;", "serializationConstructorMarker", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "f", "(Lcom/kakaopay/account/sameci/switching/data/PayAccountSwitchingDisplayIdResponse;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getFromAccountDisplayId$annotations", "()V", "b", "getFromAccountProfileUrl$annotations", "c", "getToAccountDisplayId$annotations", "d", "getToAccountProfileUrl$annotations", "e", "Z", "()Z", "isKakaoForceDeactivated$annotations", "Companion", "sameci_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PayAccountSwitchingDisplayIdResponse {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final String fromAccountDisplayId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final String fromAccountProfileUrl;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final String toAccountDisplayId;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final String toAccountProfileUrl;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final boolean isKakaoForceDeactivated;

    /* JADX INFO: compiled from: PayAccountSwitchingResponse.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakaopay/account/sameci/switching/data/PayAccountSwitchingDisplayIdResponse$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakaopay/account/sameci/switching/data/PayAccountSwitchingDisplayIdResponse;", "sameci_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<PayAccountSwitchingDisplayIdResponse> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: PayAccountSwitchingResponse.kt */
    @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakaopay/account/sameci/switching/data/PayAccountSwitchingDisplayIdResponse.$serializer", "LQy0/N;", "Lcom/kakaopay/account/sameci/switching/data/PayAccountSwitchingDisplayIdResponse;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakaopay/account/sameci/switching/data/PayAccountSwitchingDisplayIdResponse;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakaopay/account/sameci/switching/data/PayAccountSwitchingDisplayIdResponse;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "sameci_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Deprecated
    public /* synthetic */ class a implements N<PayAccountSwitchingDisplayIdResponse> {
        public static final a a;
        public static final int b;
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            a = aVar;
            J0 j0 = new J0("com.kakaopay.account.sameci.switching.data.PayAccountSwitchingDisplayIdResponse", aVar, 5);
            j0.p("from_account_display_id", false);
            j0.p("from_account_profile_image_url", false);
            j0.p("to_account_display_id", false);
            j0.p("to_account_profile_image_url", false);
            j0.p("is_kakao_forced_deactivated_hold_pay_account", false);
            descriptor = j0;
            b = 8;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final PayAccountSwitchingDisplayIdResponse deserialize(Decoder decoder) throws UnknownFieldException {
            boolean zC;
            int i;
            String str;
            String str2;
            String str3;
            String str4;
            Intrinsics.j(decoder, "decoder");
            SerialDescriptor serialDescriptor = descriptor;
            c cVarB = decoder.b(serialDescriptor);
            if (cVarB.i()) {
                String strH = cVarB.h(serialDescriptor, 0);
                Y0 y0 = Y0.a;
                String str5 = (String) cVarB.y(serialDescriptor, 1, y0, (Object) null);
                String strH2 = cVarB.h(serialDescriptor, 2);
                str = strH;
                str4 = (String) cVarB.y(serialDescriptor, 3, y0, (Object) null);
                zC = cVarB.C(serialDescriptor, 4);
                str3 = strH2;
                str2 = str5;
                i = 31;
            } else {
                boolean z = true;
                boolean zC2 = false;
                String strH3 = null;
                String str6 = null;
                String strH4 = null;
                String str7 = null;
                int i2 = 0;
                while (z) {
                    int iU = cVarB.u(serialDescriptor);
                    if (iU == -1) {
                        z = false;
                    } else if (iU == 0) {
                        strH3 = cVarB.h(serialDescriptor, 0);
                        i2 |= 1;
                    } else if (iU == 1) {
                        str6 = (String) cVarB.y(serialDescriptor, 1, Y0.a, str6);
                        i2 |= 2;
                    } else if (iU == 2) {
                        strH4 = cVarB.h(serialDescriptor, 2);
                        i2 |= 4;
                    } else if (iU == 3) {
                        str7 = (String) cVarB.y(serialDescriptor, 3, Y0.a, str7);
                        i2 |= 8;
                    } else {
                        if (iU != 4) {
                            throw new UnknownFieldException(iU);
                        }
                        zC2 = cVarB.C(serialDescriptor, 4);
                        i2 |= 16;
                    }
                }
                zC = zC2;
                i = i2;
                str = strH3;
                str2 = str6;
                str3 = strH4;
                str4 = str7;
            }
            cVarB.c(serialDescriptor);
            return new PayAccountSwitchingDisplayIdResponse(i, str, str2, str3, str4, zC, null);
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final void serialize(Encoder encoder, PayAccountSwitchingDisplayIdResponse value) {
            Intrinsics.j(encoder, "encoder");
            Intrinsics.j(value, "value");
            SerialDescriptor serialDescriptor = descriptor;
            d dVarB = encoder.b(serialDescriptor);
            PayAccountSwitchingDisplayIdResponse.f(value, dVarB, serialDescriptor);
            dVarB.c(serialDescriptor);
        }

        public final KSerializer<?>[] childSerializers() {
            KSerializer<?> kSerializer = Y0.a;
            return new KSerializer[]{kSerializer, Ny0.a.u(kSerializer), kSerializer, Ny0.a.u(kSerializer), i.a};
        }

        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }
    }

    public /* synthetic */ PayAccountSwitchingDisplayIdResponse(int i, String str, String str2, String str3, String str4, boolean z, T0 t0) {
        if (31 != (i & 31)) {
            E0.b(i, 31, a.a.getDescriptor());
        }
        this.fromAccountDisplayId = str;
        this.fromAccountProfileUrl = str2;
        this.toAccountDisplayId = str3;
        this.toAccountProfileUrl = str4;
        this.isKakaoForceDeactivated = z;
    }

    @JvmStatic
    public static final /* synthetic */ void f(PayAccountSwitchingDisplayIdResponse self, d output, SerialDescriptor serialDesc) {
        output.n(serialDesc, 0, self.fromAccountDisplayId);
        Y0 y0 = Y0.a;
        output.z(serialDesc, 1, y0, self.fromAccountProfileUrl);
        output.n(serialDesc, 2, self.toAccountDisplayId);
        output.z(serialDesc, 3, y0, self.toAccountProfileUrl);
        output.m(serialDesc, 4, self.isKakaoForceDeactivated);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getFromAccountDisplayId() {
        return this.fromAccountDisplayId;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getFromAccountProfileUrl() {
        return this.fromAccountProfileUrl;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getToAccountDisplayId() {
        return this.toAccountDisplayId;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getToAccountProfileUrl() {
        return this.toAccountProfileUrl;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final boolean getIsKakaoForceDeactivated() {
        return this.isKakaoForceDeactivated;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PayAccountSwitchingDisplayIdResponse)) {
            return false;
        }
        PayAccountSwitchingDisplayIdResponse payAccountSwitchingDisplayIdResponse = (PayAccountSwitchingDisplayIdResponse) other;
        return Intrinsics.e(this.fromAccountDisplayId, payAccountSwitchingDisplayIdResponse.fromAccountDisplayId) && Intrinsics.e(this.fromAccountProfileUrl, payAccountSwitchingDisplayIdResponse.fromAccountProfileUrl) && Intrinsics.e(this.toAccountDisplayId, payAccountSwitchingDisplayIdResponse.toAccountDisplayId) && Intrinsics.e(this.toAccountProfileUrl, payAccountSwitchingDisplayIdResponse.toAccountProfileUrl) && this.isKakaoForceDeactivated == payAccountSwitchingDisplayIdResponse.isKakaoForceDeactivated;
    }

    public int hashCode() {
        int iHashCode = this.fromAccountDisplayId.hashCode() * 31;
        String str = this.fromAccountProfileUrl;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.toAccountDisplayId.hashCode()) * 31;
        String str2 = this.toAccountProfileUrl;
        return ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + Boolean.hashCode(this.isKakaoForceDeactivated);
    }

    public String toString() {
        return "PayAccountSwitchingDisplayIdResponse(fromAccountDisplayId=" + this.fromAccountDisplayId + ", fromAccountProfileUrl=" + this.fromAccountProfileUrl + ", toAccountDisplayId=" + this.toAccountDisplayId + ", toAccountProfileUrl=" + this.toAccountProfileUrl + ", isKakaoForceDeactivated=" + this.isKakaoForceDeactivated + ")";
    }
}
