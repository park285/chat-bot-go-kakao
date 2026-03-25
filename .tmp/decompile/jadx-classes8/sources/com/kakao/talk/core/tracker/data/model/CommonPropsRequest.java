package com.kakao.talk.core.tracker.data.model;

import My0.o;
import Py0.c;
import Py0.d;
import Qy0.E0;
import Qy0.J0;
import Qy0.N;
import Qy0.T0;
import Qy0.X;
import Qy0.Y0;
import com.kakao.talk.core.loco.model.proto.LocoGetConf;
import iq.EnumC2825b;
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

/* JADX INFO: compiled from: CommonPropsRequest.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b-\b\u0081\b\u0018\u0000 P2\u00020\u0001:\u0002\u001dPBo\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u000f\u001a\u00020\u0002\u0012\u0006\u0010\u0010\u001a\u00020\u0002¢\u0006\u0004\b\u0011\u0010\u0012B\u009b\u0001\b\u0010\u0012\u0006\u0010\u0013\u001a\u00020\r\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0011\u0010\u0016J'\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001aH\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010%\u001a\u00020$2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b%\u0010&R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001d\u0010'\u0012\u0004\b)\u0010*\u001a\u0004\b(\u0010 R \u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b+\u0010'\u0012\u0004\b-\u0010*\u001a\u0004\b,\u0010 R \u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b.\u0010'\u0012\u0004\b0\u0010*\u001a\u0004\b/\u0010 R \u0010\u0006\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b1\u0010'\u0012\u0004\b3\u0010*\u001a\u0004\b2\u0010 R \u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b4\u0010'\u0012\u0004\b6\u0010*\u001a\u0004\b5\u0010 R \u0010\b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b7\u0010'\u0012\u0004\b9\u0010*\u001a\u0004\b8\u0010 R \u0010\t\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b:\u0010'\u0012\u0004\b<\u0010*\u001a\u0004\b;\u0010 R \u0010\n\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b=\u0010'\u0012\u0004\b?\u0010*\u001a\u0004\b>\u0010 R \u0010\u000b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b@\u0010'\u0012\u0004\bB\u0010*\u001a\u0004\bA\u0010 R \u0010\f\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bC\u0010'\u0012\u0004\bE\u0010*\u001a\u0004\bD\u0010 R \u0010\u000e\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bF\u0010G\u0012\u0004\bI\u0010*\u001a\u0004\bH\u0010\"R \u0010\u000f\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bJ\u0010'\u0012\u0004\bL\u0010*\u001a\u0004\bK\u0010 R \u0010\u0010\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bM\u0010'\u0012\u0004\bO\u0010*\u001a\u0004\bN\u0010 ¨\u0006Q"}, d2 = {"Lcom/kakao/talk/core/tracker/data/model/CommonPropsRequest;", "", "", "os", "osVer", "apiVer", "appVer", "lang", "device", "mccmnc", "resolution", "country", "phase", "", "deviceType", "market", "networkState", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "seen0", "LQy0/T0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "a", "(Lcom/kakao/talk/core/tracker/data/model/CommonPropsRequest;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getOs", "getOs$annotations", "()V", "b", "getOsVer", "getOsVer$annotations", "c", "getApiVer", "getApiVer$annotations", "d", "getAppVer", "getAppVer$annotations", "e", "getLang", "getLang$annotations", "f", "getDevice", "getDevice$annotations", "g", "getMccmnc", "getMccmnc$annotations", "h", "getResolution", "getResolution$annotations", "i", "getCountry", "getCountry$annotations", "j", "getPhase", "getPhase$annotations", "k", "I", "getDeviceType", "getDeviceType$annotations", "l", "getMarket", "getMarket$annotations", "m", "getNetworkState", "getNetworkState$annotations", "Companion", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CommonPropsRequest {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final String os;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final String osVer;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final String apiVer;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final String appVer;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final String lang;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    public final String device;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    public final String mccmnc;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    public final String resolution;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    public final String country;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    public final String phase;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
    public final int deviceType;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
    public final String market;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
    public final String networkState;

    /* JADX INFO: compiled from: CommonPropsRequest.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/core/tracker/data/model/CommonPropsRequest$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/core/tracker/data/model/CommonPropsRequest;", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<CommonPropsRequest> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: CommonPropsRequest.kt */
    @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakao/talk/core/tracker/data/model/CommonPropsRequest.$serializer", "LQy0/N;", "Lcom/kakao/talk/core/tracker/data/model/CommonPropsRequest;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/core/tracker/data/model/CommonPropsRequest;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/core/tracker/data/model/CommonPropsRequest;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Deprecated
    public /* synthetic */ class a implements N<CommonPropsRequest> {
        public static final a a;
        public static final int b;
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            a = aVar;
            b = 8;
            J0 j0 = new J0("com.kakao.talk.core.tracker.data.model.CommonPropsRequest", aVar, 13);
            j0.p("os", false);
            j0.p("osVer", false);
            j0.p("apiVer", false);
            j0.p("appVer", false);
            j0.p("lang", false);
            j0.p("device", false);
            j0.p("mccmnc", false);
            j0.p("resolution", false);
            j0.p("country", false);
            j0.p("phase", false);
            j0.p("deviceType", false);
            j0.p("market", false);
            j0.p("networkState", false);
            descriptor = j0;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final CommonPropsRequest deserialize(Decoder decoder) throws UnknownFieldException {
            String strH;
            String strH2;
            String str;
            int i;
            String str2;
            String str3;
            String str4;
            String str5;
            String str6;
            String str7;
            String str8;
            String str9;
            String str10;
            Intrinsics.j(decoder, "decoder");
            SerialDescriptor serialDescriptor = descriptor;
            c cVarB = decoder.b(serialDescriptor);
            int i2 = 0;
            if (cVarB.i()) {
                strH = cVarB.h(serialDescriptor, 0);
                String strH3 = cVarB.h(serialDescriptor, 1);
                String strH4 = cVarB.h(serialDescriptor, 2);
                String strH5 = cVarB.h(serialDescriptor, 3);
                String strH6 = cVarB.h(serialDescriptor, 4);
                String strH7 = cVarB.h(serialDescriptor, 5);
                String strH8 = cVarB.h(serialDescriptor, 6);
                String strH9 = cVarB.h(serialDescriptor, 7);
                String strH10 = cVarB.h(serialDescriptor, 8);
                String strH11 = cVarB.h(serialDescriptor, 9);
                int iE = cVarB.e(serialDescriptor, 10);
                String strH12 = cVarB.h(serialDescriptor, 11);
                i2 = 8191;
                strH2 = cVarB.h(serialDescriptor, 12);
                str = strH12;
                i = iE;
                str2 = strH11;
                str3 = strH9;
                str4 = strH8;
                str5 = strH7;
                str6 = strH5;
                str7 = strH10;
                str8 = strH6;
                str9 = strH4;
                str10 = strH3;
            } else {
                strH = null;
                String strH13 = null;
                String strH14 = null;
                String strH15 = null;
                String strH16 = null;
                String strH17 = null;
                String strH18 = null;
                String strH19 = null;
                String strH20 = null;
                String strH21 = null;
                String strH22 = null;
                String strH23 = null;
                boolean z = true;
                int iE2 = 0;
                while (z) {
                    int iU = cVarB.u(serialDescriptor);
                    switch (iU) {
                        case -1:
                            z = false;
                            break;
                        case 0:
                            i2 |= 1;
                            strH = cVarB.h(serialDescriptor, 0);
                            continue;
                        case 1:
                            strH23 = cVarB.h(serialDescriptor, 1);
                            i2 |= 2;
                            continue;
                        case 2:
                            strH22 = cVarB.h(serialDescriptor, 2);
                            i2 |= 4;
                            break;
                        case 3:
                            strH19 = cVarB.h(serialDescriptor, 3);
                            i2 |= 8;
                            break;
                        case 4:
                            strH21 = cVarB.h(serialDescriptor, 4);
                            i2 |= 16;
                            break;
                        case 5:
                            strH18 = cVarB.h(serialDescriptor, 5);
                            i2 |= 32;
                            break;
                        case 6:
                            strH17 = cVarB.h(serialDescriptor, 6);
                            i2 |= 64;
                            break;
                        case 7:
                            strH16 = cVarB.h(serialDescriptor, 7);
                            i2 |= EnumC2825b.GCM_TAG_BITS_LENGTH;
                            break;
                        case 8:
                            strH20 = cVarB.h(serialDescriptor, 8);
                            i2 |= 256;
                            break;
                        case 9:
                            strH15 = cVarB.h(serialDescriptor, 9);
                            i2 |= 512;
                            break;
                        case 10:
                            iE2 = cVarB.e(serialDescriptor, 10);
                            i2 |= 1024;
                            break;
                        case LocoGetConf.TrailerInfo.VIDEO_UP_MAX_SIZE_FIELD_NUMBER /* 11 */:
                            strH14 = cVarB.h(serialDescriptor, 11);
                            i2 |= 2048;
                            break;
                        case LocoGetConf.TrailerInfo.VIDEO_TRANSCODING_BITRATE_FIELD_NUMBER /* 12 */:
                            strH13 = cVarB.h(serialDescriptor, 12);
                            i2 |= 4096;
                            break;
                        default:
                            throw new UnknownFieldException(iU);
                    }
                }
                strH2 = strH13;
                str = strH14;
                i = iE2;
                str2 = strH15;
                str3 = strH16;
                str4 = strH17;
                str5 = strH18;
                str6 = strH19;
                str7 = strH20;
                str8 = strH21;
                str9 = strH22;
                str10 = strH23;
            }
            String str11 = strH;
            int i3 = i2;
            cVarB.c(serialDescriptor);
            return new CommonPropsRequest(i3, str11, str10, str9, str6, str8, str5, str4, str3, str7, str2, i, str, strH2, null);
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final void serialize(Encoder encoder, CommonPropsRequest value) {
            Intrinsics.j(encoder, "encoder");
            Intrinsics.j(value, "value");
            SerialDescriptor serialDescriptor = descriptor;
            d dVarB = encoder.b(serialDescriptor);
            CommonPropsRequest.a(value, dVarB, serialDescriptor);
            dVarB.c(serialDescriptor);
        }

        public final KSerializer<?>[] childSerializers() {
            Y0 y0 = Y0.a;
            return new KSerializer[]{y0, y0, y0, y0, y0, y0, y0, y0, y0, y0, X.a, y0, y0};
        }

        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }
    }

    public /* synthetic */ CommonPropsRequest(int i, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, int i2, String str11, String str12, T0 t0) {
        if (8191 != (i & 8191)) {
            E0.b(i, 8191, a.a.getDescriptor());
        }
        this.os = str;
        this.osVer = str2;
        this.apiVer = str3;
        this.appVer = str4;
        this.lang = str5;
        this.device = str6;
        this.mccmnc = str7;
        this.resolution = str8;
        this.country = str9;
        this.phase = str10;
        this.deviceType = i2;
        this.market = str11;
        this.networkState = str12;
    }

    @JvmStatic
    public static final /* synthetic */ void a(CommonPropsRequest self, d output, SerialDescriptor serialDesc) {
        output.n(serialDesc, 0, self.os);
        output.n(serialDesc, 1, self.osVer);
        output.n(serialDesc, 2, self.apiVer);
        output.n(serialDesc, 3, self.appVer);
        output.n(serialDesc, 4, self.lang);
        output.n(serialDesc, 5, self.device);
        output.n(serialDesc, 6, self.mccmnc);
        output.n(serialDesc, 7, self.resolution);
        output.n(serialDesc, 8, self.country);
        output.n(serialDesc, 9, self.phase);
        output.l(serialDesc, 10, self.deviceType);
        output.n(serialDesc, 11, self.market);
        output.n(serialDesc, 12, self.networkState);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CommonPropsRequest)) {
            return false;
        }
        CommonPropsRequest commonPropsRequest = (CommonPropsRequest) other;
        return Intrinsics.e(this.os, commonPropsRequest.os) && Intrinsics.e(this.osVer, commonPropsRequest.osVer) && Intrinsics.e(this.apiVer, commonPropsRequest.apiVer) && Intrinsics.e(this.appVer, commonPropsRequest.appVer) && Intrinsics.e(this.lang, commonPropsRequest.lang) && Intrinsics.e(this.device, commonPropsRequest.device) && Intrinsics.e(this.mccmnc, commonPropsRequest.mccmnc) && Intrinsics.e(this.resolution, commonPropsRequest.resolution) && Intrinsics.e(this.country, commonPropsRequest.country) && Intrinsics.e(this.phase, commonPropsRequest.phase) && this.deviceType == commonPropsRequest.deviceType && Intrinsics.e(this.market, commonPropsRequest.market) && Intrinsics.e(this.networkState, commonPropsRequest.networkState);
    }

    public int hashCode() {
        return (((((((((((((((((((((((this.os.hashCode() * 31) + this.osVer.hashCode()) * 31) + this.apiVer.hashCode()) * 31) + this.appVer.hashCode()) * 31) + this.lang.hashCode()) * 31) + this.device.hashCode()) * 31) + this.mccmnc.hashCode()) * 31) + this.resolution.hashCode()) * 31) + this.country.hashCode()) * 31) + this.phase.hashCode()) * 31) + Integer.hashCode(this.deviceType)) * 31) + this.market.hashCode()) * 31) + this.networkState.hashCode();
    }

    public String toString() {
        return "CommonPropsRequest(os=" + this.os + ", osVer=" + this.osVer + ", apiVer=" + this.apiVer + ", appVer=" + this.appVer + ", lang=" + this.lang + ", device=" + this.device + ", mccmnc=" + this.mccmnc + ", resolution=" + this.resolution + ", country=" + this.country + ", phase=" + this.phase + ", deviceType=" + this.deviceType + ", market=" + this.market + ", networkState=" + this.networkState + ")";
    }

    public CommonPropsRequest(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, int i, String str11, String str12) {
        Intrinsics.j(str, "os");
        Intrinsics.j(str2, "osVer");
        Intrinsics.j(str3, "apiVer");
        Intrinsics.j(str4, "appVer");
        Intrinsics.j(str5, "lang");
        Intrinsics.j(str6, "device");
        Intrinsics.j(str7, "mccmnc");
        Intrinsics.j(str8, "resolution");
        Intrinsics.j(str9, "country");
        Intrinsics.j(str10, "phase");
        Intrinsics.j(str11, "market");
        Intrinsics.j(str12, "networkState");
        this.os = str;
        this.osVer = str2;
        this.apiVer = str3;
        this.appVer = str4;
        this.lang = str5;
        this.device = str6;
        this.mccmnc = str7;
        this.resolution = str8;
        this.country = str9;
        this.phase = str10;
        this.deviceType = i;
        this.market = str11;
        this.networkState = str12;
    }
}
