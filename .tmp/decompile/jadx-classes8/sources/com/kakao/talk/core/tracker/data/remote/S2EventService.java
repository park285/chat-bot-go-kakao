package com.kakao.talk.core.tracker.data.remote;

import ZB0.a;
import ZB0.o;
import com.kakao.talk.core.tracker.data.model.S2EventRequest;
import com.kakao.talk.core.tracker.data.model.S2EventResponse;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.JvmField;
import ry0.C0709i;
import ry0.C0710j;

/* JADX INFO: compiled from: S2EventService.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@C0709i.c(useCHeader = false, useKakaoHeader = true)
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\ba\u0018\u0000 \u00052\u00020\u0001:\u0001\u0005J\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/core/tracker/data/remote/S2EventService;", "", "Lcom/kakao/talk/core/tracker/data/model/S2EventRequest;", "s2Event", "Lcom/kakao/talk/core/tracker/data/model/S2EventResponse;", "a", "(Lcom/kakao/talk/core/tracker/data/model/S2EventRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface S2EventService {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.a;

    @JvmField
    @C0709i.a
    public static final String BASE_URL = "https://" + C0710j.b + "/";

    /* JADX INFO: renamed from: com.kakao.talk.core.tracker.data.remote.S2EventService$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: S2EventService.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0001¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/core/tracker/data/remote/S2EventService$a;", "", "<init>", "()V", "", "BASE_URL", "Ljava/lang/String;", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public static final /* synthetic */ Companion a = new Companion();
    }

    @o("android/s2event/publish")
    Object a(@a S2EventRequest s2EventRequest, Continuation<? super S2EventResponse> continuation);
}
