package com.kakao.talk.drawer.drive.model;

import Au.c;
import L00.Z0;
import My0.o;
import My0.p;
import Py0.d;
import Qy0.E0;
import Qy0.J;
import Qy0.J0;
import Qy0.N;
import Qy0.T0;
import Qy0.Y0;
import Qy0.i0;
import WL.I;
import android.os.Parcel;
import android.os.Parcelable;
import com.kakao.talk.drawer.DrawerFeature;
import em.t;
import iq.EnumC2825b;
import java.io.File;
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
import ry0.EnumC3281b;
import yt.EnumC3339b;
import yt.InterfaceC3338a;

/* JADX INFO: compiled from: CloudDownloadInfo.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0000\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0087\b\u0018\u0000 W2\u00020\u0001:\u0002WXBW\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0005¢\u0006\u0004\b\u0010\u0010\u0011Bq\b\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\u0006\u0010\u000f\u001a\u00020\u0005\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0010\u0010\u0016J'\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001aH\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010 \u001a\u00020\u001f¢\u0006\u0004\b \u0010!J\r\u0010#\u001a\u00020\"¢\u0006\u0004\b#\u0010$J\r\u0010%\u001a\u00020\"¢\u0006\u0004\b%\u0010$J\r\u0010&\u001a\u00020\"¢\u0006\u0004\b&\u0010$J\r\u0010'\u001a\u00020\u001f¢\u0006\u0004\b'\u0010!J\u001d\u0010*\u001a\u00020\u001f2\u0006\u0010(\u001a\u00020\"2\u0006\u0010)\u001a\u00020\u001f¢\u0006\u0004\b*\u0010+J\u001d\u0010/\u001a\u00020\u001c2\u0006\u0010-\u001a\u00020,2\u0006\u0010.\u001a\u00020\u0012¢\u0006\u0004\b/\u00100J\r\u00101\u001a\u00020\u0012¢\u0006\u0004\b1\u00102J\u0010\u00103\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b3\u00104J\u0010\u00105\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b5\u00102J\u001a\u00108\u001a\u00020\u001f2\b\u00107\u001a\u0004\u0018\u000106HÖ\u0003¢\u0006\u0004\b8\u00109R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u00104R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010;\u001a\u0004\b=\u00104R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010AR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bB\u0010;\u001a\u0004\bC\u00104R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bD\u0010;\u001a\u0004\bE\u00104R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\bF\u0010G\u001a\u0004\bH\u0010IR\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010MR\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b?\u0010N\u001a\u0004\bO\u0010PR\u0017\u0010\u000f\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\bQ\u0010?\u001a\u0004\bR\u0010AR\u0014\u0010V\u001a\u00020S8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bT\u0010U¨\u0006Y"}, d2 = {"Lcom/kakao/talk/drawer/drive/model/CloudDownloadInfo;", "Landroid/os/Parcelable;", "", "downloadId", "downloadUrl", "", "fileSize", "fileName", "kageToken", "Lcom/kakao/talk/drawer/drive/model/CloudSourceType;", "sourceType", "LAu/c;", "contentType", "Luq/b;", "mimeType", "lastModified", "<init>", "(Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Lcom/kakao/talk/drawer/drive/model/CloudSourceType;LAu/c;Luq/b;J)V", "", "seen0", "LQy0/T0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Lcom/kakao/talk/drawer/drive/model/CloudSourceType;LAu/c;Luq/b;JLQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "D", "(Lcom/kakao/talk/drawer/drive/model/CloudDownloadInfo;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "", "A", "()Z", "Ljava/io/File;", "w", "()Ljava/io/File;", "b", "x", "z", "file", "checkLastModified", "c", "(Ljava/io/File;Z)Z", "Landroid/os/Parcel;", "dest", "flags", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "C", "Ljava/lang/String;", "i", "j", "E", "J", "m", "()J", "F", "l", "G", "q", "H", "Lcom/kakao/talk/drawer/drive/model/CloudSourceType;", "getSourceType", "()Lcom/kakao/talk/drawer/drive/model/CloudSourceType;", "I", "LAu/c;", "h", "()LAu/c;", "Luq/b;", "v", "()Luq/b;", "K", "u", "Lcom/kakao/talk/drawer/DrawerFeature;", "k", "()Lcom/kakao/talk/drawer/DrawerFeature;", "drawerFeature", "Companion", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CloudDownloadInfo implements Parcelable {

    /* JADX INFO: renamed from: C, reason: from kotlin metadata and from toString */
    public final String downloadId;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata and from toString */
    public final String downloadUrl;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata and from toString */
    public final long fileSize;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata and from toString */
    public final String fileName;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata and from toString */
    public final String kageToken;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata and from toString */
    public final CloudSourceType sourceType;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata and from toString */
    public final c contentType;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata and from toString */
    public final EnumC3281b mimeType;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata and from toString */
    public final long lastModified;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Parcelable.Creator<CloudDownloadInfo> CREATOR = new b();

    @JvmField
    public static final KSerializer<Object>[] L = {null, null, null, null, null, CloudSourceType.INSTANCE.serializer(), J.c("com.kakao.talk.drawer.model.ContentType", c.values()), J.c("com.kakao.talk.core.media.KMimeType", EnumC3281b.values()), null};

    /* JADX INFO: compiled from: CloudDownloadInfo.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\u000b¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/kakao/talk/drawer/drive/model/CloudDownloadInfo$Companion;", "", "<init>", "()V", "Lyt/a;", "attributes", "Lyt/b;", "downloadType", "Lcom/kakao/talk/drawer/drive/model/CloudDownloadInfo;", "a", "(Lyt/a;Lyt/b;)Lcom/kakao/talk/drawer/drive/model/CloudDownloadInfo;", "Lkotlinx/serialization/KSerializer;", "serializer", "()Lkotlinx/serialization/KSerializer;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ CloudDownloadInfo b(Companion companion, InterfaceC3338a interfaceC3338a, EnumC3339b enumC3339b, int i, Object obj) {
            if ((i & 2) != 0) {
                enumC3339b = EnumC3339b.Original;
            }
            return companion.a(interfaceC3338a, enumC3339b);
        }

        public final CloudDownloadInfo a(InterfaceC3338a attributes, EnumC3339b downloadType) {
            Intrinsics.j(attributes, "attributes");
            Intrinsics.j(downloadType, "downloadType");
            long j = 1000;
            long jA = (attributes.a() / j) * j;
            return downloadType == EnumC3339b.Original ? new CloudDownloadInfo(attributes.getId(), attributes.l().j(), attributes.l().getSize(), attributes.getName(), attributes.l().getKageToken(), attributes.j(), attributes.l().getContentType(), attributes.l().getMimeType(), jA) : I.n(attributes.getName(), (String) null, 2, (Object) null) ? new CloudDownloadInfo(attributes.getId(), attributes.l().getUrl(), attributes.l().getSize(), attributes.getName(), attributes.l().getKageToken(), attributes.j(), attributes.l().getContentType(), attributes.l().getMimeType(), jA) : new CloudDownloadInfo(attributes.getId(), attributes.l().A(), attributes.l().getSize(), attributes.getName(), attributes.l().getKageToken(), attributes.j(), attributes.l().getContentType(), attributes.l().getMimeType(), jA);
        }

        public final KSerializer<CloudDownloadInfo> serializer() {
            return a.a;
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: CloudDownloadInfo.kt */
    @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakao/talk/drawer/drive/model/CloudDownloadInfo.$serializer", "LQy0/N;", "Lcom/kakao/talk/drawer/drive/model/CloudDownloadInfo;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/drawer/drive/model/CloudDownloadInfo;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/drawer/drive/model/CloudDownloadInfo;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Deprecated
    public /* synthetic */ class a implements N<CloudDownloadInfo> {
        public static final a a;
        public static final int b;
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            a = aVar;
            b = 8;
            J0 j0 = new J0("com.kakao.talk.drawer.drive.model.CloudDownloadInfo", aVar, 9);
            j0.p("downloadId", false);
            j0.p("downloadUrl", false);
            j0.p("fileSize", false);
            j0.p("fileName", false);
            j0.p("kageToken", false);
            j0.p("sourceType", false);
            j0.p("contentType", false);
            j0.p("mimeType", true);
            j0.p("lastModified", true);
            descriptor = j0;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final CloudDownloadInfo deserialize(Decoder decoder) throws UnknownFieldException {
            int i;
            EnumC3281b enumC3281b;
            c cVar;
            CloudSourceType cloudSourceType;
            String str;
            String str2;
            long jD;
            String str3;
            String str4;
            long j;
            Intrinsics.j(decoder, "decoder");
            SerialDescriptor serialDescriptor = descriptor;
            Py0.c cVarB = decoder.b(serialDescriptor);
            My0.c[] cVarArr = CloudDownloadInfo.L;
            int i2 = 8;
            String strH = null;
            if (cVarB.i()) {
                String strH2 = cVarB.h(serialDescriptor, 0);
                String str5 = (String) cVarB.y(serialDescriptor, 1, Y0.a, (Object) null);
                long jD2 = cVarB.d(serialDescriptor, 2);
                String strH3 = cVarB.h(serialDescriptor, 3);
                String strH4 = cVarB.h(serialDescriptor, 4);
                CloudSourceType cloudSourceType2 = (CloudSourceType) cVarB.s(serialDescriptor, 5, cVarArr[5], (Object) null);
                c cVar2 = (c) cVarB.s(serialDescriptor, 6, cVarArr[6], (Object) null);
                enumC3281b = (EnumC3281b) cVarB.y(serialDescriptor, 7, cVarArr[7], (Object) null);
                str2 = strH2;
                str3 = strH3;
                i = 511;
                str4 = strH4;
                cloudSourceType = cloudSourceType2;
                cVar = cVar2;
                str = str5;
                jD = cVarB.d(serialDescriptor, 8);
                j = jD2;
            } else {
                long jD3 = 0;
                boolean z = true;
                int i3 = 0;
                EnumC3281b enumC3281b2 = null;
                c cVar3 = null;
                CloudSourceType cloudSourceType3 = null;
                String str6 = null;
                String strH5 = null;
                String strH6 = null;
                long jD4 = 0;
                while (z) {
                    int iU = cVarB.u(serialDescriptor);
                    switch (iU) {
                        case -1:
                            z = false;
                            i2 = 8;
                            break;
                        case 0:
                            strH = cVarB.h(serialDescriptor, 0);
                            i3 |= 1;
                            i2 = 8;
                            break;
                        case 1:
                            str6 = (String) cVarB.y(serialDescriptor, 1, Y0.a, str6);
                            i3 |= 2;
                            i2 = 8;
                            break;
                        case 2:
                            jD4 = cVarB.d(serialDescriptor, 2);
                            i3 |= 4;
                            i2 = 8;
                            break;
                        case 3:
                            strH5 = cVarB.h(serialDescriptor, 3);
                            i3 |= 8;
                            i2 = 8;
                            break;
                        case 4:
                            strH6 = cVarB.h(serialDescriptor, 4);
                            i3 |= 16;
                            break;
                        case 5:
                            cloudSourceType3 = (CloudSourceType) cVarB.s(serialDescriptor, 5, cVarArr[5], cloudSourceType3);
                            i3 |= 32;
                            break;
                        case 6:
                            cVar3 = (c) cVarB.s(serialDescriptor, 6, cVarArr[6], cVar3);
                            i3 |= 64;
                            break;
                        case 7:
                            enumC3281b2 = (EnumC3281b) cVarB.y(serialDescriptor, 7, cVarArr[7], enumC3281b2);
                            i3 |= EnumC2825b.GCM_TAG_BITS_LENGTH;
                            break;
                        case 8:
                            jD3 = cVarB.d(serialDescriptor, i2);
                            i3 |= 256;
                            break;
                        default:
                            throw new UnknownFieldException(iU);
                    }
                }
                i = i3;
                enumC3281b = enumC3281b2;
                cVar = cVar3;
                cloudSourceType = cloudSourceType3;
                str = str6;
                str2 = strH;
                jD = jD3;
                str3 = strH5;
                str4 = strH6;
                j = jD4;
            }
            cVarB.c(serialDescriptor);
            return new CloudDownloadInfo(i, str2, str, j, str3, str4, cloudSourceType, cVar, enumC3281b, jD, null);
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final void serialize(Encoder encoder, CloudDownloadInfo value) {
            Intrinsics.j(encoder, "encoder");
            Intrinsics.j(value, "value");
            SerialDescriptor serialDescriptor = descriptor;
            d dVarB = encoder.b(serialDescriptor);
            CloudDownloadInfo.D(value, dVarB, serialDescriptor);
            dVarB.c(serialDescriptor);
        }

        public final KSerializer<?>[] childSerializers() {
            KSerializer<?>[] kSerializerArr = CloudDownloadInfo.L;
            KSerializer<?> kSerializer = Y0.a;
            KSerializer<?> kSerializerU = Ny0.a.u(kSerializer);
            KSerializer<?> kSerializer2 = kSerializerArr[5];
            KSerializer<?> kSerializer3 = kSerializerArr[6];
            KSerializer<?> kSerializerU2 = Ny0.a.u(kSerializerArr[7]);
            i0 i0Var = i0.a;
            return new KSerializer[]{kSerializer, kSerializerU, i0Var, kSerializer, kSerializer, kSerializer2, kSerializer3, kSerializerU2, i0Var};
        }

        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }
    }

    /* JADX INFO: compiled from: CloudDownloadInfo.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class b implements Parcelable.Creator<CloudDownloadInfo> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CloudDownloadInfo createFromParcel(Parcel parcel) {
            Intrinsics.j(parcel, "parcel");
            return new CloudDownloadInfo(parcel.readString(), parcel.readString(), parcel.readLong(), parcel.readString(), parcel.readString(), CloudSourceType.valueOf(parcel.readString()), c.valueOf(parcel.readString()), parcel.readInt() == 0 ? null : EnumC3281b.valueOf(parcel.readString()), parcel.readLong());
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final CloudDownloadInfo[] newArray(int i) {
            return new CloudDownloadInfo[i];
        }
    }

    public /* synthetic */ CloudDownloadInfo(int i, String str, String str2, long j, String str3, String str4, CloudSourceType cloudSourceType, c cVar, EnumC3281b enumC3281b, long j2, T0 t0) {
        if (127 != (i & 127)) {
            E0.b(i, 127, a.a.getDescriptor());
        }
        this.downloadId = str;
        this.downloadUrl = str2;
        this.fileSize = j;
        this.fileName = str3;
        this.kageToken = str4;
        this.sourceType = cloudSourceType;
        this.contentType = cVar;
        if ((i & EnumC2825b.GCM_TAG_BITS_LENGTH) == 0) {
            this.mimeType = EnumC3281b.UNDEFINED;
        } else {
            this.mimeType = enumC3281b;
        }
        if ((i & 256) == 0) {
            this.lastModified = 0L;
        } else {
            this.lastModified = j2;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void D(CloudDownloadInfo self, d output, SerialDescriptor serialDesc) {
        p[] pVarArr = L;
        output.n(serialDesc, 0, self.downloadId);
        output.z(serialDesc, 1, Y0.a, self.downloadUrl);
        output.s(serialDesc, 2, self.fileSize);
        output.n(serialDesc, 3, self.fileName);
        output.n(serialDesc, 4, self.kageToken);
        output.B(serialDesc, 5, pVarArr[5], self.sourceType);
        output.B(serialDesc, 6, pVarArr[6], self.contentType);
        if (output.o(serialDesc, 7) || self.mimeType != EnumC3281b.UNDEFINED) {
            output.z(serialDesc, 7, pVarArr[7], self.mimeType);
        }
        if (!output.o(serialDesc, 8) && self.lastModified == 0) {
            return;
        }
        output.s(serialDesc, 8, self.lastModified);
    }

    public final boolean A() {
        c cVar = this.contentType;
        if (cVar != c.IMAGE) {
            return cVar == c.VIDEO && this.sourceType == CloudSourceType.TALK;
        }
        return true;
    }

    public final File b() {
        return k().getDownload().f(k().getDownload().g(this.contentType), Z0.a.t(this.fileName));
    }

    public final boolean c(File file, boolean checkLastModified) {
        Intrinsics.j(file, "file");
        boolean z = file.exists() && file.length() == this.fileSize;
        return checkLastModified ? z && file.lastModified() == this.lastModified : z;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CloudDownloadInfo)) {
            return false;
        }
        CloudDownloadInfo cloudDownloadInfo = (CloudDownloadInfo) other;
        return Intrinsics.e(this.downloadId, cloudDownloadInfo.downloadId) && Intrinsics.e(this.downloadUrl, cloudDownloadInfo.downloadUrl) && this.fileSize == cloudDownloadInfo.fileSize && Intrinsics.e(this.fileName, cloudDownloadInfo.fileName) && Intrinsics.e(this.kageToken, cloudDownloadInfo.kageToken) && this.sourceType == cloudDownloadInfo.sourceType && this.contentType == cloudDownloadInfo.contentType && this.mimeType == cloudDownloadInfo.mimeType && this.lastModified == cloudDownloadInfo.lastModified;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final c getContentType() {
        return this.contentType;
    }

    public int hashCode() {
        int iHashCode = this.downloadId.hashCode() * 31;
        String str = this.downloadUrl;
        int iHashCode2 = (((((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Long.hashCode(this.fileSize)) * 31) + this.fileName.hashCode()) * 31) + this.kageToken.hashCode()) * 31) + this.sourceType.hashCode()) * 31) + this.contentType.hashCode()) * 31;
        EnumC3281b enumC3281b = this.mimeType;
        return ((iHashCode2 + (enumC3281b != null ? enumC3281b.hashCode() : 0)) * 31) + Long.hashCode(this.lastModified);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getDownloadId() {
        return this.downloadId;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final String getDownloadUrl() {
        return this.downloadUrl;
    }

    public final DrawerFeature k() {
        return t.a().i();
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final String getFileName() {
        return this.fileName;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final long getFileSize() {
        return this.fileSize;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final String getKageToken() {
        return this.kageToken;
    }

    public String toString() {
        return "CloudDownloadInfo(downloadId=" + this.downloadId + ", downloadUrl=" + this.downloadUrl + ", fileSize=" + this.fileSize + ", fileName=" + this.fileName + ", kageToken=" + this.kageToken + ", sourceType=" + this.sourceType + ", contentType=" + this.contentType + ", mimeType=" + this.mimeType + ", lastModified=" + this.lastModified + ")";
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final long getLastModified() {
        return this.lastModified;
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    public final EnumC3281b getMimeType() {
        return this.mimeType;
    }

    public final File w() {
        return new File(k().getDownload().e(), this.downloadId);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.j(dest, "dest");
        dest.writeString(this.downloadId);
        dest.writeString(this.downloadUrl);
        dest.writeLong(this.fileSize);
        dest.writeString(this.fileName);
        dest.writeString(this.kageToken);
        dest.writeString(this.sourceType.name());
        dest.writeString(this.contentType.name());
        EnumC3281b enumC3281b = this.mimeType;
        if (enumC3281b == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(enumC3281b.name());
        }
        dest.writeLong(this.lastModified);
    }

    public final File x() {
        if (A()) {
            return new File(w().getParent(), this.downloadId + ".download");
        }
        return new File(k().getDownload().g(this.contentType), this.downloadId + ".download");
    }

    public final boolean z() {
        if (A()) {
            return k().getDownload().a(this);
        }
        return false;
    }

    public CloudDownloadInfo(String str, String str2, long j, String str3, String str4, CloudSourceType cloudSourceType, c cVar, EnumC3281b enumC3281b, long j2) {
        Intrinsics.j(str, "downloadId");
        Intrinsics.j(str3, "fileName");
        Intrinsics.j(str4, "kageToken");
        Intrinsics.j(cloudSourceType, "sourceType");
        Intrinsics.j(cVar, "contentType");
        this.downloadId = str;
        this.downloadUrl = str2;
        this.fileSize = j;
        this.fileName = str3;
        this.kageToken = str4;
        this.sourceType = cloudSourceType;
        this.contentType = cVar;
        this.mimeType = enumC3281b;
        this.lastModified = j2;
    }
}
