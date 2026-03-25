package com.kakao.talk.bubble.plusleverage.model.component;

import My0.o;
import Py0.c;
import Qy0.J0;
import Qy0.N;
import Qy0.T0;
import Qy0.Y0;
import en.d;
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

/* JADX INFO: compiled from: PlusTitleDesc.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u0011\b\u0087\b\u0018\u0000 -2\u00020\u0001:\u0002!-B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006BC\b\u0010\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0005\u0010\rJ'\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001f\u001a\u00020\u00162\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dHÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\"\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b!\u0010\"\u0012\u0004\b$\u0010%\u001a\u0004\b#\u0010\u001aR\"\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b&\u0010\"\u0012\u0004\b(\u0010%\u001a\u0004\b'\u0010\u001aR$\u0010\t\u001a\u0004\u0018\u00010\u00028F@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\"\u001a\u0004\b&\u0010\u001a\"\u0004\b)\u0010*R$\u0010\n\u001a\u0004\u0018\u00010\u00028F@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010\"\u001a\u0004\b!\u0010\u001a\"\u0004\b,\u0010*¨\u0006."}, d2 = {"Lcom/kakao/talk/bubble/plusleverage/model/component/PlusTitleDesc;", "Len/d;", "", "titleParam", "descriptionParam", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "", "seen0", "title", "description", "LQy0/T0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "c", "(Lcom/kakao/talk/bubble/plusleverage/model/component/PlusTitleDesc;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "", "isValid", "()Z", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getTitleParam", "getTitleParam$annotations", "()V", "b", "getDescriptionParam", "getDescriptionParam$annotations", "setTitle", "(Ljava/lang/String;)V", "d", "setDescription", "Companion", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PlusTitleDesc implements d {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int e = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final String titleParam;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final String descriptionParam;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public String title;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public String description;

    /* JADX INFO: compiled from: PlusTitleDesc.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/bubble/plusleverage/model/component/PlusTitleDesc$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusTitleDesc;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<PlusTitleDesc> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: PlusTitleDesc.kt */
    @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakao/talk/bubble/plusleverage/model/component/PlusTitleDesc.$serializer", "LQy0/N;", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusTitleDesc;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/bubble/plusleverage/model/component/PlusTitleDesc;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/bubble/plusleverage/model/component/PlusTitleDesc;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Deprecated
    public /* synthetic */ class a implements N<PlusTitleDesc> {
        public static final a a;
        public static final int b;
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            a = aVar;
            b = 8;
            J0 j0 = new J0("com.kakao.talk.bubble.plusleverage.model.component.PlusTitleDesc", aVar, 4);
            j0.p("T", true);
            j0.p("D", true);
            j0.p("title", true);
            j0.p("description", true);
            descriptor = j0;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final PlusTitleDesc deserialize(Decoder decoder) throws UnknownFieldException {
            int i;
            String str;
            String str2;
            String str3;
            String str4;
            Intrinsics.j(decoder, "decoder");
            SerialDescriptor serialDescriptor = descriptor;
            c cVarB = decoder.b(serialDescriptor);
            String str5 = null;
            if (cVarB.i()) {
                Y0 y0 = Y0.a;
                String str6 = (String) cVarB.y(serialDescriptor, 0, y0, (Object) null);
                String str7 = (String) cVarB.y(serialDescriptor, 1, y0, (Object) null);
                String str8 = (String) cVarB.y(serialDescriptor, 2, y0, (Object) null);
                str4 = (String) cVarB.y(serialDescriptor, 3, y0, (Object) null);
                i = 15;
                str3 = str8;
                str2 = str7;
                str = str6;
            } else {
                boolean z = true;
                int i2 = 0;
                String str9 = null;
                String str10 = null;
                String str11 = null;
                while (z) {
                    int iU = cVarB.u(serialDescriptor);
                    if (iU == -1) {
                        z = false;
                    } else if (iU == 0) {
                        str5 = (String) cVarB.y(serialDescriptor, 0, Y0.a, str5);
                        i2 |= 1;
                    } else if (iU == 1) {
                        str9 = (String) cVarB.y(serialDescriptor, 1, Y0.a, str9);
                        i2 |= 2;
                    } else if (iU == 2) {
                        str10 = (String) cVarB.y(serialDescriptor, 2, Y0.a, str10);
                        i2 |= 4;
                    } else {
                        if (iU != 3) {
                            throw new UnknownFieldException(iU);
                        }
                        str11 = (String) cVarB.y(serialDescriptor, 3, Y0.a, str11);
                        i2 |= 8;
                    }
                }
                i = i2;
                str = str5;
                str2 = str9;
                str3 = str10;
                str4 = str11;
            }
            cVarB.c(serialDescriptor);
            return new PlusTitleDesc(i, str, str2, str3, str4, null);
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final void serialize(Encoder encoder, PlusTitleDesc value) {
            Intrinsics.j(encoder, "encoder");
            Intrinsics.j(value, "value");
            SerialDescriptor serialDescriptor = descriptor;
            Py0.d dVarB = encoder.b(serialDescriptor);
            PlusTitleDesc.c(value, dVarB, serialDescriptor);
            dVarB.c(serialDescriptor);
        }

        public final KSerializer<?>[] childSerializers() {
            Y0 y0 = Y0.a;
            return new KSerializer[]{Ny0.a.u(y0), Ny0.a.u(y0), Ny0.a.u(y0), Ny0.a.u(y0)};
        }

        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public PlusTitleDesc() {
        String str = null;
        this(str, str, 3, str);
    }

    @JvmStatic
    public static final /* synthetic */ void c(PlusTitleDesc self, Py0.d output, SerialDescriptor serialDesc) {
        if (output.o(serialDesc, 0) || self.titleParam != null) {
            output.z(serialDesc, 0, Y0.a, self.titleParam);
        }
        if (output.o(serialDesc, 1) || self.descriptionParam != null) {
            output.z(serialDesc, 1, Y0.a, self.descriptionParam);
        }
        if (output.o(serialDesc, 2) || !Intrinsics.e(self.b(), self.titleParam)) {
            output.z(serialDesc, 2, Y0.a, self.b());
        }
        if (!output.o(serialDesc, 3) && Intrinsics.e(self.a(), self.descriptionParam)) {
            return;
        }
        output.z(serialDesc, 3, Y0.a, self.a());
    }

    public final String a() {
        String str;
        String str2 = this.description;
        if (str2 == null || StringsKt__StringsKt.z0(str2) || (str = this.description) == null) {
            return null;
        }
        return StringsKt__StringsKt.K1(str).toString();
    }

    public final String b() {
        String str;
        String str2 = this.title;
        if (str2 == null || StringsKt__StringsKt.z0(str2) || (str = this.title) == null) {
            return null;
        }
        return StringsKt__StringsKt.K1(str).toString();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlusTitleDesc)) {
            return false;
        }
        PlusTitleDesc plusTitleDesc = (PlusTitleDesc) other;
        return Intrinsics.e(this.titleParam, plusTitleDesc.titleParam) && Intrinsics.e(this.descriptionParam, plusTitleDesc.descriptionParam);
    }

    public int hashCode() {
        String str = this.titleParam;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.descriptionParam;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    @Override // en.d
    public boolean isValid() {
        String strB = b();
        if (strB != null && !StringsKt__StringsKt.z0(strB)) {
            return true;
        }
        String strA = a();
        return (strA == null || StringsKt__StringsKt.z0(strA)) ? false : true;
    }

    public String toString() {
        return "PlusTitleDesc(titleParam=" + this.titleParam + ", descriptionParam=" + this.descriptionParam + ")";
    }

    public /* synthetic */ PlusTitleDesc(int i, String str, String str2, String str3, String str4, T0 t0) {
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
    }

    public PlusTitleDesc(String str, String str2) {
        this.titleParam = str;
        this.descriptionParam = str2;
        this.title = str;
        this.description = str2;
    }

    public /* synthetic */ PlusTitleDesc(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2);
    }
}
