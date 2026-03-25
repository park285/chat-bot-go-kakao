package com.kakao.talk.bubble.sharp.model;

import My0.o;
import Py0.c;
import Py0.d;
import Qy0.J0;
import Qy0.N;
import Qy0.T0;
import Qy0.X;
import Qy0.Y0;
import iq.EnumC2825b;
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

/* JADX INFO: compiled from: SearchResultButton.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b!\b\u0087\b\u0018\u0000 B2\u00020\u0001:\u0002\u001cBBc\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\f\u0010\rBg\b\u0010\u0012\u0006\u0010\u000e\u001a\u00020\b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\f\u0010\u0011J'\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0011\u0010\u001a\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0011\u0010\u001c\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u001c\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001bJ\u0010\u0010\u001e\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010#\u001a\u00020\"2\b\u0010!\u001a\u0004\u0018\u00010 HÖ\u0003¢\u0006\u0004\b#\u0010$R*\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u001c\u0010%\u0012\u0004\b)\u0010*\u001a\u0004\b&\u0010\u001b\"\u0004\b'\u0010(R*\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u001a\u0010%\u0012\u0004\b-\u0010*\u001a\u0004\b+\u0010\u001b\"\u0004\b,\u0010(R*\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b.\u0010%\u0012\u0004\b1\u0010*\u001a\u0004\b/\u0010\u001b\"\u0004\b0\u0010(R*\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b2\u0010%\u0012\u0004\b5\u0010*\u001a\u0004\b3\u0010\u001b\"\u0004\b4\u0010(R*\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b&\u0010%\u0012\u0004\b7\u0010*\u001a\u0004\b2\u0010\u001b\"\u0004\b6\u0010(R(\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b8\u00109\u0012\u0004\b=\u0010*\u001a\u0004\b:\u0010\u001f\"\u0004\b;\u0010<R(\u0010\n\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b:\u00109\u0012\u0004\b?\u0010*\u001a\u0004\b.\u0010\u001f\"\u0004\b>\u0010<R*\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0018\u0010%\u0012\u0004\bA\u0010*\u001a\u0004\b8\u0010\u001b\"\u0004\b@\u0010(¨\u0006C"}, d2 = {"Lcom/kakao/talk/bubble/sharp/model/SearchResultButton;", "Lqn/a;", "", "title", "link", "linkAndroid", "linkCustomAndroid", "imageUrl", "", "width", "height", "type", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;)V", "seen0", "LQy0/T0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "h", "(Lcom/kakao/talk/bubble/sharp/model/SearchResultButton;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "b", "()Ljava/lang/String;", "a", "toString", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "e", "setTitle", "(Ljava/lang/String;)V", "getTitle$annotations", "()V", "getLink", "setLink", "getLink$annotations", "c", "getLinkAndroid", "setLinkAndroid", "getLinkAndroid$annotations", "d", "getLinkCustomAndroid", "setLinkCustomAndroid", "getLinkCustomAndroid$annotations", "setImageUrl", "getImageUrl$annotations", "f", "I", "g", "setWidth", "(I)V", "getWidth$annotations", "setHeight", "getHeight$annotations", "setType", "getType$annotations", "Companion", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SearchResultButton implements qn.a {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int i = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public String title;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public String link;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public String linkAndroid;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public String linkCustomAndroid;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public String imageUrl;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    public int width;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    public int height;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    public String type;

    /* JADX INFO: compiled from: SearchResultButton.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/bubble/sharp/model/SearchResultButton$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/bubble/sharp/model/SearchResultButton;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<SearchResultButton> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: SearchResultButton.kt */
    @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakao/talk/bubble/sharp/model/SearchResultButton.$serializer", "LQy0/N;", "Lcom/kakao/talk/bubble/sharp/model/SearchResultButton;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/bubble/sharp/model/SearchResultButton;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/bubble/sharp/model/SearchResultButton;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Deprecated
    public /* synthetic */ class a implements N<SearchResultButton> {
        public static final a a;
        public static final int b;
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            a = aVar;
            b = 8;
            J0 j0 = new J0("com.kakao.talk.bubble.sharp.model.SearchResultButton", aVar, 8);
            j0.p("T", true);
            j0.p("L", true);
            j0.p("LA", true);
            j0.p("LCA", true);
            j0.p("I", true);
            j0.p("W", true);
            j0.p("H", true);
            j0.p("TP", true);
            descriptor = j0;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final SearchResultButton deserialize(Decoder decoder) throws UnknownFieldException {
            int i;
            String str;
            String str2;
            String str3;
            int i2;
            int i3;
            String str4;
            String str5;
            String str6;
            Intrinsics.j(decoder, "decoder");
            SerialDescriptor serialDescriptor = descriptor;
            c cVarB = decoder.b(serialDescriptor);
            int i4 = 7;
            if (cVarB.i()) {
                Y0 y0 = Y0.a;
                String str7 = (String) cVarB.y(serialDescriptor, 0, y0, (Object) null);
                String str8 = (String) cVarB.y(serialDescriptor, 1, y0, (Object) null);
                String str9 = (String) cVarB.y(serialDescriptor, 2, y0, (Object) null);
                String str10 = (String) cVarB.y(serialDescriptor, 3, y0, (Object) null);
                String str11 = (String) cVarB.y(serialDescriptor, 4, y0, (Object) null);
                int iE = cVarB.e(serialDescriptor, 5);
                int iE2 = cVarB.e(serialDescriptor, 6);
                str = (String) cVarB.y(serialDescriptor, 7, y0, (Object) null);
                i = 255;
                i2 = iE2;
                i3 = iE;
                str3 = str10;
                str2 = str11;
                str6 = str9;
                str5 = str8;
                str4 = str7;
            } else {
                boolean z = true;
                int i5 = 0;
                int iE3 = 0;
                String str12 = null;
                String str13 = null;
                String str14 = null;
                String str15 = null;
                String str16 = null;
                int iE4 = 0;
                String str17 = null;
                while (z) {
                    int iU = cVarB.u(serialDescriptor);
                    switch (iU) {
                        case -1:
                            z = false;
                            i4 = 7;
                            break;
                        case 0:
                            str14 = (String) cVarB.y(serialDescriptor, 0, Y0.a, str14);
                            i5 |= 1;
                            i4 = 7;
                            break;
                        case 1:
                            str15 = (String) cVarB.y(serialDescriptor, 1, Y0.a, str15);
                            i5 |= 2;
                            i4 = 7;
                            break;
                        case 2:
                            str16 = (String) cVarB.y(serialDescriptor, 2, Y0.a, str16);
                            i5 |= 4;
                            i4 = 7;
                            break;
                        case 3:
                            str17 = (String) cVarB.y(serialDescriptor, 3, Y0.a, str17);
                            i5 |= 8;
                            i4 = 7;
                            break;
                        case 4:
                            str13 = (String) cVarB.y(serialDescriptor, 4, Y0.a, str13);
                            i5 |= 16;
                            break;
                        case 5:
                            iE3 = cVarB.e(serialDescriptor, 5);
                            i5 |= 32;
                            break;
                        case 6:
                            iE4 = cVarB.e(serialDescriptor, 6);
                            i5 |= 64;
                            break;
                        case 7:
                            str12 = (String) cVarB.y(serialDescriptor, i4, Y0.a, str12);
                            i5 |= EnumC2825b.GCM_TAG_BITS_LENGTH;
                            break;
                        default:
                            throw new UnknownFieldException(iU);
                    }
                }
                i = i5;
                str = str12;
                str2 = str13;
                str3 = str17;
                i2 = iE4;
                i3 = iE3;
                str4 = str14;
                str5 = str15;
                str6 = str16;
            }
            cVarB.c(serialDescriptor);
            return new SearchResultButton(i, str4, str5, str6, str3, str2, i3, i2, str, (T0) null);
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final void serialize(Encoder encoder, SearchResultButton value) {
            Intrinsics.j(encoder, "encoder");
            Intrinsics.j(value, "value");
            SerialDescriptor serialDescriptor = descriptor;
            d dVarB = encoder.b(serialDescriptor);
            SearchResultButton.h(value, dVarB, serialDescriptor);
            dVarB.c(serialDescriptor);
        }

        public final KSerializer<?>[] childSerializers() {
            Y0 y0 = Y0.a;
            KSerializer<?> kSerializerU = Ny0.a.u(y0);
            KSerializer<?> kSerializerU2 = Ny0.a.u(y0);
            KSerializer<?> kSerializerU3 = Ny0.a.u(y0);
            KSerializer<?> kSerializerU4 = Ny0.a.u(y0);
            KSerializer<?> kSerializerU5 = Ny0.a.u(y0);
            KSerializer<?> kSerializerU6 = Ny0.a.u(y0);
            X x = X.a;
            return new KSerializer[]{kSerializerU, kSerializerU2, kSerializerU3, kSerializerU4, kSerializerU5, x, x, kSerializerU6};
        }

        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }
    }

    public SearchResultButton() {
        this((String) null, (String) null, (String) null, (String) null, (String) null, 0, 0, (String) null, 255, (DefaultConstructorMarker) null);
    }

    @JvmStatic
    public static final /* synthetic */ void h(SearchResultButton self, d output, SerialDescriptor serialDesc) {
        if (output.o(serialDesc, 0) || self.title != null) {
            output.z(serialDesc, 0, Y0.a, self.title);
        }
        if (output.o(serialDesc, 1) || self.link != null) {
            output.z(serialDesc, 1, Y0.a, self.link);
        }
        if (output.o(serialDesc, 2) || self.linkAndroid != null) {
            output.z(serialDesc, 2, Y0.a, self.linkAndroid);
        }
        if (output.o(serialDesc, 3) || self.linkCustomAndroid != null) {
            output.z(serialDesc, 3, Y0.a, self.linkCustomAndroid);
        }
        if (output.o(serialDesc, 4) || self.imageUrl != null) {
            output.z(serialDesc, 4, Y0.a, self.imageUrl);
        }
        if (output.o(serialDesc, 5) || self.width != 0) {
            output.l(serialDesc, 5, self.width);
        }
        if (output.o(serialDesc, 6) || self.height != 0) {
            output.l(serialDesc, 6, self.height);
        }
        if (!output.o(serialDesc, 7) && self.type == null) {
            return;
        }
        output.z(serialDesc, 7, Y0.a, self.type);
    }

    @Override // qn.a
    /* JADX INFO: renamed from: a */
    public String getLink() {
        String str = this.linkAndroid;
        return (str == null || StringsKt__StringsKt.z0(str)) ? this.link : this.linkAndroid;
    }

    @Override // qn.a
    /* JADX INFO: renamed from: b, reason: from getter */
    public String getLinkCustomAndroid() {
        return this.linkCustomAndroid;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getHeight() {
        return this.height;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getImageUrl() {
        return this.imageUrl;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SearchResultButton)) {
            return false;
        }
        SearchResultButton searchResultButton = (SearchResultButton) other;
        return Intrinsics.e(this.title, searchResultButton.title) && Intrinsics.e(this.link, searchResultButton.link) && Intrinsics.e(this.linkAndroid, searchResultButton.linkAndroid) && Intrinsics.e(this.linkCustomAndroid, searchResultButton.linkCustomAndroid) && Intrinsics.e(this.imageUrl, searchResultButton.imageUrl) && this.width == searchResultButton.width && this.height == searchResultButton.height && Intrinsics.e(this.type, searchResultButton.type);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final int getWidth() {
        return this.width;
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.link;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.linkAndroid;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.linkCustomAndroid;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.imageUrl;
        int iHashCode5 = (((((iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31) + Integer.hashCode(this.width)) * 31) + Integer.hashCode(this.height)) * 31;
        String str6 = this.type;
        return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
    }

    public String toString() {
        return "SearchResultButton(title=" + this.title + ", link=" + this.link + ", linkAndroid=" + this.linkAndroid + ", linkCustomAndroid=" + this.linkCustomAndroid + ", imageUrl=" + this.imageUrl + ", width=" + this.width + ", height=" + this.height + ", type=" + this.type + ")";
    }

    public /* synthetic */ SearchResultButton(int i2, String str, String str2, String str3, String str4, String str5, int i3, int i4, String str6, T0 t0) {
        if ((i2 & 1) == 0) {
            this.title = null;
        } else {
            this.title = str;
        }
        if ((i2 & 2) == 0) {
            this.link = null;
        } else {
            this.link = str2;
        }
        if ((i2 & 4) == 0) {
            this.linkAndroid = null;
        } else {
            this.linkAndroid = str3;
        }
        if ((i2 & 8) == 0) {
            this.linkCustomAndroid = null;
        } else {
            this.linkCustomAndroid = str4;
        }
        if ((i2 & 16) == 0) {
            this.imageUrl = null;
        } else {
            this.imageUrl = str5;
        }
        if ((i2 & 32) == 0) {
            this.width = 0;
        } else {
            this.width = i3;
        }
        if ((i2 & 64) == 0) {
            this.height = 0;
        } else {
            this.height = i4;
        }
        if ((i2 & EnumC2825b.GCM_TAG_BITS_LENGTH) == 0) {
            this.type = null;
        } else {
            this.type = str6;
        }
    }

    public SearchResultButton(String str, String str2, String str3, String str4, String str5, int i2, int i3, String str6) {
        this.title = str;
        this.link = str2;
        this.linkAndroid = str3;
        this.linkCustomAndroid = str4;
        this.imageUrl = str5;
        this.width = i2;
        this.height = i3;
        this.type = str6;
    }

    public /* synthetic */ SearchResultButton(String str, String str2, String str3, String str4, String str5, int i2, int i3, String str6, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? null : str, (i4 & 2) != 0 ? null : str2, (i4 & 4) != 0 ? null : str3, (i4 & 8) != 0 ? null : str4, (i4 & 16) != 0 ? null : str5, (i4 & 32) != 0 ? 0 : i2, (i4 & 64) != 0 ? 0 : i3, (i4 & EnumC2825b.GCM_TAG_BITS_LENGTH) != 0 ? null : str6);
    }
}
