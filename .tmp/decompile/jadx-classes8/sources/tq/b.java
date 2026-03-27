package tq;

import c3.z;
import com.kakao.talk.core.loco.model.proto.LocoGetConfStore;
import java.io.InputStream;
import java.io.OutputStream;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LocoGetConfStoreSerializer.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\bÀ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0096@¢\u0006\u0004\b\u0007\u0010\bJ \u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0096@¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Ltq/b;", "Lc3/z;", "Lcom/kakao/talk/core/loco/model/proto/LocoGetConfStore;", "<init>", "()V", "Ljava/io/InputStream;", "input", "c", "(Ljava/io/InputStream;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "t", "Ljava/io/OutputStream;", "output", "", "e", "(Lcom/kakao/talk/core/loco/model/proto/LocoGetConfStore;Ljava/io/OutputStream;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "d", "()Lcom/kakao/talk/core/loco/model/proto/LocoGetConfStore;", "defaultValue", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class b implements z<LocoGetConfStore> {
    public static final b a = new b();

    public Object c(InputStream inputStream, Continuation<? super LocoGetConfStore> continuation) {
        try {
            LocoGetConfStore from = LocoGetConfStore.parseFrom(inputStream);
            Intrinsics.g(from);
            return from;
        } catch (Exception unused) {
            return a();
        }
    }

    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public LocoGetConfStore a() {
        LocoGetConfStore defaultInstance = LocoGetConfStore.getDefaultInstance();
        Intrinsics.i(defaultInstance, "getDefaultInstance(...)");
        return defaultInstance;
    }

    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public Object b(LocoGetConfStore locoGetConfStore, OutputStream outputStream, Continuation<? super Unit> continuation) {
        locoGetConfStore.writeTo(outputStream);
        return Unit.a;
    }
}
