package com.kakao.talk.bubble.sharp.model;

import My0.o;
import Py0.c;
import Py0.d;
import Qy0.J0;
import Qy0.N;
import Qy0.T0;
import Qy0.Y0;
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
import r50.j;

/* JADX INFO: compiled from: SearchResultHeader.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u0000 \"2\u00020\u0001:\u0003#\u001c\"B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005B%\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0004\u0010\nJ'\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR*\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u001c\u0010\u001d\u0012\u0004\b \u0010!\u001a\u0004\b\u001c\u0010\u001e\"\u0004\b\u001f\u0010\u0005¨\u0006$"}, d2 = {"Lcom/kakao/talk/bubble/sharp/model/SearchResultHeader;", "", "Lcom/kakao/talk/bubble/sharp/model/SearchResultHeader$SearchResultHeaderImage;", "headerImages", "<init>", "(Lcom/kakao/talk/bubble/sharp/model/SearchResultHeader$SearchResultHeaderImage;)V", "", "seen0", "LQy0/T0;", "serializationConstructorMarker", "(ILcom/kakao/talk/bubble/sharp/model/SearchResultHeader$SearchResultHeaderImage;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "b", "(Lcom/kakao/talk/bubble/sharp/model/SearchResultHeader;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/kakao/talk/bubble/sharp/model/SearchResultHeader$SearchResultHeaderImage;", "()Lcom/kakao/talk/bubble/sharp/model/SearchResultHeader$SearchResultHeaderImage;", "setHeaderImages", "getHeaderImages$annotations", "()V", "Companion", "SearchResultHeaderImage", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SearchResultHeader {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int b = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public SearchResultHeaderImage headerImages;

    /* JADX INFO: compiled from: SearchResultHeader.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/bubble/sharp/model/SearchResultHeader$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/bubble/sharp/model/SearchResultHeader;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<SearchResultHeader> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: SearchResultHeader.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b \b\u0007\u0018\u0000 42\u00020\u0001:\u0002\u001c4BO\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nBW\b\u0010\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\t\u0010\u000fJ'\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\u000b¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\u000b¢\u0006\u0004\b\u001a\u0010\u0019J\r\u0010\u001b\u001a\u00020\u000b¢\u0006\u0004\b\u001b\u0010\u0019J\u0011\u0010\u001c\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0011\u0010\u001e\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u001e\u0010\u001dR*\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u001c\u0010\u001f\u0012\u0004\b#\u0010$\u001a\u0004\b \u0010\u001d\"\u0004\b!\u0010\"R*\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u001e\u0010\u001f\u0012\u0004\b'\u0010$\u001a\u0004\b%\u0010\u001d\"\u0004\b&\u0010\"R*\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u001a\u0010\u001f\u0012\u0004\b*\u0010$\u001a\u0004\b(\u0010\u001d\"\u0004\b)\u0010\"R*\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b \u0010\u001f\u0012\u0004\b-\u0010$\u001a\u0004\b+\u0010\u001d\"\u0004\b,\u0010\"R*\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u001b\u0010\u001f\u0012\u0004\b0\u0010$\u001a\u0004\b.\u0010\u001d\"\u0004\b/\u0010\"R*\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0018\u0010\u001f\u0012\u0004\b3\u0010$\u001a\u0004\b1\u0010\u001d\"\u0004\b2\u0010\"¨\u00065"}, d2 = {"Lcom/kakao/talk/bubble/sharp/model/SearchResultHeader$SearchResultHeaderImage;", "Lqn/a;", "", "imageUrl", "w", "h", "link", "type", "pTime", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "seen0", "LQy0/T0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "g", "(Lcom/kakao/talk/bubble/sharp/model/SearchResultHeader$SearchResultHeaderImage;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "f", "()I", "c", "e", "a", "()Ljava/lang/String;", "b", "Ljava/lang/String;", "d", "setImageUrl", "(Ljava/lang/String;)V", "getImageUrl$annotations", "()V", "getW", "setW", "getW$annotations", "getH", "setH", "getH$annotations", "getLink", "setLink", "getLink$annotations", "getType", "setType", "getType$annotations", "getPTime", "setPTime", "getPTime$annotations", "Companion", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @o
    public static final class SearchResultHeaderImage implements qn.a {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int g = 8;

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public String imageUrl;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public String w;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public String h;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public String link;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public String type;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        public String pTime;

        /* JADX INFO: compiled from: SearchResultHeader.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/bubble/sharp/model/SearchResultHeader$SearchResultHeaderImage$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/bubble/sharp/model/SearchResultHeader$SearchResultHeaderImage;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            public Companion() {
            }

            public final KSerializer<SearchResultHeaderImage> serializer() {
                return a.a;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        /* JADX INFO: compiled from: SearchResultHeader.kt */
        @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakao/talk/bubble/sharp/model/SearchResultHeader.SearchResultHeaderImage.$serializer", "LQy0/N;", "Lcom/kakao/talk/bubble/sharp/model/SearchResultHeader$SearchResultHeaderImage;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/bubble/sharp/model/SearchResultHeader$SearchResultHeaderImage;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/bubble/sharp/model/SearchResultHeader$SearchResultHeaderImage;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @Deprecated
        public /* synthetic */ class a implements N<SearchResultHeaderImage> {
            public static final a a;
            public static final int b;
            private static final SerialDescriptor descriptor;

            static {
                a aVar = new a();
                a = aVar;
                b = 8;
                J0 j0 = new J0("com.kakao.talk.bubble.sharp.model.SearchResultHeader.SearchResultHeaderImage", aVar, 6);
                j0.p("I", true);
                j0.p("W", true);
                j0.p("H", true);
                j0.p("L", true);
                j0.p("TP", true);
                j0.p("PT", true);
                descriptor = j0;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final SearchResultHeaderImage deserialize(Decoder decoder) throws UnknownFieldException {
                int i;
                String str;
                String str2;
                String str3;
                String str4;
                String str5;
                String str6;
                Intrinsics.j(decoder, "decoder");
                SerialDescriptor serialDescriptor = descriptor;
                c cVarB = decoder.b(serialDescriptor);
                int i2 = 5;
                String str7 = null;
                if (cVarB.i()) {
                    Y0 y0 = Y0.a;
                    String str8 = (String) cVarB.y(serialDescriptor, 0, y0, (Object) null);
                    String str9 = (String) cVarB.y(serialDescriptor, 1, y0, (Object) null);
                    String str10 = (String) cVarB.y(serialDescriptor, 2, y0, (Object) null);
                    String str11 = (String) cVarB.y(serialDescriptor, 3, y0, (Object) null);
                    String str12 = (String) cVarB.y(serialDescriptor, 4, y0, (Object) null);
                    str6 = (String) cVarB.y(serialDescriptor, 5, y0, (Object) null);
                    i = 63;
                    str4 = str11;
                    str5 = str12;
                    str3 = str10;
                    str2 = str9;
                    str = str8;
                } else {
                    boolean z = true;
                    int i3 = 0;
                    String str13 = null;
                    String str14 = null;
                    String str15 = null;
                    String str16 = null;
                    String str17 = null;
                    while (z) {
                        int iU = cVarB.u(serialDescriptor);
                        switch (iU) {
                            case -1:
                                z = false;
                                i2 = 5;
                                break;
                            case 0:
                                str7 = (String) cVarB.y(serialDescriptor, 0, Y0.a, str7);
                                i3 |= 1;
                                i2 = 5;
                                break;
                            case 1:
                                str13 = (String) cVarB.y(serialDescriptor, 1, Y0.a, str13);
                                i3 |= 2;
                                break;
                            case 2:
                                str14 = (String) cVarB.y(serialDescriptor, 2, Y0.a, str14);
                                i3 |= 4;
                                break;
                            case 3:
                                str15 = (String) cVarB.y(serialDescriptor, 3, Y0.a, str15);
                                i3 |= 8;
                                break;
                            case 4:
                                str16 = (String) cVarB.y(serialDescriptor, 4, Y0.a, str16);
                                i3 |= 16;
                                break;
                            case 5:
                                str17 = (String) cVarB.y(serialDescriptor, i2, Y0.a, str17);
                                i3 |= 32;
                                break;
                            default:
                                throw new UnknownFieldException(iU);
                        }
                    }
                    i = i3;
                    str = str7;
                    str2 = str13;
                    str3 = str14;
                    str4 = str15;
                    str5 = str16;
                    str6 = str17;
                }
                cVarB.c(serialDescriptor);
                return new SearchResultHeaderImage(i, str, str2, str3, str4, str5, str6, (T0) null);
            }

            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final void serialize(Encoder encoder, SearchResultHeaderImage value) {
                Intrinsics.j(encoder, "encoder");
                Intrinsics.j(value, "value");
                SerialDescriptor serialDescriptor = descriptor;
                d dVarB = encoder.b(serialDescriptor);
                SearchResultHeaderImage.g(value, dVarB, serialDescriptor);
                dVarB.c(serialDescriptor);
            }

            public final KSerializer<?>[] childSerializers() {
                Y0 y0 = Y0.a;
                return new KSerializer[]{Ny0.a.u(y0), Ny0.a.u(y0), Ny0.a.u(y0), Ny0.a.u(y0), Ny0.a.u(y0), Ny0.a.u(y0)};
            }

            public final SerialDescriptor getDescriptor() {
                return descriptor;
            }
        }

        public SearchResultHeaderImage() {
            this((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, 63, (DefaultConstructorMarker) null);
        }

        @JvmStatic
        public static final /* synthetic */ void g(SearchResultHeaderImage self, d output, SerialDescriptor serialDesc) {
            if (output.o(serialDesc, 0) || self.imageUrl != null) {
                output.z(serialDesc, 0, Y0.a, self.imageUrl);
            }
            if (output.o(serialDesc, 1) || self.w != null) {
                output.z(serialDesc, 1, Y0.a, self.w);
            }
            if (output.o(serialDesc, 2) || self.h != null) {
                output.z(serialDesc, 2, Y0.a, self.h);
            }
            if (output.o(serialDesc, 3) || self.link != null) {
                output.z(serialDesc, 3, Y0.a, self.link);
            }
            if (output.o(serialDesc, 4) || self.type != null) {
                output.z(serialDesc, 4, Y0.a, self.type);
            }
            if (!output.o(serialDesc, 5) && self.pTime == null) {
                return;
            }
            output.z(serialDesc, 5, Y0.a, self.pTime);
        }

        @Override // qn.a
        /* JADX INFO: renamed from: a, reason: from getter */
        public String getLink() {
            return this.link;
        }

        @Override // qn.a
        /* JADX INFO: renamed from: b */
        public String getLinkCustomAndroid() {
            return null;
        }

        public final int c() {
            return j.c(this.h, 0);
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getImageUrl() {
            return this.imageUrl;
        }

        public final int e() {
            return j.c(this.pTime, 0);
        }

        public final int f() {
            return j.c(this.w, 0);
        }

        public /* synthetic */ SearchResultHeaderImage(int i, String str, String str2, String str3, String str4, String str5, String str6, T0 t0) {
            if ((i & 1) == 0) {
                this.imageUrl = null;
            } else {
                this.imageUrl = str;
            }
            if ((i & 2) == 0) {
                this.w = null;
            } else {
                this.w = str2;
            }
            if ((i & 4) == 0) {
                this.h = null;
            } else {
                this.h = str3;
            }
            if ((i & 8) == 0) {
                this.link = null;
            } else {
                this.link = str4;
            }
            if ((i & 16) == 0) {
                this.type = null;
            } else {
                this.type = str5;
            }
            if ((i & 32) == 0) {
                this.pTime = null;
            } else {
                this.pTime = str6;
            }
        }

        public SearchResultHeaderImage(String str, String str2, String str3, String str4, String str5, String str6) {
            this.imageUrl = str;
            this.w = str2;
            this.h = str3;
            this.link = str4;
            this.type = str5;
            this.pTime = str6;
        }

        public /* synthetic */ SearchResultHeaderImage(String str, String str2, String str3, String str4, String str5, String str6, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : str6);
        }
    }

    /* JADX INFO: compiled from: SearchResultHeader.kt */
    @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakao/talk/bubble/sharp/model/SearchResultHeader.$serializer", "LQy0/N;", "Lcom/kakao/talk/bubble/sharp/model/SearchResultHeader;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/bubble/sharp/model/SearchResultHeader;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/bubble/sharp/model/SearchResultHeader;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Deprecated
    public /* synthetic */ class a implements N<SearchResultHeader> {
        public static final a a;
        public static final int b;
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            a = aVar;
            b = 8;
            J0 j0 = new J0("com.kakao.talk.bubble.sharp.model.SearchResultHeader", aVar, 1);
            j0.p("HI", true);
            descriptor = j0;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final SearchResultHeader deserialize(Decoder decoder) throws UnknownFieldException {
            SearchResultHeaderImage searchResultHeaderImage;
            Intrinsics.j(decoder, "decoder");
            SerialDescriptor serialDescriptor = descriptor;
            c cVarB = decoder.b(serialDescriptor);
            int i = 1;
            T0 t0 = null;
            if (cVarB.i()) {
                searchResultHeaderImage = (SearchResultHeaderImage) cVarB.y(serialDescriptor, 0, SearchResultHeaderImage.a.a, (Object) null);
            } else {
                boolean z = true;
                int i2 = 0;
                searchResultHeaderImage = null;
                while (z) {
                    int iU = cVarB.u(serialDescriptor);
                    if (iU == -1) {
                        z = false;
                    } else {
                        if (iU != 0) {
                            throw new UnknownFieldException(iU);
                        }
                        searchResultHeaderImage = (SearchResultHeaderImage) cVarB.y(serialDescriptor, 0, SearchResultHeaderImage.a.a, searchResultHeaderImage);
                        i2 = 1;
                    }
                }
                i = i2;
            }
            cVarB.c(serialDescriptor);
            return new SearchResultHeader(i, searchResultHeaderImage, t0);
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final void serialize(Encoder encoder, SearchResultHeader value) {
            Intrinsics.j(encoder, "encoder");
            Intrinsics.j(value, "value");
            SerialDescriptor serialDescriptor = descriptor;
            d dVarB = encoder.b(serialDescriptor);
            SearchResultHeader.b(value, dVarB, serialDescriptor);
            dVarB.c(serialDescriptor);
        }

        public final KSerializer<?>[] childSerializers() {
            return new KSerializer[]{Ny0.a.u(SearchResultHeaderImage.a.a)};
        }

        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SearchResultHeader() {
        SearchResultHeaderImage searchResultHeaderImage = null;
        this(searchResultHeaderImage, 1, (DefaultConstructorMarker) searchResultHeaderImage);
    }

    @JvmStatic
    public static final /* synthetic */ void b(SearchResultHeader self, d output, SerialDescriptor serialDesc) {
        if (!output.o(serialDesc, 0) && self.headerImages == null) {
            return;
        }
        output.z(serialDesc, 0, SearchResultHeaderImage.a.a, self.headerImages);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final SearchResultHeaderImage getHeaderImages() {
        return this.headerImages;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof SearchResultHeader) && Intrinsics.e(this.headerImages, ((SearchResultHeader) other).headerImages);
    }

    public int hashCode() {
        SearchResultHeaderImage searchResultHeaderImage = this.headerImages;
        if (searchResultHeaderImage == null) {
            return 0;
        }
        return searchResultHeaderImage.hashCode();
    }

    public String toString() {
        return "SearchResultHeader(headerImages=" + this.headerImages + ")";
    }

    public /* synthetic */ SearchResultHeader(int i, SearchResultHeaderImage searchResultHeaderImage, T0 t0) {
        if ((i & 1) == 0) {
            this.headerImages = null;
        } else {
            this.headerImages = searchResultHeaderImage;
        }
    }

    public SearchResultHeader(SearchResultHeaderImage searchResultHeaderImage) {
        this.headerImages = searchResultHeaderImage;
    }

    public /* synthetic */ SearchResultHeader(SearchResultHeaderImage searchResultHeaderImage, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : searchResultHeaderImage);
    }
}
