package Lr;

import android.text.TextUtils;
import com.kakao.talk.core.user.data.remote.model.DiffResponse;
import com.kakao.talk.core.user.data.remote.model.FriendByPhoneNumberResponse;
import com.kakao.talk.core.user.data.remote.model.FriendResponse;
import com.kakao.talk.core.user.data.remote.model.PurgeFriendResponse;
import com.kakao.talk.core.user.data.remote.model.SyncResponse;
import com.kakao.talk.core.user.data.remote.model.UploadContactsRequest;
import com.kakao.talk.core.user.data.remote.service.FriendsService;
import com.kakao.talk.core.user.data.remote.service.FriendsUpdateService;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: UserRemoteDataSource.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJF\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\n2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0086@¢\u0006\u0004\b\u0014\u0010\u0015J\u0018\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u000b\u001a\u00020\nH\u0086@¢\u0006\u0004\b\u0017\u0010\u0018J\u0018\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u000b\u001a\u00020\nH\u0086@¢\u0006\u0004\b\u0019\u0010\u0018J\u001e\u0010\u001c\u001a\u00020\u00162\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\n0\u001aH\u0086@¢\u0006\u0004\b\u001c\u0010\u001dJ\u0018\u0010\u001e\u001a\u00020\u00162\u0006\u0010\u000b\u001a\u00020\nH\u0086@¢\u0006\u0004\b\u001e\u0010\u0018J\u001e\u0010\u001f\u001a\u00020\u00162\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\n0\u001aH\u0086@¢\u0006\u0004\b\u001f\u0010\u001dJ\u001e\u0010!\u001a\u00020 2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\n0\u001aH\u0086@¢\u0006\u0004\b!\u0010\u001dJ\"\u0010%\u001a\u00020\u00162\b\u0010\"\u001a\u0004\u0018\u00010\f2\u0006\u0010$\u001a\u00020#H\u0086@¢\u0006\u0004\b%\u0010&J\"\u0010)\u001a\u00020(2\b\u0010\"\u001a\u0004\u0018\u00010\f2\u0006\u0010'\u001a\u00020\nH\u0086@¢\u0006\u0004\b)\u0010*J4\u0010/\u001a\u00020.2\"\u0010-\u001a\u001e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00010+j\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0001`,H\u0086@¢\u0006\u0004\b/\u00100J\u001e\u00103\u001a\u00020\u00162\f\u00102\u001a\b\u0012\u0004\u0012\u00020\n01H\u0086@¢\u0006\u0004\b3\u00104J8\u0010:\u001a\u0002092\u0006\u00105\u001a\u00020\f2\u0006\u00106\u001a\u00020\f2\u0006\u00107\u001a\u00020\f2\u0006\u00108\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\fH\u0086@¢\u0006\u0004\b:\u0010;R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010<R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010=R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010>¨\u0006?"}, d2 = {"LLr/a;", "", "Lcom/kakao/talk/core/user/data/remote/service/FriendsService;", "friendApi", "LNr/a;", "friendApiV2", "Lcom/kakao/talk/core/user/data/remote/service/FriendsUpdateService;", "friendUpdateApi", "<init>", "(Lcom/kakao/talk/core/user/data/remote/service/FriendsService;LNr/a;Lcom/kakao/talk/core/user/data/remote/service/FriendsUpdateService;)V", "", "userId", "", "pa", "referrer", "accessPermit", "chatId", "", "isRiskAware", "Lcom/kakao/talk/core/user/data/remote/model/FriendResponse;", "c", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Boolean;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "b", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "i", "", "userIds", "g", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "k", "f", "Lcom/kakao/talk/core/user/data/remote/model/PurgeFriendResponse;", "h", "priorityLevel", "Lcom/kakao/talk/core/user/data/remote/model/UploadContactsRequest;", "param", "l", "(Ljava/lang/String;Lcom/kakao/talk/core/user/data/remote/model/UploadContactsRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "since", "Lcom/kakao/talk/core/user/data/remote/model/SyncResponse;", "j", "(Ljava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "params", "Lcom/kakao/talk/core/user/data/remote/model/DiffResponse;", "e", "(Ljava/util/HashMap;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "deactivatedFriends", "d", "(Ljava/util/Set;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "friendName", "iso", "countryCode", "phoneNumber", "Lcom/kakao/talk/core/user/data/remote/model/FriendByPhoneNumberResponse;", "a", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/kakao/talk/core/user/data/remote/service/FriendsService;", "LNr/a;", "Lcom/kakao/talk/core/user/data/remote/service/FriendsUpdateService;", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final FriendsService friendApi;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Nr.a friendApiV2;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final FriendsUpdateService friendUpdateApi;

    public a(FriendsService friendsService, Nr.a aVar, FriendsUpdateService friendsUpdateService) {
        Intrinsics.j(friendsService, "friendApi");
        Intrinsics.j(aVar, "friendApiV2");
        Intrinsics.j(friendsUpdateService, "friendUpdateApi");
        this.friendApi = friendsService;
        this.friendApiV2 = aVar;
        this.friendUpdateApi = friendsUpdateService;
    }

    public final Object a(String str, String str2, String str3, String str4, String str5, Continuation<? super FriendByPhoneNumberResponse> continuation) {
        return this.friendApi.l(str, str2, str3, str4, str5, continuation);
    }

    public final Object b(long j, Continuation<? super Unit> continuation) {
        HashSet hashSet = new HashSet();
        hashSet.add(Boxing.e(j));
        Object objB = this.friendApi.b("[" + TextUtils.join(",", hashSet) + "]", continuation);
        return objB == rx0.a.f() ? objB : Unit.a;
    }

    public final Object c(long j, String str, String str2, String str3, Long l, Boolean bool, Continuation<? super FriendResponse> continuation) {
        FriendsService friendsService = this.friendApi;
        if (l == null || l.longValue() <= 0) {
            l = null;
        }
        return friendsService.j(j, str, str2, str3, l, bool, continuation);
    }

    public final Object d(Set<Long> set, Continuation<? super Unit> continuation) {
        Object objF = this.friendApi.f("[" + TextUtils.join(",", set) + "]", continuation);
        return objF == rx0.a.f() ? objF : Unit.a;
    }

    public final Object e(HashMap<String, Object> map, Continuation<? super DiffResponse> continuation) {
        return this.friendApi.e(map, continuation);
    }

    public final Object f(List<Long> list, Continuation<? super Unit> continuation) {
        Object objB = this.friendApiV2.b("[" + TextUtils.join(",", list) + "]", continuation);
        return objB == rx0.a.f() ? objB : Unit.a;
    }

    public final Object g(List<Long> list, Continuation<? super Unit> continuation) {
        Object objF = this.friendApiV2.f("[" + TextUtils.join(",", list) + "]", continuation);
        return objF == rx0.a.f() ? objF : Unit.a;
    }

    public final Object h(List<Long> list, Continuation<? super PurgeFriendResponse> continuation) {
        return this.friendApiV2.e("[" + TextUtils.join(",", list) + "]", continuation);
    }

    public final Object i(long j, Continuation<? super Unit> continuation) {
        Object objI = this.friendApi.i(j, continuation);
        return objI == rx0.a.f() ? objI : Unit.a;
    }

    public final Object j(String str, long j, Continuation<? super SyncResponse> continuation) {
        return this.friendApiV2.d(str, j, continuation);
    }

    public final Object k(long j, Continuation<? super Unit> continuation) {
        Object objC = this.friendApiV2.c(j, continuation);
        return objC == rx0.a.f() ? objC : Unit.a;
    }

    public final Object l(String str, UploadContactsRequest uploadContactsRequest, Continuation<? super Unit> continuation) {
        Object objA = this.friendApiV2.a(str, uploadContactsRequest, continuation);
        return objA == rx0.a.f() ? objA : Unit.a;
    }
}
