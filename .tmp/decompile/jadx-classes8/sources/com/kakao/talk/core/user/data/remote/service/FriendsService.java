package com.kakao.talk.core.user.data.remote.service;

import ZB0.c;
import ZB0.d;
import ZB0.e;
import ZB0.f;
import ZB0.i;
import ZB0.o;
import ZB0.s;
import ZB0.t;
import com.kakao.talk.core.user.data.remote.model.DiffResponse;
import com.kakao.talk.core.user.data.remote.model.FriendByPhoneNumberResponse;
import com.kakao.talk.core.user.data.remote.model.FriendResponse;
import com.kakao.talk.core.user.data.remote.model.FriendsResponse;
import com.kakao.talk.core.user.data.remote.model.InvitationContacts;
import com.kakao.talk.core.user.data.remote.model.RecommendedFriendListResponse;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.JvmField;
import kotlinx.serialization.json.JsonObject;
import ry0.C0709i;
import ry0.C0710j;

/* JADX INFO: compiled from: FriendsService.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@C0709i.c(useDefaultAuthenticator = true)
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u0000 $2\u00020\u0001:\u0001$J\u001a\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0005\u0010\u0006JR\u0010\u000f\u001a\u00020\u00042\b\b\u0001\u0010\u0007\u001a\u00020\u00022\b\b\u0001\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\n\u001a\u00020\b2\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\rH§@¢\u0006\u0004\b\u000f\u0010\u0010JB\u0010\u0016\u001a\u00020\u00152\b\b\u0001\u0010\u0011\u001a\u00020\b2\b\b\u0001\u0010\u0012\u001a\u00020\b2\b\b\u0001\u0010\u0013\u001a\u00020\b2\b\b\u0001\u0010\u0014\u001a\u00020\b2\b\b\u0001\u0010\n\u001a\u00020\bH§@¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00192\b\b\u0001\u0010\u0018\u001a\u00020\bH§@¢\u0006\u0004\b\u001a\u0010\u001bJ6\u0010 \u001a\u00020\u001f2$\b\u0001\u0010\u001e\u001a\u001e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u001cj\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0001`\u001dH§@¢\u0006\u0004\b \u0010!J\u001a\u0010$\u001a\u00020#2\b\b\u0001\u0010\"\u001a\u00020\bH§@¢\u0006\u0004\b$\u0010\u001bJ\u001a\u0010'\u001a\u00020&2\b\b\u0001\u0010%\u001a\u00020\u0002H§@¢\u0006\u0004\b'\u0010\u0006J\u001a\u0010(\u001a\u00020\u00192\b\b\u0001\u0010\u0007\u001a\u00020\u0002H§@¢\u0006\u0004\b(\u0010\u0006J\u001a\u0010)\u001a\u00020\u00192\b\b\u0001\u0010\u0018\u001a\u00020\bH§@¢\u0006\u0004\b)\u0010\u001bJ\u001a\u0010*\u001a\u00020\u00192\b\b\u0001\u0010\u0007\u001a\u00020\u0002H§@¢\u0006\u0004\b*\u0010\u0006J\u001a\u0010-\u001a\u00020,2\b\b\u0001\u0010+\u001a\u00020\bH§@¢\u0006\u0004\b-\u0010\u001bJ0\u00100\u001a\u00020/2\u0014\b\u0001\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0.2\b\b\u0001\u0010+\u001a\u00020\bH§@¢\u0006\u0004\b0\u00101¨\u00062"}, d2 = {"Lcom/kakao/talk/core/user/data/remote/service/FriendsService;", "", "", "id", "Lcom/kakao/talk/core/user/data/remote/model/FriendResponse;", "d", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "userId", "", "pa", "referrer", "accessPermit", "chatId", "", "isRiskAware", "j", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Boolean;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "nickName", "countryIso", "countryCode", "phoneNumber", "Lcom/kakao/talk/core/user/data/remote/model/FriendByPhoneNumberResponse;", "l", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "userIds", "", "f", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "params", "Lcom/kakao/talk/core/user/data/remote/model/DiffResponse;", "e", "(Ljava/util/HashMap;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "query", "Lkotlinx/serialization/json/JsonObject;", "a", "token", "Lcom/kakao/talk/core/user/data/remote/model/FriendsResponse;", "c", "h", "b", "i", "cHeader", "Lcom/kakao/talk/core/user/data/remote/model/RecommendedFriendListResponse;", "g", "", "Lcom/kakao/talk/core/user/data/remote/model/InvitationContacts;", "k", "(Ljava/util/Map;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface FriendsService {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.a;

    @JvmField
    @C0709i.a
    public static final String BASE_URL = "https://" + C0710j.b + "/android/friends/";

    /* JADX INFO: renamed from: com.kakao.talk.core.user.data.remote.service.FriendsService$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: FriendsService.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0001¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/core/user/data/remote/service/FriendsService$a;", "", "<init>", "()V", "", "BASE_URL", "Ljava/lang/String;", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public static final /* synthetic */ Companion a = new Companion();
    }

    /* JADX INFO: compiled from: FriendsService.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class b {
        public static /* synthetic */ Object a(FriendsService friendsService, long j, String str, String str2, String str3, Long l, Boolean bool, Continuation continuation, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: add");
            }
            if ((i & 8) != 0) {
                str3 = null;
            }
            if ((i & 16) != 0) {
                l = null;
            }
            if ((i & 32) != 0) {
                bool = null;
            }
            return friendsService.j(j, str, str2, str3, l, bool, continuation);
        }
    }

    @f("search.json")
    Object a(@t("query") String str, Continuation<? super JsonObject> continuation);

    @o("add_favorite.json")
    @e
    Object b(@c("ids") String str, Continuation<? super Unit> continuation);

    @f("list.json")
    Object c(@t("token") long j, Continuation<? super FriendsResponse> continuation);

    @f("{id}.json")
    Object d(@s("id") long j, Continuation<? super FriendResponse> continuation);

    @o("diff.json")
    @e
    Object e(@d HashMap<String, Object> map, Continuation<? super DiffResponse> continuation);

    @o("delete.json")
    @e
    Object f(@c("ids") String str, Continuation<? super Unit> continuation);

    @f("recommend/list.json")
    Object g(@i("C") String str, Continuation<? super RecommendedFriendListResponse> continuation);

    @o("recommend/remove.json")
    @e
    Object h(@c("id") long j, Continuation<? super Unit> continuation);

    @o("remove_favorite.json")
    @e
    Object i(@c("id") long j, Continuation<? super Unit> continuation);

    @f("add/{userId}.json")
    Object j(@s("userId") long j, @t("pa") String str, @t("referrer") String str2, @t("accessPermit") String str3, @t("chatId") Long l, @t("isRiskAware") Boolean bool, Continuation<? super FriendResponse> continuation);

    @o("validate_invitation_contacts.json")
    @e
    Object k(@d Map<String, String> map, @i("C") String str, Continuation<? super InvitationContacts> continuation);

    @o("add_by_phonenumber.json")
    @e
    Object l(@c("nickname") String str, @c("country_iso") String str2, @c("country_code") String str3, @c("phonenumber") String str4, @c("referrer") String str5, Continuation<? super FriendByPhoneNumberResponse> continuation);
}
