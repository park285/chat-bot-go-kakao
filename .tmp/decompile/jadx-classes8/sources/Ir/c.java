package Ir;

import Kr.FeedHiddenUserEntity;
import Qr.FeedHiddenUserUpdateModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: FeedHiddenUserDao.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u001b\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H'¢\u0006\u0004\b\u0005\u0010\u0006J$\u0010\u000b\u001a\u00020\n2\u0012\u0010\t\u001a\n\u0012\u0006\b\u0001\u0012\u00020\b0\u0007\"\u00020\bH§@¢\u0006\u0004\b\u000b\u0010\fJ\u001e\u0010\u000e\u001a\u00020\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H§@¢\u0006\u0004\b\u000e\u0010\u000fJ\u001e\u0010\u0012\u001a\u00020\n2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u0003H\u0097@¢\u0006\u0004\b\u0012\u0010\u000fJ\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00022\u0006\u0010\u0013\u001a\u00020\u0004H'¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"LIr/c;", "", "Luy0/g;", "", "", "m", "()Luy0/g;", "", "LKr/b;", "users", "", "n", "([LKr/b;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "userIds", "j", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "LQr/e;", "models", "l", "userId", "", "k", "(J)Luy0/g;", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface c {

    /* JADX INFO: compiled from: FeedHiddenUserDao.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class a {

        /* JADX INFO: renamed from: Ir.c$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: FeedHiddenUserDao.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.kakao.talk.core.user.data.local.dao.FeedHiddenUserDao$DefaultImpls", f = "FeedHiddenUserDao.kt", l = {48, 53}, m = "updateAll")
        public static final class C0052a extends ContinuationImpl {
            public Object C;
            public Object D;
            public /* synthetic */ Object E;
            public int F;

            public C0052a(Continuation<? super C0052a> continuation) {
                super(continuation);
            }

            public final Object invokeSuspend(Object obj) {
                this.E = obj;
                this.F |= Integer.MIN_VALUE;
                return a.a(null, null, this);
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:41:0x0112, code lost:
        
            if (r11.j(r13, r0) == r1) goto L42;
         */
        /* JADX WARN: Removed duplicated region for block: B:36:0x00e0  */
        /* JADX WARN: Removed duplicated region for block: B:45:0x0118  */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static java.lang.Object a(Ir.c r11, java.util.List<Qr.FeedHiddenUserUpdateModel> r12, kotlin.coroutines.Continuation<? super kotlin.Unit> r13) {
            /*
                Method dump skipped, instruction units count: 283
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: Ir.c.a.a(Ir.c, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    Object j(List<Long> list, Continuation<? super Unit> continuation);

    uy0.g<Boolean> k(long userId);

    Object l(List<FeedHiddenUserUpdateModel> list, Continuation<? super Unit> continuation);

    uy0.g<List<Long>> m();

    Object n(FeedHiddenUserEntity[] feedHiddenUserEntityArr, Continuation<? super Unit> continuation);
}
