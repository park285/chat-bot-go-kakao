package com.kakao.talk.bubble.leverage.model.component;

import My0.o;
import Py0.c;
import Py0.d;
import Qy0.J0;
import Qy0.N;
import Qy0.T0;
import Qy0.Y0;
import Qy0.i;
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

/* JADX INFO: compiled from: Header.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b2\b\u0087\b\u0018\u0000 J2\u00020\u0001:\u0002%JBO\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eBW\b\u0010\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\r\u0010\u0013J'\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\u000b¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010#\u001a\u00020\u000b2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b#\u0010$R*\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b%\u0010&\u0012\u0004\b+\u0010,\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R*\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b-\u0010&\u0012\u0004\b0\u0010,\u001a\u0004\b.\u0010(\"\u0004\b/\u0010*R*\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b1\u00102\u0012\u0004\b7\u0010,\u001a\u0004\b3\u00104\"\u0004\b5\u00106R*\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b3\u00108\u0012\u0004\b<\u0010,\u001a\u0004\b-\u00109\"\u0004\b:\u0010;R*\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b=\u0010>\u0012\u0004\bA\u0010,\u001a\u0004\b%\u0010\u001f\"\u0004\b?\u0010@R*\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u001c\u0010B\u0012\u0004\bG\u0010,\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR\u0013\u0010H\u001a\u0004\u0018\u00010\t8F¢\u0006\u0006\u001a\u0004\b1\u0010\u001fR\u0011\u0010I\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b=\u0010\u001d¨\u0006K"}, d2 = {"Lcom/kakao/talk/bubble/leverage/model/component/Header;", "", "Lcom/kakao/talk/bubble/leverage/model/component/Thumbnail;", "thumbnail", "background", "Lcom/kakao/talk/bubble/leverage/model/component/TitleDesc;", "titleDesc", "Lcom/kakao/talk/bubble/leverage/model/component/Link;", "link", "", "icon", "", "top", "<init>", "(Lcom/kakao/talk/bubble/leverage/model/component/Thumbnail;Lcom/kakao/talk/bubble/leverage/model/component/Thumbnail;Lcom/kakao/talk/bubble/leverage/model/component/TitleDesc;Lcom/kakao/talk/bubble/leverage/model/component/Link;Ljava/lang/String;Ljava/lang/Boolean;)V", "", "seen0", "LQy0/T0;", "serializationConstructorMarker", "(ILcom/kakao/talk/bubble/leverage/model/component/Thumbnail;Lcom/kakao/talk/bubble/leverage/model/component/Thumbnail;Lcom/kakao/talk/bubble/leverage/model/component/TitleDesc;Lcom/kakao/talk/bubble/leverage/model/component/Link;Ljava/lang/String;Ljava/lang/Boolean;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "g", "(Lcom/kakao/talk/bubble/leverage/model/component/Header;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "f", "()Z", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/kakao/talk/bubble/leverage/model/component/Thumbnail;", "getThumbnail", "()Lcom/kakao/talk/bubble/leverage/model/component/Thumbnail;", "setThumbnail", "(Lcom/kakao/talk/bubble/leverage/model/component/Thumbnail;)V", "getThumbnail$annotations", "()V", "b", "getBackground", "setBackground", "getBackground$annotations", "c", "Lcom/kakao/talk/bubble/leverage/model/component/TitleDesc;", "d", "()Lcom/kakao/talk/bubble/leverage/model/component/TitleDesc;", "setTitleDesc", "(Lcom/kakao/talk/bubble/leverage/model/component/TitleDesc;)V", "getTitleDesc$annotations", "Lcom/kakao/talk/bubble/leverage/model/component/Link;", "()Lcom/kakao/talk/bubble/leverage/model/component/Link;", "setLink", "(Lcom/kakao/talk/bubble/leverage/model/component/Link;)V", "getLink$annotations", "e", "Ljava/lang/String;", "setIcon", "(Ljava/lang/String;)V", "getIcon$annotations", "Ljava/lang/Boolean;", "getTop", "()Ljava/lang/Boolean;", "setTop", "(Ljava/lang/Boolean;)V", "getTop$annotations", "title", "isTop", "Companion", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class Header {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int g = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public Thumbnail thumbnail;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public Thumbnail background;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public TitleDesc titleDesc;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public Link link;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public String icon;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    public Boolean top;

    /* JADX INFO: compiled from: Header.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/bubble/leverage/model/component/Header$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/bubble/leverage/model/component/Header;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<Header> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: Header.kt */
    @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakao/talk/bubble/leverage/model/component/Header.$serializer", "LQy0/N;", "Lcom/kakao/talk/bubble/leverage/model/component/Header;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/bubble/leverage/model/component/Header;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/bubble/leverage/model/component/Header;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Deprecated
    public /* synthetic */ class a implements N<Header> {
        public static final a a;
        public static final int b;
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            a = aVar;
            b = 8;
            J0 j0 = new J0("com.kakao.talk.bubble.leverage.model.component.Header", aVar, 6);
            j0.p("TH", true);
            j0.p("BG", true);
            j0.p("TD", true);
            j0.p("L", true);
            j0.p("ICO", true);
            j0.p("TOP", true);
            descriptor = j0;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Header deserialize(Decoder decoder) throws UnknownFieldException {
            int i;
            Thumbnail thumbnail;
            Thumbnail thumbnail2;
            TitleDesc titleDesc;
            Link link;
            String str;
            Boolean bool;
            Intrinsics.j(decoder, "decoder");
            SerialDescriptor serialDescriptor = descriptor;
            c cVarB = decoder.b(serialDescriptor);
            int i2 = 5;
            Thumbnail thumbnail3 = null;
            if (cVarB.i()) {
                Thumbnail.a aVar = Thumbnail.a.a;
                Thumbnail thumbnail4 = (Thumbnail) cVarB.y(serialDescriptor, 0, aVar, (Object) null);
                Thumbnail thumbnail5 = (Thumbnail) cVarB.y(serialDescriptor, 1, aVar, (Object) null);
                TitleDesc titleDesc2 = (TitleDesc) cVarB.y(serialDescriptor, 2, TitleDesc.a.a, (Object) null);
                Link link2 = (Link) cVarB.y(serialDescriptor, 3, Link.a.a, (Object) null);
                String str2 = (String) cVarB.y(serialDescriptor, 4, Y0.a, (Object) null);
                thumbnail2 = thumbnail5;
                bool = (Boolean) cVarB.y(serialDescriptor, 5, i.a, (Object) null);
                link = link2;
                str = str2;
                titleDesc = titleDesc2;
                i = 63;
                thumbnail = thumbnail4;
            } else {
                boolean z = true;
                int i3 = 0;
                Thumbnail thumbnail6 = null;
                TitleDesc titleDesc3 = null;
                Link link3 = null;
                String str3 = null;
                Boolean bool2 = null;
                while (z) {
                    int iU = cVarB.u(serialDescriptor);
                    switch (iU) {
                        case -1:
                            z = false;
                            i2 = 5;
                            break;
                        case 0:
                            thumbnail3 = (Thumbnail) cVarB.y(serialDescriptor, 0, Thumbnail.a.a, thumbnail3);
                            i3 |= 1;
                            i2 = 5;
                            break;
                        case 1:
                            thumbnail6 = (Thumbnail) cVarB.y(serialDescriptor, 1, Thumbnail.a.a, thumbnail6);
                            i3 |= 2;
                            break;
                        case 2:
                            titleDesc3 = (TitleDesc) cVarB.y(serialDescriptor, 2, TitleDesc.a.a, titleDesc3);
                            i3 |= 4;
                            break;
                        case 3:
                            link3 = (Link) cVarB.y(serialDescriptor, 3, Link.a.a, link3);
                            i3 |= 8;
                            break;
                        case 4:
                            str3 = (String) cVarB.y(serialDescriptor, 4, Y0.a, str3);
                            i3 |= 16;
                            break;
                        case 5:
                            bool2 = (Boolean) cVarB.y(serialDescriptor, i2, i.a, bool2);
                            i3 |= 32;
                            break;
                        default:
                            throw new UnknownFieldException(iU);
                    }
                }
                i = i3;
                thumbnail = thumbnail3;
                thumbnail2 = thumbnail6;
                titleDesc = titleDesc3;
                link = link3;
                str = str3;
                bool = bool2;
            }
            cVarB.c(serialDescriptor);
            return new Header(i, thumbnail, thumbnail2, titleDesc, link, str, bool, (T0) null);
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final void serialize(Encoder encoder, Header value) {
            Intrinsics.j(encoder, "encoder");
            Intrinsics.j(value, "value");
            SerialDescriptor serialDescriptor = descriptor;
            d dVarB = encoder.b(serialDescriptor);
            Header.g(value, dVarB, serialDescriptor);
            dVarB.c(serialDescriptor);
        }

        public final KSerializer<?>[] childSerializers() {
            Thumbnail.a aVar = Thumbnail.a.a;
            return new KSerializer[]{Ny0.a.u(aVar), Ny0.a.u(aVar), Ny0.a.u(TitleDesc.a.a), Ny0.a.u(Link.a.a), Ny0.a.u(Y0.a), Ny0.a.u(i.a)};
        }

        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }
    }

    public Header() {
        this((Thumbnail) null, (Thumbnail) null, (TitleDesc) null, (Link) null, (String) null, (Boolean) null, 63, (DefaultConstructorMarker) null);
    }

    @JvmStatic
    public static final /* synthetic */ void g(Header self, d output, SerialDescriptor serialDesc) {
        if (output.o(serialDesc, 0) || self.thumbnail != null) {
            output.z(serialDesc, 0, Thumbnail.a.a, self.thumbnail);
        }
        if (output.o(serialDesc, 1) || self.background != null) {
            output.z(serialDesc, 1, Thumbnail.a.a, self.background);
        }
        if (output.o(serialDesc, 2) || self.titleDesc != null) {
            output.z(serialDesc, 2, TitleDesc.a.a, self.titleDesc);
        }
        if (output.o(serialDesc, 3) || self.link != null) {
            output.z(serialDesc, 3, Link.a.a, self.link);
        }
        if (output.o(serialDesc, 4) || self.icon != null) {
            output.z(serialDesc, 4, Y0.a, self.icon);
        }
        if (!output.o(serialDesc, 5) && self.top == null) {
            return;
        }
        output.z(serialDesc, 5, i.a, self.top);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getIcon() {
        return this.icon;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Link getLink() {
        return this.link;
    }

    public final String c() {
        TitleDesc titleDesc = this.titleDesc;
        if (titleDesc != null) {
            return titleDesc.d();
        }
        return null;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final TitleDesc getTitleDesc() {
        return this.titleDesc;
    }

    public final boolean e() {
        Boolean bool = this.top;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Header)) {
            return false;
        }
        Header header = (Header) other;
        return Intrinsics.e(this.thumbnail, header.thumbnail) && Intrinsics.e(this.background, header.background) && Intrinsics.e(this.titleDesc, header.titleDesc) && Intrinsics.e(this.link, header.link) && Intrinsics.e(this.icon, header.icon) && Intrinsics.e(this.top, header.top);
    }

    public final boolean f() {
        String strC = c();
        return !(strC == null || StringsKt__StringsKt.z0(strC));
    }

    public int hashCode() {
        Thumbnail thumbnail = this.thumbnail;
        int iHashCode = (thumbnail == null ? 0 : thumbnail.hashCode()) * 31;
        Thumbnail thumbnail2 = this.background;
        int iHashCode2 = (iHashCode + (thumbnail2 == null ? 0 : thumbnail2.hashCode())) * 31;
        TitleDesc titleDesc = this.titleDesc;
        int iHashCode3 = (iHashCode2 + (titleDesc == null ? 0 : titleDesc.hashCode())) * 31;
        Link link = this.link;
        int iHashCode4 = (iHashCode3 + (link == null ? 0 : link.hashCode())) * 31;
        String str = this.icon;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.top;
        return iHashCode5 + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        return "Header(thumbnail=" + this.thumbnail + ", background=" + this.background + ", titleDesc=" + this.titleDesc + ", link=" + this.link + ", icon=" + this.icon + ", top=" + this.top + ")";
    }

    public /* synthetic */ Header(int i, Thumbnail thumbnail, Thumbnail thumbnail2, TitleDesc titleDesc, Link link, String str, Boolean bool, T0 t0) {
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
        if ((i & 16) == 0) {
            this.icon = null;
        } else {
            this.icon = str;
        }
        if ((i & 32) == 0) {
            this.top = null;
        } else {
            this.top = bool;
        }
    }

    public Header(Thumbnail thumbnail, Thumbnail thumbnail2, TitleDesc titleDesc, Link link, String str, Boolean bool) {
        this.thumbnail = thumbnail;
        this.background = thumbnail2;
        this.titleDesc = titleDesc;
        this.link = link;
        this.icon = str;
        this.top = bool;
    }

    public /* synthetic */ Header(Thumbnail thumbnail, Thumbnail thumbnail2, TitleDesc titleDesc, Link link, String str, Boolean bool, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : thumbnail, (i & 2) != 0 ? null : thumbnail2, (i & 4) != 0 ? null : titleDesc, (i & 8) != 0 ? null : link, (i & 16) != 0 ? null : str, (i & 32) != 0 ? null : bool);
    }
}
