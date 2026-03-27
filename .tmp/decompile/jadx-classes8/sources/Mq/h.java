package Mq;

import com.kakao.talk.core.net.okhttp.exception.NotAuthorizedException;
import java.util.Arrays;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt__StringsKt;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import ry0.C0710j;
import ry0.C0814d;

/* JADX INFO: compiled from: TalkRequestHeaderInterceptor.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\b\u0001\u0018\u00002\u00020\u0001BK\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u001c\b\u0002\u0010\u0007\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005\u0018\u00010\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0013\u0010\u0013\u001a\u00020\u0012*\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u0012*\u00020\u0011H\u0002¢\u0006\u0004\b\u0015\u0010\u0014J\u001b\u0010\u0017\u001a\u00020\u0012*\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0019R(\u0010\u0007\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0019R\u0014\u0010\b\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u001aR\u0014\u0010\t\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001a¨\u0006\u001c"}, d2 = {"LMq/h;", "Lokhttp3/Interceptor;", "Lkotlin/Function0;", "", "authorized", "", "", "authHeader", "useAuthorizationHeader", "useAHeader", "<init>", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ZZ)V", "Lokhttp3/Interceptor$Chain;", "chain", "Lokhttp3/Response;", "intercept", "(Lokhttp3/Interceptor$Chain;)Lokhttp3/Response;", "Lokhttp3/Request$a;", "", "c", "(Lokhttp3/Request$a;)V", "b", "host", "a", "(Lokhttp3/Request$a;Ljava/lang/String;)V", "Lkotlin/jvm/functions/Function0;", "Z", "d", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class h implements Interceptor {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Function0<Boolean> authorized;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Function0<Map<String, String>> authHeader;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final boolean useAuthorizationHeader;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final boolean useAHeader;

    /* JADX WARN: Multi-variable type inference failed */
    public h(Function0<Boolean> function0, Function0<? extends Map<String, String>> function02, boolean z, boolean z2) {
        this.authorized = function0;
        this.authHeader = function02;
        this.useAuthorizationHeader = z;
        this.useAHeader = z2;
    }

    public final void a(Request.a aVar, String str) {
        if (!StringsKt__StringsKt.z0(str) && Intrinsics.e(str, C0710j.b)) {
            Kp.b bVar = Kp.b.a;
            if (StringsKt__StringsKt.z0(C0814d.a(bVar).c(true))) {
                return;
            }
            aVar.g("ADID", C0814d.a(bVar).getId());
        }
    }

    public final void b(Request.a aVar) {
        if (this.useAHeader) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.a;
            String str = String.format(Locale.US, "%s/%s/%s", Arrays.copyOf(new Object[]{"android", "26.2.1", r50.h.a.a()}, 3));
            Intrinsics.i(str, "format(...)");
            aVar.g("A", str);
        }
    }

    public final void c(Request.a aVar) throws NotAuthorizedException {
        Map map;
        if (this.useAuthorizationHeader) {
            Function0<Boolean> function0 = this.authorized;
            if (function0 == null || !((Boolean) function0.invoke()).booleanValue()) {
                throw new NotAuthorizedException("oauth is not started.");
            }
            Function0<Map<String, String>> function02 = this.authHeader;
            if (function02 == null || (map = (Map) function02.invoke()) == null) {
                return;
            }
            for (Map.Entry entry : map.entrySet()) {
                aVar.g((String) entry.getKey(), (String) entry.getValue());
            }
        }
    }

    public Response intercept(Interceptor.Chain chain) throws NotAuthorizedException {
        Intrinsics.j(chain, "chain");
        Request request = chain.request();
        Request.a aVarNewBuilder = request.newBuilder();
        c(aVarNewBuilder);
        b(aVarNewBuilder);
        a(aVarNewBuilder, request.url().host());
        return chain.proceed(aVarNewBuilder.b());
    }
}
