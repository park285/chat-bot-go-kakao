package com.kakao.talk.bubble.leverage.model.component;

import My0.o;
import Py0.c;
import Py0.d;
import Qy0.J0;
import Qy0.N;
import Qy0.T0;
import Qy0.Y0;
import Tm.b;
import com.kakao.talk.bubble.leverage.model.component.Link;
import com.kakao.talk.bubble.leverage.model.component.Thumbnail;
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

/* JADX INFO: compiled from: ThumbnailListItem.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u0017\b\u0087\b\u0018\u0000 42\u00020\u0001:\u0002\"4B+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tB9\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\b\u0010\u000eJ'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010 \u001a\u00020\u00172\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eHÖ\u0003¢\u0006\u0004\b \u0010!R*\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\"\u0010#\u0012\u0004\b(\u0010)\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R*\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b*\u0010+\u0012\u0004\b/\u0010)\u001a\u0004\b*\u0010,\"\u0004\b-\u0010.R*\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b$\u00100\u0012\u0004\b3\u0010)\u001a\u0004\b\"\u0010\u001b\"\u0004\b1\u00102¨\u00065"}, d2 = {"Lcom/kakao/talk/bubble/leverage/model/component/ThumbnailListItem;", "LTm/b;", "Lcom/kakao/talk/bubble/leverage/model/component/Thumbnail;", "thumbnail", "Lcom/kakao/talk/bubble/leverage/model/component/Link;", "link", "", "altText", "<init>", "(Lcom/kakao/talk/bubble/leverage/model/component/Thumbnail;Lcom/kakao/talk/bubble/leverage/model/component/Link;Ljava/lang/String;)V", "", "seen0", "LQy0/T0;", "serializationConstructorMarker", "(ILcom/kakao/talk/bubble/leverage/model/component/Thumbnail;Lcom/kakao/talk/bubble/leverage/model/component/Link;Ljava/lang/String;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "d", "(Lcom/kakao/talk/bubble/leverage/model/component/ThumbnailListItem;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "", "isValid", "()Z", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/kakao/talk/bubble/leverage/model/component/Thumbnail;", "c", "()Lcom/kakao/talk/bubble/leverage/model/component/Thumbnail;", "setThumbnail", "(Lcom/kakao/talk/bubble/leverage/model/component/Thumbnail;)V", "getThumbnail$annotations", "()V", "b", "Lcom/kakao/talk/bubble/leverage/model/component/Link;", "()Lcom/kakao/talk/bubble/leverage/model/component/Link;", "setLink", "(Lcom/kakao/talk/bubble/leverage/model/component/Link;)V", "getLink$annotations", "Ljava/lang/String;", "setAltText", "(Ljava/lang/String;)V", "getAltText$annotations", "Companion", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ThumbnailListItem implements b {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int d = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public Thumbnail thumbnail;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public Link link;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public String altText;

    /* JADX INFO: compiled from: ThumbnailListItem.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/bubble/leverage/model/component/ThumbnailListItem$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/bubble/leverage/model/component/ThumbnailListItem;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<ThumbnailListItem> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: ThumbnailListItem.kt */
    @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakao/talk/bubble/leverage/model/component/ThumbnailListItem.$serializer", "LQy0/N;", "Lcom/kakao/talk/bubble/leverage/model/component/ThumbnailListItem;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/bubble/leverage/model/component/ThumbnailListItem;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/bubble/leverage/model/component/ThumbnailListItem;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Deprecated
    public /* synthetic */ class a implements N<ThumbnailListItem> {
        public static final a a;
        public static final int b;
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            a = aVar;
            b = 8;
            J0 j0 = new J0("com.kakao.talk.bubble.leverage.model.component.ThumbnailListItem", aVar, 3);
            j0.p("TH", true);
            j0.p("L", true);
            j0.p("ALT", true);
            descriptor = j0;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ThumbnailListItem deserialize(Decoder decoder) throws UnknownFieldException {
            int i;
            Thumbnail thumbnail;
            Link link;
            String str;
            Intrinsics.j(decoder, "decoder");
            SerialDescriptor serialDescriptor = descriptor;
            c cVarB = decoder.b(serialDescriptor);
            Thumbnail thumbnail2 = null;
            if (cVarB.i()) {
                Thumbnail thumbnail3 = (Thumbnail) cVarB.y(serialDescriptor, 0, Thumbnail.a.a, (Object) null);
                Link link2 = (Link) cVarB.y(serialDescriptor, 1, Link.a.a, (Object) null);
                thumbnail = thumbnail3;
                str = (String) cVarB.y(serialDescriptor, 2, Y0.a, (Object) null);
                link = link2;
                i = 7;
            } else {
                boolean z = true;
                int i2 = 0;
                Link link3 = null;
                String str2 = null;
                while (z) {
                    int iU = cVarB.u(serialDescriptor);
                    if (iU == -1) {
                        z = false;
                    } else if (iU == 0) {
                        thumbnail2 = (Thumbnail) cVarB.y(serialDescriptor, 0, Thumbnail.a.a, thumbnail2);
                        i2 |= 1;
                    } else if (iU == 1) {
                        link3 = (Link) cVarB.y(serialDescriptor, 1, Link.a.a, link3);
                        i2 |= 2;
                    } else {
                        if (iU != 2) {
                            throw new UnknownFieldException(iU);
                        }
                        str2 = (String) cVarB.y(serialDescriptor, 2, Y0.a, str2);
                        i2 |= 4;
                    }
                }
                i = i2;
                thumbnail = thumbnail2;
                link = link3;
                str = str2;
            }
            cVarB.c(serialDescriptor);
            return new ThumbnailListItem(i, thumbnail, link, str, (T0) null);
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final void serialize(Encoder encoder, ThumbnailListItem value) {
            Intrinsics.j(encoder, "encoder");
            Intrinsics.j(value, "value");
            SerialDescriptor serialDescriptor = descriptor;
            d dVarB = encoder.b(serialDescriptor);
            ThumbnailListItem.d(value, dVarB, serialDescriptor);
            dVarB.c(serialDescriptor);
        }

        public final KSerializer<?>[] childSerializers() {
            return new KSerializer[]{Ny0.a.u(Thumbnail.a.a), Ny0.a.u(Link.a.a), Ny0.a.u(Y0.a)};
        }

        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }
    }

    public ThumbnailListItem() {
        this((Thumbnail) null, (Link) null, (String) null, 7, (DefaultConstructorMarker) null);
    }

    @JvmStatic
    public static final /* synthetic */ void d(ThumbnailListItem self, d output, SerialDescriptor serialDesc) {
        if (output.o(serialDesc, 0) || self.thumbnail != null) {
            output.z(serialDesc, 0, Thumbnail.a.a, self.thumbnail);
        }
        if (output.o(serialDesc, 1) || self.link != null) {
            output.z(serialDesc, 1, Link.a.a, self.link);
        }
        if (!output.o(serialDesc, 2) && self.altText == null) {
            return;
        }
        output.z(serialDesc, 2, Y0.a, self.altText);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getAltText() {
        return this.altText;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Link getLink() {
        return this.link;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Thumbnail getThumbnail() {
        return this.thumbnail;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ThumbnailListItem)) {
            return false;
        }
        ThumbnailListItem thumbnailListItem = (ThumbnailListItem) other;
        return Intrinsics.e(this.thumbnail, thumbnailListItem.thumbnail) && Intrinsics.e(this.link, thumbnailListItem.link) && Intrinsics.e(this.altText, thumbnailListItem.altText);
    }

    public int hashCode() {
        Thumbnail thumbnail = this.thumbnail;
        int iHashCode = (thumbnail == null ? 0 : thumbnail.hashCode()) * 31;
        Link link = this.link;
        int iHashCode2 = (iHashCode + (link == null ? 0 : link.hashCode())) * 31;
        String str = this.altText;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    @Override // Tm.b
    public boolean isValid() {
        Thumbnail thumbnail = this.thumbnail;
        if (thumbnail != null) {
            return thumbnail.isValid();
        }
        return false;
    }

    public String toString() {
        return "ThumbnailListItem(thumbnail=" + this.thumbnail + ", link=" + this.link + ", altText=" + this.altText + ")";
    }

    public /* synthetic */ ThumbnailListItem(int i, Thumbnail thumbnail, Link link, String str, T0 t0) {
        if ((i & 1) == 0) {
            this.thumbnail = null;
        } else {
            this.thumbnail = thumbnail;
        }
        if ((i & 2) == 0) {
            this.link = null;
        } else {
            this.link = link;
        }
        if ((i & 4) == 0) {
            this.altText = null;
        } else {
            this.altText = str;
        }
    }

    public ThumbnailListItem(Thumbnail thumbnail, Link link, String str) {
        this.thumbnail = thumbnail;
        this.link = link;
        this.altText = str;
    }

    public /* synthetic */ ThumbnailListItem(Thumbnail thumbnail, Link link, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : thumbnail, (i & 2) != 0 ? null : link, (i & 4) != 0 ? null : str);
    }
}
