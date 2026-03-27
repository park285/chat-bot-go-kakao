package com.kakao.talk.drawer.model;

import Au.s;
import My0.d;
import My0.o;
import Pj.c0;
import Qy0.J;
import Qy0.T0;
import Wu.L0;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.kakao.talk.drawer.model.a;
import iq.EnumC2825b;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.KSerializer;
import ry0.EnumC3281b;

/* JADX INFO: compiled from: Media.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@d
@o
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b`\b\u0017\u0018\u0000 ¯\u00012\u00020\u00012\u00020\u00022\u00020\u0003:\u0003m¯\u0001B\u0093\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0004\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0016\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0016\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u0016\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u0016\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u0006\u0012\b\b\u0002\u0010 \u001a\u00020\u001f\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\"\u001a\u00020\u0006\u0012\b\b\u0002\u0010#\u001a\u00020\u0006¢\u0006\u0004\b$\u0010%B\u009b\u0002\b\u0016\u0012\u0006\u0010&\u001a\u00020\u0016\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\u0006\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\u0006\u0010\u0015\u001a\u00020\u0006\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0018\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0006\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u001b\u001a\u00020\u0006\u0012\u0006\u0010\u001c\u001a\u00020\u0016\u0012\u0006\u0010\u001d\u001a\u00020\u0016\u0012\u0006\u0010\u001e\u001a\u00020\u0006\u0012\u0006\u0010 \u001a\u00020\u001f\u0012\b\u0010!\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\"\u001a\u00020\u0006\u0012\u0006\u0010#\u001a\u00020\u0006\u0012\b\u0010(\u001a\u0004\u0018\u00010'\u0012\u0006\u0010)\u001a\u00020\u001f\u0012\u0006\u0010*\u001a\u00020\u001f\u0012\b\u0010,\u001a\u0004\u0018\u00010+¢\u0006\u0004\b$\u0010-J'\u00104\u001a\u0002032\u0006\u0010.\u001a\u00020\u00002\u0006\u00100\u001a\u00020/2\u0006\u00102\u001a\u000201H\u0007¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\u001fH\u0016¢\u0006\u0004\b6\u00107J\u0011\u00108\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b8\u00109J\u000f\u0010;\u001a\u00020:H\u0016¢\u0006\u0004\b;\u0010<J\u000f\u0010>\u001a\u00020=H\u0016¢\u0006\u0004\b>\u0010?J\u000f\u0010@\u001a\u00020\fH\u0016¢\u0006\u0004\b@\u0010AJ\u000f\u0010B\u001a\u00020\u0006H\u0016¢\u0006\u0004\bB\u0010CJ\u000f\u0010E\u001a\u00020DH\u0016¢\u0006\u0004\bE\u0010FJ\u001a\u0010I\u001a\u00020\u001f2\b\u0010H\u001a\u0004\u0018\u00010GH\u0096\u0002¢\u0006\u0004\bI\u0010JJ\u000f\u0010L\u001a\u00020KH\u0016¢\u0006\u0004\bL\u0010MJ\u000f\u0010N\u001a\u00020\u0016H\u0016¢\u0006\u0004\bN\u0010OJ\u001f\u0010S\u001a\u0002032\u0006\u0010Q\u001a\u00020P2\u0006\u0010R\u001a\u00020\u0016H\u0016¢\u0006\u0004\bS\u0010TJ\u000f\u0010U\u001a\u00020\u0016H\u0016¢\u0006\u0004\bU\u0010OR \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bV\u0010W\u0012\u0004\bY\u0010Z\u001a\u0004\bX\u00109R \u0010\u0007\u001a\u00020\u00068\u0016X\u0097\u0004¢\u0006\u0012\n\u0004\b[\u0010\\\u0012\u0004\b^\u0010Z\u001a\u0004\b]\u0010CR \u0010\b\u001a\u00020\u00068\u0016X\u0097\u0004¢\u0006\u0012\n\u0004\b_\u0010\\\u0012\u0004\ba\u0010Z\u001a\u0004\b`\u0010CR \u0010\t\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bb\u0010\\\u0012\u0004\bd\u0010Z\u001a\u0004\bc\u0010CR \u0010\n\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\be\u0010\\\u0012\u0004\bg\u0010Z\u001a\u0004\bf\u0010CR \u0010\u000b\u001a\u00020\u00048\u0016X\u0097\u0004¢\u0006\u0012\n\u0004\bh\u0010W\u0012\u0004\bj\u0010Z\u001a\u0004\bi\u00109R \u0010\r\u001a\u00020\f8\u0016X\u0097\u0004¢\u0006\u0012\n\u0004\bk\u0010l\u0012\u0004\bn\u0010Z\u001a\u0004\bm\u0010AR\"\u0010\u000e\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\\\u0010W\u0012\u0004\bp\u0010Z\u001a\u0004\bo\u00109R\"\u0010\u000f\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bq\u0010W\u0012\u0004\bs\u0010Z\u001a\u0004\br\u00109R\"\u0010\u0010\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bc\u0010W\u0012\u0004\bu\u0010Z\u001a\u0004\bt\u00109R \u0010\u0011\u001a\u00020\u00048\u0016X\u0097\u0004¢\u0006\u0012\n\u0004\bv\u0010W\u0012\u0004\bx\u0010Z\u001a\u0004\bw\u00109R \u0010\u0012\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\by\u0010W\u0012\u0004\b{\u0010Z\u001a\u0004\bz\u00109R!\u0010\u0014\u001a\u00020\u00138\u0006X\u0087\u0004¢\u0006\u0013\n\u0004\b|\u0010}\u0012\u0005\b\u0080\u0001\u0010Z\u001a\u0004\b~\u0010\u007fR#\u0010\u0015\u001a\u00020\u00068\u0016X\u0097\u0004¢\u0006\u0015\n\u0005\b\u0081\u0001\u0010\\\u0012\u0005\b\u0083\u0001\u0010Z\u001a\u0005\b\u0082\u0001\u0010CR#\u0010\u0017\u001a\u00020\u00168\u0016X\u0097\u0004¢\u0006\u0015\n\u0005\b\u0084\u0001\u0010k\u0012\u0005\b\u0086\u0001\u0010Z\u001a\u0005\b\u0085\u0001\u0010OR#\u0010\u0018\u001a\u00020\u00168\u0016X\u0097\u0004¢\u0006\u0015\n\u0005\b\u0087\u0001\u0010k\u0012\u0005\b\u0089\u0001\u0010Z\u001a\u0005\b\u0088\u0001\u0010OR#\u0010\u0019\u001a\u00020\u00068\u0016X\u0097\u0004¢\u0006\u0015\n\u0005\b\u008a\u0001\u0010\\\u0012\u0005\b\u008c\u0001\u0010Z\u001a\u0005\b\u008b\u0001\u0010CR\"\u0010\u001a\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0014\n\u0004\b>\u0010W\u0012\u0005\b\u008e\u0001\u0010Z\u001a\u0005\b\u008d\u0001\u00109R#\u0010\u001b\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0015\n\u0005\b\u008f\u0001\u0010\\\u0012\u0005\b\u0091\u0001\u0010Z\u001a\u0005\b\u0090\u0001\u0010CR#\u0010\u001c\u001a\u00020\u00168\u0006X\u0087\u0004¢\u0006\u0015\n\u0005\b\u0092\u0001\u0010k\u0012\u0005\b\u0094\u0001\u0010Z\u001a\u0005\b\u0093\u0001\u0010OR\"\u0010\u001d\u001a\u00020\u00168\u0006X\u0087\u0004¢\u0006\u0014\n\u0004\b;\u0010k\u0012\u0005\b\u0096\u0001\u0010Z\u001a\u0005\b\u0095\u0001\u0010OR#\u0010\u001e\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0015\n\u0005\b\u0097\u0001\u0010\\\u0012\u0005\b\u0099\u0001\u0010Z\u001a\u0005\b\u0098\u0001\u0010CR-\u0010 \u001a\u00020\u001f8\u0016@\u0016X\u0097\u000e¢\u0006\u001d\n\u0005\b\u009a\u0001\u0010f\u0012\u0005\b\u009e\u0001\u0010Z\u001a\u0005\b\u009b\u0001\u00107\"\u0006\b\u009c\u0001\u0010\u009d\u0001R$\u0010!\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0014\n\u0004\bf\u0010W\u0012\u0005\b\u009f\u0001\u0010Z\u001a\u0005\b\u0097\u0001\u00109R#\u0010\"\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0015\n\u0005\b \u0001\u0010\\\u0012\u0005\b¢\u0001\u0010Z\u001a\u0005\b¡\u0001\u0010CR#\u0010#\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0015\n\u0005\b£\u0001\u0010\\\u0012\u0005\b¥\u0001\u0010Z\u001a\u0005\b¤\u0001\u0010CR%\u0010(\u001a\u00020'8\u0016X\u0097\u0004¢\u0006\u0017\n\u0006\b¦\u0001\u0010§\u0001\u0012\u0005\bª\u0001\u0010Z\u001a\u0006\b¨\u0001\u0010©\u0001R#\u0010)\u001a\u00020\u001f8\u0016X\u0096D¢\u0006\u0015\n\u0005\b«\u0001\u0010f\u0012\u0005\b¬\u0001\u0010Z\u001a\u0005\b\u0092\u0001\u00107R#\u0010*\u001a\u00020\u001f8\u0016X\u0096D¢\u0006\u0015\n\u0005\b\u00ad\u0001\u0010f\u0012\u0005\b®\u0001\u0010Z\u001a\u0005\b\u008a\u0001\u00107¨\u0006°\u0001"}, d2 = {"Lcom/kakao/talk/drawer/model/Media;", "LAu/s;", "Lcom/kakao/talk/drawer/model/a;", "Landroid/os/Parcelable;", "", "id", "", "chatId", "contentLogId", "authorId", "drawerId", "kageToken", "LAu/c;", "contentType", "url", "urlHq", "urlNormal", "thumbnailUrl", "name", "Luq/b;", "mimeType", "size", "", "width", "height", "durationLong", "kageTokenHq", "sizeHq", "widthHq", "heightHq", "durationHq", "", "bookmarked", "comment", "createdAt", "updatedAt", "<init>", "(Ljava/lang/String;JJJJLjava/lang/String;LAu/c;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Luq/b;JIIJLjava/lang/String;JIIJZLjava/lang/String;JJ)V", "seen0", "Landroid/net/Uri;", "thumbnailUri", "hasThumbnail", "hasHighQuality", "LQy0/T0;", "serializationConstructorMarker", "(ILjava/lang/String;JJJJLjava/lang/String;LAu/c;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Luq/b;JIIJLjava/lang/String;JIIJZLjava/lang/String;JJLandroid/net/Uri;ZZLQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "x0", "(Lcom/kakao/talk/drawer/model/Media;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "isExpired", "()Z", "h", "()Ljava/lang/String;", "LWu/L0;", "W", "()LWu/L0;", "LPj/c0;", "T", "()LPj/c0;", "p0", "()LAu/c;", "m", "()J", "Lcom/kakao/talk/drawer/model/DrawerKey;", "x", "()Lcom/kakao/talk/drawer/model/DrawerKey;", "", "other", "equals", "(Ljava/lang/Object;)Z", "LOp/c;", "v", "()LOp/c;", "hashCode", "()I", "Landroid/os/Parcel;", "dest", "flags", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "C", "Ljava/lang/String;", "j0", "getId$annotations", "()V", "D", "J", "u", "getChatId$annotations", "E", "A", "getContentLogId$annotations", "F", "L", "getAuthorId$annotations", "G", "Z", "getDrawerId$annotations", "H", "q", "getKageToken$annotations", "I", "LAu/c;", "a", "getContentType$annotations", "getUrl", "getUrl$annotations", "K", "s0", "getUrlHq$annotations", "v0", "getUrlNormal$annotations", "M", "getThumbnailUrl", "getThumbnailUrl$annotations", "N", "getName", "getName$annotations", "O", "Luq/b;", "l0", "()Luq/b;", "getMimeType$annotations", "P", "getSize", "getSize$annotations", "Q", "getWidth", "getWidth$annotations", "R", "getHeight", "getHeight$annotations", "S", "d0", "getDurationLong$annotations", "k0", "getKageTokenHq$annotations", "U", "o0", "getSizeHq$annotations", "V", "w0", "getWidthHq$annotations", "i0", "getHeightHq$annotations", "X", "b0", "getDurationHq$annotations", "Y", "i", "q0", "(Z)V", "getBookmarked$annotations", "getComment$annotations", "V0", "e", "getCreatedAt$annotations", "i1", "getUpdatedAt", "getUpdatedAt$annotations", "x1", "Landroid/net/Uri;", "l", "()Landroid/net/Uri;", "getThumbnailUri$annotations", "y1", "getHasThumbnail$annotations", "A1", "getHasHighQuality$annotations", "Companion", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class Media implements s, com.kakao.talk.drawer.model.a, Parcelable {

    /* JADX INFO: renamed from: A1, reason: from kotlin metadata */
    public final boolean hasHighQuality;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public final String id;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public final long chatId;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public final long contentLogId;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public final long authorId;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    public final long drawerId;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    public final String kageToken;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    public final Au.c contentType;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    public final String url;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    public final String urlHq;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    public final String urlNormal;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    public final String thumbnailUrl;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    public final String name;

    /* JADX INFO: renamed from: O, reason: from kotlin metadata */
    public final EnumC3281b mimeType;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    public final long size;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    public final int width;

    /* JADX INFO: renamed from: R, reason: from kotlin metadata */
    public final int height;

    /* JADX INFO: renamed from: S, reason: from kotlin metadata */
    public final long durationLong;

    /* JADX INFO: renamed from: T, reason: from kotlin metadata */
    public final String kageTokenHq;

    /* JADX INFO: renamed from: U, reason: from kotlin metadata */
    public final long sizeHq;

    /* JADX INFO: renamed from: V, reason: from kotlin metadata */
    public final int widthHq;

    /* JADX INFO: renamed from: V0, reason: from kotlin metadata */
    public final long createdAt;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    public final int heightHq;

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    public final long durationHq;

    /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
    public boolean bookmarked;

    /* JADX INFO: renamed from: Z, reason: from kotlin metadata */
    public final String comment;

    /* JADX INFO: renamed from: i1, reason: from kotlin metadata */
    public final long updatedAt;

    /* JADX INFO: renamed from: x1, reason: from kotlin metadata */
    public final Uri thumbnailUri;

    /* JADX INFO: renamed from: y1, reason: from kotlin metadata */
    public final boolean hasThumbnail;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Parcelable.Creator<Media> CREATOR = new b();

    @JvmField
    public static final KSerializer<Object>[] B1 = {null, null, null, null, null, null, J.c("com.kakao.talk.drawer.model.ContentType", Au.c.values()), null, null, null, null, null, new My0.b<>(Reflection.c(EnumC3281b.class), J.c("com.kakao.talk.core.media.KMimeType", EnumC3281b.values()), new KSerializer[0]), null, null, null, null, null, null, null, null, null, null, null, null, null, new My0.b<>(Reflection.c(Uri.class), (KSerializer) null, new KSerializer[0]), null, null};

    /* JADX INFO: compiled from: Media.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/drawer/model/Media$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/drawer/model/Media;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<Media> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: Media.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class b implements Parcelable.Creator<Media> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Media createFromParcel(Parcel parcel) {
            Intrinsics.j(parcel, "parcel");
            return new Media(parcel.readString(), parcel.readLong(), parcel.readLong(), parcel.readLong(), parcel.readLong(), parcel.readString(), Au.c.valueOf(parcel.readString()), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), EnumC3281b.valueOf(parcel.readString()), parcel.readLong(), parcel.readInt(), parcel.readInt(), parcel.readLong(), parcel.readString(), parcel.readLong(), parcel.readInt(), parcel.readInt(), parcel.readLong(), parcel.readInt() != 0, parcel.readString(), parcel.readLong(), parcel.readLong());
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Media[] newArray(int i) {
            return new Media[i];
        }
    }

    /* JADX INFO: compiled from: Media.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class c {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Au.c.values().length];
            try {
                iArr[Au.c.IMAGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Au.c.VIDEO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Au.c.VOICE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Au.c.TEXT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Au.c.FILE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            a = iArr;
        }
    }

    public Media() {
        this(null, 0L, 0L, 0L, 0L, null, null, null, null, null, null, null, null, 0L, 0, 0, 0L, null, 0L, 0, 0, 0L, false, null, 0L, 0L, 67108863, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:163:0x026a  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final /* synthetic */ void x0(com.kakao.talk.drawer.model.Media r8, Py0.d r9, kotlinx.serialization.descriptors.SerialDescriptor r10) {
        /*
            Method dump skipped, instruction units count: 678
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.drawer.model.Media.x0(com.kakao.talk.drawer.model.Media, Py0.d, kotlinx.serialization.descriptors.SerialDescriptor):void");
    }

    @Override // com.kakao.talk.drawer.model.a
    /* JADX INFO: renamed from: A, reason: from getter */
    public long getContentLogId() {
        return this.contentLogId;
    }

    @Override // com.kakao.talk.drawer.model.a
    public String G() {
        return a.C0328a.d(this);
    }

    @Override // com.kakao.talk.drawer.model.a
    public File H() {
        return a.C0328a.c(this);
    }

    @Override // com.kakao.talk.drawer.model.a
    public File J() {
        return a.C0328a.a(this);
    }

    @Override // com.kakao.talk.drawer.model.a
    public String K() {
        return a.C0328a.b(this);
    }

    /* JADX INFO: renamed from: L, reason: from getter */
    public final long getAuthorId() {
        return this.authorId;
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

    @Override // Au.n
    public L0 W() {
        return L0.UNDEFINED;
    }

    /* JADX INFO: renamed from: X, reason: from getter */
    public final String getComment() {
        return this.comment;
    }

    /* JADX INFO: renamed from: Z, reason: from getter */
    public final long getDrawerId() {
        return this.drawerId;
    }

    @Override // com.kakao.talk.drawer.model.a
    /* JADX INFO: renamed from: a, reason: from getter */
    public Au.c getContentType() {
        return this.contentType;
    }

    /* JADX INFO: renamed from: b0, reason: from getter */
    public final long getDurationHq() {
        return this.durationHq;
    }

    /* JADX INFO: renamed from: d0, reason: from getter */
    public long getDurationLong() {
        return this.durationLong;
    }

    public int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final long getCreatedAt() {
        return this.createdAt;
    }

    public boolean equals(Object other) {
        return (other instanceof Media) && Intrinsics.e(((Media) other).id, this.id);
    }

    public int getHeight() {
        return this.height;
    }

    public final String getName() {
        return this.name;
    }

    @Override // com.kakao.talk.drawer.model.a
    public long getSize() {
        return this.size;
    }

    @Override // com.kakao.talk.drawer.model.a
    public String getThumbnailUrl() {
        return this.thumbnailUrl;
    }

    public final String getUrl() {
        return this.url;
    }

    public int getWidth() {
        return this.width;
    }

    public String h() {
        return "";
    }

    public int hashCode() {
        return x().hashCode();
    }

    @Override // Au.n
    /* JADX INFO: renamed from: i, reason: from getter */
    public boolean getBookmarked() {
        return this.bookmarked;
    }

    /* JADX INFO: renamed from: i0, reason: from getter */
    public final int getHeightHq() {
        return this.heightHq;
    }

    @Override // Au.s
    public boolean isExpired() {
        return false;
    }

    /* JADX INFO: renamed from: j0, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: k0, reason: from getter */
    public final String getKageTokenHq() {
        return this.kageTokenHq;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public Uri getThumbnailUri() {
        return this.thumbnailUri;
    }

    /* JADX INFO: renamed from: l0, reason: from getter */
    public final EnumC3281b getMimeType() {
        return this.mimeType;
    }

    @Override // Au.n, Xv.d
    public long m() {
        return this.createdAt;
    }

    /* JADX INFO: renamed from: o0, reason: from getter */
    public final long getSizeHq() {
        return this.sizeHq;
    }

    @Override // Au.n
    public Au.c p0() {
        return getContentType();
    }

    @Override // com.kakao.talk.drawer.model.a
    /* JADX INFO: renamed from: q, reason: from getter */
    public String getKageToken() {
        return this.kageToken;
    }

    @Override // Au.n
    public void q0(boolean z) {
        this.bookmarked = z;
    }

    /* JADX INFO: renamed from: s0, reason: from getter */
    public final String getUrlHq() {
        return this.urlHq;
    }

    @Override // com.kakao.talk.drawer.model.a
    /* JADX INFO: renamed from: u, reason: from getter */
    public long getChatId() {
        return this.chatId;
    }

    public Op.c v() {
        int i = c.a[getContentType().ordinal()];
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? Op.c.UNDEFINED : Op.c.File : Op.c.Text : Op.c.Audio : Op.c.Video : Op.c.Photo;
    }

    /* JADX INFO: renamed from: v0, reason: from getter */
    public final String getUrlNormal() {
        return this.urlNormal;
    }

    /* JADX INFO: renamed from: w0, reason: from getter */
    public final int getWidthHq() {
        return this.widthHq;
    }

    public void writeToParcel(Parcel dest, int flags) {
        Intrinsics.j(dest, "dest");
        dest.writeString(this.id);
        dest.writeLong(this.chatId);
        dest.writeLong(this.contentLogId);
        dest.writeLong(this.authorId);
        dest.writeLong(this.drawerId);
        dest.writeString(this.kageToken);
        dest.writeString(this.contentType.name());
        dest.writeString(this.url);
        dest.writeString(this.urlHq);
        dest.writeString(this.urlNormal);
        dest.writeString(this.thumbnailUrl);
        dest.writeString(this.name);
        dest.writeString(this.mimeType.name());
        dest.writeLong(this.size);
        dest.writeInt(this.width);
        dest.writeInt(this.height);
        dest.writeLong(this.durationLong);
        dest.writeString(this.kageTokenHq);
        dest.writeLong(this.sizeHq);
        dest.writeInt(this.widthHq);
        dest.writeInt(this.heightHq);
        dest.writeLong(this.durationHq);
        dest.writeInt(this.bookmarked ? 1 : 0);
        dest.writeString(this.comment);
        dest.writeLong(this.createdAt);
        dest.writeLong(this.updatedAt);
    }

    @Override // Au.n
    public DrawerKey x() {
        return new DrawerKey(this.id, this.drawerId, getContentLogId());
    }

    public /* synthetic */ Media(int i, String str, long j, long j2, long j3, long j4, String str2, Au.c cVar, String str3, String str4, String str5, String str6, String str7, EnumC3281b enumC3281b, long j5, int i2, int i3, long j6, String str8, long j7, int i4, int i5, long j8, boolean z, String str9, long j9, long j10, Uri uri, boolean z2, boolean z3, T0 t0) {
        Uri uri2;
        if ((i & 1) == 0) {
            this.id = "";
        } else {
            this.id = str;
        }
        if ((i & 2) == 0) {
            this.chatId = 0L;
        } else {
            this.chatId = j;
        }
        if ((i & 4) == 0) {
            this.contentLogId = 0L;
        } else {
            this.contentLogId = j2;
        }
        if ((i & 8) == 0) {
            this.authorId = 0L;
        } else {
            this.authorId = j3;
        }
        if ((i & 16) == 0) {
            this.drawerId = 0L;
        } else {
            this.drawerId = j4;
        }
        if ((i & 32) == 0) {
            this.kageToken = "";
        } else {
            this.kageToken = str2;
        }
        this.contentType = (i & 64) == 0 ? Au.c.UNDEFINED : cVar;
        if ((i & EnumC2825b.GCM_TAG_BITS_LENGTH) == 0) {
            this.url = "";
        } else {
            this.url = str3;
        }
        if ((i & 256) == 0) {
            this.urlHq = "";
        } else {
            this.urlHq = str4;
        }
        if ((i & 512) == 0) {
            this.urlNormal = "";
        } else {
            this.urlNormal = str5;
        }
        if ((i & 1024) == 0) {
            this.thumbnailUrl = "";
        } else {
            this.thumbnailUrl = str6;
        }
        if ((i & 2048) == 0) {
            this.name = "";
        } else {
            this.name = str7;
        }
        this.mimeType = (i & 4096) == 0 ? EnumC3281b.UNDEFINED : enumC3281b;
        if ((i & 8192) == 0) {
            this.size = 0L;
        } else {
            this.size = j5;
        }
        if ((i & Op.c.DELETED_ALL_CHAT_TYPE) == 0) {
            this.width = 0;
        } else {
            this.width = i2;
        }
        if ((32768 & i) == 0) {
            this.height = 0;
        } else {
            this.height = i3;
        }
        if ((65536 & i) == 0) {
            this.durationLong = 0L;
        } else {
            this.durationLong = j6;
        }
        if ((131072 & i) == 0) {
            this.kageTokenHq = "";
        } else {
            this.kageTokenHq = str8;
        }
        if ((262144 & i) == 0) {
            this.sizeHq = 0L;
        } else {
            this.sizeHq = j7;
        }
        if ((524288 & i) == 0) {
            this.widthHq = 0;
        } else {
            this.widthHq = i4;
        }
        if ((1048576 & i) == 0) {
            this.heightHq = 0;
        } else {
            this.heightHq = i5;
        }
        if ((2097152 & i) == 0) {
            this.durationHq = 0L;
        } else {
            this.durationHq = j8;
        }
        if ((4194304 & i) == 0) {
            this.bookmarked = false;
        } else {
            this.bookmarked = z;
        }
        this.comment = (8388608 & i) == 0 ? null : str9;
        if ((16777216 & i) == 0) {
            this.createdAt = 0L;
        } else {
            this.createdAt = j9;
        }
        if ((33554432 & i) == 0) {
            this.updatedAt = 0L;
        } else {
            this.updatedAt = j10;
        }
        if ((67108864 & i) == 0) {
            uri2 = Uri.EMPTY;
            Intrinsics.i(uri2, "EMPTY");
        } else {
            uri2 = uri;
        }
        this.thumbnailUri = uri2;
        if ((134217728 & i) == 0) {
            this.hasThumbnail = false;
        } else {
            this.hasThumbnail = z2;
        }
        if ((i & Op.c.SECRET_CHAT_TYPE) == 0) {
            this.hasHighQuality = false;
        } else {
            this.hasHighQuality = z3;
        }
    }

    public Media(String str, long j, long j2, long j3, long j4, String str2, Au.c cVar, String str3, String str4, String str5, String str6, String str7, EnumC3281b enumC3281b, long j5, int i, int i2, long j6, String str8, long j7, int i3, int i4, long j8, boolean z, String str9, long j9, long j10) {
        Intrinsics.j(str, "id");
        Intrinsics.j(str2, "kageToken");
        Intrinsics.j(cVar, "contentType");
        Intrinsics.j(str6, "thumbnailUrl");
        Intrinsics.j(str7, "name");
        Intrinsics.j(enumC3281b, "mimeType");
        Intrinsics.j(str8, "kageTokenHq");
        this.id = str;
        this.chatId = j;
        this.contentLogId = j2;
        this.authorId = j3;
        this.drawerId = j4;
        this.kageToken = str2;
        this.contentType = cVar;
        this.url = str3;
        this.urlHq = str4;
        this.urlNormal = str5;
        this.thumbnailUrl = str6;
        this.name = str7;
        this.mimeType = enumC3281b;
        this.size = j5;
        this.width = i;
        this.height = i2;
        this.durationLong = j6;
        this.kageTokenHq = str8;
        this.sizeHq = j7;
        this.widthHq = i3;
        this.heightHq = i4;
        this.durationHq = j8;
        this.bookmarked = z;
        this.comment = str9;
        this.createdAt = j9;
        this.updatedAt = j10;
        Uri uri = Uri.EMPTY;
        Intrinsics.i(uri, "EMPTY");
        this.thumbnailUri = uri;
    }

    public /* synthetic */ Media(String str, long j, long j2, long j3, long j4, String str2, Au.c cVar, String str3, String str4, String str5, String str6, String str7, EnumC3281b enumC3281b, long j5, int i, int i2, long j6, String str8, long j7, int i3, int i4, long j8, boolean z, String str9, long j9, long j10, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this((i5 & 1) != 0 ? "" : str, (i5 & 2) != 0 ? 0L : j, (i5 & 4) != 0 ? 0L : j2, (i5 & 8) != 0 ? 0L : j3, (i5 & 16) != 0 ? 0L : j4, (i5 & 32) != 0 ? "" : str2, (i5 & 64) != 0 ? Au.c.UNDEFINED : cVar, (i5 & EnumC2825b.GCM_TAG_BITS_LENGTH) != 0 ? "" : str3, (i5 & 256) != 0 ? "" : str4, (i5 & 512) != 0 ? "" : str5, (i5 & 1024) != 0 ? "" : str6, (i5 & 2048) != 0 ? "" : str7, (i5 & 4096) != 0 ? EnumC3281b.UNDEFINED : enumC3281b, (i5 & 8192) != 0 ? 0L : j5, (i5 & Op.c.DELETED_ALL_CHAT_TYPE) != 0 ? 0 : i, (i5 & Op.c.OPENLINK_ILLEGAL_BLIND) != 0 ? 0 : i2, (i5 & 65536) != 0 ? 0L : j6, (i5 & 131072) == 0 ? str8 : "", (i5 & 262144) != 0 ? 0L : j7, (i5 & 524288) != 0 ? 0 : i3, (i5 & 1048576) != 0 ? 0 : i4, (i5 & 2097152) != 0 ? 0L : j8, (i5 & 4194304) == 0 ? z : false, (i5 & 8388608) != 0 ? null : str9, (i5 & 16777216) != 0 ? 0L : j9, (i5 & 33554432) != 0 ? 0L : j10);
    }
}
