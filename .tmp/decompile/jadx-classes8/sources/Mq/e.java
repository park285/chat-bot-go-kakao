package Mq;

import Ry0.w;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.Interceptor;

/* JADX INFO: compiled from: DefaultResponseInterceptor.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"LMq/e;", "Lokhttp3/Interceptor;", "<init>", "()V", "Lokhttp3/Interceptor$Chain;", "chain", "Lokhttp3/Response;", "intercept", "(Lokhttp3/Interceptor$Chain;)Lokhttp3/Response;", "a", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class e implements Interceptor {
    public static final Ry0.b b = w.b((Ry0.b) null, new Function1() { // from class: Mq.d
        public final Object invoke(Object obj) {
            return e.b((Ry0.e) obj);
        }
    }, 1, (Object) null);

    public static final Unit b(Ry0.e eVar) {
        Intrinsics.j(eVar, "$this$Json");
        eVar.i(false);
        return Unit.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public okhttp3.Response intercept(okhttp3.Interceptor.Chain r4) throws com.kakao.talk.core.net.okhttp.exception.TalkStatusException {
        /*
            r3 = this;
            java.lang.String r3 = "chain"
            kotlin.jvm.internal.Intrinsics.j(r4, r3)
            okhttp3.Request r3 = r4.request()
            okhttp3.Response r3 = r4.proceed(r3)
            okhttp3.m r4 = r3.body()
            if (r4 != 0) goto L14
            return r3
        L14:
            com.kakao.talk.core.net.okhttp.model.Status r0 = okhttp3.m.c(r4)
            if (r0 == 0) goto L32
            boolean r1 = Nq.a.a(r0)
            if (r1 == 0) goto L21
            goto L32
        L21:
            java.lang.String r3 = r4.o()     // Catch: java.lang.Throwable -> L26
            goto L27
        L26:
            r3 = 0
        L27:
            r4.close()     // Catch: java.lang.Throwable -> L2c
            kotlin.Unit r4 = kotlin.Unit.a     // Catch: java.lang.Throwable -> L2c
        L2c:
            com.kakao.talk.core.net.okhttp.exception.TalkStatusException r4 = new com.kakao.talk.core.net.okhttp.exception.TalkStatusException
            r4.<init>(r0, r3)
            throw r4
        L32:
            java.lang.String r4 = ""
            if (r0 == 0) goto L49
            Ry0.b r1 = Mq.e.b
            r1.a()
            com.kakao.talk.core.net.okhttp.model.Status$Companion r2 = com.kakao.talk.core.net.okhttp.model.Status.INSTANCE
            kotlinx.serialization.KSerializer r2 = r2.serializer()
            My0.p r2 = (My0.p) r2
            java.lang.String r0 = r1.b(r2, r0)
            if (r0 != 0) goto L4a
        L49:
            r0 = r4
        L4a:
            okhttp3.Response$a r3 = r3.newBuilder()
            boolean r1 = kotlin.text.StringsKt__StringsKt.z0(r0)
            if (r1 == 0) goto L55
            goto L5b
        L55:
            java.lang.String r4 = "UTF-8"
            java.lang.String r4 = java.net.URLEncoder.encode(r0, r4)
        L5b:
            kotlin.jvm.internal.Intrinsics.g(r4)
            java.lang.String r0 = "c_status"
            okhttp3.Response$a r3 = r3.j(r0, r4)
            okhttp3.Response r3 = r3.c()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: Mq.e.intercept(okhttp3.Interceptor$Chain):okhttp3.Response");
    }
}
