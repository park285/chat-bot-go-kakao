package uy0;

import android.net.Uri;
import androidx.fragment.app.FragmentActivity;
import com.kakao.talk.drawer.model.b;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import zs.a;

/* JADX INFO: compiled from: DummyFileWithAudioDownloader.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0003¨\u0006\u0016"}, d2 = {"LAs/o;", "Lzs/a;", "<init>", "()V", "Lcom/kakao/talk/drawer/model/b;", "item", "", "isPaid", "isWarehouseChat", "Lkotlin/Pair;", "Landroid/net/Uri;", "", "a", "(Lcom/kakao/talk/drawer/model/b;ZZ)Lkotlin/Pair;", "Landroidx/fragment/app/FragmentActivity;", "activity", "Lzs/a$a;", "downloadInfo", "", "b", "(Landroidx/fragment/app/FragmentActivity;Lzs/a$a;)V", "destroy", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class o implements a {
    public static final o C = new o();

    @Override // zs.a
    public Pair<Uri, String> a(b item, boolean isPaid, boolean isWarehouseChat) {
        Intrinsics.j(item, "item");
        throw new UnsupportedOperationException("DummyFileWithAudioDownloader does not support getUriWithName() method.");
    }

    @Override // zs.a
    public void b(FragmentActivity activity, a.C0518a downloadInfo) {
        Intrinsics.j(activity, "activity");
        Intrinsics.j(downloadInfo, "downloadInfo");
    }

    @Override // zs.a
    public void destroy() {
    }
}
