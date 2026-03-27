package com.kakao.talk.drawer.drive.model;

import My0.o;
import Py0.c;
import Py0.d;
import Qy0.E0;
import Qy0.J0;
import Qy0.N;
import Qy0.T0;
import Qy0.X;
import Qy0.Y0;
import iy0.s;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: CloudObject.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0087\b\u0018\u0000 -2\u00020\u0001:\u0002\u001f-BM\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ'\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u0004¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\"\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001f\u0010 \u0012\u0004\b!\u0010\"\u001a\u0004\b\u001f\u0010\u0017R\"\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b#\u0010 \u0012\u0004\b$\u0010\"\u001a\u0004\b#\u0010\u0017R\"\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b%\u0010 \u0012\u0004\b'\u0010\"\u001a\u0004\b&\u0010\u0017R\"\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b&\u0010(\u0012\u0004\b*\u0010\"\u001a\u0004\b%\u0010)R \u0010\t\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0016\u0010 \u0012\u0004\b,\u0010\"\u001a\u0004\b+\u0010\u0017¨\u0006."}, d2 = {"Lcom/kakao/talk/drawer/drive/model/CloudLinkInfo;", "", "", "seen0", "", "description", "imageUrl", "title", "suspected", "url", "LQy0/T0;", "serializationConstructorMarker", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "f", "(Lcom/kakao/talk/drawer/drive/model/CloudLinkInfo;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "e", "()Ljava/lang/String;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getDescription$annotations", "()V", "b", "getImageUrl$annotations", "c", "d", "getTitle$annotations", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "getSuspected$annotations", "getUrl", "getUrl$annotations", "Companion", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final /* data */ class CloudLinkInfo {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final String description;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final String imageUrl;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final String title;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final Integer suspected;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final String url;

    /* JADX INFO: compiled from: CloudObject.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/drawer/drive/model/CloudLinkInfo$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/drawer/drive/model/CloudLinkInfo;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<CloudLinkInfo> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: CloudObject.kt */
    @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakao/talk/drawer/drive/model/CloudLinkInfo.$serializer", "LQy0/N;", "Lcom/kakao/talk/drawer/drive/model/CloudLinkInfo;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/drawer/drive/model/CloudLinkInfo;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/drawer/drive/model/CloudLinkInfo;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Deprecated
    public /* synthetic */ class a implements N<CloudLinkInfo> {
        public static final a a;
        public static final int b;
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            a = aVar;
            b = 8;
            J0 j0 = new J0("com.kakao.talk.drawer.drive.model.CloudLinkInfo", aVar, 5);
            j0.p("description", true);
            j0.p("imageUrl", true);
            j0.p("title", true);
            j0.p("suspected", false);
            j0.p("url", false);
            descriptor = j0;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final CloudLinkInfo deserialize(Decoder decoder) throws UnknownFieldException {
            int i;
            String str;
            String str2;
            String str3;
            Integer num;
            String strH;
            Intrinsics.j(decoder, "decoder");
            SerialDescriptor serialDescriptor = descriptor;
            c cVarB = decoder.b(serialDescriptor);
            String str4 = null;
            if (cVarB.i()) {
                Y0 y0 = Y0.a;
                String str5 = (String) cVarB.y(serialDescriptor, 0, y0, (Object) null);
                String str6 = (String) cVarB.y(serialDescriptor, 1, y0, (Object) null);
                str3 = (String) cVarB.y(serialDescriptor, 2, y0, (Object) null);
                num = (Integer) cVarB.y(serialDescriptor, 3, X.a, (Object) null);
                strH = cVarB.h(serialDescriptor, 4);
                i = 31;
                str2 = str6;
                str = str5;
            } else {
                boolean z = true;
                int i2 = 0;
                String str7 = null;
                String str8 = null;
                Integer num2 = null;
                String strH2 = null;
                while (z) {
                    int iU = cVarB.u(serialDescriptor);
                    if (iU == -1) {
                        z = false;
                    } else if (iU == 0) {
                        str4 = (String) cVarB.y(serialDescriptor, 0, Y0.a, str4);
                        i2 |= 1;
                    } else if (iU == 1) {
                        str7 = (String) cVarB.y(serialDescriptor, 1, Y0.a, str7);
                        i2 |= 2;
                    } else if (iU == 2) {
                        str8 = (String) cVarB.y(serialDescriptor, 2, Y0.a, str8);
                        i2 |= 4;
                    } else if (iU == 3) {
                        num2 = (Integer) cVarB.y(serialDescriptor, 3, X.a, num2);
                        i2 |= 8;
                    } else {
                        if (iU != 4) {
                            throw new UnknownFieldException(iU);
                        }
                        strH2 = cVarB.h(serialDescriptor, 4);
                        i2 |= 16;
                    }
                }
                i = i2;
                str = str4;
                str2 = str7;
                str3 = str8;
                num = num2;
                strH = strH2;
            }
            cVarB.c(serialDescriptor);
            return new CloudLinkInfo(i, str, str2, str3, num, strH, null);
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final void serialize(Encoder encoder, CloudLinkInfo value) {
            Intrinsics.j(encoder, "encoder");
            Intrinsics.j(value, "value");
            SerialDescriptor serialDescriptor = descriptor;
            d dVarB = encoder.b(serialDescriptor);
            CloudLinkInfo.f(value, dVarB, serialDescriptor);
            dVarB.c(serialDescriptor);
        }

        public final KSerializer<?>[] childSerializers() {
            KSerializer<?> kSerializer = Y0.a;
            return new KSerializer[]{Ny0.a.u(kSerializer), Ny0.a.u(kSerializer), Ny0.a.u(kSerializer), Ny0.a.u(X.a), kSerializer};
        }

        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }
    }

    public /* synthetic */ CloudLinkInfo(int i, String str, String str2, String str3, Integer num, String str4, T0 t0) {
        if (24 != (i & 24)) {
            E0.b(i, 24, a.a.getDescriptor());
        }
        if ((i & 1) == 0) {
            this.description = null;
        } else {
            this.description = str;
        }
        if ((i & 2) == 0) {
            this.imageUrl = null;
        } else {
            this.imageUrl = str2;
        }
        if ((i & 4) == 0) {
            this.title = null;
        } else {
            this.title = str3;
        }
        this.suspected = num;
        this.url = str4;
    }

    @JvmStatic
    public static final /* synthetic */ void f(CloudLinkInfo self, d output, SerialDescriptor serialDesc) {
        if (output.o(serialDesc, 0) || self.description != null) {
            output.z(serialDesc, 0, Y0.a, self.description);
        }
        if (output.o(serialDesc, 1) || self.imageUrl != null) {
            output.z(serialDesc, 1, Y0.a, self.imageUrl);
        }
        if (output.o(serialDesc, 2) || self.title != null) {
            output.z(serialDesc, 2, Y0.a, self.title);
        }
        output.z(serialDesc, 3, X.a, self.suspected);
        output.n(serialDesc, 4, self.url);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getImageUrl() {
        return this.imageUrl;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Integer getSuspected() {
        return this.suspected;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public final String e() {
        if (s.Y(this.url, "http://", false, 2, (Object) null)) {
            return new Regex("http://").n(this.url, "");
        }
        if (!s.Y(this.url, "https://", false, 2, (Object) null)) {
            return this.url;
        }
        return new Regex("https://").n(this.url, "");
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CloudLinkInfo)) {
            return false;
        }
        CloudLinkInfo cloudLinkInfo = (CloudLinkInfo) other;
        return Intrinsics.e(this.description, cloudLinkInfo.description) && Intrinsics.e(this.imageUrl, cloudLinkInfo.imageUrl) && Intrinsics.e(this.title, cloudLinkInfo.title) && Intrinsics.e(this.suspected, cloudLinkInfo.suspected) && Intrinsics.e(this.url, cloudLinkInfo.url);
    }

    public int hashCode() {
        String str = this.description;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.imageUrl;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.title;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.suspected;
        return ((iHashCode3 + (num != null ? num.hashCode() : 0)) * 31) + this.url.hashCode();
    }

    public String toString() {
        return "CloudLinkInfo(description=" + this.description + ", imageUrl=" + this.imageUrl + ", title=" + this.title + ", suspected=" + this.suspected + ", url=" + this.url + ")";
    }
}
