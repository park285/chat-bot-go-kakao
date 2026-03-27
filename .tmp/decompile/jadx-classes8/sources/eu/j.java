package eu;

import Yt.ExpiringMediaFileItem;
import Yt.ExpiringMediaVideoItem;
import android.net.Uri;
import eu.h;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ExpiringMediaUiState.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0006\u001a\u00020\u0005*\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"LYt/i;", "Leu/h$b;", "b", "(LYt/i;)Leu/h$b;", "LYt/e;", "Leu/h$a;", "a", "(LYt/e;)Leu/h$a;", "app_realRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class j {
    public static final h.File a(ExpiringMediaFileItem expiringMediaFileItem) {
        Intrinsics.j(expiringMediaFileItem, "<this>");
        boolean zD = expiringMediaFileItem.d();
        return new h.File(expiringMediaFileItem.e() || zD, zD, fu.j.a.h(expiringMediaFileItem), expiringMediaFileItem.i(), expiringMediaFileItem.j(), expiringMediaFileItem.getSize(), expiringMediaFileItem.getChatLog());
    }

    public static final h.Thumbnail b(Yt.i iVar) {
        Intrinsics.j(iVar, "<this>");
        ExpiringMediaVideoItem expiringMediaVideoItem = iVar instanceof ExpiringMediaVideoItem ? (ExpiringMediaVideoItem) iVar : null;
        int iK = expiringMediaVideoItem != null ? expiringMediaVideoItem.k() : 0;
        boolean zD = iVar.d();
        Uri uriG = zD ? Uri.EMPTY : iVar.g();
        Intrinsics.g(uriG);
        return new h.Thumbnail(uriG, iVar instanceof ExpiringMediaVideoItem, iVar.e() || zD, zD, iVar.b(), iK, iVar.f());
    }
}
