package com.kakao.talk.bubble.leverage.model.component;

import My0.o;
import Py0.c;
import Py0.d;
import Qy0.J0;
import Qy0.N;
import Qy0.T0;
import Qy0.Y0;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: AlimtalkHeader.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0087\b\u0018\u0000 .2\u00020\u0001:\u0002 .B+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007B9\b\u0010\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0006\u0010\fJ'\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001e\u001a\u00020\u001a2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\u001e\u0010\u001fR\"\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b \u0010!\u0012\u0004\b#\u0010$\u001a\u0004\b\"\u0010\u0016R\"\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b%\u0010!\u0012\u0004\b'\u0010$\u001a\u0004\b&\u0010\u0016R\"\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b(\u0010!\u0012\u0004\b*\u0010$\u001a\u0004\b)\u0010\u0016R\u0013\u0010+\u001a\u0004\u0018\u00010\u00028F¢\u0006\u0006\u001a\u0004\b%\u0010\u0016R\u0013\u0010,\u001a\u0004\u0018\u00010\u00028F¢\u0006\u0006\u001a\u0004\b(\u0010\u0016R\u0013\u0010-\u001a\u0004\u0018\u00010\u00028F¢\u0006\u0006\u001a\u0004\b \u0010\u0016¨\u0006/"}, d2 = {"Lcom/kakao/talk/bubble/leverage/model/component/AlimtalkHeader;", "", "", "titleParam", "titleColorParam", "bgColorParam", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "seen0", "LQy0/T0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "e", "(Lcom/kakao/talk/bubble/leverage/model/component/AlimtalkHeader;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "hexColor", "d", "(Ljava/lang/String;)Z", "a", "Ljava/lang/String;", "getTitleParam", "getTitleParam$annotations", "()V", "b", "getTitleColorParam", "getTitleColorParam$annotations", "c", "getBgColorParam", "getBgColorParam$annotations", "title", "titleColor", "bgColor", "Companion", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final /* data */ class AlimtalkHeader {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final String titleParam;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final String titleColorParam;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final String bgColorParam;

    /* JADX INFO: compiled from: AlimtalkHeader.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/bubble/leverage/model/component/AlimtalkHeader$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/bubble/leverage/model/component/AlimtalkHeader;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<AlimtalkHeader> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: AlimtalkHeader.kt */
    @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakao/talk/bubble/leverage/model/component/AlimtalkHeader.$serializer", "LQy0/N;", "Lcom/kakao/talk/bubble/leverage/model/component/AlimtalkHeader;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/bubble/leverage/model/component/AlimtalkHeader;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/bubble/leverage/model/component/AlimtalkHeader;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Deprecated
    public /* synthetic */ class a implements N<AlimtalkHeader> {
        public static final a a;
        public static final int b;
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            a = aVar;
            b = 8;
            J0 j0 = new J0("com.kakao.talk.bubble.leverage.model.component.AlimtalkHeader", aVar, 3);
            j0.p("T", true);
            j0.p("TC", true);
            j0.p("BGC", true);
            descriptor = j0;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final AlimtalkHeader deserialize(Decoder decoder) throws UnknownFieldException {
            int i;
            String str;
            String str2;
            String str3;
            Intrinsics.j(decoder, "decoder");
            SerialDescriptor serialDescriptor = descriptor;
            c cVarB = decoder.b(serialDescriptor);
            String str4 = null;
            if (cVarB.i()) {
                Y0 y0 = Y0.a;
                String str5 = (String) cVarB.y(serialDescriptor, 0, y0, (Object) null);
                String str6 = (String) cVarB.y(serialDescriptor, 1, y0, (Object) null);
                str3 = (String) cVarB.y(serialDescriptor, 2, y0, (Object) null);
                i = 7;
                str2 = str6;
                str = str5;
            } else {
                boolean z = true;
                int i2 = 0;
                String str7 = null;
                String str8 = null;
                while (z) {
                    int iU = cVarB.u(serialDescriptor);
                    if (iU == -1) {
                        z = false;
                    } else if (iU == 0) {
                        str4 = (String) cVarB.y(serialDescriptor, 0, Y0.a, str4);
                        i2 |= 1;
                    } else if (iU == 1) {
                        str7 = (String) cVarB.y(serialDescriptor, 1, Y0.a, str7);
                        i2 |= 2;
                    } else {
                        if (iU != 2) {
                            throw new UnknownFieldException(iU);
                        }
                        str8 = (String) cVarB.y(serialDescriptor, 2, Y0.a, str8);
                        i2 |= 4;
                    }
                }
                i = i2;
                str = str4;
                str2 = str7;
                str3 = str8;
            }
            cVarB.c(serialDescriptor);
            return new AlimtalkHeader(i, str, str2, str3, (T0) null);
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final void serialize(Encoder encoder, AlimtalkHeader value) {
            Intrinsics.j(encoder, "encoder");
            Intrinsics.j(value, "value");
            SerialDescriptor serialDescriptor = descriptor;
            d dVarB = encoder.b(serialDescriptor);
            AlimtalkHeader.e(value, dVarB, serialDescriptor);
            dVarB.c(serialDescriptor);
        }

        public final KSerializer<?>[] childSerializers() {
            Y0 y0 = Y0.a;
            return new KSerializer[]{Ny0.a.u(y0), Ny0.a.u(y0), Ny0.a.u(y0)};
        }

        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }
    }

    public AlimtalkHeader() {
        this((String) null, (String) null, (String) null, 7, (DefaultConstructorMarker) null);
    }

    @JvmStatic
    public static final /* synthetic */ void e(AlimtalkHeader self, d output, SerialDescriptor serialDesc) {
        if (output.o(serialDesc, 0) || self.titleParam != null) {
            output.z(serialDesc, 0, Y0.a, self.titleParam);
        }
        if (output.o(serialDesc, 1) || self.titleColorParam != null) {
            output.z(serialDesc, 1, Y0.a, self.titleColorParam);
        }
        if (!output.o(serialDesc, 2) && self.bgColorParam == null) {
            return;
        }
        output.z(serialDesc, 2, Y0.a, self.bgColorParam);
    }

    public final String a() {
        String str = this.bgColorParam;
        if (str != null) {
            if (!d(str)) {
                str = null;
            }
            if (str != null) {
                return "#" + str;
            }
        }
        return null;
    }

    public final String b() {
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

    public final String c() {
        String str = this.titleColorParam;
        if (str != null) {
            if (!d(str)) {
                str = null;
            }
            if (str != null) {
                return "#" + str;
            }
        }
        return null;
    }

    public final boolean d(String hexColor) {
        if (hexColor != null) {
            return new Regex("^([A-Fa-f0-9]{6})$").j(hexColor);
        }
        return false;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AlimtalkHeader)) {
            return false;
        }
        AlimtalkHeader alimtalkHeader = (AlimtalkHeader) other;
        return Intrinsics.e(this.titleParam, alimtalkHeader.titleParam) && Intrinsics.e(this.titleColorParam, alimtalkHeader.titleColorParam) && Intrinsics.e(this.bgColorParam, alimtalkHeader.bgColorParam);
    }

    public int hashCode() {
        String str = this.titleParam;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.titleColorParam;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.bgColorParam;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "AlimtalkHeader(titleParam=" + this.titleParam + ", titleColorParam=" + this.titleColorParam + ", bgColorParam=" + this.bgColorParam + ")";
    }

    public /* synthetic */ AlimtalkHeader(int i, String str, String str2, String str3, T0 t0) {
        if ((i & 1) == 0) {
            this.titleParam = null;
        } else {
            this.titleParam = str;
        }
        if ((i & 2) == 0) {
            this.titleColorParam = null;
        } else {
            this.titleColorParam = str2;
        }
        if ((i & 4) == 0) {
            this.bgColorParam = null;
        } else {
            this.bgColorParam = str3;
        }
    }

    public AlimtalkHeader(String str, String str2, String str3) {
        this.titleParam = str;
        this.titleColorParam = str2;
        this.bgColorParam = str3;
    }

    public /* synthetic */ AlimtalkHeader(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3);
    }
}
