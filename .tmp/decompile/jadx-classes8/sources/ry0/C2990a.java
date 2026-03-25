package ry0;

import android.webkit.CookieManager;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: renamed from: n90.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PayCookieUtils.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\r\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0003J\u001f\u0010\n\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\r\u001a\u00020\u00078\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0005\u0010\fR\u0014\u0010\u000e\u001a\u00020\u00078\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0006\u0010\fR\u0014\u0010\u0010\u001a\u00020\u00078\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u000f\u0010\fR\u0014\u0010\u0012\u001a\u00020\u00078\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0011\u0010\f¨\u0006\u0013"}, d2 = {"Ln90/a;", "", "<init>", "()V", "", "b", "c", "", "key", "url", "a", "(Ljava/lang/String;Ljava/lang/String;)V", "Ljava/lang/String;", "URL", "PAY_URL", "d", "UUID", "e", "PAAT", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C2990a {
    public static final C2990a a = new C2990a();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final String URL = "https://.kakao.com";

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final String PAY_URL = "https://.kakaopay.com";

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public static final String UUID = "kp-uuid";

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public static final String PAAT = "paat";

    public final void a(String key, String url) {
        try {
            Result.Companion companion = Result.D;
            CookieManager cookieManager = CookieManager.getInstance();
            String cookie = cookieManager.getCookie(url);
            Intrinsics.g(cookie);
            if (StringsKt__StringsKt.f0(cookie, key + "=", false, 2, (Object) null)) {
                cookieManager.setCookie(url, new Regex(key + "=[^;]*").l(cookie, key + "=; Max-Age=0"));
                cookieManager.flush();
            }
            Result.b(Unit.a);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.D;
            Result.b(ResultKt.a(th));
        }
    }

    public final void b() {
        String str = PAAT;
        a(str, URL);
        a(str, PAY_URL);
    }

    public final void c() {
        String str = UUID;
        a(str, URL);
        a(str, PAY_URL);
    }
}
