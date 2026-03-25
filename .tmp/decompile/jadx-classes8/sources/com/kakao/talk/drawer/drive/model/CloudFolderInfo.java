package com.kakao.talk.drawer.drive.model;

import My0.o;
import My0.p;
import Py0.c;
import Py0.d;
import Qy0.E0;
import Qy0.J0;
import Qy0.N;
import Qy0.T0;
import Qy0.i;
import Qy0.i0;
import android.os.Parcel;
import android.os.Parcelable;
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

/* JADX INFO: compiled from: CloudObject.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0019\b\u0087\b\u0018\u0000 :2\u00020\u0001:\u0002;:B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nB=\b\u0010\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\t\u0010\u000fJ'\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u000b¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\u000b¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010 \u001a\u00020\u001fHÖ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\"\u0010\u001eJ\u001a\u0010%\u001a\u00020\u00052\b\u0010$\u001a\u0004\u0018\u00010#HÖ\u0003¢\u0006\u0004\b%\u0010&R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b'\u0010(\u0012\u0004\b+\u0010,\u001a\u0004\b)\u0010*R \u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b-\u0010(\u0012\u0004\b/\u0010,\u001a\u0004\b.\u0010*R \u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b0\u00101\u0012\u0004\b4\u0010,\u001a\u0004\b2\u00103R\"\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b5\u00106\u0012\u0004\b9\u0010,\u001a\u0004\b7\u00108¨\u0006<"}, d2 = {"Lcom/kakao/talk/drawer/drive/model/CloudFolderInfo;", "Landroid/os/Parcelable;", "", "count", "size", "", "subfolder", "Lcom/kakao/talk/drawer/drive/model/CloudFolderType;", "folderType", "<init>", "(JJZLcom/kakao/talk/drawer/drive/model/CloudFolderType;)V", "", "seen0", "LQy0/T0;", "serializationConstructorMarker", "(IJJZLcom/kakao/talk/drawer/drive/model/CloudFolderType;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "h", "(Lcom/kakao/talk/drawer/drive/model/CloudFolderInfo;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "Landroid/os/Parcel;", "dest", "flags", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "C", "J", "getCount", "()J", "getCount$annotations", "()V", "D", "getSize", "getSize$annotations", "E", "Z", "c", "()Z", "getSubfolder$annotations", "F", "Lcom/kakao/talk/drawer/drive/model/CloudFolderType;", "b", "()Lcom/kakao/talk/drawer/drive/model/CloudFolderType;", "getFolderType$annotations", "Companion", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CloudFolderInfo implements Parcelable {

    /* JADX INFO: renamed from: C, reason: from kotlin metadata and from toString */
    public final long count;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata and from toString */
    public final long size;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata and from toString */
    public final boolean subfolder;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata and from toString */
    public final CloudFolderType folderType;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Parcelable.Creator<CloudFolderInfo> CREATOR = new b();

    @JvmField
    public static final KSerializer<Object>[] G = {null, null, null, CloudFolderType.INSTANCE.serializer()};

    /* JADX INFO: compiled from: CloudObject.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/drawer/drive/model/CloudFolderInfo$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/drawer/drive/model/CloudFolderInfo;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<CloudFolderInfo> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: CloudObject.kt */
    @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakao/talk/drawer/drive/model/CloudFolderInfo.$serializer", "LQy0/N;", "Lcom/kakao/talk/drawer/drive/model/CloudFolderInfo;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/drawer/drive/model/CloudFolderInfo;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/drawer/drive/model/CloudFolderInfo;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Deprecated
    public /* synthetic */ class a implements N<CloudFolderInfo> {
        public static final a a;
        public static final int b;
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            a = aVar;
            b = 8;
            J0 j0 = new J0("com.kakao.talk.drawer.drive.model.CloudFolderInfo", aVar, 4);
            j0.p("count", false);
            j0.p("size", false);
            j0.p("subfolder", false);
            j0.p("type", true);
            descriptor = j0;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final CloudFolderInfo deserialize(Decoder decoder) throws UnknownFieldException {
            boolean zC;
            int i;
            long j;
            CloudFolderType cloudFolderType;
            long j2;
            Intrinsics.j(decoder, "decoder");
            SerialDescriptor serialDescriptor = descriptor;
            c cVarB = decoder.b(serialDescriptor);
            My0.c[] cVarArr = CloudFolderInfo.G;
            if (cVarB.i()) {
                long jD = cVarB.d(serialDescriptor, 0);
                long jD2 = cVarB.d(serialDescriptor, 1);
                zC = cVarB.C(serialDescriptor, 2);
                cloudFolderType = (CloudFolderType) cVarB.y(serialDescriptor, 3, cVarArr[3], (Object) null);
                i = 15;
                j = jD2;
                j2 = jD;
            } else {
                long jD3 = 0;
                boolean z = true;
                zC = false;
                CloudFolderType cloudFolderType2 = null;
                long jD4 = 0;
                int i2 = 0;
                while (z) {
                    int iU = cVarB.u(serialDescriptor);
                    if (iU == -1) {
                        z = false;
                    } else if (iU == 0) {
                        jD4 = cVarB.d(serialDescriptor, 0);
                        i2 |= 1;
                    } else if (iU == 1) {
                        jD3 = cVarB.d(serialDescriptor, 1);
                        i2 |= 2;
                    } else if (iU == 2) {
                        zC = cVarB.C(serialDescriptor, 2);
                        i2 |= 4;
                    } else {
                        if (iU != 3) {
                            throw new UnknownFieldException(iU);
                        }
                        cloudFolderType2 = (CloudFolderType) cVarB.y(serialDescriptor, 3, cVarArr[3], cloudFolderType2);
                        i2 |= 8;
                    }
                }
                i = i2;
                j = jD3;
                cloudFolderType = cloudFolderType2;
                j2 = jD4;
            }
            boolean z2 = zC;
            cVarB.c(serialDescriptor);
            return new CloudFolderInfo(i, j2, j, z2, cloudFolderType, null);
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final void serialize(Encoder encoder, CloudFolderInfo value) {
            Intrinsics.j(encoder, "encoder");
            Intrinsics.j(value, "value");
            SerialDescriptor serialDescriptor = descriptor;
            d dVarB = encoder.b(serialDescriptor);
            CloudFolderInfo.h(value, dVarB, serialDescriptor);
            dVarB.c(serialDescriptor);
        }

        public final KSerializer<?>[] childSerializers() {
            KSerializer<?> kSerializerU = Ny0.a.u(CloudFolderInfo.G[3]);
            i0 i0Var = i0.a;
            return new KSerializer[]{i0Var, i0Var, i.a, kSerializerU};
        }

        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }
    }

    /* JADX INFO: compiled from: CloudObject.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class b implements Parcelable.Creator<CloudFolderInfo> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CloudFolderInfo createFromParcel(Parcel parcel) {
            Intrinsics.j(parcel, "parcel");
            return new CloudFolderInfo(parcel.readLong(), parcel.readLong(), parcel.readInt() != 0, parcel.readInt() == 0 ? null : CloudFolderType.valueOf(parcel.readString()));
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final CloudFolderInfo[] newArray(int i) {
            return new CloudFolderInfo[i];
        }
    }

    public /* synthetic */ CloudFolderInfo(int i, long j, long j2, boolean z, CloudFolderType cloudFolderType, T0 t0) {
        if (7 != (i & 7)) {
            E0.b(i, 7, a.a.getDescriptor());
        }
        this.count = j;
        this.size = j2;
        this.subfolder = z;
        if ((i & 8) == 0) {
            this.folderType = null;
        } else {
            this.folderType = cloudFolderType;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void h(CloudFolderInfo self, d output, SerialDescriptor serialDesc) {
        p[] pVarArr = G;
        output.s(serialDesc, 0, self.count);
        output.s(serialDesc, 1, self.size);
        output.m(serialDesc, 2, self.subfolder);
        if (!output.o(serialDesc, 3) && self.folderType == null) {
            return;
        }
        output.z(serialDesc, 3, pVarArr[3], self.folderType);
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final CloudFolderType getFolderType() {
        return this.folderType;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getSubfolder() {
        return this.subfolder;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CloudFolderInfo)) {
            return false;
        }
        CloudFolderInfo cloudFolderInfo = (CloudFolderInfo) other;
        return this.count == cloudFolderInfo.count && this.size == cloudFolderInfo.size && this.subfolder == cloudFolderInfo.subfolder && this.folderType == cloudFolderInfo.folderType;
    }

    public int hashCode() {
        int iHashCode = ((((Long.hashCode(this.count) * 31) + Long.hashCode(this.size)) * 31) + Boolean.hashCode(this.subfolder)) * 31;
        CloudFolderType cloudFolderType = this.folderType;
        return iHashCode + (cloudFolderType == null ? 0 : cloudFolderType.hashCode());
    }

    public String toString() {
        return "CloudFolderInfo(count=" + this.count + ", size=" + this.size + ", subfolder=" + this.subfolder + ", folderType=" + this.folderType + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.j(dest, "dest");
        dest.writeLong(this.count);
        dest.writeLong(this.size);
        dest.writeInt(this.subfolder ? 1 : 0);
        CloudFolderType cloudFolderType = this.folderType;
        if (cloudFolderType == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(cloudFolderType.name());
        }
    }

    public CloudFolderInfo(long j, long j2, boolean z, CloudFolderType cloudFolderType) {
        this.count = j;
        this.size = j2;
        this.subfolder = z;
        this.folderType = cloudFolderType;
    }
}
