package e90;

import android.webkit.CookieManager;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

/* JADX INFO: compiled from: PayOAuthCookieClientImpl.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u0000 \t2\u00020\u0001:\u0001\tB\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0003J\u001f\u0010\t\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Le90/b;", "Le90/a;", "<init>", "()V", "", "b", "", "key", "url", "a", "(Ljava/lang/String;Ljava/lang/String;)V", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class b implements a {
    public final void a(String key, String url) {
        try {
            Result.Companion companion = Result.D;
            CookieManager cookieManager = CookieManager.getInstance();
            cookieManager.setCookie("https://" + url, key + "=; Domain=" + url + "; Path=/; Max-Age=0");
            cookieManager.flush();
            Result.b(Unit.a);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.D;
            Result.b(ResultKt.a(th));
        }
    }

    public void b() {
        a("paat", ".kakao.com");
        a("paat", ".kakaopay.com");
    }
}
