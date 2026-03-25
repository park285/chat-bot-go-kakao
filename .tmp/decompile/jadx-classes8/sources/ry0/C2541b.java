package ry0;

import com.kakao.talk.db.model.Friend;
import kotlin.Metadata;

/* JADX INFO: renamed from: gs.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FriendExtension.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/kakao/talk/db/model/Friend;", "", "a", "(Lcom/kakao/talk/db/model/Friend;)Z", "app_realRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class C2541b {
    public static final boolean a(Friend friend) {
        return (friend == null || !friend.E0()) && friend != null && (friend.M0() || friend.u());
    }
}
