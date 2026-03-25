package qu;

import L00.a1;
import Pj.c0;
import Rj.k;
import android.net.Uri;
import com.kakao.talk.drawer.drive.model.CloudObjectType;
import com.kakao.talk.drawer.drive.model.CloudSourceType;
import com.kakao.talk.drawer.model.a;
import com.kakao.talk.util.n;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import ry0.EnumC3281b;
import yt.InterfaceC3338a;

/* JADX INFO: compiled from: FaceGroupGalleryMedia.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b<\b\u0007\u0018\u00002\u00020\u0001B£\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0014\u001a\u00020\u0002\u0012\u0006\u0010\u0015\u001a\u00020\u000e\u0012\u0006\u0010\u0016\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u000e\u0012\u0006\u0010\u0019\u001a\u00020\u000e\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001c\u001a\u00020\u0002\u0012\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b\"\u0010#J\u0011\u0010$\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b$\u0010%J\r\u0010&\u001a\u00020\t¢\u0006\u0004\b&\u0010'J\u000f\u0010)\u001a\u0004\u0018\u00010(¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u0004\u0018\u00010(¢\u0006\u0004\b+\u0010*R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010%R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b/\u0010-\u001a\u0004\b0\u0010%R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010'R\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b<\u0010-\u001a\u0004\b=\u0010%R\u001a\u0010\r\u001a\u00020\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010AR\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\bB\u0010B\u001a\u0004\bC\u0010DR\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\bE\u0010>\u001a\u0004\bF\u0010GR\u0017\u0010\u0013\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010KR\u0017\u0010\u0014\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bL\u0010-\u001a\u0004\bM\u0010%R\u0017\u0010\u0015\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\bN\u0010B\u001a\u0004\bO\u0010DR\u001a\u0010\u0016\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\bP\u0010-\u001a\u0004\bQ\u0010%R\u001a\u0010\u0017\u001a\u00020\u000e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bR\u0010B\u001a\u0004\bS\u0010DR\u0017\u0010\u0018\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\bT\u0010B\u001a\u0004\bU\u0010DR\u0017\u0010\u0019\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\bV\u0010B\u001a\u0004\bW\u0010DR\u0017\u0010\u001b\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[R\u0017\u0010\u001c\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010-\u001a\u0004\b\\\u0010%R\u0017\u0010\u001e\u001a\u00020\u001d8\u0006¢\u0006\f\n\u0004\b]\u0010^\u001a\u0004\b_\u0010`R\u0014\u0010b\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\ba\u0010'R\u0014\u0010c\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bX\u0010'¨\u0006d"}, d2 = {"Lqu/b;", "LRj/k;", "", "id", "originalSourceId", "Lcom/kakao/talk/drawer/model/a;", "talkMediaAttr", "Lyt/a;", "cloudObjectAttr", "", "bookmarked", "downloadFilename", "Landroid/net/Uri;", "thumbnailUri", "", "drawerId", "", "revision", "Lcom/kakao/talk/drawer/drive/model/CloudSourceType;", "source", "url", "date", "kageToken", "chatId", "contentLogId", "size", "Lcom/kakao/talk/drawer/drive/model/CloudObjectType;", "type", "comment", "Luq/b;", "mimeType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/kakao/talk/drawer/model/a;Lyt/a;ZLjava/lang/String;Landroid/net/Uri;JILcom/kakao/talk/drawer/drive/model/CloudSourceType;Ljava/lang/String;JLjava/lang/String;JJJLcom/kakao/talk/drawer/drive/model/CloudObjectType;Ljava/lang/String;Luq/b;)V", "LPj/c0;", "T", "()LPj/c0;", "h", "()Ljava/lang/String;", "v", "()Z", "Ljava/io/File;", "r", "()Ljava/io/File;", "d", "C", "Ljava/lang/String;", "i", "D", "m", "E", "Lcom/kakao/talk/drawer/model/a;", "p", "()Lcom/kakao/talk/drawer/model/a;", "F", "Lyt/a;", "b", "()Lyt/a;", "G", "Z", "a", "H", "getDownloadFilename", "I", "Landroid/net/Uri;", "l", "()Landroid/net/Uri;", "J", "g", "()J", "K", "n", "()I", "L", "Lcom/kakao/talk/drawer/drive/model/CloudSourceType;", "o", "()Lcom/kakao/talk/drawer/drive/model/CloudSourceType;", "M", "t", "N", "f", "O", "q", "P", "u", "Q", "e", "R", "getSize", "S", "Lcom/kakao/talk/drawer/drive/model/CloudObjectType;", "s", "()Lcom/kakao/talk/drawer/drive/model/CloudObjectType;", "c", "U", "Luq/b;", "getMimeType", "()Luq/b;", "V", "hasThumbnail", "hasHighQuality", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class b implements k {

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public final String id;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public final String originalSourceId;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public final a talkMediaAttr;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public final InterfaceC3338a cloudObjectAttr;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    public final boolean bookmarked;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    public final String downloadFilename;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    public final Uri thumbnailUri;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    public final long drawerId;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    public final int revision;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    public final CloudSourceType source;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    public final String url;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    public final long date;

    /* JADX INFO: renamed from: O, reason: from kotlin metadata */
    public final String kageToken;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    public final long chatId;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    public final long contentLogId;

    /* JADX INFO: renamed from: R, reason: from kotlin metadata */
    public final long size;

    /* JADX INFO: renamed from: S, reason: from kotlin metadata */
    public final CloudObjectType type;

    /* JADX INFO: renamed from: T, reason: from kotlin metadata */
    public final String comment;

    /* JADX INFO: renamed from: U, reason: from kotlin metadata */
    public final EnumC3281b mimeType;

    public b(String str, String str2, a aVar, InterfaceC3338a interfaceC3338a, boolean z, String str3, Uri uri, long j, int i, CloudSourceType cloudSourceType, String str4, long j2, String str5, long j3, long j4, long j5, CloudObjectType cloudObjectType, String str6, EnumC3281b enumC3281b) {
        Intrinsics.j(str, "id");
        Intrinsics.j(str2, "originalSourceId");
        Intrinsics.j(aVar, "talkMediaAttr");
        Intrinsics.j(interfaceC3338a, "cloudObjectAttr");
        Intrinsics.j(str3, "downloadFilename");
        Intrinsics.j(uri, "thumbnailUri");
        Intrinsics.j(cloudSourceType, "source");
        Intrinsics.j(str4, "url");
        Intrinsics.j(str5, "kageToken");
        Intrinsics.j(cloudObjectType, "type");
        Intrinsics.j(str6, "comment");
        Intrinsics.j(enumC3281b, "mimeType");
        this.id = str;
        this.originalSourceId = str2;
        this.talkMediaAttr = aVar;
        this.cloudObjectAttr = interfaceC3338a;
        this.bookmarked = z;
        this.downloadFilename = str3;
        this.thumbnailUri = uri;
        this.drawerId = j;
        this.revision = i;
        this.source = cloudSourceType;
        this.url = str4;
        this.date = j2;
        this.kageToken = str5;
        this.chatId = j3;
        this.contentLogId = j4;
        this.size = j5;
        this.type = cloudObjectType;
        this.comment = str6;
        this.mimeType = enumC3281b;
    }

    public boolean S() {
        return false;
    }

    public c0 T() {
        return c0.PHOTO;
    }

    public boolean V() {
        if (v()) {
            return a1.a(r()) != null;
        }
        String thumbnailUrl = this.cloudObjectAttr.getThumbnailUrl();
        return (thumbnailUrl == null || thumbnailUrl.length() == 0) ? false : true;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final boolean getBookmarked() {
        return this.bookmarked;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final InterfaceC3338a getCloudObjectAttr() {
        return this.cloudObjectAttr;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getComment() {
        return this.comment;
    }

    public final File d() {
        String strK = this.talkMediaAttr.K();
        if (strK == null || StringsKt__StringsKt.z0(strK)) {
            return null;
        }
        return n.t(strK, String.valueOf(getChatId()), this.talkMediaAttr.v().getValue());
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final long getContentLogId() {
        return this.contentLogId;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final long getDate() {
        return this.date;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final long getDrawerId() {
        return this.drawerId;
    }

    public final long getSize() {
        return this.size;
    }

    public String h() {
        return v() ? this.talkMediaAttr.h() : this.cloudObjectAttr.getDownloadUrl();
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public Uri getThumbnailUri() {
        return this.thumbnailUri;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final String getOriginalSourceId() {
        return this.originalSourceId;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final int getRevision() {
        return this.revision;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final CloudSourceType getSource() {
        return this.source;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final a getTalkMediaAttr() {
        return this.talkMediaAttr;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public String getKageToken() {
        return this.kageToken;
    }

    public final File r() {
        String strG = this.talkMediaAttr.G();
        if (strG == null || StringsKt__StringsKt.z0(strG)) {
            return null;
        }
        return n.t(strG, String.valueOf(getChatId()), this.talkMediaAttr.v().getValue());
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final CloudObjectType getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public long getChatId() {
        return this.chatId;
    }

    public final boolean v() {
        return this.source == CloudSourceType.TALK;
    }
}
