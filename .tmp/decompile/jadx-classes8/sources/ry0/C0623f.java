package ry0;

import Dr.c;
import FP.e;
import HU.f;
import IZ.a2;
import Mz0.k;
import Sz0.t;
import android.net.Uri;
import android.os.Build;
import android.webkit.MimeTypeMap;
import android.webkit.WebSettings;
import android.webkit.WebView;
import cM.o;
import com.kakao.talk.commerce.base.BaseCommerceWebView;
import com.kakao.talk.net.exception.NotEnoughSpaceException;
import com.kakao.talk.net.okhttp.model.Status;
import com.kakao.talk.net.retrofit.service.AccountTempTokenService;
import com.kakao.talk.net.retrofit.service.account.TicketGrantingTicket;
import com.kakao.talk.widget.webview.SsoHelper;
import com.kakao.talk.widget.webview.SsoType;
import com.kakao.talk.widget.webview.SsoTypeKt;
import com.kakao.talk.widget.webview.WebViewHelper;
import iy0.l;
import iy0.s;
import java.io.File;
import java.net.URLDecoder;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.w;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import ry0.AdvertisingId;
import ry0.C0710j;
import ry0.C0814d;
import ry0.C3093Z;
import ry0.InterfaceC3038a;
import uP.m;
import yP.d;

