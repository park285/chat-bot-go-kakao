package com.kakao.talk.bubble.leverage.model.component;

import My0.o;
import My0.p;
import Py0.c;
import Py0.d;
import Qy0.J0;
import Qy0.N;
import Qy0.T0;
import Qy0.Y0;
import Qy0.i;
import Tm.b;
import iy0.s;
import java.util.Locale;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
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

/* JADX INFO: compiled from: Button.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\u0000\n\u0002\b#\b\u0087\b\u0018\u0000 G2\u00020\u0001:\u0002)GBO\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000b\u0010\fBW\b\u0010\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u000b\u0010\u0011J'\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\u0006¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\u0006¢\u0006\u0004\b\u001c\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001d\u0010\u001bJ\r\u0010\u001e\u001a\u00020\u0006¢\u0006\u0004\b\u001e\u0010\u001bJ\r\u0010\u001f\u001a\u00020\u0006¢\u0006\u0004\b\u001f\u0010\u001bJ\r\u0010 \u001a\u00020\u0002¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\"\u0010!J\u0010\u0010#\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b#\u0010$J\u001a\u0010'\u001a\u00020\u00062\b\u0010&\u001a\u0004\u0018\u00010%HÖ\u0003¢\u0006\u0004\b'\u0010(R*\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b)\u0010*\u0012\u0004\b.\u0010/\u001a\u0004\b+\u0010!\"\u0004\b,\u0010-R*\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b \u00100\u0012\u0004\b5\u0010/\u001a\u0004\b1\u00102\"\u0004\b3\u00104R*\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b6\u00107\u0012\u0004\b<\u0010/\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R*\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b8\u0010*\u0012\u0004\b?\u0010/\u001a\u0004\b=\u0010!\"\u0004\b>\u0010-R\"\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b=\u0010*\u0012\u0004\bA\u0010/\u001a\u0004\b@\u0010!R\"\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bB\u0010*\u0012\u0004\bD\u0010/\u001a\u0004\bC\u0010!R\u0013\u0010E\u001a\u0004\u0018\u00010\u00028F¢\u0006\u0006\u001a\u0004\bB\u0010!R\u0013\u0010F\u001a\u0004\u0018\u00010\u00028F¢\u0006\u0006\u001a\u0004\b6\u0010!¨\u0006H"}, d2 = {"Lcom/kakao/talk/bubble/leverage/model/component/Button;", "LTm/b;", "", "sendOrReceive", "Lcom/kakao/talk/bubble/leverage/model/component/ButtonType;", "type", "", "highlight", "icon", "titleParam", "descriptionParam", "<init>", "(Ljava/lang/String;Lcom/kakao/talk/bubble/leverage/model/component/ButtonType;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "seen0", "LQy0/T0;", "serializationConstructorMarker", "(ILjava/lang/String;Lcom/kakao/talk/bubble/leverage/model/component/ButtonType;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "l", "(Lcom/kakao/talk/bubble/leverage/model/component/Button;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "i", "()Z", "h", "isValid", "k", "j", "b", "()Ljava/lang/String;", "toString", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getSendOrReceive", "setSendOrReceive", "(Ljava/lang/String;)V", "getSendOrReceive$annotations", "()V", "Lcom/kakao/talk/bubble/leverage/model/component/ButtonType;", "g", "()Lcom/kakao/talk/bubble/leverage/model/component/ButtonType;", "setType", "(Lcom/kakao/talk/bubble/leverage/model/component/ButtonType;)V", "getType$annotations", "c", "Ljava/lang/Boolean;", "d", "()Ljava/lang/Boolean;", "setHighlight", "(Ljava/lang/Boolean;)V", "getHighlight$annotations", "e", "setIcon", "getIcon$annotations", "getTitleParam", "getTitleParam$annotations", "f", "getDescriptionParam", "getDescriptionParam$annotations", "title", "description", "Companion", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final /* data */ class Button implements b {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int g = 8;

    @JvmField
    public static final KSerializer<Object>[] h = {null, ButtonType.INSTANCE.serializer(), null, null, null, null};

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public String sendOrReceive;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public ButtonType type;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public Boolean highlight;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public String icon;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final String titleParam;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    public final String descriptionParam;

    /* JADX INFO: compiled from: Button.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/bubble/leverage/model/component/Button$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/bubble/leverage/model/component/Button;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<Button> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: Button.kt */
    @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakao/talk/bubble/leverage/model/component/Button.$serializer", "LQy0/N;", "Lcom/kakao/talk/bubble/leverage/model/component/Button;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/bubble/leverage/model/component/Button;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/bubble/leverage/model/component/Button;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Deprecated
    public /* synthetic */ class a implements N<Button> {
        public static final a a;
        public static final int b;
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            a = aVar;
            b = 8;
            J0 j0 = new J0("com.kakao.talk.bubble.leverage.model.component.Button", aVar, 6);
            j0.p("SR", true);
            j0.p("TP", true);
            j0.p("HL", true);
            j0.p("ICO", true);
            j0.p("T", true);
            j0.p("D", true);
            descriptor = j0;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Button deserialize(Decoder decoder) throws UnknownFieldException {
            int i;
            String str;
            ButtonType buttonType;
            Boolean bool;
            String str2;
            String str3;
            String str4;
            Intrinsics.j(decoder, "decoder");
            SerialDescriptor serialDescriptor = descriptor;
            c cVarB = decoder.b(serialDescriptor);
            My0.c[] cVarArr = Button.h;
            int i2 = 5;
            String str5 = null;
            if (cVarB.i()) {
                Y0 y0 = Y0.a;
                String str6 = (String) cVarB.y(serialDescriptor, 0, y0, (Object) null);
                ButtonType buttonType2 = (ButtonType) cVarB.y(serialDescriptor, 1, cVarArr[1], (Object) null);
                Boolean bool2 = (Boolean) cVarB.y(serialDescriptor, 2, i.a, (Object) null);
                String str7 = (String) cVarB.y(serialDescriptor, 3, y0, (Object) null);
                String str8 = (String) cVarB.y(serialDescriptor, 4, y0, (Object) null);
                buttonType = buttonType2;
                str4 = (String) cVarB.y(serialDescriptor, 5, y0, (Object) null);
                i = 63;
                str2 = str7;
                str3 = str8;
                bool = bool2;
                str = str6;
            } else {
                boolean z = true;
                int i3 = 0;
                ButtonType buttonType3 = null;
                Boolean bool3 = null;
                String str9 = null;
                String str10 = null;
                String str11 = null;
                while (z) {
                    int iU = cVarB.u(serialDescriptor);
                    switch (iU) {
                        case -1:
                            z = false;
                            i2 = 5;
                            break;
                        case 0:
                            str5 = (String) cVarB.y(serialDescriptor, 0, Y0.a, str5);
                            i3 |= 1;
                            i2 = 5;
                            break;
                        case 1:
                            buttonType3 = (ButtonType) cVarB.y(serialDescriptor, 1, cVarArr[1], buttonType3);
                            i3 |= 2;
                            break;
                        case 2:
                            bool3 = (Boolean) cVarB.y(serialDescriptor, 2, i.a, bool3);
                            i3 |= 4;
                            break;
                        case 3:
                            str9 = (String) cVarB.y(serialDescriptor, 3, Y0.a, str9);
                            i3 |= 8;
                            break;
                        case 4:
                            str10 = (String) cVarB.y(serialDescriptor, 4, Y0.a, str10);
                            i3 |= 16;
                            break;
                        case 5:
                            str11 = (String) cVarB.y(serialDescriptor, i2, Y0.a, str11);
                            i3 |= 32;
                            break;
                        default:
                            throw new UnknownFieldException(iU);
                    }
                }
                i = i3;
                str = str5;
                buttonType = buttonType3;
                bool = bool3;
                str2 = str9;
                str3 = str10;
                str4 = str11;
            }
            cVarB.c(serialDescriptor);
            return new Button(i, str, buttonType, bool, str2, str3, str4, (T0) null);
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final void serialize(Encoder encoder, Button value) {
            Intrinsics.j(encoder, "encoder");
            Intrinsics.j(value, "value");
            SerialDescriptor serialDescriptor = descriptor;
            d dVarB = encoder.b(serialDescriptor);
            Button.l(value, dVarB, serialDescriptor);
            dVarB.c(serialDescriptor);
        }

        public final KSerializer<?>[] childSerializers() {
            KSerializer[] kSerializerArr = Button.h;
            Y0 y0 = Y0.a;
            return new KSerializer[]{Ny0.a.u(y0), Ny0.a.u(kSerializerArr[1]), Ny0.a.u(i.a), Ny0.a.u(y0), Ny0.a.u(y0), Ny0.a.u(y0)};
        }

        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }
    }

    public Button() {
        this((String) null, (ButtonType) null, (Boolean) null, (String) null, (String) null, (String) null, 63, (DefaultConstructorMarker) null);
    }

    @JvmStatic
    public static final /* synthetic */ void l(Button self, d output, SerialDescriptor serialDesc) {
        p[] pVarArr = h;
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
        if (output.o(serialDesc, 4) || self.titleParam != null) {
            output.z(serialDesc, 4, Y0.a, self.titleParam);
        }
        if (!output.o(serialDesc, 5) && self.descriptionParam == null) {
            return;
        }
        output.z(serialDesc, 5, Y0.a, self.descriptionParam);
    }

    public final String b() {
        ButtonType buttonType = this.type;
        if (buttonType == null) {
            return "";
        }
        String strName = buttonType.name();
        Locale locale = Locale.US;
        Intrinsics.i(locale, "US");
        String lowerCase = strName.toLowerCase(locale);
        Intrinsics.i(lowerCase, "toLowerCase(...)");
        String str = "_" + lowerCase;
        return str == null ? "" : str;
    }

    public final String c() {
        String str = this.descriptionParam;
        if (str != null) {
            if (StringsKt__StringsKt.z0(str)) {
                str = null;
            }
            if (str != null) {
                return StringsKt__StringsKt.K1(str).toString();
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Boolean getHighlight() {
        return this.highlight;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getIcon() {
        return this.icon;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Button)) {
            return false;
        }
        Button button = (Button) other;
        return Intrinsics.e(this.sendOrReceive, button.sendOrReceive) && this.type == button.type && Intrinsics.e(this.highlight, button.highlight) && Intrinsics.e(this.icon, button.icon) && Intrinsics.e(this.titleParam, button.titleParam) && Intrinsics.e(this.descriptionParam, button.descriptionParam);
    }

    public final String f() {
        String str = this.titleParam;
        if (str != null) {
            if (StringsKt__StringsKt.z0(str)) {
                str = null;
            }
            if (str != null) {
                return StringsKt__StringsKt.K1(str).toString();
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final ButtonType getType() {
        return this.type;
    }

    public final boolean h() {
        String str = this.sendOrReceive;
        return str == null || str.length() == 0 || s.J(str, "receiver", true) || s.J(str, "both", true);
    }

    public int hashCode() {
        String str = this.sendOrReceive;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        ButtonType buttonType = this.type;
        int iHashCode2 = (iHashCode + (buttonType == null ? 0 : buttonType.hashCode())) * 31;
        Boolean bool = this.highlight;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str2 = this.icon;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.titleParam;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.descriptionParam;
        return iHashCode5 + (str4 != null ? str4.hashCode() : 0);
    }

    public final boolean i() {
        String str = this.sendOrReceive;
        return str == null || str.length() == 0 || s.J(str, "sender", true) || s.J(str, "both", true);
    }

    @Override // Tm.b
    public boolean isValid() {
        String str;
        if (k()) {
            return true;
        }
        if (j()) {
            String strF = f();
            return (strF == null || StringsKt__StringsKt.z0(strF) || (str = this.icon) == null || StringsKt__StringsKt.z0(str)) ? false : true;
        }
        String strF2 = f();
        return (strF2 == null || StringsKt__StringsKt.z0(strF2)) ? false : true;
    }

    public final boolean j() {
        String lowerCase;
        String strName;
        ButtonType buttonType = this.type;
        if (buttonType == null || (strName = buttonType.name()) == null) {
            lowerCase = null;
        } else {
            Locale locale = Locale.US;
            Intrinsics.i(locale, "US");
            lowerCase = strName.toLowerCase(locale);
            Intrinsics.i(lowerCase, "toLowerCase(...)");
        }
        return Intrinsics.e(lowerCase, "rich");
    }

    public final boolean k() {
        String lowerCase;
        String strName;
        String strName2;
        ButtonType buttonType = this.type;
        String lowerCase2 = null;
        if (buttonType == null || (strName2 = buttonType.name()) == null) {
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
        ButtonType buttonType2 = this.type;
        if (buttonType2 != null && (strName = buttonType2.name()) != null) {
            Locale locale2 = Locale.US;
            Intrinsics.i(locale2, "US");
            lowerCase2 = strName.toLowerCase(locale2);
            Intrinsics.i(lowerCase2, "toLowerCase(...)");
        }
        return Intrinsics.e(lowerCase2, "addch2");
    }

    public String toString() {
        return "Button(sendOrReceive=" + this.sendOrReceive + ", type=" + this.type + ", highlight=" + this.highlight + ", icon=" + this.icon + ", titleParam=" + this.titleParam + ", descriptionParam=" + this.descriptionParam + ")";
    }

    public /* synthetic */ Button(int i, String str, ButtonType buttonType, Boolean bool, String str2, String str3, String str4, T0 t0) {
        if ((i & 1) == 0) {
            this.sendOrReceive = null;
        } else {
            this.sendOrReceive = str;
        }
        if ((i & 2) == 0) {
            this.type = null;
        } else {
            this.type = buttonType;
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
            this.titleParam = null;
        } else {
            this.titleParam = str3;
        }
        if ((i & 32) == 0) {
            this.descriptionParam = null;
        } else {
            this.descriptionParam = str4;
        }
    }

    public Button(String str, ButtonType buttonType, Boolean bool, String str2, String str3, String str4) {
        this.sendOrReceive = str;
        this.type = buttonType;
        this.highlight = bool;
        this.icon = str2;
        this.titleParam = str3;
        this.descriptionParam = str4;
    }

    public /* synthetic */ Button(String str, ButtonType buttonType, Boolean bool, String str2, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : buttonType, (i & 4) != 0 ? null : bool, (i & 8) != 0 ? null : str2, (i & 16) != 0 ? null : str3, (i & 32) != 0 ? null : str4);
    }
}
