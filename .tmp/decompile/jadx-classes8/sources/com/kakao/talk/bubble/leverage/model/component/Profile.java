package com.kakao.talk.bubble.leverage.model.component;

import My0.o;
import Py0.c;
import Py0.d;
import Qy0.J0;
import Qy0.N;
import Qy0.T0;
import Tm.b;
import com.kakao.talk.bubble.leverage.model.component.Link;
import com.kakao.talk.bubble.leverage.model.component.Thumbnail;
import com.kakao.talk.bubble.leverage.model.component.TitleDesc;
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

/* JADX INFO: compiled from: Profile.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b!\b\u0087\b\u0018\u0000 @2\u00020\u0001:\u0002$@B7\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nBC\b\u0010\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\t\u0010\u000fJ'\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010\"\u001a\u00020\u00182\b\u0010!\u001a\u0004\u0018\u00010 HÖ\u0003¢\u0006\u0004\b\"\u0010#R*\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b$\u0010%\u0012\u0004\b*\u0010+\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R*\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b,\u0010%\u0012\u0004\b/\u0010+\u001a\u0004\b-\u0010'\"\u0004\b.\u0010)R*\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b0\u00101\u0012\u0004\b6\u0010+\u001a\u0004\b2\u00103\"\u0004\b4\u00105R*\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b7\u00108\u0012\u0004\b<\u0010+\u001a\u0004\b,\u00109\"\u0004\b:\u0010;R\u0013\u0010=\u001a\u0004\u0018\u00010\u001b8F¢\u0006\u0006\u001a\u0004\b0\u0010\u001dR\u0013\u0010>\u001a\u0004\u0018\u00010\u001b8F¢\u0006\u0006\u001a\u0004\b7\u0010\u001dR\u0013\u0010?\u001a\u0004\u0018\u00010\u001b8F¢\u0006\u0006\u001a\u0004\b$\u0010\u001d¨\u0006A"}, d2 = {"Lcom/kakao/talk/bubble/leverage/model/component/Profile;", "LTm/b;", "Lcom/kakao/talk/bubble/leverage/model/component/Thumbnail;", "thumbnail", "background", "Lcom/kakao/talk/bubble/leverage/model/component/TitleDesc;", "titleDesc", "Lcom/kakao/talk/bubble/leverage/model/component/Link;", "link", "<init>", "(Lcom/kakao/talk/bubble/leverage/model/component/Thumbnail;Lcom/kakao/talk/bubble/leverage/model/component/Thumbnail;Lcom/kakao/talk/bubble/leverage/model/component/TitleDesc;Lcom/kakao/talk/bubble/leverage/model/component/Link;)V", "", "seen0", "LQy0/T0;", "serializationConstructorMarker", "(ILcom/kakao/talk/bubble/leverage/model/component/Thumbnail;Lcom/kakao/talk/bubble/leverage/model/component/Thumbnail;Lcom/kakao/talk/bubble/leverage/model/component/TitleDesc;Lcom/kakao/talk/bubble/leverage/model/component/Link;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "f", "(Lcom/kakao/talk/bubble/leverage/model/component/Profile;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "", "isValid", "()Z", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/kakao/talk/bubble/leverage/model/component/Thumbnail;", "getThumbnail", "()Lcom/kakao/talk/bubble/leverage/model/component/Thumbnail;", "setThumbnail", "(Lcom/kakao/talk/bubble/leverage/model/component/Thumbnail;)V", "getThumbnail$annotations", "()V", "b", "getBackground", "setBackground", "getBackground$annotations", "c", "Lcom/kakao/talk/bubble/leverage/model/component/TitleDesc;", "e", "()Lcom/kakao/talk/bubble/leverage/model/component/TitleDesc;", "setTitleDesc", "(Lcom/kakao/talk/bubble/leverage/model/component/TitleDesc;)V", "getTitleDesc$annotations", "d", "Lcom/kakao/talk/bubble/leverage/model/component/Link;", "()Lcom/kakao/talk/bubble/leverage/model/component/Link;", "setLink", "(Lcom/kakao/talk/bubble/leverage/model/component/Link;)V", "getLink$annotations", "thumbnailUrl", "title", "description", "Companion", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class Profile implements b {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int e = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public Thumbnail thumbnail;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public Thumbnail background;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public TitleDesc titleDesc;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public Link link;

    /* JADX INFO: compiled from: Profile.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/bubble/leverage/model/component/Profile$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/bubble/leverage/model/component/Profile;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<Profile> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: Profile.kt */
    @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakao/talk/bubble/leverage/model/component/Profile.$serializer", "LQy0/N;", "Lcom/kakao/talk/bubble/leverage/model/component/Profile;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/bubble/leverage/model/component/Profile;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/bubble/leverage/model/component/Profile;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Deprecated
    public /* synthetic */ class a implements N<Profile> {
        public static final a a;
        public static final int b;
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            a = aVar;
            b = 8;
            J0 j0 = new J0("com.kakao.talk.bubble.leverage.model.component.Profile", aVar, 4);
            j0.p("TH", true);
            j0.p("BG", true);
            j0.p("TD", true);
            j0.p("L", true);
            descriptor = j0;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Profile deserialize(Decoder decoder) throws UnknownFieldException {
            int i;
            Thumbnail thumbnail;
            Thumbnail thumbnail2;
            TitleDesc titleDesc;
            Link link;
            Intrinsics.j(decoder, "decoder");
            SerialDescriptor serialDescriptor = descriptor;
            c cVarB = decoder.b(serialDescriptor);
            Thumbnail thumbnail3 = null;
            if (cVarB.i()) {
                Thumbnail.a aVar = Thumbnail.a.a;
                Thumbnail thumbnail4 = (Thumbnail) cVarB.y(serialDescriptor, 0, aVar, (Object) null);
                Thumbnail thumbnail5 = (Thumbnail) cVarB.y(serialDescriptor, 1, aVar, (Object) null);
                TitleDesc titleDesc2 = (TitleDesc) cVarB.y(serialDescriptor, 2, TitleDesc.a.a, (Object) null);
                thumbnail2 = thumbnail5;
                link = (Link) cVarB.y(serialDescriptor, 3, Link.a.a, (Object) null);
                titleDesc = titleDesc2;
                i = 15;
                thumbnail = thumbnail4;
            } else {
                boolean z = true;
                int i2 = 0;
                Thumbnail thumbnail6 = null;
                TitleDesc titleDesc3 = null;
                Link link2 = null;
                while (z) {
                    int iU = cVarB.u(serialDescriptor);
                    if (iU == -1) {
                        z = false;
                    } else if (iU == 0) {
                        thumbnail3 = (Thumbnail) cVarB.y(serialDescriptor, 0, Thumbnail.a.a, thumbnail3);
                        i2 |= 1;
                    } else if (iU == 1) {
                        thumbnail6 = (Thumbnail) cVarB.y(serialDescriptor, 1, Thumbnail.a.a, thumbnail6);
                        i2 |= 2;
                    } else if (iU == 2) {
                        titleDesc3 = (TitleDesc) cVarB.y(serialDescriptor, 2, TitleDesc.a.a, titleDesc3);
                        i2 |= 4;
                    } else {
                        if (iU != 3) {
                            throw new UnknownFieldException(iU);
                        }
                        link2 = (Link) cVarB.y(serialDescriptor, 3, Link.a.a, link2);
                        i2 |= 8;
                    }
                }
                i = i2;
                thumbnail = thumbnail3;
                thumbnail2 = thumbnail6;
                titleDesc = titleDesc3;
                link = link2;
            }
            cVarB.c(serialDescriptor);
            return new Profile(i, thumbnail, thumbnail2, titleDesc, link, (T0) null);
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final void serialize(Encoder encoder, Profile value) {
            Intrinsics.j(encoder, "encoder");
            Intrinsics.j(value, "value");
            SerialDescriptor serialDescriptor = descriptor;
            d dVarB = encoder.b(serialDescriptor);
            Profile.f(value, dVarB, serialDescriptor);
            dVarB.c(serialDescriptor);
        }

        public final KSerializer<?>[] childSerializers() {
            Thumbnail.a aVar = Thumbnail.a.a;
            return new KSerializer[]{Ny0.a.u(aVar), Ny0.a.u(aVar), Ny0.a.u(TitleDesc.a.a), Ny0.a.u(Link.a.a)};
        }

        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }
    }

    public Profile() {
        this((Thumbnail) null, (Thumbnail) null, (TitleDesc) null, (Link) null, 15, (DefaultConstructorMarker) null);
    }

    @JvmStatic
    public static final /* synthetic */ void f(Profile self, d output, SerialDescriptor serialDesc) {
        if (output.o(serialDesc, 0) || self.thumbnail != null) {
            output.z(serialDesc, 0, Thumbnail.a.a, self.thumbnail);
        }
        if (output.o(serialDesc, 1) || self.background != null) {
            output.z(serialDesc, 1, Thumbnail.a.a, self.background);
        }
        if (output.o(serialDesc, 2) || self.titleDesc != null) {
            output.z(serialDesc, 2, TitleDesc.a.a, self.titleDesc);
        }
        if (!output.o(serialDesc, 3) && self.link == null) {
            return;
        }
        output.z(serialDesc, 3, Link.a.a, self.link);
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

    public final String c() {
        Thumbnail thumbnail = this.thumbnail;
        if (thumbnail != null) {
            return thumbnail.getThumbnailUrl();
        }
        return null;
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
        if (!(other instanceof Profile)) {
            return false;
        }
        Profile profile = (Profile) other;
        return Intrinsics.e(this.thumbnail, profile.thumbnail) && Intrinsics.e(this.background, profile.background) && Intrinsics.e(this.titleDesc, profile.titleDesc) && Intrinsics.e(this.link, profile.link);
    }

    public int hashCode() {
        Thumbnail thumbnail = this.thumbnail;
        int iHashCode = (thumbnail == null ? 0 : thumbnail.hashCode()) * 31;
        Thumbnail thumbnail2 = this.background;
        int iHashCode2 = (iHashCode + (thumbnail2 == null ? 0 : thumbnail2.hashCode())) * 31;
        TitleDesc titleDesc = this.titleDesc;
        int iHashCode3 = (iHashCode2 + (titleDesc == null ? 0 : titleDesc.hashCode())) * 31;
        Link link = this.link;
        return iHashCode3 + (link != null ? link.hashCode() : 0);
    }

    @Override // Tm.b
    public boolean isValid() {
        String strD = d();
        return !(strD == null || StringsKt__StringsKt.z0(strD));
    }

    public String toString() {
        return "Profile(thumbnail=" + this.thumbnail + ", background=" + this.background + ", titleDesc=" + this.titleDesc + ", link=" + this.link + ")";
    }

    public /* synthetic */ Profile(int i, Thumbnail thumbnail, Thumbnail thumbnail2, TitleDesc titleDesc, Link link, T0 t0) {
        if ((i & 1) == 0) {
            this.thumbnail = null;
        } else {
            this.thumbnail = thumbnail;
        }
        if ((i & 2) == 0) {
            this.background = null;
        } else {
            this.background = thumbnail2;
        }
        if ((i & 4) == 0) {
            this.titleDesc = null;
        } else {
            this.titleDesc = titleDesc;
        }
        if ((i & 8) == 0) {
            this.link = null;
        } else {
            this.link = link;
        }
    }

    public Profile(Thumbnail thumbnail, Thumbnail thumbnail2, TitleDesc titleDesc, Link link) {
        this.thumbnail = thumbnail;
        this.background = thumbnail2;
        this.titleDesc = titleDesc;
        this.link = link;
    }

    public /* synthetic */ Profile(Thumbnail thumbnail, Thumbnail thumbnail2, TitleDesc titleDesc, Link link, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : thumbnail, (i & 2) != 0 ? null : thumbnail2, (i & 4) != 0 ? null : titleDesc, (i & 8) != 0 ? null : link);
    }
}
