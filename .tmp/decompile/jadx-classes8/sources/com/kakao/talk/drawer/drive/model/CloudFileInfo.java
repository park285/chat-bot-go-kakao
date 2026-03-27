package com.kakao.talk.drawer.drive.model;

import Au.c;
import My0.o;
import My0.p;
import Py0.d;
import Qy0.E0;
import Qy0.J;
import Qy0.J0;
import Qy0.N;
import Qy0.T0;
import Qy0.X;
import Qy0.Y0;
import Qy0.i0;
import android.os.Parcel;
import android.os.Parcelable;
import com.kakao.talk.core.loco.model.proto.LocoGetConf;
import iq.EnumC2825b;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import ry0.EnumC3281b;

/* JADX INFO: compiled from: CloudObject.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\bG\b\u0087\b\u0018\u0000 ~2\u00020\u0001:\u0002\u007f~BÛ\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\r\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000f\u001a\u00020\b\u0012\b\b\u0002\u0010\u0010\u001a\u00020\b\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u001b\u0010\u001cBÓ\u0001\b\u0010\u0012\u0006\u0010\u001d\u001a\u00020\b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u000e\u001a\u00020\u0002\u0012\u0006\u0010\u000f\u001a\u00020\b\u0012\u0006\u0010\u0010\u001a\u00020\b\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b\u001b\u0010 J'\u0010'\u001a\u00020&2\u0006\u0010!\u001a\u00020\u00002\u0006\u0010#\u001a\u00020\"2\u0006\u0010%\u001a\u00020$H\u0001¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b+\u0010*J\u001d\u0010/\u001a\u00020&2\u0006\u0010-\u001a\u00020,2\u0006\u0010.\u001a\u00020\b¢\u0006\u0004\b/\u00100J\r\u00101\u001a\u00020\b¢\u0006\u0004\b1\u00102Jê\u0001\u00103\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\r\u001a\u00020\u00022\b\b\u0002\u0010\u000e\u001a\u00020\u00022\b\b\u0002\u0010\u000f\u001a\u00020\b2\b\b\u0002\u0010\u0010\u001a\u00020\b2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0018\u001a\u00020\u00172\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b3\u00104J\u0010\u00105\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b5\u0010*J\u0010\u00106\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b6\u00102J\u001a\u0010:\u001a\u0002092\b\u00108\u001a\u0004\u0018\u000107HÖ\u0003¢\u0006\u0004\b:\u0010;R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b<\u0010=\u0012\u0004\b@\u0010A\u001a\u0004\b>\u0010?R \u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b'\u0010=\u0012\u0004\bC\u0010A\u001a\u0004\bB\u0010?R \u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bD\u0010E\u0012\u0004\bG\u0010A\u001a\u0004\bF\u0010*R\"\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bH\u0010E\u0012\u0004\bJ\u0010A\u001a\u0004\bI\u0010*R \u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bK\u0010L\u0012\u0004\bN\u0010A\u001a\u0004\bM\u00102R \u0010\n\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bO\u0010L\u0012\u0004\bQ\u0010A\u001a\u0004\bP\u00102R \u0010\u000b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bL\u0010E\u0012\u0004\bS\u0010A\u001a\u0004\bR\u0010*R\"\u0010\f\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b=\u0010E\u0012\u0004\bU\u0010A\u001a\u0004\bT\u0010*R \u0010\r\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bV\u0010=\u0012\u0004\bX\u0010A\u001a\u0004\bW\u0010?R \u0010\u000e\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bY\u0010=\u0012\u0004\b[\u0010A\u001a\u0004\bZ\u0010?R \u0010\u000f\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\\\u0010L\u0012\u0004\b^\u0010A\u001a\u0004\b]\u00102R \u0010\u0010\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b_\u0010L\u0012\u0004\ba\u0010A\u001a\u0004\b`\u00102R\"\u0010\u0011\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bb\u0010E\u0012\u0004\bd\u0010A\u001a\u0004\bc\u0010*R\"\u0010\u0012\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\be\u0010E\u0012\u0004\bg\u0010A\u001a\u0004\bf\u0010*R\"\u0010\u0013\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bh\u0010E\u0012\u0004\bj\u0010A\u001a\u0004\bi\u0010*R\"\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bk\u0010l\u0012\u0004\bo\u0010A\u001a\u0004\bm\u0010nR\"\u0010\u0016\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bp\u0010E\u0012\u0004\br\u0010A\u001a\u0004\bq\u0010*R \u0010\u0018\u001a\u00020\u00178\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bs\u0010t\u0012\u0004\bw\u0010A\u001a\u0004\bu\u0010vR\"\u0010\u0019\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bx\u0010E\u0012\u0004\bz\u0010A\u001a\u0004\by\u0010*R\"\u0010\u001a\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b{\u0010E\u0012\u0004\b}\u0010A\u001a\u0004\b|\u0010*¨\u0006\u0080\u0001"}, d2 = {"Lcom/kakao/talk/drawer/drive/model/CloudFileInfo;", "Landroid/os/Parcelable;", "", "duration", "durationHq", "", "extension", "extensionHq", "", "height", "heightHq", "kageToken", "kageTokenHq", "size", "sizeHq", "width", "widthHq", "url", "urlHq", "urlNormal", "Luq/b;", "mimeType", "thumbnailUrl", "LAu/c;", "contentType", "comment", "largeFileId", "<init>", "(JJLjava/lang/String;Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;JJIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Luq/b;Ljava/lang/String;LAu/c;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "LQy0/T0;", "serializationConstructorMarker", "(IJJLjava/lang/String;Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;JJIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Luq/b;Ljava/lang/String;LAu/c;Ljava/lang/String;Ljava/lang/String;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "D", "(Lcom/kakao/talk/drawer/drive/model/CloudFileInfo;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "j", "()Ljava/lang/String;", "A", "Landroid/os/Parcel;", "dest", "flags", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "b", "(JJLjava/lang/String;Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;JJIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Luq/b;Ljava/lang/String;LAu/c;Ljava/lang/String;Ljava/lang/String;)Lcom/kakao/talk/drawer/drive/model/CloudFileInfo;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "C", "J", "k", "()J", "getDuration$annotations", "()V", "getDurationHq", "getDurationHq$annotations", "E", "Ljava/lang/String;", "l", "getExtension$annotations", "F", "getExtensionHq", "getExtensionHq$annotations", "G", "I", "getHeight", "getHeight$annotations", "H", "getHeightHq", "getHeightHq$annotations", "m", "getKageToken$annotations", "q", "getKageTokenHq$annotations", "K", "w", "getSize$annotations", "L", "getSizeHq", "getSizeHq$annotations", "M", "getWidth", "getWidth$annotations", "N", "getWidthHq", "getWidthHq$annotations", "O", "getUrl", "getUrl$annotations", "P", "z", "getUrlHq$annotations", "Q", "getUrlNormal", "getUrlNormal$annotations", "R", "Luq/b;", "v", "()Luq/b;", "getMimeType$annotations", "S", "x", "getThumbnailUrl$annotations", "T", "LAu/c;", "i", "()LAu/c;", "getContentType$annotations", "U", "h", "getComment$annotations", "V", "u", "getLargeFileId$annotations", "Companion", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CloudFileInfo implements Parcelable {

    /* JADX INFO: renamed from: C, reason: from kotlin metadata and from toString */
    public final long duration;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata and from toString */
    public final long durationHq;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata and from toString */
    public final String extension;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata and from toString */
    public final String extensionHq;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata and from toString */
    public final int height;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata and from toString */
    public final int heightHq;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata and from toString */
    public final String kageToken;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata and from toString */
    public final String kageTokenHq;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata and from toString */
    public final long size;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata and from toString */
    public final long sizeHq;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata and from toString */
    public final int width;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata and from toString */
    public final int widthHq;

    /* JADX INFO: renamed from: O, reason: from kotlin metadata and from toString */
    public final String url;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata and from toString */
    public final String urlHq;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata and from toString */
    public final String urlNormal;

    /* JADX INFO: renamed from: R, reason: from kotlin metadata and from toString */
    public final EnumC3281b mimeType;

    /* JADX INFO: renamed from: S, reason: from kotlin metadata and from toString */
    public final String thumbnailUrl;

    /* JADX INFO: renamed from: T, reason: from kotlin metadata and from toString */
    public final c contentType;

    /* JADX INFO: renamed from: U, reason: from kotlin metadata and from toString */
    public final String comment;

    /* JADX INFO: renamed from: V, reason: from kotlin metadata and from toString */
    public final String largeFileId;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Parcelable.Creator<CloudFileInfo> CREATOR = new b();

    @JvmField
    public static final KSerializer<Object>[] W = {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, new My0.b<>(Reflection.c(EnumC3281b.class), Ny0.a.u(J.c("com.kakao.talk.core.media.KMimeType", EnumC3281b.values())), new KSerializer[0]), null, J.c("com.kakao.talk.drawer.model.ContentType", c.values()), null, null};

    /* JADX INFO: compiled from: CloudObject.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/drawer/drive/model/CloudFileInfo$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/drawer/drive/model/CloudFileInfo;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<CloudFileInfo> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: CloudObject.kt */
    @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakao/talk/drawer/drive/model/CloudFileInfo.$serializer", "LQy0/N;", "Lcom/kakao/talk/drawer/drive/model/CloudFileInfo;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/drawer/drive/model/CloudFileInfo;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/drawer/drive/model/CloudFileInfo;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Deprecated
    public /* synthetic */ class a implements N<CloudFileInfo> {
        public static final a a;
        public static final int b;
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            a = aVar;
            b = 8;
            J0 j0 = new J0("com.kakao.talk.drawer.drive.model.CloudFileInfo", aVar, 20);
            j0.p("duration", true);
            j0.p("durationHq", true);
            j0.p("extension", false);
            j0.p("extensionHq", true);
            j0.p("height", true);
            j0.p("heightHq", true);
            j0.p("kageToken", false);
            j0.p("kageTokenHq", true);
            j0.p("size", true);
            j0.p("sizeHq", true);
            j0.p("width", true);
            j0.p("widthHq", true);
            j0.p("url", true);
            j0.p("urlHq", true);
            j0.p("urlNormal", true);
            j0.p("mimeType", true);
            j0.p("thumbnailUrl", true);
            j0.p("contentType", false);
            j0.p("comment", true);
            j0.p("largeFileId", true);
            descriptor = j0;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final CloudFileInfo deserialize(Decoder decoder) throws UnknownFieldException {
            int i;
            String str;
            String str2;
            String str3;
            String str4;
            String str5;
            int i2;
            String str6;
            c cVar;
            String str7;
            EnumC3281b enumC3281b;
            String str8;
            long j;
            String str9;
            String str10;
            int i3;
            int i4;
            long j2;
            long j3;
            long j4;
            int i5;
            int i6;
            int i7;
            int i8;
            int i9;
            char c;
            Intrinsics.j(decoder, "decoder");
            SerialDescriptor serialDescriptor = descriptor;
            Py0.c cVarB = decoder.b(serialDescriptor);
            My0.c[] cVarArr = CloudFileInfo.W;
            if (cVarB.i()) {
                long jD = cVarB.d(serialDescriptor, 0);
                long jD2 = cVarB.d(serialDescriptor, 1);
                String strH = cVarB.h(serialDescriptor, 2);
                Y0 y0 = Y0.a;
                String str11 = (String) cVarB.y(serialDescriptor, 3, y0, (Object) null);
                int iE = cVarB.e(serialDescriptor, 4);
                int iE2 = cVarB.e(serialDescriptor, 5);
                String strH2 = cVarB.h(serialDescriptor, 6);
                String str12 = (String) cVarB.y(serialDescriptor, 7, y0, (Object) null);
                long jD3 = cVarB.d(serialDescriptor, 8);
                long jD4 = cVarB.d(serialDescriptor, 9);
                int iE3 = cVarB.e(serialDescriptor, 10);
                int iE4 = cVarB.e(serialDescriptor, 11);
                String str13 = (String) cVarB.y(serialDescriptor, 12, y0, (Object) null);
                String str14 = (String) cVarB.y(serialDescriptor, 13, y0, (Object) null);
                String str15 = (String) cVarB.y(serialDescriptor, 14, y0, (Object) null);
                EnumC3281b enumC3281b2 = (EnumC3281b) cVarB.y(serialDescriptor, 15, cVarArr[15], (Object) null);
                String str16 = (String) cVarB.y(serialDescriptor, 16, y0, (Object) null);
                c cVar2 = (c) cVarB.s(serialDescriptor, 17, cVarArr[17], (Object) null);
                String str17 = (String) cVarB.y(serialDescriptor, 18, y0, (Object) null);
                cVar = cVar2;
                str6 = (String) cVarB.y(serialDescriptor, 19, y0, (Object) null);
                str2 = str17;
                i5 = iE;
                i = iE3;
                i2 = 1048575;
                j = jD2;
                i3 = iE4;
                str3 = str13;
                str4 = str12;
                str10 = strH2;
                i4 = iE2;
                str5 = str11;
                str7 = str16;
                str9 = strH;
                str8 = str14;
                enumC3281b = enumC3281b2;
                str = str15;
                j2 = jD;
                j3 = jD3;
                j4 = jD4;
            } else {
                long jD5 = 0;
                long jD6 = 0;
                long jD7 = 0;
                long jD8 = 0;
                boolean z = true;
                int iE5 = 0;
                int iE6 = 0;
                int iE7 = 0;
                int iE8 = 0;
                String str18 = null;
                String str19 = null;
                String str20 = null;
                String str21 = null;
                String str22 = null;
                c cVar3 = null;
                String str23 = null;
                EnumC3281b enumC3281b3 = null;
                String str24 = null;
                String strH3 = null;
                String strH4 = null;
                int i10 = 0;
                String str25 = null;
                while (z) {
                    int iU = cVarB.u(serialDescriptor);
                    switch (iU) {
                        case -1:
                            i9 = iE5;
                            c = '\n';
                            z = false;
                            iE5 = i9;
                            break;
                        case 0:
                            i9 = iE5;
                            c = '\n';
                            jD6 = cVarB.d(serialDescriptor, 0);
                            i10 |= 1;
                            iE5 = i9;
                            break;
                        case 1:
                            i9 = iE5;
                            c = '\n';
                            jD5 = cVarB.d(serialDescriptor, 1);
                            i10 |= 2;
                            iE5 = i9;
                            break;
                        case 2:
                            i9 = iE5;
                            c = '\n';
                            strH3 = cVarB.h(serialDescriptor, 2);
                            i10 |= 4;
                            iE5 = i9;
                            break;
                        case 3:
                            i9 = iE5;
                            c = '\n';
                            str25 = (String) cVarB.y(serialDescriptor, 3, Y0.a, str25);
                            i10 |= 8;
                            iE5 = i9;
                            break;
                        case 4:
                            i10 |= 16;
                            iE5 = cVarB.e(serialDescriptor, 4);
                            break;
                        case 5:
                            i9 = iE5;
                            c = '\n';
                            iE8 = cVarB.e(serialDescriptor, 5);
                            i10 |= 32;
                            iE5 = i9;
                            break;
                        case 6:
                            i9 = iE5;
                            c = '\n';
                            strH4 = cVarB.h(serialDescriptor, 6);
                            i10 |= 64;
                            iE5 = i9;
                            break;
                        case 7:
                            i9 = iE5;
                            c = '\n';
                            str21 = (String) cVarB.y(serialDescriptor, 7, Y0.a, str21);
                            i10 |= EnumC2825b.GCM_TAG_BITS_LENGTH;
                            iE5 = i9;
                            break;
                        case 8:
                            i9 = iE5;
                            c = '\n';
                            jD7 = cVarB.d(serialDescriptor, 8);
                            i10 |= 256;
                            iE5 = i9;
                            break;
                        case 9:
                            i9 = iE5;
                            c = '\n';
                            jD8 = cVarB.d(serialDescriptor, 9);
                            i10 |= 512;
                            iE5 = i9;
                            break;
                        case 10:
                            i9 = iE5;
                            i10 |= 1024;
                            iE6 = cVarB.e(serialDescriptor, 10);
                            iE5 = i9;
                            break;
                        case LocoGetConf.TrailerInfo.VIDEO_UP_MAX_SIZE_FIELD_NUMBER /* 11 */:
                            i6 = iE5;
                            iE7 = cVarB.e(serialDescriptor, 11);
                            i10 |= 2048;
                            iE5 = i6;
                            break;
                        case LocoGetConf.TrailerInfo.VIDEO_TRANSCODING_BITRATE_FIELD_NUMBER /* 12 */:
                            i6 = iE5;
                            str20 = (String) cVarB.y(serialDescriptor, 12, Y0.a, str20);
                            i10 |= 4096;
                            iE5 = i6;
                            break;
                        case LocoGetConf.TrailerInfo.VIDEO_TRANSCODING_RESOLUTION_FIELD_NUMBER /* 13 */:
                            i6 = iE5;
                            str24 = (String) cVarB.y(serialDescriptor, 13, Y0.a, str24);
                            i10 |= 8192;
                            iE5 = i6;
                            break;
                        case LocoGetConf.TrailerInfo.CONTENT_EXPIRE_TIME_FIELD_NUMBER /* 14 */:
                            i6 = iE5;
                            str18 = (String) cVarB.y(serialDescriptor, 14, Y0.a, str18);
                            i10 |= Op.c.DELETED_ALL_CHAT_TYPE;
                            iE5 = i6;
                            break;
                        case 15:
                            i6 = iE5;
                            enumC3281b3 = (EnumC3281b) cVarB.y(serialDescriptor, 15, cVarArr[15], enumC3281b3);
                            i7 = Op.c.OPENLINK_ILLEGAL_BLIND;
                            i10 |= i7;
                            iE5 = i6;
                            break;
                        case 16:
                            i6 = iE5;
                            str23 = (String) cVarB.y(serialDescriptor, 16, Y0.a, str23);
                            i8 = 65536;
                            i10 |= i8;
                            iE5 = i6;
                            break;
                        case 17:
                            i6 = iE5;
                            cVar3 = (c) cVarB.s(serialDescriptor, 17, cVarArr[17], cVar3);
                            i8 = 131072;
                            i10 |= i8;
                            iE5 = i6;
                            break;
                        case 18:
                            i6 = iE5;
                            str19 = (String) cVarB.y(serialDescriptor, 18, Y0.a, str19);
                            i7 = 262144;
                            i10 |= i7;
                            iE5 = i6;
                            break;
                        case 19:
                            i6 = iE5;
                            str22 = (String) cVarB.y(serialDescriptor, 19, Y0.a, str22);
                            i7 = 524288;
                            i10 |= i7;
                            iE5 = i6;
                            break;
                        default:
                            throw new UnknownFieldException(iU);
                    }
                }
                i = iE6;
                str = str18;
                str2 = str19;
                str3 = str20;
                str4 = str21;
                str5 = str25;
                i2 = i10;
                str6 = str22;
                cVar = cVar3;
                str7 = str23;
                enumC3281b = enumC3281b3;
                str8 = str24;
                j = jD5;
                str9 = strH3;
                str10 = strH4;
                i3 = iE7;
                i4 = iE8;
                j2 = jD6;
                j3 = jD7;
                j4 = jD8;
                i5 = iE5;
            }
            cVarB.c(serialDescriptor);
            return new CloudFileInfo(i2, j2, j, str9, str5, i5, i4, str10, str4, j3, j4, i, i3, str3, str8, str, enumC3281b, str7, cVar, str2, str6, (T0) null);
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final void serialize(Encoder encoder, CloudFileInfo value) {
            Intrinsics.j(encoder, "encoder");
            Intrinsics.j(value, "value");
            SerialDescriptor serialDescriptor = descriptor;
            d dVarB = encoder.b(serialDescriptor);
            CloudFileInfo.D(value, dVarB, serialDescriptor);
            dVarB.c(serialDescriptor);
        }

        public final KSerializer<?>[] childSerializers() {
            KSerializer<?>[] kSerializerArr = CloudFileInfo.W;
            KSerializer<?> kSerializer = Y0.a;
            KSerializer<?> kSerializerU = Ny0.a.u(kSerializer);
            KSerializer<?> kSerializerU2 = Ny0.a.u(kSerializer);
            KSerializer<?> kSerializerU3 = Ny0.a.u(kSerializer);
            KSerializer<?> kSerializerU4 = Ny0.a.u(kSerializer);
            KSerializer<?> kSerializerU5 = Ny0.a.u(kSerializer);
            KSerializer<?> kSerializerU6 = Ny0.a.u(kSerializerArr[15]);
            KSerializer<?> kSerializerU7 = Ny0.a.u(kSerializer);
            KSerializer<?> kSerializer2 = kSerializerArr[17];
            KSerializer<?> kSerializerU8 = Ny0.a.u(kSerializer);
            KSerializer<?> kSerializerU9 = Ny0.a.u(kSerializer);
            i0 i0Var = i0.a;
            X x = X.a;
            return new KSerializer[]{i0Var, i0Var, kSerializer, kSerializerU, x, x, kSerializer, kSerializerU2, i0Var, i0Var, x, x, kSerializerU3, kSerializerU4, kSerializerU5, kSerializerU6, kSerializerU7, kSerializer2, kSerializerU8, kSerializerU9};
        }

        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }
    }

    /* JADX INFO: compiled from: CloudObject.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class b implements Parcelable.Creator<CloudFileInfo> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CloudFileInfo createFromParcel(Parcel parcel) {
            Intrinsics.j(parcel, "parcel");
            return new CloudFileInfo(parcel.readLong(), parcel.readLong(), parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readLong(), parcel.readLong(), parcel.readInt(), parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : EnumC3281b.valueOf(parcel.readString()), parcel.readString(), c.valueOf(parcel.readString()), parcel.readString(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final CloudFileInfo[] newArray(int i) {
            return new CloudFileInfo[i];
        }
    }

    public /* synthetic */ CloudFileInfo(int i, long j, long j2, String str, String str2, int i2, int i3, String str3, String str4, long j3, long j4, int i4, int i5, String str5, String str6, String str7, EnumC3281b enumC3281b, String str8, c cVar, String str9, String str10, T0 t0) {
        if (131140 != (i & 131140)) {
            E0.b(i, 131140, a.a.getDescriptor());
        }
        if ((i & 1) == 0) {
            this.duration = 0L;
        } else {
            this.duration = j;
        }
        if ((i & 2) == 0) {
            this.durationHq = 0L;
        } else {
            this.durationHq = j2;
        }
        this.extension = str;
        if ((i & 8) == 0) {
            this.extensionHq = null;
        } else {
            this.extensionHq = str2;
        }
        if ((i & 16) == 0) {
            this.height = 0;
        } else {
            this.height = i2;
        }
        if ((i & 32) == 0) {
            this.heightHq = 0;
        } else {
            this.heightHq = i3;
        }
        this.kageToken = str3;
        if ((i & EnumC2825b.GCM_TAG_BITS_LENGTH) == 0) {
            this.kageTokenHq = null;
        } else {
            this.kageTokenHq = str4;
        }
        if ((i & 256) == 0) {
            this.size = 0L;
        } else {
            this.size = j3;
        }
        if ((i & 512) == 0) {
            this.sizeHq = 0L;
        } else {
            this.sizeHq = j4;
        }
        if ((i & 1024) == 0) {
            this.width = 0;
        } else {
            this.width = i4;
        }
        if ((i & 2048) == 0) {
            this.widthHq = 0;
        } else {
            this.widthHq = i5;
        }
        if ((i & 4096) == 0) {
            this.url = null;
        } else {
            this.url = str5;
        }
        if ((i & 8192) == 0) {
            this.urlHq = null;
        } else {
            this.urlHq = str6;
        }
        if ((i & Op.c.DELETED_ALL_CHAT_TYPE) == 0) {
            this.urlNormal = null;
        } else {
            this.urlNormal = str7;
        }
        this.mimeType = (32768 & i) == 0 ? EnumC3281b.UNDEFINED : enumC3281b;
        if ((65536 & i) == 0) {
            this.thumbnailUrl = null;
        } else {
            this.thumbnailUrl = str8;
        }
        this.contentType = cVar;
        if ((262144 & i) == 0) {
            this.comment = null;
        } else {
            this.comment = str9;
        }
        if ((i & 524288) == 0) {
            this.largeFileId = null;
        } else {
            this.largeFileId = str10;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void D(CloudFileInfo self, d output, SerialDescriptor serialDesc) {
        p[] pVarArr = W;
        if (output.o(serialDesc, 0) || self.duration != 0) {
            output.s(serialDesc, 0, self.duration);
        }
        if (output.o(serialDesc, 1) || self.durationHq != 0) {
            output.s(serialDesc, 1, self.durationHq);
        }
        output.n(serialDesc, 2, self.extension);
        if (output.o(serialDesc, 3) || self.extensionHq != null) {
            output.z(serialDesc, 3, Y0.a, self.extensionHq);
        }
        if (output.o(serialDesc, 4) || self.height != 0) {
            output.l(serialDesc, 4, self.height);
        }
        if (output.o(serialDesc, 5) || self.heightHq != 0) {
            output.l(serialDesc, 5, self.heightHq);
        }
        output.n(serialDesc, 6, self.kageToken);
        if (output.o(serialDesc, 7) || self.kageTokenHq != null) {
            output.z(serialDesc, 7, Y0.a, self.kageTokenHq);
        }
        if (output.o(serialDesc, 8) || self.size != 0) {
            output.s(serialDesc, 8, self.size);
        }
        if (output.o(serialDesc, 9) || self.sizeHq != 0) {
            output.s(serialDesc, 9, self.sizeHq);
        }
        if (output.o(serialDesc, 10) || self.width != 0) {
            output.l(serialDesc, 10, self.width);
        }
        if (output.o(serialDesc, 11) || self.widthHq != 0) {
            output.l(serialDesc, 11, self.widthHq);
        }
        if (output.o(serialDesc, 12) || self.url != null) {
            output.z(serialDesc, 12, Y0.a, self.url);
        }
        if (output.o(serialDesc, 13) || self.urlHq != null) {
            output.z(serialDesc, 13, Y0.a, self.urlHq);
        }
        if (output.o(serialDesc, 14) || self.urlNormal != null) {
            output.z(serialDesc, 14, Y0.a, self.urlNormal);
        }
        if (output.o(serialDesc, 15) || self.mimeType != EnumC3281b.UNDEFINED) {
            output.z(serialDesc, 15, pVarArr[15], self.mimeType);
        }
        if (output.o(serialDesc, 16) || self.thumbnailUrl != null) {
            output.z(serialDesc, 16, Y0.a, self.thumbnailUrl);
        }
        output.B(serialDesc, 17, pVarArr[17], self.contentType);
        if (output.o(serialDesc, 18) || self.comment != null) {
            output.z(serialDesc, 18, Y0.a, self.comment);
        }
        if (!output.o(serialDesc, 19) && self.largeFileId == null) {
            return;
        }
        output.z(serialDesc, 19, Y0.a, self.largeFileId);
    }

    public static /* synthetic */ CloudFileInfo c(CloudFileInfo cloudFileInfo, long j, long j2, String str, String str2, int i, int i2, String str3, String str4, long j3, long j4, int i3, int i4, String str5, String str6, String str7, EnumC3281b enumC3281b, String str8, c cVar, String str9, String str10, int i5, Object obj) {
        String str11;
        String str12;
        long j5 = (i5 & 1) != 0 ? cloudFileInfo.duration : j;
        long j6 = (i5 & 2) != 0 ? cloudFileInfo.durationHq : j2;
        String str13 = (i5 & 4) != 0 ? cloudFileInfo.extension : str;
        String str14 = (i5 & 8) != 0 ? cloudFileInfo.extensionHq : str2;
        int i6 = (i5 & 16) != 0 ? cloudFileInfo.height : i;
        int i7 = (i5 & 32) != 0 ? cloudFileInfo.heightHq : i2;
        String str15 = (i5 & 64) != 0 ? cloudFileInfo.kageToken : str3;
        String str16 = (i5 & EnumC2825b.GCM_TAG_BITS_LENGTH) != 0 ? cloudFileInfo.kageTokenHq : str4;
        long j7 = (i5 & 256) != 0 ? cloudFileInfo.size : j3;
        long j8 = (i5 & 512) != 0 ? cloudFileInfo.sizeHq : j4;
        long j9 = j5;
        int i8 = (i5 & 1024) != 0 ? cloudFileInfo.width : i3;
        int i9 = (i5 & 2048) != 0 ? cloudFileInfo.widthHq : i4;
        int i10 = i8;
        String str17 = (i5 & 4096) != 0 ? cloudFileInfo.url : str5;
        String str18 = (i5 & 8192) != 0 ? cloudFileInfo.urlHq : str6;
        String str19 = (i5 & Op.c.DELETED_ALL_CHAT_TYPE) != 0 ? cloudFileInfo.urlNormal : str7;
        EnumC3281b enumC3281b2 = (i5 & Op.c.OPENLINK_ILLEGAL_BLIND) != 0 ? cloudFileInfo.mimeType : enumC3281b;
        String str20 = (i5 & 65536) != 0 ? cloudFileInfo.thumbnailUrl : str8;
        c cVar2 = (i5 & 131072) != 0 ? cloudFileInfo.contentType : cVar;
        String str21 = (i5 & 262144) != 0 ? cloudFileInfo.comment : str9;
        if ((i5 & 524288) != 0) {
            str12 = str21;
            str11 = cloudFileInfo.largeFileId;
        } else {
            str11 = str10;
            str12 = str21;
        }
        return cloudFileInfo.b(j9, j6, str13, str14, i6, i7, str15, str16, j7, j8, i10, i9, str17, str18, str19, enumC3281b2, str20, cVar2, str12, str11);
    }

    public final String A() {
        String str = this.urlHq;
        if (str != null && str.length() != 0) {
            return this.urlHq;
        }
        String str2 = this.url;
        return (str2 == null || str2.length() == 0) ? this.urlNormal : this.url;
    }

    public final CloudFileInfo b(long duration, long durationHq, String extension, String extensionHq, int height, int heightHq, String kageToken, String kageTokenHq, long size, long sizeHq, int width, int widthHq, String url, String urlHq, String urlNormal, EnumC3281b mimeType, String thumbnailUrl, c contentType, String comment, String largeFileId) {
        Intrinsics.j(extension, "extension");
        Intrinsics.j(kageToken, "kageToken");
        Intrinsics.j(contentType, "contentType");
        return new CloudFileInfo(duration, durationHq, extension, extensionHq, height, heightHq, kageToken, kageTokenHq, size, sizeHq, width, widthHq, url, urlHq, urlNormal, mimeType, thumbnailUrl, contentType, comment, largeFileId);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CloudFileInfo)) {
            return false;
        }
        CloudFileInfo cloudFileInfo = (CloudFileInfo) other;
        return this.duration == cloudFileInfo.duration && this.durationHq == cloudFileInfo.durationHq && Intrinsics.e(this.extension, cloudFileInfo.extension) && Intrinsics.e(this.extensionHq, cloudFileInfo.extensionHq) && this.height == cloudFileInfo.height && this.heightHq == cloudFileInfo.heightHq && Intrinsics.e(this.kageToken, cloudFileInfo.kageToken) && Intrinsics.e(this.kageTokenHq, cloudFileInfo.kageTokenHq) && this.size == cloudFileInfo.size && this.sizeHq == cloudFileInfo.sizeHq && this.width == cloudFileInfo.width && this.widthHq == cloudFileInfo.widthHq && Intrinsics.e(this.url, cloudFileInfo.url) && Intrinsics.e(this.urlHq, cloudFileInfo.urlHq) && Intrinsics.e(this.urlNormal, cloudFileInfo.urlNormal) && this.mimeType == cloudFileInfo.mimeType && Intrinsics.e(this.thumbnailUrl, cloudFileInfo.thumbnailUrl) && this.contentType == cloudFileInfo.contentType && Intrinsics.e(this.comment, cloudFileInfo.comment) && Intrinsics.e(this.largeFileId, cloudFileInfo.largeFileId);
    }

    public final int getHeight() {
        return this.height;
    }

    public final String getUrl() {
        return this.url;
    }

    public final int getWidth() {
        return this.width;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getComment() {
        return this.comment;
    }

    public int hashCode() {
        int iHashCode = ((((Long.hashCode(this.duration) * 31) + Long.hashCode(this.durationHq)) * 31) + this.extension.hashCode()) * 31;
        String str = this.extensionHq;
        int iHashCode2 = (((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Integer.hashCode(this.height)) * 31) + Integer.hashCode(this.heightHq)) * 31) + this.kageToken.hashCode()) * 31;
        String str2 = this.kageTokenHq;
        int iHashCode3 = (((((((((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + Long.hashCode(this.size)) * 31) + Long.hashCode(this.sizeHq)) * 31) + Integer.hashCode(this.width)) * 31) + Integer.hashCode(this.widthHq)) * 31;
        String str3 = this.url;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.urlHq;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.urlNormal;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        EnumC3281b enumC3281b = this.mimeType;
        int iHashCode7 = (iHashCode6 + (enumC3281b == null ? 0 : enumC3281b.hashCode())) * 31;
        String str6 = this.thumbnailUrl;
        int iHashCode8 = (((iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31) + this.contentType.hashCode()) * 31;
        String str7 = this.comment;
        int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.largeFileId;
        return iHashCode9 + (str8 != null ? str8.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final c getContentType() {
        return this.contentType;
    }

    public final String j() {
        String str = this.url;
        if (str != null && str.length() != 0) {
            return this.url;
        }
        String str2 = this.urlHq;
        return (str2 == null || str2.length() == 0) ? this.urlNormal : this.urlHq;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final long getDuration() {
        return this.duration;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final String getExtension() {
        return this.extension;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final String getKageToken() {
        return this.kageToken;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final String getKageTokenHq() {
        return this.kageTokenHq;
    }

    public String toString() {
        return "CloudFileInfo(duration=" + this.duration + ", durationHq=" + this.durationHq + ", extension=" + this.extension + ", extensionHq=" + this.extensionHq + ", height=" + this.height + ", heightHq=" + this.heightHq + ", kageToken=" + this.kageToken + ", kageTokenHq=" + this.kageTokenHq + ", size=" + this.size + ", sizeHq=" + this.sizeHq + ", width=" + this.width + ", widthHq=" + this.widthHq + ", url=" + this.url + ", urlHq=" + this.urlHq + ", urlNormal=" + this.urlNormal + ", mimeType=" + this.mimeType + ", thumbnailUrl=" + this.thumbnailUrl + ", contentType=" + this.contentType + ", comment=" + this.comment + ", largeFileId=" + this.largeFileId + ")";
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final String getLargeFileId() {
        return this.largeFileId;
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    public final EnumC3281b getMimeType() {
        return this.mimeType;
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public final long getSize() {
        return this.size;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.j(dest, "dest");
        dest.writeLong(this.duration);
        dest.writeLong(this.durationHq);
        dest.writeString(this.extension);
        dest.writeString(this.extensionHq);
        dest.writeInt(this.height);
        dest.writeInt(this.heightHq);
        dest.writeString(this.kageToken);
        dest.writeString(this.kageTokenHq);
        dest.writeLong(this.size);
        dest.writeLong(this.sizeHq);
        dest.writeInt(this.width);
        dest.writeInt(this.widthHq);
        dest.writeString(this.url);
        dest.writeString(this.urlHq);
        dest.writeString(this.urlNormal);
        EnumC3281b enumC3281b = this.mimeType;
        if (enumC3281b == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(enumC3281b.name());
        }
        dest.writeString(this.thumbnailUrl);
        dest.writeString(this.contentType.name());
        dest.writeString(this.comment);
        dest.writeString(this.largeFileId);
    }

    /* JADX INFO: renamed from: x, reason: from getter */
    public final String getThumbnailUrl() {
        return this.thumbnailUrl;
    }

    /* JADX INFO: renamed from: z, reason: from getter */
    public final String getUrlHq() {
        return this.urlHq;
    }

    public CloudFileInfo(long j, long j2, String str, String str2, int i, int i2, String str3, String str4, long j3, long j4, int i3, int i4, String str5, String str6, String str7, EnumC3281b enumC3281b, String str8, c cVar, String str9, String str10) {
        Intrinsics.j(str, "extension");
        Intrinsics.j(str3, "kageToken");
        Intrinsics.j(cVar, "contentType");
        this.duration = j;
        this.durationHq = j2;
        this.extension = str;
        this.extensionHq = str2;
        this.height = i;
        this.heightHq = i2;
        this.kageToken = str3;
        this.kageTokenHq = str4;
        this.size = j3;
        this.sizeHq = j4;
        this.width = i3;
        this.widthHq = i4;
        this.url = str5;
        this.urlHq = str6;
        this.urlNormal = str7;
        this.mimeType = enumC3281b;
        this.thumbnailUrl = str8;
        this.contentType = cVar;
        this.comment = str9;
        this.largeFileId = str10;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.getPhiList()" because "resultVar" is null
        	at jadx.core.dex.visitors.InitCodeVariables.collectConnectedVars(InitCodeVariables.java:119)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:82)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:48)
        	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:29)
        */
    public /* synthetic */ CloudFileInfo(long r30, long r32, java.lang.String r34, java.lang.String r35, int r36, int r37, java.lang.String r38, java.lang.String r39, long r40, long r42, int r44, int r45, java.lang.String r46, java.lang.String r47, java.lang.String r48, ry0.EnumC3281b r49, java.lang.String r50, Au.c r51, java.lang.String r52, java.lang.String r53, int r54, kotlin.jvm.internal.DefaultConstructorMarker r55) {
        /*
            r29 = this;
            r0 = r54
            r1 = r0 & 1
            r2 = 0
            if (r1 == 0) goto La
            r5 = r2
            goto Lc
        La:
            r5 = r30
        Lc:
            r1 = r0 & 2
            if (r1 == 0) goto L12
            r7 = r2
            goto L14
        L12:
            r7 = r32
        L14:
            r1 = r0 & 8
            r4 = 0
            if (r1 == 0) goto L1b
            r10 = r4
            goto L1d
        L1b:
            r10 = r35
        L1d:
            r1 = r0 & 16
            r9 = 0
            if (r1 == 0) goto L24
            r11 = r9
            goto L26
        L24:
            r11 = r36
        L26:
            r1 = r0 & 32
            if (r1 == 0) goto L2c
            r12 = r9
            goto L2e
        L2c:
            r12 = r37
        L2e:
            r1 = r0 & 128(0x80, float:1.8E-43)
            if (r1 == 0) goto L34
            r14 = r4
            goto L36
        L34:
            r14 = r39
        L36:
            r1 = r0 & 256(0x100, float:3.59E-43)
            if (r1 == 0) goto L3c
            r15 = r2
            goto L3e
        L3c:
            r15 = r40
        L3e:
            r1 = r0 & 512(0x200, float:7.17E-43)
            if (r1 == 0) goto L45
            r17 = r2
            goto L47
        L45:
            r17 = r42
        L47:
            r1 = r0 & 1024(0x400, float:1.435E-42)
            if (r1 == 0) goto L4e
            r19 = r9
            goto L50
        L4e:
            r19 = r44
        L50:
            r1 = r0 & 2048(0x800, float:2.87E-42)
            if (r1 == 0) goto L57
            r20 = r9
            goto L59
        L57:
            r20 = r45
        L59:
            r1 = r0 & 4096(0x1000, float:5.74E-42)
            if (r1 == 0) goto L60
            r21 = r4
            goto L62
        L60:
            r21 = r46
        L62:
            r1 = r0 & 8192(0x2000, float:1.148E-41)
            if (r1 == 0) goto L69
            r22 = r4
            goto L6b
        L69:
            r22 = r47
        L6b:
            r1 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r1 == 0) goto L72
            r23 = r4
            goto L74
        L72:
            r23 = r48
        L74:
            r1 = 32768(0x8000, float:4.5918E-41)
            r1 = r1 & r0
            if (r1 == 0) goto L7f
            uq.b r1 = ry0.EnumC3281b.UNDEFINED
            r24 = r1
            goto L81
        L7f:
            r24 = r49
        L81:
            r1 = 65536(0x10000, float:9.1835E-41)
            r1 = r1 & r0
            if (r1 == 0) goto L89
            r25 = r4
            goto L8b
        L89:
            r25 = r50
        L8b:
            r1 = 262144(0x40000, float:3.67342E-40)
            r1 = r1 & r0
            if (r1 == 0) goto L93
            r27 = r4
            goto L95
        L93:
            r27 = r52
        L95:
            r1 = 524288(0x80000, float:7.34684E-40)
            r0 = r0 & r1
            if (r0 == 0) goto La5
            r28 = r4
            r9 = r34
            r13 = r38
            r26 = r51
            r4 = r29
            goto Laf
        La5:
            r28 = r53
            r4 = r29
            r9 = r34
            r13 = r38
            r26 = r51
        Laf:
            r4.<init>(r5, r7, r9, r10, r11, r12, r13, r14, r15, r17, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.drawer.drive.model.CloudFileInfo.<init>(long, long, java.lang.String, java.lang.String, int, int, java.lang.String, java.lang.String, long, long, int, int, java.lang.String, java.lang.String, java.lang.String, uq.b, java.lang.String, Au.c, java.lang.String, java.lang.String, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
