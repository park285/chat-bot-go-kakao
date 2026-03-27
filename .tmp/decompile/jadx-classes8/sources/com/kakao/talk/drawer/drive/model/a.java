package com.kakao.talk.drawer.drive.model;

import Pj.c0;
import Rj.k;
import android.net.Uri;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import yt.EnumC3339b;

/* JADX INFO: compiled from: CloudObject.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0018\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u001e\u001a\u00020\u00198\u0016X\u0096D¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010\"\u001a\u00020\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\u000bR\u001a\u0010(\u001a\u00020#8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u001a\u0010.\u001a\u00020)8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u0014\u00100\u001a\u00020#8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b/\u0010'¨\u00061"}, d2 = {"Lcom/kakao/talk/drawer/drive/model/a;", "LRj/k;", "Lcom/kakao/talk/drawer/drive/model/CloudFile;", "cloudFile", "<init>", "(Lcom/kakao/talk/drawer/drive/model/CloudFile;)V", "LPj/c0;", "T", "()LPj/c0;", "", "h", "()Ljava/lang/String;", "", "w", "()I", "C", "Lcom/kakao/talk/drawer/drive/model/CloudFile;", "a", "()Lcom/kakao/talk/drawer/drive/model/CloudFile;", "Lcom/kakao/talk/drawer/drive/model/CloudDownloadInfo;", "D", "Lcom/kakao/talk/drawer/drive/model/CloudDownloadInfo;", "b", "()Lcom/kakao/talk/drawer/drive/model/CloudDownloadInfo;", "downloadInfo", "", "E", "J", "u", "()J", "chatId", "F", "Ljava/lang/String;", "q", "kageToken", "", "G", "Z", "V", "()Z", "hasThumbnail", "Landroid/net/Uri;", "H", "Landroid/net/Uri;", "l", "()Landroid/net/Uri;", "thumbnailUri", "S", "hasHighQuality", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class a implements k {

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public final CloudFile cloudFile;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public final CloudDownloadInfo downloadInfo;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public final long chatId;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public final String kageToken;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    public final boolean hasThumbnail;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    public final Uri thumbnailUri;

    public a(CloudFile cloudFile) {
        Uri uri;
        String str;
        Intrinsics.j(cloudFile, "cloudFile");
        this.cloudFile = cloudFile;
        CloudDownloadInfo cloudDownloadInfoA = CloudDownloadInfo.INSTANCE.a(cloudFile, EnumC3339b.Viewer);
        this.downloadInfo = cloudDownloadInfoA;
        this.chatId = -1L;
        this.kageToken = cloudDownloadInfoA.getKageToken();
        String thumbnailUrl = cloudFile.getFile().getThumbnailUrl();
        this.hasThumbnail = !(thumbnailUrl == null || thumbnailUrl.length() == 0);
        if (getHasThumbnail()) {
            uri = Uri.parse(cloudFile.getFile().getThumbnailUrl());
            str = "parse(...)";
        } else {
            uri = Uri.EMPTY;
            str = "EMPTY";
        }
        Intrinsics.i(uri, str);
        this.thumbnailUri = uri;
    }

    public boolean S() {
        String kageTokenHq = this.cloudFile.getFile().getKageTokenHq();
        if (kageTokenHq != null && !StringsKt__StringsKt.z0(kageTokenHq)) {
            return true;
        }
        String urlHq = this.cloudFile.getFile().getUrlHq();
        return (urlHq == null || StringsKt__StringsKt.z0(urlHq)) ? false : true;
    }

    public c0 T() {
        return this.cloudFile.M() ? c0.PHOTO : c0.VIDEO;
    }

    /* JADX INFO: renamed from: V, reason: from getter */
    public boolean getHasThumbnail() {
        return this.hasThumbnail;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final CloudFile getCloudFile() {
        return this.cloudFile;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final CloudDownloadInfo getDownloadInfo() {
        return this.downloadInfo;
    }

    public String h() {
        return this.downloadInfo.getDownloadUrl();
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public Uri getThumbnailUri() {
        return this.thumbnailUri;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public String getKageToken() {
        return this.kageToken;
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public long getChatId() {
        return this.chatId;
    }

    public final int w() {
        if (this.cloudFile.getFile().getDuration() > 0) {
            return (int) (this.cloudFile.getFile().getDuration() / ((long) 1000));
        }
        return 0;
    }
}
