package com.kakao.talk.commerce.api.response;

import My0.o;
import Py0.c;
import Py0.d;
import Qy0.E0;
import Qy0.J0;
import Qy0.N;
import Qy0.T0;
import com.kakao.talk.commerce.api.response.ShopperBanner;
import com.kakao.talk.commerce.api.response.ShopperGnb;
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
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u0000 '2\u00020\u0001:\u0002\u001e'B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007B/\b\u0010\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0006\u0010\fJ'\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u0012\u0004\b\"\u0010#\u001a\u0004\b \u0010!R\"\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b \u0010$\u0012\u0004\b&\u0010#\u001a\u0004\b\u001e\u0010%¨\u0006("}, d2 = {"Lcom/kakao/talk/commerce/api/response/ShopperConfig;", "", "Lcom/kakao/talk/commerce/api/response/ShopperGnb;", "gnb", "Lcom/kakao/talk/commerce/api/response/ShopperBanner;", "banner", "<init>", "(Lcom/kakao/talk/commerce/api/response/ShopperGnb;Lcom/kakao/talk/commerce/api/response/ShopperBanner;)V", "", "seen0", "LQy0/T0;", "serializationConstructorMarker", "(ILcom/kakao/talk/commerce/api/response/ShopperGnb;Lcom/kakao/talk/commerce/api/response/ShopperBanner;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "c", "(Lcom/kakao/talk/commerce/api/response/ShopperConfig;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/kakao/talk/commerce/api/response/ShopperGnb;", "b", "()Lcom/kakao/talk/commerce/api/response/ShopperGnb;", "getGnb$annotations", "()V", "Lcom/kakao/talk/commerce/api/response/ShopperBanner;", "()Lcom/kakao/talk/commerce/api/response/ShopperBanner;", "getBanner$annotations", "Companion", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ShopperConfig {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int c = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final ShopperGnb gnb;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final ShopperBanner banner;

    /* JADX INFO: compiled from: ShopperConfigModel.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/commerce/api/response/ShopperConfig$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/commerce/api/response/ShopperConfig;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<ShopperConfig> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: ShopperConfigModel.kt */
    @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakao/talk/commerce/api/response/ShopperConfig.$serializer", "LQy0/N;", "Lcom/kakao/talk/commerce/api/response/ShopperConfig;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/commerce/api/response/ShopperConfig;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/commerce/api/response/ShopperConfig;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Deprecated
    public /* synthetic */ class a implements N<ShopperConfig> {
        public static final a a;
        public static final int b;
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            a = aVar;
            b = 8;
            J0 j0 = new J0("com.kakao.talk.commerce.api.response.ShopperConfig", aVar, 2);
            j0.p("gnb", false);
            j0.p("banner", true);
            descriptor = j0;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ShopperConfig deserialize(Decoder decoder) throws UnknownFieldException {
            ShopperGnb shopperGnb;
            ShopperBanner shopperBanner;
            int i;
            Intrinsics.j(decoder, "decoder");
            SerialDescriptor serialDescriptor = descriptor;
            c cVarB = decoder.b(serialDescriptor);
            T0 t0 = null;
            if (cVarB.i()) {
                shopperGnb = (ShopperGnb) cVarB.s(serialDescriptor, 0, ShopperGnb.a.a, (Object) null);
                shopperBanner = (ShopperBanner) cVarB.y(serialDescriptor, 1, ShopperBanner.a.a, (Object) null);
                i = 3;
            } else {
                boolean z = true;
                int i2 = 0;
                shopperGnb = null;
                ShopperBanner shopperBanner2 = null;
                while (z) {
                    int iU = cVarB.u(serialDescriptor);
                    if (iU == -1) {
                        z = false;
                    } else if (iU == 0) {
                        shopperGnb = (ShopperGnb) cVarB.s(serialDescriptor, 0, ShopperGnb.a.a, shopperGnb);
                        i2 |= 1;
                    } else {
                        if (iU != 1) {
                            throw new UnknownFieldException(iU);
                        }
                        shopperBanner2 = (ShopperBanner) cVarB.y(serialDescriptor, 1, ShopperBanner.a.a, shopperBanner2);
                        i2 |= 2;
                    }
                }
                shopperBanner = shopperBanner2;
                i = i2;
            }
            cVarB.c(serialDescriptor);
            return new ShopperConfig(i, shopperGnb, shopperBanner, t0);
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final void serialize(Encoder encoder, ShopperConfig value) {
            Intrinsics.j(encoder, "encoder");
            Intrinsics.j(value, "value");
            SerialDescriptor serialDescriptor = descriptor;
            d dVarB = encoder.b(serialDescriptor);
            ShopperConfig.c(value, dVarB, serialDescriptor);
            dVarB.c(serialDescriptor);
        }

        public final KSerializer<?>[] childSerializers() {
            return new KSerializer[]{ShopperGnb.a.a, Ny0.a.u(ShopperBanner.a.a)};
        }

        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }
    }

    public /* synthetic */ ShopperConfig(int i, ShopperGnb shopperGnb, ShopperBanner shopperBanner, T0 t0) {
        if (1 != (i & 1)) {
            E0.b(i, 1, a.a.getDescriptor());
        }
        this.gnb = shopperGnb;
        if ((i & 2) == 0) {
            this.banner = null;
        } else {
            this.banner = shopperBanner;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void c(ShopperConfig self, d output, SerialDescriptor serialDesc) {
        output.B(serialDesc, 0, ShopperGnb.a.a, self.gnb);
        if (!output.o(serialDesc, 1) && self.banner == null) {
            return;
        }
        output.z(serialDesc, 1, ShopperBanner.a.a, self.banner);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final ShopperBanner getBanner() {
        return this.banner;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final ShopperGnb getGnb() {
        return this.gnb;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShopperConfig)) {
            return false;
        }
        ShopperConfig shopperConfig = (ShopperConfig) other;
        return Intrinsics.e(this.gnb, shopperConfig.gnb) && Intrinsics.e(this.banner, shopperConfig.banner);
    }

    public int hashCode() {
        int iHashCode = this.gnb.hashCode() * 31;
        ShopperBanner shopperBanner = this.banner;
        return iHashCode + (shopperBanner == null ? 0 : shopperBanner.hashCode());
    }

    public String toString() {
        return "ShopperConfig(gnb=" + this.gnb + ", banner=" + this.banner + ")";
    }

    public ShopperConfig(ShopperGnb shopperGnb, ShopperBanner shopperBanner) {
        Intrinsics.j(shopperGnb, "gnb");
        this.gnb = shopperGnb;
        this.banner = shopperBanner;
    }
}
