package com.kakao.talk.drawer.model;

import Au.H;
import Gs.b;
import L00.a1;
import My0.n;
import My0.o;
import Pj.c0;
import Qy0.J;
import Qy0.T0;
import Wu.L0;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.kakao.talk.chat.media.ChatMediaUri;
import em.t;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.serialization.KSerializer;
import ry0.EnumC3281b;

/* JADX INFO: compiled from: Media.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@n("VIDEO")
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0007\u0018\u0000 U2\u00020\u00012\u00020\u00022\u00020\u0003:\u0002VUB\u0007¢\u0006\u0004\b\u0004\u0010\u0005B\u009b\u0002\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\n\u0012\u0006\u0010\u000e\u001a\u00020\n\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\u0006\u0010\u0019\u001a\u00020\n\u0012\u0006\u0010\u001a\u001a\u00020\u0006\u0012\u0006\u0010\u001b\u001a\u00020\u0006\u0012\u0006\u0010\u001c\u001a\u00020\n\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u001e\u001a\u00020\n\u0012\u0006\u0010\u001f\u001a\u00020\u0006\u0012\u0006\u0010 \u001a\u00020\u0006\u0012\u0006\u0010!\u001a\u00020\n\u0012\u0006\u0010#\u001a\u00020\"\u0012\b\u0010$\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010%\u001a\u00020\n\u0012\u0006\u0010&\u001a\u00020\n\u0012\b\u0010(\u001a\u0004\u0018\u00010'\u0012\u0006\u0010)\u001a\u00020\"\u0012\u0006\u0010*\u001a\u00020\"\u0012\b\u0010,\u001a\u0004\u0018\u00010+¢\u0006\u0004\b\u0004\u0010-J'\u00104\u001a\u0002032\u0006\u0010.\u001a\u00020\u00002\u0006\u00100\u001a\u00020/2\u0006\u00102\u001a\u000201H\u0001¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\u0006H\u0016¢\u0006\u0004\b6\u00107J\u0011\u00108\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b8\u00109J\u000f\u0010;\u001a\u00020:H\u0016¢\u0006\u0004\b;\u0010<J\u000f\u0010>\u001a\u00020=H\u0016¢\u0006\u0004\b>\u0010?J\u000f\u0010A\u001a\u00020@H\u0016¢\u0006\u0004\bA\u0010BJ\u000f\u0010C\u001a\u00020\"H\u0016¢\u0006\u0004\bC\u0010DJ\u001d\u0010H\u001a\u0002032\u0006\u0010F\u001a\u00020E2\u0006\u0010G\u001a\u00020\u0006¢\u0006\u0004\bH\u0010IJ\r\u0010J\u001a\u00020\u0006¢\u0006\u0004\bJ\u00107R\u0014\u0010\u000f\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bK\u00109R\u0014\u0010\u0019\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bL\u0010MR\u0014\u0010\u001a\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bN\u00107R\u0014\u0010\u001b\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bO\u00107R\u0014\u0010\u001c\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bP\u0010MR\u0014\u0010(\u001a\u00020'8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bQ\u0010RR\u0014\u0010)\u001a\u00020\"8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bS\u0010DR\u0014\u0010*\u001a\u00020\"8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bT\u0010D¨\u0006W"}, d2 = {"Lcom/kakao/talk/drawer/model/VideoMedia;", "Lcom/kakao/talk/drawer/model/Media;", "LAu/H;", "Landroid/os/Parcelable;", "<init>", "()V", "", "seen0", "", "id", "", "chatId", "contentLogId", "authorId", "drawerId", "kageToken", "LAu/c;", "contentType", "url", "urlHq", "urlNormal", "thumbnailUrl", "name", "Luq/b;", "mimeType", "size", "width", "height", "durationLong", "kageTokenHq", "sizeHq", "widthHq", "heightHq", "durationHq", "", "bookmarked", "comment", "createdAt", "updatedAt", "Landroid/net/Uri;", "thumbnailUri", "hasThumbnail", "hasHighQuality", "LQy0/T0;", "serializationConstructorMarker", "(ILjava/lang/String;JJJJLjava/lang/String;LAu/c;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Luq/b;JIIJLjava/lang/String;JIIJZLjava/lang/String;JJLandroid/net/Uri;ZZLQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "z0", "(Lcom/kakao/talk/drawer/model/VideoMedia;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "w", "()I", "h", "()Ljava/lang/String;", "LWu/L0;", "W", "()LWu/L0;", "LPj/c0;", "T", "()LPj/c0;", "LOp/c;", "v", "()LOp/c;", "k", "()Z", "Landroid/os/Parcel;", "dest", "flags", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "q", "getSize", "()J", "getWidth", "getHeight", "d0", "l", "()Landroid/net/Uri;", "V", "S", "Companion", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@o
@SourceDebugExtension
public final class VideoMedia extends Media implements H, Parcelable {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Parcelable.Creator<VideoMedia> CREATOR = new b();

    @JvmField
    public static final KSerializer<Object>[] C1 = {null, null, null, null, null, null, J.c("com.kakao.talk.drawer.model.ContentType", Au.c.values()), null, null, null, null, null, new My0.b<>(Reflection.c(EnumC3281b.class), J.c("com.kakao.talk.core.media.KMimeType", EnumC3281b.values()), new KSerializer[0]), null, null, null, null, null, null, null, null, null, null, null, null, null, new My0.b<>(Reflection.c(Uri.class), (KSerializer) null, new KSerializer[0]), null, null};

    /* JADX INFO: compiled from: Media.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/drawer/model/VideoMedia$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/drawer/model/VideoMedia;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<VideoMedia> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: Media.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class b implements Parcelable.Creator<VideoMedia> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final VideoMedia createFromParcel(Parcel parcel) {
            Intrinsics.j(parcel, "parcel");
            parcel.readInt();
            return new VideoMedia();
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final VideoMedia[] newArray(int i) {
            return new VideoMedia[i];
        }
    }

    public /* synthetic */ VideoMedia(int i, String str, long j, long j2, long j3, long j4, String str2, Au.c cVar, String str3, String str4, String str5, String str6, String str7, EnumC3281b enumC3281b, long j5, int i2, int i3, long j6, String str8, long j7, int i4, int i5, long j8, boolean z, String str9, long j9, long j10, Uri uri, boolean z2, boolean z3, T0 t0) {
        super(i, str, j, j2, j3, j4, str2, cVar, str3, str4, str5, str6, str7, enumC3281b, j5, i2, i3, j6, str8, j7, i4, i5, j8, z, str9, j9, j10, uri, z2, z3, t0);
    }

    @Override // com.kakao.talk.drawer.model.Media
    /* JADX INFO: renamed from: S */
    public boolean getHasHighQuality() {
        return !StringsKt__StringsKt.z0(getKageTokenHq());
    }

    @Override // com.kakao.talk.drawer.model.Media
    public c0 T() {
        return c0.VIDEO;
    }

    @Override // com.kakao.talk.drawer.model.Media
    /* JADX INFO: renamed from: V */
    public boolean getHasThumbnail() {
        return a1.a(H()) != null;
    }

    @Override // com.kakao.talk.drawer.model.Media, Au.n
    public L0 W() {
        return L0.VIDEO_VIEW;
    }

    @Override // com.kakao.talk.drawer.model.Media
    /* JADX INFO: renamed from: d0 */
    public long getDurationLong() {
        return (getDurationHq() > 0 ? getDurationHq() : super.getDurationLong()) / ((long) 1000);
    }

    @Override // com.kakao.talk.drawer.model.Media, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.kakao.talk.drawer.model.Media
    public int getHeight() {
        return getHeightHq() > 0 ? getHeightHq() : super.getHeight();
    }

    @Override // com.kakao.talk.drawer.model.Media, com.kakao.talk.drawer.model.a
    public long getSize() {
        return getSizeHq() > 0 ? getSizeHq() : super.getSize();
    }

    @Override // com.kakao.talk.drawer.model.Media
    public int getWidth() {
        return getWidthHq() > 0 ? getWidthHq() : super.getWidth();
    }

    @Override // com.kakao.talk.drawer.model.Media, com.kakao.talk.drawer.model.a
    public String h() {
        String url = getUrl();
        if (url != null && !StringsKt__StringsKt.z0(url)) {
            return getUrl();
        }
        String urlHq = getUrlHq();
        if (urlHq != null && !StringsKt__StringsKt.z0(urlHq)) {
            return getUrlHq();
        }
        String urlNormal = getUrlNormal();
        if (urlNormal != null && !StringsKt__StringsKt.z0(urlNormal)) {
            return getUrlNormal();
        }
        String kageTokenHq = getKageTokenHq();
        if (StringsKt__StringsKt.z0(kageTokenHq)) {
            kageTokenHq = getKageToken();
        }
        return b.a.c(t.a().i().getDrawerModuleUtils(), kageTokenHq, false, 2, null);
    }

    @Override // Au.H
    public boolean k() {
        String comment = getComment();
        return !(comment == null || StringsKt__StringsKt.z0(comment));
    }

    @Override // com.kakao.talk.drawer.model.Media
    /* JADX INFO: renamed from: l */
    public Uri getThumbnailUri() {
        return ChatMediaUri.INSTANCE.e(this);
    }

    @Override // com.kakao.talk.drawer.model.Media, com.kakao.talk.drawer.model.a
    /* JADX INFO: renamed from: q */
    public String getKageToken() {
        String kageTokenHq = getKageTokenHq();
        return StringsKt__StringsKt.z0(kageTokenHq) ? super.getKageToken() : kageTokenHq;
    }

    @Override // com.kakao.talk.drawer.model.Media, com.kakao.talk.drawer.model.a
    public Op.c v() {
        return Op.c.Video;
    }

    @Override // Au.H, Xv.k
    public int w() {
        return (int) getDurationLong();
    }

    @Override // com.kakao.talk.drawer.model.Media, android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.j(dest, "dest");
        dest.writeInt(1);
    }

    public VideoMedia() {
        super(null, 0L, 0L, 0L, 0L, null, null, null, null, null, null, null, null, 0L, 0, 0, 0L, null, 0L, 0, 0, 0L, false, null, 0L, 0L, 67108863, null);
    }
}
