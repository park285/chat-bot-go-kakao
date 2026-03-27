package Lo;

import com.kakao.talk.core.loco.model.proto.LocoGetConf;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: ChatBotRankingDao.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u001e\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0097@¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0005H§@¢\u0006\u0004\b\b\u0010\tJ\u001e\u0010\n\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H§@¢\u0006\u0004\b\n\u0010\u0007J\u001b\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u000bH'¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"LLo/x;", "", "", "LLo/A;", "rankings", "", "c", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "b", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "d", "Luy0/g;", "a", "()Luy0/g;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface x {

    /* JADX INFO: compiled from: ChatBotRankingDao.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: Lo.x$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ChatBotRankingDao.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.kakao.talk.chatbot.data.ChatBotRankingDao$DefaultImpls", f = "ChatBotRankingDao.kt", l = {LocoGetConf.TrailerInfo.VIDEO_TRANSCODING_RESOLUTION_FIELD_NUMBER, LocoGetConf.TrailerInfo.CONTENT_EXPIRE_TIME_FIELD_NUMBER}, m = "updateChatBotRanking")
        public static final class C0077a extends ContinuationImpl {
            public Object C;
            public Object D;
            public /* synthetic */ Object E;
            public int F;

            public C0077a(Continuation<? super C0077a> continuation) {
                super(continuation);
            }

            public final Object invokeSuspend(Object obj) {
                this.E = obj;
                this.F |= Integer.MIN_VALUE;
                return a.a(null, null, this);
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x005c, code lost:
        
            if (r5.d(r6, r0) == r1) goto L21;
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static java.lang.Object a(Lo.x r5, java.util.List<Lo.A> r6, kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
            /*
                boolean r0 = r7 instanceof Lo.x.a.C0077a
                if (r0 == 0) goto L13
                r0 = r7
                Lo.x$a$a r0 = (Lo.x.a.C0077a) r0
                int r1 = r0.F
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.F = r1
                goto L18
            L13:
                Lo.x$a$a r0 = new Lo.x$a$a
                r0.<init>(r7)
            L18:
                java.lang.Object r7 = r0.E
                java.lang.Object r1 = rx0.a.f()
                int r2 = r0.F
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L41
                if (r2 == r4) goto L34
                if (r2 != r3) goto L2c
                kotlin.ResultKt.b(r7)
                goto L5f
            L2c:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L34:
                java.lang.Object r5 = r0.D
                r6 = r5
                java.util.List r6 = (java.util.List) r6
                java.lang.Object r5 = r0.C
                Lo.x r5 = (Lo.x) r5
                kotlin.ResultKt.b(r7)
                goto L51
            L41:
                kotlin.ResultKt.b(r7)
                r0.C = r5
                r0.D = r6
                r0.F = r4
                java.lang.Object r7 = r5.b(r0)
                if (r7 != r1) goto L51
                goto L5e
            L51:
                r7 = 0
                r0.C = r7
                r0.D = r7
                r0.F = r3
                java.lang.Object r5 = r5.d(r6, r0)
                if (r5 != r1) goto L5f
            L5e:
                return r1
            L5f:
                kotlin.Unit r5 = kotlin.Unit.a
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: Lo.x.a.a(Lo.x, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    uy0.g<List<A>> a();

    Object b(Continuation<? super Unit> continuation);

    Object c(List<A> list, Continuation<? super Unit> continuation);

    Object d(List<A> list, Continuation<? super Unit> continuation);
}
