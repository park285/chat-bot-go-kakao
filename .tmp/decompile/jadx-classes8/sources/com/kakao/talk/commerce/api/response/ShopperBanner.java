package com.kakao.talk.commerce.api.response;

import My0.o;
import Py0.c;
import Py0.d;
import Qy0.E0;
import Qy0.J0;
import Qy0.N;
import Qy0.T0;
import Qy0.Y0;
import Qy0.i;
import Qy0.i0;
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

/* JADX INFO: compiled from: ShopperConfigModel.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b)\b\u0087\b\u0018\u0000 C2\u00020\u0001:\u0002%CB\u007f\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0011\u001a\u00020\u0004\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010#\u001a\u00020\u000f2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b#\u0010$R \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b%\u0010&\u0012\u0004\b)\u0010*\u001a\u0004\b'\u0010(R \u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b+\u0010,\u0012\u0004\b.\u0010*\u001a\u0004\b-\u0010\u001fR \u0010\b\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b/\u0010&\u0012\u0004\b0\u0010*\u001a\u0004\b/\u0010(R \u0010\t\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b1\u0010&\u0012\u0004\b3\u0010*\u001a\u0004\b2\u0010(R \u0010\n\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b4\u0010,\u0012\u0004\b6\u0010*\u001a\u0004\b5\u0010\u001fR \u0010\u000b\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b5\u0010,\u0012\u0004\b7\u0010*\u001a\u0004\b%\u0010\u001fR\"\u0010\f\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b2\u0010,\u0012\u0004\b8\u0010*\u001a\u0004\b1\u0010\u001fR\"\u0010\r\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b9\u0010,\u0012\u0004\b:\u0010*\u001a\u0004\b9\u0010\u001fR(\u0010\u000e\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b-\u0010,\u0012\u0004\b=\u0010*\u001a\u0004\b4\u0010\u001f\"\u0004\b;\u0010<R \u0010\u0010\u001a\u00020\u000f8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b>\u0010?\u0012\u0004\bA\u0010*\u001a\u0004\b+\u0010@R \u0010\u0011\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001c\u0010&\u0012\u0004\bB\u0010*\u001a\u0004\b>\u0010(¨\u0006D"}, d2 = {"Lcom/kakao/talk/commerce/api/response/ShopperBanner;", "", "", "seen0", "", "id", "", "type", "from", "to", "scheme", "copyText", "icon", "trackingId", "position", "", "enableBannerClickAsTab", "uid", "LQy0/T0;", "serializationConstructorMarker", "<init>", "(IJLjava/lang/String;JJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZJLQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "k", "(Lcom/kakao/talk/commerce/api/response/ShopperBanner;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "J", "getId", "()J", "getId$annotations", "()V", "b", "Ljava/lang/String;", "i", "getType$annotations", "c", "getFrom$annotations", "d", "g", "getTo$annotations", "e", "f", "getScheme$annotations", "getCopyText$annotations", "getIcon$annotations", "h", "getTrackingId$annotations", "setPosition", "(Ljava/lang/String;)V", "getPosition$annotations", "j", "Z", "()Z", "getEnableBannerClickAsTab$annotations", "getUid$annotations", "Companion", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ShopperBanner {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int l = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final long id;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final String type;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final long from;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final long to;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final String scheme;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    public final String copyText;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    public final String icon;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    public final String trackingId;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    public String position;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    public final boolean enableBannerClickAsTab;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
    public final long uid;

    /* JADX INFO: compiled from: ShopperConfigModel.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/commerce/api/response/ShopperBanner$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/commerce/api/response/ShopperBanner;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<ShopperBanner> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: ShopperConfigModel.kt */
    @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakao/talk/commerce/api/response/ShopperBanner.$serializer", "LQy0/N;", "Lcom/kakao/talk/commerce/api/response/ShopperBanner;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/commerce/api/response/ShopperBanner;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/commerce/api/response/ShopperBanner;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Deprecated
    public /* synthetic */ class a implements N<ShopperBanner> {
        public static final a a;
        public static final int b;
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            a = aVar;
            b = 8;
            J0 j0 = new J0("com.kakao.talk.commerce.api.response.ShopperBanner", aVar, 11);
            j0.p("id", false);
            j0.p("type", true);
            j0.p("from", true);
            j0.p("to", true);
            j0.p("scheme", true);
            j0.p("copyText", true);
            j0.p("icon", true);
            j0.p("trackingId", true);
            j0.p("position", true);
            j0.p("enableBannerClickAsTab", true);
            j0.p("uid", false);
            descriptor = j0;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ShopperBanner deserialize(Decoder decoder) throws UnknownFieldException {
            int i;
            String str;
            String str2;
            boolean zC;
            long j;
            long jD;
            String str3;
            String str4;
            String str5;
            String str6;
            long j2;
            long j3;
            Intrinsics.j(decoder, "decoder");
            SerialDescriptor serialDescriptor = descriptor;
            c cVarB = decoder.b(serialDescriptor);
            int i2 = 10;
            if (cVarB.i()) {
                long jD2 = cVarB.d(serialDescriptor, 0);
                String strH = cVarB.h(serialDescriptor, 1);
                long jD3 = cVarB.d(serialDescriptor, 2);
                long jD4 = cVarB.d(serialDescriptor, 3);
                String strH2 = cVarB.h(serialDescriptor, 4);
                String strH3 = cVarB.h(serialDescriptor, 5);
                Y0 y0 = Y0.a;
                String str7 = (String) cVarB.y(serialDescriptor, 6, y0, (Object) null);
                String str8 = (String) cVarB.y(serialDescriptor, 7, y0, (Object) null);
                String strH4 = cVarB.h(serialDescriptor, 8);
                str3 = strH;
                i = 2047;
                zC = cVarB.C(serialDescriptor, 9);
                str = str8;
                str2 = str7;
                str5 = strH3;
                str4 = strH2;
                str6 = strH4;
                j = jD3;
                jD = cVarB.d(serialDescriptor, 10);
                j2 = jD2;
                j3 = jD4;
            } else {
                long jD5 = 0;
                boolean z = true;
                int i3 = 0;
                String str9 = null;
                String strH5 = null;
                String strH6 = null;
                String strH7 = null;
                String strH8 = null;
                long jD6 = 0;
                long jD7 = 0;
                long jD8 = 0;
                boolean zC2 = false;
                String str10 = null;
                while (z) {
                    int iU = cVarB.u(serialDescriptor);
                    switch (iU) {
                        case -1:
                            z = false;
                            i2 = 10;
                            break;
                        case 0:
                            jD7 = cVarB.d(serialDescriptor, 0);
                            i3 |= 1;
                            i2 = 10;
                            break;
                        case 1:
                            strH5 = cVarB.h(serialDescriptor, 1);
                            i3 |= 2;
                            i2 = 10;
                            break;
                        case 2:
                            jD5 = cVarB.d(serialDescriptor, 2);
                            i3 |= 4;
                            break;
                        case 3:
                            jD8 = cVarB.d(serialDescriptor, 3);
                            i3 |= 8;
                            break;
                        case 4:
                            strH6 = cVarB.h(serialDescriptor, 4);
                            i3 |= 16;
                            break;
                        case 5:
                            strH7 = cVarB.h(serialDescriptor, 5);
                            i3 |= 32;
                            break;
                        case 6:
                            str10 = (String) cVarB.y(serialDescriptor, 6, Y0.a, str10);
                            i3 |= 64;
                            break;
                        case 7:
                            str9 = (String) cVarB.y(serialDescriptor, 7, Y0.a, str9);
                            i3 |= EnumC2825b.GCM_TAG_BITS_LENGTH;
                            break;
                        case 8:
                            strH8 = cVarB.h(serialDescriptor, 8);
                            i3 |= 256;
                            break;
                        case 9:
                            zC2 = cVarB.C(serialDescriptor, 9);
                            i3 |= 512;
                            break;
                        case 10:
                            jD6 = cVarB.d(serialDescriptor, i2);
                            i3 |= 1024;
                            break;
                        default:
                            throw new UnknownFieldException(iU);
                    }
                }
                i = i3;
                str = str9;
                str2 = str10;
                zC = zC2;
                j = jD5;
                jD = jD6;
                str3 = strH5;
                str4 = strH6;
                str5 = strH7;
                str6 = strH8;
                j2 = jD7;
                j3 = jD8;
            }
            cVarB.c(serialDescriptor);
            return new ShopperBanner(i, j2, str3, j, j3, str4, str5, str2, str, str6, zC, jD, null);
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final void serialize(Encoder encoder, ShopperBanner value) {
            Intrinsics.j(encoder, "encoder");
            Intrinsics.j(value, "value");
            SerialDescriptor serialDescriptor = descriptor;
            d dVarB = encoder.b(serialDescriptor);
            ShopperBanner.k(value, dVarB, serialDescriptor);
            dVarB.c(serialDescriptor);
        }

        public final KSerializer<?>[] childSerializers() {
            KSerializer<?> kSerializer = Y0.a;
            KSerializer<?> kSerializerU = Ny0.a.u(kSerializer);
            KSerializer<?> kSerializerU2 = Ny0.a.u(kSerializer);
            i0 i0Var = i0.a;
            return new KSerializer[]{i0Var, kSerializer, i0Var, i0Var, kSerializer, kSerializer, kSerializerU, kSerializerU2, kSerializer, i.a, i0Var};
        }

        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }
    }

    public /* synthetic */ ShopperBanner(int i, long j, String str, long j2, long j3, String str2, String str3, String str4, String str5, String str6, boolean z, long j4, T0 t0) {
        if (1025 != (i & 1025)) {
            E0.b(i, 1025, a.a.getDescriptor());
        }
        this.id = j;
        if ((i & 2) == 0) {
            this.type = "LITE";
        } else {
            this.type = str;
        }
        if ((i & 4) == 0) {
            this.from = 0L;
        } else {
            this.from = j2;
        }
        if ((i & 8) == 0) {
            this.to = 0L;
        } else {
            this.to = j3;
        }
        if ((i & 16) == 0) {
            this.scheme = "";
        } else {
            this.scheme = str2;
        }
        if ((i & 32) == 0) {
            this.copyText = "";
        } else {
            this.copyText = str3;
        }
        if ((i & 64) == 0) {
            this.icon = null;
        } else {
            this.icon = str4;
        }
        if ((i & EnumC2825b.GCM_TAG_BITS_LENGTH) == 0) {
            this.trackingId = null;
        } else {
            this.trackingId = str5;
        }
        if ((i & 256) == 0) {
            this.position = "shopper";
        } else {
            this.position = str6;
        }
        this.enableBannerClickAsTab = (i & 512) == 0 ? true : z;
        this.uid = j4;
    }

    @JvmStatic
    public static final /* synthetic */ void k(ShopperBanner self, d output, SerialDescriptor serialDesc) {
        output.s(serialDesc, 0, self.id);
        if (output.o(serialDesc, 1) || !Intrinsics.e(self.type, "LITE")) {
            output.n(serialDesc, 1, self.type);
        }
        if (output.o(serialDesc, 2) || self.from != 0) {
            output.s(serialDesc, 2, self.from);
        }
        if (output.o(serialDesc, 3) || self.to != 0) {
            output.s(serialDesc, 3, self.to);
        }
        if (output.o(serialDesc, 4) || !Intrinsics.e(self.scheme, "")) {
            output.n(serialDesc, 4, self.scheme);
        }
        if (output.o(serialDesc, 5) || !Intrinsics.e(self.copyText, "")) {
            output.n(serialDesc, 5, self.copyText);
        }
        if (output.o(serialDesc, 6) || self.icon != null) {
            output.z(serialDesc, 6, Y0.a, self.icon);
        }
        if (output.o(serialDesc, 7) || self.trackingId != null) {
            output.z(serialDesc, 7, Y0.a, self.trackingId);
        }
        if (output.o(serialDesc, 8) || !Intrinsics.e(self.position, "shopper")) {
            output.n(serialDesc, 8, self.position);
        }
        if (output.o(serialDesc, 9) || !self.enableBannerClickAsTab) {
            output.m(serialDesc, 9, self.enableBannerClickAsTab);
        }
        output.s(serialDesc, 10, self.uid);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getCopyText() {
        return this.copyText;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getEnableBannerClickAsTab() {
        return this.enableBannerClickAsTab;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final long getFrom() {
        return this.from;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getIcon() {
        return this.icon;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getPosition() {
        return this.position;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShopperBanner)) {
            return false;
        }
        ShopperBanner shopperBanner = (ShopperBanner) other;
        return this.id == shopperBanner.id && Intrinsics.e(this.type, shopperBanner.type) && this.from == shopperBanner.from && this.to == shopperBanner.to && Intrinsics.e(this.scheme, shopperBanner.scheme) && Intrinsics.e(this.copyText, shopperBanner.copyText) && Intrinsics.e(this.icon, shopperBanner.icon) && Intrinsics.e(this.trackingId, shopperBanner.trackingId) && Intrinsics.e(this.position, shopperBanner.position) && this.enableBannerClickAsTab == shopperBanner.enableBannerClickAsTab && this.uid == shopperBanner.uid;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getScheme() {
        return this.scheme;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final long getTo() {
        return this.to;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getTrackingId() {
        return this.trackingId;
    }

    public int hashCode() {
        int iHashCode = ((((((((((Long.hashCode(this.id) * 31) + this.type.hashCode()) * 31) + Long.hashCode(this.from)) * 31) + Long.hashCode(this.to)) * 31) + this.scheme.hashCode()) * 31) + this.copyText.hashCode()) * 31;
        String str = this.icon;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.trackingId;
        return ((((((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.position.hashCode()) * 31) + Boolean.hashCode(this.enableBannerClickAsTab)) * 31) + Long.hashCode(this.uid);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final long getUid() {
        return this.uid;
    }

    public String toString() {
        return "ShopperBanner(id=" + this.id + ", type=" + this.type + ", from=" + this.from + ", to=" + this.to + ", scheme=" + this.scheme + ", copyText=" + this.copyText + ", icon=" + this.icon + ", trackingId=" + this.trackingId + ", position=" + this.position + ", enableBannerClickAsTab=" + this.enableBannerClickAsTab + ", uid=" + this.uid + ")";
    }
}
