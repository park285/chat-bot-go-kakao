package qq;

import com.kakao.talk.core.loco.model.proto.LocoGetConf;
import com.kakao.talk.core.loco.model.proto.LocoGetConfStore;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: LocoGetConfDataSource.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b`\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J \u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H¦@¢\u0006\u0004\b\b\u0010\tJ(\u0010\r\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\fH¦@¢\u0006\u0004\b\r\u0010\u000eJ \u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\fH¦@¢\u0006\u0004\b\u000f\u0010\u0010J\u0018\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0003H¦@¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lqq/c;", "Lqq/b;", "Lcom/kakao/talk/core/loco/model/proto/LocoGetConfStore;", "", "mccmnc", "Lcom/kakao/talk/core/loco/model/proto/LocoGetConf;", "value", "", "f", "(Ljava/lang/String;Lcom/kakao/talk/core/loco/model/proto/LocoGetConf;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "isIpV6", "", "a", "(Ljava/lang/String;ZILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "e", "(Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "b", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface c extends b<LocoGetConfStore> {
    Object a(String str, boolean z, int i, Continuation<? super Unit> continuation);

    Object b(String str, Continuation<? super Unit> continuation);

    Object e(String str, int i, Continuation<? super Unit> continuation);

    Object f(String str, LocoGetConf locoGetConf, Continuation<? super Unit> continuation);
}
