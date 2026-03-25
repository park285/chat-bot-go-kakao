package Lq;

import android.webkit.CookieManager;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.i;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import okhttp3.HttpUrl;
import uz0.g;

/* JADX INFO: compiled from: DefaultWebViewCookieJar.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J%\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0016\u001a\n \u0013*\u0004\u0018\u00010\u00120\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"LLq/b;", "LLq/a;", "", "enableRequestCookie", "<init>", "(Z)V", "Lokhttp3/HttpUrl;", "url", "", "Luz0/g;", "cookies", "", "b", "(Lokhttp3/HttpUrl;Ljava/util/List;)V", "a", "(Lokhttp3/HttpUrl;)Ljava/util/List;", "c", "Z", "Landroid/webkit/CookieManager;", "kotlin.jvm.PlatformType", "d", "Landroid/webkit/CookieManager;", "cookieManager", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class b implements a {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final boolean enableRequestCookie;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final CookieManager cookieManager;

    public b() {
        this(false, 1, null);
    }

    public List<g> a(HttpUrl url) {
        String cookie;
        Intrinsics.j(url, "url");
        if (!this.enableRequestCookie) {
            return CollectionsKt.emptyList();
        }
        try {
            cookie = this.cookieManager.getCookie(url.toString());
        } catch (Throwable unused) {
            cookie = null;
        }
        String str = cookie;
        List listCreateListBuilder = i.createListBuilder();
        if (str != null && !StringsKt__StringsKt.z0(str)) {
            Iterator it = StringsKt__StringsKt.h1(str, new String[]{";"}, false, 0, 6, (Object) null).iterator();
            while (it.hasNext()) {
                g gVarC = g.j.c(url, (String) it.next());
                if (gVarC != null) {
                    listCreateListBuilder.add(gVarC);
                }
            }
        }
        return i.build(listCreateListBuilder);
    }

    public void b(HttpUrl url, List<g> cookies) {
        Intrinsics.j(url, "url");
        Intrinsics.j(cookies, "cookies");
        String string = url.toString();
        try {
            Iterator<T> it = cookies.iterator();
            while (it.hasNext()) {
                this.cookieManager.setCookie(string, ((g) it.next()).toString());
            }
        } catch (Exception unused) {
        }
    }

    public b(boolean z) {
        this.enableRequestCookie = z;
        this.cookieManager = CookieManager.getInstance();
    }

    public /* synthetic */ b(boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? true : z);
    }
}
