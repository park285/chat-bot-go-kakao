package ry0;

import Dr.c;
import android.app.Dialog;
import android.graphics.Bitmap;
import android.net.Uri;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.ImageView;
import com.kakao.talk.widget.CommonWebViewClient;
import com.kakao.talk.widget.webview.WebViewHelper;
import iy0.s;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: renamed from: pp.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BaseCommerceWebViewClient.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u000e\b'\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ-\u0010\u0012\u001a\u00020\u00112\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0011H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ#\u0010\u001c\u001a\u00020\u00112\b\u0010\u001b\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0014¢\u0006\u0004\b\u001f\u0010 J#\u0010#\u001a\u00020\u00182\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0004\b#\u0010$J\u0011\u0010%\u001a\u00020\r*\u00020\u0016¢\u0006\u0004\b%\u0010&J\u0017\u0010'\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b'\u0010(J%\u0010+\u001a\u00020\u00182\u0006\u0010\u000e\u001a\u00020\r2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\r0)H\u0002¢\u0006\u0004\b+\u0010,R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00100R\u0016\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00106\u001a\u0004\u0018\u00010\u000b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b4\u00105¨\u00067"}, d2 = {"Lpp/u;", "Lcom/kakao/talk/widget/CommonWebViewClient;", "Lpp/c;", "baseCommerceViewModel", "Landroid/view/ViewGroup;", "errorRefreshView", "nativeHeader", "Lcom/kakao/talk/widget/webview/WebViewHelper$UrlProcessResultListener;", "urlProcessResultListener", "<init>", "(Lpp/c;Landroid/view/ViewGroup;Landroid/view/ViewGroup;Lcom/kakao/talk/widget/webview/WebViewHelper$UrlProcessResultListener;)V", "Landroid/webkit/WebView;", "view", "", "url", "Landroid/graphics/Bitmap;", "favicon", "", "onPageStarted", "(Landroid/webkit/WebView;Ljava/lang/String;Landroid/graphics/Bitmap;)V", "j", "()V", "Landroid/net/Uri;", "uri", "", "i", "(Landroid/net/Uri;)Z", "webView", "onPageFinished", "(Landroid/webkit/WebView;Ljava/lang/String;)V", "Lcom/kakao/talk/widget/CommonWebViewClient$WebViewNetworkErrorHandler;", "getErrorHandler", "()Lcom/kakao/talk/widget/CommonWebViewClient$WebViewNetworkErrorHandler;", "Landroid/webkit/WebResourceRequest;", "request", "shouldOverrideUrlLoading", "(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;)Z", "g", "(Landroid/net/Uri;)Ljava/lang/String;", "k", "(Landroid/net/Uri;)V", "", "allowedHostList", "h", "(Ljava/lang/String;Ljava/util/List;)Z", "a", "Lpp/c;", "b", "Landroid/view/ViewGroup;", "c", "d", "Lcom/kakao/talk/widget/webview/WebViewHelper$UrlProcessResultListener;", "e", "()Landroid/webkit/WebView;", "activityWebView", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public abstract class AbstractC3058u extends CommonWebViewClient {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final C3040c baseCommerceViewModel;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final ViewGroup errorRefreshView;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final ViewGroup nativeHeader;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final WebViewHelper.UrlProcessResultListener urlProcessResultListener;

    public /* synthetic */ AbstractC3058u(C3040c c3040c, ViewGroup viewGroup, ViewGroup viewGroup2, WebViewHelper.UrlProcessResultListener urlProcessResultListener, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(c3040c, (i & 2) != 0 ? null : viewGroup, (i & 4) != 0 ? null : viewGroup2, (i & 8) != 0 ? null : urlProcessResultListener);
    }

    public static final void f(AbstractC3058u abstractC3058u, WebView webView, int i, String str) {
        ImageView imageView;
        WebView webViewE = abstractC3058u.e();
        if (webViewE == null || !webViewE.canGoBack()) {
            ((CommonWebViewClient) abstractC3058u).clearHistory = true;
            WebView webViewE2 = abstractC3058u.e();
            if (webViewE2 != null) {
                webViewE2.loadUrl("about:blank");
            }
        } else {
            WebView webViewE3 = abstractC3058u.e();
            if (webViewE3 != null) {
                webViewE3.goBack();
            }
        }
        abstractC3058u.baseCommerceViewModel.p2(false);
        ViewGroup viewGroup = abstractC3058u.errorRefreshView;
        if (viewGroup != null) {
            viewGroup.setVisibility(0);
        }
        ViewGroup viewGroup2 = abstractC3058u.errorRefreshView;
        if (viewGroup2 == null || (imageView = (ImageView) viewGroup2.findViewById(2131362859)) == null) {
            return;
        }
        imageView.setVisibility(0);
    }

    public static final Unit l(AbstractC3058u abstractC3058u, Dialog dialog, Object obj) {
        Intrinsics.j(dialog, "dialog");
        abstractC3058u.baseCommerceViewModel.m2();
        dialog.dismiss();
        return Unit.a;
    }

    public static final Unit m(String str, AbstractC3058u abstractC3058u, long j, String str2) {
        if (str.length() > 0) {
            abstractC3058u.baseCommerceViewModel.o2(str, j, str2);
        }
        return Unit.a;
    }

    public static final Unit n(Dialog dialog, Object obj) {
        Intrinsics.j(dialog, "dialog");
        dialog.cancel();
        return Unit.a;
    }

    public abstract WebView e();

    public final String g(Uri uri) {
        Intrinsics.j(uri, "<this>");
        String queryParameter = uri.getQueryParameter("schemeId");
        return queryParameter == null ? "" : queryParameter;
    }

    public CommonWebViewClient.WebViewNetworkErrorHandler getErrorHandler() {
        return new CommonWebViewClient.WebViewNetworkErrorHandler() { // from class: pp.q
            public final void handleReceivedError(WebView webView, int i, String str) {
                AbstractC3058u.f(this.a, webView, i, str);
            }
        };
    }

    public final boolean h(String url, List<String> allowedHostList) {
        try {
            Uri uri = Uri.parse(url);
            Intrinsics.g(uri);
            if (!c.c(uri)) {
                return false;
            }
            String host = uri.getHost();
            boolean z = false;
            for (String str : allowedHostList) {
                if (host != null) {
                    StringCompanionObject stringCompanionObject = StringCompanionObject.a;
                    String str2 = String.format("%s%s", Arrays.copyOf(new Object[]{".", str}, 2));
                    Intrinsics.i(str2, "format(...)");
                    if (s.H(host, str2, true)) {
                        z = true;
                    }
                }
            }
            if ((host != null ? allowedHostList.contains(host) : false) || z) {
                if (N20.c.a(url)) {
                    return true;
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    public boolean i(Uri uri) {
        Intrinsics.j(uri, "uri");
        return false;
    }

    public final void k(Uri uri) {
        ViewGroup viewGroup = this.nativeHeader;
        boolean z = true;
        boolean z2 = viewGroup != null && viewGroup.getVisibility() == 0;
        if (!i(uri) && !this.baseCommerceViewModel.i2(uri.getHost())) {
            z = false;
        }
        ViewGroup viewGroup2 = this.nativeHeader;
        if (viewGroup2 != null) {
            viewGroup2.setVisibility(z ? 0 : 8);
        }
        if (z2 != z) {
            j();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onPageFinished(android.webkit.WebView r2, java.lang.String r3) {
        /*
            r1 = this;
            super.onPageFinished(r2, r3)
            pp.c r3 = r1.baseCommerceViewModel
            boolean r3 = r3.getForceClearHistoryWhenOnPageFinished()
            r0 = 0
            if (r3 == 0) goto L16
            if (r2 == 0) goto L11
            r2.clearHistory()
        L11:
            pp.c r3 = r1.baseCommerceViewModel
            r3.v2(r0)
        L16:
            android.view.ViewGroup r3 = r1.nativeHeader
            if (r3 == 0) goto L40
            int r3 = r3.getVisibility()
            if (r3 != 0) goto L40
            android.view.ViewGroup r1 = r1.nativeHeader
            r3 = 2131364114(0x7f0a0912, float:1.8348056E38)
            android.view.View r1 = r1.findViewById(r3)
            android.widget.ImageView r1 = (android.widget.ImageView) r1
            if (r1 == 0) goto L40
            if (r2 == 0) goto L37
            boolean r2 = r2.canGoBack()
            r3 = 1
            if (r2 != r3) goto L37
            goto L38
        L37:
            r3 = r0
        L38:
            if (r3 == 0) goto L3b
            goto L3d
        L3b:
            r0 = 8
        L3d:
            r1.setVisibility(r0)
        L40:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ry0.AbstractC3058u.onPageFinished(android.webkit.WebView, java.lang.String):void");
    }

    public void onPageStarted(WebView view, String url, Bitmap favicon) {
        Uri uri;
        super.onPageStarted(view, url, favicon);
        if (Intrinsics.e(url, "about:blank")) {
            return;
        }
        ViewGroup viewGroup = this.errorRefreshView;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
        this.baseCommerceViewModel.p2(true);
        if (url == null || (uri = Uri.parse(url)) == null) {
            return;
        }
        k(uri);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x02a3, code lost:
    
        if (r0.equals("downloadVideo") == false) goto L296;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x02ab, code lost:
    
        if (r0.equals("downloadImage") == false) goto L296;
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x02b3, code lost:
    
        if (r0.equals("downloadAudio") == false) goto L296;
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x02b7, code lost:
    
        kotlin.jvm.internal.Intrinsics.g(r3);
        r4 = g(r3);
        r5 = r3.getQueryParameter("url");
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x02c4, code lost:
    
        if (r5 != null) goto L162;
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x02db, code lost:
    
        if (h(r5, kotlin.collections.CollectionsKt.listOf(new java.lang.String[]{"kakao.com", "kakao.co.kr", "kakaocdn.net", "daumcdn.net"})) == false) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x02dd, code lost:
    
        r3 = r3.getBooleanQueryParameter("showMessage", true);
        r1 = r29.baseCommerceViewModel;
        r6 = r0.hashCode();
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x02ec, code lost:
    
        if (r6 == 4192302) goto L178;
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x02f1, code lost:
    
        if (r6 == 11339187) goto L175;
     */
    /* JADX WARN: Code restructure failed: missing block: B:169:0x02f6, code lost:
    
        if (r6 == 23228627) goto L171;
     */
    /* JADX WARN: Code restructure failed: missing block: B:172:0x02fd, code lost:
    
        if (r0.equals("downloadVideo") != false) goto L174;
     */
    /* JADX WARN: Code restructure failed: missing block: B:174:0x0300, code lost:
    
        r0 = ry0.InterfaceC3038a.DownloadMedia.EnumC0459a.VIDEO;
     */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x0307, code lost:
    
        if (r0.equals("downloadImage") == false) goto L180;
     */
    /* JADX WARN: Code restructure failed: missing block: B:177:0x0309, code lost:
    
        r0 = ry0.InterfaceC3038a.DownloadMedia.EnumC0459a.IMAGE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x0310, code lost:
    
        if (r0.equals("downloadAudio") != false) goto L181;
     */
    /* JADX WARN: Code restructure failed: missing block: B:181:0x0313, code lost:
    
        r0 = ry0.InterfaceC3038a.DownloadMedia.EnumC0459a.AUDIO;
     */
    /* JADX WARN: Code restructure failed: missing block: B:182:0x0315, code lost:
    
        r1.l2(r4, r5, r3, r0);
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0432  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0195  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean shouldOverrideUrlLoading(android.webkit.WebView r30, android.webkit.WebResourceRequest r31) {
        /*
            Method dump skipped, instruction units count: 1354
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ry0.AbstractC3058u.shouldOverrideUrlLoading(android.webkit.WebView, android.webkit.WebResourceRequest):boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC3058u(C3040c c3040c, ViewGroup viewGroup, ViewGroup viewGroup2, WebViewHelper.UrlProcessResultListener urlProcessResultListener) {
        super(urlProcessResultListener);
        Intrinsics.j(c3040c, "baseCommerceViewModel");
        this.baseCommerceViewModel = c3040c;
        this.errorRefreshView = viewGroup;
        this.nativeHeader = viewGroup2;
        this.urlProcessResultListener = urlProcessResultListener;
    }

    public void j() {
    }
}
