package Es;

import android.content.Context;
import android.content.Intent;
import com.kakao.talk.drawer.model.share.DriveShareInfo;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import ry0.C0679p;

/* JADX INFO: compiled from: IDriveShareManager.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J/\u0010\t\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H&¢\u0006\u0004\b\t\u0010\nJ6\u0010\u0013\u001a\u00020\u00122\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H¦@¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"LEs/c;", "", "Landroid/content/Context;", "context", "", "Lcom/kakao/talk/drawer/model/share/DriveShareInfo;", "shareInfoList", "Landroid/content/Intent;", "driveTextForwardIntent", "b", "(Landroid/content/Context;Ljava/util/List;Landroid/content/Intent;)Landroid/content/Intent;", "shareList", "", "chatRoomId", "", "chatRoomType", "LFp/p$a;", "completeListener", "", "a", "(Ljava/util/List;JLjava/lang/String;LFp/p$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface c {
    Object a(List<DriveShareInfo> list, long j, String str, C0679p.a aVar, Continuation<? super Unit> continuation);

    Intent b(Context context, List<DriveShareInfo> shareInfoList, Intent driveTextForwardIntent);
}
