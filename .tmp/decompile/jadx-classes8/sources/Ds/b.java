package Ds;

import WL.C1;
import WL.U0;
import com.kakao.talk.activity.d;
import com.kakao.talk.drawer.drive.model.CloudFolderPath;
import com.kakao.talk.media.pickimage.l;
import com.kakao.talk.media.pickimage.q;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: IDrawerImagePicker.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\bf\u0018\u00002\u00020\u0001J7\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\r\u0010\u000eJ3\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\n2\u001a\u0010\u0014\u001a\u0016\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011\u0012\u0004\u0012\u00020\u00130\u0010H&¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\f2\b\u0010\u0018\u001a\u0004\u0018\u00010\nH&¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"LDs/b;", "", "Lcom/kakao/talk/activity/d;", "activity", "LWL/U0;", "mediaItemRepository", "LWL/C1;", "multiImagePickerView", "Lcom/kakao/talk/media/pickimage/l;", "multiImagePickerConfig", "", "referrerInfoForTracker", "Lcom/kakao/talk/media/pickimage/q;", "c", "(Lcom/kakao/talk/activity/d;LWL/U0;LWL/C1;Lcom/kakao/talk/media/pickimage/l;Ljava/lang/String;)Lcom/kakao/talk/media/pickimage/q;", "currentFolderId", "Lkotlin/Function1;", "", "Lcom/kakao/talk/drawer/drive/model/CloudFolderPath;", "", "callback", "b", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "controller", "parentFolderId", "a", "(Lcom/kakao/talk/media/pickimage/q;Ljava/lang/String;)V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface b {
    void a(q controller, String parentFolderId);

    void b(String currentFolderId, Function1<? super List<CloudFolderPath>, Unit> callback);

    q c(d activity, U0 mediaItemRepository, C1 multiImagePickerView, l multiImagePickerConfig, String referrerInfoForTracker);
}
