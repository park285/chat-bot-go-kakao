package com.kakao.talk.bubble.leverage.model.component;

import My0.o;
import Py0.c;
import Py0.d;
import Qy0.J0;
import Qy0.N;
import Qy0.T0;
import Qy0.i;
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

/* JADX INFO: compiled from: TextAttribute.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0014\b\u0087\b\u0018\u0000 )2\u00020\u0001:\u0002\u001e)B7\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bBC\b\u0010\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0007\u0010\rJ'\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001c\u001a\u00020\u00022\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\"\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u0012\u0004\b!\u0010\"\u001a\u0004\b\u001e\u0010 R\"\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b#\u0010\u001f\u0012\u0004\b$\u0010\"\u001a\u0004\b#\u0010 R\"\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b%\u0010\u001f\u0012\u0004\b'\u0010\"\u001a\u0004\b&\u0010 R\"\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b&\u0010\u001f\u0012\u0004\b(\u0010\"\u001a\u0004\b%\u0010 ¨\u0006*"}, d2 = {"Lcom/kakao/talk/bubble/leverage/model/component/TextAttribute;", "", "", "bold", "italic", "underline", "strikeThrough", "<init>", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "", "seen0", "LQy0/T0;", "serializationConstructorMarker", "(ILjava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "e", "(Lcom/kakao/talk/bubble/leverage/model/component/TextAttribute;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "getBold$annotations", "()V", "b", "getItalic$annotations", "c", "d", "getUnderline$annotations", "getStrikeThrough$annotations", "Companion", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class TextAttribute {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Boolean bold;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Boolean italic;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Boolean underline;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Boolean strikeThrough;

    /* JADX INFO: compiled from: TextAttribute.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/bubble/leverage/model/component/TextAttribute$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/bubble/leverage/model/component/TextAttribute;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<TextAttribute> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: TextAttribute.kt */
    @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakao/talk/bubble/leverage/model/component/TextAttribute.$serializer", "LQy0/N;", "Lcom/kakao/talk/bubble/leverage/model/component/TextAttribute;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/bubble/leverage/model/component/TextAttribute;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/bubble/leverage/model/component/TextAttribute;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Deprecated
    public /* synthetic */ class a implements N<TextAttribute> {
        public static final a a;
        public static final int b;
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            a = aVar;
            b = 8;
            J0 j0 = new J0("com.kakao.talk.bubble.leverage.model.component.TextAttribute", aVar, 4);
            j0.p("BD", true);
            j0.p("IT", true);
            j0.p("UD", true);
            j0.p("ST", true);
            descriptor = j0;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final TextAttribute deserialize(Decoder decoder) throws UnknownFieldException {
            int i;
            Boolean bool;
            Boolean bool2;
            Boolean bool3;
            Boolean bool4;
            Intrinsics.j(decoder, "decoder");
            SerialDescriptor serialDescriptor = descriptor;
            c cVarB = decoder.b(serialDescriptor);
            Boolean bool5 = null;
            if (cVarB.i()) {
                i iVar = i.a;
                Boolean bool6 = (Boolean) cVarB.y(serialDescriptor, 0, iVar, (Object) null);
                Boolean bool7 = (Boolean) cVarB.y(serialDescriptor, 1, iVar, (Object) null);
                Boolean bool8 = (Boolean) cVarB.y(serialDescriptor, 2, iVar, (Object) null);
                bool4 = (Boolean) cVarB.y(serialDescriptor, 3, iVar, (Object) null);
                i = 15;
                bool3 = bool8;
                bool2 = bool7;
                bool = bool6;
            } else {
                boolean z = true;
                int i2 = 0;
                Boolean bool9 = null;
                Boolean bool10 = null;
                Boolean bool11 = null;
                while (z) {
                    int iU = cVarB.u(serialDescriptor);
                    if (iU == -1) {
                        z = false;
                    } else if (iU == 0) {
                        bool5 = (Boolean) cVarB.y(serialDescriptor, 0, i.a, bool5);
                        i2 |= 1;
                    } else if (iU == 1) {
                        bool9 = (Boolean) cVarB.y(serialDescriptor, 1, i.a, bool9);
                        i2 |= 2;
                    } else if (iU == 2) {
                        bool10 = (Boolean) cVarB.y(serialDescriptor, 2, i.a, bool10);
                        i2 |= 4;
                    } else {
                        if (iU != 3) {
                            throw new UnknownFieldException(iU);
                        }
                        bool11 = (Boolean) cVarB.y(serialDescriptor, 3, i.a, bool11);
                        i2 |= 8;
                    }
                }
                i = i2;
                bool = bool5;
                bool2 = bool9;
                bool3 = bool10;
                bool4 = bool11;
            }
            cVarB.c(serialDescriptor);
            return new TextAttribute(i, bool, bool2, bool3, bool4, (T0) null);
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final void serialize(Encoder encoder, TextAttribute value) {
            Intrinsics.j(encoder, "encoder");
            Intrinsics.j(value, "value");
            SerialDescriptor serialDescriptor = descriptor;
            d dVarB = encoder.b(serialDescriptor);
            TextAttribute.e(value, dVarB, serialDescriptor);
            dVarB.c(serialDescriptor);
        }

        public final KSerializer<?>[] childSerializers() {
            i iVar = i.a;
            return new KSerializer[]{Ny0.a.u(iVar), Ny0.a.u(iVar), Ny0.a.u(iVar), Ny0.a.u(iVar)};
        }

        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }
    }

    public TextAttribute() {
        this((Boolean) null, (Boolean) null, (Boolean) null, (Boolean) null, 15, (DefaultConstructorMarker) null);
    }

    @JvmStatic
    public static final /* synthetic */ void e(TextAttribute self, d output, SerialDescriptor serialDesc) {
        if (output.o(serialDesc, 0) || self.bold != null) {
            output.z(serialDesc, 0, i.a, self.bold);
        }
        if (output.o(serialDesc, 1) || self.italic != null) {
            output.z(serialDesc, 1, i.a, self.italic);
        }
        if (output.o(serialDesc, 2) || self.underline != null) {
            output.z(serialDesc, 2, i.a, self.underline);
        }
        if (!output.o(serialDesc, 3) && self.strikeThrough == null) {
            return;
        }
        output.z(serialDesc, 3, i.a, self.strikeThrough);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Boolean getBold() {
        return this.bold;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Boolean getItalic() {
        return this.italic;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Boolean getStrikeThrough() {
        return this.strikeThrough;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Boolean getUnderline() {
        return this.underline;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TextAttribute)) {
            return false;
        }
        TextAttribute textAttribute = (TextAttribute) other;
        return Intrinsics.e(this.bold, textAttribute.bold) && Intrinsics.e(this.italic, textAttribute.italic) && Intrinsics.e(this.underline, textAttribute.underline) && Intrinsics.e(this.strikeThrough, textAttribute.strikeThrough);
    }

    public int hashCode() {
        Boolean bool = this.bold;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.italic;
        int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.underline;
        int iHashCode3 = (iHashCode2 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.strikeThrough;
        return iHashCode3 + (bool4 != null ? bool4.hashCode() : 0);
    }

    public String toString() {
        return "TextAttribute bold: " + this.bold + ", italic: " + this.italic + ", underline: " + this.underline + ", strikeThrough: " + this.strikeThrough;
    }

    public /* synthetic */ TextAttribute(int i, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, T0 t0) {
        if ((i & 1) == 0) {
            this.bold = null;
        } else {
            this.bold = bool;
        }
        if ((i & 2) == 0) {
            this.italic = null;
        } else {
            this.italic = bool2;
        }
        if ((i & 4) == 0) {
            this.underline = null;
        } else {
            this.underline = bool3;
        }
        if ((i & 8) == 0) {
            this.strikeThrough = null;
        } else {
            this.strikeThrough = bool4;
        }
    }

    public TextAttribute(Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4) {
        this.bold = bool;
        this.italic = bool2;
        this.underline = bool3;
        this.strikeThrough = bool4;
    }

    public /* synthetic */ TextAttribute(Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : bool, (i & 2) != 0 ? null : bool2, (i & 4) != 0 ? null : bool3, (i & 8) != 0 ? null : bool4);
    }
}
