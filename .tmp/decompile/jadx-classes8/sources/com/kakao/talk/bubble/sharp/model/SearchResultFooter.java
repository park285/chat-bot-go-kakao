package com.kakao.talk.bubble.sharp.model;

import My0.o;
import My0.p;
import Py0.c;
import Py0.d;
import Qy0.J0;
import Qy0.N;
import Qy0.T0;
import Qy0.Y0;
import Qy0.f;
import com.kakao.talk.bubble.sharp.model.SearchResultButton;
import iq.EnumC2825b;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: SearchResultFooter.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\b%\b\u0087\b\u0018\u0000 I2\u00020\u0001:\u0002!IBm\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eBq\b\u0010\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\r\u0010\u0013J'\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001d\u0010\u001eJ\u0011\u0010\u001f\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u001f\u0010 J\u0011\u0010!\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b!\u0010 J\u0010\u0010\"\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\"\u0010 J\u0010\u0010#\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b#\u0010$J\u001a\u0010'\u001a\u00020\u001c2\b\u0010&\u001a\u0004\u0018\u00010%HÖ\u0003¢\u0006\u0004\b'\u0010(R*\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b!\u0010)\u0012\u0004\b-\u0010.\u001a\u0004\b*\u0010 \"\u0004\b+\u0010,R*\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u001f\u0010)\u0012\u0004\b1\u0010.\u001a\u0004\b/\u0010 \"\u0004\b0\u0010,R*\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b2\u0010)\u0012\u0004\b5\u0010.\u001a\u0004\b3\u0010 \"\u0004\b4\u0010,R*\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b6\u0010)\u0012\u0004\b9\u0010.\u001a\u0004\b7\u0010 \"\u0004\b8\u0010,R*\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u001d\u0010)\u0012\u0004\b<\u0010.\u001a\u0004\b:\u0010 \"\u0004\b;\u0010,R*\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u001a\u0010)\u0012\u0004\b?\u0010.\u001a\u0004\b=\u0010 \"\u0004\b>\u0010,R*\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b@\u0010)\u0012\u0004\bC\u0010.\u001a\u0004\bA\u0010 \"\u0004\bB\u0010,R0\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\t\u0010D\u0012\u0004\bH\u0010.\u001a\u0004\b6\u0010E\"\u0004\bF\u0010G¨\u0006J"}, d2 = {"Lcom/kakao/talk/bubble/sharp/model/SearchResultFooter;", "Lqn/a;", "", "link", "title", "imageUrl", "linkAndroid", "linkCustomAndroid", "w", "h", "", "Lcom/kakao/talk/bubble/sharp/model/SearchResultButton;", "buttons", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "", "seen0", "LQy0/T0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "f", "(Lcom/kakao/talk/bubble/sharp/model/SearchResultFooter;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "", "e", "()Z", "b", "()Ljava/lang/String;", "a", "toString", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getLink", "setLink", "(Ljava/lang/String;)V", "getLink$annotations", "()V", "getTitle", "setTitle", "getTitle$annotations", "c", "getImageUrl", "setImageUrl", "getImageUrl$annotations", "d", "getLinkAndroid", "setLinkAndroid", "getLinkAndroid$annotations", "getLinkCustomAndroid", "setLinkCustomAndroid", "getLinkCustomAndroid$annotations", "getW", "setW", "getW$annotations", "g", "getH", "setH", "getH$annotations", "Ljava/util/List;", "()Ljava/util/List;", "setButtons", "(Ljava/util/List;)V", "getButtons$annotations", "Companion", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SearchResultFooter implements qn.a {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int i = 8;

    @JvmField
    public static final KSerializer<Object>[] j = {null, null, null, null, null, null, null, new f<>(SearchResultButton.a.a)};

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public String link;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public String title;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public String imageUrl;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public String linkAndroid;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public String linkCustomAndroid;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    public String w;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    public String h;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    public List<SearchResultButton> buttons;

    /* JADX INFO: compiled from: SearchResultFooter.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/bubble/sharp/model/SearchResultFooter$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/bubble/sharp/model/SearchResultFooter;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<SearchResultFooter> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: SearchResultFooter.kt */
    @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakao/talk/bubble/sharp/model/SearchResultFooter.$serializer", "LQy0/N;", "Lcom/kakao/talk/bubble/sharp/model/SearchResultFooter;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/bubble/sharp/model/SearchResultFooter;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/bubble/sharp/model/SearchResultFooter;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Deprecated
    public /* synthetic */ class a implements N<SearchResultFooter> {
        public static final a a;
        public static final int b;
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            a = aVar;
            b = 8;
            J0 j0 = new J0("com.kakao.talk.bubble.sharp.model.SearchResultFooter", aVar, 8);
            j0.p("L", true);
            j0.p("T", true);
            j0.p("I", true);
            j0.p("LA", true);
            j0.p("LCA", true);
            j0.p("W", true);
            j0.p("H", true);
            j0.p("BU", true);
            descriptor = j0;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final SearchResultFooter deserialize(Decoder decoder) throws UnknownFieldException {
            int i;
            List list;
            String str;
            String str2;
            String str3;
            String str4;
            String str5;
            String str6;
            String str7;
            Intrinsics.j(decoder, "decoder");
            SerialDescriptor serialDescriptor = descriptor;
            c cVarB = decoder.b(serialDescriptor);
            My0.c[] cVarArr = SearchResultFooter.j;
            int i2 = 6;
            String str8 = null;
            if (cVarB.i()) {
                Y0 y0 = Y0.a;
                String str9 = (String) cVarB.y(serialDescriptor, 0, y0, (Object) null);
                String str10 = (String) cVarB.y(serialDescriptor, 1, y0, (Object) null);
                String str11 = (String) cVarB.y(serialDescriptor, 2, y0, (Object) null);
                String str12 = (String) cVarB.y(serialDescriptor, 3, y0, (Object) null);
                String str13 = (String) cVarB.y(serialDescriptor, 4, y0, (Object) null);
                String str14 = (String) cVarB.y(serialDescriptor, 5, y0, (Object) null);
                String str15 = (String) cVarB.y(serialDescriptor, 6, y0, (Object) null);
                list = (List) cVarB.y(serialDescriptor, 7, cVarArr[7], (Object) null);
                str = str15;
                i = 255;
                str2 = str14;
                str7 = str12;
                str3 = str13;
                str6 = str11;
                str5 = str10;
                str4 = str9;
            } else {
                boolean z = true;
                int i3 = 0;
                List list2 = null;
                String str16 = null;
                String str17 = null;
                String str18 = null;
                String str19 = null;
                String str20 = null;
                String str21 = null;
                while (z) {
                    int iU = cVarB.u(serialDescriptor);
                    switch (iU) {
                        case -1:
                            z = false;
                            i2 = 6;
                            break;
                        case 0:
                            str8 = (String) cVarB.y(serialDescriptor, 0, Y0.a, str8);
                            i3 |= 1;
                            i2 = 6;
                            break;
                        case 1:
                            str19 = (String) cVarB.y(serialDescriptor, 1, Y0.a, str19);
                            i3 |= 2;
                            i2 = 6;
                            break;
                        case 2:
                            str20 = (String) cVarB.y(serialDescriptor, 2, Y0.a, str20);
                            i3 |= 4;
                            i2 = 6;
                            break;
                        case 3:
                            str21 = (String) cVarB.y(serialDescriptor, 3, Y0.a, str21);
                            i3 |= 8;
                            i2 = 6;
                            break;
                        case 4:
                            str18 = (String) cVarB.y(serialDescriptor, 4, Y0.a, str18);
                            i3 |= 16;
                            i2 = 6;
                            break;
                        case 5:
                            str17 = (String) cVarB.y(serialDescriptor, 5, Y0.a, str17);
                            i3 |= 32;
                            break;
                        case 6:
                            str16 = (String) cVarB.y(serialDescriptor, i2, Y0.a, str16);
                            i3 |= 64;
                            break;
                        case 7:
                            list2 = (List) cVarB.y(serialDescriptor, 7, cVarArr[7], list2);
                            i3 |= EnumC2825b.GCM_TAG_BITS_LENGTH;
                            break;
                        default:
                            throw new UnknownFieldException(iU);
                    }
                }
                i = i3;
                list = list2;
                str = str16;
                str2 = str17;
                str3 = str18;
                str4 = str8;
                str5 = str19;
                str6 = str20;
                str7 = str21;
            }
            cVarB.c(serialDescriptor);
            return new SearchResultFooter(i, str4, str5, str6, str7, str3, str2, str, list, (T0) null);
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final void serialize(Encoder encoder, SearchResultFooter value) {
            Intrinsics.j(encoder, "encoder");
            Intrinsics.j(value, "value");
            SerialDescriptor serialDescriptor = descriptor;
            d dVarB = encoder.b(serialDescriptor);
            SearchResultFooter.f(value, dVarB, serialDescriptor);
            dVarB.c(serialDescriptor);
        }

        public final KSerializer<?>[] childSerializers() {
            KSerializer[] kSerializerArr = SearchResultFooter.j;
            Y0 y0 = Y0.a;
            return new KSerializer[]{Ny0.a.u(y0), Ny0.a.u(y0), Ny0.a.u(y0), Ny0.a.u(y0), Ny0.a.u(y0), Ny0.a.u(y0), Ny0.a.u(y0), Ny0.a.u(kSerializerArr[7])};
        }

        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }
    }

    public SearchResultFooter() {
        this((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (List) null, 255, (DefaultConstructorMarker) null);
    }

    @JvmStatic
    public static final /* synthetic */ void f(SearchResultFooter self, d output, SerialDescriptor serialDesc) {
        p[] pVarArr = j;
        if (output.o(serialDesc, 0) || self.link != null) {
            output.z(serialDesc, 0, Y0.a, self.link);
        }
        if (output.o(serialDesc, 1) || self.title != null) {
            output.z(serialDesc, 1, Y0.a, self.title);
        }
        if (output.o(serialDesc, 2) || self.imageUrl != null) {
            output.z(serialDesc, 2, Y0.a, self.imageUrl);
        }
        if (output.o(serialDesc, 3) || self.linkAndroid != null) {
            output.z(serialDesc, 3, Y0.a, self.linkAndroid);
        }
        if (output.o(serialDesc, 4) || self.linkCustomAndroid != null) {
            output.z(serialDesc, 4, Y0.a, self.linkCustomAndroid);
        }
        if (output.o(serialDesc, 5) || self.w != null) {
            output.z(serialDesc, 5, Y0.a, self.w);
        }
        if (output.o(serialDesc, 6) || self.h != null) {
            output.z(serialDesc, 6, Y0.a, self.h);
        }
        if (!output.o(serialDesc, 7) && self.buttons == null) {
            return;
        }
        output.z(serialDesc, 7, pVarArr[7], self.buttons);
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

    public final List<SearchResultButton> d() {
        return this.buttons;
    }

    public final boolean e() {
        List<SearchResultButton> list = this.buttons;
        if (list == null || list.isEmpty()) {
            return false;
        }
        return Intrinsics.e("more", list.get(0).getType());
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SearchResultFooter)) {
            return false;
        }
        SearchResultFooter searchResultFooter = (SearchResultFooter) other;
        return Intrinsics.e(this.link, searchResultFooter.link) && Intrinsics.e(this.title, searchResultFooter.title) && Intrinsics.e(this.imageUrl, searchResultFooter.imageUrl) && Intrinsics.e(this.linkAndroid, searchResultFooter.linkAndroid) && Intrinsics.e(this.linkCustomAndroid, searchResultFooter.linkCustomAndroid) && Intrinsics.e(this.w, searchResultFooter.w) && Intrinsics.e(this.h, searchResultFooter.h) && Intrinsics.e(this.buttons, searchResultFooter.buttons);
    }

    public int hashCode() {
        String str = this.link;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.title;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.imageUrl;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.linkAndroid;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.linkCustomAndroid;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.w;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.h;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        List<SearchResultButton> list = this.buttons;
        return iHashCode7 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "SearchResultFooter(link=" + this.link + ", title=" + this.title + ", imageUrl=" + this.imageUrl + ", linkAndroid=" + this.linkAndroid + ", linkCustomAndroid=" + this.linkCustomAndroid + ", w=" + this.w + ", h=" + this.h + ", buttons=" + this.buttons + ")";
    }

    public /* synthetic */ SearchResultFooter(int i2, String str, String str2, String str3, String str4, String str5, String str6, String str7, List list, T0 t0) {
        if ((i2 & 1) == 0) {
            this.link = null;
        } else {
            this.link = str;
        }
        if ((i2 & 2) == 0) {
            this.title = null;
        } else {
            this.title = str2;
        }
        if ((i2 & 4) == 0) {
            this.imageUrl = null;
        } else {
            this.imageUrl = str3;
        }
        if ((i2 & 8) == 0) {
            this.linkAndroid = null;
        } else {
            this.linkAndroid = str4;
        }
        if ((i2 & 16) == 0) {
            this.linkCustomAndroid = null;
        } else {
            this.linkCustomAndroid = str5;
        }
        if ((i2 & 32) == 0) {
            this.w = null;
        } else {
            this.w = str6;
        }
        if ((i2 & 64) == 0) {
            this.h = null;
        } else {
            this.h = str7;
        }
        if ((i2 & EnumC2825b.GCM_TAG_BITS_LENGTH) == 0) {
            this.buttons = null;
        } else {
            this.buttons = list;
        }
    }

    public SearchResultFooter(String str, String str2, String str3, String str4, String str5, String str6, String str7, List<SearchResultButton> list) {
        this.link = str;
        this.title = str2;
        this.imageUrl = str3;
        this.linkAndroid = str4;
        this.linkCustomAndroid = str5;
        this.w = str6;
        this.h = str7;
        this.buttons = list;
    }

    public /* synthetic */ SearchResultFooter(String str, String str2, String str3, String str4, String str5, String str6, String str7, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : str3, (i2 & 8) != 0 ? null : str4, (i2 & 16) != 0 ? null : str5, (i2 & 32) != 0 ? null : str6, (i2 & 64) != 0 ? null : str7, (i2 & EnumC2825b.GCM_TAG_BITS_LENGTH) != 0 ? null : list);
    }
}
