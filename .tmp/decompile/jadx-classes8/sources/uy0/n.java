package uy0;

import Es.c;
import android.content.Context;
import android.content.Intent;
import com.kakao.talk.drawer.model.share.DriveShareInfo;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import ry0.C0679p;

/* JADX INFO: compiled from: DummyDriveShare.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ6\u0010\u0015\u001a\u00020\u00142\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0096@¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"LAs/n;", "LEs/c;", "<init>", "()V", "Landroid/content/Context;", "context", "", "Lcom/kakao/talk/drawer/model/share/DriveShareInfo;", "shareInfoList", "Landroid/content/Intent;", "driveTextForwardIntent", "b", "(Landroid/content/Context;Ljava/util/List;Landroid/content/Intent;)Landroid/content/Intent;", "shareList", "", "chatRoomId", "", "chatRoomType", "LFp/p$a;", "completeListener", "", "a", "(Ljava/util/List;JLjava/lang/String;LFp/p$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class n implements c {
    public static final n a = new n();

    @Override // Es.c
    public Object a(List<DriveShareInfo> list, long j, String str, C0679p.a aVar, Continuation<? super Unit> continuation) {
        return Unit.a;
    }

    @Override // Es.c
    public Intent b(Context context, List<DriveShareInfo> shareInfoList, Intent driveTextForwardIntent) {
        Intrinsics.j(context, "context");
        Intrinsics.j(shareInfoList, "shareInfoList");
        return new Intent();
    }
}
