package com.kakao.talk.bubble.leverage.model.component;

import My0.o;
import Py0.c;
import Py0.d;
import Qy0.J0;
import Qy0.N;
import Qy0.T0;
import Qy0.i;
import Tm.b;
import com.kakao.talk.bubble.leverage.model.component.Link;
import com.kakao.talk.bubble.leverage.model.component.Style;
import com.kakao.talk.bubble.leverage.model.component.TitleDesc;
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

/* JADX INFO: compiled from: TextItem.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\"\b\u0087\b\u0018\u0000 B2\u00020\u0001:\u0002%BB7\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bBC\b\u0010\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\n\u0010\u0010J'\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\u0006¢\u0006\u0004\b\u001b\u0010\u001aJ\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010#\u001a\u00020\u00062\b\u0010\"\u001a\u0004\u0018\u00010!HÖ\u0003¢\u0006\u0004\b#\u0010$R*\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b%\u0010&\u0012\u0004\b+\u0010,\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R*\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b-\u0010.\u0012\u0004\b2\u0010,\u001a\u0004\b-\u0010/\"\u0004\b0\u00101R*\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b3\u00104\u0012\u0004\b9\u0010,\u001a\u0004\b5\u00106\"\u0004\b7\u00108R*\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b:\u0010;\u0012\u0004\b?\u0010,\u001a\u0004\b3\u0010<\"\u0004\b=\u0010>R\u0013\u0010@\u001a\u0004\u0018\u00010\u001c8F¢\u0006\u0006\u001a\u0004\b:\u0010\u001eR\u0013\u0010A\u001a\u0004\u0018\u00010\u001c8F¢\u0006\u0006\u001a\u0004\b%\u0010\u001e¨\u0006C"}, d2 = {"Lcom/kakao/talk/bubble/leverage/model/component/TextItem;", "LTm/b;", "Lcom/kakao/talk/bubble/leverage/model/component/TitleDesc;", "titleDesc", "Lcom/kakao/talk/bubble/leverage/model/component/Link;", "link", "", "fullText", "Lcom/kakao/talk/bubble/leverage/model/component/Style;", "style", "<init>", "(Lcom/kakao/talk/bubble/leverage/model/component/TitleDesc;Lcom/kakao/talk/bubble/leverage/model/component/Link;Ljava/lang/Boolean;Lcom/kakao/talk/bubble/leverage/model/component/Style;)V", "", "seen0", "LQy0/T0;", "serializationConstructorMarker", "(ILcom/kakao/talk/bubble/leverage/model/component/TitleDesc;Lcom/kakao/talk/bubble/leverage/model/component/Link;Ljava/lang/Boolean;Lcom/kakao/talk/bubble/leverage/model/component/Style;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "g", "(Lcom/kakao/talk/bubble/leverage/model/component/TextItem;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "isValid", "()Z", "f", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/kakao/talk/bubble/leverage/model/component/TitleDesc;", "e", "()Lcom/kakao/talk/bubble/leverage/model/component/TitleDesc;", "setTitleDesc", "(Lcom/kakao/talk/bubble/leverage/model/component/TitleDesc;)V", "getTitleDesc$annotations", "()V", "b", "Lcom/kakao/talk/bubble/leverage/model/component/Link;", "()Lcom/kakao/talk/bubble/leverage/model/component/Link;", "setLink", "(Lcom/kakao/talk/bubble/leverage/model/component/Link;)V", "getLink$annotations", "c", "Ljava/lang/Boolean;", "getFullText", "()Ljava/lang/Boolean;", "setFullText", "(Ljava/lang/Boolean;)V", "getFullText$annotations", "d", "Lcom/kakao/talk/bubble/leverage/model/component/Style;", "()Lcom/kakao/talk/bubble/leverage/model/component/Style;", "setStyle", "(Lcom/kakao/talk/bubble/leverage/model/component/Style;)V", "getStyle$annotations", "title", "description", "Companion", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class TextItem implements b {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int e = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public TitleDesc titleDesc;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public Link link;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public Boolean fullText;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public Style style;

    /* JADX INFO: compiled from: TextItem.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/bubble/leverage/model/component/TextItem$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/bubble/leverage/model/component/TextItem;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<TextItem> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: TextItem.kt */
    @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakao/talk/bubble/leverage/model/component/TextItem.$serializer", "LQy0/N;", "Lcom/kakao/talk/bubble/leverage/model/component/TextItem;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/bubble/leverage/model/component/TextItem;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/bubble/leverage/model/component/TextItem;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Deprecated
    public /* synthetic */ class a implements N<TextItem> {
        public static final a a;
        public static final int b;
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            a = aVar;
            b = 8;
            J0 j0 = new J0("com.kakao.talk.bubble.leverage.model.component.TextItem", aVar, 4);
            j0.p("TD", true);
            j0.p("L", true);
            j0.p("FT", true);
            j0.p("ST", true);
            descriptor = j0;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final TextItem deserialize(Decoder decoder) throws UnknownFieldException {
            int i;
            TitleDesc titleDesc;
            Link link;
            Boolean bool;
            Style style;
            Intrinsics.j(decoder, "decoder");
            SerialDescriptor serialDescriptor = descriptor;
            c cVarB = decoder.b(serialDescriptor);
            TitleDesc titleDesc2 = null;
            if (cVarB.i()) {
                TitleDesc titleDesc3 = (TitleDesc) cVarB.y(serialDescriptor, 0, TitleDesc.a.a, (Object) null);
                Link link2 = (Link) cVarB.y(serialDescriptor, 1, Link.a.a, (Object) null);
                Boolean bool2 = (Boolean) cVarB.y(serialDescriptor, 2, i.a, (Object) null);
                titleDesc = titleDesc3;
                style = (Style) cVarB.y(serialDescriptor, 3, Style.a.a, (Object) null);
                bool = bool2;
                link = link2;
                i = 15;
            } else {
                boolean z = true;
                int i2 = 0;
                Link link3 = null;
                Boolean bool3 = null;
                Style style2 = null;
                while (z) {
                    int iU = cVarB.u(serialDescriptor);
                    if (iU == -1) {
                        z = false;
                    } else if (iU == 0) {
                        titleDesc2 = (TitleDesc) cVarB.y(serialDescriptor, 0, TitleDesc.a.a, titleDesc2);
                        i2 |= 1;
                    } else if (iU == 1) {
                        link3 = (Link) cVarB.y(serialDescriptor, 1, Link.a.a, link3);
                        i2 |= 2;
                    } else if (iU == 2) {
                        bool3 = (Boolean) cVarB.y(serialDescriptor, 2, i.a, bool3);
                        i2 |= 4;
                    } else {
                        if (iU != 3) {
                            throw new UnknownFieldException(iU);
                        }
                        style2 = (Style) cVarB.y(serialDescriptor, 3, Style.a.a, style2);
                        i2 |= 8;
                    }
                }
                i = i2;
                titleDesc = titleDesc2;
                link = link3;
                bool = bool3;
                style = style2;
            }
            cVarB.c(serialDescriptor);
            return new TextItem(i, titleDesc, link, bool, style, (T0) null);
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final void serialize(Encoder encoder, TextItem value) {
            Intrinsics.j(encoder, "encoder");
            Intrinsics.j(value, "value");
            SerialDescriptor serialDescriptor = descriptor;
            d dVarB = encoder.b(serialDescriptor);
            TextItem.g(value, dVarB, serialDescriptor);
            dVarB.c(serialDescriptor);
        }

        public final KSerializer<?>[] childSerializers() {
            return new KSerializer[]{Ny0.a.u(TitleDesc.a.a), Ny0.a.u(Link.a.a), Ny0.a.u(i.a), Ny0.a.u(Style.a.a)};
        }

        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }
    }

    public TextItem() {
        this((TitleDesc) null, (Link) null, (Boolean) null, (Style) null, 15, (DefaultConstructorMarker) null);
    }

    @JvmStatic
    public static final /* synthetic */ void g(TextItem self, d output, SerialDescriptor serialDesc) {
        if (output.o(serialDesc, 0) || self.titleDesc != null) {
            output.z(serialDesc, 0, TitleDesc.a.a, self.titleDesc);
        }
        if (output.o(serialDesc, 1) || self.link != null) {
            output.z(serialDesc, 1, Link.a.a, self.link);
        }
        if (output.o(serialDesc, 2) || self.fullText != null) {
            output.z(serialDesc, 2, i.a, self.fullText);
        }
        if (!output.o(serialDesc, 3) && self.style == null) {
            return;
        }
        output.z(serialDesc, 3, Style.a.a, self.style);
    }

    public final String a() {
        TitleDesc titleDesc = this.titleDesc;
        if (titleDesc != null) {
            return titleDesc.c();
        }
        return null;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Link getLink() {
        return this.link;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Style getStyle() {
        return this.style;
    }

    public final String d() {
        TitleDesc titleDesc = this.titleDesc;
        if (titleDesc != null) {
            return titleDesc.d();
        }
        return null;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final TitleDesc getTitleDesc() {
        return this.titleDesc;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TextItem)) {
            return false;
        }
        TextItem textItem = (TextItem) other;
        return Intrinsics.e(this.titleDesc, textItem.titleDesc) && Intrinsics.e(this.link, textItem.link) && Intrinsics.e(this.fullText, textItem.fullText) && Intrinsics.e(this.style, textItem.style);
    }

    public final boolean f() {
        return Intrinsics.e(this.fullText, Boolean.TRUE);
    }

    public int hashCode() {
        TitleDesc titleDesc = this.titleDesc;
        int iHashCode = (titleDesc == null ? 0 : titleDesc.hashCode()) * 31;
        Link link = this.link;
        int iHashCode2 = (iHashCode + (link == null ? 0 : link.hashCode())) * 31;
        Boolean bool = this.fullText;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        Style style = this.style;
        return iHashCode3 + (style != null ? style.hashCode() : 0);
    }

    @Override // Tm.b
    public boolean isValid() {
        TitleDesc titleDesc = this.titleDesc;
        if (titleDesc != null) {
            return titleDesc.isValid();
        }
        return false;
    }

    public String toString() {
        return "TextItem(titleDesc=" + this.titleDesc + ", link=" + this.link + ", fullText=" + this.fullText + ", style=" + this.style + ")";
    }

    public /* synthetic */ TextItem(int i, TitleDesc titleDesc, Link link, Boolean bool, Style style, T0 t0) {
        if ((i & 1) == 0) {
            this.titleDesc = null;
        } else {
            this.titleDesc = titleDesc;
        }
        if ((i & 2) == 0) {
            this.link = null;
        } else {
            this.link = link;
        }
        if ((i & 4) == 0) {
            this.fullText = null;
        } else {
            this.fullText = bool;
        }
        if ((i & 8) == 0) {
            this.style = null;
        } else {
            this.style = style;
        }
    }

    public TextItem(TitleDesc titleDesc, Link link, Boolean bool, Style style) {
        this.titleDesc = titleDesc;
        this.link = link;
        this.fullText = bool;
        this.style = style;
    }

    public /* synthetic */ TextItem(TitleDesc titleDesc, Link link, Boolean bool, Style style, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : titleDesc, (i & 2) != 0 ? null : link, (i & 4) != 0 ? null : bool, (i & 8) != 0 ? null : style);
    }
}
