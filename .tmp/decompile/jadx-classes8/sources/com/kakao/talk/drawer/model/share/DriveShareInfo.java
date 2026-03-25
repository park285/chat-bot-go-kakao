package com.kakao.talk.drawer.model.share;

import Au.c;
import My0.o;
import My0.p;
import Py0.d;
import Qy0.E0;
import Qy0.J;
import Qy0.J0;
import Qy0.N;
import Qy0.T0;
import Qy0.Y0;
import Qy0.i;
import Qy0.i0;
import android.os.Parcel;
import android.os.Parcelable;
import iq.EnumC2825b;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: DriveShareInfo.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0000\n\u0002\b\u001b\b\u0087\b\u0018\u0000 @2\u00020\u0001:\u0002A@BW\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\r\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\u000fBe\b\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\r\u001a\u00020\t\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u000e\u0010\u0014J'\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001d\u0010 \u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u0010¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\u0010¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b&\u0010#J\u001a\u0010)\u001a\u00020\t2\b\u0010(\u001a\u0004\u0018\u00010'HÖ\u0003¢\u0006\u0004\b)\u0010*R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010%R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b6\u0010,\u001a\u0004\b7\u0010%R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b\n\u0010:R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b;\u0010,\u001a\u0004\b<\u0010%R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b=\u0010,\u001a\u0004\b>\u0010%R\u0017\u0010\r\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b3\u00109\u001a\u0004\b?\u0010:¨\u0006B"}, d2 = {"Lcom/kakao/talk/drawer/model/share/DriveShareInfo;", "Landroid/os/Parcelable;", "", "contentId", "LAu/c;", "contentType", "", "size", "sourceId", "", "isTalkDataWithComment", "originalUrl", "thumbnailUrl", "sendOriginalFile", "<init>", "(Ljava/lang/String;LAu/c;JLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;Z)V", "", "seen0", "LQy0/T0;", "serializationConstructorMarker", "(ILjava/lang/String;LAu/c;JLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;ZLQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "m", "(Lcom/kakao/talk/drawer/model/share/DriveShareInfo;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "Landroid/os/Parcel;", "dest", "flags", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "C", "Ljava/lang/String;", "b", "D", "LAu/c;", "c", "()LAu/c;", "E", "J", "j", "()J", "F", "k", "G", "Z", "()Z", "H", "h", "I", "l", "i", "Companion", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class DriveShareInfo implements Parcelable {

    /* JADX INFO: renamed from: C, reason: from kotlin metadata and from toString */
    public final String contentId;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata and from toString */
    public final c contentType;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata and from toString */
    public final long size;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata and from toString */
    public final String sourceId;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata and from toString */
    public final boolean isTalkDataWithComment;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata and from toString */
    public final String originalUrl;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata and from toString */
    public final String thumbnailUrl;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata and from toString */
    public final boolean sendOriginalFile;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Parcelable.Creator<DriveShareInfo> CREATOR = new b();

    @JvmField
    public static final KSerializer<Object>[] K = {null, J.c("com.kakao.talk.drawer.model.ContentType", c.values()), null, null, null, null, null, null};

    /* JADX INFO: compiled from: DriveShareInfo.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/drawer/model/share/DriveShareInfo$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/drawer/model/share/DriveShareInfo;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<DriveShareInfo> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: DriveShareInfo.kt */
    @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakao/talk/drawer/model/share/DriveShareInfo.$serializer", "LQy0/N;", "Lcom/kakao/talk/drawer/model/share/DriveShareInfo;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/drawer/model/share/DriveShareInfo;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/drawer/model/share/DriveShareInfo;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Deprecated
    public /* synthetic */ class a implements N<DriveShareInfo> {
        public static final a a;
        public static final int b;
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            a = aVar;
            b = 8;
            J0 j0 = new J0("com.kakao.talk.drawer.model.share.DriveShareInfo", aVar, 8);
            j0.p("contentId", false);
            j0.p("contentType", false);
            j0.p("size", false);
            j0.p("sourceId", true);
            j0.p("isTalkDataWithComment", true);
            j0.p("originalUrl", true);
            j0.p("thumbnailUrl", true);
            j0.p("sendOriginalFile", true);
            descriptor = j0;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final DriveShareInfo deserialize(Decoder decoder) throws UnknownFieldException {
            boolean zC;
            String str;
            String str2;
            String str3;
            c cVar;
            boolean z;
            long j;
            int i;
            String str4;
            Intrinsics.j(decoder, "decoder");
            SerialDescriptor serialDescriptor = descriptor;
            Py0.c cVarB = decoder.b(serialDescriptor);
            My0.c[] cVarArr = DriveShareInfo.K;
            int i2 = 7;
            int i3 = 6;
            if (cVarB.i()) {
                String strH = cVarB.h(serialDescriptor, 0);
                c cVar2 = (c) cVarB.s(serialDescriptor, 1, cVarArr[1], (Object) null);
                long jD = cVarB.d(serialDescriptor, 2);
                Y0 y0 = Y0.a;
                String str5 = (String) cVarB.y(serialDescriptor, 3, y0, (Object) null);
                boolean zC2 = cVarB.C(serialDescriptor, 4);
                String str6 = (String) cVarB.y(serialDescriptor, 5, y0, (Object) null);
                String str7 = (String) cVarB.y(serialDescriptor, 6, y0, (Object) null);
                cVar = cVar2;
                str4 = strH;
                zC = cVarB.C(serialDescriptor, 7);
                str = str7;
                str2 = str6;
                str3 = str5;
                z = zC2;
                j = jD;
                i = 255;
            } else {
                long jD2 = 0;
                boolean z2 = true;
                boolean zC3 = false;
                int i4 = 0;
                String str8 = null;
                String str9 = null;
                String str10 = null;
                String strH2 = null;
                boolean zC4 = false;
                c cVar3 = null;
                while (z2) {
                    int iU = cVarB.u(serialDescriptor);
                    switch (iU) {
                        case -1:
                            z2 = false;
                            i2 = 7;
                            break;
                        case 0:
                            strH2 = cVarB.h(serialDescriptor, 0);
                            i4 |= 1;
                            i2 = 7;
                            i3 = 6;
                            break;
                        case 1:
                            cVar3 = (c) cVarB.s(serialDescriptor, 1, cVarArr[1], cVar3);
                            i4 |= 2;
                            i2 = 7;
                            i3 = 6;
                            break;
                        case 2:
                            jD2 = cVarB.d(serialDescriptor, 2);
                            i4 |= 4;
                            i2 = 7;
                            i3 = 6;
                            break;
                        case 3:
                            str10 = (String) cVarB.y(serialDescriptor, 3, Y0.a, str10);
                            i4 |= 8;
                            i2 = 7;
                            i3 = 6;
                            break;
                        case 4:
                            zC4 = cVarB.C(serialDescriptor, 4);
                            i4 |= 16;
                            break;
                        case 5:
                            str9 = (String) cVarB.y(serialDescriptor, 5, Y0.a, str9);
                            i4 |= 32;
                            break;
                        case 6:
                            str8 = (String) cVarB.y(serialDescriptor, i3, Y0.a, str8);
                            i4 |= 64;
                            break;
                        case 7:
                            zC3 = cVarB.C(serialDescriptor, i2);
                            i4 |= EnumC2825b.GCM_TAG_BITS_LENGTH;
                            break;
                        default:
                            throw new UnknownFieldException(iU);
                    }
                }
                zC = zC3;
                str = str8;
                str2 = str9;
                str3 = str10;
                cVar = cVar3;
                z = zC4;
                j = jD2;
                i = i4;
                str4 = strH2;
            }
            cVarB.c(serialDescriptor);
            return new DriveShareInfo(i, str4, cVar, j, str3, z, str2, str, zC, null);
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final void serialize(Encoder encoder, DriveShareInfo value) {
            Intrinsics.j(encoder, "encoder");
            Intrinsics.j(value, "value");
            SerialDescriptor serialDescriptor = descriptor;
            d dVarB = encoder.b(serialDescriptor);
            DriveShareInfo.m(value, dVarB, serialDescriptor);
            dVarB.c(serialDescriptor);
        }

        public final KSerializer<?>[] childSerializers() {
            KSerializer<?>[] kSerializerArr = DriveShareInfo.K;
            KSerializer<?> kSerializer = Y0.a;
            KSerializer<?> kSerializer2 = kSerializerArr[1];
            KSerializer<?> kSerializerU = Ny0.a.u(kSerializer);
            KSerializer<?> kSerializerU2 = Ny0.a.u(kSerializer);
            KSerializer<?> kSerializerU3 = Ny0.a.u(kSerializer);
            i iVar = i.a;
            return new KSerializer[]{kSerializer, kSerializer2, i0.a, kSerializerU, iVar, kSerializerU2, kSerializerU3, iVar};
        }

        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }
    }

    /* JADX INFO: compiled from: DriveShareInfo.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class b implements Parcelable.Creator<DriveShareInfo> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final DriveShareInfo createFromParcel(Parcel parcel) {
            boolean z;
            boolean z2;
            Intrinsics.j(parcel, "parcel");
            String string = parcel.readString();
            c cVarValueOf = c.valueOf(parcel.readString());
            long j = parcel.readLong();
            String string2 = parcel.readString();
            boolean z3 = false;
            if (parcel.readInt() != 0) {
                z = false;
                z3 = true;
                z2 = true;
            } else {
                z = false;
                z2 = true;
            }
            String string3 = parcel.readString();
            boolean z4 = z2;
            String string4 = parcel.readString();
            if (parcel.readInt() == 0) {
                z4 = z;
            }
            return new DriveShareInfo(string, cVarValueOf, j, string2, z3, string3, string4, z4);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final DriveShareInfo[] newArray(int i) {
            return new DriveShareInfo[i];
        }
    }

    public /* synthetic */ DriveShareInfo(int i, String str, c cVar, long j, String str2, boolean z, String str3, String str4, boolean z2, T0 t0) {
        if (7 != (i & 7)) {
            E0.b(i, 7, a.a.getDescriptor());
        }
        this.contentId = str;
        this.contentType = cVar;
        this.size = j;
        if ((i & 8) == 0) {
            this.sourceId = null;
        } else {
            this.sourceId = str2;
        }
        if ((i & 16) == 0) {
            this.isTalkDataWithComment = false;
        } else {
            this.isTalkDataWithComment = z;
        }
        if ((i & 32) == 0) {
            this.originalUrl = null;
        } else {
            this.originalUrl = str3;
        }
        if ((i & 64) == 0) {
            this.thumbnailUrl = null;
        } else {
            this.thumbnailUrl = str4;
        }
        if ((i & EnumC2825b.GCM_TAG_BITS_LENGTH) == 0) {
            this.sendOriginalFile = false;
        } else {
            this.sendOriginalFile = z2;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void m(DriveShareInfo self, d output, SerialDescriptor serialDesc) {
        p[] pVarArr = K;
        output.n(serialDesc, 0, self.contentId);
        output.B(serialDesc, 1, pVarArr[1], self.contentType);
        output.s(serialDesc, 2, self.size);
        if (output.o(serialDesc, 3) || self.sourceId != null) {
            output.z(serialDesc, 3, Y0.a, self.sourceId);
        }
        if (output.o(serialDesc, 4) || self.isTalkDataWithComment) {
            output.m(serialDesc, 4, self.isTalkDataWithComment);
        }
        if (output.o(serialDesc, 5) || self.originalUrl != null) {
            output.z(serialDesc, 5, Y0.a, self.originalUrl);
        }
        if (output.o(serialDesc, 6) || self.thumbnailUrl != null) {
            output.z(serialDesc, 6, Y0.a, self.thumbnailUrl);
        }
        if (output.o(serialDesc, 7) || self.sendOriginalFile) {
            output.m(serialDesc, 7, self.sendOriginalFile);
        }
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getContentId() {
        return this.contentId;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final c getContentType() {
        return this.contentType;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DriveShareInfo)) {
            return false;
        }
        DriveShareInfo driveShareInfo = (DriveShareInfo) other;
        return Intrinsics.e(this.contentId, driveShareInfo.contentId) && this.contentType == driveShareInfo.contentType && this.size == driveShareInfo.size && Intrinsics.e(this.sourceId, driveShareInfo.sourceId) && this.isTalkDataWithComment == driveShareInfo.isTalkDataWithComment && Intrinsics.e(this.originalUrl, driveShareInfo.originalUrl) && Intrinsics.e(this.thumbnailUrl, driveShareInfo.thumbnailUrl) && this.sendOriginalFile == driveShareInfo.sendOriginalFile;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getOriginalUrl() {
        return this.originalUrl;
    }

    public int hashCode() {
        int iHashCode = ((((this.contentId.hashCode() * 31) + this.contentType.hashCode()) * 31) + Long.hashCode(this.size)) * 31;
        String str = this.sourceId;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.isTalkDataWithComment)) * 31;
        String str2 = this.originalUrl;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.thumbnailUrl;
        return ((iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31) + Boolean.hashCode(this.sendOriginalFile);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final boolean getSendOriginalFile() {
        return this.sendOriginalFile;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final long getSize() {
        return this.size;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final String getSourceId() {
        return this.sourceId;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final String getThumbnailUrl() {
        return this.thumbnailUrl;
    }

    public String toString() {
        return "DriveShareInfo(contentId=" + this.contentId + ", contentType=" + this.contentType + ", size=" + this.size + ", sourceId=" + this.sourceId + ", isTalkDataWithComment=" + this.isTalkDataWithComment + ", originalUrl=" + this.originalUrl + ", thumbnailUrl=" + this.thumbnailUrl + ", sendOriginalFile=" + this.sendOriginalFile + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.j(dest, "dest");
        dest.writeString(this.contentId);
        dest.writeString(this.contentType.name());
        dest.writeLong(this.size);
        dest.writeString(this.sourceId);
        dest.writeInt(this.isTalkDataWithComment ? 1 : 0);
        dest.writeString(this.originalUrl);
        dest.writeString(this.thumbnailUrl);
        dest.writeInt(this.sendOriginalFile ? 1 : 0);
    }

    public DriveShareInfo(String str, c cVar, long j, String str2, boolean z, String str3, String str4, boolean z2) {
        Intrinsics.j(str, "contentId");
        Intrinsics.j(cVar, "contentType");
        this.contentId = str;
        this.contentType = cVar;
        this.size = j;
        this.sourceId = str2;
        this.isTalkDataWithComment = z;
        this.originalUrl = str3;
        this.thumbnailUrl = str4;
        this.sendOriginalFile = z2;
    }
}
