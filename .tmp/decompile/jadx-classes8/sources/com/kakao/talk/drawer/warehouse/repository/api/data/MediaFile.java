package com.kakao.talk.drawer.warehouse.repository.api.data;

import L00.H;
import My0.o;
import My0.p;
import Pj.c0;
import Py0.c;
import Py0.d;
import Qy0.E0;
import Qy0.J;
import Qy0.J0;
import Qy0.N;
import Qy0.T0;
import Qy0.X;
import Qy0.Y0;
import Qy0.i;
import Qy0.i0;
import Xv.f;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.kakao.talk.chat.media.ChatMediaUri;
import com.kakao.talk.core.loco.model.proto.LocoGetConf;
import com.kakao.talk.drawer.warehouse.model.WarehouseKey;
import iq.EnumC2825b;
import java.util.List;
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

/* JADX INFO: compiled from: MediaFile.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\bQ\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0017\u0018\u0000 ª\u00012\u00020\u00012\u00020\u0002:\u0004«\u0001ª\u0001B÷\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u001f\u001a\u00020\u0005\u0012\u0006\u0010 \u001a\u00020\u0005¢\u0006\u0004\b!\u0010\"B\u0089\u0002\b\u0016\u0012\u0006\u0010#\u001a\u00020\u0012\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u0005\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0014\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0005\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0018\u001a\u00020\u0005\u0012\u0006\u0010\u0019\u001a\u00020\u0012\u0012\u0006\u0010\u001a\u001a\u00020\u0012\u0012\u0006\u0010\u001b\u001a\u00020\u0005\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u001f\u001a\u00020\u0005\u0012\u0006\u0010 \u001a\u00020\u0005\u0012\u0006\u0010$\u001a\u00020\u001c\u0012\u0006\u0010%\u001a\u00020\u001c\u0012\b\u0010'\u001a\u0004\u0018\u00010&¢\u0006\u0004\b!\u0010(J'\u0010/\u001a\u00020.2\u0006\u0010)\u001a\u00020\u00002\u0006\u0010+\u001a\u00020*2\u0006\u0010-\u001a\u00020,H\u0007¢\u0006\u0004\b/\u00100J\r\u00102\u001a\u000201¢\u0006\u0004\b2\u00103J\u000f\u00105\u001a\u000204H\u0016¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u00020\u0005H\u0016¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u00020\u0003H\u0016¢\u0006\u0004\b9\u0010:J\u000f\u0010;\u001a\u00020\u000bH\u0016¢\u0006\u0004\b;\u0010<J\u000f\u0010=\u001a\u00020\u001cH\u0016¢\u0006\u0004\b=\u0010>J\u0011\u0010@\u001a\u0004\u0018\u00010?H\u0016¢\u0006\u0004\b@\u0010AJ\u000f\u0010C\u001a\u00020BH\u0016¢\u0006\u0004\bC\u0010DJ\u0011\u0010E\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\bE\u0010:J\u000f\u0010F\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\bF\u0010:J\u000f\u0010G\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\bG\u0010:J\u000f\u0010I\u001a\u00020HH\u0016¢\u0006\u0004\bI\u0010JJ\u001a\u0010M\u001a\u00020\u001c2\b\u0010L\u001a\u0004\u0018\u00010KH\u0096\u0002¢\u0006\u0004\bM\u0010NJ\u0017\u0010P\u001a\u00020\u001c2\u0006\u0010L\u001a\u00020OH\u0016¢\u0006\u0004\bP\u0010QJ\u000f\u0010R\u001a\u00020\u0012H\u0016¢\u0006\u0004\bR\u0010SJ\u001f\u0010W\u001a\u00020.2\u0006\u0010U\u001a\u00020T2\u0006\u0010V\u001a\u00020\u0012H\u0016¢\u0006\u0004\bW\u0010XJ\u000f\u0010Y\u001a\u00020\u0012H\u0016¢\u0006\u0004\bY\u0010SR \u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bZ\u0010[\u0012\u0004\b]\u0010^\u001a\u0004\b\\\u0010:R \u0010\u0006\u001a\u00020\u00058\u0016X\u0097\u0004¢\u0006\u0012\n\u0004\b_\u0010`\u0012\u0004\bb\u0010^\u001a\u0004\ba\u00108R \u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bc\u0010`\u0012\u0004\be\u0010^\u001a\u0004\bd\u00108R \u0010\b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bf\u0010`\u0012\u0004\bh\u0010^\u001a\u0004\bg\u00108R \u0010\t\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bi\u0010`\u0012\u0004\bk\u0010^\u001a\u0004\bj\u00108R \u0010\n\u001a\u00020\u00038\u0016X\u0097\u0004¢\u0006\u0012\n\u0004\bF\u0010[\u0012\u0004\bm\u0010^\u001a\u0004\bl\u0010:R \u0010\f\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bn\u0010o\u0012\u0004\bp\u0010^\u001a\u0004\b`\u0010<R \u0010\r\u001a\u00020\u00038\u0016X\u0097\u0004¢\u0006\u0012\n\u0004\b`\u0010[\u0012\u0004\br\u0010^\u001a\u0004\bq\u0010:R\"\u0010\u000e\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bs\u0010[\u0012\u0004\bu\u0010^\u001a\u0004\bt\u0010:R \u0010\u000f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bv\u0010[\u0012\u0004\bx\u0010^\u001a\u0004\bw\u0010:R\"\u0010\u0010\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\by\u0010[\u0012\u0004\b{\u0010^\u001a\u0004\bz\u0010:R \u0010\u0011\u001a\u00020\u00058\u0016X\u0097\u0004¢\u0006\u0012\n\u0004\b|\u0010`\u0012\u0004\b~\u0010^\u001a\u0004\b}\u00108R\"\u0010\u0013\u001a\u00020\u00128\u0016X\u0097\u0004¢\u0006\u0014\n\u0004\b\u007f\u0010n\u0012\u0005\b\u0081\u0001\u0010^\u001a\u0005\b\u0080\u0001\u0010SR#\u0010\u0014\u001a\u00020\u00128\u0016X\u0097\u0004¢\u0006\u0015\n\u0005\b\u0082\u0001\u0010n\u0012\u0005\b\u0084\u0001\u0010^\u001a\u0005\b\u0083\u0001\u0010SR\"\u0010\u0015\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0014\n\u0005\b\u0085\u0001\u0010`\u0012\u0005\b\u0086\u0001\u0010^\u001a\u0004\bs\u00108R%\u0010\u0016\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0015\n\u0005\b\u0087\u0001\u0010[\u0012\u0005\b\u0089\u0001\u0010^\u001a\u0005\b\u0088\u0001\u0010:R%\u0010\u0017\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0015\n\u0005\b\u008a\u0001\u0010[\u0012\u0005\b\u008c\u0001\u0010^\u001a\u0005\b\u008b\u0001\u0010:R\"\u0010\u0018\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0014\n\u0004\bC\u0010`\u0012\u0005\b\u008e\u0001\u0010^\u001a\u0005\b\u008d\u0001\u00108R#\u0010\u0019\u001a\u00020\u00128\u0006X\u0087\u0004¢\u0006\u0015\n\u0005\b\u008f\u0001\u0010n\u0012\u0005\b\u0091\u0001\u0010^\u001a\u0005\b\u0090\u0001\u0010SR#\u0010\u001a\u001a\u00020\u00128\u0006X\u0087\u0004¢\u0006\u0015\n\u0005\b\u0092\u0001\u0010n\u0012\u0005\b\u0093\u0001\u0010^\u001a\u0005\b\u0082\u0001\u0010SR\"\u0010\u001b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0014\n\u0005\b\u0088\u0001\u0010`\u0012\u0005\b\u0094\u0001\u0010^\u001a\u0004\bv\u00108R0\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0006@\u0006X\u0087\u000e¢\u0006\u001e\n\u0005\bd\u0010\u0095\u0001\u0012\u0005\b\u009a\u0001\u0010^\u001a\u0006\b\u0096\u0001\u0010\u0097\u0001\"\u0006\b\u0098\u0001\u0010\u0099\u0001R$\u0010\u001e\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0014\n\u0005\b\u009b\u0001\u0010[\u0012\u0005\b\u009c\u0001\u0010^\u001a\u0004\bi\u0010:R\"\u0010\u001f\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0014\n\u0004\b9\u0010`\u0012\u0005\b\u009e\u0001\u0010^\u001a\u0005\b\u009d\u0001\u00108R#\u0010 \u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0015\n\u0005\b\u009f\u0001\u0010`\u0012\u0005\b¡\u0001\u0010^\u001a\u0005\b \u0001\u00108R#\u0010$\u001a\u00020\u001c8\u0016X\u0096D¢\u0006\u0015\n\u0005\b¢\u0001\u00109\u0012\u0005\b£\u0001\u0010^\u001a\u0005\b\u0092\u0001\u0010>R#\u0010%\u001a\u00020\u001c8\u0016X\u0096D¢\u0006\u0015\n\u0005\b¤\u0001\u00109\u0012\u0005\b¥\u0001\u0010^\u001a\u0005\b\u008a\u0001\u0010>R\u0018\u0010©\u0001\u001a\u00030¦\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\b§\u0001\u0010¨\u0001¨\u0006¬\u0001"}, d2 = {"Lcom/kakao/talk/drawer/warehouse/repository/api/data/MediaFile;", "LXv/f;", "Landroid/os/Parcelable;", "", "id", "", "chatId", "logId", "authorId", "warehouseId", "kageToken", "Lkw/b;", "contentType", "url", "thumbnailUrl", "originalFileName", "strMimeType", "size", "", "width", "height", "duration", "kageTokenHq", "urlHq", "sizeHq", "widthHq", "heightHq", "durationHq", "", "bookmarked", "comment", "createdAt", "updatedAt", "<init>", "(Ljava/lang/String;JJJJLjava/lang/String;Lkw/b;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JIIJLjava/lang/String;Ljava/lang/String;JIIJLjava/lang/Boolean;Ljava/lang/String;JJ)V", "seen0", "hasThumbnail", "hasHighQuality", "LQy0/T0;", "serializationConstructorMarker", "(ILjava/lang/String;JJJJLjava/lang/String;Lkw/b;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JIIJLjava/lang/String;Ljava/lang/String;JIIJLjava/lang/Boolean;Ljava/lang/String;JJZZLQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "B0", "(Lcom/kakao/talk/drawer/warehouse/repository/api/data/MediaFile;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "Luq/b;", "A0", "()Luq/b;", "Lcom/kakao/talk/drawer/warehouse/model/WarehouseKey;", "j0", "()Lcom/kakao/talk/drawer/warehouse/model/WarehouseKey;", "m", "()J", "Z", "()Ljava/lang/String;", "b0", "()Lkw/b;", "l0", "()Z", "Lcom/kakao/talk/drawer/warehouse/repository/api/data/ContentIdentifier;", "A", "()Lcom/kakao/talk/drawer/warehouse/repository/api/data/ContentIdentifier;", "LPj/c0;", "T", "()LPj/c0;", "h", "H", "q0", "LOp/c;", "x", "()LOp/c;", "", "other", "equals", "(Ljava/lang/Object;)Z", "LXv/d;", "o0", "(LXv/d;)Z", "hashCode", "()I", "Landroid/os/Parcel;", "dest", "flags", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "C", "Ljava/lang/String;", "getId", "getId$annotations", "()V", "D", "J", "u", "getChatId$annotations", "E", "X", "getLogId$annotations", "F", "i", "getAuthorId$annotations", "G", "x0", "getWarehouseId$annotations", "q", "getKageToken$annotations", "I", "Lkw/b;", "getContentType$annotations", "getUrl", "getUrl$annotations", "K", "s0", "getThumbnailUrl$annotations", "L", "i0", "getOriginalFileName$annotations", "M", "p0", "getStrMimeType$annotations", "N", "getSize", "getSize$annotations", "O", "getWidth", "getWidth$annotations", "P", "getHeight", "getHeight$annotations", "Q", "getDuration$annotations", "R", "W", "getKageTokenHq$annotations", "S", "w0", "getUrlHq$annotations", "k0", "getSizeHq$annotations", "U", "z0", "getWidthHq$annotations", "V", "getHeightHq$annotations", "getDurationHq$annotations", "Ljava/lang/Boolean;", "v", "()Ljava/lang/Boolean;", "setBookmarked", "(Ljava/lang/Boolean;)V", "getBookmarked$annotations", "Y", "getComment$annotations", "e", "getCreatedAt$annotations", "V0", "v0", "getUpdatedAt$annotations", "i1", "getHasThumbnail$annotations", "x1", "getHasHighQuality$annotations", "Landroid/net/Uri;", "l", "()Landroid/net/Uri;", "thumbnailUri", "Companion", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class MediaFile implements f, Parcelable {

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public final String id;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public final long chatId;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public final long logId;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public final long authorId;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    public final long warehouseId;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    public final String kageToken;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    public final kw.b contentType;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    public final String url;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    public final String thumbnailUrl;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    public final String originalFileName;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    public final String strMimeType;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    public final long size;

    /* JADX INFO: renamed from: O, reason: from kotlin metadata */
    public final int width;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    public final int height;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    public final long duration;

    /* JADX INFO: renamed from: R, reason: from kotlin metadata */
    public final String kageTokenHq;

    /* JADX INFO: renamed from: S, reason: from kotlin metadata */
    public final String urlHq;

    /* JADX INFO: renamed from: T, reason: from kotlin metadata */
    public final long sizeHq;

    /* JADX INFO: renamed from: U, reason: from kotlin metadata */
    public final int widthHq;

    /* JADX INFO: renamed from: V, reason: from kotlin metadata */
    public final int heightHq;

    /* JADX INFO: renamed from: V0, reason: from kotlin metadata */
    public final long updatedAt;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    public final long durationHq;

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    public Boolean bookmarked;

    /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
    public final String comment;

    /* JADX INFO: renamed from: Z, reason: from kotlin metadata */
    public final long createdAt;

    /* JADX INFO: renamed from: i1, reason: from kotlin metadata */
    public final boolean hasThumbnail;

    /* JADX INFO: renamed from: x1, reason: from kotlin metadata */
    public final boolean hasHighQuality;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Parcelable.Creator<MediaFile> CREATOR = new b();

    @JvmField
    public static final KSerializer<Object>[] y1 = {null, null, null, null, null, null, J.c("com.kakao.talk.drawer.warehouse.repository.api.data.ContentType", kw.b.values()), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null};

    /* JADX INFO: compiled from: MediaFile.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/drawer/warehouse/repository/api/data/MediaFile$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/drawer/warehouse/repository/api/data/MediaFile;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<MediaFile> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: MediaFile.kt */
    @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakao/talk/drawer/warehouse/repository/api/data/MediaFile.$serializer", "LQy0/N;", "Lcom/kakao/talk/drawer/warehouse/repository/api/data/MediaFile;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/drawer/warehouse/repository/api/data/MediaFile;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/drawer/warehouse/repository/api/data/MediaFile;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Deprecated
    public /* synthetic */ class a implements N<MediaFile> {
        public static final a a;
        public static final int b;
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            a = aVar;
            b = 8;
            J0 j0 = new J0("com.kakao.talk.drawer.warehouse.repository.api.data.MediaFile", aVar, 27);
            j0.p("id", false);
            j0.p("chatId", false);
            j0.p("logId", false);
            j0.p("authorId", false);
            j0.p("warehouseId", false);
            j0.p("kageToken", false);
            j0.p("contentType", false);
            j0.p("url", false);
            j0.p("thumbnailUrl", true);
            j0.p("originalFileName", true);
            j0.p("mimeType", true);
            j0.p("size", false);
            j0.p("width", true);
            j0.p("height", true);
            j0.p("duration", true);
            j0.p("kageTokenHq", true);
            j0.p("urlHq", true);
            j0.p("sizeHq", true);
            j0.p("widthHq", true);
            j0.p("heightHq", true);
            j0.p("durationHq", true);
            j0.p("bookmarked", true);
            j0.p("comment", true);
            j0.p("createdAt", false);
            j0.p("updatedAt", false);
            j0.p("hasThumbnail", true);
            j0.p("hasHighQuality", true);
            descriptor = j0;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final MediaFile deserialize(Decoder decoder) throws UnknownFieldException {
            String str;
            String str2;
            String str3;
            String str4;
            String str5;
            int i;
            kw.b bVar;
            boolean zC;
            int i2;
            Boolean bool;
            long j;
            long j2;
            int i3;
            String str6;
            String str7;
            String str8;
            String str9;
            int i4;
            boolean zC2;
            int i5;
            long j3;
            long j4;
            long j5;
            long j6;
            long j7;
            long j8;
            long j9;
            long j10;
            int i6;
            char c;
            int i7;
            Intrinsics.j(decoder, "decoder");
            SerialDescriptor serialDescriptor = descriptor;
            c cVarB = decoder.b(serialDescriptor);
            My0.c[] cVarArr = MediaFile.y1;
            int i8 = 10;
            int i9 = 9;
            if (cVarB.i()) {
                String strH = cVarB.h(serialDescriptor, 0);
                long jD = cVarB.d(serialDescriptor, 1);
                long jD2 = cVarB.d(serialDescriptor, 2);
                long jD3 = cVarB.d(serialDescriptor, 3);
                long jD4 = cVarB.d(serialDescriptor, 4);
                String strH2 = cVarB.h(serialDescriptor, 5);
                kw.b bVar2 = (kw.b) cVarB.s(serialDescriptor, 6, cVarArr[6], (Object) null);
                String strH3 = cVarB.h(serialDescriptor, 7);
                Y0 y0 = Y0.a;
                String str10 = (String) cVarB.y(serialDescriptor, 8, y0, (Object) null);
                String strH4 = cVarB.h(serialDescriptor, 9);
                String str11 = (String) cVarB.y(serialDescriptor, 10, y0, (Object) null);
                long jD5 = cVarB.d(serialDescriptor, 11);
                int iE = cVarB.e(serialDescriptor, 12);
                int iE2 = cVarB.e(serialDescriptor, 13);
                long jD6 = cVarB.d(serialDescriptor, 14);
                String str12 = (String) cVarB.y(serialDescriptor, 15, y0, (Object) null);
                String str13 = (String) cVarB.y(serialDescriptor, 16, y0, (Object) null);
                long jD7 = cVarB.d(serialDescriptor, 17);
                int iE3 = cVarB.e(serialDescriptor, 18);
                int iE4 = cVarB.e(serialDescriptor, 19);
                long jD8 = cVarB.d(serialDescriptor, 20);
                Boolean bool2 = (Boolean) cVarB.y(serialDescriptor, 21, i.a, (Object) null);
                String str14 = (String) cVarB.y(serialDescriptor, 22, y0, (Object) null);
                long jD9 = cVarB.d(serialDescriptor, 23);
                long jD10 = cVarB.d(serialDescriptor, 24);
                i = iE4;
                str2 = str12;
                bool = bool2;
                str5 = str14;
                j = jD4;
                str = str10;
                str7 = strH2;
                str8 = strH3;
                zC = cVarB.C(serialDescriptor, 25);
                i3 = iE3;
                i4 = iE2;
                str4 = str11;
                str9 = strH4;
                zC2 = cVarB.C(serialDescriptor, 26);
                i5 = iE;
                j3 = jD7;
                j2 = jD;
                bVar = bVar2;
                j4 = jD6;
                j5 = jD2;
                j6 = jD3;
                j7 = jD5;
                i2 = 134217727;
                j8 = jD8;
                str6 = strH;
                str3 = str13;
                j9 = jD9;
                j10 = jD10;
            } else {
                long jD11 = 0;
                boolean z = true;
                String str15 = null;
                String str16 = null;
                String str17 = null;
                String str18 = null;
                String str19 = null;
                Boolean bool3 = null;
                String strH5 = null;
                String strH6 = null;
                String strH7 = null;
                String strH8 = null;
                boolean zC3 = false;
                int i10 = 0;
                int iE5 = 0;
                int iE6 = 0;
                boolean zC4 = false;
                int iE7 = 0;
                long jD12 = 0;
                long jD13 = 0;
                long jD14 = 0;
                long jD15 = 0;
                long jD16 = 0;
                long jD17 = 0;
                long jD18 = 0;
                long jD19 = 0;
                long jD20 = 0;
                kw.b bVar3 = null;
                int iE8 = 0;
                while (z) {
                    int iU = cVarB.u(serialDescriptor);
                    switch (iU) {
                        case -1:
                            z = false;
                            i9 = 9;
                            break;
                        case 0:
                            strH5 = cVarB.h(serialDescriptor, 0);
                            i10 |= 1;
                            i8 = 10;
                            i9 = 9;
                            break;
                        case 1:
                            jD12 = cVarB.d(serialDescriptor, 1);
                            i10 |= 2;
                            i8 = 10;
                            i9 = 9;
                            break;
                        case 2:
                            jD15 = cVarB.d(serialDescriptor, 2);
                            i10 |= 4;
                            i8 = 10;
                            i9 = 9;
                            break;
                        case 3:
                            jD16 = cVarB.d(serialDescriptor, 3);
                            i10 |= 8;
                            i8 = 10;
                            i9 = 9;
                            break;
                        case 4:
                            jD11 = cVarB.d(serialDescriptor, 4);
                            i10 |= 16;
                            i8 = 10;
                            i9 = 9;
                            break;
                        case 5:
                            strH6 = cVarB.h(serialDescriptor, 5);
                            i10 |= 32;
                            i8 = 10;
                            i9 = 9;
                            break;
                        case 6:
                            bVar3 = (kw.b) cVarB.s(serialDescriptor, 6, cVarArr[6], bVar3);
                            i10 |= 64;
                            i8 = 10;
                            i9 = 9;
                            break;
                        case 7:
                            c = '\b';
                            strH7 = cVarB.h(serialDescriptor, 7);
                            i10 |= EnumC2825b.GCM_TAG_BITS_LENGTH;
                            i8 = 10;
                            i9 = 9;
                            break;
                        case 8:
                            c = '\b';
                            str15 = (String) cVarB.y(serialDescriptor, 8, Y0.a, str15);
                            i10 |= 256;
                            i8 = 10;
                            i9 = 9;
                            break;
                        case 9:
                            int i11 = i9;
                            strH8 = cVarB.h(serialDescriptor, i11);
                            i10 |= 512;
                            i9 = i11;
                            break;
                        case 10:
                            str18 = (String) cVarB.y(serialDescriptor, i8, Y0.a, str18);
                            i10 |= 1024;
                            i9 = 9;
                            break;
                        case LocoGetConf.TrailerInfo.VIDEO_UP_MAX_SIZE_FIELD_NUMBER /* 11 */:
                            jD17 = cVarB.d(serialDescriptor, 11);
                            i10 |= 2048;
                            i9 = 9;
                            break;
                        case LocoGetConf.TrailerInfo.VIDEO_TRANSCODING_BITRATE_FIELD_NUMBER /* 12 */:
                            iE7 = cVarB.e(serialDescriptor, 12);
                            i10 |= 4096;
                            i9 = 9;
                            break;
                        case LocoGetConf.TrailerInfo.VIDEO_TRANSCODING_RESOLUTION_FIELD_NUMBER /* 13 */:
                            iE6 = cVarB.e(serialDescriptor, 13);
                            i10 |= 8192;
                            i9 = 9;
                            break;
                        case LocoGetConf.TrailerInfo.CONTENT_EXPIRE_TIME_FIELD_NUMBER /* 14 */:
                            jD14 = cVarB.d(serialDescriptor, 14);
                            i10 |= Op.c.DELETED_ALL_CHAT_TYPE;
                            i9 = 9;
                            break;
                        case 15:
                            str16 = (String) cVarB.y(serialDescriptor, 15, Y0.a, str16);
                            i7 = Op.c.OPENLINK_ILLEGAL_BLIND;
                            i10 |= i7;
                            i9 = 9;
                            break;
                        case 16:
                            str17 = (String) cVarB.y(serialDescriptor, 16, Y0.a, str17);
                            i7 = 65536;
                            i10 |= i7;
                            i9 = 9;
                            break;
                        case 17:
                            jD13 = cVarB.d(serialDescriptor, 17);
                            i10 |= 131072;
                            i9 = 9;
                            break;
                        case 18:
                            iE5 = cVarB.e(serialDescriptor, 18);
                            i10 |= 262144;
                            i9 = 9;
                            break;
                        case 19:
                            iE8 = cVarB.e(serialDescriptor, 19);
                            i10 |= 524288;
                            i9 = 9;
                            break;
                        case 20:
                            jD18 = cVarB.d(serialDescriptor, 20);
                            i7 = 1048576;
                            i10 |= i7;
                            i9 = 9;
                            break;
                        case 21:
                            bool3 = (Boolean) cVarB.y(serialDescriptor, 21, i.a, bool3);
                            i7 = 2097152;
                            i10 |= i7;
                            i9 = 9;
                            break;
                        case 22:
                            str19 = (String) cVarB.y(serialDescriptor, 22, Y0.a, str19);
                            i7 = 4194304;
                            i10 |= i7;
                            i9 = 9;
                            break;
                        case 23:
                            jD19 = cVarB.d(serialDescriptor, 23);
                            i6 = 8388608;
                            i10 |= i6;
                            break;
                        case 24:
                            jD20 = cVarB.d(serialDescriptor, 24);
                            i6 = 16777216;
                            i10 |= i6;
                            break;
                        case 25:
                            zC3 = cVarB.C(serialDescriptor, 25);
                            i6 = 33554432;
                            i10 |= i6;
                            break;
                        case 26:
                            zC4 = cVarB.C(serialDescriptor, 26);
                            i6 = 67108864;
                            i10 |= i6;
                            break;
                        default:
                            throw new UnknownFieldException(iU);
                    }
                }
                str = str15;
                str2 = str16;
                str3 = str17;
                str4 = str18;
                str5 = str19;
                i = iE8;
                bVar = bVar3;
                zC = zC3;
                i2 = i10;
                bool = bool3;
                j = jD11;
                j2 = jD12;
                i3 = iE5;
                str6 = strH5;
                str7 = strH6;
                str8 = strH7;
                str9 = strH8;
                i4 = iE6;
                zC2 = zC4;
                i5 = iE7;
                j3 = jD13;
                j4 = jD14;
                j5 = jD15;
                j6 = jD16;
                j7 = jD17;
                j8 = jD18;
                j9 = jD19;
                j10 = jD20;
            }
            cVarB.c(serialDescriptor);
            return new MediaFile(i2, str6, j2, j5, j6, j, str7, bVar, str8, str, str9, str4, j7, i5, i4, j4, str2, str3, j3, i3, i, j8, bool, str5, j9, j10, zC, zC2, null);
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final void serialize(Encoder encoder, MediaFile value) {
            Intrinsics.j(encoder, "encoder");
            Intrinsics.j(value, "value");
            SerialDescriptor serialDescriptor = descriptor;
            d dVarB = encoder.b(serialDescriptor);
            MediaFile.B0(value, dVarB, serialDescriptor);
            dVarB.c(serialDescriptor);
        }

        public final KSerializer<?>[] childSerializers() {
            KSerializer<?>[] kSerializerArr = MediaFile.y1;
            KSerializer<?> kSerializer = Y0.a;
            KSerializer<?> kSerializer2 = kSerializerArr[6];
            KSerializer<?> kSerializerU = Ny0.a.u(kSerializer);
            KSerializer<?> kSerializerU2 = Ny0.a.u(kSerializer);
            KSerializer<?> kSerializerU3 = Ny0.a.u(kSerializer);
            KSerializer<?> kSerializerU4 = Ny0.a.u(kSerializer);
            KSerializer<?> kSerializer3 = i.a;
            KSerializer<?> kSerializerU5 = Ny0.a.u(kSerializer3);
            KSerializer<?> kSerializerU6 = Ny0.a.u(kSerializer);
            i0 i0Var = i0.a;
            X x = X.a;
            return new KSerializer[]{kSerializer, i0Var, i0Var, i0Var, i0Var, kSerializer, kSerializer2, kSerializer, kSerializerU, kSerializer, kSerializerU2, i0Var, x, x, i0Var, kSerializerU3, kSerializerU4, i0Var, x, x, i0Var, kSerializerU5, kSerializerU6, i0Var, i0Var, kSerializer3, kSerializer3};
        }

        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }
    }

    /* JADX INFO: compiled from: MediaFile.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class b implements Parcelable.Creator<MediaFile> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final MediaFile createFromParcel(Parcel parcel) {
            Boolean boolValueOf;
            Intrinsics.j(parcel, "parcel");
            String string = parcel.readString();
            long j = parcel.readLong();
            long j2 = parcel.readLong();
            long j3 = parcel.readLong();
            long j4 = parcel.readLong();
            String string2 = parcel.readString();
            kw.b bVarValueOf = kw.b.valueOf(parcel.readString());
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            String string6 = parcel.readString();
            long j5 = parcel.readLong();
            int i = parcel.readInt();
            int i2 = parcel.readInt();
            long j6 = parcel.readLong();
            String string7 = parcel.readString();
            String string8 = parcel.readString();
            long j7 = parcel.readLong();
            int i3 = parcel.readInt();
            int i4 = parcel.readInt();
            long j8 = parcel.readLong();
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
            }
            return new MediaFile(string, j, j2, j3, j4, string2, bVarValueOf, string3, string4, string5, string6, j5, i, i2, j6, string7, string8, j7, i3, i4, j8, boolValueOf, parcel.readString(), parcel.readLong(), parcel.readLong());
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final MediaFile[] newArray(int i) {
            return new MediaFile[i];
        }
    }

    public /* synthetic */ MediaFile(int i, String str, long j, long j2, long j3, long j4, String str2, kw.b bVar, String str3, String str4, String str5, String str6, long j5, int i2, int i3, long j6, String str7, String str8, long j7, int i4, int i5, long j8, Boolean bool, String str9, long j9, long j10, boolean z, boolean z2, T0 t0) {
        if (25168127 != (i & 25168127)) {
            E0.b(i, 25168127, a.a.getDescriptor());
        }
        this.id = str;
        this.chatId = j;
        this.logId = j2;
        this.authorId = j3;
        this.warehouseId = j4;
        this.kageToken = str2;
        this.contentType = bVar;
        this.url = str3;
        if ((i & 256) == 0) {
            this.thumbnailUrl = null;
        } else {
            this.thumbnailUrl = str4;
        }
        this.originalFileName = (i & 512) == 0 ? "" : str5;
        if ((i & 1024) == 0) {
            this.strMimeType = null;
        } else {
            this.strMimeType = str6;
        }
        this.size = j5;
        if ((i & 4096) == 0) {
            this.width = 0;
        } else {
            this.width = i2;
        }
        if ((i & 8192) == 0) {
            this.height = 0;
        } else {
            this.height = i3;
        }
        if ((i & Op.c.DELETED_ALL_CHAT_TYPE) == 0) {
            this.duration = 0L;
        } else {
            this.duration = j6;
        }
        if ((32768 & i) == 0) {
            this.kageTokenHq = null;
        } else {
            this.kageTokenHq = str7;
        }
        if ((65536 & i) == 0) {
            this.urlHq = null;
        } else {
            this.urlHq = str8;
        }
        if ((131072 & i) == 0) {
            this.sizeHq = 0L;
        } else {
            this.sizeHq = j7;
        }
        if ((262144 & i) == 0) {
            this.widthHq = 0;
        } else {
            this.widthHq = i4;
        }
        if ((524288 & i) == 0) {
            this.heightHq = 0;
        } else {
            this.heightHq = i5;
        }
        this.durationHq = (1048576 & i) != 0 ? j8 : 0L;
        if ((2097152 & i) == 0) {
            this.bookmarked = null;
        } else {
            this.bookmarked = bool;
        }
        if ((4194304 & i) == 0) {
            this.comment = null;
        } else {
            this.comment = str9;
        }
        this.createdAt = j9;
        this.updatedAt = j10;
        if ((33554432 & i) == 0) {
            this.hasThumbnail = false;
        } else {
            this.hasThumbnail = z;
        }
        if ((i & 67108864) == 0) {
            this.hasHighQuality = false;
        } else {
            this.hasHighQuality = z2;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void B0(MediaFile self, d output, SerialDescriptor serialDesc) {
        p[] pVarArr = y1;
        output.n(serialDesc, 0, self.id);
        output.s(serialDesc, 1, self.getChatId());
        output.s(serialDesc, 2, self.logId);
        output.s(serialDesc, 3, self.authorId);
        output.s(serialDesc, 4, self.warehouseId);
        output.n(serialDesc, 5, self.getKageToken());
        output.B(serialDesc, 6, pVarArr[6], self.contentType);
        output.n(serialDesc, 7, self.getUrl());
        if (output.o(serialDesc, 8) || self.thumbnailUrl != null) {
            output.z(serialDesc, 8, Y0.a, self.thumbnailUrl);
        }
        if (output.o(serialDesc, 9) || !Intrinsics.e(self.originalFileName, "")) {
            output.n(serialDesc, 9, self.originalFileName);
        }
        if (output.o(serialDesc, 10) || self.strMimeType != null) {
            output.z(serialDesc, 10, Y0.a, self.strMimeType);
        }
        output.s(serialDesc, 11, self.getSize());
        if (output.o(serialDesc, 12) || self.getWidth() != 0) {
            output.l(serialDesc, 12, self.getWidth());
        }
        if (output.o(serialDesc, 13) || self.getHeight() != 0) {
            output.l(serialDesc, 13, self.getHeight());
        }
        if (output.o(serialDesc, 14) || self.duration != 0) {
            output.s(serialDesc, 14, self.duration);
        }
        if (output.o(serialDesc, 15) || self.kageTokenHq != null) {
            output.z(serialDesc, 15, Y0.a, self.kageTokenHq);
        }
        if (output.o(serialDesc, 16) || self.urlHq != null) {
            output.z(serialDesc, 16, Y0.a, self.urlHq);
        }
        if (output.o(serialDesc, 17) || self.sizeHq != 0) {
            output.s(serialDesc, 17, self.sizeHq);
        }
        if (output.o(serialDesc, 18) || self.widthHq != 0) {
            output.l(serialDesc, 18, self.widthHq);
        }
        if (output.o(serialDesc, 19) || self.heightHq != 0) {
            output.l(serialDesc, 19, self.heightHq);
        }
        if (output.o(serialDesc, 20) || self.durationHq != 0) {
            output.s(serialDesc, 20, self.durationHq);
        }
        if (output.o(serialDesc, 21) || self.bookmarked != null) {
            output.z(serialDesc, 21, i.a, self.bookmarked);
        }
        if (output.o(serialDesc, 22) || self.comment != null) {
            output.z(serialDesc, 22, Y0.a, self.comment);
        }
        output.s(serialDesc, 23, self.createdAt);
        output.s(serialDesc, 24, self.updatedAt);
        if (output.o(serialDesc, 25) || self.getHasThumbnail()) {
            output.m(serialDesc, 25, self.getHasThumbnail());
        }
        if (output.o(serialDesc, 26) || self.getHasHighQuality()) {
            output.m(serialDesc, 26, self.getHasHighQuality());
        }
    }

    @Override // Xv.d
    public ContentIdentifier A() {
        return new ContentIdentifier(this.logId, getKageToken(), (String) null, kw.c.a(this.contentType), false, (List) null, 52, (DefaultConstructorMarker) null);
    }

    public final EnumC3281b A0() {
        EnumC3281b enumC3281bB;
        String str = this.strMimeType;
        return (str == null || (enumC3281bB = EnumC3281b.INSTANCE.b(str)) == null) ? EnumC3281b.UNDEFINED : enumC3281bB;
    }

    /* JADX INFO: renamed from: G, reason: from getter */
    public final String getComment() {
        return this.comment;
    }

    public final String H() {
        return H.h(this, false, 2, (Object) null);
    }

    /* JADX INFO: renamed from: J, reason: from getter */
    public final kw.b getContentType() {
        return this.contentType;
    }

    /* JADX INFO: renamed from: K, reason: from getter */
    public final long getDuration() {
        return this.duration;
    }

    /* JADX INFO: renamed from: L, reason: from getter */
    public final long getDurationHq() {
        return this.durationHq;
    }

    /* JADX INFO: renamed from: P, reason: from getter */
    public final int getHeightHq() {
        return this.heightHq;
    }

    /* JADX INFO: renamed from: S, reason: from getter */
    public boolean getHasHighQuality() {
        return this.hasHighQuality;
    }

    public c0 T() {
        return c0.UNDEFINED;
    }

    /* JADX INFO: renamed from: V, reason: from getter */
    public boolean getHasThumbnail() {
        return this.hasThumbnail;
    }

    /* JADX INFO: renamed from: W, reason: from getter */
    public final String getKageTokenHq() {
        return this.kageTokenHq;
    }

    /* JADX INFO: renamed from: X, reason: from getter */
    public final long getLogId() {
        return this.logId;
    }

    @Override // Xv.d
    /* JADX INFO: renamed from: Z, reason: from getter */
    public String getId() {
        return this.id;
    }

    @Override // Xv.d
    public kw.b b0() {
        return this.contentType;
    }

    public int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final long getCreatedAt() {
        return this.createdAt;
    }

    public boolean equals(Object other) {
        return (other instanceof MediaFile) && Intrinsics.e(((MediaFile) other).j0(), j0());
    }

    public int getHeight() {
        return this.height;
    }

    public final String getId() {
        return this.id;
    }

    public long getSize() {
        return this.size;
    }

    public String getUrl() {
        return this.url;
    }

    public int getWidth() {
        return this.width;
    }

    public String h() {
        return "";
    }

    public int hashCode() {
        return j0().hashCode();
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final long getAuthorId() {
        return this.authorId;
    }

    /* JADX INFO: renamed from: i0, reason: from getter */
    public final String getOriginalFileName() {
        return this.originalFileName;
    }

    @Override // Xv.d
    public WarehouseKey j0() {
        return new WarehouseKey(this.id, this.warehouseId);
    }

    /* JADX INFO: renamed from: k0, reason: from getter */
    public final long getSizeHq() {
        return this.sizeHq;
    }

    public Uri l() {
        return ChatMediaUri.INSTANCE.f(this);
    }

    @Override // Xv.d
    /* JADX INFO: renamed from: l0 */
    public boolean getBookmarked() {
        Boolean bool = this.bookmarked;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    @Override // Xv.d
    /* JADX INFO: renamed from: m */
    public long getCreateAt() {
        return this.createdAt;
    }

    @Override // Xv.d
    public boolean o0(Xv.d other) {
        Intrinsics.j(other, "other");
        if (!(other instanceof MediaFile)) {
            return false;
        }
        MediaFile mediaFile = (MediaFile) other;
        return Intrinsics.e(mediaFile.j0(), j0()) && Intrinsics.e(mediaFile.getKageToken(), getKageToken()) && Intrinsics.e(mediaFile.getUrl(), getUrl()) && Intrinsics.e(mediaFile.thumbnailUrl, this.thumbnailUrl) && Intrinsics.e(mediaFile.getKageToken(), getKageToken()) && Intrinsics.e(mediaFile.bookmarked, this.bookmarked) && mediaFile.updatedAt == this.updatedAt;
    }

    /* JADX INFO: renamed from: p0, reason: from getter */
    public final String getStrMimeType() {
        return this.strMimeType;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public String getKageToken() {
        return this.kageToken;
    }

    public final String q0() {
        return H.e(this, true);
    }

    /* JADX INFO: renamed from: s0, reason: from getter */
    public final String getThumbnailUrl() {
        return this.thumbnailUrl;
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public long getChatId() {
        return this.chatId;
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    public final Boolean getBookmarked() {
        return this.bookmarked;
    }

    /* JADX INFO: renamed from: v0, reason: from getter */
    public final long getUpdatedAt() {
        return this.updatedAt;
    }

    /* JADX INFO: renamed from: w0, reason: from getter */
    public final String getUrlHq() {
        return this.urlHq;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [android.os.Parcel, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v18, types: [int] */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v21 */
    public void writeToParcel(Parcel dest, int flags) {
        ?? BooleanValue;
        Intrinsics.j((Object) dest, "dest");
        dest.writeString(this.id);
        dest.writeLong(this.chatId);
        dest.writeLong(this.logId);
        dest.writeLong(this.authorId);
        dest.writeLong(this.warehouseId);
        dest.writeString(this.kageToken);
        dest.writeString(this.contentType.name());
        dest.writeString(this.url);
        dest.writeString(this.thumbnailUrl);
        dest.writeString(this.originalFileName);
        dest.writeString(this.strMimeType);
        dest.writeLong(this.size);
        dest.writeInt(this.width);
        dest.writeInt(this.height);
        dest.writeLong(this.duration);
        dest.writeString(this.kageTokenHq);
        dest.writeString(this.urlHq);
        dest.writeLong(this.sizeHq);
        dest.writeInt(this.widthHq);
        dest.writeInt(this.heightHq);
        dest.writeLong(this.durationHq);
        Boolean bool = this.bookmarked;
        if (bool == null) {
            BooleanValue = 0;
        } else {
            dest.writeInt(1);
            BooleanValue = bool.booleanValue();
        }
        dest.writeInt(BooleanValue);
        dest.writeString(this.comment);
        dest.writeLong(this.createdAt);
        dest.writeLong(this.updatedAt);
    }

    public Op.c x() {
        return Op.c.UNDEFINED;
    }

    /* JADX INFO: renamed from: x0, reason: from getter */
    public final long getWarehouseId() {
        return this.warehouseId;
    }

    /* JADX INFO: renamed from: z0, reason: from getter */
    public final int getWidthHq() {
        return this.widthHq;
    }

    public MediaFile(String str, long j, long j2, long j3, long j4, String str2, kw.b bVar, String str3, String str4, String str5, String str6, long j5, int i, int i2, long j6, String str7, String str8, long j7, int i3, int i4, long j8, Boolean bool, String str9, long j9, long j10) {
        Intrinsics.j(str, "id");
        Intrinsics.j(str2, "kageToken");
        Intrinsics.j(bVar, "contentType");
        Intrinsics.j(str3, "url");
        Intrinsics.j(str5, "originalFileName");
        this.id = str;
        this.chatId = j;
        this.logId = j2;
        this.authorId = j3;
        this.warehouseId = j4;
        this.kageToken = str2;
        this.contentType = bVar;
        this.url = str3;
        this.thumbnailUrl = str4;
        this.originalFileName = str5;
        this.strMimeType = str6;
        this.size = j5;
        this.width = i;
        this.height = i2;
        this.duration = j6;
        this.kageTokenHq = str7;
        this.urlHq = str8;
        this.sizeHq = j7;
        this.widthHq = i3;
        this.heightHq = i4;
        this.durationHq = j8;
        this.bookmarked = bool;
        this.comment = str9;
        this.createdAt = j9;
        this.updatedAt = j10;
    }
}
