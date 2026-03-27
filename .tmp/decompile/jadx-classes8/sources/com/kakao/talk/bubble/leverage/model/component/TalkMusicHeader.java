package com.kakao.talk.bubble.leverage.model.component;

import My0.o;
import Py0.c;
import Py0.d;
import Qy0.J0;
import Qy0.N;
import Qy0.T0;
import Qy0.X;
import Qy0.i;
import Tm.b;
import com.kakao.talk.bubble.leverage.model.component.Link;
import com.kakao.talk.bubble.leverage.model.component.Thumbnail;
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

/* JADX INFO: compiled from: TalkMusicHeader.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b(\b\u0087\b\u0018\u0000 I2\u00020\u0001:\u0002&IBK\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eBS\b\u0010\u0012\u0006\u0010\u000f\u001a\u00020\u000b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\r\u0010\u0012J'\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001e\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010$\u001a\u00020\t2\b\u0010#\u001a\u0004\u0018\u00010\"HÖ\u0003¢\u0006\u0004\b$\u0010%R*\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b&\u0010'\u0012\u0004\b,\u0010-\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R*\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b.\u0010/\u0012\u0004\b4\u0010-\u001a\u0004\b0\u00101\"\u0004\b2\u00103R*\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b5\u00106\u0012\u0004\b:\u0010-\u001a\u0004\b.\u00107\"\u0004\b8\u00109R*\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b;\u00106\u0012\u0004\b=\u0010-\u001a\u0004\b;\u00107\"\u0004\b<\u00109R(\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b(\u0010>\u0012\u0004\bA\u0010-\u001a\u0004\b\n\u0010\u001c\"\u0004\b?\u0010@R(\u0010\f\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bB\u0010C\u0012\u0004\bF\u0010-\u001a\u0004\b5\u0010!\"\u0004\bD\u0010ER\u0013\u0010G\u001a\u0004\u0018\u00010\u001d8F¢\u0006\u0006\u001a\u0004\bB\u0010\u001fR\u0013\u0010H\u001a\u0004\u0018\u00010\u001d8F¢\u0006\u0006\u001a\u0004\b&\u0010\u001f¨\u0006J"}, d2 = {"Lcom/kakao/talk/bubble/leverage/model/component/TalkMusicHeader;", "LTm/b;", "Lcom/kakao/talk/bubble/leverage/model/component/Thumbnail;", "thumbnail", "Lcom/kakao/talk/bubble/leverage/model/component/TitleDesc;", "titleDesc", "Lcom/kakao/talk/bubble/leverage/model/component/Link;", "detailLink", "playLink", "", "isAdult", "", "musicCount", "<init>", "(Lcom/kakao/talk/bubble/leverage/model/component/Thumbnail;Lcom/kakao/talk/bubble/leverage/model/component/TitleDesc;Lcom/kakao/talk/bubble/leverage/model/component/Link;Lcom/kakao/talk/bubble/leverage/model/component/Link;ZI)V", "seen0", "LQy0/T0;", "serializationConstructorMarker", "(ILcom/kakao/talk/bubble/leverage/model/component/Thumbnail;Lcom/kakao/talk/bubble/leverage/model/component/TitleDesc;Lcom/kakao/talk/bubble/leverage/model/component/Link;Lcom/kakao/talk/bubble/leverage/model/component/Link;ZILQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "h", "(Lcom/kakao/talk/bubble/leverage/model/component/TalkMusicHeader;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "isValid", "()Z", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/kakao/talk/bubble/leverage/model/component/Thumbnail;", "e", "()Lcom/kakao/talk/bubble/leverage/model/component/Thumbnail;", "setThumbnail", "(Lcom/kakao/talk/bubble/leverage/model/component/Thumbnail;)V", "getThumbnail$annotations", "()V", "b", "Lcom/kakao/talk/bubble/leverage/model/component/TitleDesc;", "g", "()Lcom/kakao/talk/bubble/leverage/model/component/TitleDesc;", "setTitleDesc", "(Lcom/kakao/talk/bubble/leverage/model/component/TitleDesc;)V", "getTitleDesc$annotations", "c", "Lcom/kakao/talk/bubble/leverage/model/component/Link;", "()Lcom/kakao/talk/bubble/leverage/model/component/Link;", "setDetailLink", "(Lcom/kakao/talk/bubble/leverage/model/component/Link;)V", "getDetailLink$annotations", "d", "setPlayLink", "getPlayLink$annotations", "Z", "setAdult", "(Z)V", "isAdult$annotations", "f", "I", "setMusicCount", "(I)V", "getMusicCount$annotations", "title", "description", "Companion", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class TalkMusicHeader implements b {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int g = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public Thumbnail thumbnail;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public TitleDesc titleDesc;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public Link detailLink;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public Link playLink;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public boolean isAdult;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    public int musicCount;

    /* JADX INFO: compiled from: TalkMusicHeader.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/bubble/leverage/model/component/TalkMusicHeader$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/bubble/leverage/model/component/TalkMusicHeader;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<TalkMusicHeader> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: TalkMusicHeader.kt */
    @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakao/talk/bubble/leverage/model/component/TalkMusicHeader.$serializer", "LQy0/N;", "Lcom/kakao/talk/bubble/leverage/model/component/TalkMusicHeader;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/bubble/leverage/model/component/TalkMusicHeader;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/bubble/leverage/model/component/TalkMusicHeader;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Deprecated
    public /* synthetic */ class a implements N<TalkMusicHeader> {
        public static final a a;
        public static final int b;
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            a = aVar;
            b = 8;
            J0 j0 = new J0("com.kakao.talk.bubble.leverage.model.component.TalkMusicHeader", aVar, 6);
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
        public final TalkMusicHeader deserialize(Decoder decoder) throws UnknownFieldException {
            int iE;
            boolean z;
            int i;
            Thumbnail thumbnail;
            TitleDesc titleDesc;
            Link link;
            Link link2;
            Intrinsics.j(decoder, "decoder");
            SerialDescriptor serialDescriptor = descriptor;
            c cVarB = decoder.b(serialDescriptor);
            int i2 = 5;
            if (cVarB.i()) {
                Thumbnail thumbnail2 = (Thumbnail) cVarB.y(serialDescriptor, 0, Thumbnail.a.a, (Object) null);
                TitleDesc titleDesc2 = (TitleDesc) cVarB.y(serialDescriptor, 1, TitleDesc.a.a, (Object) null);
                Link.a aVar = Link.a.a;
                Link link3 = (Link) cVarB.y(serialDescriptor, 2, aVar, (Object) null);
                Link link4 = (Link) cVarB.y(serialDescriptor, 3, aVar, (Object) null);
                boolean zC = cVarB.C(serialDescriptor, 4);
                thumbnail = thumbnail2;
                iE = cVarB.e(serialDescriptor, 5);
                link2 = link4;
                z = zC;
                link = link3;
                titleDesc = titleDesc2;
                i = 63;
            } else {
                boolean z2 = true;
                int iE2 = 0;
                int i3 = 0;
                Thumbnail thumbnail3 = null;
                TitleDesc titleDesc3 = null;
                Link link5 = null;
                Link link6 = null;
                boolean zC2 = false;
                while (z2) {
                    int iU = cVarB.u(serialDescriptor);
                    switch (iU) {
                        case -1:
                            z2 = false;
                            i2 = 5;
                            break;
                        case 0:
                            thumbnail3 = (Thumbnail) cVarB.y(serialDescriptor, 0, Thumbnail.a.a, thumbnail3);
                            i3 |= 1;
                            i2 = 5;
                            break;
                        case 1:
                            titleDesc3 = (TitleDesc) cVarB.y(serialDescriptor, 1, TitleDesc.a.a, titleDesc3);
                            i3 |= 2;
                            break;
                        case 2:
                            link5 = (Link) cVarB.y(serialDescriptor, 2, Link.a.a, link5);
                            i3 |= 4;
                            break;
                        case 3:
                            link6 = (Link) cVarB.y(serialDescriptor, 3, Link.a.a, link6);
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
                thumbnail = thumbnail3;
                titleDesc = titleDesc3;
                link = link5;
                link2 = link6;
            }
            cVarB.c(serialDescriptor);
            return new TalkMusicHeader(i, thumbnail, titleDesc, link, link2, z, iE, (T0) null);
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final void serialize(Encoder encoder, TalkMusicHeader value) {
            Intrinsics.j(encoder, "encoder");
            Intrinsics.j(value, "value");
            SerialDescriptor serialDescriptor = descriptor;
            d dVarB = encoder.b(serialDescriptor);
            TalkMusicHeader.h(value, dVarB, serialDescriptor);
            dVarB.c(serialDescriptor);
        }

        public final KSerializer<?>[] childSerializers() {
            KSerializer<?> kSerializerU = Ny0.a.u(Thumbnail.a.a);
            KSerializer<?> kSerializerU2 = Ny0.a.u(TitleDesc.a.a);
            Link.a aVar = Link.a.a;
            return new KSerializer[]{kSerializerU, kSerializerU2, Ny0.a.u(aVar), Ny0.a.u(aVar), i.a, X.a};
        }

        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }
    }

    public TalkMusicHeader() {
        this((Thumbnail) null, (TitleDesc) null, (Link) null, (Link) null, false, 0, 63, (DefaultConstructorMarker) null);
    }

    @JvmStatic
    public static final /* synthetic */ void h(TalkMusicHeader self, d output, SerialDescriptor serialDesc) {
        if (output.o(serialDesc, 0) || self.thumbnail != null) {
            output.z(serialDesc, 0, Thumbnail.a.a, self.thumbnail);
        }
        if (output.o(serialDesc, 1) || self.titleDesc != null) {
            output.z(serialDesc, 1, TitleDesc.a.a, self.titleDesc);
        }
        if (output.o(serialDesc, 2) || self.detailLink != null) {
            output.z(serialDesc, 2, Link.a.a, self.detailLink);
        }
        if (output.o(serialDesc, 3) || self.playLink != null) {
            output.z(serialDesc, 3, Link.a.a, self.playLink);
        }
        if (output.o(serialDesc, 4) || self.isAdult) {
            output.m(serialDesc, 4, self.isAdult);
        }
        if (!output.o(serialDesc, 5) && self.musicCount == 0) {
            return;
        }
        output.l(serialDesc, 5, self.musicCount);
    }

    public final String a() {
        TitleDesc titleDesc = this.titleDesc;
        if (titleDesc != null) {
            return titleDesc.c();
        }
        return null;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Link getDetailLink() {
        return this.detailLink;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getMusicCount() {
        return this.musicCount;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Link getPlayLink() {
        return this.playLink;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final Thumbnail getThumbnail() {
        return this.thumbnail;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TalkMusicHeader)) {
            return false;
        }
        TalkMusicHeader talkMusicHeader = (TalkMusicHeader) other;
        return Intrinsics.e(this.thumbnail, talkMusicHeader.thumbnail) && Intrinsics.e(this.titleDesc, talkMusicHeader.titleDesc) && Intrinsics.e(this.detailLink, talkMusicHeader.detailLink) && Intrinsics.e(this.playLink, talkMusicHeader.playLink) && this.isAdult == talkMusicHeader.isAdult && this.musicCount == talkMusicHeader.musicCount;
    }

    public final String f() {
        TitleDesc titleDesc = this.titleDesc;
        if (titleDesc != null) {
            return titleDesc.d();
        }
        return null;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final TitleDesc getTitleDesc() {
        return this.titleDesc;
    }

    public int hashCode() {
        Thumbnail thumbnail = this.thumbnail;
        int iHashCode = (thumbnail == null ? 0 : thumbnail.hashCode()) * 31;
        TitleDesc titleDesc = this.titleDesc;
        int iHashCode2 = (iHashCode + (titleDesc == null ? 0 : titleDesc.hashCode())) * 31;
        Link link = this.detailLink;
        int iHashCode3 = (iHashCode2 + (link == null ? 0 : link.hashCode())) * 31;
        Link link2 = this.playLink;
        return ((((iHashCode3 + (link2 != null ? link2.hashCode() : 0)) * 31) + Boolean.hashCode(this.isAdult)) * 31) + Integer.hashCode(this.musicCount);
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
        return "TalkMusicHeader(thumbnail=" + this.thumbnail + ", titleDesc=" + this.titleDesc + ", detailLink=" + this.detailLink + ", playLink=" + this.playLink + ", isAdult=" + this.isAdult + ", musicCount=" + this.musicCount + ")";
    }

    public /* synthetic */ TalkMusicHeader(int i, Thumbnail thumbnail, TitleDesc titleDesc, Link link, Link link2, boolean z, int i2, T0 t0) {
        if ((i & 1) == 0) {
            this.thumbnail = null;
        } else {
            this.thumbnail = thumbnail;
        }
        if ((i & 2) == 0) {
            this.titleDesc = null;
        } else {
            this.titleDesc = titleDesc;
        }
        if ((i & 4) == 0) {
            this.detailLink = null;
        } else {
            this.detailLink = link;
        }
        if ((i & 8) == 0) {
            this.playLink = null;
        } else {
            this.playLink = link2;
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

    public TalkMusicHeader(Thumbnail thumbnail, TitleDesc titleDesc, Link link, Link link2, boolean z, int i) {
        this.thumbnail = thumbnail;
        this.titleDesc = titleDesc;
        this.detailLink = link;
        this.playLink = link2;
        this.isAdult = z;
        this.musicCount = i;
    }

    public /* synthetic */ TalkMusicHeader(Thumbnail thumbnail, TitleDesc titleDesc, Link link, Link link2, boolean z, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : thumbnail, (i2 & 2) != 0 ? null : titleDesc, (i2 & 4) != 0 ? null : link, (i2 & 8) != 0 ? null : link2, (i2 & 16) != 0 ? false : z, (i2 & 32) != 0 ? 0 : i);
    }
}
