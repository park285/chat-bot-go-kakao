package hr;

import com.kakao.talk.core.loco.model.proto.LocoGetConf;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: renamed from: hr.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: S2EventRemoteDataSource.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lhr/a;", "", "<init>", "()V", "Lcom/kakao/talk/core/tracker/data/model/S2EventRequest;", "s2Event", "Lcom/kakao/talk/core/tracker/data/model/S2EventResponse;", "a", "(Lcom/kakao/talk/core/tracker/data/model/S2EventRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C2745a {

    /* JADX INFO: renamed from: hr.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: S2EventRemoteDataSource.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.tracker.data.remote.S2EventRemoteDataSource", f = "S2EventRemoteDataSource.kt", l = {LocoGetConf.TrailerInfo.VIDEO_TRANSCODING_RESOLUTION_FIELD_NUMBER}, m = "publishS2Event")
    public static final class C0412a extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public C0412a(Continuation<? super C0412a> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            return C2745a.this.a(null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(com.kakao.talk.core.tracker.data.model.S2EventRequest r5, kotlin.coroutines.Continuation<? super com.kakao.talk.core.tracker.data.model.S2EventResponse> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof hr.C2745a.C0412a
            if (r0 == 0) goto L13
            r0 = r6
            hr.a$a r0 = (hr.C2745a.C0412a) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            hr.a$a r0 = new hr.a$a
            r0.<init>(r6)
        L18:
            java.lang.Object r4 = r0.C
            java.lang.Object r6 = rx0.a.f()
            int r1 = r0.E
            r2 = 1
            if (r1 == 0) goto L31
            if (r1 != r2) goto L29
            kotlin.ResultKt.b(r4)
            goto L47
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            kotlin.ResultKt.b(r4)
            Gq.i r4 = ry0.C0709i.a
            java.lang.Class<com.kakao.talk.core.tracker.data.remote.S2EventService> r1 = com.kakao.talk.core.tracker.data.remote.S2EventService.class
            java.lang.Object r4 = r4.i(r1)
            com.kakao.talk.core.tracker.data.remote.S2EventService r4 = (com.kakao.talk.core.tracker.data.remote.S2EventService) r4
            r0.E = r2
            java.lang.Object r4 = r4.a(r5, r0)
            if (r4 != r6) goto L47
            return r6
        L47:
            com.kakao.talk.core.tracker.data.model.S2EventResponse r4 = (com.kakao.talk.core.tracker.data.model.S2EventResponse) r4
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: hr.C2745a.a(com.kakao.talk.core.tracker.data.model.S2EventRequest, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
