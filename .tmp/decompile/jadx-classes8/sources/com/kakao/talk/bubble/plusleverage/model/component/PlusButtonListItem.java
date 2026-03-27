package com.kakao.talk.bubble.plusleverage.model.component;

import My0.o;
import My0.p;
import Py0.c;
import Qy0.J;
import Qy0.J0;
import Qy0.N;
import Qy0.T0;
import an.C1582d;
import com.kakao.talk.bubble.plusleverage.model.component.PlusButton;
import com.kakao.talk.bubble.plusleverage.model.component.PlusButtonAttribute;
import com.kakao.talk.bubble.plusleverage.model.component.PlusLink;
import en.d;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: PlusButtonListItem.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u001e\b\u0007\u0018\u0000 62\u00020\u0001:\u0002\u001d6B+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tBC\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\b\u0010\u0010J'\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\u0019¢\u0006\u0004\b\u001c\u0010\u001bR*\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u001d\u0010\u001e\u0012\u0004\b#\u0010$\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R*\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u001f\u0010%\u0012\u0004\b*\u0010$\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R*\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b+\u0010,\u0012\u0004\b1\u0010$\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R$\u0010\r\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u00102\u001a\u0004\b+\u00103\"\u0004\b4\u00105¨\u00067"}, d2 = {"Lcom/kakao/talk/bubble/plusleverage/model/component/PlusButtonListItem;", "Len/d;", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusButton;", "button", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusLink;", "link", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusButtonAttribute;", "attributes", "<init>", "(Lcom/kakao/talk/bubble/plusleverage/model/component/PlusButton;Lcom/kakao/talk/bubble/plusleverage/model/component/PlusLink;Lcom/kakao/talk/bubble/plusleverage/model/component/PlusButtonAttribute;)V", "", "seen0", "Lan/d$a;", "clickPos", "LQy0/T0;", "serializationConstructorMarker", "(ILcom/kakao/talk/bubble/plusleverage/model/component/PlusButton;Lcom/kakao/talk/bubble/plusleverage/model/component/PlusLink;Lcom/kakao/talk/bubble/plusleverage/model/component/PlusButtonAttribute;Lan/d$a;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "g", "(Lcom/kakao/talk/bubble/plusleverage/model/component/PlusButtonListItem;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "", "isValid", "()Z", "e", "a", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusButton;", "b", "()Lcom/kakao/talk/bubble/plusleverage/model/component/PlusButton;", "setButton", "(Lcom/kakao/talk/bubble/plusleverage/model/component/PlusButton;)V", "getButton$annotations", "()V", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusLink;", "d", "()Lcom/kakao/talk/bubble/plusleverage/model/component/PlusLink;", "setLink", "(Lcom/kakao/talk/bubble/plusleverage/model/component/PlusLink;)V", "getLink$annotations", "c", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusButtonAttribute;", "getAttributes", "()Lcom/kakao/talk/bubble/plusleverage/model/component/PlusButtonAttribute;", "setAttributes", "(Lcom/kakao/talk/bubble/plusleverage/model/component/PlusButtonAttribute;)V", "getAttributes$annotations", "Lan/d$a;", "()Lan/d$a;", "f", "(Lan/d$a;)V", "Companion", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PlusButtonListItem implements d {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int e = 8;

    @JvmField
    public static final KSerializer<Object>[] f = {null, null, null, J.c("com.kakao.talk.bubble.log.PlusLeverageLog.ClickPos", C1582d.a.values())};

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public PlusButton button;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public PlusLink link;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public PlusButtonAttribute attributes;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public C1582d.a clickPos;

    /* JADX INFO: compiled from: PlusButtonListItem.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/bubble/plusleverage/model/component/PlusButtonListItem$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusButtonListItem;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<PlusButtonListItem> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: PlusButtonListItem.kt */
    @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakao/talk/bubble/plusleverage/model/component/PlusButtonListItem.$serializer", "LQy0/N;", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusButtonListItem;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/bubble/plusleverage/model/component/PlusButtonListItem;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/bubble/plusleverage/model/component/PlusButtonListItem;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Deprecated
    public /* synthetic */ class a implements N<PlusButtonListItem> {
        public static final a a;
        public static final int b;
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            a = aVar;
            b = 8;
            J0 j0 = new J0("com.kakao.talk.bubble.plusleverage.model.component.PlusButtonListItem", aVar, 4);
            j0.p("BU", true);
            j0.p("L", true);
            j0.p("ATTR", true);
            j0.p("clickPos", true);
            descriptor = j0;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final PlusButtonListItem deserialize(Decoder decoder) throws UnknownFieldException {
            int i;
            PlusButton plusButton;
            PlusLink plusLink;
            PlusButtonAttribute plusButtonAttribute;
            C1582d.a aVar;
            Intrinsics.j(decoder, "decoder");
            SerialDescriptor serialDescriptor = descriptor;
            c cVarB = decoder.b(serialDescriptor);
            My0.c[] cVarArr = PlusButtonListItem.f;
            PlusButton plusButton2 = null;
            if (cVarB.i()) {
                PlusButton plusButton3 = (PlusButton) cVarB.y(serialDescriptor, 0, PlusButton.a.a, (Object) null);
                PlusLink plusLink2 = (PlusLink) cVarB.y(serialDescriptor, 1, PlusLink.a.a, (Object) null);
                PlusButtonAttribute plusButtonAttribute2 = (PlusButtonAttribute) cVarB.y(serialDescriptor, 2, PlusButtonAttribute.a.a, (Object) null);
                aVar = (C1582d.a) cVarB.y(serialDescriptor, 3, cVarArr[3], (Object) null);
                plusButton = plusButton3;
                plusButtonAttribute = plusButtonAttribute2;
                i = 15;
                plusLink = plusLink2;
            } else {
                boolean z = true;
                int i2 = 0;
                PlusLink plusLink3 = null;
                PlusButtonAttribute plusButtonAttribute3 = null;
                C1582d.a aVar2 = null;
                while (z) {
                    int iU = cVarB.u(serialDescriptor);
                    if (iU == -1) {
                        z = false;
                    } else if (iU == 0) {
                        plusButton2 = (PlusButton) cVarB.y(serialDescriptor, 0, PlusButton.a.a, plusButton2);
                        i2 |= 1;
                    } else if (iU == 1) {
                        plusLink3 = (PlusLink) cVarB.y(serialDescriptor, 1, PlusLink.a.a, plusLink3);
                        i2 |= 2;
                    } else if (iU == 2) {
                        plusButtonAttribute3 = (PlusButtonAttribute) cVarB.y(serialDescriptor, 2, PlusButtonAttribute.a.a, plusButtonAttribute3);
                        i2 |= 4;
                    } else {
                        if (iU != 3) {
                            throw new UnknownFieldException(iU);
                        }
                        aVar2 = (C1582d.a) cVarB.y(serialDescriptor, 3, cVarArr[3], aVar2);
                        i2 |= 8;
                    }
                }
                i = i2;
                plusButton = plusButton2;
                plusLink = plusLink3;
                plusButtonAttribute = plusButtonAttribute3;
                aVar = aVar2;
            }
            cVarB.c(serialDescriptor);
            return new PlusButtonListItem(i, plusButton, plusLink, plusButtonAttribute, aVar, null);
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final void serialize(Encoder encoder, PlusButtonListItem value) {
            Intrinsics.j(encoder, "encoder");
            Intrinsics.j(value, "value");
            SerialDescriptor serialDescriptor = descriptor;
            Py0.d dVarB = encoder.b(serialDescriptor);
            PlusButtonListItem.g(value, dVarB, serialDescriptor);
            dVarB.c(serialDescriptor);
        }

        public final KSerializer<?>[] childSerializers() {
            return new KSerializer[]{Ny0.a.u(PlusButton.a.a), Ny0.a.u(PlusLink.a.a), Ny0.a.u(PlusButtonAttribute.a.a), Ny0.a.u(PlusButtonListItem.f[3])};
        }

        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }
    }

    public PlusButtonListItem() {
        this(null, null, null, 7, null);
    }

    @JvmStatic
    public static final /* synthetic */ void g(PlusButtonListItem self, Py0.d output, SerialDescriptor serialDesc) {
        p[] pVarArr = f;
        if (output.o(serialDesc, 0) || self.button != null) {
            output.z(serialDesc, 0, PlusButton.a.a, self.button);
        }
        if (output.o(serialDesc, 1) || self.link != null) {
            output.z(serialDesc, 1, PlusLink.a.a, self.link);
        }
        if (output.o(serialDesc, 2) || self.attributes != null) {
            output.z(serialDesc, 2, PlusButtonAttribute.a.a, self.attributes);
        }
        if (!output.o(serialDesc, 3) && self.clickPos == null) {
            return;
        }
        output.z(serialDesc, 3, pVarArr[3], self.clickPos);
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final PlusButton getButton() {
        return this.button;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final C1582d.a getClickPos() {
        return this.clickPos;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final PlusLink getLink() {
        return this.link;
    }

    public final boolean e() {
        PlusLink plusLink = this.link;
        return plusLink != null && plusLink.isValid();
    }

    public final void f(C1582d.a aVar) {
        this.clickPos = aVar;
    }

    @Override // en.d
    public boolean isValid() {
        PlusButton plusButton = this.button;
        return plusButton != null && plusButton.isValid();
    }

    public /* synthetic */ PlusButtonListItem(int i, PlusButton plusButton, PlusLink plusLink, PlusButtonAttribute plusButtonAttribute, C1582d.a aVar, T0 t0) {
        if ((i & 1) == 0) {
            this.button = null;
        } else {
            this.button = plusButton;
        }
        if ((i & 2) == 0) {
            this.link = null;
        } else {
            this.link = plusLink;
        }
        if ((i & 4) == 0) {
            this.attributes = null;
        } else {
            this.attributes = plusButtonAttribute;
        }
        if ((i & 8) == 0) {
            this.clickPos = null;
        } else {
            this.clickPos = aVar;
        }
    }

    public PlusButtonListItem(PlusButton plusButton, PlusLink plusLink, PlusButtonAttribute plusButtonAttribute) {
        this.button = plusButton;
        this.link = plusLink;
        this.attributes = plusButtonAttribute;
    }

    public /* synthetic */ PlusButtonListItem(PlusButton plusButton, PlusLink plusLink, PlusButtonAttribute plusButtonAttribute, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : plusButton, (i & 2) != 0 ? null : plusLink, (i & 4) != 0 ? null : plusButtonAttribute);
    }
}
