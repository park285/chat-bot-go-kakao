package com.kakao.talk.drawer.model;

import L00.r0;
import My0.n;
import My0.o;
import Pj.c0;
import Py0.d;
import Qy0.J;
import Qy0.T0;
import Wu.L0;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.kakao.talk.drawer.model.b;
import em.t;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import ry0.C1298d;
import ry0.EnumC3281b;

/* JADX INFO: compiled from: Media.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@n("FILE")
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0007\u0018\u0000 V2\u00020\u00012\u00020\u00022\u00020\u0003:\u0002WVB\u0007¢\u0006\u0004\b\u0004\u0010\u0005B£\u0002\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\n\u0012\u0006\u0010\u000e\u001a\u00020\n\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\u0006\u0010\u0019\u001a\u00020\n\u0012\u0006\u0010\u001a\u001a\u00020\u0006\u0012\u0006\u0010\u001b\u001a\u00020\u0006\u0012\u0006\u0010\u001c\u001a\u00020\n\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u001e\u001a\u00020\n\u0012\u0006\u0010\u001f\u001a\u00020\u0006\u0012\u0006\u0010 \u001a\u00020\u0006\u0012\u0006\u0010!\u001a\u00020\n\u0012\u0006\u0010#\u001a\u00020\"\u0012\b\u0010$\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010%\u001a\u00020\n\u0012\u0006\u0010&\u001a\u00020\n\u0012\b\u0010(\u001a\u0004\u0018\u00010'\u0012\u0006\u0010)\u001a\u00020\"\u0012\u0006\u0010*\u001a\u00020\"\u0012\u0006\u0010+\u001a\u00020\n\u0012\b\u0010-\u001a\u0004\u0018\u00010,¢\u0006\u0004\b\u0004\u0010.J'\u00105\u001a\u0002042\u0006\u0010/\u001a\u00020\u00002\u0006\u00101\u001a\u0002002\u0006\u00103\u001a\u000202H\u0001¢\u0006\u0004\b5\u00106J\u000f\u00108\u001a\u000207H\u0016¢\u0006\u0004\b8\u00109J\u000f\u0010;\u001a\u00020:H\u0016¢\u0006\u0004\b;\u0010<J\u000f\u0010=\u001a\u00020\bH\u0016¢\u0006\u0004\b=\u0010>J\u000f\u0010?\u001a\u00020\nH\u0016¢\u0006\u0004\b?\u0010@J\u000f\u0010B\u001a\u0004\u0018\u00010A¢\u0006\u0004\bB\u0010CJ\u000f\u0010E\u001a\u00020DH\u0016¢\u0006\u0004\bE\u0010FJ\u001d\u0010J\u001a\u0002042\u0006\u0010H\u001a\u00020G2\u0006\u0010I\u001a\u00020\u0006¢\u0006\u0004\bJ\u0010KJ\r\u0010L\u001a\u00020\u0006¢\u0006\u0004\bL\u0010MR \u0010+\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\u0012\n\u0004\bN\u0010O\u0012\u0004\bQ\u0010\u0005\u001a\u0004\bP\u0010@R\u0014\u0010S\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bR\u0010>R\u0014\u0010U\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bT\u0010>¨\u0006X"}, d2 = {"Lcom/kakao/talk/drawer/model/FileMedia;", "Lcom/kakao/talk/drawer/model/Media;", "Lcom/kakao/talk/drawer/model/b;", "Landroid/os/Parcelable;", "<init>", "()V", "", "seen0", "", "id", "", "chatId", "contentLogId", "authorId", "drawerId", "kageToken", "LAu/c;", "contentType", "url", "urlHq", "urlNormal", "thumbnailUrl", "name", "Luq/b;", "mimeType", "size", "width", "height", "durationLong", "kageTokenHq", "sizeHq", "widthHq", "heightHq", "durationHq", "", "bookmarked", "comment", "createdAt", "updatedAt", "Landroid/net/Uri;", "thumbnailUri", "hasThumbnail", "hasHighQuality", "expiredTime", "LQy0/T0;", "serializationConstructorMarker", "(ILjava/lang/String;JJJJLjava/lang/String;LAu/c;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Luq/b;JIIJLjava/lang/String;JIIJZLjava/lang/String;JJLandroid/net/Uri;ZZJLQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "A0", "(Lcom/kakao/talk/drawer/model/FileMedia;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "LWu/L0;", "W", "()LWu/L0;", "LPj/c0;", "T", "()LPj/c0;", "h", "()Ljava/lang/String;", "a0", "()J", "Ljava/io/File;", "z0", "()Ljava/io/File;", "LOp/c;", "v", "()LOp/c;", "Landroid/os/Parcel;", "dest", "flags", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "C1", "J", "D", "getExpiredTime$annotations", "j", "contentRelayToken", "f0", "fileUri", "Companion", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FileMedia extends Media implements com.kakao.talk.drawer.model.b, Parcelable {

    /* JADX INFO: renamed from: C1, reason: from kotlin metadata */
    public final long expiredTime;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Parcelable.Creator<FileMedia> CREATOR = new b();

    @JvmField
    public static final KSerializer<Object>[] Q1 = {null, null, null, null, null, null, J.c("com.kakao.talk.drawer.model.ContentType", Au.c.values()), null, null, null, null, null, new My0.b<>(Reflection.c(EnumC3281b.class), J.c("com.kakao.talk.core.media.KMimeType", EnumC3281b.values()), new KSerializer[0]), null, null, null, null, null, null, null, null, null, null, null, null, null, new My0.b<>(Reflection.c(Uri.class), (KSerializer) null, new KSerializer[0]), null, null, null};

    /* JADX INFO: compiled from: Media.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/drawer/model/FileMedia$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/drawer/model/FileMedia;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<FileMedia> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: Media.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class b implements Parcelable.Creator<FileMedia> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final FileMedia createFromParcel(Parcel parcel) {
            Intrinsics.j(parcel, "parcel");
            parcel.readInt();
            return new FileMedia();
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final FileMedia[] newArray(int i) {
            return new FileMedia[i];
        }
    }

    public /* synthetic */ FileMedia(int i, String str, long j, long j2, long j3, long j4, String str2, Au.c cVar, String str3, String str4, String str5, String str6, String str7, EnumC3281b enumC3281b, long j5, int i2, int i3, long j6, String str8, long j7, int i4, int i5, long j8, boolean z, String str9, long j9, long j10, Uri uri, boolean z2, boolean z3, long j11, T0 t0) {
        super(i, str, j, j2, j3, j4, str2, cVar, str3, str4, str5, str6, str7, enumC3281b, j5, i2, i3, j6, str8, j7, i4, i5, j8, z, str9, j9, j10, uri, z2, z3, t0);
        this.expiredTime = (i & 536870912) == 0 ? getCreatedAt() + (((long) C1298d.b.B().getTrailerInfo().getContentExpireTime()) * 1000) : j11;
    }

    @JvmStatic
    public static final /* synthetic */ void A0(FileMedia self, d output, SerialDescriptor serialDesc) {
        Media.x0(self, output, serialDesc);
        if (!output.o(serialDesc, 29) && self.getExpiredTime() == self.getCreatedAt() + (((long) C1298d.b.B().getTrailerInfo().getContentExpireTime()) * 1000)) {
            return;
        }
        output.s(serialDesc, 29, self.getExpiredTime());
    }

    @Override // com.kakao.talk.drawer.model.b
    /* JADX INFO: renamed from: D, reason: from getter */
    public long getExpiredTime() {
        return this.expiredTime;
    }

    @Override // com.kakao.talk.drawer.model.b
    public L0 M() {
        return b.a.a(this);
    }

    @Override // com.kakao.talk.drawer.model.Media
    public c0 T() {
        return c0.UNDEFINED;
    }

    @Override // com.kakao.talk.drawer.model.Media, Au.n
    public L0 W() {
        return L0.FILE_VIEW;
    }

    @Override // com.kakao.talk.drawer.model.b
    public long a0() {
        return getChatId();
    }

    @Override // com.kakao.talk.drawer.model.Media, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.kakao.talk.drawer.model.b
    public String f0() {
        return r0.a.z(j());
    }

    @Override // com.kakao.talk.drawer.model.Media, com.kakao.talk.drawer.model.a
    public String h() {
        return t.a().i().getDrawerModuleUtils().e(getKageToken());
    }

    @Override // com.kakao.talk.drawer.model.b
    public String j() {
        return getKageToken();
    }

    @Override // com.kakao.talk.drawer.model.Media, com.kakao.talk.drawer.model.a
    public Op.c v() {
        return Op.c.File;
    }

    @Override // com.kakao.talk.drawer.model.Media, android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.j(dest, "dest");
        dest.writeInt(1);
    }

    public final File z0() {
        String path;
        String strZ = r0.a.z(j());
        if (!Sz0.t.u(strZ) || (path = Uri.parse(strZ).getPath()) == null || StringsKt__StringsKt.z0(path)) {
            return null;
        }
        File file = new File(path);
        if (file.exists() && file.length() == getSize()) {
            return file;
        }
        return null;
    }

    public FileMedia() {
        super(null, 0L, 0L, 0L, 0L, null, null, null, null, null, null, null, null, 0L, 0, 0, 0L, null, 0L, 0, 0, 0L, false, null, 0L, 0L, 67108863, null);
        this.expiredTime = getCreatedAt() + (((long) C1298d.b.B().getTrailerInfo().getContentExpireTime()) * 1000);
    }
}
