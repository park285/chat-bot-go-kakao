package Nr;

import ZB0.c;
import ZB0.e;
import ZB0.f;
import ZB0.i;
import ZB0.o;
import ZB0.t;
import com.kakao.talk.core.user.data.remote.model.PurgeFriendResponse;
import com.kakao.talk.core.user.data.remote.model.SyncResponse;
import com.kakao.talk.core.user.data.remote.model.UploadContactsRequest;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: FriendsServiceV2.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J&\u0010\u0007\u001a\u00020\u00062\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u0004H§@¢\u0006\u0004\b\u0007\u0010\bJ&\u0010\f\u001a\u00020\u000b2\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0001\u0010\n\u001a\u00020\tH§@¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u00062\b\b\u0001\u0010\u000e\u001a\u00020\u0002H§@¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\u00062\b\b\u0001\u0010\u0011\u001a\u00020\tH§@¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0014\u001a\u00020\u00062\b\b\u0001\u0010\u000e\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0014\u0010\u0010J\u001a\u0010\u0016\u001a\u00020\u00152\b\b\u0001\u0010\u000e\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0016\u0010\u0010¨\u0006\u0017"}, d2 = {"LNr/a;", "", "", "priorityLevel", "Lcom/kakao/talk/core/user/data/remote/model/UploadContactsRequest;", "request", "", "a", "(Ljava/lang/String;Lcom/kakao/talk/core/user/data/remote/model/UploadContactsRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "since", "Lcom/kakao/talk/core/user/data/remote/model/SyncResponse;", "d", "(Ljava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "userIds", "f", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "userId", "c", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "b", "Lcom/kakao/talk/core/user/data/remote/model/PurgeFriendResponse;", "e", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface a {
    @o("talk/friends/contacts/upload")
    Object a(@i("talk-priority-level") String str, @ZB0.a UploadContactsRequest uploadContactsRequest, Continuation<? super Unit> continuation);

    @o("talk/friends/hide_feed.json")
    @e
    Object b(@c("ids") String str, Continuation<? super Unit> continuation);

    @o("talk/friends/unhide.json")
    @e
    Object c(@c("id") long j, Continuation<? super Unit> continuation);

    @f("talk/friends/sync")
    Object d(@i("talk-priority-level") String str, @t("since") long j, Continuation<? super SyncResponse> continuation);

    @o("talk/friends/purge.json")
    @e
    Object e(@c("ids") String str, Continuation<? super PurgeFriendResponse> continuation);

    @o("talk/friends/hide.json")
    @e
    Object f(@c("ids") String str, Continuation<? super Unit> continuation);
}
