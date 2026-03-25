package com.kakao.talk.drawer.drive.model;

import My0.c;
import My0.n;
import My0.o;
import My0.p;
import Pj.c0;
import Py0.d;
import Qy0.E0;
import Qy0.J0;
import Qy0.N;
import Qy0.T0;
import Qy0.X;
import Qy0.Y0;
import Qy0.i;
import Qy0.i0;
import Rj.l;
import android.os.Parcel;
import android.os.Parcelable;
import com.kakao.talk.core.loco.model.proto.LocoGetConf;
import com.kakao.talk.drawer.drive.model.CloudFileInfo;
import com.kakao.talk.drawer.drive.model.CloudObject;
import iq.EnumC2825b;
import java.util.Locale;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysKt;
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
import ry0.C1083h;
import ry0.C2603J0;
import yt.InterfaceC3338a;

/* JADX INFO: compiled from: CloudObject.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@n("FILE")
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\bJ\b\u0087\b\u0018\u0000 \u0087\u00012\u00020\u00012\u00020\u00022\u00020\u0003:\u0003T\u0087\u0001B³\u0001\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0011\u001a\u00020\f\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\u0006\u0010\u0018\u001a\u00020\f\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u001c\u0010\u001dBÏ\u0001\b\u0010\u0012\u0006\u0010\u001e\u001a\u00020\n\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\f\u0012\b\u0010 \u001a\u0004\u0018\u00010\f\u0012\b\u0010\"\u001a\u0004\u0018\u00010!¢\u0006\u0004\b\u001c\u0010#J\u000f\u0010$\u001a\u00020\u0012H\u0002¢\u0006\u0004\b$\u0010%J'\u0010,\u001a\u00020+2\u0006\u0010&\u001a\u00020\u00002\u0006\u0010(\u001a\u00020'2\u0006\u0010*\u001a\u00020)H\u0001¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\u0016H\u0016¢\u0006\u0004\b.\u0010/J\r\u00100\u001a\u00020\u0012¢\u0006\u0004\b0\u0010%J\u000f\u00102\u001a\u0004\u0018\u000101¢\u0006\u0004\b2\u00103J\r\u00104\u001a\u00020\u0012¢\u0006\u0004\b4\u0010%J\u000f\u00106\u001a\u000205H\u0016¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00020\nH\u0016¢\u0006\u0004\b8\u00109J\u001a\u0010<\u001a\u00020\u00122\b\u0010;\u001a\u0004\u0018\u00010:H\u0096\u0002¢\u0006\u0004\b<\u0010=J\u001d\u0010A\u001a\u00020+2\u0006\u0010?\u001a\u00020>2\u0006\u0010@\u001a\u00020\n¢\u0006\u0004\bA\u0010BJ\r\u0010C\u001a\u00020\n¢\u0006\u0004\bC\u00109JÈ\u0001\u0010D\u001a\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\f2\b\b\u0002\u0010\u0013\u001a\u00020\u00122\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\b\u0002\u0010\u0018\u001a\u00020\f2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\bD\u0010EJ\u0010\u0010F\u001a\u00020\fHÖ\u0001¢\u0006\u0004\bF\u0010GR \u0010\u0005\u001a\u00020\u00048\u0016X\u0097\u0004¢\u0006\u0012\n\u0004\bH\u0010I\u0012\u0004\bL\u0010M\u001a\u0004\bJ\u0010KR \u0010\u0007\u001a\u00020\u00068\u0016X\u0097\u0004¢\u0006\u0012\n\u0004\bN\u0010O\u0012\u0004\bR\u0010M\u001a\u0004\bP\u0010QR \u0010\b\u001a\u00020\u00068\u0016X\u0097\u0004¢\u0006\u0012\n\u0004\bS\u0010O\u0012\u0004\bU\u0010M\u001a\u0004\bT\u0010QR \u0010\t\u001a\u00020\u00068\u0016X\u0097\u0004¢\u0006\u0012\n\u0004\bV\u0010O\u0012\u0004\bX\u0010M\u001a\u0004\bW\u0010QR \u0010\u000b\u001a\u00020\n8\u0016X\u0097\u0004¢\u0006\u0012\n\u0004\bY\u0010Z\u0012\u0004\b\\\u0010M\u001a\u0004\b[\u00109R \u0010\r\u001a\u00020\f8\u0016X\u0097\u0004¢\u0006\u0012\n\u0004\b6\u0010]\u0012\u0004\b_\u0010M\u001a\u0004\b^\u0010GR*\u0010\u000e\u001a\u0004\u0018\u00010\f8\u0016@\u0016X\u0097\u000e¢\u0006\u0018\n\u0004\bZ\u0010]\u0012\u0004\bc\u0010M\u001a\u0004\b`\u0010G\"\u0004\ba\u0010bR \u0010\u0010\u001a\u00020\u000f8\u0016X\u0097\u0004¢\u0006\u0012\n\u0004\bO\u0010d\u0012\u0004\bg\u0010M\u001a\u0004\be\u0010fR \u0010\u0011\u001a\u00020\f8\u0016X\u0097\u0004¢\u0006\u0012\n\u0004\bh\u0010]\u0012\u0004\bj\u0010M\u001a\u0004\bi\u0010GR(\u0010\u0013\u001a\u00020\u00128\u0016@\u0016X\u0097\u000e¢\u0006\u0018\n\u0004\be\u0010k\u0012\u0004\bo\u0010M\u001a\u0004\bl\u0010%\"\u0004\bm\u0010nR\"\u0010\u0014\u001a\u0004\u0018\u00010\f8\u0016X\u0097\u0004¢\u0006\u0012\n\u0004\b4\u0010]\u0012\u0004\bp\u0010M\u001a\u0004\bh\u0010GR\"\u0010\u0015\u001a\u0004\u0018\u00010\f8\u0016X\u0097\u0004¢\u0006\u0012\n\u0004\bq\u0010]\u0012\u0004\bs\u0010M\u001a\u0004\br\u0010GR\"\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0016X\u0097\u0004¢\u0006\u0012\n\u0004\bt\u0010u\u0012\u0004\bw\u0010M\u001a\u0004\bv\u0010/R \u0010\u0018\u001a\u00020\f8\u0016X\u0097\u0004¢\u0006\u0012\n\u0004\b$\u0010]\u0012\u0004\bx\u0010M\u001a\u0004\bO\u0010GR\"\u0010\u0019\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\by\u0010z\u0012\u0004\b}\u0010M\u001a\u0004\b{\u0010|R\"\u0010\u001a\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b~\u0010z\u0012\u0004\b\u007f\u0010M\u001a\u0004\bY\u0010|R$\u0010\u001b\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0014\n\u0004\b0\u0010z\u0012\u0005\b\u0081\u0001\u0010M\u001a\u0005\b\u0080\u0001\u0010|R$\u0010\u001f\u001a\u0004\u0018\u00010\f8\u0016X\u0096\u0004¢\u0006\u0014\n\u0004\bm\u0010]\u0012\u0005\b\u0083\u0001\u0010M\u001a\u0005\b\u0082\u0001\u0010GR%\u0010 \u001a\u0004\u0018\u00010\f8\u0016X\u0096\u0004¢\u0006\u0015\n\u0005\b\u0084\u0001\u0010]\u0012\u0005\b\u0086\u0001\u0010M\u001a\u0005\b\u0085\u0001\u0010G¨\u0006\u0088\u0001"}, d2 = {"Lcom/kakao/talk/drawer/drive/model/CloudFile;", "Lcom/kakao/talk/drawer/drive/model/CloudObject;", "Lyt/a;", "Landroid/os/Parcelable;", "Lcom/kakao/talk/drawer/drive/model/CloudFileInfo;", "file", "", "createdAt", "updatedAt", "drawerId", "", "sortPriority", "", "id", "parentFolderId", "Lcom/kakao/talk/drawer/drive/model/CloudObjectType;", "type", "name", "", "bookmarked", "preview", "sourceId", "Lcom/kakao/talk/drawer/drive/model/CloudSourceType;", "source", "nameWithoutExtension", "chatId", "contentLogId", "authorId", "<init>", "(Lcom/kakao/talk/drawer/drive/model/CloudFileInfo;JJJILjava/lang/String;Ljava/lang/String;Lcom/kakao/talk/drawer/drive/model/CloudObjectType;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Lcom/kakao/talk/drawer/drive/model/CloudSourceType;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;)V", "seen0", "thumbnailUrl", "downloadUrl", "LQy0/T0;", "serializationConstructorMarker", "(ILcom/kakao/talk/drawer/drive/model/CloudFileInfo;JJJILjava/lang/String;Ljava/lang/String;Lcom/kakao/talk/drawer/drive/model/CloudObjectType;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Lcom/kakao/talk/drawer/drive/model/CloudSourceType;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;LQy0/T0;)V", "P", "()Z", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "W", "(Lcom/kakao/talk/drawer/drive/model/CloudFile;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "j", "()Lcom/kakao/talk/drawer/drive/model/CloudSourceType;", "S", "LRj/l;", "w", "()LRj/l;", "M", "LAu/c;", "H", "()LAu/c;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Landroid/os/Parcel;", "dest", "flags", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "x", "(Lcom/kakao/talk/drawer/drive/model/CloudFileInfo;JJJILjava/lang/String;Ljava/lang/String;Lcom/kakao/talk/drawer/drive/model/CloudObjectType;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Lcom/kakao/talk/drawer/drive/model/CloudSourceType;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;)Lcom/kakao/talk/drawer/drive/model/CloudFile;", "toString", "()Ljava/lang/String;", "C", "Lcom/kakao/talk/drawer/drive/model/CloudFileInfo;", "l", "()Lcom/kakao/talk/drawer/drive/model/CloudFileInfo;", "getFile$annotations", "()V", "D", "J", "e", "()J", "getCreatedAt$annotations", "E", "a", "getUpdatedAt$annotations", "F", "h", "getDrawerId$annotations", "G", "I", "q", "getSortPriority$annotations", "Ljava/lang/String;", "getId", "getId$annotations", "m", "V", "(Ljava/lang/String;)V", "getParentFolderId$annotations", "Lcom/kakao/talk/drawer/drive/model/CloudObjectType;", "L", "()Lcom/kakao/talk/drawer/drive/model/CloudObjectType;", "getType$annotations", "K", "getName", "getName$annotations", "Z", "i", "T", "(Z)V", "getBookmarked$annotations", "getPreview$annotations", "N", "b", "getSourceId$annotations", "O", "Lcom/kakao/talk/drawer/drive/model/CloudSourceType;", "c", "getSource$annotations", "getNameWithoutExtension$annotations", "Q", "Ljava/lang/Long;", "A", "()Ljava/lang/Long;", "getChatId$annotations", "R", "getContentLogId$annotations", "getAuthorId", "getAuthorId$annotations", "getThumbnailUrl", "getThumbnailUrl$annotations", "U", "k", "getDownloadUrl$annotations", "Companion", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@o
@SourceDebugExtension
public final /* data */ class CloudFile implements CloudObject, InterfaceC3338a, Parcelable {

    /* JADX INFO: renamed from: C, reason: from kotlin metadata and from toString */
    public final CloudFileInfo file;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata and from toString */
    public final long createdAt;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata and from toString */
    public final long updatedAt;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata and from toString */
    public final long drawerId;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata and from toString */
    public final int sortPriority;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata and from toString */
    public final String id;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata and from toString */
    public String parentFolderId;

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

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata and from toString */
    public final Long chatId;

    /* JADX INFO: renamed from: R, reason: from kotlin metadata and from toString */
    public final Long contentLogId;

    /* JADX INFO: renamed from: S, reason: from kotlin metadata and from toString */
    public final Long authorId;

    /* JADX INFO: renamed from: T, reason: from kotlin metadata */
    public final String thumbnailUrl;

    /* JADX INFO: renamed from: U, reason: from kotlin metadata */
    public final String downloadUrl;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int V = 8;
    public static final Parcelable.Creator<CloudFile> CREATOR = new b();

    @JvmField
    public static final KSerializer<Object>[] W = {null, null, null, null, null, null, null, CloudObjectType.INSTANCE.serializer(), null, null, null, null, CloudSourceType.INSTANCE.serializer(), null, null, null, null, null, null};

    /* JADX INFO: compiled from: CloudObject.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/drawer/drive/model/CloudFile$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/drawer/drive/model/CloudFile;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<CloudFile> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: CloudObject.kt */
    @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakao/talk/drawer/drive/model/CloudFile.$serializer", "LQy0/N;", "Lcom/kakao/talk/drawer/drive/model/CloudFile;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/drawer/drive/model/CloudFile;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/drawer/drive/model/CloudFile;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Deprecated
    public /* synthetic */ class a implements N<CloudFile> {
        public static final a a;
        public static final int b;
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            a = aVar;
            b = 8;
            J0 j0 = new J0("FILE", aVar, 19);
            j0.p("file", false);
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
            j0.p("chatId", true);
            j0.p("contentLogId", true);
            j0.p("authorId", true);
            j0.p("thumbnailUrl", true);
            j0.p("downloadUrl", true);
            descriptor = j0;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final CloudFile deserialize(Decoder decoder) throws UnknownFieldException {
            String str;
            CloudSourceType cloudSourceType;
            String str2;
            Long l;
            CloudObjectType cloudObjectType;
            int i;
            CloudFileInfo cloudFileInfo;
            String str3;
            Long l2;
            Long l3;
            String str4;
            String str5;
            String str6;
            int i2;
            String str7;
            String str8;
            boolean z;
            long j;
            long j2;
            long j3;
            c[] cVarArr;
            int i3;
            c[] cVarArr2;
            c[] cVarArr3;
            char c;
            Intrinsics.j(decoder, "decoder");
            SerialDescriptor serialDescriptor = descriptor;
            Py0.c cVarB = decoder.b(serialDescriptor);
            c[] cVarArr4 = CloudFile.W;
            if (cVarB.i()) {
                CloudFileInfo cloudFileInfo2 = (CloudFileInfo) cVarB.s(serialDescriptor, 0, CloudFileInfo.a.a, (Object) null);
                long jD = cVarB.d(serialDescriptor, 1);
                long jD2 = cVarB.d(serialDescriptor, 2);
                long jD3 = cVarB.d(serialDescriptor, 3);
                int iE = cVarB.e(serialDescriptor, 4);
                String strH = cVarB.h(serialDescriptor, 5);
                Y0 y0 = Y0.a;
                String str9 = (String) cVarB.y(serialDescriptor, 6, y0, (Object) null);
                CloudObjectType cloudObjectType2 = (CloudObjectType) cVarB.s(serialDescriptor, 7, cVarArr4[7], (Object) null);
                String strH2 = cVarB.h(serialDescriptor, 8);
                boolean zC = cVarB.C(serialDescriptor, 9);
                String str10 = (String) cVarB.y(serialDescriptor, 10, y0, (Object) null);
                String str11 = (String) cVarB.y(serialDescriptor, 11, y0, (Object) null);
                CloudSourceType cloudSourceType2 = (CloudSourceType) cVarB.y(serialDescriptor, 12, cVarArr4[12], (Object) null);
                String strH3 = cVarB.h(serialDescriptor, 13);
                i0 i0Var = i0.a;
                Long l4 = (Long) cVarB.y(serialDescriptor, 14, i0Var, (Object) null);
                Long l5 = (Long) cVarB.y(serialDescriptor, 15, i0Var, (Object) null);
                Long l6 = (Long) cVarB.y(serialDescriptor, 16, i0Var, (Object) null);
                String str12 = (String) cVarB.y(serialDescriptor, 17, y0, (Object) null);
                l = l6;
                str3 = (String) cVarB.y(serialDescriptor, 18, y0, (Object) null);
                str = str12;
                str7 = strH2;
                i2 = iE;
                str6 = strH;
                cloudObjectType = cloudObjectType2;
                i = 524287;
                str5 = str10;
                z = zC;
                str2 = str9;
                str4 = str11;
                j = jD3;
                l2 = l5;
                l3 = l4;
                cloudSourceType = cloudSourceType2;
                str8 = strH3;
                cloudFileInfo = cloudFileInfo2;
                j2 = jD;
                j3 = jD2;
            } else {
                int iE2 = 0;
                boolean zC2 = false;
                int i4 = 7;
                boolean z2 = true;
                String str13 = null;
                CloudSourceType cloudSourceType3 = null;
                Long l7 = null;
                CloudObjectType cloudObjectType3 = null;
                String str14 = null;
                Long l8 = null;
                Long l9 = null;
                String str15 = null;
                String str16 = null;
                String strH4 = null;
                CloudFileInfo cloudFileInfo3 = null;
                String strH5 = null;
                long jD4 = 0;
                long jD5 = 0;
                long jD6 = 0;
                int i5 = 0;
                String str17 = null;
                String strH6 = null;
                while (z2) {
                    int iU = cVarB.u(serialDescriptor);
                    switch (iU) {
                        case -1:
                            z2 = false;
                            iE2 = iE2;
                            i4 = 7;
                            break;
                        case 0:
                            cVarArr2 = cVarArr4;
                            cloudFileInfo3 = (CloudFileInfo) cVarB.s(serialDescriptor, 0, CloudFileInfo.a.a, cloudFileInfo3);
                            i5 |= 1;
                            iE2 = iE2;
                            cVarArr4 = cVarArr2;
                            i4 = 7;
                            break;
                        case 1:
                            cVarArr2 = cVarArr4;
                            jD5 = cVarB.d(serialDescriptor, 1);
                            i5 |= 2;
                            cVarArr4 = cVarArr2;
                            i4 = 7;
                            break;
                        case 2:
                            cVarArr2 = cVarArr4;
                            jD6 = cVarB.d(serialDescriptor, 2);
                            i5 |= 4;
                            cVarArr4 = cVarArr2;
                            i4 = 7;
                            break;
                        case 3:
                            cVarArr2 = cVarArr4;
                            jD4 = cVarB.d(serialDescriptor, 3);
                            i5 |= 8;
                            cVarArr4 = cVarArr2;
                            i4 = 7;
                            break;
                        case 4:
                            cVarArr2 = cVarArr4;
                            i5 |= 16;
                            iE2 = cVarB.e(serialDescriptor, 4);
                            cVarArr4 = cVarArr2;
                            i4 = 7;
                            break;
                        case 5:
                            cVarArr2 = cVarArr4;
                            strH6 = cVarB.h(serialDescriptor, 5);
                            i5 |= 32;
                            cVarArr4 = cVarArr2;
                            i4 = 7;
                            break;
                        case 6:
                            cVarArr2 = cVarArr4;
                            str17 = (String) cVarB.y(serialDescriptor, 6, Y0.a, str17);
                            i5 |= 64;
                            cVarArr4 = cVarArr2;
                            i4 = 7;
                            break;
                        case 7:
                            cVarArr = cVarArr4;
                            cloudObjectType3 = (CloudObjectType) cVarB.s(serialDescriptor, i4, cVarArr[i4], cloudObjectType3);
                            i5 |= EnumC2825b.GCM_TAG_BITS_LENGTH;
                            cVarArr4 = cVarArr;
                            break;
                        case 8:
                            cVarArr = cVarArr4;
                            strH4 = cVarB.h(serialDescriptor, 8);
                            i5 |= 256;
                            cVarArr4 = cVarArr;
                            break;
                        case 9:
                            cVarArr3 = cVarArr4;
                            c = '\n';
                            zC2 = cVarB.C(serialDescriptor, 9);
                            i5 |= 512;
                            cVarArr4 = cVarArr3;
                            break;
                        case 10:
                            cVarArr3 = cVarArr4;
                            c = '\n';
                            str16 = (String) cVarB.y(serialDescriptor, 10, Y0.a, str16);
                            i5 |= 1024;
                            cVarArr4 = cVarArr3;
                            break;
                        case LocoGetConf.TrailerInfo.VIDEO_UP_MAX_SIZE_FIELD_NUMBER /* 11 */:
                            cVarArr = cVarArr4;
                            str15 = (String) cVarB.y(serialDescriptor, 11, Y0.a, str15);
                            i5 |= 2048;
                            cVarArr4 = cVarArr;
                            break;
                        case LocoGetConf.TrailerInfo.VIDEO_TRANSCODING_BITRATE_FIELD_NUMBER /* 12 */:
                            cVarArr = cVarArr4;
                            cloudSourceType3 = (CloudSourceType) cVarB.y(serialDescriptor, 12, cVarArr[12], cloudSourceType3);
                            i5 |= 4096;
                            cVarArr4 = cVarArr;
                            break;
                        case LocoGetConf.TrailerInfo.VIDEO_TRANSCODING_RESOLUTION_FIELD_NUMBER /* 13 */:
                            cVarArr = cVarArr4;
                            strH5 = cVarB.h(serialDescriptor, 13);
                            i5 |= 8192;
                            cVarArr4 = cVarArr;
                            break;
                        case LocoGetConf.TrailerInfo.CONTENT_EXPIRE_TIME_FIELD_NUMBER /* 14 */:
                            cVarArr = cVarArr4;
                            l9 = (Long) cVarB.y(serialDescriptor, 14, i0.a, l9);
                            i5 |= Op.c.DELETED_ALL_CHAT_TYPE;
                            cVarArr4 = cVarArr;
                            break;
                        case 15:
                            cVarArr = cVarArr4;
                            l8 = (Long) cVarB.y(serialDescriptor, 15, i0.a, l8);
                            i3 = Op.c.OPENLINK_ILLEGAL_BLIND;
                            i5 |= i3;
                            cVarArr4 = cVarArr;
                            break;
                        case 16:
                            cVarArr = cVarArr4;
                            l7 = (Long) cVarB.y(serialDescriptor, 16, i0.a, l7);
                            i3 = 65536;
                            i5 |= i3;
                            cVarArr4 = cVarArr;
                            break;
                        case 17:
                            cVarArr = cVarArr4;
                            str13 = (String) cVarB.y(serialDescriptor, 17, Y0.a, str13);
                            i3 = 131072;
                            i5 |= i3;
                            cVarArr4 = cVarArr;
                            break;
                        case 18:
                            cVarArr = cVarArr4;
                            str14 = (String) cVarB.y(serialDescriptor, 18, Y0.a, str14);
                            i3 = 262144;
                            i5 |= i3;
                            cVarArr4 = cVarArr;
                            break;
                        default:
                            throw new UnknownFieldException(iU);
                    }
                }
                str = str13;
                cloudSourceType = cloudSourceType3;
                str2 = str17;
                l = l7;
                cloudObjectType = cloudObjectType3;
                i = i5;
                cloudFileInfo = cloudFileInfo3;
                str3 = str14;
                l2 = l8;
                l3 = l9;
                str4 = str15;
                str5 = str16;
                str6 = strH6;
                i2 = iE2;
                str7 = strH4;
                str8 = strH5;
                z = zC2;
                j = jD4;
                j2 = jD5;
                j3 = jD6;
            }
            cVarB.c(serialDescriptor);
            return new CloudFile(i, cloudFileInfo, j2, j3, j, i2, str6, str2, cloudObjectType, str7, z, str5, str4, cloudSourceType, str8, l3, l2, l, str, str3, null);
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final void serialize(Encoder encoder, CloudFile value) {
            Intrinsics.j(encoder, "encoder");
            Intrinsics.j(value, "value");
            SerialDescriptor serialDescriptor = descriptor;
            d dVarB = encoder.b(serialDescriptor);
            CloudFile.W(value, dVarB, serialDescriptor);
            dVarB.c(serialDescriptor);
        }

        public final KSerializer<?>[] childSerializers() {
            KSerializer<?>[] kSerializerArr = CloudFile.W;
            KSerializer<?> kSerializer = i0.a;
            KSerializer<?> kSerializer2 = Y0.a;
            return new KSerializer[]{CloudFileInfo.a.a, kSerializer, kSerializer, kSerializer, X.a, kSerializer2, Ny0.a.u(kSerializer2), kSerializerArr[7], kSerializer2, i.a, Ny0.a.u(kSerializer2), Ny0.a.u(kSerializer2), Ny0.a.u(kSerializerArr[12]), kSerializer2, Ny0.a.u(kSerializer), Ny0.a.u(kSerializer), Ny0.a.u(kSerializer), Ny0.a.u(kSerializer2), Ny0.a.u(kSerializer2)};
        }

        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }
    }

    /* JADX INFO: compiled from: CloudObject.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class b implements Parcelable.Creator<CloudFile> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CloudFile createFromParcel(Parcel parcel) {
            Intrinsics.j(parcel, "parcel");
            return new CloudFile(CloudFileInfo.CREATOR.createFromParcel(parcel), parcel.readLong(), parcel.readLong(), parcel.readLong(), parcel.readInt(), parcel.readString(), parcel.readString(), CloudObjectType.valueOf(parcel.readString()), parcel.readString(), parcel.readInt() != 0, parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : CloudSourceType.valueOf(parcel.readString()), parcel.readString(), parcel.readInt() == 0 ? null : Long.valueOf(parcel.readLong()), parcel.readInt() == 0 ? null : Long.valueOf(parcel.readLong()), parcel.readInt() != 0 ? Long.valueOf(parcel.readLong()) : null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final CloudFile[] newArray(int i) {
            return new CloudFile[i];
        }
    }

    public /* synthetic */ CloudFile(int i, CloudFileInfo cloudFileInfo, long j, long j2, long j3, int i2, String str, String str2, CloudObjectType cloudObjectType, String str3, boolean z, String str4, String str5, CloudSourceType cloudSourceType, String str6, Long l, Long l2, Long l3, String str7, String str8, T0 t0) {
        if (8239 != (i & 8239)) {
            E0.b(i, 8239, a.a.getDescriptor());
        }
        this.file = cloudFileInfo;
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
            this.type = CloudObjectType.FILE;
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
        if ((i & Op.c.DELETED_ALL_CHAT_TYPE) == 0) {
            this.chatId = null;
        } else {
            this.chatId = l;
        }
        if ((32768 & i) == 0) {
            this.contentLogId = null;
        } else {
            this.contentLogId = l2;
        }
        if ((65536 & i) == 0) {
            this.authorId = null;
        } else {
            this.authorId = l3;
        }
        if ((131072 & i) == 0) {
            this.thumbnailUrl = null;
        } else {
            this.thumbnailUrl = str7;
        }
        if ((i & 262144) == 0) {
            this.downloadUrl = null;
        } else {
            this.downloadUrl = str8;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void W(CloudFile self, d output, SerialDescriptor serialDesc) {
        p[] pVarArr = W;
        output.B(serialDesc, 0, CloudFileInfo.a.a, self.getFile());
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
        if (output.o(serialDesc, 7) || self.getType() != CloudObjectType.FILE) {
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
        if (output.o(serialDesc, 14) || self.chatId != null) {
            output.z(serialDesc, 14, i0.a, self.chatId);
        }
        if (output.o(serialDesc, 15) || self.contentLogId != null) {
            output.z(serialDesc, 15, i0.a, self.contentLogId);
        }
        if (output.o(serialDesc, 16) || self.authorId != null) {
            output.z(serialDesc, 16, i0.a, self.authorId);
        }
        if (output.o(serialDesc, 17) || self.getThumbnailUrl() != null) {
            output.z(serialDesc, 17, Y0.a, self.getThumbnailUrl());
        }
        if (!output.o(serialDesc, 18) && self.getDownloadUrl() == null) {
            return;
        }
        output.z(serialDesc, 18, Y0.a, self.getDownloadUrl());
    }

    public static /* synthetic */ CloudFile z(CloudFile cloudFile, CloudFileInfo cloudFileInfo, long j, long j2, long j3, int i, String str, String str2, CloudObjectType cloudObjectType, String str3, boolean z, String str4, String str5, CloudSourceType cloudSourceType, String str6, Long l, Long l2, Long l3, int i2, Object obj) {
        Long l4;
        Long l5;
        CloudFileInfo cloudFileInfo2 = (i2 & 1) != 0 ? cloudFile.file : cloudFileInfo;
        long j4 = (i2 & 2) != 0 ? cloudFile.createdAt : j;
        long j5 = (i2 & 4) != 0 ? cloudFile.updatedAt : j2;
        long j6 = (i2 & 8) != 0 ? cloudFile.drawerId : j3;
        int i3 = (i2 & 16) != 0 ? cloudFile.sortPriority : i;
        String str7 = (i2 & 32) != 0 ? cloudFile.id : str;
        String str8 = (i2 & 64) != 0 ? cloudFile.parentFolderId : str2;
        CloudObjectType cloudObjectType2 = (i2 & EnumC2825b.GCM_TAG_BITS_LENGTH) != 0 ? cloudFile.type : cloudObjectType;
        String str9 = (i2 & 256) != 0 ? cloudFile.name : str3;
        boolean z2 = (i2 & 512) != 0 ? cloudFile.bookmarked : z;
        String str10 = (i2 & 1024) != 0 ? cloudFile.preview : str4;
        CloudFileInfo cloudFileInfo3 = cloudFileInfo2;
        String str11 = (i2 & 2048) != 0 ? cloudFile.sourceId : str5;
        CloudSourceType cloudSourceType2 = (i2 & 4096) != 0 ? cloudFile.source : cloudSourceType;
        String str12 = (i2 & 8192) != 0 ? cloudFile.nameWithoutExtension : str6;
        Long l6 = (i2 & Op.c.DELETED_ALL_CHAT_TYPE) != 0 ? cloudFile.chatId : l;
        Long l7 = (i2 & Op.c.OPENLINK_ILLEGAL_BLIND) != 0 ? cloudFile.contentLogId : l2;
        if ((i2 & 65536) != 0) {
            l5 = l7;
            l4 = cloudFile.authorId;
        } else {
            l4 = l3;
            l5 = l7;
        }
        return cloudFile.x(cloudFileInfo3, j4, j5, j6, i3, str7, str8, cloudObjectType2, str9, z2, str10, str11, cloudSourceType2, str12, l6, l5, l4);
    }

    /* JADX INFO: renamed from: A, reason: from getter */
    public final Long getChatId() {
        return this.chatId;
    }

    public String D() {
        return CloudObject.a.a(this);
    }

    /* JADX INFO: renamed from: G, reason: from getter */
    public final Long getContentLogId() {
        return this.contentLogId;
    }

    public Au.c H() {
        return getFile().getContentType();
    }

    /* JADX INFO: renamed from: J, reason: from getter */
    public String getNameWithoutExtension() {
        return this.nameWithoutExtension;
    }

    /* JADX INFO: renamed from: K, reason: from getter */
    public String getPreview() {
        return this.preview;
    }

    /* JADX INFO: renamed from: L, reason: from getter */
    public CloudObjectType getType() {
        return this.type;
    }

    public final boolean M() {
        String lowerCase = getFile().getExtension().toLowerCase(Locale.ROOT);
        Intrinsics.i(lowerCase, "toLowerCase(...)");
        return ArraysKt___ArraysKt.l0(C1083h.a.c(), lowerCase);
    }

    public final boolean P() {
        String lowerCase = getFile().getExtension().toLowerCase(Locale.ROOT);
        Intrinsics.i(lowerCase, "toLowerCase(...)");
        C1083h c1083h = C1083h.a;
        return ArraysKt___ArraysKt.l0(c1083h.c(), lowerCase) || ArraysKt___ArraysKt.l0(c1083h.l(), lowerCase);
    }

    public final boolean S() {
        String comment = getFile().getComment();
        return (comment == null || comment.length() == 0 || getSource() != CloudSourceType.TALK) ? false : true;
    }

    public void T(boolean z) {
        this.bookmarked = z;
    }

    public void V(String str) {
        this.parentFolderId = str;
    }

    @Override // yt.InterfaceC3338a
    /* JADX INFO: renamed from: a, reason: from getter */
    public long getUpdatedAt() {
        return this.updatedAt;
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

    @Override // yt.InterfaceC3338a
    /* JADX INFO: renamed from: e, reason: from getter */
    public long getCreatedAt() {
        return this.createdAt;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CloudFile)) {
            return false;
        }
        CloudFile cloudFile = (CloudFile) other;
        return getUpdatedAt() == cloudFile.getUpdatedAt() && Intrinsics.e(getId(), cloudFile.getId()) && Intrinsics.e(getName(), cloudFile.getName()) && getBookmarked() == cloudFile.getBookmarked();
    }

    @Override // com.kakao.talk.drawer.drive.model.CloudObject, yt.InterfaceC3338a
    public String getId() {
        return this.id;
    }

    @Override // com.kakao.talk.drawer.drive.model.CloudObject, yt.InterfaceC3338a
    public String getName() {
        return this.name;
    }

    @Override // yt.InterfaceC3338a
    public String getThumbnailUrl() {
        return this.thumbnailUrl;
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

    @Override // yt.InterfaceC3338a
    public CloudSourceType j() {
        return CloudObject.a.b(this);
    }

    @Override // yt.InterfaceC3338a
    /* JADX INFO: renamed from: k, reason: from getter */
    public String getDownloadUrl() {
        return this.downloadUrl;
    }

    @Override // yt.InterfaceC3338a
    /* JADX INFO: renamed from: l, reason: from getter */
    public CloudFileInfo getFile() {
        return this.file;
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
        return "CloudFile(file=" + this.file + ", createdAt=" + this.createdAt + ", updatedAt=" + this.updatedAt + ", drawerId=" + this.drawerId + ", sortPriority=" + this.sortPriority + ", id=" + this.id + ", parentFolderId=" + this.parentFolderId + ", type=" + this.type + ", name=" + this.name + ", bookmarked=" + this.bookmarked + ", preview=" + this.preview + ", sourceId=" + this.sourceId + ", source=" + this.source + ", nameWithoutExtension=" + this.nameWithoutExtension + ", chatId=" + this.chatId + ", contentLogId=" + this.contentLogId + ", authorId=" + this.authorId + ")";
    }

    @Override // com.kakao.talk.drawer.drive.model.CloudObject
    public boolean u() {
        return CloudObject.a.c(this);
    }

    public final l w() {
        String strL = null;
        if (!P()) {
            return null;
        }
        com.kakao.talk.drawer.drive.model.a aVar = new com.kakao.talk.drawer.drive.model.a(this);
        if (aVar.T() == c0.PHOTO) {
            Long l = this.chatId;
            Long l2 = this.authorId;
            if (l != null && l2 != null) {
                strL = KO.o.l.c(C2603J0.INSTANCE.j().d0(l.longValue()), l2.longValue()).l();
            }
            return new Rj.b(aVar, strL);
        }
        Long l3 = this.chatId;
        Long l4 = this.authorId;
        if (l3 != null && l4 != null) {
            strL = KO.o.l.c(C2603J0.INSTANCE.j().d0(l3.longValue()), l4.longValue()).l();
        }
        return new Rj.c(aVar, strL);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.j(dest, "dest");
        this.file.writeToParcel(dest, flags);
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
        Long l = this.chatId;
        if (l == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l.longValue());
        }
        Long l2 = this.contentLogId;
        if (l2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l2.longValue());
        }
        Long l3 = this.authorId;
        if (l3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l3.longValue());
        }
    }

    public final CloudFile x(CloudFileInfo file, long createdAt, long updatedAt, long drawerId, int sortPriority, String id, String parentFolderId, CloudObjectType type, String name, boolean bookmarked, String preview, String sourceId, CloudSourceType source, String nameWithoutExtension, Long chatId, Long contentLogId, Long authorId) {
        Intrinsics.j(file, "file");
        Intrinsics.j(id, "id");
        Intrinsics.j(type, "type");
        Intrinsics.j(name, "name");
        Intrinsics.j(nameWithoutExtension, "nameWithoutExtension");
        return new CloudFile(file, createdAt, updatedAt, drawerId, sortPriority, id, parentFolderId, type, name, bookmarked, preview, sourceId, source, nameWithoutExtension, chatId, contentLogId, authorId);
    }

    public CloudFile(CloudFileInfo cloudFileInfo, long j, long j2, long j3, int i, String str, String str2, CloudObjectType cloudObjectType, String str3, boolean z, String str4, String str5, CloudSourceType cloudSourceType, String str6, Long l, Long l2, Long l3) {
        Intrinsics.j(cloudFileInfo, "file");
        Intrinsics.j(str, "id");
        Intrinsics.j(cloudObjectType, "type");
        Intrinsics.j(str3, "name");
        Intrinsics.j(str6, "nameWithoutExtension");
        this.file = cloudFileInfo;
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
        this.chatId = l;
        this.contentLogId = l2;
        this.authorId = l3;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.getPhiList()" because "resultVar" is null
        	at jadx.core.dex.visitors.InitCodeVariables.collectConnectedVars(InitCodeVariables.java:119)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:82)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:48)
        	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:29)
        */
    public /* synthetic */ CloudFile(com.kakao.talk.drawer.drive.model.CloudFileInfo r25, long r26, long r28, long r30, int r32, java.lang.String r33, java.lang.String r34, com.kakao.talk.drawer.drive.model.CloudObjectType r35, java.lang.String r36, boolean r37, java.lang.String r38, java.lang.String r39, com.kakao.talk.drawer.drive.model.CloudSourceType r40, java.lang.String r41, java.lang.Long r42, java.lang.Long r43, java.lang.Long r44, int r45, kotlin.jvm.internal.DefaultConstructorMarker r46) {
        /*
            r24 = this;
            r0 = r45
            r1 = r0 & 16
            r2 = 0
            if (r1 == 0) goto L9
            r11 = r2
            goto Lb
        L9:
            r11 = r32
        Lb:
            r1 = r0 & 64
            r3 = 0
            if (r1 == 0) goto L12
            r13 = r3
            goto L14
        L12:
            r13 = r34
        L14:
            r1 = r0 & 128(0x80, float:1.8E-43)
            if (r1 == 0) goto L1c
            com.kakao.talk.drawer.drive.model.CloudObjectType r1 = com.kakao.talk.drawer.drive.model.CloudObjectType.FILE
            r14 = r1
            goto L1e
        L1c:
            r14 = r35
        L1e:
            r1 = r0 & 256(0x100, float:3.59E-43)
            if (r1 == 0) goto L26
            java.lang.String r1 = ""
            r15 = r1
            goto L28
        L26:
            r15 = r36
        L28:
            r1 = r0 & 512(0x200, float:7.17E-43)
            if (r1 == 0) goto L2f
            r16 = r2
            goto L31
        L2f:
            r16 = r37
        L31:
            r1 = r0 & 1024(0x400, float:1.435E-42)
            if (r1 == 0) goto L38
            r17 = r3
            goto L3a
        L38:
            r17 = r38
        L3a:
            r1 = r0 & 2048(0x800, float:2.87E-42)
            if (r1 == 0) goto L41
            r18 = r3
            goto L43
        L41:
            r18 = r39
        L43:
            r1 = r0 & 4096(0x1000, float:5.74E-42)
            if (r1 == 0) goto L4a
            r19 = r3
            goto L4c
        L4a:
            r19 = r40
        L4c:
            r1 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r1 == 0) goto L53
            r21 = r3
            goto L55
        L53:
            r21 = r42
        L55:
            r1 = 32768(0x8000, float:4.5918E-41)
            r1 = r1 & r0
            if (r1 == 0) goto L5e
            r22 = r3
            goto L60
        L5e:
            r22 = r43
        L60:
            r1 = 65536(0x10000, float:9.1835E-41)
            r0 = r0 & r1
            if (r0 == 0) goto L76
            r23 = r3
            r4 = r25
            r5 = r26
            r7 = r28
            r9 = r30
            r12 = r33
            r20 = r41
            r3 = r24
            goto L86
        L76:
            r23 = r44
            r3 = r24
            r4 = r25
            r5 = r26
            r7 = r28
            r9 = r30
            r12 = r33
            r20 = r41
        L86:
            r3.<init>(r4, r5, r7, r9, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.drawer.drive.model.CloudFile.<init>(com.kakao.talk.drawer.drive.model.CloudFileInfo, long, long, long, int, java.lang.String, java.lang.String, com.kakao.talk.drawer.drive.model.CloudObjectType, java.lang.String, boolean, java.lang.String, java.lang.String, com.kakao.talk.drawer.drive.model.CloudSourceType, java.lang.String, java.lang.Long, java.lang.Long, java.lang.Long, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
