package ry0;

import com.kakao.talk.db.model.Friend;
import jp.C2844b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: renamed from: hp.p0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChatRoomExt.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lhp/t;", "", "chatRoomSortOrder", "", "a", "(Lhp/t;I)Z", "app_realRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C2717p0 {
    public static final boolean a(C2730t c2730t, int i) {
        Intrinsics.j(c2730t, "<this>");
        if (i == 3) {
            if (C2844b.l(c2730t.y1()) && c2730t.d2()) {
                return true;
            }
            if (!C2844b.l(c2730t.y1())) {
                Friend friendN = C2844b.p(c2730t.y1()) ? c2730t.U0().n(Long.valueOf(c2730t.getLinkId())) : c2730t.U0().m();
                if (friendN != null && friendN.getIsFavorite() && !C2844b.u(c2730t.y1())) {
                    return true;
                }
            }
        }
        return false;
    }
}
