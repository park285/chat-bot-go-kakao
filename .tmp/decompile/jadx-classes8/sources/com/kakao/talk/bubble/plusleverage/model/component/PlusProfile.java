package com.kakao.talk.bubble.plusleverage.model.component;

import My0.o;
import Py0.c;
import Qy0.J0;
import Qy0.N;
import Qy0.T0;
import com.kakao.talk.bubble.plusleverage.model.component.PlusLink;
import com.kakao.talk.bubble.plusleverage.model.component.PlusThumbnail;
import com.kakao.talk.bubble.plusleverage.model.component.PlusTitleDesc;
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

/* JADX INFO: compiled from: PlusProfile.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u001a\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u0000 72\u00020\u0001:\u0002\u001b7B7\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nBC\b\u0010\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\t\u0010\u000fJ'\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR*\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u001b\u0010\u001c\u0012\u0004\b!\u0010\"\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R*\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b#\u0010\u001c\u0012\u0004\b&\u0010\"\u001a\u0004\b$\u0010\u001e\"\u0004\b%\u0010 R*\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b'\u0010(\u0012\u0004\b-\u0010\"\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R*\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0016\u0010.\u0012\u0004\b2\u0010\"\u001a\u0004\b\u001b\u0010/\"\u0004\b0\u00101R\u0013\u00105\u001a\u0004\u0018\u0001038F¢\u0006\u0006\u001a\u0004\b#\u00104R\u0013\u00106\u001a\u0004\u0018\u0001038F¢\u0006\u0006\u001a\u0004\b'\u00104¨\u00068"}, d2 = {"Lcom/kakao/talk/bubble/plusleverage/model/component/PlusProfile;", "Len/d;", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusThumbnail;", "thumbnail", "background", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusTitleDesc;", "titleDesc", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusLink;", "link", "<init>", "(Lcom/kakao/talk/bubble/plusleverage/model/component/PlusThumbnail;Lcom/kakao/talk/bubble/plusleverage/model/component/PlusThumbnail;Lcom/kakao/talk/bubble/plusleverage/model/component/PlusTitleDesc;Lcom/kakao/talk/bubble/plusleverage/model/component/PlusLink;)V", "", "seen0", "LQy0/T0;", "serializationConstructorMarker", "(ILcom/kakao/talk/bubble/plusleverage/model/component/PlusThumbnail;Lcom/kakao/talk/bubble/plusleverage/model/component/PlusThumbnail;Lcom/kakao/talk/bubble/plusleverage/model/component/PlusTitleDesc;Lcom/kakao/talk/bubble/plusleverage/model/component/PlusLink;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "d", "(Lcom/kakao/talk/bubble/plusleverage/model/component/PlusProfile;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "", "isValid", "()Z", "a", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusThumbnail;", "getThumbnail", "()Lcom/kakao/talk/bubble/plusleverage/model/component/PlusThumbnail;", "setThumbnail", "(Lcom/kakao/talk/bubble/plusleverage/model/component/PlusThumbnail;)V", "getThumbnail$annotations", "()V", "b", "getBackground", "setBackground", "getBackground$annotations", "c", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusTitleDesc;", "getTitleDesc", "()Lcom/kakao/talk/bubble/plusleverage/model/component/PlusTitleDesc;", "setTitleDesc", "(Lcom/kakao/talk/bubble/plusleverage/model/component/PlusTitleDesc;)V", "getTitleDesc$annotations", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusLink;", "()Lcom/kakao/talk/bubble/plusleverage/model/component/PlusLink;", "setLink", "(Lcom/kakao/talk/bubble/plusleverage/model/component/PlusLink;)V", "getLink$annotations", "", "()Ljava/lang/String;", "thumbnailUrl", "title", "Companion", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PlusProfile implements d {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int e = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public PlusThumbnail thumbnail;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public PlusThumbnail background;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public PlusTitleDesc titleDesc;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public PlusLink link;

    /* JADX INFO: compiled from: PlusProfile.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/bubble/plusleverage/model/component/PlusProfile$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusProfile;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<PlusProfile> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: PlusProfile.kt */
    @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakao/talk/bubble/plusleverage/model/component/PlusProfile.$serializer", "LQy0/N;", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusProfile;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/bubble/plusleverage/model/component/PlusProfile;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/bubble/plusleverage/model/component/PlusProfile;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Deprecated
    public /* synthetic */ class a implements N<PlusProfile> {
        public static final a a;
        public static final int b;
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            a = aVar;
            b = 8;
            J0 j0 = new J0("com.kakao.talk.bubble.plusleverage.model.component.PlusProfile", aVar, 4);
            j0.p("TH", true);
            j0.p("BG", true);
            j0.p("TD", true);
            j0.p("L", true);
            descriptor = j0;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final PlusProfile deserialize(Decoder decoder) throws UnknownFieldException {
            int i;
            PlusThumbnail plusThumbnail;
            PlusThumbnail plusThumbnail2;
            PlusTitleDesc plusTitleDesc;
            PlusLink plusLink;
            Intrinsics.j(decoder, "decoder");
            SerialDescriptor serialDescriptor = descriptor;
            c cVarB = decoder.b(serialDescriptor);
            PlusThumbnail plusThumbnail3 = null;
            if (cVarB.i()) {
                PlusThumbnail.a aVar = PlusThumbnail.a.a;
                PlusThumbnail plusThumbnail4 = (PlusThumbnail) cVarB.y(serialDescriptor, 0, aVar, (Object) null);
                PlusThumbnail plusThumbnail5 = (PlusThumbnail) cVarB.y(serialDescriptor, 1, aVar, (Object) null);
                PlusTitleDesc plusTitleDesc2 = (PlusTitleDesc) cVarB.y(serialDescriptor, 2, PlusTitleDesc.a.a, (Object) null);
                plusThumbnail2 = plusThumbnail5;
                plusLink = (PlusLink) cVarB.y(serialDescriptor, 3, PlusLink.a.a, (Object) null);
                plusTitleDesc = plusTitleDesc2;
                i = 15;
                plusThumbnail = plusThumbnail4;
            } else {
                boolean z = true;
                int i2 = 0;
                PlusThumbnail plusThumbnail6 = null;
                PlusTitleDesc plusTitleDesc3 = null;
                PlusLink plusLink2 = null;
                while (z) {
                    int iU = cVarB.u(serialDescriptor);
                    if (iU == -1) {
                        z = false;
                    } else if (iU == 0) {
                        plusThumbnail3 = (PlusThumbnail) cVarB.y(serialDescriptor, 0, PlusThumbnail.a.a, plusThumbnail3);
                        i2 |= 1;
                    } else if (iU == 1) {
                        plusThumbnail6 = (PlusThumbnail) cVarB.y(serialDescriptor, 1, PlusThumbnail.a.a, plusThumbnail6);
                        i2 |= 2;
                    } else if (iU == 2) {
                        plusTitleDesc3 = (PlusTitleDesc) cVarB.y(serialDescriptor, 2, PlusTitleDesc.a.a, plusTitleDesc3);
                        i2 |= 4;
                    } else {
                        if (iU != 3) {
                            throw new UnknownFieldException(iU);
                        }
                        plusLink2 = (PlusLink) cVarB.y(serialDescriptor, 3, PlusLink.a.a, plusLink2);
                        i2 |= 8;
                    }
                }
                i = i2;
                plusThumbnail = plusThumbnail3;
                plusThumbnail2 = plusThumbnail6;
                plusTitleDesc = plusTitleDesc3;
                plusLink = plusLink2;
            }
            cVarB.c(serialDescriptor);
            return new PlusProfile(i, plusThumbnail, plusThumbnail2, plusTitleDesc, plusLink, (T0) null);
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final void serialize(Encoder encoder, PlusProfile value) {
            Intrinsics.j(encoder, "encoder");
            Intrinsics.j(value, "value");
            SerialDescriptor serialDescriptor = descriptor;
            Py0.d dVarB = encoder.b(serialDescriptor);
            PlusProfile.d(value, dVarB, serialDescriptor);
            dVarB.c(serialDescriptor);
        }

        public final KSerializer<?>[] childSerializers() {
            PlusThumbnail.a aVar = PlusThumbnail.a.a;
            return new KSerializer[]{Ny0.a.u(aVar), Ny0.a.u(aVar), Ny0.a.u(PlusTitleDesc.a.a), Ny0.a.u(PlusLink.a.a)};
        }

        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }
    }

    public PlusProfile() {
        this((PlusThumbnail) null, (PlusThumbnail) null, (PlusTitleDesc) null, (PlusLink) null, 15, (DefaultConstructorMarker) null);
    }

    @JvmStatic
    public static final /* synthetic */ void d(PlusProfile self, Py0.d output, SerialDescriptor serialDesc) {
        if (output.o(serialDesc, 0) || self.thumbnail != null) {
            output.z(serialDesc, 0, PlusThumbnail.a.a, self.thumbnail);
        }
        if (output.o(serialDesc, 1) || self.background != null) {
            output.z(serialDesc, 1, PlusThumbnail.a.a, self.background);
        }
        if (output.o(serialDesc, 2) || self.titleDesc != null) {
            output.z(serialDesc, 2, PlusTitleDesc.a.a, self.titleDesc);
        }
        if (!output.o(serialDesc, 3) && self.link == null) {
            return;
        }
        output.z(serialDesc, 3, PlusLink.a.a, self.link);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final PlusLink getLink() {
        return this.link;
    }

    public final String b() {
        PlusThumbnail plusThumbnail = this.thumbnail;
        if (plusThumbnail != null) {
            return plusThumbnail.getThumbnailUrl();
        }
        return null;
    }

    public final String c() {
        PlusTitleDesc plusTitleDesc = this.titleDesc;
        if (plusTitleDesc != null) {
            return plusTitleDesc.b();
        }
        return null;
    }

    @Override // en.d
    public boolean isValid() {
        String strC = c();
        return !(strC == null || StringsKt__StringsKt.z0(strC));
    }

    public /* synthetic */ PlusProfile(int i, PlusThumbnail plusThumbnail, PlusThumbnail plusThumbnail2, PlusTitleDesc plusTitleDesc, PlusLink plusLink, T0 t0) {
        if ((i & 1) == 0) {
            this.thumbnail = null;
        } else {
            this.thumbnail = plusThumbnail;
        }
        if ((i & 2) == 0) {
            this.background = null;
        } else {
            this.background = plusThumbnail2;
        }
        if ((i & 4) == 0) {
            this.titleDesc = null;
        } else {
            this.titleDesc = plusTitleDesc;
        }
        if ((i & 8) == 0) {
            this.link = null;
        } else {
            this.link = plusLink;
        }
    }

    public PlusProfile(PlusThumbnail plusThumbnail, PlusThumbnail plusThumbnail2, PlusTitleDesc plusTitleDesc, PlusLink plusLink) {
        this.thumbnail = plusThumbnail;
        this.background = plusThumbnail2;
        this.titleDesc = plusTitleDesc;
        this.link = plusLink;
    }

    public /* synthetic */ PlusProfile(PlusThumbnail plusThumbnail, PlusThumbnail plusThumbnail2, PlusTitleDesc plusTitleDesc, PlusLink plusLink, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : plusThumbnail, (i & 2) != 0 ? null : plusThumbnail2, (i & 4) != 0 ? null : plusTitleDesc, (i & 8) != 0 ? null : plusLink);
    }
}
