package qu;

import com.kakao.talk.drawer.drive.model.CloudFile;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FaceGroupGalleryMedia.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lqu/b;", "Lcom/kakao/talk/drawer/drive/model/CloudFile;", "a", "(Lqu/b;)Lcom/kakao/talk/drawer/drive/model/CloudFile;", "app_realRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class c {
    public static final CloudFile a(b bVar) {
        Intrinsics.j(bVar, "<this>");
        return new CloudFile(bVar.getCloudObjectAttr().getFile(), bVar.getCloudObjectAttr().getCreatedAt(), bVar.getCloudObjectAttr().getUpdatedAt(), bVar.getDrawerId(), 0, bVar.getCloudObjectAttr().getId(), null, bVar.getType(), bVar.getCloudObjectAttr().getName(), bVar.getBookmarked(), null, bVar.getOriginalSourceId(), bVar.getCloudObjectAttr().getSource(), "", null, null, null, 115792, null);
    }
}
