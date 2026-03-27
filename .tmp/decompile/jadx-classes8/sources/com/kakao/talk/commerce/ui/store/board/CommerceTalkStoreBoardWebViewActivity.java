package com.kakao.talk.commerce.ui.store.board;

import Dr.c;
import S2.L0;
import S2.h;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.ValueCallback;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.FrameLayout;
import androidx.core.view.insets.ProtectionLayout;
import com.kakao.talk.activity.g;
import com.kakao.talk.commerce.base.BaseCommerceWebView;
import com.kakao.talk.commerce.ui.store.board.CommerceTalkStoreBoardWebViewActivity;
import com.kakao.talk.util.IntentUtils;
import com.kakao.talk.util.i;
import com.kakao.talk.widget.CustomWebView;
import iy0.s;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n.H;
import n.r;
import ry0.AbstractC3052o;
import ry0.AbstractC3058u;
import ry0.C0623f;
import ry0.C0710j;
import ry0.C3040c;
import ry0.C3042e;
import wm.a;

/* JADX INFO: compiled from: CommerceTalkStoreBoardWebViewActivity.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\b\u0007\u0018\u0000 C2\u00020\u0001:\u0001DB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\r\u0010\u0003J\u001f\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0014\u0010\u0003J\u0019\u0010\u0017\u001a\u00020\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR#\u0010#\u001a\n \u001e*\u0004\u0018\u00010\u001d0\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R#\u0010'\u001a\n \u001e*\u0004\u0018\u00010\u000e0\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010 \u001a\u0004\b%\u0010&R#\u0010,\u001a\n \u001e*\u0004\u0018\u00010(0(8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b)\u0010 \u001a\u0004\b*\u0010+R\u001d\u00101\u001a\u0004\u0018\u00010-8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b.\u0010 \u001a\u0004\b/\u00100R\u001d\u00104\u001a\u0004\u0018\u00010-8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b2\u0010 \u001a\u0004\b3\u00100R\u001b\u00109\u001a\u0002058VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b6\u0010 \u001a\u0004\b7\u00108R\u001b\u0010>\u001a\u00020:8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b;\u0010 \u001a\u0004\b<\u0010=R\u0014\u0010B\u001a\u00020?8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b@\u0010A¨\u0006E"}, d2 = {"Lcom/kakao/talk/commerce/ui/store/board/CommerceTalkStoreBoardWebViewActivity;", "Lpp/o;", "<init>", "()V", "Landroid/content/Intent;", "intent", "", "p6", "(Landroid/content/Intent;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Q4", "Landroid/view/View;", "contentView", "LS2/L0;", "insets", "C4", "(Landroid/view/View;LS2/L0;)LS2/L0;", "Z5", "Landroid/webkit/WebView;", "webView", "P5", "(Landroid/webkit/WebView;)V", "", "Z", "Ljava/lang/String;", "billingReferer", "Landroid/widget/FrameLayout;", "kotlin.jvm.PlatformType", "V0", "Lkotlin/Lazy;", "m6", "()Landroid/widget/FrameLayout;", "fullScreenView", "i1", "n6", "()Landroid/view/View;", "parentView", "Landroidx/core/view/insets/ProtectionLayout;", "x1", "o6", "()Landroidx/core/view/insets/ProtectionLayout;", "protectionLayout", "Landroid/view/ViewGroup;", "y1", "B5", "()Landroid/view/ViewGroup;", "commerceCommonErrorRefreshView", "A1", "C5", "commerceCommonNativeHeaderView", "Lpp/e;", "B1", "F5", "()Lpp/e;", "webChromeClient", "Lpp/u;", "C1", "G5", "()Lpp/u;", "webViewClient", "", "a5", "()I", "layoutRes", "Q1", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class CommerceTalkStoreBoardWebViewActivity extends AbstractC3052o {

    /* JADX INFO: renamed from: Q1, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int V1 = 8;

    /* JADX INFO: renamed from: Z, reason: from kotlin metadata */
    public String billingReferer;

    /* JADX INFO: renamed from: V0, reason: from kotlin metadata */
    public final Lazy fullScreenView = LazyKt__LazyJVMKt.b(new Function0() { // from class: Dp.a
        public final Object invoke() {
            return CommerceTalkStoreBoardWebViewActivity.l6(this.C);
        }
    });

    /* JADX INFO: renamed from: i1, reason: from kotlin metadata */
    public final Lazy parentView = LazyKt__LazyJVMKt.b(new Function0() { // from class: Dp.b
        public final Object invoke() {
            return CommerceTalkStoreBoardWebViewActivity.q6(this.C);
        }
    });

    /* JADX INFO: renamed from: x1, reason: from kotlin metadata */
    public final Lazy protectionLayout = LazyKt__LazyJVMKt.b(new Function0() { // from class: Dp.c
        public final Object invoke() {
            return CommerceTalkStoreBoardWebViewActivity.r6(this.C);
        }
    });

    /* JADX INFO: renamed from: y1, reason: from kotlin metadata */
    public final Lazy commerceCommonErrorRefreshView = LazyKt__LazyJVMKt.b(new Function0() { // from class: Dp.d
        public final Object invoke() {
            return CommerceTalkStoreBoardWebViewActivity.j6(this.C);
        }
    });

    /* JADX INFO: renamed from: A1, reason: from kotlin metadata */
    public final Lazy commerceCommonNativeHeaderView = LazyKt__LazyJVMKt.b(new Function0() { // from class: Dp.e
        public final Object invoke() {
            return CommerceTalkStoreBoardWebViewActivity.k6(this.C);
        }
    });

    /* JADX INFO: renamed from: B1, reason: from kotlin metadata */
    public final Lazy webChromeClient = LazyKt__LazyJVMKt.b(new Function0() { // from class: Dp.f
        public final Object invoke() {
            return CommerceTalkStoreBoardWebViewActivity.s6(this.C);
        }
    });

    /* JADX INFO: renamed from: C1, reason: from kotlin metadata */
    public final Lazy webViewClient = LazyKt__LazyJVMKt.b(new Function0() { // from class: Dp.g
        public final Object invoke() {
            return CommerceTalkStoreBoardWebViewActivity.t6(this.C);
        }
    });

    /* JADX INFO: renamed from: com.kakao.talk.commerce.ui.store.board.CommerceTalkStoreBoardWebViewActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: CommerceTalkStoreBoardWebViewActivity.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J3\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000e¨\u0006\u0011"}, d2 = {"Lcom/kakao/talk/commerce/ui/store/board/CommerceTalkStoreBoardWebViewActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "url", "", "extraInfoMap", "Landroid/content/Intent;", "a", "(Landroid/content/Context;Ljava/lang/String;Ljava/util/Map;)Landroid/content/Intent;", "URL", "Ljava/lang/String;", "STORE_BOARD_AGENT_STRING", "X_SHOPPING_STORE_TALK_INFOLOW", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Intent a(Context context, String url, Map<String, String> extraInfoMap) {
            Intrinsics.j(context, "context");
            Intrinsics.j(url, "url");
            Intent intent = new Intent(context, (Class<?>) CommerceTalkStoreBoardWebViewActivity.class);
            if (extraInfoMap != null) {
                IntentUtils.a(intent, extraInfoMap);
            }
            intent.putExtra("URL", url);
            return intent;
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: CommerceTalkStoreBoardWebViewActivity.kt */
    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J#\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u000f\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0013\u001a\u0004\u0018\u00010\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"com/kakao/talk/commerce/ui/store/board/CommerceTalkStoreBoardWebViewActivity$b", "Lpp/u;", "Landroid/webkit/WebView;", "view", "", "url", "", "shouldOverrideUrlLoading", "(Landroid/webkit/WebView;Ljava/lang/String;)Z", "getBaseUrlHost", "()Ljava/lang/String;", "Landroid/net/Uri;", "uri", "i", "(Landroid/net/Uri;)Z", "shouldLoadNative", "(Ljava/lang/String;)Z", "e", "()Landroid/webkit/WebView;", "activityWebView", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class b extends AbstractC3058u {
        public b(C3040c c3040c, ViewGroup viewGroup, ViewGroup viewGroup2) {
            super(c3040c, viewGroup, viewGroup2, null, 8, null);
        }

        @Override // ry0.AbstractC3058u
        public WebView e() {
            return CommerceTalkStoreBoardWebViewActivity.this.D5();
        }

        public String getBaseUrlHost() {
            return C0710j.f1;
        }

        @Override // ry0.AbstractC3058u
        public boolean i(Uri uri) {
            Intrinsics.j(uri, "uri");
            String host = uri.getHost();
            return (Intrinsics.e(host, C0710j.f1) || Intrinsics.e(host, C0710j.R)) ? false : true;
        }

        public boolean shouldLoadNative(String url) {
            return !i.f0.matcher(url).matches();
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Type inference failed for: r1v3, types: [android.content.Context, com.kakao.talk.commerce.ui.store.board.CommerceTalkStoreBoardWebViewActivity] */
        public boolean shouldOverrideUrlLoading(WebView view, String url) throws NoWhenBranchMatchedException {
            if (view == null || url == null) {
                return super.shouldOverrideUrlLoading(view, url);
            }
            Uri uri = Uri.parse(url);
            if (Intrinsics.e(uri.getHost(), getBaseUrlHost())) {
                return false;
            }
            if (c.c(uri)) {
                ?? r1 = CommerceTalkStoreBoardWebViewActivity.this;
                Intent intentK = c.k(uri, r1, r1.billingReferer != null ? a.a.c(CommerceTalkStoreBoardWebViewActivity.this.billingReferer) : null);
                if (intentK != null) {
                    CommerceTalkStoreBoardWebViewActivity.this.startActivity(intentK);
                    return true;
                }
            }
            return super.shouldOverrideUrlLoading(view, url);
        }
    }

    public static final ViewGroup j6(CommerceTalkStoreBoardWebViewActivity commerceTalkStoreBoardWebViewActivity) {
        return (ViewGroup) commerceTalkStoreBoardWebViewActivity.findViewById(2131363507);
    }

    public static final ViewGroup k6(CommerceTalkStoreBoardWebViewActivity commerceTalkStoreBoardWebViewActivity) {
        return (ViewGroup) commerceTalkStoreBoardWebViewActivity.findViewById(2131365417);
    }

    public static final FrameLayout l6(CommerceTalkStoreBoardWebViewActivity commerceTalkStoreBoardWebViewActivity) {
        return (FrameLayout) commerceTalkStoreBoardWebViewActivity.findViewById(2131363993);
    }

    private final FrameLayout m6() {
        return (FrameLayout) this.fullScreenView.getValue();
    }

    private final View n6() {
        return (View) this.parentView.getValue();
    }

    private final ProtectionLayout o6() {
        return (ProtectionLayout) this.protectionLayout.getValue();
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
    private final void p6(Intent intent) {
        String stringExtra = intent.getStringExtra("URL");
        if (stringExtra == null) {
            finish();
            return;
        }
        String stringExtra2 = intent.getStringExtra("BillingReferer");
        if (stringExtra2 == null) {
            stringExtra2 = "talk_etc";
        }
        C0623f c0623f = C0623f.a;
        HashMap<String, String> mapF = c0623f.f();
        mapF.put("x-shopping-store-talk-inflow", stringExtra2);
        c0623f.j(D5(), stringExtra, mapF);
        this.billingReferer = stringExtra2;
    }

    public static final View q6(CommerceTalkStoreBoardWebViewActivity commerceTalkStoreBoardWebViewActivity) {
        return commerceTalkStoreBoardWebViewActivity.findViewById(2131366263);
    }

    public static final ProtectionLayout r6(CommerceTalkStoreBoardWebViewActivity commerceTalkStoreBoardWebViewActivity) {
        return commerceTalkStoreBoardWebViewActivity.findViewById(2131366051);
    }

    public static final C3042e s6(CommerceTalkStoreBoardWebViewActivity commerceTalkStoreBoardWebViewActivity) {
        return new C3042e(commerceTalkStoreBoardWebViewActivity.A5(), commerceTalkStoreBoardWebViewActivity, ((g) commerceTalkStoreBoardWebViewActivity).N, commerceTalkStoreBoardWebViewActivity.m6(), null, 16, null);
    }

    public static final b t6(CommerceTalkStoreBoardWebViewActivity commerceTalkStoreBoardWebViewActivity) {
        return commerceTalkStoreBoardWebViewActivity.new b(commerceTalkStoreBoardWebViewActivity.A5(), commerceTalkStoreBoardWebViewActivity.getCommerceCommonErrorRefreshView(), commerceTalkStoreBoardWebViewActivity.getCommerceCommonNativeHeaderView());
    }

    public static final void u6(CommerceTalkStoreBoardWebViewActivity commerceTalkStoreBoardWebViewActivity, String str) {
        if (s.J(str, "false", true)) {
            commerceTalkStoreBoardWebViewActivity.finish();
        }
    }

    @Override // ry0.AbstractC3052o
    /* JADX INFO: renamed from: B5 */
    public ViewGroup getCommerceCommonErrorRefreshView() {
        return (ViewGroup) this.commerceCommonErrorRefreshView.getValue();
    }

    public L0 C4(View contentView, L0 insets) {
        Intrinsics.j(contentView, "contentView");
        Intrinsics.j(insets, "insets");
        G2.b bVarA = S2.L0.a(insets);
        View viewN6 = n6();
        Intrinsics.i(viewN6, "<get-parentView>(...)");
        viewN6.setPadding(bVarA.a, bVarA.b, bVarA.c, bVarA.d);
        L0 l0 = L0.b;
        Intrinsics.i(l0, "with(...)");
        return l0;
    }

    @Override // ry0.AbstractC3052o
    /* JADX INFO: renamed from: C5 */
    public ViewGroup getCommerceCommonNativeHeaderView() {
        return (ViewGroup) this.commerceCommonNativeHeaderView.getValue();
    }

    @Override // ry0.AbstractC3052o
    public C3042e F5() {
        return (C3042e) this.webChromeClient.getValue();
    }

    @Override // ry0.AbstractC3052o
    public AbstractC3058u G5() {
        return (AbstractC3058u) this.webViewClient.getValue();
    }

    @Override // ry0.AbstractC3052o
    public void P5(WebView webView) {
        WebSettings settings;
        super.P5(webView);
        Y5("STOREBOARD");
        if (webView == null || (settings = webView.getSettings()) == null) {
            return;
        }
        settings.setMediaPlaybackRequiresUserGesture(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void Q4() {
        H.a aVar = H.e;
        r.a(this, aVar.d(0, 0), H.a.b(aVar, 0, 0, (Function1) null, 4, (Object) null));
        getWindow().setNavigationBarContrastEnforced(false);
    }

    @Override // ry0.AbstractC3052o
    public void Z5() {
        CustomWebView customWebViewD5 = D5();
        if (customWebViewD5 == null || !customWebViewD5.canGoBack()) {
            CustomWebView customWebViewD52 = D5();
            if (customWebViewD52 != null) {
                customWebViewD52.evaluateJavascript("javascript:(function() {try { return window.webview.canCloseByBackBtn() } catch(e) { return false; }})()", new ValueCallback() { // from class: Dp.h
                    @Override // android.webkit.ValueCallback
                    public final void onReceiveValue(Object obj) {
                        CommerceTalkStoreBoardWebViewActivity.u6(this.a, (String) obj);
                    }
                });
                return;
            }
            return;
        }
        BaseCommerceWebView baseCommerceWebViewD5 = D5();
        if (baseCommerceWebViewD5 != null) {
            baseCommerceWebViewD5.goBack();
        }
    }

    public int a5() {
        return 2131558451;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ry0.AbstractC3052o
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Intent intent = getIntent();
        Intrinsics.i(intent, "getIntent(...)");
        p6(intent);
        ProtectionLayout protectionLayoutO6 = o6();
        Intrinsics.i(protectionLayoutO6, "<get-protectionLayout>(...)");
        h.b(protectionLayoutO6, getStatusBarColor(), 0, 2, null);
    }
}
