package com.kakao.talk.bubble.plusleverage.model.component;

import My0.o;
import Py0.c;
import Qy0.J0;
import Qy0.N;
import Qy0.T0;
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
import kotlin.text.StringsKt__StringsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: PlusMelonMusicListItem.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b \b\u0007\u0018\u0000 52\u00020\u0001:\u0002\u00175B5\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bBA\b\u0010\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\n\u0010\u0010J'\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0019\u0010\u001aR*\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0017\u0010\u001b\u0012\u0004\b \u0010!\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR*\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\"\u0010#\u0012\u0004\b(\u0010!\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R*\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b)\u0010*\u0012\u0004\b/\u0010!\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R(\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b0\u00101\u0012\u0004\b4\u0010!\u001a\u0004\b\t\u0010\u001a\"\u0004\b2\u00103¨\u00066"}, d2 = {"Lcom/kakao/talk/bubble/plusleverage/model/component/PlusMelonMusicListItem;", "Len/d;", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusThumbnail;", "thumbnail", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusLink;", "link", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusTitleDesc;", "titleDesc", "", "isAdult", "<init>", "(Lcom/kakao/talk/bubble/plusleverage/model/component/PlusThumbnail;Lcom/kakao/talk/bubble/plusleverage/model/component/PlusLink;Lcom/kakao/talk/bubble/plusleverage/model/component/PlusTitleDesc;Z)V", "", "seen0", "LQy0/T0;", "serializationConstructorMarker", "(ILcom/kakao/talk/bubble/plusleverage/model/component/PlusThumbnail;Lcom/kakao/talk/bubble/plusleverage/model/component/PlusLink;Lcom/kakao/talk/bubble/plusleverage/model/component/PlusTitleDesc;ZLQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "a", "(Lcom/kakao/talk/bubble/plusleverage/model/component/PlusMelonMusicListItem;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "isValid", "()Z", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusThumbnail;", "getThumbnail", "()Lcom/kakao/talk/bubble/plusleverage/model/component/PlusThumbnail;", "setThumbnail", "(Lcom/kakao/talk/bubble/plusleverage/model/component/PlusThumbnail;)V", "getThumbnail$annotations", "()V", "b", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusLink;", "getLink", "()Lcom/kakao/talk/bubble/plusleverage/model/component/PlusLink;", "setLink", "(Lcom/kakao/talk/bubble/plusleverage/model/component/PlusLink;)V", "getLink$annotations", "c", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusTitleDesc;", "getTitleDesc", "()Lcom/kakao/talk/bubble/plusleverage/model/component/PlusTitleDesc;", "setTitleDesc", "(Lcom/kakao/talk/bubble/plusleverage/model/component/PlusTitleDesc;)V", "getTitleDesc$annotations", "d", "Z", "setAdult", "(Z)V", "isAdult$annotations", "Companion", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PlusMelonMusicListItem implements d {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int e = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public PlusThumbnail thumbnail;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public PlusLink link;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public PlusTitleDesc titleDesc;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public boolean isAdult;

    /* JADX INFO: compiled from: PlusMelonMusicListItem.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/bubble/plusleverage/model/component/PlusMelonMusicListItem$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusMelonMusicListItem;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<PlusMelonMusicListItem> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: PlusMelonMusicListItem.kt */
    @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakao/talk/bubble/plusleverage/model/component/PlusMelonMusicListItem.$serializer", "LQy0/N;", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusMelonMusicListItem;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/bubble/plusleverage/model/component/PlusMelonMusicListItem;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/bubble/plusleverage/model/component/PlusMelonMusicListItem;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Deprecated
    public /* synthetic */ class a implements N<PlusMelonMusicListItem> {
        public static final a a;
        public static final int b;
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            a = aVar;
            b = 8;
            J0 j0 = new J0("com.kakao.talk.bubble.plusleverage.model.component.PlusMelonMusicListItem", aVar, 4);
            j0.p("TH", true);
            j0.p("L", true);
            j0.p("TD", true);
            j0.p("KMA", true);
            descriptor = j0;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final PlusMelonMusicListItem deserialize(Decoder decoder) throws UnknownFieldException {
            boolean zC;
            int i;
            PlusThumbnail plusThumbnail;
            PlusLink plusLink;
            PlusTitleDesc plusTitleDesc;
            Intrinsics.j(decoder, "decoder");
            SerialDescriptor serialDescriptor = descriptor;
            c cVarB = decoder.b(serialDescriptor);
            if (cVarB.i()) {
                PlusThumbnail plusThumbnail2 = (PlusThumbnail) cVarB.y(serialDescriptor, 0, PlusThumbnail.a.a, (Object) null);
                PlusLink plusLink2 = (PlusLink) cVarB.y(serialDescriptor, 1, PlusLink.a.a, (Object) null);
                PlusTitleDesc plusTitleDesc2 = (PlusTitleDesc) cVarB.y(serialDescriptor, 2, PlusTitleDesc.a.a, (Object) null);
                plusThumbnail = plusThumbnail2;
                zC = cVarB.C(serialDescriptor, 3);
                plusTitleDesc = plusTitleDesc2;
                plusLink = plusLink2;
                i = 15;
            } else {
                boolean z = true;
                boolean zC2 = false;
                PlusThumbnail plusThumbnail3 = null;
                PlusLink plusLink3 = null;
                PlusTitleDesc plusTitleDesc3 = null;
                int i2 = 0;
                while (z) {
                    int iU = cVarB.u(serialDescriptor);
                    if (iU == -1) {
                        z = false;
                    } else if (iU == 0) {
                        plusThumbnail3 = (PlusThumbnail) cVarB.y(serialDescriptor, 0, PlusThumbnail.a.a, plusThumbnail3);
                        i2 |= 1;
                    } else if (iU == 1) {
                        plusLink3 = (PlusLink) cVarB.y(serialDescriptor, 1, PlusLink.a.a, plusLink3);
                        i2 |= 2;
                    } else if (iU == 2) {
                        plusTitleDesc3 = (PlusTitleDesc) cVarB.y(serialDescriptor, 2, PlusTitleDesc.a.a, plusTitleDesc3);
                        i2 |= 4;
                    } else {
                        if (iU != 3) {
                            throw new UnknownFieldException(iU);
                        }
                        zC2 = cVarB.C(serialDescriptor, 3);
                        i2 |= 8;
                    }
                }
                zC = zC2;
                i = i2;
                plusThumbnail = plusThumbnail3;
                plusLink = plusLink3;
                plusTitleDesc = plusTitleDesc3;
            }
            cVarB.c(serialDescriptor);
            return new PlusMelonMusicListItem(i, plusThumbnail, plusLink, plusTitleDesc, zC, (T0) null);
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final void serialize(Encoder encoder, PlusMelonMusicListItem value) {
            Intrinsics.j(encoder, "encoder");
            Intrinsics.j(value, "value");
            SerialDescriptor serialDescriptor = descriptor;
            Py0.d dVarB = encoder.b(serialDescriptor);
            PlusMelonMusicListItem.a(value, dVarB, serialDescriptor);
            dVarB.c(serialDescriptor);
        }

        public final KSerializer<?>[] childSerializers() {
            return new KSerializer[]{Ny0.a.u(PlusThumbnail.a.a), Ny0.a.u(PlusLink.a.a), Ny0.a.u(PlusTitleDesc.a.a), i.a};
        }

        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }
    }

    public PlusMelonMusicListItem() {
        this((PlusThumbnail) null, (PlusLink) null, (PlusTitleDesc) null, false, 15, (DefaultConstructorMarker) null);
    }

    @JvmStatic
    public static final /* synthetic */ void a(PlusMelonMusicListItem self, Py0.d output, SerialDescriptor serialDesc) {
        if (output.o(serialDesc, 0) || self.thumbnail != null) {
            output.z(serialDesc, 0, PlusThumbnail.a.a, self.thumbnail);
        }
        if (output.o(serialDesc, 1) || self.link != null) {
            output.z(serialDesc, 1, PlusLink.a.a, self.link);
        }
        if (output.o(serialDesc, 2) || self.titleDesc != null) {
            output.z(serialDesc, 2, PlusTitleDesc.a.a, self.titleDesc);
        }
        if (output.o(serialDesc, 3) || self.isAdult) {
            output.m(serialDesc, 3, self.isAdult);
        }
    }

    @Override // en.d
    public boolean isValid() {
        String strB;
        String strA;
        PlusTitleDesc plusTitleDesc = this.titleDesc;
        return (plusTitleDesc == null || (strB = plusTitleDesc.b()) == null || StringsKt__StringsKt.z0(strB) || (strA = plusTitleDesc.a()) == null || StringsKt__StringsKt.z0(strA)) ? false : true;
    }

    public /* synthetic */ PlusMelonMusicListItem(int i, PlusThumbnail plusThumbnail, PlusLink plusLink, PlusTitleDesc plusTitleDesc, boolean z, T0 t0) {
        if ((i & 1) == 0) {
            this.thumbnail = null;
        } else {
            this.thumbnail = plusThumbnail;
        }
        if ((i & 2) == 0) {
            this.link = null;
        } else {
            this.link = plusLink;
        }
        if ((i & 4) == 0) {
            this.titleDesc = null;
        } else {
            this.titleDesc = plusTitleDesc;
        }
        if ((i & 8) == 0) {
            this.isAdult = false;
        } else {
            this.isAdult = z;
        }
    }

    public PlusMelonMusicListItem(PlusThumbnail plusThumbnail, PlusLink plusLink, PlusTitleDesc plusTitleDesc, boolean z) {
        this.thumbnail = plusThumbnail;
        this.link = plusLink;
        this.titleDesc = plusTitleDesc;
        this.isAdult = z;
    }

    public /* synthetic */ PlusMelonMusicListItem(PlusThumbnail plusThumbnail, PlusLink plusLink, PlusTitleDesc plusTitleDesc, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : plusThumbnail, (i & 2) != 0 ? null : plusLink, (i & 4) != 0 ? null : plusTitleDesc, (i & 8) != 0 ? false : z);
    }
}
