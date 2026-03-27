package com.kakao.talk.drawer.drive.model;

import My0.n;
import My0.o;
import My0.p;
import Py0.c;
import Py0.d;
import Qy0.E0;
import Qy0.J0;
import Qy0.N;
import Qy0.T0;
import Qy0.X;
import Qy0.Y0;
import Qy0.i;
import Qy0.i0;
import android.os.Parcel;
import android.os.Parcelable;
import com.kakao.talk.core.loco.model.proto.LocoGetConf;
import com.kakao.talk.drawer.drive.model.CloudFolderInfo;
import com.kakao.talk.drawer.drive.model.CloudObject;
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

/* JADX INFO: compiled from: CloudObject.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@n("FOLDER")
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\bC\b\u0087\b\u0018\u0000 m2\u00020\u00012\u00020\u0002:\u0002nmB\u008f\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\u0006\u0010\u0017\u001a\u00020\u000b¢\u0006\u0004\b\u0018\u0010\u0019B\u009d\u0001\b\u0010\u0012\u0006\u0010\u001a\u001a\u00020\t\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b\u0018\u0010\u001dJ'\u0010$\u001a\u00020#2\u0006\u0010\u001e\u001a\u00020\u00002\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!H\u0001¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\tH\u0016¢\u0006\u0004\b&\u0010'J\u001a\u0010*\u001a\u00020\u00112\b\u0010)\u001a\u0004\u0018\u00010(H\u0096\u0002¢\u0006\u0004\b*\u0010+J\u001d\u0010/\u001a\u00020#2\u0006\u0010-\u001a\u00020,2\u0006\u0010.\u001a\u00020\t¢\u0006\u0004\b/\u00100J\r\u00101\u001a\u00020\t¢\u0006\u0004\b1\u0010'J\u0010\u00102\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b2\u00103R \u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b4\u00105\u0012\u0004\b8\u00109\u001a\u0004\b6\u00107R \u0010\u0006\u001a\u00020\u00058\u0016X\u0097\u0004¢\u0006\u0012\n\u0004\b:\u0010;\u0012\u0004\b>\u00109\u001a\u0004\b<\u0010=R(\u0010\u0007\u001a\u00020\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0018\n\u0004\b?\u0010;\u0012\u0004\bC\u00109\u001a\u0004\b@\u0010=\"\u0004\bA\u0010BR \u0010\b\u001a\u00020\u00058\u0016X\u0097\u0004¢\u0006\u0012\n\u0004\bD\u0010;\u0012\u0004\bF\u00109\u001a\u0004\bE\u0010=R \u0010\n\u001a\u00020\t8\u0016X\u0097\u0004¢\u0006\u0012\n\u0004\bG\u0010H\u0012\u0004\bJ\u00109\u001a\u0004\bI\u0010'R \u0010\f\u001a\u00020\u000b8\u0016X\u0097\u0004¢\u0006\u0012\n\u0004\bK\u0010L\u0012\u0004\bN\u00109\u001a\u0004\bM\u00103R\"\u0010\r\u001a\u0004\u0018\u00010\u000b8\u0016X\u0097\u0004¢\u0006\u0012\n\u0004\bH\u0010L\u0012\u0004\bP\u00109\u001a\u0004\bO\u00103R \u0010\u000f\u001a\u00020\u000e8\u0016X\u0097\u0004¢\u0006\u0012\n\u0004\b;\u0010Q\u0012\u0004\bT\u00109\u001a\u0004\bR\u0010SR \u0010\u0010\u001a\u00020\u000b8\u0016X\u0097\u0004¢\u0006\u0012\n\u0004\bU\u0010L\u0012\u0004\bW\u00109\u001a\u0004\bV\u00103R(\u0010\u0012\u001a\u00020\u00118\u0016@\u0016X\u0097\u000e¢\u0006\u0018\n\u0004\bX\u0010Y\u0012\u0004\b^\u00109\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]R\"\u0010\u0013\u001a\u0004\u0018\u00010\u000b8\u0016X\u0097\u0004¢\u0006\u0012\n\u0004\b_\u0010L\u0012\u0004\ba\u00109\u001a\u0004\b`\u00103R\"\u0010\u0014\u001a\u0004\u0018\u00010\u000b8\u0016X\u0097\u0004¢\u0006\u0012\n\u0004\bb\u0010L\u0012\u0004\bd\u00109\u001a\u0004\bc\u00103R\"\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0016X\u0097\u0004¢\u0006\u0012\n\u0004\be\u0010f\u0012\u0004\bi\u00109\u001a\u0004\bg\u0010hR \u0010\u0017\u001a\u00020\u000b8\u0016X\u0097\u0004¢\u0006\u0012\n\u0004\bj\u0010L\u0012\u0004\bl\u00109\u001a\u0004\bk\u00103¨\u0006o"}, d2 = {"Lcom/kakao/talk/drawer/drive/model/CloudFolder;", "Lcom/kakao/talk/drawer/drive/model/CloudObject;", "Landroid/os/Parcelable;", "Lcom/kakao/talk/drawer/drive/model/CloudFolderInfo;", "folder", "", "createdAt", "updatedAt", "drawerId", "", "sortPriority", "", "id", "parentFolderId", "Lcom/kakao/talk/drawer/drive/model/CloudObjectType;", "type", "name", "", "bookmarked", "preview", "sourceId", "Lcom/kakao/talk/drawer/drive/model/CloudSourceType;", "source", "nameWithoutExtension", "<init>", "(Lcom/kakao/talk/drawer/drive/model/CloudFolderInfo;JJJILjava/lang/String;Ljava/lang/String;Lcom/kakao/talk/drawer/drive/model/CloudObjectType;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Lcom/kakao/talk/drawer/drive/model/CloudSourceType;Ljava/lang/String;)V", "seen0", "LQy0/T0;", "serializationConstructorMarker", "(ILcom/kakao/talk/drawer/drive/model/CloudFolderInfo;JJJILjava/lang/String;Ljava/lang/String;Lcom/kakao/talk/drawer/drive/model/CloudObjectType;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Lcom/kakao/talk/drawer/drive/model/CloudSourceType;Ljava/lang/String;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "z", "(Lcom/kakao/talk/drawer/drive/model/CloudFolder;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Landroid/os/Parcel;", "dest", "flags", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "toString", "()Ljava/lang/String;", "C", "Lcom/kakao/talk/drawer/drive/model/CloudFolderInfo;", "k", "()Lcom/kakao/talk/drawer/drive/model/CloudFolderInfo;", "getFolder$annotations", "()V", "D", "J", "e", "()J", "getCreatedAt$annotations", "E", "x", "setUpdatedAt", "(J)V", "getUpdatedAt$annotations", "F", "h", "getDrawerId$annotations", "G", "I", "q", "getSortPriority$annotations", "H", "Ljava/lang/String;", "getId", "getId$annotations", "m", "getParentFolderId$annotations", "Lcom/kakao/talk/drawer/drive/model/CloudObjectType;", "w", "()Lcom/kakao/talk/drawer/drive/model/CloudObjectType;", "getType$annotations", "K", "getName", "getName$annotations", "L", "Z", "i", "()Z", "setBookmarked", "(Z)V", "getBookmarked$annotations", "M", "v", "getPreview$annotations", "N", "b", "getSourceId$annotations", "O", "Lcom/kakao/talk/drawer/drive/model/CloudSourceType;", "c", "()Lcom/kakao/talk/drawer/drive/model/CloudSourceType;", "getSource$annotations", "P", "l", "getNameWithoutExtension$annotations", "Companion", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CloudFolder implements CloudObject, Parcelable {

    /* JADX INFO: renamed from: C, reason: from kotlin metadata and from toString */
    public final CloudFolderInfo folder;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata and from toString */
    public final long createdAt;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata and from toString */
    public long updatedAt;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata and from toString */
    public final long drawerId;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata and from toString */
    public final int sortPriority;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata and from toString */
    public final String id;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata and from toString */
    public final String parentFolderId;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata and from toString */
    public final CloudObjectType type;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata and from toString */
    public final String name;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata and from toString */
    public boolean bookmarked;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata and from toString */
    public final String preview;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata and from toString */
    public final String sourceId;

    /* JADX INFO: renamed from: O, reason: from kotlin metadata and from toString */
    public final CloudSourceType source;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata and from toString */
    public final String nameWithoutExtension;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int Q = 8;
    public static final Parcelable.Creator<CloudFolder> CREATOR = new b();

    @JvmField
    public static final KSerializer<Object>[] R = {null, null, null, null, null, null, null, CloudObjectType.INSTANCE.serializer(), null, null, null, null, CloudSourceType.INSTANCE.serializer(), null};

    /* JADX INFO: compiled from: CloudObject.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/drawer/drive/model/CloudFolder$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/drawer/drive/model/CloudFolder;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<CloudFolder> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: CloudObject.kt */
    @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakao/talk/drawer/drive/model/CloudFolder.$serializer", "LQy0/N;", "Lcom/kakao/talk/drawer/drive/model/CloudFolder;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/drawer/drive/model/CloudFolder;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/drawer/drive/model/CloudFolder;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Deprecated
    public /* synthetic */ class a implements N<CloudFolder> {
        public static final a a;
        public static final int b;
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            a = aVar;
            b = 8;
            J0 j0 = new J0("FOLDER", aVar, 14);
            j0.p("folder", false);
            j0.p("createdAt", false);
            j0.p("updatedAt", false);
            j0.p("drawerId", false);
            j0.p("sortPriority", true);
            j0.p("id", false);
            j0.p("parentFolderId", true);
            j0.p("type", true);
            j0.p("name", true);
            j0.p("bookmarked", true);
            j0.p("preview", true);
            j0.p("sourceId", true);
            j0.p("source", true);
            j0.p("nameWithoutExtension", false);
            descriptor = j0;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final CloudFolder deserialize(Decoder decoder) throws UnknownFieldException {
            String str;
            CloudObjectType cloudObjectType;
            int i;
            CloudFolderInfo cloudFolderInfo;
            int i2;
            CloudSourceType cloudSourceType;
            String str2;
            String str3;
            String str4;
            String str5;
            String strH;
            boolean z;
            long j;
            long j2;
            long j3;
            char c;
            Intrinsics.j(decoder, "decoder");
            SerialDescriptor serialDescriptor = descriptor;
            c cVarB = decoder.b(serialDescriptor);
            My0.c[] cVarArr = CloudFolder.R;
            int i3 = 10;
            int i4 = 9;
            if (cVarB.i()) {
                CloudFolderInfo cloudFolderInfo2 = (CloudFolderInfo) cVarB.s(serialDescriptor, 0, CloudFolderInfo.a.a, (Object) null);
                long jD = cVarB.d(serialDescriptor, 1);
                long jD2 = cVarB.d(serialDescriptor, 2);
                long jD3 = cVarB.d(serialDescriptor, 3);
                int iE = cVarB.e(serialDescriptor, 4);
                String strH2 = cVarB.h(serialDescriptor, 5);
                Y0 y0 = Y0.a;
                String str6 = (String) cVarB.y(serialDescriptor, 6, y0, (Object) null);
                CloudObjectType cloudObjectType2 = (CloudObjectType) cVarB.s(serialDescriptor, 7, cVarArr[7], (Object) null);
                String strH3 = cVarB.h(serialDescriptor, 8);
                boolean zC = cVarB.C(serialDescriptor, 9);
                String str7 = (String) cVarB.y(serialDescriptor, 10, y0, (Object) null);
                str = (String) cVarB.y(serialDescriptor, 11, y0, (Object) null);
                cloudSourceType = (CloudSourceType) cVarB.y(serialDescriptor, 12, cVarArr[12], (Object) null);
                cloudFolderInfo = cloudFolderInfo2;
                i = iE;
                strH = cVarB.h(serialDescriptor, 13);
                str2 = str7;
                z = zC;
                str3 = str6;
                str4 = strH2;
                str5 = strH3;
                cloudObjectType = cloudObjectType2;
                j = jD2;
                i2 = 16383;
                j2 = jD;
                j3 = jD3;
            } else {
                int i5 = 13;
                boolean z2 = true;
                CloudObjectType cloudObjectType3 = null;
                str = null;
                CloudSourceType cloudSourceType2 = null;
                String str8 = null;
                String strH4 = null;
                CloudFolderInfo cloudFolderInfo3 = null;
                String strH5 = null;
                int i6 = 0;
                boolean zC2 = false;
                long jD4 = 0;
                long jD5 = 0;
                long jD6 = 0;
                String str9 = null;
                String strH6 = null;
                int iE2 = 0;
                while (z2) {
                    int iU = cVarB.u(serialDescriptor);
                    switch (iU) {
                        case -1:
                            z2 = false;
                            i3 = 10;
                            i4 = 9;
                            break;
                        case 0:
                            cloudFolderInfo3 = (CloudFolderInfo) cVarB.s(serialDescriptor, 0, CloudFolderInfo.a.a, cloudFolderInfo3);
                            i6 |= 1;
                            i5 = 13;
                            i3 = 10;
                            i4 = 9;
                            break;
                        case 1:
                            c = 6;
                            jD5 = cVarB.d(serialDescriptor, 1);
                            i6 |= 2;
                            i5 = 13;
                            i3 = 10;
                            break;
                        case 2:
                            c = 6;
                            jD4 = cVarB.d(serialDescriptor, 2);
                            i6 |= 4;
                            i5 = 13;
                            i3 = 10;
                            break;
                        case 3:
                            c = 6;
                            jD6 = cVarB.d(serialDescriptor, 3);
                            i6 |= 8;
                            i5 = 13;
                            i3 = 10;
                            break;
                        case 4:
                            i6 |= 16;
                            iE2 = cVarB.e(serialDescriptor, 4);
                            i5 = 13;
                            i3 = 10;
                            break;
                        case 5:
                            c = 6;
                            strH6 = cVarB.h(serialDescriptor, 5);
                            i6 |= 32;
                            i5 = 13;
                            i3 = 10;
                            break;
                        case 6:
                            c = 6;
                            str9 = (String) cVarB.y(serialDescriptor, 6, Y0.a, str9);
                            i6 |= 64;
                            i5 = 13;
                            i3 = 10;
                            break;
                        case 7:
                            cloudObjectType3 = (CloudObjectType) cVarB.s(serialDescriptor, 7, cVarArr[7], cloudObjectType3);
                            i6 |= EnumC2825b.GCM_TAG_BITS_LENGTH;
                            i5 = 13;
                            break;
                        case 8:
                            strH4 = cVarB.h(serialDescriptor, 8);
                            i6 |= 256;
                            i5 = 13;
                            break;
                        case 9:
                            zC2 = cVarB.C(serialDescriptor, i4);
                            i6 |= 512;
                            i5 = 13;
                            break;
                        case 10:
                            str8 = (String) cVarB.y(serialDescriptor, i3, Y0.a, str8);
                            i6 |= 1024;
                            i5 = 13;
                            break;
                        case LocoGetConf.TrailerInfo.VIDEO_UP_MAX_SIZE_FIELD_NUMBER /* 11 */:
                            str = (String) cVarB.y(serialDescriptor, 11, Y0.a, str);
                            i6 |= 2048;
                            i5 = 13;
                            break;
                        case LocoGetConf.TrailerInfo.VIDEO_TRANSCODING_BITRATE_FIELD_NUMBER /* 12 */:
                            cloudSourceType2 = (CloudSourceType) cVarB.y(serialDescriptor, 12, cVarArr[12], cloudSourceType2);
                            i6 |= 4096;
                            i5 = 13;
                            break;
                        case LocoGetConf.TrailerInfo.VIDEO_TRANSCODING_RESOLUTION_FIELD_NUMBER /* 13 */:
                            strH5 = cVarB.h(serialDescriptor, i5);
                            i6 |= 8192;
                            break;
                        default:
                            throw new UnknownFieldException(iU);
                    }
                }
                cloudObjectType = cloudObjectType3;
                i = iE2;
                cloudFolderInfo = cloudFolderInfo3;
                i2 = i6;
                cloudSourceType = cloudSourceType2;
                str2 = str8;
                str3 = str9;
                str4 = strH6;
                str5 = strH4;
                strH = strH5;
                z = zC2;
                j = jD4;
                j2 = jD5;
                j3 = jD6;
            }
            String str10 = str;
            cVarB.c(serialDescriptor);
            return new CloudFolder(i2, cloudFolderInfo, j2, j, j3, i, str4, str3, cloudObjectType, str5, z, str2, str10, cloudSourceType, strH, null);
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final void serialize(Encoder encoder, CloudFolder value) {
            Intrinsics.j(encoder, "encoder");
            Intrinsics.j(value, "value");
            SerialDescriptor serialDescriptor = descriptor;
            d dVarB = encoder.b(serialDescriptor);
            CloudFolder.z(value, dVarB, serialDescriptor);
            dVarB.c(serialDescriptor);
        }

        public final KSerializer<?>[] childSerializers() {
            KSerializer<?>[] kSerializerArr = CloudFolder.R;
            KSerializer<?> kSerializer = Y0.a;
            KSerializer<?> kSerializerU = Ny0.a.u(kSerializer);
            KSerializer<?> kSerializer2 = kSerializerArr[7];
            KSerializer<?> kSerializerU2 = Ny0.a.u(kSerializer);
            KSerializer<?> kSerializerU3 = Ny0.a.u(kSerializer);
            KSerializer<?> kSerializerU4 = Ny0.a.u(kSerializerArr[12]);
            i0 i0Var = i0.a;
            return new KSerializer[]{CloudFolderInfo.a.a, i0Var, i0Var, i0Var, X.a, kSerializer, kSerializerU, kSerializer2, kSerializer, i.a, kSerializerU2, kSerializerU3, kSerializerU4, kSerializer};
        }

        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }
    }

    /* JADX INFO: compiled from: CloudObject.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class b implements Parcelable.Creator<CloudFolder> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CloudFolder createFromParcel(Parcel parcel) {
            Intrinsics.j(parcel, "parcel");
            return new CloudFolder(CloudFolderInfo.CREATOR.createFromParcel(parcel), parcel.readLong(), parcel.readLong(), parcel.readLong(), parcel.readInt(), parcel.readString(), parcel.readString(), CloudObjectType.valueOf(parcel.readString()), parcel.readString(), parcel.readInt() != 0, parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : CloudSourceType.valueOf(parcel.readString()), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final CloudFolder[] newArray(int i) {
            return new CloudFolder[i];
        }
    }

    public /* synthetic */ CloudFolder(int i, CloudFolderInfo cloudFolderInfo, long j, long j2, long j3, int i2, String str, String str2, CloudObjectType cloudObjectType, String str3, boolean z, String str4, String str5, CloudSourceType cloudSourceType, String str6, T0 t0) {
        if (8239 != (i & 8239)) {
            E0.b(i, 8239, a.a.getDescriptor());
        }
        this.folder = cloudFolderInfo;
        this.createdAt = j;
        this.updatedAt = j2;
        this.drawerId = j3;
        if ((i & 16) == 0) {
            this.sortPriority = 0;
        } else {
            this.sortPriority = i2;
        }
        this.id = str;
        if ((i & 64) == 0) {
            this.parentFolderId = null;
        } else {
            this.parentFolderId = str2;
        }
        if ((i & EnumC2825b.GCM_TAG_BITS_LENGTH) == 0) {
            this.type = CloudObjectType.FOLDER;
        } else {
            this.type = cloudObjectType;
        }
        if ((i & 256) == 0) {
            this.name = "";
        } else {
            this.name = str3;
        }
        if ((i & 512) == 0) {
            this.bookmarked = false;
        } else {
            this.bookmarked = z;
        }
        if ((i & 1024) == 0) {
            this.preview = null;
        } else {
            this.preview = str4;
        }
        if ((i & 2048) == 0) {
            this.sourceId = null;
        } else {
            this.sourceId = str5;
        }
        if ((i & 4096) == 0) {
            this.source = null;
        } else {
            this.source = cloudSourceType;
        }
        this.nameWithoutExtension = str6;
    }

    @JvmStatic
    public static final /* synthetic */ void z(CloudFolder self, d output, SerialDescriptor serialDesc) {
        p[] pVarArr = R;
        output.B(serialDesc, 0, CloudFolderInfo.a.a, self.folder);
        output.s(serialDesc, 1, self.getCreatedAt());
        output.s(serialDesc, 2, self.getUpdatedAt());
        output.s(serialDesc, 3, self.getDrawerId());
        if (output.o(serialDesc, 4) || self.getSortPriority() != 0) {
            output.l(serialDesc, 4, self.getSortPriority());
        }
        output.n(serialDesc, 5, self.getId());
        if (output.o(serialDesc, 6) || self.getParentFolderId() != null) {
            output.z(serialDesc, 6, Y0.a, self.getParentFolderId());
        }
        if (output.o(serialDesc, 7) || self.getType() != CloudObjectType.FOLDER) {
            output.B(serialDesc, 7, pVarArr[7], self.getType());
        }
        if (output.o(serialDesc, 8) || !Intrinsics.e(self.getName(), "")) {
            output.n(serialDesc, 8, self.getName());
        }
        if (output.o(serialDesc, 9) || self.getBookmarked()) {
            output.m(serialDesc, 9, self.getBookmarked());
        }
        if (output.o(serialDesc, 10) || self.getPreview() != null) {
            output.z(serialDesc, 10, Y0.a, self.getPreview());
        }
        if (output.o(serialDesc, 11) || self.getSourceId() != null) {
            output.z(serialDesc, 11, Y0.a, self.getSourceId());
        }
        if (output.o(serialDesc, 12) || self.getSource() != null) {
            output.z(serialDesc, 12, pVarArr[12], self.getSource());
        }
        output.n(serialDesc, 13, self.getNameWithoutExtension());
    }

    @Override // com.kakao.talk.drawer.drive.model.CloudObject
    /* JADX INFO: renamed from: b, reason: from getter */
    public String getSourceId() {
        return this.sourceId;
    }

    @Override // com.kakao.talk.drawer.drive.model.CloudObject, yt.InterfaceC3338a
    /* JADX INFO: renamed from: c, reason: from getter */
    public CloudSourceType getSource() {
        return this.source;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public long getCreatedAt() {
        return this.createdAt;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CloudFolder)) {
            return false;
        }
        CloudFolder cloudFolder = (CloudFolder) other;
        return getUpdatedAt() == cloudFolder.getUpdatedAt() && Intrinsics.e(getId(), cloudFolder.getId()) && Intrinsics.e(getName(), cloudFolder.getName()) && getBookmarked() == cloudFolder.getBookmarked();
    }

    @Override // com.kakao.talk.drawer.drive.model.CloudObject, yt.InterfaceC3338a
    public String getId() {
        return this.id;
    }

    @Override // com.kakao.talk.drawer.drive.model.CloudObject, yt.InterfaceC3338a
    public String getName() {
        return this.name;
    }

    @Override // com.kakao.talk.drawer.drive.model.CloudObject
    /* JADX INFO: renamed from: h, reason: from getter */
    public long getDrawerId() {
        return this.drawerId;
    }

    public int hashCode() {
        return getId().hashCode();
    }

    @Override // com.kakao.talk.drawer.drive.model.CloudObject
    /* JADX INFO: renamed from: i, reason: from getter */
    public boolean getBookmarked() {
        return this.bookmarked;
    }

    public CloudSourceType j() {
        return CloudObject.a.b(this);
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final CloudFolderInfo getFolder() {
        return this.folder;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public String getNameWithoutExtension() {
        return this.nameWithoutExtension;
    }

    @Override // com.kakao.talk.drawer.drive.model.CloudObject
    /* JADX INFO: renamed from: m, reason: from getter */
    public String getParentFolderId() {
        return this.parentFolderId;
    }

    @Override // com.kakao.talk.drawer.drive.model.CloudObject
    /* JADX INFO: renamed from: q, reason: from getter */
    public int getSortPriority() {
        return this.sortPriority;
    }

    public String toString() {
        return "CloudFolder(folder=" + this.folder + ", createdAt=" + this.createdAt + ", updatedAt=" + this.updatedAt + ", drawerId=" + this.drawerId + ", sortPriority=" + this.sortPriority + ", id=" + this.id + ", parentFolderId=" + this.parentFolderId + ", type=" + this.type + ", name=" + this.name + ", bookmarked=" + this.bookmarked + ", preview=" + this.preview + ", sourceId=" + this.sourceId + ", source=" + this.source + ", nameWithoutExtension=" + this.nameWithoutExtension + ")";
    }

    @Override // com.kakao.talk.drawer.drive.model.CloudObject
    public boolean u() {
        return CloudObject.a.c(this);
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    public String getPreview() {
        return this.preview;
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public CloudObjectType getType() {
        return this.type;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.j(dest, "dest");
        this.folder.writeToParcel(dest, flags);
        dest.writeLong(this.createdAt);
        dest.writeLong(this.updatedAt);
        dest.writeLong(this.drawerId);
        dest.writeInt(this.sortPriority);
        dest.writeString(this.id);
        dest.writeString(this.parentFolderId);
        dest.writeString(this.type.name());
        dest.writeString(this.name);
        dest.writeInt(this.bookmarked ? 1 : 0);
        dest.writeString(this.preview);
        dest.writeString(this.sourceId);
        CloudSourceType cloudSourceType = this.source;
        if (cloudSourceType == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(cloudSourceType.name());
        }
        dest.writeString(this.nameWithoutExtension);
    }

    /* JADX INFO: renamed from: x, reason: from getter */
    public long getUpdatedAt() {
        return this.updatedAt;
    }

    public CloudFolder(CloudFolderInfo cloudFolderInfo, long j, long j2, long j3, int i, String str, String str2, CloudObjectType cloudObjectType, String str3, boolean z, String str4, String str5, CloudSourceType cloudSourceType, String str6) {
        Intrinsics.j(cloudFolderInfo, "folder");
        Intrinsics.j(str, "id");
        Intrinsics.j(cloudObjectType, "type");
        Intrinsics.j(str3, "name");
        Intrinsics.j(str6, "nameWithoutExtension");
        this.folder = cloudFolderInfo;
        this.createdAt = j;
        this.updatedAt = j2;
        this.drawerId = j3;
        this.sortPriority = i;
        this.id = str;
        this.parentFolderId = str2;
        this.type = cloudObjectType;
        this.name = str3;
        this.bookmarked = z;
        this.preview = str4;
        this.sourceId = str5;
        this.source = cloudSourceType;
        this.nameWithoutExtension = str6;
    }
}
