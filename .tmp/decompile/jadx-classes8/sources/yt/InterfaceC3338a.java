package yt;

import com.kakao.talk.drawer.drive.model.CloudFileInfo;
import com.kakao.talk.drawer.drive.model.CloudSourceType;
import kotlin.Metadata;

/* JADX INFO: renamed from: yt.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CacheableCloudObjectAttributes.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\n\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00058&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00020\u00058&X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007R\u0016\u0010\f\u001a\u0004\u0018\u00010\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0004R\u0014\u0010\u0010\u001a\u00020\r8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0014\u001a\u00020\u00118&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00118&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0013R\u0016\u0010\u0018\u001a\u0004\u0018\u00010\u00058&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0007R\u0016\u0010\u001a\u001a\u0004\u0018\u00010\u00058&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0007¨\u0006\u001b"}, d2 = {"Lyt/a;", "", "Lcom/kakao/talk/drawer/drive/model/CloudSourceType;", "j", "()Lcom/kakao/talk/drawer/drive/model/CloudSourceType;", "", "getId", "()Ljava/lang/String;", "id", "getName", "name", "c", "source", "Lcom/kakao/talk/drawer/drive/model/CloudFileInfo;", "l", "()Lcom/kakao/talk/drawer/drive/model/CloudFileInfo;", "file", "", "e", "()J", "createdAt", "a", "updatedAt", "getThumbnailUrl", "thumbnailUrl", "k", "downloadUrl", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface InterfaceC3338a {
    long a();

    CloudSourceType c();

    long e();

    String getId();

    String getName();

    String getThumbnailUrl();

    CloudSourceType j();

    String k();

    CloudFileInfo l();
}
