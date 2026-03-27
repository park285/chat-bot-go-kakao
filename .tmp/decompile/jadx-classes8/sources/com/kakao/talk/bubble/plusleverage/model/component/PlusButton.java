package com.kakao.talk.bubble.plusleverage.model.component;

import My0.o;
import My0.p;
import Py0.c;
import Qy0.J0;
import Qy0.N;
import Qy0.T0;
import Qy0.Y0;
import Qy0.i;
import com.kakao.talk.bubble.plusleverage.model.component.PlusAutoLanding;
import en.d;
import iy0.s;
import java.util.Locale;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: PlusButton.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b4\b\u0007\u0018\u0000 N2\u00020\u0001:\u0002(NB[\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\r\u0010\u000eBa\b\u0010\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\r\u0010\u0015J'\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\u0006¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010 \u001a\u00020\u0006¢\u0006\u0004\b \u0010\u001fJ\u000f\u0010!\u001a\u00020\u0006H\u0016¢\u0006\u0004\b!\u0010\u001fJ\r\u0010\"\u001a\u00020\u0006¢\u0006\u0004\b\"\u0010\u001fJ\r\u0010#\u001a\u00020\u0006¢\u0006\u0004\b#\u0010\u001fJ\r\u0010$\u001a\u00020\u0006¢\u0006\u0004\b$\u0010\u001fJ\r\u0010%\u001a\u00020\u0006¢\u0006\u0004\b%\u0010\u001fJ\r\u0010&\u001a\u00020\u0002¢\u0006\u0004\b&\u0010'R*\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b(\u0010)\u0012\u0004\b-\u0010.\u001a\u0004\b*\u0010'\"\u0004\b+\u0010,R*\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b&\u0010/\u0012\u0004\b4\u0010.\u001a\u0004\b0\u00101\"\u0004\b2\u00103R*\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b5\u00106\u0012\u0004\b;\u0010.\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R*\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b<\u0010)\u0012\u0004\b?\u0010.\u001a\u0004\b=\u0010'\"\u0004\b>\u0010,R*\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b7\u0010@\u0012\u0004\bD\u0010.\u001a\u0004\b5\u0010A\"\u0004\bB\u0010CR\"\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b=\u0010)\u0012\u0004\bF\u0010.\u001a\u0004\bE\u0010'R\"\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bG\u0010)\u0012\u0004\bI\u0010.\u001a\u0004\bH\u0010'R*\u0010\u0011\u001a\u0004\u0018\u00010\u00028F@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b0\u0010)\u0012\u0004\bK\u0010.\u001a\u0004\bG\u0010'\"\u0004\bJ\u0010,R*\u0010\u0012\u001a\u0004\u0018\u00010\u00028F@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b#\u0010)\u0012\u0004\bM\u0010.\u001a\u0004\b<\u0010'\"\u0004\bL\u0010,¨\u0006O"}, d2 = {"Lcom/kakao/talk/bubble/plusleverage/model/component/PlusButton;", "Len/d;", "", "sendOrReceive", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusButtonType;", "type", "", "highlight", "icon", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusAutoLanding;", "autoLanding", "titleParam", "descriptionParam", "<init>", "(Ljava/lang/String;Lcom/kakao/talk/bubble/plusleverage/model/component/PlusButtonType;Ljava/lang/Boolean;Ljava/lang/String;Lcom/kakao/talk/bubble/plusleverage/model/component/PlusAutoLanding;Ljava/lang/String;Ljava/lang/String;)V", "", "seen0", "title", "description", "LQy0/T0;", "serializationConstructorMarker", "(ILjava/lang/String;Lcom/kakao/talk/bubble/plusleverage/model/component/PlusButtonType;Ljava/lang/Boolean;Ljava/lang/String;Lcom/kakao/talk/bubble/plusleverage/model/component/PlusAutoLanding;Ljava/lang/String;Ljava/lang/String;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "o", "(Lcom/kakao/talk/bubble/plusleverage/model/component/PlusButton;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "k", "()Z", "j", "isValid", "n", "i", "m", "l", "b", "()Ljava/lang/String;", "a", "Ljava/lang/String;", "getSendOrReceive", "setSendOrReceive", "(Ljava/lang/String;)V", "getSendOrReceive$annotations", "()V", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusButtonType;", "h", "()Lcom/kakao/talk/bubble/plusleverage/model/component/PlusButtonType;", "setType", "(Lcom/kakao/talk/bubble/plusleverage/model/component/PlusButtonType;)V", "getType$annotations", "c", "Ljava/lang/Boolean;", "e", "()Ljava/lang/Boolean;", "setHighlight", "(Ljava/lang/Boolean;)V", "getHighlight$annotations", "d", "f", "setIcon", "getIcon$annotations", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusAutoLanding;", "()Lcom/kakao/talk/bubble/plusleverage/model/component/PlusAutoLanding;", "setAutoLanding", "(Lcom/kakao/talk/bubble/plusleverage/model/component/PlusAutoLanding;)V", "getAutoLanding$annotations", "getTitleParam", "getTitleParam$annotations", "g", "getDescriptionParam", "getDescriptionParam$annotations", "setTitle", "getTitle$annotations", "setDescription", "getDescription$annotations", "Companion", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PlusButton implements d {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int j = 8;

    @JvmField
    public static final KSerializer<Object>[] k = {null, PlusButtonType.INSTANCE.serializer(), null, null, null, null, null};

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public String sendOrReceive;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public PlusButtonType type;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public Boolean highlight;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public String icon;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public PlusAutoLanding autoLanding;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final String titleParam;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final String descriptionParam;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public String title;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public String description;

    /* JADX INFO: compiled from: PlusButton.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/bubble/plusleverage/model/component/PlusButton$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusButton;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<PlusButton> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: PlusButton.kt */
    @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakao/talk/bubble/plusleverage/model/component/PlusButton.$serializer", "LQy0/N;", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusButton;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/bubble/plusleverage/model/component/PlusButton;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/bubble/plusleverage/model/component/PlusButton;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Deprecated
    public /* synthetic */ class a implements N<PlusButton> {
        public static final a a;
        public static final int b;
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            a = aVar;
            b = 8;
            J0 j0 = new J0("com.kakao.talk.bubble.plusleverage.model.component.PlusButton", aVar, 7);
            j0.p("SR", true);
            j0.p("TP", true);
            j0.p("HL", true);
            j0.p("ICO", true);
            j0.p("AUTO_LANDING", true);
            j0.p("T", true);
            j0.p("D", true);
            descriptor = j0;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final PlusButton deserialize(Decoder decoder) throws UnknownFieldException {
            int i;
            String str;
            String str2;
            String str3;
            PlusButtonType plusButtonType;
            Boolean bool;
            String str4;
            PlusAutoLanding plusAutoLanding;
            Intrinsics.j(decoder, "decoder");
            SerialDescriptor serialDescriptor = descriptor;
            c cVarB = decoder.b(serialDescriptor);
            My0.c[] cVarArr = PlusButton.k;
            int i2 = 6;
            String str5 = null;
            if (cVarB.i()) {
                Y0 y0 = Y0.a;
                String str6 = (String) cVarB.y(serialDescriptor, 0, y0, (Object) null);
                PlusButtonType plusButtonType2 = (PlusButtonType) cVarB.y(serialDescriptor, 1, cVarArr[1], (Object) null);
                Boolean bool2 = (Boolean) cVarB.y(serialDescriptor, 2, i.a, (Object) null);
                String str7 = (String) cVarB.y(serialDescriptor, 3, y0, (Object) null);
                PlusAutoLanding plusAutoLanding2 = (PlusAutoLanding) cVarB.y(serialDescriptor, 4, PlusAutoLanding.a.a, (Object) null);
                String str8 = (String) cVarB.y(serialDescriptor, 5, y0, (Object) null);
                plusButtonType = plusButtonType2;
                str = (String) cVarB.y(serialDescriptor, 6, y0, (Object) null);
                i = 127;
                str2 = str8;
                str4 = str7;
                plusAutoLanding = plusAutoLanding2;
                bool = bool2;
                str3 = str6;
            } else {
                int i3 = 1;
                boolean z = true;
                int i4 = 0;
                String str9 = null;
                String str10 = null;
                PlusButtonType plusButtonType3 = null;
                Boolean bool3 = null;
                String str11 = null;
                PlusAutoLanding plusAutoLanding3 = null;
                while (z) {
                    int iU = cVarB.u(serialDescriptor);
                    switch (iU) {
                        case -1:
                            z = false;
                            i3 = 1;
                            i2 = 6;
                            break;
                        case 0:
                            str5 = (String) cVarB.y(serialDescriptor, 0, Y0.a, str5);
                            i4 |= 1;
                            i3 = 1;
                            i2 = 6;
                            break;
                        case 1:
                            plusButtonType3 = (PlusButtonType) cVarB.y(serialDescriptor, i3, cVarArr[i3], plusButtonType3);
                            i4 |= 2;
                            i2 = 6;
                            break;
                        case 2:
                            bool3 = (Boolean) cVarB.y(serialDescriptor, 2, i.a, bool3);
                            i4 |= 4;
                            i2 = 6;
                            break;
                        case 3:
                            str11 = (String) cVarB.y(serialDescriptor, 3, Y0.a, str11);
                            i4 |= 8;
                            break;
                        case 4:
                            plusAutoLanding3 = (PlusAutoLanding) cVarB.y(serialDescriptor, 4, PlusAutoLanding.a.a, plusAutoLanding3);
                            i4 |= 16;
                            break;
                        case 5:
                            str10 = (String) cVarB.y(serialDescriptor, 5, Y0.a, str10);
                            i4 |= 32;
                            break;
                        case 6:
                            str9 = (String) cVarB.y(serialDescriptor, i2, Y0.a, str9);
                            i4 |= 64;
                            break;
                        default:
                            throw new UnknownFieldException(iU);
                    }
                }
                i = i4;
                str = str9;
                str2 = str10;
                str3 = str5;
                plusButtonType = plusButtonType3;
                bool = bool3;
                str4 = str11;
                plusAutoLanding = plusAutoLanding3;
            }
            cVarB.c(serialDescriptor);
            return new PlusButton(i, str3, plusButtonType, bool, str4, plusAutoLanding, str2, str, (T0) null);
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final void serialize(Encoder encoder, PlusButton value) {
            Intrinsics.j(encoder, "encoder");
            Intrinsics.j(value, "value");
            SerialDescriptor serialDescriptor = descriptor;
            Py0.d dVarB = encoder.b(serialDescriptor);
            PlusButton.o(value, dVarB, serialDescriptor);
            dVarB.c(serialDescriptor);
        }

        public final KSerializer<?>[] childSerializers() {
            KSerializer[] kSerializerArr = PlusButton.k;
            Y0 y0 = Y0.a;
            return new KSerializer[]{Ny0.a.u(y0), Ny0.a.u(kSerializerArr[1]), Ny0.a.u(i.a), Ny0.a.u(y0), Ny0.a.u(PlusAutoLanding.a.a), Ny0.a.u(y0), Ny0.a.u(y0)};
        }

        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }
    }

    public PlusButton() {
        this((String) null, (PlusButtonType) null, (Boolean) null, (String) null, (PlusAutoLanding) null, (String) null, (String) null, 127, (DefaultConstructorMarker) null);
    }

    @JvmStatic
    public static final /* synthetic */ void o(PlusButton self, Py0.d output, SerialDescriptor serialDesc) {
        p[] pVarArr = k;
        if (output.o(serialDesc, 0) || self.sendOrReceive != null) {
            output.z(serialDesc, 0, Y0.a, self.sendOrReceive);
        }
        if (output.o(serialDesc, 1) || self.type != null) {
            output.z(serialDesc, 1, pVarArr[1], self.type);
        }
        if (output.o(serialDesc, 2) || self.highlight != null) {
            output.z(serialDesc, 2, i.a, self.highlight);
        }
        if (output.o(serialDesc, 3) || self.icon != null) {
            output.z(serialDesc, 3, Y0.a, self.icon);
        }
        if (output.o(serialDesc, 4) || self.autoLanding != null) {
            output.z(serialDesc, 4, PlusAutoLanding.a.a, self.autoLanding);
        }
        if (output.o(serialDesc, 5) || !Intrinsics.e(self.g(), self.titleParam)) {
            output.z(serialDesc, 5, Y0.a, self.g());
        }
        if (!output.o(serialDesc, 6) && Intrinsics.e(self.d(), self.descriptionParam)) {
            return;
        }
        output.z(serialDesc, 6, Y0.a, self.d());
    }

    public final String b() {
        PlusButtonType plusButtonType = this.type;
        if (plusButtonType == null) {
            return "";
        }
        String strName = plusButtonType.name();
        Locale locale = Locale.US;
        Intrinsics.i(locale, "US");
        String lowerCase = strName.toLowerCase(locale);
        Intrinsics.i(lowerCase, "toLowerCase(...)");
        String str = "_" + lowerCase;
        return str == null ? "" : str;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final PlusAutoLanding getAutoLanding() {
        return this.autoLanding;
    }

    public final String d() {
        String str;
        String str2 = this.description;
        if (str2 == null || StringsKt__StringsKt.z0(str2) || (str = this.description) == null) {
            return null;
        }
        return StringsKt__StringsKt.K1(str).toString();
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final Boolean getHighlight() {
        return this.highlight;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getIcon() {
        return this.icon;
    }

    public final String g() {
        String str;
        String str2 = this.title;
        if (str2 == null || StringsKt__StringsKt.z0(str2) || (str = this.title) == null) {
            return null;
        }
        return StringsKt__StringsKt.K1(str).toString();
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final PlusButtonType getType() {
        return this.type;
    }

    public final boolean i() {
        return this.type == PlusButtonType.AUTO_LANDING;
    }

    @Override // en.d
    public boolean isValid() {
        String str;
        if (n()) {
            return true;
        }
        if (m()) {
            String strG = g();
            return (strG == null || StringsKt__StringsKt.z0(strG) || (str = this.icon) == null || StringsKt__StringsKt.z0(str)) ? false : true;
        }
        String strG2 = g();
        return (strG2 == null || StringsKt__StringsKt.z0(strG2)) ? false : true;
    }

    public final boolean j() {
        String str = this.sendOrReceive;
        return str == null || str.length() == 0 || s.J(str, "receiver", true) || s.J(str, "both", true);
    }

    public final boolean k() {
        String str = this.sendOrReceive;
        return str == null || str.length() == 0 || s.J(str, "sender", true) || s.J(str, "both", true);
    }

    public final boolean l() {
        if (n()) {
            return true;
        }
        return Intrinsics.e(this.highlight, Boolean.TRUE);
    }

    public final boolean m() {
        String lowerCase;
        String strName;
        PlusButtonType plusButtonType = this.type;
        if (plusButtonType == null || (strName = plusButtonType.name()) == null) {
            lowerCase = null;
        } else {
            Locale locale = Locale.US;
            Intrinsics.i(locale, "US");
            lowerCase = strName.toLowerCase(locale);
            Intrinsics.i(lowerCase, "toLowerCase(...)");
        }
        return Intrinsics.e(lowerCase, "rich");
    }

    public final boolean n() {
        String lowerCase;
        String strName;
        String strName2;
        PlusButtonType plusButtonType = this.type;
        String lowerCase2 = null;
        if (plusButtonType == null || (strName2 = plusButtonType.name()) == null) {
            lowerCase = null;
        } else {
            Locale locale = Locale.US;
            Intrinsics.i(locale, "US");
            lowerCase = strName2.toLowerCase(locale);
            Intrinsics.i(lowerCase, "toLowerCase(...)");
        }
        if (Intrinsics.e(lowerCase, "addch")) {
            return true;
        }
        PlusButtonType plusButtonType2 = this.type;
        if (plusButtonType2 != null && (strName = plusButtonType2.name()) != null) {
            Locale locale2 = Locale.US;
            Intrinsics.i(locale2, "US");
            lowerCase2 = strName.toLowerCase(locale2);
            Intrinsics.i(lowerCase2, "toLowerCase(...)");
        }
        return Intrinsics.e(lowerCase2, "addch2");
    }

    public /* synthetic */ PlusButton(int i, String str, PlusButtonType plusButtonType, Boolean bool, String str2, PlusAutoLanding plusAutoLanding, String str3, String str4, T0 t0) {
        if ((i & 1) == 0) {
            this.sendOrReceive = null;
        } else {
            this.sendOrReceive = str;
        }
        if ((i & 2) == 0) {
            this.type = null;
        } else {
            this.type = plusButtonType;
        }
        if ((i & 4) == 0) {
            this.highlight = null;
        } else {
            this.highlight = bool;
        }
        if ((i & 8) == 0) {
            this.icon = null;
        } else {
            this.icon = str2;
        }
        if ((i & 16) == 0) {
            this.autoLanding = null;
        } else {
            this.autoLanding = plusAutoLanding;
        }
        this.titleParam = null;
        this.descriptionParam = null;
        if ((i & 32) == 0) {
            this.title = null;
        } else {
            this.title = str3;
        }
        if ((i & 64) == 0) {
            this.description = null;
        } else {
            this.description = str4;
        }
    }

    public PlusButton(String str, PlusButtonType plusButtonType, Boolean bool, String str2, PlusAutoLanding plusAutoLanding, String str3, String str4) {
        this.sendOrReceive = str;
        this.type = plusButtonType;
        this.highlight = bool;
        this.icon = str2;
        this.autoLanding = plusAutoLanding;
        this.titleParam = str3;
        this.descriptionParam = str4;
        this.title = str3;
        this.description = str4;
    }

    public /* synthetic */ PlusButton(String str, PlusButtonType plusButtonType, Boolean bool, String str2, PlusAutoLanding plusAutoLanding, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : plusButtonType, (i & 4) != 0 ? null : bool, (i & 8) != 0 ? null : str2, (i & 16) != 0 ? null : plusAutoLanding, (i & 32) != 0 ? null : str3, (i & 64) != 0 ? null : str4);
    }
}
