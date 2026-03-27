package com.kakao.talk.bubble.plusleverage.model.component;

import My0.o;
import Py0.c;
import Qy0.J0;
import Qy0.N;
import Qy0.T0;
import Qy0.i;
import com.kakao.talk.bubble.plusleverage.model.component.PlusLink;
import com.kakao.talk.bubble.plusleverage.model.component.PlusStyle;
import com.kakao.talk.bubble.plusleverage.model.component.PlusTitleDesc;
import en.d;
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

/* JADX INFO: compiled from: PlusTextItem.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b \n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u0000 ;2\u00020\u0001:\u0002\u001c;B7\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bBC\b\u0010\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\n\u0010\u0010J'\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\u0006¢\u0006\u0004\b\u001b\u0010\u001aR*\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u001c\u0010\u001d\u0012\u0004\b\"\u0010#\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R*\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b$\u0010%\u0012\u0004\b)\u0010#\u001a\u0004\b$\u0010&\"\u0004\b'\u0010(R*\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b*\u0010+\u0012\u0004\b0\u0010#\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R*\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b1\u00102\u0012\u0004\b6\u0010#\u001a\u0004\b*\u00103\"\u0004\b4\u00105R\u0013\u00109\u001a\u0004\u0018\u0001078F¢\u0006\u0006\u001a\u0004\b1\u00108R\u0013\u0010:\u001a\u0004\u0018\u0001078F¢\u0006\u0006\u001a\u0004\b\u001c\u00108¨\u0006<"}, d2 = {"Lcom/kakao/talk/bubble/plusleverage/model/component/PlusTextItem;", "Len/d;", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusTitleDesc;", "titleDesc", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusLink;", "link", "", "fullText", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusStyle;", "style", "<init>", "(Lcom/kakao/talk/bubble/plusleverage/model/component/PlusTitleDesc;Lcom/kakao/talk/bubble/plusleverage/model/component/PlusLink;Ljava/lang/Boolean;Lcom/kakao/talk/bubble/plusleverage/model/component/PlusStyle;)V", "", "seen0", "LQy0/T0;", "serializationConstructorMarker", "(ILcom/kakao/talk/bubble/plusleverage/model/component/PlusTitleDesc;Lcom/kakao/talk/bubble/plusleverage/model/component/PlusLink;Ljava/lang/Boolean;Lcom/kakao/talk/bubble/plusleverage/model/component/PlusStyle;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "f", "(Lcom/kakao/talk/bubble/plusleverage/model/component/PlusTextItem;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "isValid", "()Z", "e", "a", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusTitleDesc;", "getTitleDesc", "()Lcom/kakao/talk/bubble/plusleverage/model/component/PlusTitleDesc;", "setTitleDesc", "(Lcom/kakao/talk/bubble/plusleverage/model/component/PlusTitleDesc;)V", "getTitleDesc$annotations", "()V", "b", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusLink;", "()Lcom/kakao/talk/bubble/plusleverage/model/component/PlusLink;", "setLink", "(Lcom/kakao/talk/bubble/plusleverage/model/component/PlusLink;)V", "getLink$annotations", "c", "Ljava/lang/Boolean;", "getFullText", "()Ljava/lang/Boolean;", "setFullText", "(Ljava/lang/Boolean;)V", "getFullText$annotations", "d", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusStyle;", "()Lcom/kakao/talk/bubble/plusleverage/model/component/PlusStyle;", "setStyle", "(Lcom/kakao/talk/bubble/plusleverage/model/component/PlusStyle;)V", "getStyle$annotations", "", "()Ljava/lang/String;", "title", "description", "Companion", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PlusTextItem implements d {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int e = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public PlusTitleDesc titleDesc;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public PlusLink link;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public Boolean fullText;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public PlusStyle style;

    /* JADX INFO: compiled from: PlusTextItem.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/bubble/plusleverage/model/component/PlusTextItem$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusTextItem;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<PlusTextItem> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: PlusTextItem.kt */
    @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakao/talk/bubble/plusleverage/model/component/PlusTextItem.$serializer", "LQy0/N;", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusTextItem;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/bubble/plusleverage/model/component/PlusTextItem;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/bubble/plusleverage/model/component/PlusTextItem;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Deprecated
    public /* synthetic */ class a implements N<PlusTextItem> {
        public static final a a;
        public static final int b;
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            a = aVar;
            b = 8;
            J0 j0 = new J0("com.kakao.talk.bubble.plusleverage.model.component.PlusTextItem", aVar, 4);
            j0.p("TD", true);
            j0.p("L", true);
            j0.p("FT", true);
            j0.p("ST", true);
            descriptor = j0;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final PlusTextItem deserialize(Decoder decoder) throws UnknownFieldException {
            int i;
            PlusTitleDesc plusTitleDesc;
            PlusLink plusLink;
            Boolean bool;
            PlusStyle plusStyle;
            Intrinsics.j(decoder, "decoder");
            SerialDescriptor serialDescriptor = descriptor;
            c cVarB = decoder.b(serialDescriptor);
            PlusTitleDesc plusTitleDesc2 = null;
            if (cVarB.i()) {
                PlusTitleDesc plusTitleDesc3 = (PlusTitleDesc) cVarB.y(serialDescriptor, 0, PlusTitleDesc.a.a, (Object) null);
                PlusLink plusLink2 = (PlusLink) cVarB.y(serialDescriptor, 1, PlusLink.a.a, (Object) null);
                Boolean bool2 = (Boolean) cVarB.y(serialDescriptor, 2, i.a, (Object) null);
                plusTitleDesc = plusTitleDesc3;
                plusStyle = (PlusStyle) cVarB.y(serialDescriptor, 3, PlusStyle.a.a, (Object) null);
                bool = bool2;
                plusLink = plusLink2;
                i = 15;
            } else {
                boolean z = true;
                int i2 = 0;
                PlusLink plusLink3 = null;
                Boolean bool3 = null;
                PlusStyle plusStyle2 = null;
                while (z) {
                    int iU = cVarB.u(serialDescriptor);
                    if (iU == -1) {
                        z = false;
                    } else if (iU == 0) {
                        plusTitleDesc2 = (PlusTitleDesc) cVarB.y(serialDescriptor, 0, PlusTitleDesc.a.a, plusTitleDesc2);
                        i2 |= 1;
                    } else if (iU == 1) {
                        plusLink3 = (PlusLink) cVarB.y(serialDescriptor, 1, PlusLink.a.a, plusLink3);
                        i2 |= 2;
                    } else if (iU == 2) {
                        bool3 = (Boolean) cVarB.y(serialDescriptor, 2, i.a, bool3);
                        i2 |= 4;
                    } else {
                        if (iU != 3) {
                            throw new UnknownFieldException(iU);
                        }
                        plusStyle2 = (PlusStyle) cVarB.y(serialDescriptor, 3, PlusStyle.a.a, plusStyle2);
                        i2 |= 8;
                    }
                }
                i = i2;
                plusTitleDesc = plusTitleDesc2;
                plusLink = plusLink3;
                bool = bool3;
                plusStyle = plusStyle2;
            }
            cVarB.c(serialDescriptor);
            return new PlusTextItem(i, plusTitleDesc, plusLink, bool, plusStyle, (T0) null);
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final void serialize(Encoder encoder, PlusTextItem value) {
            Intrinsics.j(encoder, "encoder");
            Intrinsics.j(value, "value");
            SerialDescriptor serialDescriptor = descriptor;
            Py0.d dVarB = encoder.b(serialDescriptor);
            PlusTextItem.f(value, dVarB, serialDescriptor);
            dVarB.c(serialDescriptor);
        }

        public final KSerializer<?>[] childSerializers() {
            return new KSerializer[]{Ny0.a.u(PlusTitleDesc.a.a), Ny0.a.u(PlusLink.a.a), Ny0.a.u(i.a), Ny0.a.u(PlusStyle.a.a)};
        }

        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }
    }

    public PlusTextItem() {
        this((PlusTitleDesc) null, (PlusLink) null, (Boolean) null, (PlusStyle) null, 15, (DefaultConstructorMarker) null);
    }

    @JvmStatic
    public static final /* synthetic */ void f(PlusTextItem self, Py0.d output, SerialDescriptor serialDesc) {
        if (output.o(serialDesc, 0) || self.titleDesc != null) {
            output.z(serialDesc, 0, PlusTitleDesc.a.a, self.titleDesc);
        }
        if (output.o(serialDesc, 1) || self.link != null) {
            output.z(serialDesc, 1, PlusLink.a.a, self.link);
        }
        if (output.o(serialDesc, 2) || self.fullText != null) {
            output.z(serialDesc, 2, i.a, self.fullText);
        }
        if (!output.o(serialDesc, 3) && self.style == null) {
            return;
        }
        output.z(serialDesc, 3, PlusStyle.a.a, self.style);
    }

    public final String a() {
        PlusTitleDesc plusTitleDesc = this.titleDesc;
        if (plusTitleDesc != null) {
            return plusTitleDesc.a();
        }
        return null;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final PlusLink getLink() {
        return this.link;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final PlusStyle getStyle() {
        return this.style;
    }

    public final String d() {
        PlusTitleDesc plusTitleDesc = this.titleDesc;
        if (plusTitleDesc != null) {
            return plusTitleDesc.b();
        }
        return null;
    }

    public final boolean e() {
        return Intrinsics.e(this.fullText, Boolean.TRUE);
    }

    @Override // en.d
    public boolean isValid() {
        PlusTitleDesc plusTitleDesc = this.titleDesc;
        return plusTitleDesc != null && plusTitleDesc.isValid();
    }

    public /* synthetic */ PlusTextItem(int i, PlusTitleDesc plusTitleDesc, PlusLink plusLink, Boolean bool, PlusStyle plusStyle, T0 t0) {
        if ((i & 1) == 0) {
            this.titleDesc = null;
        } else {
            this.titleDesc = plusTitleDesc;
        }
        if ((i & 2) == 0) {
            this.link = null;
        } else {
            this.link = plusLink;
        }
        if ((i & 4) == 0) {
            this.fullText = null;
        } else {
            this.fullText = bool;
        }
        if ((i & 8) == 0) {
            this.style = null;
        } else {
            this.style = plusStyle;
        }
    }

    public PlusTextItem(PlusTitleDesc plusTitleDesc, PlusLink plusLink, Boolean bool, PlusStyle plusStyle) {
        this.titleDesc = plusTitleDesc;
        this.link = plusLink;
        this.fullText = bool;
        this.style = plusStyle;
    }

    public /* synthetic */ PlusTextItem(PlusTitleDesc plusTitleDesc, PlusLink plusLink, Boolean bool, PlusStyle plusStyle, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : plusTitleDesc, (i & 2) != 0 ? null : plusLink, (i & 4) != 0 ? null : bool, (i & 8) != 0 ? null : plusStyle);
    }
}
