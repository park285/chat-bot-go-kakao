package rp;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Message;
import android.view.ViewGroup;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import com.kakao.talk.activity.setting.profile.MyInfoSettingActivity;
import com.kakao.talk.commerce.ui.gift.BaseCommerceGiftActivity;
import com.kakao.talk.widget.CustomWebView;
import com.kakao.talk.widget.webview.SsoHelper;
import com.kakao.talk.widget.webview.SsoType;
import com.kakao.talk.widget.webview.WebViewHelper;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import ry0.AbstractC3058u;
import ry0.C0623f;
import ry0.C0625h;
import ry0.C0710j;

/* JADX INFO: compiled from: ShopWebViewClient.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0013\b\u0017\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0010\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\u0010\u0010\u000fJ#\u0010\u0015\u001a\u00020\r2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J-\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u0019\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ-\u0010\u001f\u001a\u00020\u001a2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\f\u001a\u0004\u0018\u00010\t2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J#\u0010\"\u001a\u00020\u001a2\b\u0010!\u001a\u0004\u0018\u00010\u00112\b\u0010\f\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\"\u0010#J5\u0010(\u001a\u00020\u001a2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010%\u001a\u00020$2\b\u0010&\u001a\u0004\u0018\u00010\t2\b\u0010'\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b(\u0010)J\u0017\u0010*\u001a\u00020\u001a2\u0006\u0010'\u001a\u00020\tH\u0016¢\u0006\u0004\b*\u0010+R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\"\u00104\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u0016\u00106\u001a\u0004\u0018\u00010\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b,\u00105¨\u00067"}, d2 = {"Lrp/L;", "Lpp/u;", "Lcom/kakao/talk/commerce/ui/gift/BaseCommerceGiftActivity;", "baseCommerceGiftActivity", "Landroid/view/ViewGroup;", "errorRefreshView", "nativeHeader", "<init>", "(Lcom/kakao/talk/commerce/ui/gift/BaseCommerceGiftActivity;Landroid/view/ViewGroup;Landroid/view/ViewGroup;)V", "", "getBaseUrlHost", "()Ljava/lang/String;", "url", "", "isBaseUrl", "(Ljava/lang/String;)Z", "shouldLoadNative", "Landroid/webkit/WebView;", "view", "Landroid/webkit/WebResourceRequest;", "request", "shouldOverrideUrlLoading", "(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;)Z", "Landroid/os/Message;", "dontResend", "resend", "", "onFormResubmission", "(Landroid/webkit/WebView;Landroid/os/Message;Landroid/os/Message;)V", "Landroid/graphics/Bitmap;", "favicon", "onPageStarted", "(Landroid/webkit/WebView;Ljava/lang/String;Landroid/graphics/Bitmap;)V", "webView", "onPageFinished", "(Landroid/webkit/WebView;Ljava/lang/String;)V", "", "errorCode", "description", "failingUrl", "onReceivedError", "(Landroid/webkit/WebView;ILjava/lang/String;Ljava/lang/String;)V", "p", "(Ljava/lang/String;)V", "e", "Lcom/kakao/talk/commerce/ui/gift/BaseCommerceGiftActivity;", "f", "Z", "q", "()Z", "r", "(Z)V", "isErrorOccurred", "()Landroid/webkit/WebView;", "activityWebView", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public class L extends AbstractC3058u {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final BaseCommerceGiftActivity baseCommerceGiftActivity;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public boolean isErrorOccurred;

    public /* synthetic */ L(BaseCommerceGiftActivity baseCommerceGiftActivity, ViewGroup viewGroup, ViewGroup viewGroup2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(baseCommerceGiftActivity, (i & 2) != 0 ? null : viewGroup, (i & 4) != 0 ? null : viewGroup2);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0011  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit s(android.webkit.WebView r1, android.net.Uri r2, java.util.Map r3) {
        /*
            if (r3 == 0) goto L11
            if (r1 == 0) goto Le
            java.lang.String r0 = r2.toString()
            r1.loadUrl(r0, r3)
            kotlin.Unit r3 = kotlin.Unit.a
            goto Lf
        Le:
            r3 = 0
        Lf:
            if (r3 != 0) goto L1c
        L11:
            if (r1 == 0) goto L1c
            java.lang.String r2 = r2.toString()
            r1.loadUrl(r2)
            kotlin.Unit r1 = kotlin.Unit.a
        L1c:
            kotlin.Unit r1 = kotlin.Unit.a
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: rp.L.s(android.webkit.WebView, android.net.Uri, java.util.Map):kotlin.Unit");
    }

    @Override // ry0.AbstractC3058u
    public WebView e() {
        return this.baseCommerceGiftActivity.D5();
    }

    public String getBaseUrlHost() {
        return C0710j.X;
    }

    public boolean isBaseUrl(String url) {
        Uri uri;
        if (url == null || (uri = Uri.parse(url)) == null) {
            return false;
        }
        return C0625h.a.f(uri);
    }

    public void onFormResubmission(WebView view, Message dontResend, Message resend) {
        if (resend != null) {
            resend.sendToTarget();
        }
    }

    @Override // ry0.AbstractC3058u
    public void onPageFinished(WebView webView, String url) {
        super.onPageFinished(webView, url);
        if (this.baseCommerceGiftActivity.getNeedToClearWebviewHistory()) {
            this.baseCommerceGiftActivity.B6(false);
            CustomWebView customWebViewD5 = this.baseCommerceGiftActivity.D5();
            if (customWebViewD5 != null) {
                customWebViewD5.clearHistory();
            }
        }
    }

    @Override // ry0.AbstractC3058u
    public void onPageStarted(WebView view, String url, Bitmap favicon) {
        super.onPageStarted(view, url, favicon);
        this.baseCommerceGiftActivity.D5();
    }

    public void onReceivedError(WebView view, int errorCode, String description, String failingUrl) {
        this.isErrorOccurred = true;
        if (failingUrl != null) {
            p(failingUrl);
        }
    }

    public void p(String failingUrl) {
        Intrinsics.j(failingUrl, "failingUrl");
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final boolean getIsErrorOccurred() {
        return this.isErrorOccurred;
    }

    public final void r(boolean z) {
        this.isErrorOccurred = z;
    }

    public boolean shouldLoadNative(String url) {
        if (url != null) {
            return !com.kakao.talk.util.i.g0.matcher(url).matches();
        }
        return false;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // ry0.AbstractC3058u
    public boolean shouldOverrideUrlLoading(final WebView view, WebResourceRequest request) {
        if (request == null || request.getUrl() == null) {
            return false;
        }
        final Uri url = request.getUrl();
        String string = url.toString();
        Intrinsics.i(string, "toString(...)");
        String scheme = url.getScheme();
        if (scheme != null && scheme.hashCode() == 96801 && scheme.equals("app") && Intrinsics.e(url.getHost(), "gift")) {
            List<String> pathSegments = url.getPathSegments();
            Intrinsics.i(pathSegments, "getPathSegments(...)");
            if (Intrinsics.e((String) CollectionsKt.getOrNull(pathSegments, 0), "profile")) {
                if (Intrinsics.e(url.getQueryParameter("focusing"), "birthdaynoti")) {
                    q.c<Intent> cVarD6 = this.baseCommerceGiftActivity.d6();
                    if (cVarD6 != null) {
                        MyInfoSettingActivity.a aVar = MyInfoSettingActivity.V;
                        com.kakao.talk.activity.g gVar = this.baseCommerceGiftActivity;
                        Intrinsics.g(url);
                        cVarD6.b(aVar.b(gVar, url));
                    }
                } else {
                    q.c<Intent> cVarD62 = this.baseCommerceGiftActivity.d6();
                    if (cVarD62 != null) {
                        cVarD62.b(new Intent((Context) this.baseCommerceGiftActivity, (Class<?>) MyInfoSettingActivity.class));
                    }
                }
                return true;
            }
        }
        if (iy0.s.Y(string, "kakaotalk://kakaopay", false, 2, (Object) null)) {
            this.baseCommerceGiftActivity.C6("");
            Intent intentE = yM.t.H().c().e(this.baseCommerceGiftActivity);
            Uri uri = Uri.parse(string);
            intentE.setData(uri);
            BaseCommerceGiftActivity baseCommerceGiftActivity = this.baseCommerceGiftActivity;
            WebViewHelper companion = WebViewHelper.Companion.getInstance();
            Intrinsics.g(uri);
            String reloadKakaopayPaymentMethodArgument = companion.parseReloadKakaopayPaymentMethodArgument(uri);
            baseCommerceGiftActivity.C6(reloadKakaopayPaymentMethodArgument != null ? reloadKakaopayPaymentMethodArgument : "");
            q.c<Intent> cVarI6 = this.baseCommerceGiftActivity.i6();
            if (cVarI6 != null) {
                cVarI6.b(intentE);
            }
            return true;
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.a;
        String str = String.format(Locale.US, "%s://%s/%s", Arrays.copyOf(new Object[]{"https", C0710j.R, "gift/order"}, 3));
        Intrinsics.i(str, "format(...)");
        if (iy0.s.Y(string, str, false, 2, (Object) null)) {
            this.baseCommerceGiftActivity.B4();
        }
        if (string.length() > 0) {
            C0623f c0623f = C0623f.a;
            if (c0623f.g(url)) {
                c0623f.i(this.baseCommerceGiftActivity.D5(), string);
                return true;
            }
        }
        SsoHelper ssoHelper = SsoHelper.INSTANCE;
        SsoType sSOTypeIfNeedAccountTempToken = ssoHelper.getSSOTypeIfNeedAccountTempToken(url.toString(), true);
        if (!sSOTypeIfNeedAccountTempToken.isNotNone()) {
            return super.shouldOverrideUrlLoading(view, request);
        }
        String string2 = url.toString();
        Intrinsics.i(string2, "toString(...)");
        ssoHelper.getTgtIfNeed(sSOTypeIfNeedAccountTempToken, string2, new Function1() { // from class: rp.K
            public final Object invoke(Object obj) {
                return L.s(view, url, (Map) obj);
            }
        });
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L(BaseCommerceGiftActivity baseCommerceGiftActivity, ViewGroup viewGroup, ViewGroup viewGroup2) {
        super(baseCommerceGiftActivity.A5(), viewGroup, viewGroup2, null, 8, null);
        Intrinsics.j(baseCommerceGiftActivity, "baseCommerceGiftActivity");
        this.baseCommerceGiftActivity = baseCommerceGiftActivity;
    }
}
