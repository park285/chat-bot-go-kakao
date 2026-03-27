package com.kakao.talk.connection.model;

import My0.o;
import Py0.c;
import Py0.d;
import Qy0.E0;
import Qy0.J0;
import Qy0.N;
import Qy0.T0;
import Qy0.Y0;
import Ry0.b;
import android.os.Parcel;
import android.os.Parcelable;
import com.kakao.talk.connection.model.ShortFormTrackInfo;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: ShortFormShareInfo.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u0000 52\u00020\u0001:\u000254B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nBM\b\u0010\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\t\u0010\u000fJ'\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u001d\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u000b¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\u000b¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b!\u0010\u0019J\u0010\u0010\"\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\"\u0010 J\u001a\u0010&\u001a\u00020%2\b\u0010$\u001a\u0004\u0018\u00010#HÖ\u0003¢\u0006\u0004\b&\u0010'R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b/\u0010)\u001a\u0004\b0\u0010\u0019R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b1\u0010)\u001a\u0004\b2\u0010\u0019R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b3\u0010)\u001a\u0004\b4\u0010\u0019¨\u00066"}, d2 = {"Lcom/kakao/talk/connection/model/ShortFormShareInfo;", "Landroid/os/Parcelable;", "", "shortFormId", "Lcom/kakao/talk/connection/model/ShortFormTrackInfo;", "trackInfo", "serverContext", "shareUrl", "referer", "<init>", "(Ljava/lang/String;Lcom/kakao/talk/connection/model/ShortFormTrackInfo;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "seen0", "LQy0/T0;", "serializationConstructorMarker", "(ILjava/lang/String;Lcom/kakao/talk/connection/model/ShortFormTrackInfo;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "k", "(Lcom/kakao/talk/connection/model/ShortFormShareInfo;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "j", "()Ljava/lang/String;", "Landroid/os/Parcel;", "dest", "flags", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "C", "Ljava/lang/String;", "h", "D", "Lcom/kakao/talk/connection/model/ShortFormTrackInfo;", "i", "()Lcom/kakao/talk/connection/model/ShortFormTrackInfo;", "E", "b", "F", "c", "G", "a", "Companion", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final /* data */ class ShortFormShareInfo implements Parcelable {

    /* JADX INFO: renamed from: C, reason: from kotlin metadata and from toString */
    public final String shortFormId;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata and from toString */
    public final ShortFormTrackInfo trackInfo;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata and from toString */
    public final String serverContext;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata and from toString */
    public final String shareUrl;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata and from toString */
    public final String referer;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Parcelable.Creator<ShortFormShareInfo> CREATOR = new b();

    /* JADX INFO: compiled from: ShortFormShareInfo.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\t¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/kakao/talk/connection/model/ShortFormShareInfo$Companion;", "", "<init>", "()V", "", "json", "Lcom/kakao/talk/connection/model/ShortFormShareInfo;", "a", "(Ljava/lang/String;)Lcom/kakao/talk/connection/model/ShortFormShareInfo;", "Lkotlinx/serialization/KSerializer;", "serializer", "()Lkotlinx/serialization/KSerializer;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ShortFormShareInfo a(String json) {
            Intrinsics.j(json, "json");
            b.a aVar = Ry0.b.d;
            aVar.a();
            return (ShortFormShareInfo) aVar.c(ShortFormShareInfo.INSTANCE.serializer(), json);
        }

        public final KSerializer<ShortFormShareInfo> serializer() {
            return a.a;
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: ShortFormShareInfo.kt */
    @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakao/talk/connection/model/ShortFormShareInfo.$serializer", "LQy0/N;", "Lcom/kakao/talk/connection/model/ShortFormShareInfo;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/connection/model/ShortFormShareInfo;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/connection/model/ShortFormShareInfo;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Deprecated
    public /* synthetic */ class a implements N<ShortFormShareInfo> {
        public static final a a;
        public static final int b;
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            a = aVar;
            b = 8;
            J0 j0 = new J0("com.kakao.talk.connection.model.ShortFormShareInfo", aVar, 5);
            j0.p("shortFormId", false);
            j0.p("trackInfo", false);
            j0.p("serverContext", false);
            j0.p("shareUrl", false);
            j0.p("referer", false);
            descriptor = j0;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ShortFormShareInfo deserialize(Decoder decoder) throws UnknownFieldException {
            int i;
            String str;
            ShortFormTrackInfo shortFormTrackInfo;
            String str2;
            String strH;
            String str3;
            Intrinsics.j(decoder, "decoder");
            SerialDescriptor serialDescriptor = descriptor;
            c cVarB = decoder.b(serialDescriptor);
            String strH2 = null;
            if (cVarB.i()) {
                String strH3 = cVarB.h(serialDescriptor, 0);
                ShortFormTrackInfo shortFormTrackInfo2 = (ShortFormTrackInfo) cVarB.s(serialDescriptor, 1, ShortFormTrackInfo.a.a, (Object) null);
                Y0 y0 = Y0.a;
                String str4 = (String) cVarB.y(serialDescriptor, 2, y0, (Object) null);
                str = strH3;
                strH = cVarB.h(serialDescriptor, 3);
                str3 = (String) cVarB.y(serialDescriptor, 4, y0, (Object) null);
                str2 = str4;
                shortFormTrackInfo = shortFormTrackInfo2;
                i = 31;
            } else {
                boolean z = true;
                int i2 = 0;
                ShortFormTrackInfo shortFormTrackInfo3 = null;
                String str5 = null;
                String strH4 = null;
                String str6 = null;
                while (z) {
                    int iU = cVarB.u(serialDescriptor);
                    if (iU == -1) {
                        z = false;
                    } else if (iU == 0) {
                        strH2 = cVarB.h(serialDescriptor, 0);
                        i2 |= 1;
                    } else if (iU == 1) {
                        shortFormTrackInfo3 = (ShortFormTrackInfo) cVarB.s(serialDescriptor, 1, ShortFormTrackInfo.a.a, shortFormTrackInfo3);
                        i2 |= 2;
                    } else if (iU == 2) {
                        str5 = (String) cVarB.y(serialDescriptor, 2, Y0.a, str5);
                        i2 |= 4;
                    } else if (iU == 3) {
                        strH4 = cVarB.h(serialDescriptor, 3);
                        i2 |= 8;
                    } else {
                        if (iU != 4) {
                            throw new UnknownFieldException(iU);
                        }
                        str6 = (String) cVarB.y(serialDescriptor, 4, Y0.a, str6);
                        i2 |= 16;
                    }
                }
                i = i2;
                str = strH2;
                shortFormTrackInfo = shortFormTrackInfo3;
                str2 = str5;
                strH = strH4;
                str3 = str6;
            }
            cVarB.c(serialDescriptor);
            return new ShortFormShareInfo(i, str, shortFormTrackInfo, str2, strH, str3, null);
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final void serialize(Encoder encoder, ShortFormShareInfo value) {
            Intrinsics.j(encoder, "encoder");
            Intrinsics.j(value, "value");
            SerialDescriptor serialDescriptor = descriptor;
            d dVarB = encoder.b(serialDescriptor);
            ShortFormShareInfo.k(value, dVarB, serialDescriptor);
            dVarB.c(serialDescriptor);
        }

        public final KSerializer<?>[] childSerializers() {
            KSerializer<?> kSerializer = Y0.a;
            return new KSerializer[]{kSerializer, ShortFormTrackInfo.a.a, Ny0.a.u(kSerializer), kSerializer, Ny0.a.u(kSerializer)};
        }

        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }
    }

    /* JADX INFO: compiled from: ShortFormShareInfo.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class b implements Parcelable.Creator<ShortFormShareInfo> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ShortFormShareInfo createFromParcel(Parcel parcel) {
            Intrinsics.j(parcel, "parcel");
            return new ShortFormShareInfo(parcel.readString(), ShortFormTrackInfo.CREATOR.createFromParcel(parcel), parcel.readString(), parcel.readString(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ShortFormShareInfo[] newArray(int i) {
            return new ShortFormShareInfo[i];
        }
    }

    public /* synthetic */ ShortFormShareInfo(int i, String str, ShortFormTrackInfo shortFormTrackInfo, String str2, String str3, String str4, T0 t0) {
        if (31 != (i & 31)) {
            E0.b(i, 31, a.a.getDescriptor());
        }
        this.shortFormId = str;
        this.trackInfo = shortFormTrackInfo;
        this.serverContext = str2;
        this.shareUrl = str3;
        this.referer = str4;
    }

    @JvmStatic
    public static final /* synthetic */ void k(ShortFormShareInfo self, d output, SerialDescriptor serialDesc) {
        output.n(serialDesc, 0, self.shortFormId);
        output.B(serialDesc, 1, ShortFormTrackInfo.a.a, self.trackInfo);
        Y0 y0 = Y0.a;
        output.z(serialDesc, 2, y0, self.serverContext);
        output.n(serialDesc, 3, self.shareUrl);
        output.z(serialDesc, 4, y0, self.referer);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getReferer() {
        return this.referer;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getServerContext() {
        return this.serverContext;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getShareUrl() {
        return this.shareUrl;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShortFormShareInfo)) {
            return false;
        }
        ShortFormShareInfo shortFormShareInfo = (ShortFormShareInfo) other;
        return Intrinsics.e(this.shortFormId, shortFormShareInfo.shortFormId) && Intrinsics.e(this.trackInfo, shortFormShareInfo.trackInfo) && Intrinsics.e(this.serverContext, shortFormShareInfo.serverContext) && Intrinsics.e(this.shareUrl, shortFormShareInfo.shareUrl) && Intrinsics.e(this.referer, shortFormShareInfo.referer);
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getShortFormId() {
        return this.shortFormId;
    }

    public int hashCode() {
        int iHashCode = ((this.shortFormId.hashCode() * 31) + this.trackInfo.hashCode()) * 31;
        String str = this.serverContext;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.shareUrl.hashCode()) * 31;
        String str2 = this.referer;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final ShortFormTrackInfo getTrackInfo() {
        return this.trackInfo;
    }

    public final String j() {
        b.a aVar = Ry0.b.d;
        aVar.a();
        return aVar.b(INSTANCE.serializer(), this);
    }

    public String toString() {
        return "ShortFormShareInfo(shortFormId=" + this.shortFormId + ", trackInfo=" + this.trackInfo + ", serverContext=" + this.serverContext + ", shareUrl=" + this.shareUrl + ", referer=" + this.referer + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.j(dest, "dest");
        dest.writeString(this.shortFormId);
        this.trackInfo.writeToParcel(dest, flags);
        dest.writeString(this.serverContext);
        dest.writeString(this.shareUrl);
        dest.writeString(this.referer);
    }

    public ShortFormShareInfo(String str, ShortFormTrackInfo shortFormTrackInfo, String str2, String str3, String str4) {
        Intrinsics.j(str, "shortFormId");
        Intrinsics.j(shortFormTrackInfo, "trackInfo");
        Intrinsics.j(str3, "shareUrl");
        this.shortFormId = str;
        this.trackInfo = shortFormTrackInfo;
        this.serverContext = str2;
        this.shareUrl = str3;
        this.referer = str4;
    }
}
