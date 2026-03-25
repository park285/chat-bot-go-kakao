package com.kakao.talk.bubble.leverage.model.component;

import My0.o;
import Py0.c;
import Py0.d;
import Qy0.J0;
import Qy0.N;
import Qy0.T0;
import Qy0.Y0;
import Tm.b;
import com.kakao.talk.bubble.leverage.model.component.TextAttribute;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: TitleDesc.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\b\u0019\b\u0087\b\u0018\u0000 :2\u00020\u0001:\u0002\u001d:B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006BW\b\u0010\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0005\u0010\u0010J'\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\u0019¢\u0006\u0004\b\u001c\u0010\u001bJ\r\u0010\u001d\u001a\u00020\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001f\u0010\u001eJ\u0010\u0010 \u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010$\u001a\u00020\u00192\b\u0010#\u001a\u0004\u0018\u00010\"HÖ\u0003¢\u0006\u0004\b$\u0010%R\"\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001d\u0010&\u0012\u0004\b(\u0010)\u001a\u0004\b'\u0010\u001eR\"\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b*\u0010&\u0012\u0004\b,\u0010)\u001a\u0004\b+\u0010\u001eR$\u0010\t\u001a\u0004\u0018\u00010\u00028F@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010&\u001a\u0004\b.\u0010\u001e\"\u0004\b/\u00100R$\u0010\n\u001a\u0004\u0018\u00010\u00028F@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010&\u001a\u0004\b-\u0010\u001e\"\u0004\b1\u00100R*\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b2\u00103\u0012\u0004\b7\u0010)\u001a\u0004\b2\u00104\"\u0004\b5\u00106R*\u0010\r\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u001c\u00103\u0012\u0004\b9\u0010)\u001a\u0004\b*\u00104\"\u0004\b8\u00106¨\u0006;"}, d2 = {"Lcom/kakao/talk/bubble/leverage/model/component/TitleDesc;", "LTm/b;", "", "titleParam", "descriptionParam", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "", "seen0", "title", "description", "Lcom/kakao/talk/bubble/leverage/model/component/TextAttribute;", "titleAttr", "descAttr", "LQy0/T0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/kakao/talk/bubble/leverage/model/component/TextAttribute;Lcom/kakao/talk/bubble/leverage/model/component/TextAttribute;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "g", "(Lcom/kakao/talk/bubble/leverage/model/component/TitleDesc;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "", "isValid", "()Z", "f", "a", "()Ljava/lang/String;", "toString", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTitleParam", "getTitleParam$annotations", "()V", "b", "getDescriptionParam", "getDescriptionParam$annotations", "c", "d", "setTitle", "(Ljava/lang/String;)V", "setDescription", "e", "Lcom/kakao/talk/bubble/leverage/model/component/TextAttribute;", "()Lcom/kakao/talk/bubble/leverage/model/component/TextAttribute;", "setTitleAttr", "(Lcom/kakao/talk/bubble/leverage/model/component/TextAttribute;)V", "getTitleAttr$annotations", "setDescAttr", "getDescAttr$annotations", "Companion", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class TitleDesc implements b {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int g = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final String titleParam;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final String descriptionParam;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public String title;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public String description;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public TextAttribute titleAttr;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public TextAttribute descAttr;

    /* JADX INFO: compiled from: TitleDesc.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/bubble/leverage/model/component/TitleDesc$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/bubble/leverage/model/component/TitleDesc;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<TitleDesc> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: TitleDesc.kt */
    @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakao/talk/bubble/leverage/model/component/TitleDesc.$serializer", "LQy0/N;", "Lcom/kakao/talk/bubble/leverage/model/component/TitleDesc;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/bubble/leverage/model/component/TitleDesc;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/bubble/leverage/model/component/TitleDesc;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Deprecated
    public /* synthetic */ class a implements N<TitleDesc> {
        public static final a a;
        public static final int b;
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            a = aVar;
            b = 8;
            J0 j0 = new J0("com.kakao.talk.bubble.leverage.model.component.TitleDesc", aVar, 6);
            j0.p("T", true);
            j0.p("D", true);
            j0.p("title", true);
            j0.p("description", true);
            j0.p("TAT", true);
            j0.p("TAD", true);
            descriptor = j0;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final TitleDesc deserialize(Decoder decoder) throws UnknownFieldException {
            int i;
            String str;
            String str2;
            String str3;
            String str4;
            TextAttribute textAttribute;
            TextAttribute textAttribute2;
            Intrinsics.j(decoder, "decoder");
            SerialDescriptor serialDescriptor = descriptor;
            c cVarB = decoder.b(serialDescriptor);
            int i2 = 5;
            String str5 = null;
            if (cVarB.i()) {
                Y0 y0 = Y0.a;
                String str6 = (String) cVarB.y(serialDescriptor, 0, y0, (Object) null);
                String str7 = (String) cVarB.y(serialDescriptor, 1, y0, (Object) null);
                String str8 = (String) cVarB.y(serialDescriptor, 2, y0, (Object) null);
                String str9 = (String) cVarB.y(serialDescriptor, 3, y0, (Object) null);
                TextAttribute.a aVar = TextAttribute.a.a;
                TextAttribute textAttribute3 = (TextAttribute) cVarB.y(serialDescriptor, 4, aVar, (Object) null);
                str4 = str9;
                textAttribute2 = (TextAttribute) cVarB.y(serialDescriptor, 5, aVar, (Object) null);
                i = 63;
                textAttribute = textAttribute3;
                str3 = str8;
                str2 = str7;
                str = str6;
            } else {
                boolean z = true;
                int i3 = 0;
                String str10 = null;
                String str11 = null;
                String str12 = null;
                TextAttribute textAttribute4 = null;
                TextAttribute textAttribute5 = null;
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
                            str10 = (String) cVarB.y(serialDescriptor, 1, Y0.a, str10);
                            i3 |= 2;
                            break;
                        case 2:
                            str11 = (String) cVarB.y(serialDescriptor, 2, Y0.a, str11);
                            i3 |= 4;
                            break;
                        case 3:
                            str12 = (String) cVarB.y(serialDescriptor, 3, Y0.a, str12);
                            i3 |= 8;
                            break;
                        case 4:
                            textAttribute4 = (TextAttribute) cVarB.y(serialDescriptor, 4, TextAttribute.a.a, textAttribute4);
                            i3 |= 16;
                            break;
                        case 5:
                            textAttribute5 = (TextAttribute) cVarB.y(serialDescriptor, i2, TextAttribute.a.a, textAttribute5);
                            i3 |= 32;
                            break;
                        default:
                            throw new UnknownFieldException(iU);
                    }
                }
                i = i3;
                str = str5;
                str2 = str10;
                str3 = str11;
                str4 = str12;
                textAttribute = textAttribute4;
                textAttribute2 = textAttribute5;
            }
            cVarB.c(serialDescriptor);
            return new TitleDesc(i, str, str2, str3, str4, textAttribute, textAttribute2, null);
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final void serialize(Encoder encoder, TitleDesc value) {
            Intrinsics.j(encoder, "encoder");
            Intrinsics.j(value, "value");
            SerialDescriptor serialDescriptor = descriptor;
            d dVarB = encoder.b(serialDescriptor);
            TitleDesc.g(value, dVarB, serialDescriptor);
            dVarB.c(serialDescriptor);
        }

        public final KSerializer<?>[] childSerializers() {
            Y0 y0 = Y0.a;
            KSerializer<?> kSerializerU = Ny0.a.u(y0);
            KSerializer<?> kSerializerU2 = Ny0.a.u(y0);
            KSerializer<?> kSerializerU3 = Ny0.a.u(y0);
            KSerializer<?> kSerializerU4 = Ny0.a.u(y0);
            TextAttribute.a aVar = TextAttribute.a.a;
            return new KSerializer[]{kSerializerU, kSerializerU2, kSerializerU3, kSerializerU4, Ny0.a.u(aVar), Ny0.a.u(aVar)};
        }

        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public TitleDesc() {
        String str = null;
        this(str, str, 3, str);
    }

    @JvmStatic
    public static final /* synthetic */ void g(TitleDesc self, d output, SerialDescriptor serialDesc) {
        if (output.o(serialDesc, 0) || self.titleParam != null) {
            output.z(serialDesc, 0, Y0.a, self.titleParam);
        }
        if (output.o(serialDesc, 1) || self.descriptionParam != null) {
            output.z(serialDesc, 1, Y0.a, self.descriptionParam);
        }
        if (output.o(serialDesc, 2) || !Intrinsics.e(self.d(), self.titleParam)) {
            output.z(serialDesc, 2, Y0.a, self.d());
        }
        if (output.o(serialDesc, 3) || !Intrinsics.e(self.c(), self.descriptionParam)) {
            output.z(serialDesc, 3, Y0.a, self.c());
        }
        if (output.o(serialDesc, 4) || self.titleAttr != null) {
            output.z(serialDesc, 4, TextAttribute.a.a, self.titleAttr);
        }
        if (!output.o(serialDesc, 5) && self.descAttr == null) {
            return;
        }
        output.z(serialDesc, 5, TextAttribute.a.a, self.descAttr);
    }

    public final String a() {
        StringBuilder sb = new StringBuilder();
        String strD = d();
        if (strD != null) {
            sb.append(strD);
        }
        String strC = c();
        if (strC != null) {
            if (d() != null) {
                sb.append(" ");
            }
            sb.append(strC);
        }
        String string = sb.toString();
        Intrinsics.i(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final TextAttribute getDescAttr() {
        return this.descAttr;
    }

    public final String c() {
        String str;
        String str2 = this.description;
        if (str2 == null || StringsKt__StringsKt.z0(str2) || (str = this.description) == null) {
            return null;
        }
        return StringsKt__StringsKt.K1(str).toString();
    }

    public final String d() {
        String str;
        String str2 = this.title;
        if (str2 == null || StringsKt__StringsKt.z0(str2) || (str = this.title) == null) {
            return null;
        }
        return StringsKt__StringsKt.K1(str).toString();
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final TextAttribute getTitleAttr() {
        return this.titleAttr;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TitleDesc)) {
            return false;
        }
        TitleDesc titleDesc = (TitleDesc) other;
        return Intrinsics.e(this.titleParam, titleDesc.titleParam) && Intrinsics.e(this.descriptionParam, titleDesc.descriptionParam);
    }

    public final boolean f() {
        String strC;
        String strD = d();
        return (strD == null || strD.length() == 0 || (strC = c()) == null || StringsKt__StringsKt.z0(strC)) ? false : true;
    }

    public int hashCode() {
        String str = this.titleParam;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.descriptionParam;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    @Override // Tm.b
    public boolean isValid() {
        String strD = d();
        if (strD != null && !StringsKt__StringsKt.z0(strD)) {
            return true;
        }
        String strC = c();
        return (strC == null || StringsKt__StringsKt.z0(strC)) ? false : true;
    }

    public String toString() {
        return "TitleDesc(titleParam=" + this.titleParam + ", descriptionParam=" + this.descriptionParam + ")";
    }

    public /* synthetic */ TitleDesc(int i, String str, String str2, String str3, String str4, TextAttribute textAttribute, TextAttribute textAttribute2, T0 t0) {
        if ((i & 1) == 0) {
            this.titleParam = null;
        } else {
            this.titleParam = str;
        }
        if ((i & 2) == 0) {
            this.descriptionParam = null;
        } else {
            this.descriptionParam = str2;
        }
        if ((i & 4) == 0) {
            this.title = this.titleParam;
        } else {
            this.title = str3;
        }
        if ((i & 8) == 0) {
            this.description = this.descriptionParam;
        } else {
            this.description = str4;
        }
        if ((i & 16) == 0) {
            this.titleAttr = null;
        } else {
            this.titleAttr = textAttribute;
        }
        if ((i & 32) == 0) {
            this.descAttr = null;
        } else {
            this.descAttr = textAttribute2;
        }
    }

    public TitleDesc(String str, String str2) {
        this.titleParam = str;
        this.descriptionParam = str2;
        this.title = str;
        this.description = str2;
    }

    public /* synthetic */ TitleDesc(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2);
    }
}
