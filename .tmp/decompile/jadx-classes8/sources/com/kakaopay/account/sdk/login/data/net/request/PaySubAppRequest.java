package com.kakaopay.account.sdk.login.data.net.request;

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

/* JADX INFO: compiled from: PaySubAppRequest.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0087\b\u0018\u0000 .2\u00020\u0001:\u0002\u0014.BM\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ'\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0014\u0010\u001e\u0012\u0004\b \u0010!\u001a\u0004\b\u001f\u0010\u0017R \u0010\u0006\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\"\u0010\u001e\u0012\u0004\b$\u0010!\u001a\u0004\b#\u0010\u0017R \u0010\u0007\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b%\u0010\u001e\u0012\u0004\b'\u0010!\u001a\u0004\b&\u0010\u0017R \u0010\b\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b(\u0010\u001e\u0012\u0004\b*\u0010!\u001a\u0004\b)\u0010\u0017R\"\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b+\u0010\u001e\u0012\u0004\b-\u0010!\u001a\u0004\b,\u0010\u0017¨\u0006/"}, d2 = {"Lcom/kakaopay/account/sdk/login/data/net/request/PaySubAppRequest;", "", "", "seen0", "", "loginType", "token", "mainDeviceAppUuid", "mainDeviceUuid", "deviceName", "LQy0/T0;", "serializationConstructorMarker", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "a", "(Lcom/kakaopay/account/sdk/login/data/net/request/PaySubAppRequest;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getLoginType", "getLoginType$annotations", "()V", "b", "getToken", "getToken$annotations", "c", "getMainDeviceAppUuid", "getMainDeviceAppUuid$annotations", "d", "getMainDeviceUuid", "getMainDeviceUuid$annotations", "e", "getDeviceName", "getDeviceName$annotations", "Companion", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PaySubAppRequest {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final String loginType;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final String token;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final String mainDeviceAppUuid;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final String mainDeviceUuid;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final String deviceName;

    /* JADX INFO: compiled from: PaySubAppRequest.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakaopay/account/sdk/login/data/net/request/PaySubAppRequest$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakaopay/account/sdk/login/data/net/request/PaySubAppRequest;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<PaySubAppRequest> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: PaySubAppRequest.kt */
    @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakaopay/account/sdk/login/data/net/request/PaySubAppRequest.$serializer", "LQy0/N;", "Lcom/kakaopay/account/sdk/login/data/net/request/PaySubAppRequest;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakaopay/account/sdk/login/data/net/request/PaySubAppRequest;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakaopay/account/sdk/login/data/net/request/PaySubAppRequest;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Deprecated
    public /* synthetic */ class a implements N<PaySubAppRequest> {
        public static final a a;
        public static final int b;
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            a = aVar;
            b = 8;
            J0 j0 = new J0("com.kakaopay.account.sdk.login.data.net.request.PaySubAppRequest", aVar, 5);
            j0.p("login_type", false);
            j0.p("token", false);
            j0.p("main_device_app_uuid", false);
            j0.p("main_device_uuid", false);
            j0.p("device_name", true);
            descriptor = j0;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final PaySubAppRequest deserialize(Decoder decoder) throws UnknownFieldException {
            int i;
            String str;
            String str2;
            String str3;
            String strH;
            String str4;
            Intrinsics.j(decoder, "decoder");
            SerialDescriptor serialDescriptor = descriptor;
            c cVarB = decoder.b(serialDescriptor);
            String strH2 = null;
            if (cVarB.i()) {
                String strH3 = cVarB.h(serialDescriptor, 0);
                String strH4 = cVarB.h(serialDescriptor, 1);
                String strH5 = cVarB.h(serialDescriptor, 2);
                str = strH3;
                strH = cVarB.h(serialDescriptor, 3);
                str4 = (String) cVarB.y(serialDescriptor, 4, Y0.a, (Object) null);
                str3 = strH5;
                str2 = strH4;
                i = 31;
            } else {
                boolean z = true;
                int i2 = 0;
                String strH6 = null;
                String strH7 = null;
                String strH8 = null;
                String str5 = null;
                while (z) {
                    int iU = cVarB.u(serialDescriptor);
                    if (iU == -1) {
                        z = false;
                    } else if (iU == 0) {
                        strH2 = cVarB.h(serialDescriptor, 0);
                        i2 |= 1;
                    } else if (iU == 1) {
                        strH6 = cVarB.h(serialDescriptor, 1);
                        i2 |= 2;
                    } else if (iU == 2) {
                        strH7 = cVarB.h(serialDescriptor, 2);
                        i2 |= 4;
                    } else if (iU == 3) {
                        strH8 = cVarB.h(serialDescriptor, 3);
                        i2 |= 8;
                    } else {
                        if (iU != 4) {
                            throw new UnknownFieldException(iU);
                        }
                        str5 = (String) cVarB.y(serialDescriptor, 4, Y0.a, str5);
                        i2 |= 16;
                    }
                }
                i = i2;
                str = strH2;
                str2 = strH6;
                str3 = strH7;
                strH = strH8;
                str4 = str5;
            }
            cVarB.c(serialDescriptor);
            return new PaySubAppRequest(i, str, str2, str3, strH, str4, null);
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final void serialize(Encoder encoder, PaySubAppRequest value) {
            Intrinsics.j(encoder, "encoder");
            Intrinsics.j(value, "value");
            SerialDescriptor serialDescriptor = descriptor;
            d dVarB = encoder.b(serialDescriptor);
            PaySubAppRequest.a(value, dVarB, serialDescriptor);
            dVarB.c(serialDescriptor);
        }

        public final KSerializer<?>[] childSerializers() {
            KSerializer<?> kSerializer = Y0.a;
            return new KSerializer[]{kSerializer, kSerializer, kSerializer, kSerializer, Ny0.a.u(kSerializer)};
        }

        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }
    }

    public /* synthetic */ PaySubAppRequest(int i, String str, String str2, String str3, String str4, String str5, T0 t0) {
        if (15 != (i & 15)) {
            E0.b(i, 15, a.a.getDescriptor());
        }
        this.loginType = str;
        this.token = str2;
        this.mainDeviceAppUuid = str3;
        this.mainDeviceUuid = str4;
        if ((i & 16) == 0) {
            this.deviceName = null;
        } else {
            this.deviceName = str5;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void a(PaySubAppRequest self, d output, SerialDescriptor serialDesc) {
        output.n(serialDesc, 0, self.loginType);
        output.n(serialDesc, 1, self.token);
        output.n(serialDesc, 2, self.mainDeviceAppUuid);
        output.n(serialDesc, 3, self.mainDeviceUuid);
        if (!output.o(serialDesc, 4) && self.deviceName == null) {
            return;
        }
        output.z(serialDesc, 4, Y0.a, self.deviceName);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaySubAppRequest)) {
            return false;
        }
        PaySubAppRequest paySubAppRequest = (PaySubAppRequest) other;
        return Intrinsics.e(this.loginType, paySubAppRequest.loginType) && Intrinsics.e(this.token, paySubAppRequest.token) && Intrinsics.e(this.mainDeviceAppUuid, paySubAppRequest.mainDeviceAppUuid) && Intrinsics.e(this.mainDeviceUuid, paySubAppRequest.mainDeviceUuid) && Intrinsics.e(this.deviceName, paySubAppRequest.deviceName);
    }

    public int hashCode() {
        int iHashCode = ((((((this.loginType.hashCode() * 31) + this.token.hashCode()) * 31) + this.mainDeviceAppUuid.hashCode()) * 31) + this.mainDeviceUuid.hashCode()) * 31;
        String str = this.deviceName;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "PaySubAppRequest(loginType=" + this.loginType + ", token=" + this.token + ", mainDeviceAppUuid=" + this.mainDeviceAppUuid + ", mainDeviceUuid=" + this.mainDeviceUuid + ", deviceName=" + this.deviceName + ")";
    }
}