/* JADX INFO: renamed from: Ep.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CommerceCommonWebViewHelper.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\u0007\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005`\u0006¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\u000f\u001a\u00020\u000e2\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b¢\u0006\u0004\b\u000f\u0010\u0010J3\u0010\u0014\u001a\u00020\u000e2\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0011\u001a\u00020\u00052\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u000b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0018\u0010\u0019J!\u0010\u001b\u001a\u00020\u000e2\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u000b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u001d\u0010\u001eJc\u0010)\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u001f2\b\u0010\n\u001a\u0004\u0018\u00010!2\b\u0010\"\u001a\u0004\u0018\u00010\u00052\u0006\u0010#\u001a\u00020\u00052\u0006\u0010$\u001a\u00020\u000b2\u0016\b\u0002\u0010&\u001a\u0010\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u000e\u0018\u00010%2\u0010\b\u0002\u0010(\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010'¢\u0006\u0004\b)\u0010*J'\u0010.\u001a\u0004\u0018\u00010\u00052\u000e\u0010,\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010+2\u0006\u0010-\u001a\u00020\u0005¢\u0006\u0004\b.\u0010/J+\u00103\u001a\u00020\u000e2\b\u00100\u001a\u0004\u0018\u00010\t2\u0012\u00102\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000501\"\u00020\u0005¢\u0006\u0004\b3\u00104¨\u00065"}, d2 = {"LEp/f;", "", "<init>", "()V", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "f", "()Ljava/util/HashMap;", "Landroid/webkit/WebView;", "webView", "", "play", "isResumed", "", "b", "(Landroid/webkit/WebView;ZZ)V", "loadUrl", "", "header", "j", "(Landroid/webkit/WebView;Ljava/lang/String;Ljava/util/Map;)V", "Landroid/net/Uri;", "uri", "g", "(Landroid/net/Uri;)Z", "url", "i", "(Landroid/webkit/WebView;Ljava/lang/String;)V", "h", "(Ljava/lang/String;)Z", "Lpp/a$c$a;", "type", "Lcom/kakao/talk/commerce/base/BaseCommerceWebView;", "schemeId", "downloadUrl", "showToast", "Lkotlin/Function1;", "onSucceedCallback", "Lkotlin/Function0;", "onFailureCallback", "c", "(Lpp/a$c$a;Lcom/kakao/talk/commerce/base/BaseCommerceWebView;Ljava/lang/String;Ljava/lang/String;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "", "cookies", "key", "e", "(Ljava/util/List;Ljava/lang/String;)Ljava/lang/String;", "webview", "", "serviceName", "a", "(Landroid/webkit/WebView;[Ljava/lang/String;)V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C0623f {
    public static final C0623f a = new C0623f();

    /* JADX INFO: renamed from: Ep.f$b */
    /* JADX INFO: compiled from: CommerceCommonWebViewHelper.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J!\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Ep/f$b", "LFP/b;", "Lcom/kakao/talk/net/retrofit/service/account/TicketGrantingTicket;", "Lcom/kakao/talk/net/okhttp/model/Status;", "status", "response", "", "onSucceed", "(Lcom/kakao/talk/net/okhttp/model/Status;Lcom/kakao/talk/net/retrofit/service/account/TicketGrantingTicket;)V", "onFailed", "()V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b extends FP.b<TicketGrantingTicket> {
        public final /* synthetic */ Map<String, String> C;
        public final /* synthetic */ WebView D;
        public final /* synthetic */ String E;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Map<String, String> map, WebView webView, String str) {
            super((e) null, 1, (DefaultConstructorMarker) null);
            this.C = map;
            this.D = webView;
            this.E = str;
        }

        public void onFailed() {
            this.D.loadUrl(this.E, this.C);
        }

        public void onSucceed(Status status, TicketGrantingTicket response) {
            Intrinsics.j(status, "status");
            if (response == null) {
                return;
            }
            Integer numA = response.a();
            if (numA != null && numA.intValue() == 0) {
                if (response.c()) {
                    this.C.put("KA-TGT", response.b());
                }
            } else if (numA != null) {
                numA.intValue();
            }
            this.D.loadUrl(this.E, this.C);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void d(C0623f c0623f, InterfaceC3038a.DownloadMedia.EnumC0459a enumC0459a, BaseCommerceWebView baseCommerceWebView, String str, String str2, boolean z, Function1 function1, Function0 function0, int i, Object obj) {
        if ((i & 32) != 0) {
            function1 = null;
        }
        if ((i & 64) != 0) {
            function0 = null;
        }
        c0623f.c(enumC0459a, baseCommerceWebView, str, str2, z, function1, function0);
    }

    public final void a(WebView webview, String... serviceName) {
        WebSettings settings;
        WebSettings settings2;
        Intrinsics.j(serviceName, "serviceName");
        String userAgentString = (webview == null || (settings2 = webview.getSettings()) == null) ? null : settings2.getUserAgentString();
        CharSequence charSequence = "KAKAOTALK 26.2.1";
        if (t.u(userAgentString)) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(userAgentString);
            WebViewHelper webViewHelper = new WebViewHelper();
            Intrinsics.g(stringBuffer);
            webViewHelper.appendReformedUaIfNeed(stringBuffer, (String[]) Arrays.copyOf(serviceName, serviceName.length));
            stringBuffer.append(";KAKAOTALK 26.2.1");
            charSequence = stringBuffer;
        }
        if (webview == null || (settings = webview.getSettings()) == null) {
            return;
        }
        settings.setUserAgentString(charSequence.toString());
    }

    public final void b(WebView webView, boolean play, boolean isResumed) {
        if (webView == null) {
            return;
        }
        String str = a2.m.c().c0() ? "dark" : "light";
        String str2 = play ? "play" : "stop";
        String str3 = isResumed ? "close" : "open";
        webView.evaluateJavascript("javascript:(function() {\n    window.appStatusDidChange(\n        {\n            display : \"" + str + "\",\n            player : \"" + str2 + "\",\n            window : \"" + str3 + "\",\n            kakaotv : \"" + o.u() + "\"\n        }\n    )\n})();", null);
    }

    public final void c(InterfaceC3038a.DownloadMedia.EnumC0459a type, BaseCommerceWebView webView, String schemeId, String downloadUrl, boolean showToast, Function1<? super Uri, Unit> onSucceedCallback, Function0<Unit> onFailureCallback) {
        Intrinsics.j(type, "type");
        Intrinsics.j(downloadUrl, "downloadUrl");
        try {
            String strDecode = URLDecoder.decode(downloadUrl, "UTF-8");
            String fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(strDecode);
            File externalStorageFile = type.getExternalStorageFile(downloadUrl);
            m.m(m.a, downloadUrl, downloadUrl, externalStorageFile, (String) null, new a(externalStorageFile, fileExtensionFromUrl, type, schemeId, showToast, onSucceedCallback, webView, strDecode, onFailureCallback), 8, (Object) null);
        } catch (Exception e) {
            if (schemeId == null || webView == null) {
                return;
            }
            webView.b(schemeId, l.m("\n                {\n                    isSuccess : false,\n                    errorMessage : \"" + e.getMessage() + "\",\n                    imageUrl : \"" + downloadUrl + "\"                  \n                }\n                "));
        }
    }

    public final String e(List<String> cookies, String key) {
        Object next;
        Intrinsics.j(key, "key");
        if (cookies == null) {
            return null;
        }
        Iterator<T> it = cookies.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (StringsKt__StringsKt.f0((String) next, key + "=", false, 2, (Object) null)) {
                break;
            }
        }
        String str = (String) next;
        if (str == null) {
            return null;
        }
        List listH1 = StringsKt__StringsKt.h1(str, new String[]{key + "="}, false, 0, 6, (Object) null);
        if (listH1 != null) {
            return (String) CollectionsKt.getOrNull(listH1, 1);
        }
        return null;
    }

    public final HashMap<String, String> f() {
        AdvertisingId advertisingIdA = C0814d.a(Kp.b.a);
        return w.l(new Pair[]{TuplesKt.a("x-commerce-os", "android"), TuplesKt.a("x-commerce-type", "app"), TuplesKt.a("x-commerce-version", "26.2.1"), TuplesKt.a("x-commerce-os-version", Build.VERSION.RELEASE), TuplesKt.a("x-commerce-sdk-version", String.valueOf(Build.VERSION.SDK_INT)), TuplesKt.a("x-commerce-auto-play", String.valueOf(f.a.g3())), TuplesKt.a("x-commerce-display-mode", a2.m.c().c0() ? "dark" : "light"), TuplesKt.a("x-commerce-adid", advertisingIdA.getId()), TuplesKt.a("x-commerce-adid-enabled", String.valueOf(advertisingIdA.d())), TuplesKt.a("x-commerce-kakaotv", String.valueOf(o.u()))});
    }

    public final boolean g(Uri uri) {
        if (uri == null || !c.c(uri)) {
            return false;
        }
        String host = uri.getHost();
        return Intrinsics.e(host, C0710j.a1) || Intrinsics.e(host, C0710j.R);
    }

    public final boolean h(String url) {
        Uri uri;
        String host;
        if (url == null || (uri = Uri.parse(url)) == null || !c.c(uri) || (host = uri.getHost()) == null) {
            return false;
        }
        return s.H(host, "kakao.com", true) || s.H(host, "daum.net", true);
    }

    public final void i(WebView webView, String url) {
        if (webView == null || url == null) {
            return;
        }
        HashMap<String, String> mapF = f();
        mapF.putAll(d.a.f());
        Unit unit = Unit.a;
        webView.loadUrl(url, mapF);
    }

    public final void j(WebView webView, String loadUrl, Map<String, String> header) {
        Intrinsics.j(loadUrl, "loadUrl");
        Intrinsics.j(header, "header");
        if (webView == null) {
            return;
        }
        ((AccountTempTokenService) EP.a.a(AccountTempTokenService.class)).a(SsoTypeKt.tgtParams$default(SsoType.Kakao, (String) null, 1, (Object) null)).j0(new b(header, webView, loadUrl));
        SsoHelper.INSTANCE.setTgeRequestTimestamp(loadUrl);
    }

    /* JADX INFO: renamed from: Ep.f$a */
    /* JADX INFO: compiled from: CommerceCommonWebViewHelper.kt */
    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\r\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0014¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Ep/f$a", "LuP/o;", "", "onSucceed", "()V", "", "e", "", "onFailure", "(Ljava/lang/Throwable;)Z", "", "current", "total", "onProgressUiThread", "(JJ)V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a extends uP.o {
        public final /* synthetic */ File a;
        public final /* synthetic */ String b;
        public final /* synthetic */ InterfaceC3038a.DownloadMedia.EnumC0459a c;
        public final /* synthetic */ String d;
        public final /* synthetic */ boolean e;
        public final /* synthetic */ Function1<Uri, Unit> f;
        public final /* synthetic */ BaseCommerceWebView g;
        public final /* synthetic */ String h;
        public final /* synthetic */ Function0<Unit> i;

        /* JADX WARN: Multi-variable type inference failed */
        public a(File file, String str, InterfaceC3038a.DownloadMedia.EnumC0459a enumC0459a, String str2, boolean z, Function1<? super Uri, Unit> function1, BaseCommerceWebView baseCommerceWebView, String str3, Function0<Unit> function0) {
            this.a = file;
            this.b = str;
            this.c = enumC0459a;
            this.d = str2;
            this.e = z;
            this.f = function1;
            this.g = baseCommerceWebView;
            this.h = str3;
            this.i = function0;
        }

        public boolean onFailure(Throwable e) {
            Intrinsics.j(e, "e");
            String str = this.d;
            if (str != null) {
                BaseCommerceWebView baseCommerceWebView = this.g;
                InterfaceC3038a.DownloadMedia.EnumC0459a enumC0459a = this.c;
                String str2 = this.h;
                if (baseCommerceWebView != null) {
                    String message = e.getMessage();
                    String lowerCase = enumC0459a.name().toLowerCase(Locale.ROOT);
                    Intrinsics.i(lowerCase, "toLowerCase(...)");
                    baseCommerceWebView.b(str, l.m("\n                            {\n                                isSuccess : false,\n                                errorMessage : \"" + message + "\",\n                                " + lowerCase + "Url : \"" + str2 + "\"                  \n                            }\n                            "));
                }
            }
            if (this.e) {
                if (e instanceof NotEnoughSpaceException) {
                    C3093Z.g(2132019340, 0, null, 0L, 14, null);
                } else {
                    C3093Z.g(2132021356, 0, null, 0L, 14, null);
                }
            }
            k.n(this.a);
            Function0<Unit> function0 = this.i;
            if (function0 == null) {
                return true;
            }
            function0.invoke();
            return true;
        }

        /* JADX WARN: Removed duplicated region for block: B:28:0x0026 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void onSucceed() {
            /*
                Method dump skipped, instruction units count: 246
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: ry0.C0623f.a.onSucceed():void");
        }

        public void onProgressUiThread(long current, long total) {
        }
    }
}
