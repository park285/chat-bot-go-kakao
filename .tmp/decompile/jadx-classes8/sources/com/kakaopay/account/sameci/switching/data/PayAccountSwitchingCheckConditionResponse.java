package com.kakaopay.account.sameci.switching.data;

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

/* JADX INFO: compiled from: PayAccountSwitchingResponse.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0014\b\u0081\b\u0018\u0000 '2\u00020\u0001:\u0003(\u001d'B3\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001b\u001a\u00020\u00042\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u0012\u0004\b!\u0010\"\u001a\u0004\b\u001f\u0010 R&\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001f\u0010#\u0012\u0004\b&\u0010\"\u001a\u0004\b$\u0010%¨\u0006)"}, d2 = {"Lcom/kakaopay/account/sameci/switching/data/PayAccountSwitchingCheckConditionResponse;", "", "", "seen0", "", "enableQuickSwitch", "", "Lcom/kakaopay/account/sameci/switching/data/PayAccountSwitchingCheckConditionResponse$NotAvailableService;", "notAvailableList", "LQy0/T0;", "serializationConstructorMarker", "<init>", "(IZLjava/util/List;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "d", "(Lcom/kakaopay/account/sameci/switching/data/PayAccountSwitchingCheckConditionResponse;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "b", "()Z", "getEnableQuickSwitch$annotations", "()V", "Ljava/util/List;", "c", "()Ljava/util/List;", "getNotAvailableList$annotations", "Companion", "NotAvailableService", "sameci_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PayAccountSwitchingCheckConditionResponse {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int c = 8;

    @JvmField
    public static final KSerializer<Object>[] d = {null, new f<>(NotAvailableService.a.a)};

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final boolean enableQuickSwitch;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final List<NotAvailableService> notAvailableList;

    /* JADX INFO: compiled from: PayAccountSwitchingResponse.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakaopay/account/sameci/switching/data/PayAccountSwitchingCheckConditionResponse$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakaopay/account/sameci/switching/data/PayAccountSwitchingCheckConditionResponse;", "sameci_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<PayAccountSwitchingCheckConditionResponse> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: PayAccountSwitchingResponse.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0081\b\u0018\u0000 -2\u00020\u0001:\u0002\u001f-BW\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001f\u0010 \u0012\u0004\b\"\u0010#\u001a\u0004\b!\u0010\u0018R \u0010\u0006\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b$\u0010 \u0012\u0004\b&\u0010#\u001a\u0004\b%\u0010\u0018R \u0010\u0007\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b'\u0010 \u0012\u0004\b(\u0010#\u001a\u0004\b'\u0010\u0018R\"\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b!\u0010 \u0012\u0004\b*\u0010#\u001a\u0004\b)\u0010\u0018R\"\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b%\u0010 \u0012\u0004\b+\u0010#\u001a\u0004\b$\u0010\u0018R\"\u0010\n\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b)\u0010 \u0012\u0004\b,\u0010#\u001a\u0004\b\u001f\u0010\u0018¨\u0006."}, d2 = {"Lcom/kakaopay/account/sameci/switching/data/PayAccountSwitchingCheckConditionResponse$NotAvailableService;", "", "", "seen0", "", "serviceCode", "serviceName", "reason", "solution", "linkUrl", "linkText", "LQy0/T0;", "serializationConstructorMarker", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "g", "(Lcom/kakaopay/account/sameci/switching/data/PayAccountSwitchingCheckConditionResponse$NotAvailableService;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "d", "getServiceCode$annotations", "()V", "b", "e", "getServiceName$annotations", "c", "getReason$annotations", "f", "getSolution$annotations", "getLinkUrl$annotations", "getLinkText$annotations", "Companion", "sameci_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @o
    public static final /* data */ class NotAvailableService {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final String serviceCode;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final String serviceName;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final String reason;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final String solution;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public final String linkUrl;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
        public final String linkText;

        /* JADX INFO: compiled from: PayAccountSwitchingResponse.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakaopay/account/sameci/switching/data/PayAccountSwitchingCheckConditionResponse$NotAvailableService$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakaopay/account/sameci/switching/data/PayAccountSwitchingCheckConditionResponse$NotAvailableService;", "sameci_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            public Companion() {
            }

            public final KSerializer<NotAvailableService> serializer() {
                return a.a;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        /* JADX INFO: compiled from: PayAccountSwitchingResponse.kt */
        @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakaopay/account/sameci/switching/data/PayAccountSwitchingCheckConditionResponse.NotAvailableService.$serializer", "LQy0/N;", "Lcom/kakaopay/account/sameci/switching/data/PayAccountSwitchingCheckConditionResponse$NotAvailableService;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakaopay/account/sameci/switching/data/PayAccountSwitchingCheckConditionResponse$NotAvailableService;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakaopay/account/sameci/switching/data/PayAccountSwitchingCheckConditionResponse$NotAvailableService;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "sameci_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @Deprecated
        public /* synthetic */ class a implements N<NotAvailableService> {
            public static final a a;
            public static final int b;
            private static final SerialDescriptor descriptor;

            static {
                a aVar = new a();
                a = aVar;
                J0 j0 = new J0("com.kakaopay.account.sameci.switching.data.PayAccountSwitchingCheckConditionResponse.NotAvailableService", aVar, 6);
                j0.p("service_code", false);
                j0.p("service_name", false);
                j0.p("reason", false);
                j0.p("solution", false);
                j0.p("link_url", false);
                j0.p("link_text", false);
                descriptor = j0;
                b = 8;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final NotAvailableService deserialize(Decoder decoder) throws UnknownFieldException {
                int i;
                String str;
                String str2;
                String str3;
                String str4;
                String str5;
                String str6;
                Intrinsics.j(decoder, "decoder");
                SerialDescriptor serialDescriptor = descriptor;
                c cVarB = decoder.b(serialDescriptor);
                String strH = null;
                if (cVarB.i()) {
                    String strH2 = cVarB.h(serialDescriptor, 0);
                    String strH3 = cVarB.h(serialDescriptor, 1);
                    String strH4 = cVarB.h(serialDescriptor, 2);
                    Y0 y0 = Y0.a;
                    String str7 = (String) cVarB.y(serialDescriptor, 3, y0, (Object) null);
                    String str8 = (String) cVarB.y(serialDescriptor, 4, y0, (Object) null);
                    str = strH2;
                    str6 = (String) cVarB.y(serialDescriptor, 5, y0, (Object) null);
                    str4 = str7;
                    str5 = str8;
                    str3 = strH4;
                    str2 = strH3;
                    i = 63;
                } else {
                    boolean z = true;
                    int i2 = 0;
                    String strH5 = null;
                    String strH6 = null;
                    String str9 = null;
                    String str10 = null;
                    String str11 = null;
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
                                strH6 = cVarB.h(serialDescriptor, 2);
                                i2 |= 4;
                                break;
                            case 3:
                                str9 = (String) cVarB.y(serialDescriptor, 3, Y0.a, str9);
                                i2 |= 8;
                                break;
                            case 4:
                                str10 = (String) cVarB.y(serialDescriptor, 4, Y0.a, str10);
                                i2 |= 16;
                                break;
                            case 5:
                                str11 = (String) cVarB.y(serialDescriptor, 5, Y0.a, str11);
                                i2 |= 32;
                                break;
                            default:
                                throw new UnknownFieldException(iU);
                        }
                    }
                    i = i2;
                    str = strH;
                    str2 = strH5;
                    str3 = strH6;
                    str4 = str9;
                    str5 = str10;
                    str6 = str11;
                }
                cVarB.c(serialDescriptor);
                return new NotAvailableService(i, str, str2, str3, str4, str5, str6, null);
            }

            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final void serialize(Encoder encoder, NotAvailableService value) {
                Intrinsics.j(encoder, "encoder");
                Intrinsics.j(value, "value");
                SerialDescriptor serialDescriptor = descriptor;
                d dVarB = encoder.b(serialDescriptor);
                NotAvailableService.g(value, dVarB, serialDescriptor);
                dVarB.c(serialDescriptor);
            }

            public final KSerializer<?>[] childSerializers() {
                KSerializer<?> kSerializer = Y0.a;
                return new KSerializer[]{kSerializer, kSerializer, kSerializer, Ny0.a.u(kSerializer), Ny0.a.u(kSerializer), Ny0.a.u(kSerializer)};
            }

            public final SerialDescriptor getDescriptor() {
                return descriptor;
            }
        }

        public /* synthetic */ NotAvailableService(int i, String str, String str2, String str3, String str4, String str5, String str6, T0 t0) {
            if (63 != (i & 63)) {
                E0.b(i, 63, a.a.getDescriptor());
            }
            this.serviceCode = str;
            this.serviceName = str2;
            this.reason = str3;
            this.solution = str4;
            this.linkUrl = str5;
            this.linkText = str6;
        }

        @JvmStatic
        public static final /* synthetic */ void g(NotAvailableService self, d output, SerialDescriptor serialDesc) {
            output.n(serialDesc, 0, self.serviceCode);
            output.n(serialDesc, 1, self.serviceName);
            output.n(serialDesc, 2, self.reason);
            Y0 y0 = Y0.a;
            output.z(serialDesc, 3, y0, self.solution);
            output.z(serialDesc, 4, y0, self.linkUrl);
            output.z(serialDesc, 5, y0, self.linkText);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getLinkText() {
            return this.linkText;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getLinkUrl() {
            return this.linkUrl;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getReason() {
            return this.reason;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getServiceCode() {
            return this.serviceCode;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final String getServiceName() {
            return this.serviceName;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NotAvailableService)) {
                return false;
            }
            NotAvailableService notAvailableService = (NotAvailableService) other;
            return Intrinsics.e(this.serviceCode, notAvailableService.serviceCode) && Intrinsics.e(this.serviceName, notAvailableService.serviceName) && Intrinsics.e(this.reason, notAvailableService.reason) && Intrinsics.e(this.solution, notAvailableService.solution) && Intrinsics.e(this.linkUrl, notAvailableService.linkUrl) && Intrinsics.e(this.linkText, notAvailableService.linkText);
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final String getSolution() {
            return this.solution;
        }

        public int hashCode() {
            int iHashCode = ((((this.serviceCode.hashCode() * 31) + this.serviceName.hashCode()) * 31) + this.reason.hashCode()) * 31;
            String str = this.solution;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.linkUrl;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.linkText;
            return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
        }

        public String toString() {
            return "NotAvailableService(serviceCode=" + this.serviceCode + ", serviceName=" + this.serviceName + ", reason=" + this.reason + ", solution=" + this.solution + ", linkUrl=" + this.linkUrl + ", linkText=" + this.linkText + ")";
        }
    }

    /* JADX INFO: compiled from: PayAccountSwitchingResponse.kt */
    @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakaopay/account/sameci/switching/data/PayAccountSwitchingCheckConditionResponse.$serializer", "LQy0/N;", "Lcom/kakaopay/account/sameci/switching/data/PayAccountSwitchingCheckConditionResponse;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakaopay/account/sameci/switching/data/PayAccountSwitchingCheckConditionResponse;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakaopay/account/sameci/switching/data/PayAccountSwitchingCheckConditionResponse;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "sameci_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Deprecated
    public /* synthetic */ class a implements N<PayAccountSwitchingCheckConditionResponse> {
        public static final a a;
        public static final int b;
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            a = aVar;
            J0 j0 = new J0("com.kakaopay.account.sameci.switching.data.PayAccountSwitchingCheckConditionResponse", aVar, 2);
            j0.p("is_quick_switch_on", false);
            j0.p("not_available_services", false);
            descriptor = j0;
            b = 8;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final PayAccountSwitchingCheckConditionResponse deserialize(Decoder decoder) throws UnknownFieldException {
            List list;
            boolean zC;
            int i;
            Intrinsics.j(decoder, "decoder");
            SerialDescriptor serialDescriptor = descriptor;
            c cVarB = decoder.b(serialDescriptor);
            My0.c[] cVarArr = PayAccountSwitchingCheckConditionResponse.d;
            T0 t0 = null;
            if (cVarB.i()) {
                zC = cVarB.C(serialDescriptor, 0);
                list = (List) cVarB.s(serialDescriptor, 1, cVarArr[1], (Object) null);
                i = 3;
            } else {
                boolean z = true;
                boolean zC2 = false;
                int i2 = 0;
                List list2 = null;
                while (z) {
                    int iU = cVarB.u(serialDescriptor);
                    if (iU == -1) {
                        z = false;
                    } else if (iU == 0) {
                        zC2 = cVarB.C(serialDescriptor, 0);
                        i2 |= 1;
                    } else {
                        if (iU != 1) {
                            throw new UnknownFieldException(iU);
                        }
                        list2 = (List) cVarB.s(serialDescriptor, 1, cVarArr[1], list2);
                        i2 |= 2;
                    }
                }
                list = list2;
                zC = zC2;
                i = i2;
            }
            cVarB.c(serialDescriptor);
            return new PayAccountSwitchingCheckConditionResponse(i, zC, list, t0);
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final void serialize(Encoder encoder, PayAccountSwitchingCheckConditionResponse value) {
            Intrinsics.j(encoder, "encoder");
            Intrinsics.j(value, "value");
            SerialDescriptor serialDescriptor = descriptor;
            d dVarB = encoder.b(serialDescriptor);
            PayAccountSwitchingCheckConditionResponse.d(value, dVarB, serialDescriptor);
            dVarB.c(serialDescriptor);
        }

        public final KSerializer<?>[] childSerializers() {
            return new KSerializer[]{i.a, PayAccountSwitchingCheckConditionResponse.d[1]};
        }

        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }
    }

    public /* synthetic */ PayAccountSwitchingCheckConditionResponse(int i, boolean z, List list, T0 t0) {
        if (3 != (i & 3)) {
            E0.b(i, 3, a.a.getDescriptor());
        }
        this.enableQuickSwitch = z;
        this.notAvailableList = list;
    }

    @JvmStatic
    public static final /* synthetic */ void d(PayAccountSwitchingCheckConditionResponse self, d output, SerialDescriptor serialDesc) {
        p[] pVarArr = d;
        output.m(serialDesc, 0, self.enableQuickSwitch);
        output.B(serialDesc, 1, pVarArr[1], self.notAvailableList);
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getEnableQuickSwitch() {
        return this.enableQuickSwitch;
    }

    public final List<NotAvailableService> c() {
        return this.notAvailableList;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PayAccountSwitchingCheckConditionResponse)) {
            return false;
        }
        PayAccountSwitchingCheckConditionResponse payAccountSwitchingCheckConditionResponse = (PayAccountSwitchingCheckConditionResponse) other;
        return this.enableQuickSwitch == payAccountSwitchingCheckConditionResponse.enableQuickSwitch && Intrinsics.e(this.notAvailableList, payAccountSwitchingCheckConditionResponse.notAvailableList);
    }

    public int hashCode() {
        return (Boolean.hashCode(this.enableQuickSwitch) * 31) + this.notAvailableList.hashCode();
    }

    public String toString() {
        return "PayAccountSwitchingCheckConditionResponse(enableQuickSwitch=" + this.enableQuickSwitch + ", notAvailableList=" + this.notAvailableList + ")";
    }
}
