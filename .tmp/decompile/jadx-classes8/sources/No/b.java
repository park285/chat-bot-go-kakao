package No;

import com.kakao.talk.chatbot.model.ChatBotGuideModelResponse;
import com.kakao.talk.chatbot.model.ChatBotModel;
import com.kakao.talk.chatbot.model.ChatBotRankingResponse;
import com.kakao.talk.chatbot.model.CheckSecureImageResponseModel;
import com.kakao.talk.chatbot.model.Request;
import com.kakao.talk.chatbot.model.Response;
import com.kakao.talk.net.retrofit.service.c;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import sT.g;

/* JADX INFO: compiled from: ChatBotRepository.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\n\u0010\u000bJ,\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u00042\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\fH\u0086@¢\u0006\u0004\b\u0011\u0010\u0012J \u0010\u0013\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u0013\u0010\u0014J\u0018\u0010\u0016\u001a\u00020\u00152\u0006\u0010\r\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u0016\u0010\u0017J\u001e\u0010\u001a\u001a\u00020\u00192\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00040\bH\u0086@¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u001cH\u0086@¢\u0006\u0004\b\u001d\u0010\u001eJ\u0018\u0010!\u001a\u00020 2\u0006\u0010\u001f\u001a\u00020\fH\u0086@¢\u0006\u0004\b!\u0010\"J \u0010%\u001a\u00020 2\u0006\u0010\u001f\u001a\u00020\f2\u0006\u0010$\u001a\u00020#H\u0086@¢\u0006\u0004\b%\u0010&R\u0014\u0010)\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010(R\u0014\u0010,\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010+¨\u0006-"}, d2 = {"LNo/b;", "", "<init>", "()V", "", "chatId", "", "isHost", "", "Lcom/kakao/talk/chatbot/model/ChatBotModel;", "c", "(JZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "chatBotProfileId", "chatRoomId", "referer", "", "f", "(Ljava/lang/String;JLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "h", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/kakao/talk/chatbot/model/ChatBotGuideModelResponse;", "b", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "chatBots", "Lcom/kakao/talk/chatbot/model/AiChatBotRecommendedUtterance$Response;", "e", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/kakao/talk/chatbot/model/ChatBotRankingResponse;", "d", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "puid", "Lcom/kakao/talk/chatbot/model/CheckSecureImageResponseModel;", "a", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "size", "i", "(Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/kakao/talk/net/retrofit/service/b;", "Lcom/kakao/talk/net/retrofit/service/b;", "chatBotApi", "Lcom/kakao/talk/net/retrofit/service/c;", "Lcom/kakao/talk/net/retrofit/service/c;", "chatBotUtilApi", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class b {
    public static final b a = new b();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final com.kakao.talk.net.retrofit.service.b chatBotApi = g.s();

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final c chatBotUtilApi = g.t();

    public static /* synthetic */ Object g(b bVar, String str, long j, String str2, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = null;
        }
        return bVar.f(str, j, str2, continuation);
    }

    public final Object a(String str, Continuation<? super CheckSecureImageResponseModel> continuation) {
        return chatBotUtilApi.d(str, continuation);
    }

    public final Object b(long j, Continuation<? super ChatBotGuideModelResponse> continuation) {
        return chatBotUtilApi.e(j, continuation);
    }

    public final Object c(long j, boolean z, Continuation<? super List<ChatBotModel>> continuation) {
        return chatBotApi.a(j, z, continuation);
    }

    public final Object d(Continuation<? super ChatBotRankingResponse> continuation) {
        return chatBotUtilApi.b(continuation);
    }

    public final Object e(List<Long> list, Continuation<? super Response> continuation) {
        return chatBotUtilApi.a(new Request(list), continuation);
    }

    public final Object f(String str, long j, String str2, Continuation<? super Unit> continuation) {
        Object objB = chatBotApi.b(str, j, str2, continuation);
        return objB == rx0.a.f() ? objB : Unit.a;
    }

    public final Object h(long j, long j2, Continuation<? super Unit> continuation) {
        Object objC = chatBotApi.c(j, j2, continuation);
        return objC == rx0.a.f() ? objC : Unit.a;
    }

    public final Object i(String str, int i, Continuation<? super CheckSecureImageResponseModel> continuation) {
        return chatBotUtilApi.c(str, i, continuation);
    }
}
