package Iq;

import ZB0.l;
import ZB0.o;
import ZB0.q;
import ZB0.s;
import com.kakao.talk.core.net.kage.UploadResult;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import okhttp3.k;

/* JADX INFO: compiled from: KageApi.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001J0\u0010\b\u001a\u00020\u00072\b\b\u0001\u0010\u0003\u001a\u00020\u00022\u0014\b\u0001\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u0004\"\u00020\u0005H§@¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"LIq/e;", "", "", "config", "", "Lokhttp3/k$c;", "parts", "Lcom/kakao/talk/core/net/kage/UploadResult;", "a", "(Ljava/lang/String;[Lokhttp3/k$c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface e {
    @l
    @o("/up/{config}/")
    Object a(@s("config") String str, @q k.c[] cVarArr, Continuation<? super UploadResult> continuation);
}
