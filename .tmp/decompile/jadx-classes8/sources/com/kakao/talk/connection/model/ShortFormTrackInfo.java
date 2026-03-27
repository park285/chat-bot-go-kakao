package com.kakao.talk.connection.model;

import My0.o;
import My0.p;
import Py0.c;
import Py0.d;
import Qy0.E0;
import Qy0.J0;
import Qy0.N;
import Qy0.T0;
import Qy0.Y0;
import Qy0.i;
import android.os.Parcel;
import android.os.Parcelable;
import com.kakao.talk.shortform.domain.entity.SftSourcePage;
import com.kakao.talk.shortform.domain.usecase.logging.SftTrackInfo;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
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
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0000\n\u0002\b\u0013\b\u0087\b\u0018\u0000 62\u00020\u0001:\u000267B-\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nBA\b\u0010\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\t\u0010\u000fJ'\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u0019\u0010\u001aJ\u001d\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u000b¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010 \u001a\u00020\u000b¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b$\u0010!J\u001a\u0010'\u001a\u00020\u00042\b\u0010&\u001a\u0004\u0018\u00010%HÖ\u0003¢\u0006\u0004\b'\u0010(R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010#R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b4\u0010*\u001a\u0004\b5\u0010#¨\u00068"}, d2 = {"Lcom/kakao/talk/connection/model/ShortFormTrackInfo;", "Landroid/os/Parcelable;", "", "sessionId", "", "fromTab", "Lcom/kakao/talk/shortform/domain/entity/SftSourcePage;", "sourcePage", "referer", "<init>", "(Ljava/lang/String;ZLcom/kakao/talk/shortform/domain/entity/SftSourcePage;Ljava/lang/String;)V", "", "seen0", "LQy0/T0;", "serializationConstructorMarker", "(ILjava/lang/String;ZLcom/kakao/talk/shortform/domain/entity/SftSourcePage;Ljava/lang/String;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "c", "(Lcom/kakao/talk/connection/model/ShortFormTrackInfo;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "Lcom/kakao/talk/shortform/domain/usecase/logging/SftTrackInfo;", "b", "()Lcom/kakao/talk/shortform/domain/usecase/logging/SftTrackInfo;", "Landroid/os/Parcel;", "dest", "flags", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "C", "Ljava/lang/String;", "getSessionId", "D", "Z", "getFromTab", "()Z", "E", "Lcom/kakao/talk/shortform/domain/entity/SftSourcePage;", "getSourcePage", "()Lcom/kakao/talk/shortform/domain/entity/SftSourcePage;", "F", "getReferer", "Companion", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final /* data */ class ShortFormTrackInfo implements Parcelable {

    /* JADX INFO: renamed from: C, reason: from kotlin metadata and from toString */
    public final String sessionId;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata and from toString */
    public final boolean fromTab;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata and from toString */
    public final SftSourcePage sourcePage;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata and from toString */
    public final String referer;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Parcelable.Creator<ShortFormTrackInfo> CREATOR = new b();

    @JvmField
    public static final KSerializer<Object>[] G = {null, null, SftSourcePage.Companion.serializer(), null};

    /* JADX INFO: compiled from: ShortFormShareInfo.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/kakao/talk/connection/model/ShortFormTrackInfo$Companion;", "", "<init>", "()V", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/connection/model/ShortFormTrackInfo;", "serializer", "()Lkotlinx/serialization/KSerializer;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<ShortFormTrackInfo> serializer() {
            return a.a;
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: ShortFormShareInfo.kt */
    @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakao/talk/connection/model/ShortFormTrackInfo.$serializer", "LQy0/N;", "Lcom/kakao/talk/connection/model/ShortFormTrackInfo;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/connection/model/ShortFormTrackInfo;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/connection/model/ShortFormTrackInfo;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Deprecated
    public /* synthetic */ class a implements N<ShortFormTrackInfo> {
        public static final a a;
        public static final int b;
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            a = aVar;
            b = 8;
            J0 j0 = new J0("com.kakao.talk.connection.model.ShortFormTrackInfo", aVar, 4);
            j0.p("sessionId", false);
            j0.p("fromTab", false);
            j0.p("sourcePage", false);
            j0.p("referer", false);
            descriptor = j0;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ShortFormTrackInfo deserialize(Decoder decoder) throws UnknownFieldException {
            int i;
            boolean z;
            String str;
            SftSourcePage sftSourcePage;
            String str2;
            Intrinsics.j(decoder, "decoder");
            SerialDescriptor serialDescriptor = descriptor;
            c cVarB = decoder.b(serialDescriptor);
            My0.c[] cVarArr = ShortFormTrackInfo.G;
            if (cVarB.i()) {
                Y0 y0 = Y0.a;
                String str3 = (String) cVarB.y(serialDescriptor, 0, y0, (Object) null);
                boolean zC = cVarB.C(serialDescriptor, 1);
                sftSourcePage = (SftSourcePage) cVarB.y(serialDescriptor, 2, cVarArr[2], (Object) null);
                str2 = (String) cVarB.y(serialDescriptor, 3, y0, (Object) null);
                i = 15;
                z = zC;
                str = str3;
            } else {
                boolean z2 = true;
                int i2 = 0;
                String str4 = null;
                SftSourcePage sftSourcePage2 = null;
                String str5 = null;
                boolean zC2 = false;
                while (z2) {
                    int iU = cVarB.u(serialDescriptor);
                    if (iU == -1) {
                        z2 = false;
                    } else if (iU == 0) {
                        str4 = (String) cVarB.y(serialDescriptor, 0, Y0.a, str4);
                        i2 |= 1;
                    } else if (iU == 1) {
                        zC2 = cVarB.C(serialDescriptor, 1);
                        i2 |= 2;
                    } else if (iU == 2) {
                        sftSourcePage2 = (SftSourcePage) cVarB.y(serialDescriptor, 2, cVarArr[2], sftSourcePage2);
                        i2 |= 4;
                    } else {
                        if (iU != 3) {
                            throw new UnknownFieldException(iU);
                        }
                        str5 = (String) cVarB.y(serialDescriptor, 3, Y0.a, str5);
                        i2 |= 8;
                    }
                }
                i = i2;
                z = zC2;
                str = str4;
                sftSourcePage = sftSourcePage2;
                str2 = str5;
            }
            cVarB.c(serialDescriptor);
            return new ShortFormTrackInfo(i, str, z, sftSourcePage, str2, null);
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final void serialize(Encoder encoder, ShortFormTrackInfo value) {
            Intrinsics.j(encoder, "encoder");
            Intrinsics.j(value, "value");
            SerialDescriptor serialDescriptor = descriptor;
            d dVarB = encoder.b(serialDescriptor);
            ShortFormTrackInfo.c(value, dVarB, serialDescriptor);
            dVarB.c(serialDescriptor);
        }

        public final KSerializer<?>[] childSerializers() {
            KSerializer[] kSerializerArr = ShortFormTrackInfo.G;
            Y0 y0 = Y0.a;
            return new KSerializer[]{Ny0.a.u(y0), i.a, Ny0.a.u(kSerializerArr[2]), Ny0.a.u(y0)};
        }

        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }
    }

    /* JADX INFO: compiled from: ShortFormShareInfo.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class b implements Parcelable.Creator<ShortFormTrackInfo> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ShortFormTrackInfo createFromParcel(Parcel parcel) {
            Intrinsics.j(parcel, "parcel");
            return new ShortFormTrackInfo(parcel.readString(), parcel.readInt() != 0, parcel.readParcelable(ShortFormTrackInfo.class.getClassLoader()), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ShortFormTrackInfo[] newArray(int i) {
            return new ShortFormTrackInfo[i];
        }
    }

    public /* synthetic */ ShortFormTrackInfo(int i, String str, boolean z, SftSourcePage sftSourcePage, String str2, T0 t0) {
        if (15 != (i & 15)) {
            E0.b(i, 15, a.a.getDescriptor());
        }
        this.sessionId = str;
        this.fromTab = z;
        this.sourcePage = sftSourcePage;
        this.referer = str2;
    }

    @JvmStatic
    public static final /* synthetic */ void c(ShortFormTrackInfo self, d output, SerialDescriptor serialDesc) {
        p[] pVarArr = G;
        Y0 y0 = Y0.a;
        output.z(serialDesc, 0, y0, self.sessionId);
        output.m(serialDesc, 1, self.fromTab);
        output.z(serialDesc, 2, pVarArr[2], self.sourcePage);
        output.z(serialDesc, 3, y0, self.referer);
    }

    public final SftTrackInfo b() {
        return new SftTrackInfo(this.sessionId, this.fromTab, this.sourcePage, this.referer);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShortFormTrackInfo)) {
            return false;
        }
        ShortFormTrackInfo shortFormTrackInfo = (ShortFormTrackInfo) other;
        return Intrinsics.e(this.sessionId, shortFormTrackInfo.sessionId) && this.fromTab == shortFormTrackInfo.fromTab && this.sourcePage == shortFormTrackInfo.sourcePage && Intrinsics.e(this.referer, shortFormTrackInfo.referer);
    }

    public int hashCode() {
        String str = this.sessionId;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + Boolean.hashCode(this.fromTab)) * 31;
        SftSourcePage sftSourcePage = this.sourcePage;
        int iHashCode2 = (iHashCode + (sftSourcePage == null ? 0 : sftSourcePage.hashCode())) * 31;
        String str2 = this.referer;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "ShortFormTrackInfo(sessionId=" + this.sessionId + ", fromTab=" + this.fromTab + ", sourcePage=" + this.sourcePage + ", referer=" + this.referer + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.j(dest, "dest");
        dest.writeString(this.sessionId);
        dest.writeInt(this.fromTab ? 1 : 0);
        dest.writeParcelable(this.sourcePage, flags);
        dest.writeString(this.referer);
    }

    public ShortFormTrackInfo(String str, boolean z, SftSourcePage sftSourcePage, String str2) {
        this.sessionId = str;
        this.fromTab = z;
        this.sourcePage = sftSourcePage;
        this.referer = str2;
    }
}
