package com.kakao.talk.bubble.plusleverage.model.component;

import My0.o;
import Py0.c;
import Qy0.J0;
import Qy0.N;
import Qy0.T0;
import Qy0.X;
import Qy0.i;
import com.kakao.talk.bubble.plusleverage.model.component.PlusLink;
import com.kakao.talk.bubble.plusleverage.model.component.PlusThumbnail;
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

/* JADX INFO: compiled from: PlusTalkMusicHeader.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b+\b\u0007\u0018\u0000 B2\u00020\u0001:\u0002\u0019BBK\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eBS\b\u0010\u0012\u0006\u0010\u000f\u001a\u00020\u000b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\r\u0010\u0012J'\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001b\u0010\u001cR*\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0019\u0010\u001d\u0012\u0004\b\"\u0010#\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R*\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b$\u0010%\u0012\u0004\b*\u0010#\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R*\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b+\u0010,\u0012\u0004\b1\u0010#\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R*\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b2\u0010,\u0012\u0004\b5\u0010#\u001a\u0004\b3\u0010.\"\u0004\b4\u00100R(\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b6\u00107\u0012\u0004\b:\u0010#\u001a\u0004\b\n\u0010\u001c\"\u0004\b8\u00109R(\u0010\f\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b;\u0010<\u0012\u0004\bA\u0010#\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@¨\u0006C"}, d2 = {"Lcom/kakao/talk/bubble/plusleverage/model/component/PlusTalkMusicHeader;", "Len/d;", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusThumbnail;", "thumbnail", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusTitleDesc;", "titleDesc", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusLink;", "detailLink", "playLink", "", "isAdult", "", "musicCount", "<init>", "(Lcom/kakao/talk/bubble/plusleverage/model/component/PlusThumbnail;Lcom/kakao/talk/bubble/plusleverage/model/component/PlusTitleDesc;Lcom/kakao/talk/bubble/plusleverage/model/component/PlusLink;Lcom/kakao/talk/bubble/plusleverage/model/component/PlusLink;ZI)V", "seen0", "LQy0/T0;", "serializationConstructorMarker", "(ILcom/kakao/talk/bubble/plusleverage/model/component/PlusThumbnail;Lcom/kakao/talk/bubble/plusleverage/model/component/PlusTitleDesc;Lcom/kakao/talk/bubble/plusleverage/model/component/PlusLink;Lcom/kakao/talk/bubble/plusleverage/model/component/PlusLink;ZILQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "a", "(Lcom/kakao/talk/bubble/plusleverage/model/component/PlusTalkMusicHeader;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "isValid", "()Z", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusThumbnail;", "getThumbnail", "()Lcom/kakao/talk/bubble/plusleverage/model/component/PlusThumbnail;", "setThumbnail", "(Lcom/kakao/talk/bubble/plusleverage/model/component/PlusThumbnail;)V", "getThumbnail$annotations", "()V", "b", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusTitleDesc;", "getTitleDesc", "()Lcom/kakao/talk/bubble/plusleverage/model/component/PlusTitleDesc;", "setTitleDesc", "(Lcom/kakao/talk/bubble/plusleverage/model/component/PlusTitleDesc;)V", "getTitleDesc$annotations", "c", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusLink;", "getDetailLink", "()Lcom/kakao/talk/bubble/plusleverage/model/component/PlusLink;", "setDetailLink", "(Lcom/kakao/talk/bubble/plusleverage/model/component/PlusLink;)V", "getDetailLink$annotations", "d", "getPlayLink", "setPlayLink", "getPlayLink$annotations", "e", "Z", "setAdult", "(Z)V", "isAdult$annotations", "f", "I", "getMusicCount", "()I", "setMusicCount", "(I)V", "getMusicCount$annotations", "Companion", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PlusTalkMusicHeader implements d {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int g = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public PlusThumbnail thumbnail;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public PlusTitleDesc titleDesc;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public PlusLink detailLink;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public PlusLink playLink;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public boolean isAdult;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public int musicCount;

    /* JADX INFO: compiled from: PlusTalkMusicHeader.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/bubble/plusleverage/model/component/PlusTalkMusicHeader$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusTalkMusicHeader;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<PlusTalkMusicHeader> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: PlusTalkMusicHeader.kt */
    @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakao/talk/bubble/plusleverage/model/component/PlusTalkMusicHeader.$serializer", "LQy0/N;", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusTalkMusicHeader;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/bubble/plusleverage/model/component/PlusTalkMusicHeader;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/bubble/plusleverage/model/component/PlusTalkMusicHeader;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Deprecated
    public /* synthetic */ class a implements N<PlusTalkMusicHeader> {
        public static final a a;
        public static final int b;
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            a = aVar;
            b = 8;
            J0 j0 = new J0("com.kakao.talk.bubble.plusleverage.model.component.PlusTalkMusicHeader", aVar, 6);
            j0.p("TH", true);
            j0.p("TD", true);
            j0.p("L", true);
            j0.p("LP", true);
            j0.p("KMA", true);
            j0.p("KMC", true);
            descriptor = j0;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final PlusTalkMusicHeader deserialize(Decoder decoder) throws UnknownFieldException {
            int iE;
            boolean z;
            int i;
            PlusThumbnail plusThumbnail;
            PlusTitleDesc plusTitleDesc;
            PlusLink plusLink;
            PlusLink plusLink2;
            Intrinsics.j(decoder, "decoder");
            SerialDescriptor serialDescriptor = descriptor;
            c cVarB = decoder.b(serialDescriptor);
            int i2 = 5;
            if (cVarB.i()) {
                PlusThumbnail plusThumbnail2 = (PlusThumbnail) cVarB.y(serialDescriptor, 0, PlusThumbnail.a.a, (Object) null);
                PlusTitleDesc plusTitleDesc2 = (PlusTitleDesc) cVarB.y(serialDescriptor, 1, PlusTitleDesc.a.a, (Object) null);
                PlusLink.a aVar = PlusLink.a.a;
                PlusLink plusLink3 = (PlusLink) cVarB.y(serialDescriptor, 2, aVar, (Object) null);
                PlusLink plusLink4 = (PlusLink) cVarB.y(serialDescriptor, 3, aVar, (Object) null);
                boolean zC = cVarB.C(serialDescriptor, 4);
                plusThumbnail = plusThumbnail2;
                iE = cVarB.e(serialDescriptor, 5);
                plusLink2 = plusLink4;
                z = zC;
                plusLink = plusLink3;
                plusTitleDesc = plusTitleDesc2;
                i = 63;
            } else {
                boolean z2 = true;
                int iE2 = 0;
                int i3 = 0;
                PlusThumbnail plusThumbnail3 = null;
                PlusTitleDesc plusTitleDesc3 = null;
                PlusLink plusLink5 = null;
                PlusLink plusLink6 = null;
                boolean zC2 = false;
                while (z2) {
                    int iU = cVarB.u(serialDescriptor);
                    switch (iU) {
                        case -1:
                            z2 = false;
                            i2 = 5;
                            break;
                        case 0:
                            plusThumbnail3 = (PlusThumbnail) cVarB.y(serialDescriptor, 0, PlusThumbnail.a.a, plusThumbnail3);
                            i3 |= 1;
                            i2 = 5;
                            break;
                        case 1:
                            plusTitleDesc3 = (PlusTitleDesc) cVarB.y(serialDescriptor, 1, PlusTitleDesc.a.a, plusTitleDesc3);
                            i3 |= 2;
                            break;
                        case 2:
                            plusLink5 = (PlusLink) cVarB.y(serialDescriptor, 2, PlusLink.a.a, plusLink5);
                            i3 |= 4;
                            break;
                        case 3:
                            plusLink6 = (PlusLink) cVarB.y(serialDescriptor, 3, PlusLink.a.a, plusLink6);
                            i3 |= 8;
                            break;
                        case 4:
                            zC2 = cVarB.C(serialDescriptor, 4);
                            i3 |= 16;
                            break;
                        case 5:
                            iE2 = cVarB.e(serialDescriptor, i2);
                            i3 |= 32;
                            break;
                        default:
                            throw new UnknownFieldException(iU);
                    }
                }
                iE = iE2;
                z = zC2;
                i = i3;
                plusThumbnail = plusThumbnail3;
                plusTitleDesc = plusTitleDesc3;
                plusLink = plusLink5;
                plusLink2 = plusLink6;
            }
            cVarB.c(serialDescriptor);
            return new PlusTalkMusicHeader(i, plusThumbnail, plusTitleDesc, plusLink, plusLink2, z, iE, (T0) null);
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final void serialize(Encoder encoder, PlusTalkMusicHeader value) {
            Intrinsics.j(encoder, "encoder");
            Intrinsics.j(value, "value");
            SerialDescriptor serialDescriptor = descriptor;
            Py0.d dVarB = encoder.b(serialDescriptor);
            PlusTalkMusicHeader.a(value, dVarB, serialDescriptor);
            dVarB.c(serialDescriptor);
        }

        public final KSerializer<?>[] childSerializers() {
            KSerializer<?> kSerializerU = Ny0.a.u(PlusThumbnail.a.a);
            KSerializer<?> kSerializerU2 = Ny0.a.u(PlusTitleDesc.a.a);
            PlusLink.a aVar = PlusLink.a.a;
            return new KSerializer[]{kSerializerU, kSerializerU2, Ny0.a.u(aVar), Ny0.a.u(aVar), i.a, X.a};
        }

        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }
    }

    public PlusTalkMusicHeader() {
        this((PlusThumbnail) null, (PlusTitleDesc) null, (PlusLink) null, (PlusLink) null, false, 0, 63, (DefaultConstructorMarker) null);
    }

    @JvmStatic
    public static final /* synthetic */ void a(PlusTalkMusicHeader self, Py0.d output, SerialDescriptor serialDesc) {
        if (output.o(serialDesc, 0) || self.thumbnail != null) {
            output.z(serialDesc, 0, PlusThumbnail.a.a, self.thumbnail);
        }
        if (output.o(serialDesc, 1) || self.titleDesc != null) {
            output.z(serialDesc, 1, PlusTitleDesc.a.a, self.titleDesc);
        }
        if (output.o(serialDesc, 2) || self.detailLink != null) {
            output.z(serialDesc, 2, PlusLink.a.a, self.detailLink);
        }
        if (output.o(serialDesc, 3) || self.playLink != null) {
            output.z(serialDesc, 3, PlusLink.a.a, self.playLink);
        }
        if (output.o(serialDesc, 4) || self.isAdult) {
            output.m(serialDesc, 4, self.isAdult);
        }
        if (!output.o(serialDesc, 5) && self.musicCount == 0) {
            return;
        }
        output.l(serialDesc, 5, self.musicCount);
    }

    @Override // en.d
    public boolean isValid() {
        PlusTitleDesc plusTitleDesc = this.titleDesc;
        return plusTitleDesc != null && plusTitleDesc.isValid();
    }

    public /* synthetic */ PlusTalkMusicHeader(int i, PlusThumbnail plusThumbnail, PlusTitleDesc plusTitleDesc, PlusLink plusLink, PlusLink plusLink2, boolean z, int i2, T0 t0) {
        if ((i & 1) == 0) {
            this.thumbnail = null;
        } else {
            this.thumbnail = plusThumbnail;
        }
        if ((i & 2) == 0) {
            this.titleDesc = null;
        } else {
            this.titleDesc = plusTitleDesc;
        }
        if ((i & 4) == 0) {
            this.detailLink = null;
        } else {
            this.detailLink = plusLink;
        }
        if ((i & 8) == 0) {
            this.playLink = null;
        } else {
            this.playLink = plusLink2;
        }
        if ((i & 16) == 0) {
            this.isAdult = false;
        } else {
            this.isAdult = z;
        }
        if ((i & 32) == 0) {
            this.musicCount = 0;
        } else {
            this.musicCount = i2;
        }
    }

    public PlusTalkMusicHeader(PlusThumbnail plusThumbnail, PlusTitleDesc plusTitleDesc, PlusLink plusLink, PlusLink plusLink2, boolean z, int i) {
        this.thumbnail = plusThumbnail;
        this.titleDesc = plusTitleDesc;
        this.detailLink = plusLink;
        this.playLink = plusLink2;
        this.isAdult = z;
        this.musicCount = i;
    }

    public /* synthetic */ PlusTalkMusicHeader(PlusThumbnail plusThumbnail, PlusTitleDesc plusTitleDesc, PlusLink plusLink, PlusLink plusLink2, boolean z, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : plusThumbnail, (i2 & 2) != 0 ? null : plusTitleDesc, (i2 & 4) != 0 ? null : plusLink, (i2 & 8) != 0 ? null : plusLink2, (i2 & 16) != 0 ? false : z, (i2 & 32) != 0 ? 0 : i);
    }
}
