package ry0;

import N20.c;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.ImageView;
import com.kakao.talk.commerce.ui.gift.BaseCommerceGiftActivity;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import rp.L;

/* JADX INFO: renamed from: tp.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BaseGiftMiniWebViewClient.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0011\b\u0017\u0018\u00002\u00020\u0001:\u0001'B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0011\u001a\u00020\t2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J5\u0010\u001b\u001a\u00020\t2\b\u0010\u0013\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010\u0019\u001a\u0004\u0018\u00010\u000f2\b\u0010\u001a\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\tH\u0014¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R \u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006("}, d2 = {"Ltp/k;", "Lrp/L;", "Lcom/kakao/talk/commerce/ui/gift/BaseCommerceGiftActivity;", "activity", "Landroid/view/ViewGroup;", "errorRefreshView", "nativeHeader", "Lkotlin/Function1;", "Ltp/k$a;", "", "event", "<init>", "(Lcom/kakao/talk/commerce/ui/gift/BaseCommerceGiftActivity;Landroid/view/ViewGroup;Landroid/view/ViewGroup;Lkotlin/jvm/functions/Function1;)V", "Landroid/webkit/WebView;", "webView", "", "url", "onPageFinished", "(Landroid/webkit/WebView;Ljava/lang/String;)V", "view", "", "shouldOverrideUrlLoading", "(Landroid/webkit/WebView;Ljava/lang/String;)Z", "", "errorCode", "description", "failingUrl", "onReceivedError", "(Landroid/webkit/WebView;ILjava/lang/String;Ljava/lang/String;)V", "p", "(Ljava/lang/String;)V", "j", "()V", "g", "Lcom/kakao/talk/commerce/ui/gift/BaseCommerceGiftActivity;", "h", "Landroid/view/ViewGroup;", "i", "Lkotlin/jvm/functions/Function1;", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public class C3276k extends L {

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final BaseCommerceGiftActivity activity;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final ViewGroup errorRefreshView;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final Function1<a, Unit> event;

    /* JADX INFO: renamed from: tp.k$a */
    /* JADX INFO: compiled from: BaseGiftMiniWebViewClient.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0006\u0002\u0003\u0004\u0005\u0006\u0007\u0082\u0001\u0006\b\t\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Ltp/k$a;", "", "a", "c", "d", "f", "e", "b", "Ltp/k$a$a;", "Ltp/k$a$b;", "Ltp/k$a$c;", "Ltp/k$a$d;", "Ltp/k$a$e;", "Ltp/k$a$f;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface a {

        /* JADX INFO: renamed from: tp.k$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: BaseGiftMiniWebViewClient.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Ltp/k$a$a;", "Ltp/k$a;", "<init>", "()V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class C0498a implements a {
            public static final C0498a a = new C0498a();
        }

        /* JADX INFO: renamed from: tp.k$a$b */
        /* JADX INFO: compiled from: BaseGiftMiniWebViewClient.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Ltp/k$a$b;", "Ltp/k$a;", "<init>", "()V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class b implements a {
            public static final b a = new b();
        }

        /* JADX INFO: renamed from: tp.k$a$c, reason: from toString */
        /* JADX INFO: compiled from: BaseGiftMiniWebViewClient.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0007¨\u0006\u0013"}, d2 = {"Ltp/k$a$c;", "Ltp/k$a;", "", "failingUrl", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getFailingUrl", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Refresh implements a {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            public final String failingUrl;

            public Refresh(String str) {
                Intrinsics.j(str, "failingUrl");
                this.failingUrl = str;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Refresh) && Intrinsics.e(this.failingUrl, ((Refresh) other).failingUrl);
            }

            public int hashCode() {
                return this.failingUrl.hashCode();
            }

            public String toString() {
                return "Refresh(failingUrl=" + this.failingUrl + ")";
            }
        }

        /* JADX INFO: renamed from: tp.k$a$d, reason: from toString */
        /* JADX INFO: compiled from: BaseGiftMiniWebViewClient.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0012"}, d2 = {"Ltp/k$a$d;", "Ltp/k$a;", "", "height", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class UpdateBottomSheetHeight implements a {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            public final String height;

            public UpdateBottomSheetHeight(String str) {
                this.height = str;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final String getHeight() {
                return this.height;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof UpdateBottomSheetHeight) && Intrinsics.e(this.height, ((UpdateBottomSheetHeight) other).height);
            }

            public int hashCode() {
                String str = this.height;
                if (str == null) {
                    return 0;
                }
                return str.hashCode();
            }

            public String toString() {
                return "UpdateBottomSheetHeight(height=" + this.height + ")";
            }
        }

        /* JADX INFO: renamed from: tp.k$a$e, reason: from toString */
        /* JADX INFO: compiled from: BaseGiftMiniWebViewClient.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0012"}, d2 = {"Ltp/k$a$e;", "Ltp/k$a;", "", "url", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class UpdateBottomSheetHeightIfNeeded implements a {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            public final String url;

            public UpdateBottomSheetHeightIfNeeded(String str) {
                this.url = str;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final String getUrl() {
                return this.url;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof UpdateBottomSheetHeightIfNeeded) && Intrinsics.e(this.url, ((UpdateBottomSheetHeightIfNeeded) other).url);
            }

            public int hashCode() {
                String str = this.url;
                if (str == null) {
                    return 0;
                }
                return str.hashCode();
            }

            public String toString() {
                return "UpdateBottomSheetHeightIfNeeded(url=" + this.url + ")";
            }
        }

        /* JADX INFO: renamed from: tp.k$a$f, reason: from toString */
        /* JADX INFO: compiled from: BaseGiftMiniWebViewClient.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0012"}, d2 = {"Ltp/k$a$f;", "Ltp/k$a;", "", "encodedParams", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class UpdateRegExpression implements a {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            public final String encodedParams;

            public UpdateRegExpression(String str) {
                this.encodedParams = str;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final String getEncodedParams() {
                return this.encodedParams;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof UpdateRegExpression) && Intrinsics.e(this.encodedParams, ((UpdateRegExpression) other).encodedParams);
            }

            public int hashCode() {
                String str = this.encodedParams;
                if (str == null) {
                    return 0;
                }
                return str.hashCode();
            }

            public String toString() {
                return "UpdateRegExpression(encodedParams=" + this.encodedParams + ")";
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C3276k(BaseCommerceGiftActivity baseCommerceGiftActivity, ViewGroup viewGroup, ViewGroup viewGroup2, Function1<? super a, Unit> function1) {
        super(baseCommerceGiftActivity, viewGroup, viewGroup2);
        Intrinsics.j(baseCommerceGiftActivity, "activity");
        Intrinsics.j(function1, "event");
        this.activity = baseCommerceGiftActivity;
        this.errorRefreshView = viewGroup;
        this.event = function1;
    }

    public static final void v(C3276k c3276k, String str, View view) {
        c3276k.event.invoke(new a.Refresh(str));
    }

    public static final void w(C3276k c3276k, View view) {
        c3276k.event.invoke(a.C0498a.a);
    }

    @Override // ry0.AbstractC3058u
    public void j() {
        this.event.invoke(a.b.a);
    }

    @Override // rp.L, ry0.AbstractC3058u
    public void onPageFinished(WebView webView, String url) {
        super.onPageFinished(webView, url);
        this.event.invoke(new a.UpdateBottomSheetHeightIfNeeded(url));
    }

    @Override // rp.L
    public void onReceivedError(WebView view, int errorCode, String description, String failingUrl) {
        super.onReceivedError(view, errorCode, description, failingUrl);
        getErrorHandler().handleReceivedError(view, errorCode, failingUrl);
    }

    @Override // rp.L
    public void p(final String failingUrl) {
        ImageView imageView;
        ImageView imageView2;
        Intrinsics.j(failingUrl, "failingUrl");
        super.p(failingUrl);
        ViewGroup viewGroup = this.errorRefreshView;
        if (viewGroup != null && (imageView2 = (ImageView) viewGroup.findViewById(2131366166)) != null) {
            imageView2.setOnClickListener(new View.OnClickListener() { // from class: tp.i
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    C3276k.v(this.C, failingUrl, view);
                }
            });
        }
        ViewGroup viewGroup2 = this.errorRefreshView;
        if (viewGroup2 == null || (imageView = (ImageView) viewGroup2.findViewById(2131362859)) == null) {
            return;
        }
        imageView.setOnClickListener(new View.OnClickListener() { // from class: tp.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C3276k.w(this.C, view);
            }
        });
    }

    public boolean shouldOverrideUrlLoading(WebView view, String url) {
        String host;
        if (view == null || url == null) {
            return super.shouldOverrideUrlLoading(view, url);
        }
        this.event.invoke(new a.UpdateBottomSheetHeightIfNeeded(url));
        Uri uri = Uri.parse(url);
        String scheme = uri.getScheme();
        if (scheme != null && scheme.hashCode() == 96801 && scheme.equals("app") && (host = uri.getHost()) != null && host.hashCode() == 3172656 && host.equals("gift")) {
            List<String> pathSegments = uri.getPathSegments();
            Intrinsics.i(pathSegments, "getPathSegments(...)");
            if (Intrinsics.e((String) CollectionsKt.getOrNull(pathSegments, 0), "resize")) {
                List<String> pathSegments2 = uri.getPathSegments();
                Intrinsics.i(pathSegments2, "getPathSegments(...)");
                if (Intrinsics.e(CollectionsKt.getOrNull(pathSegments2, 1), "predefined")) {
                    this.event.invoke(new a.UpdateRegExpression(uri.getQueryParameter("regexp")));
                }
                this.event.invoke(new a.UpdateBottomSheetHeight(uri.getQueryParameter("height")));
                return true;
            }
        }
        if (c.h(url) && c.d(url, new Pattern[]{Pattern.compile("^.*(?i)(payments.kakao.com)$")})) {
            this.event.invoke(new a.UpdateBottomSheetHeight(null));
        }
        return super.shouldOverrideUrlLoading(view, url);
    }
}
