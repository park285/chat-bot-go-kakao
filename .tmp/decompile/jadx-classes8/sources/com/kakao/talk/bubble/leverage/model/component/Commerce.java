package com.kakao.talk.bubble.leverage.model.component;

import My0.o;
import Py0.c;
import Py0.d;
import Qy0.C;
import Qy0.J0;
import Qy0.N;
import Qy0.T0;
import Qy0.X;
import Qy0.Y0;
import Tm.b;
import iq.EnumC2825b;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: Commerce.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u0000\n\u0002\b(\b\u0087\b\u0018\u0000 M2\u00020\u0001:\u0002M*Be\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\f\u001a\u00020\u0007¢\u0006\u0004\b\r\u0010\u000eBi\b\u0010\u0012\u0006\u0010\u000f\u001a\u00020\u0007\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\f\u001a\u00020\u0007\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\r\u0010\u0012J'\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\u001b¢\u0006\u0004\b\u001e\u0010\u001dJ\r\u0010\u001f\u001a\u00020\u001b¢\u0006\u0004\b\u001f\u0010\u001dJ\r\u0010 \u001a\u00020\u001b¢\u0006\u0004\b \u0010\u001dJ\r\u0010!\u001a\u00020\u001b¢\u0006\u0004\b!\u0010\u001dJ\u0010\u0010\"\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b$\u0010%J\u001a\u0010(\u001a\u00020\u001b2\b\u0010'\u001a\u0004\u0018\u00010&HÖ\u0003¢\u0006\u0004\b(\u0010)R*\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b*\u0010+\u0012\u0004\b/\u00100\u001a\u0004\b,\u0010#\"\u0004\b-\u0010.R*\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b1\u00102\u0012\u0004\b7\u00100\u001a\u0004\b3\u00104\"\u0004\b5\u00106R*\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b8\u00102\u0012\u0004\b:\u00100\u001a\u0004\b1\u00104\"\u0004\b9\u00106R*\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b;\u0010<\u0012\u0004\b@\u00100\u001a\u0004\b;\u0010=\"\u0004\b>\u0010?R*\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b3\u00102\u0012\u0004\bB\u00100\u001a\u0004\b8\u00104\"\u0004\bA\u00106R*\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b,\u0010+\u0012\u0004\bE\u00100\u001a\u0004\bC\u0010#\"\u0004\bD\u0010.R*\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b!\u0010+\u0012\u0004\bG\u00100\u001a\u0004\b*\u0010#\"\u0004\bF\u0010.R(\u0010\f\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b \u0010H\u0012\u0004\bL\u00100\u001a\u0004\bI\u0010%\"\u0004\bJ\u0010K¨\u0006N"}, d2 = {"Lcom/kakao/talk/bubble/leverage/model/component/Commerce;", "LTm/b;", "", "title", "", "regularPrice", "discountPrice", "", "fixedRate", "fixedAmount", "promotion", "currencyUnit", "currentPosition", "<init>", "(Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Integer;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;I)V", "seen0", "LQy0/T0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Integer;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;ILQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "k", "(Lcom/kakao/talk/bubble/leverage/model/component/Commerce;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "", "isValid", "()Z", "j", "i", "h", "g", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "f", "setTitle", "(Ljava/lang/String;)V", "getTitle$annotations", "()V", "b", "Ljava/lang/Double;", "e", "()Ljava/lang/Double;", "setRegularPrice", "(Ljava/lang/Double;)V", "getRegularPrice$annotations", "c", "setDiscountPrice", "getDiscountPrice$annotations", "d", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "setFixedRate", "(Ljava/lang/Integer;)V", "getFixedRate$annotations", "setFixedAmount", "getFixedAmount$annotations", "getPromotion", "setPromotion", "getPromotion$annotations", "setCurrencyUnit", "getCurrencyUnit$annotations", "I", "getCurrentPosition", "setCurrentPosition", "(I)V", "getCurrentPosition$annotations", "Companion", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final /* data */ class Commerce implements b {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int i = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public String title;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public Double regularPrice;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public Double discountPrice;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public Integer fixedRate;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public Double fixedAmount;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    public String promotion;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    public String currencyUnit;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    public int currentPosition;

    /* JADX INFO: compiled from: Commerce.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/kakao/talk/bubble/leverage/model/component/Commerce$Companion;", "", "<init>", "()V", "MAX_RP_DP", "", "MAX_FD", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/bubble/leverage/model/component/Commerce;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<Commerce> serializer() {
            return a.a;
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: Commerce.kt */
    @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakao/talk/bubble/leverage/model/component/Commerce.$serializer", "LQy0/N;", "Lcom/kakao/talk/bubble/leverage/model/component/Commerce;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/bubble/leverage/model/component/Commerce;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/bubble/leverage/model/component/Commerce;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Deprecated
    public /* synthetic */ class a implements N<Commerce> {
        public static final a a;
        public static final int b;
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            a = aVar;
            b = 8;
            J0 j0 = new J0("com.kakao.talk.bubble.leverage.model.component.Commerce", aVar, 8);
            j0.p("T", true);
            j0.p("RP", true);
            j0.p("DP", true);
            j0.p("DR", true);
            j0.p("FD", true);
            j0.p("PM", true);
            j0.p("CU", true);
            j0.p("CP", true);
            descriptor = j0;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Commerce deserialize(Decoder decoder) throws UnknownFieldException {
            int iE;
            String str;
            String str2;
            Double d;
            int i;
            String str3;
            Double d2;
            Double d3;
            Integer num;
            Intrinsics.j(decoder, "decoder");
            SerialDescriptor serialDescriptor = descriptor;
            c cVarB = decoder.b(serialDescriptor);
            int i2 = 7;
            if (cVarB.i()) {
                Y0 y0 = Y0.a;
                String str4 = (String) cVarB.y(serialDescriptor, 0, y0, (Object) null);
                C c = C.a;
                Double d4 = (Double) cVarB.y(serialDescriptor, 1, c, (Object) null);
                Double d5 = (Double) cVarB.y(serialDescriptor, 2, c, (Object) null);
                Integer num2 = (Integer) cVarB.y(serialDescriptor, 3, X.a, (Object) null);
                Double d6 = (Double) cVarB.y(serialDescriptor, 4, c, (Object) null);
                String str5 = (String) cVarB.y(serialDescriptor, 5, y0, (Object) null);
                str = (String) cVarB.y(serialDescriptor, 6, y0, (Object) null);
                iE = cVarB.e(serialDescriptor, 7);
                i = 255;
                str2 = str5;
                num = num2;
                d = d6;
                d3 = d5;
                d2 = d4;
                str3 = str4;
            } else {
                boolean z = true;
                int iE2 = 0;
                String str6 = null;
                String str7 = null;
                String str8 = null;
                Double d7 = null;
                Double d8 = null;
                Integer num3 = null;
                int i3 = 0;
                Double d9 = null;
                while (z) {
                    int iU = cVarB.u(serialDescriptor);
                    switch (iU) {
                        case -1:
                            z = false;
                            i2 = 7;
                            break;
                        case 0:
                            str8 = (String) cVarB.y(serialDescriptor, 0, Y0.a, str8);
                            i3 |= 1;
                            i2 = 7;
                            break;
                        case 1:
                            d7 = (Double) cVarB.y(serialDescriptor, 1, C.a, d7);
                            i3 |= 2;
                            i2 = 7;
                            break;
                        case 2:
                            d8 = (Double) cVarB.y(serialDescriptor, 2, C.a, d8);
                            i3 |= 4;
                            i2 = 7;
                            break;
                        case 3:
                            num3 = (Integer) cVarB.y(serialDescriptor, 3, X.a, num3);
                            i3 |= 8;
                            i2 = 7;
                            break;
                        case 4:
                            d9 = (Double) cVarB.y(serialDescriptor, 4, C.a, d9);
                            i3 |= 16;
                            break;
                        case 5:
                            str7 = (String) cVarB.y(serialDescriptor, 5, Y0.a, str7);
                            i3 |= 32;
                            break;
                        case 6:
                            str6 = (String) cVarB.y(serialDescriptor, 6, Y0.a, str6);
                            i3 |= 64;
                            break;
                        case 7:
                            iE2 = cVarB.e(serialDescriptor, i2);
                            i3 |= EnumC2825b.GCM_TAG_BITS_LENGTH;
                            break;
                        default:
                            throw new UnknownFieldException(iU);
                    }
                }
                iE = iE2;
                str = str6;
                str2 = str7;
                d = d9;
                i = i3;
                str3 = str8;
                d2 = d7;
                d3 = d8;
                num = num3;
            }
            cVarB.c(serialDescriptor);
            return new Commerce(i, str3, d2, d3, num, d, str2, str, iE, (T0) null);
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final void serialize(Encoder encoder, Commerce value) {
            Intrinsics.j(encoder, "encoder");
            Intrinsics.j(value, "value");
            SerialDescriptor serialDescriptor = descriptor;
            d dVarB = encoder.b(serialDescriptor);
            Commerce.k(value, dVarB, serialDescriptor);
            dVarB.c(serialDescriptor);
        }

        public final KSerializer<?>[] childSerializers() {
            Y0 y0 = Y0.a;
            KSerializer<?> kSerializerU = Ny0.a.u(y0);
            C c = C.a;
            KSerializer<?> kSerializerU2 = Ny0.a.u(c);
            KSerializer<?> kSerializerU3 = Ny0.a.u(c);
            KSerializer<?> kSerializer = X.a;
            return new KSerializer[]{kSerializerU, kSerializerU2, kSerializerU3, Ny0.a.u(kSerializer), Ny0.a.u(c), Ny0.a.u(y0), Ny0.a.u(y0), kSerializer};
        }

        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }
    }

    public Commerce() {
        this((String) null, (Double) null, (Double) null, (Integer) null, (Double) null, (String) null, (String) null, 0, 255, (DefaultConstructorMarker) null);
    }

    @JvmStatic
    public static final /* synthetic */ void k(Commerce self, d output, SerialDescriptor serialDesc) {
        if (output.o(serialDesc, 0) || self.title != null) {
            output.z(serialDesc, 0, Y0.a, self.title);
        }
        if (output.o(serialDesc, 1) || self.regularPrice != null) {
            output.z(serialDesc, 1, C.a, self.regularPrice);
        }
        if (output.o(serialDesc, 2) || self.discountPrice != null) {
            output.z(serialDesc, 2, C.a, self.discountPrice);
        }
        if (output.o(serialDesc, 3) || self.fixedRate != null) {
            output.z(serialDesc, 3, X.a, self.fixedRate);
        }
        if (output.o(serialDesc, 4) || self.fixedAmount != null) {
            output.z(serialDesc, 4, C.a, self.fixedAmount);
        }
        if (output.o(serialDesc, 5) || self.promotion != null) {
            output.z(serialDesc, 5, Y0.a, self.promotion);
        }
        if (output.o(serialDesc, 6) || self.currencyUnit != null) {
            output.z(serialDesc, 6, Y0.a, self.currencyUnit);
        }
        if (!output.o(serialDesc, 7) && self.currentPosition == 0) {
            return;
        }
        output.l(serialDesc, 7, self.currentPosition);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getCurrencyUnit() {
        return this.currencyUnit;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Double getDiscountPrice() {
        return this.discountPrice;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Double getFixedAmount() {
        return this.fixedAmount;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Integer getFixedRate() {
        return this.fixedRate;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final Double getRegularPrice() {
        return this.regularPrice;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Commerce)) {
            return false;
        }
        Commerce commerce = (Commerce) other;
        return Intrinsics.e(this.title, commerce.title) && Intrinsics.e(this.regularPrice, commerce.regularPrice) && Intrinsics.e(this.discountPrice, commerce.discountPrice) && Intrinsics.e(this.fixedRate, commerce.fixedRate) && Intrinsics.e(this.fixedAmount, commerce.fixedAmount) && Intrinsics.e(this.promotion, commerce.promotion) && Intrinsics.e(this.currencyUnit, commerce.currencyUnit) && this.currentPosition == commerce.currentPosition;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public final boolean g() {
        return this.discountPrice != null;
    }

    public final boolean h() {
        Double d = this.fixedAmount;
        if (d != null) {
            double dDoubleValue = d.doubleValue();
            if (dDoubleValue > 0.0d && dDoubleValue <= 999999.0d) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Double d = this.regularPrice;
        int iHashCode2 = (iHashCode + (d == null ? 0 : d.hashCode())) * 31;
        Double d2 = this.discountPrice;
        int iHashCode3 = (iHashCode2 + (d2 == null ? 0 : d2.hashCode())) * 31;
        Integer num = this.fixedRate;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Double d3 = this.fixedAmount;
        int iHashCode5 = (iHashCode4 + (d3 == null ? 0 : d3.hashCode())) * 31;
        String str2 = this.promotion;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.currencyUnit;
        return ((iHashCode6 + (str3 != null ? str3.hashCode() : 0)) * 31) + Integer.hashCode(this.currentPosition);
    }

    public final boolean i() {
        Integer num = this.fixedRate;
        if (num != null) {
            return num == null || num.intValue() != 0;
        }
        return false;
    }

    @Override // Tm.b
    public boolean isValid() {
        Double d = this.regularPrice;
        if (d != null) {
            double dDoubleValue = d.doubleValue();
            if (0.0d <= dDoubleValue && dDoubleValue <= 9.999999999E9d) {
                return true;
            }
        }
        Double d2 = this.discountPrice;
        if (d2 == null) {
            return false;
        }
        double dDoubleValue2 = d2.doubleValue();
        return 0.0d <= dDoubleValue2 && dDoubleValue2 <= 9.999999999E9d;
    }

    public final boolean j() {
        String str = this.currencyUnit;
        return str == null || StringsKt__StringsKt.z0(str) || this.currentPosition != 1;
    }

    public String toString() {
        return "Commerce(title=" + this.title + ", regularPrice=" + this.regularPrice + ", discountPrice=" + this.discountPrice + ", fixedRate=" + this.fixedRate + ", fixedAmount=" + this.fixedAmount + ", promotion=" + this.promotion + ", currencyUnit=" + this.currencyUnit + ", currentPosition=" + this.currentPosition + ")";
    }

    public /* synthetic */ Commerce(int i2, String str, Double d, Double d2, Integer num, Double d3, String str2, String str3, int i3, T0 t0) {
        if ((i2 & 1) == 0) {
            this.title = null;
        } else {
            this.title = str;
        }
        if ((i2 & 2) == 0) {
            this.regularPrice = null;
        } else {
            this.regularPrice = d;
        }
        if ((i2 & 4) == 0) {
            this.discountPrice = null;
        } else {
            this.discountPrice = d2;
        }
        if ((i2 & 8) == 0) {
            this.fixedRate = null;
        } else {
            this.fixedRate = num;
        }
        if ((i2 & 16) == 0) {
            this.fixedAmount = null;
        } else {
            this.fixedAmount = d3;
        }
        if ((i2 & 32) == 0) {
            this.promotion = null;
        } else {
            this.promotion = str2;
        }
        if ((i2 & 64) == 0) {
            this.currencyUnit = null;
        } else {
            this.currencyUnit = str3;
        }
        if ((i2 & EnumC2825b.GCM_TAG_BITS_LENGTH) == 0) {
            this.currentPosition = 0;
        } else {
            this.currentPosition = i3;
        }
    }

    public Commerce(String str, Double d, Double d2, Integer num, Double d3, String str2, String str3, int i2) {
        this.title = str;
        this.regularPrice = d;
        this.discountPrice = d2;
        this.fixedRate = num;
        this.fixedAmount = d3;
        this.promotion = str2;
        this.currencyUnit = str3;
        this.currentPosition = i2;
    }

    public /* synthetic */ Commerce(String str, Double d, Double d2, Integer num, Double d3, String str2, String str3, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? null : str, (i3 & 2) != 0 ? null : d, (i3 & 4) != 0 ? null : d2, (i3 & 8) != 0 ? null : num, (i3 & 16) != 0 ? null : d3, (i3 & 32) != 0 ? null : str2, (i3 & 64) != 0 ? null : str3, (i3 & EnumC2825b.GCM_TAG_BITS_LENGTH) != 0 ? 0 : i2);
    }
}
