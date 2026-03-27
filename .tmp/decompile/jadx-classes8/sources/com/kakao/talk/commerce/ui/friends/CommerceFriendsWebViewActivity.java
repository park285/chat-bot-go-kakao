package com.kakao.talk.commerce.ui.friends;

import EK.s;
import G2.b;
import S2.L0;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.FrameLayout;
import com.kakao.talk.activity.g;
import com.kakao.talk.commerce.base.BaseCommerceWebView;
import com.kakao.talk.commerce.ui.friends.CommerceFriendsWebViewActivity;
import com.kakao.talk.widget.CustomWebView;
import com.kakao.talk.widget.webview.WebViewHelper;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ry0.AbstractC3052o;
import ry0.AbstractC3058u;
import ry0.C0623f;
import ry0.C0710j;
import ry0.C3040c;
import ry0.C3042e;
import sP.v;

/* JADX INFO: compiled from: CommerceFriendsWebViewActivity.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0014\u0010\u0004J\u000f\u0010\u0015\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0015\u0010\u0004J\u0017\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0016\u0010\rR\u001d\u0010\u001c\u001a\u0004\u0018\u00010\u00178VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001c\u0010 \u001a\u0004\u0018\u00010\u00178\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\u001bR#\u0010&\u001a\n \"*\u0004\u0018\u00010!0!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b#\u0010\u0019\u001a\u0004\b$\u0010%R#\u0010*\u001a\n \"*\u0004\u0018\u00010\u000e0\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b'\u0010\u0019\u001a\u0004\b(\u0010)R\u001b\u0010/\u001a\u00020+8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b,\u0010\u0019\u001a\u0004\b-\u0010.R\u001b\u00104\u001a\u0002008VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b1\u0010\u0019\u001a\u0004\b2\u00103R\u0014\u00108\u001a\u0002058TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b6\u00107R\u0014\u0010<\u001a\u0002098VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b:\u0010;¨\u0006="}, d2 = {"Lcom/kakao/talk/commerce/ui/friends/CommerceFriendsWebViewActivity;", "Lpp/o;", "Lcom/kakao/talk/widget/webview/WebViewHelper$UrlProcessResultListener;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/content/Intent;", "intent", "onNewIntent", "(Landroid/content/Intent;)V", "Landroid/view/View;", "contentView", "LS2/L0;", "insets", "C4", "(Landroid/view/View;LS2/L0;)LS2/L0;", "onWebviewFinish", "onBackPressed", "j6", "Landroid/view/ViewGroup;", "Z", "Lkotlin/Lazy;", "B5", "()Landroid/view/ViewGroup;", "commerceCommonErrorRefreshView", "V0", "Landroid/view/ViewGroup;", "C5", "commerceCommonNativeHeaderView", "Landroid/widget/FrameLayout;", "kotlin.jvm.PlatformType", "i1", "h6", "()Landroid/widget/FrameLayout;", "fullScreenView", "x1", "i6", "()Landroid/view/View;", "parentView", "Lpp/e;", "y1", "F5", "()Lpp/e;", "webChromeClient", "Lpp/u;", "A1", "G5", "()Lpp/u;", "webViewClient", "", "a5", "()I", "layoutRes", "", "d5", "()Z", "isUseBaseLayout", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class CommerceFriendsWebViewActivity extends AbstractC3052o implements WebViewHelper.UrlProcessResultListener {

    /* JADX INFO: renamed from: V0, reason: from kotlin metadata */
    public final ViewGroup commerceCommonNativeHeaderView;

    /* JADX INFO: renamed from: Z, reason: from kotlin metadata */
    public final Lazy commerceCommonErrorRefreshView = LazyKt__LazyJVMKt.b(new Function0() { // from class: qp.a
        public final Object invoke() {
            return CommerceFriendsWebViewActivity.f6(this.C);
        }
    });

    /* JADX INFO: renamed from: i1, reason: from kotlin metadata */
    public final Lazy fullScreenView = LazyKt__LazyJVMKt.b(new Function0() { // from class: qp.b
        public final Object invoke() {
            return CommerceFriendsWebViewActivity.g6(this.C);
        }
    });

    /* JADX INFO: renamed from: x1, reason: from kotlin metadata */
    public final Lazy parentView = LazyKt__LazyJVMKt.b(new Function0() { // from class: qp.c
        public final Object invoke() {
            return CommerceFriendsWebViewActivity.k6(this.C);
        }
    });

    /* JADX INFO: renamed from: y1, reason: from kotlin metadata */
    public final Lazy webChromeClient = LazyKt__LazyJVMKt.b(new Function0() { // from class: qp.d
        public final Object invoke() {
            return CommerceFriendsWebViewActivity.l6(this.C);
        }
    });

    /* JADX INFO: renamed from: A1, reason: from kotlin metadata */
    public final Lazy webViewClient = LazyKt__LazyJVMKt.b(new Function0() { // from class: qp.e
        public final Object invoke() {
            return CommerceFriendsWebViewActivity.m6(this.C);
        }
    });

    /* JADX INFO: compiled from: CommerceFriendsWebViewActivity.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J#\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u000b\u0010\fR\u0016\u0010\u000f\u001a\u0004\u0018\u00010\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"com/kakao/talk/commerce/ui/friends/CommerceFriendsWebViewActivity$a", "Lpp/u;", "Landroid/webkit/WebView;", "view", "", "url", "", "shouldOverrideUrlLoading", "(Landroid/webkit/WebView;Ljava/lang/String;)Z", "getBaseUrlHost", "()Ljava/lang/String;", "shouldLoadNative", "(Ljava/lang/String;)Z", "e", "()Landroid/webkit/WebView;", "activityWebView", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class a extends AbstractC3058u {
        public a(C3040c c3040c, ViewGroup viewGroup, ViewGroup viewGroup2) {
            super(c3040c, viewGroup, viewGroup2, CommerceFriendsWebViewActivity.this);
        }

        @Override // ry0.AbstractC3058u
        public WebView e() {
            return CommerceFriendsWebViewActivity.this.D5();
        }

        public String getBaseUrlHost() {
            return C0710j.C0;
        }

        public boolean shouldLoadNative(String url) {
            return !C0623f.a.h(url);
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
        public boolean shouldOverrideUrlLoading(WebView view, String url) {
            if (view == null || url == null) {
                return super.shouldOverrideUrlLoading(view, url);
            }
            Uri uri = Uri.parse(url);
            C0623f c0623f = C0623f.a;
            if (c0623f.g(uri)) {
                c0623f.i(CommerceFriendsWebViewActivity.this.D5(), url);
                return true;
            }
            s sVar = s.a;
            Context context = view.getContext();
            Intrinsics.i(context, "getContext(...)");
            if (s.c(sVar, context, url, false, 4, (Object) null)) {
                return true;
            }
            if ((Intrinsics.e(uri.getHost(), getBaseUrlHost()) || !Er.a.m(uri, CommerceFriendsWebViewActivity.this, null, true)) && !super.shouldOverrideUrlLoading(view, url)) {
                return WebViewHelper.Companion.getInstance().processExternalCustomScheme(CommerceFriendsWebViewActivity.this, url);
            }
            return true;
        }
    }

    public static final ViewGroup f6(CommerceFriendsWebViewActivity commerceFriendsWebViewActivity) {
        return (ViewGroup) commerceFriendsWebViewActivity.findViewById(2131363507);
    }

    public static final FrameLayout g6(CommerceFriendsWebViewActivity commerceFriendsWebViewActivity) {
        return (FrameLayout) commerceFriendsWebViewActivity.findViewById(2131363993);
    }

    public static final View k6(CommerceFriendsWebViewActivity commerceFriendsWebViewActivity) {
        return commerceFriendsWebViewActivity.findViewById(2131366263);
    }

    public static final C3042e l6(CommerceFriendsWebViewActivity commerceFriendsWebViewActivity) {
        return new C3042e(commerceFriendsWebViewActivity.A5(), commerceFriendsWebViewActivity, ((g) commerceFriendsWebViewActivity).N, commerceFriendsWebViewActivity.h6(), null, 16, null);
    }

    public static final a m6(CommerceFriendsWebViewActivity commerceFriendsWebViewActivity) {
        return commerceFriendsWebViewActivity.new a(commerceFriendsWebViewActivity.A5(), commerceFriendsWebViewActivity.B5(), commerceFriendsWebViewActivity.getCommerceCommonNativeHeaderView());
    }

    @Override // ry0.AbstractC3052o
    public ViewGroup B5() {
        return (ViewGroup) this.commerceCommonErrorRefreshView.getValue();
    }

    public L0 C4(View contentView, L0 insets) {
        Intrinsics.j(contentView, "contentView");
        Intrinsics.j(insets, "insets");
        b bVarA = S2.L0.a(insets);
        View viewI6 = i6();
        Intrinsics.i(viewI6, "<get-parentView>(...)");
        viewI6.setPadding(bVarA.a, bVarA.b, bVarA.c, bVarA.d);
        L0 l0 = L0.b;
        Intrinsics.i(l0, "with(...)");
        return l0;
    }

    @Override // ry0.AbstractC3052o
    /* JADX INFO: renamed from: C5, reason: from getter */
    public ViewGroup getCommerceCommonNativeHeaderView() {
        return this.commerceCommonNativeHeaderView;
    }

    @Override // ry0.AbstractC3052o
    public C3042e F5() {
        return (C3042e) this.webChromeClient.getValue();
    }

    @Override // ry0.AbstractC3052o
    public AbstractC3058u G5() {
        return (AbstractC3058u) this.webViewClient.getValue();
    }

    public int a5() {
        return 2131558446;
    }

    @Override // ry0.AbstractC3052o
    public boolean d5() {
        return false;
    }

    public final FrameLayout h6() {
        return (FrameLayout) this.fullScreenView.getValue();
    }

    public final View i6() {
        return (View) this.parentView.getValue();
    }

    public boolean ignoreClosePrams(String str) {
        return WebViewHelper.UrlProcessResultListener.DefaultImpls.ignoreClosePrams(this, str);
    }

    public final void j6(Intent intent) {
        String stringExtra = intent.getStringExtra("url");
        if (stringExtra == null) {
            stringExtra = v.a.y(C0710j.C0, new Object[0]);
        }
        HashMap map = new HashMap();
        map.putAll(WebViewHelper.Companion.getInstance().getKakaotalkAgentHeader());
        BaseCommerceWebView baseCommerceWebViewD5 = D5();
        if (baseCommerceWebViewD5 != null) {
            baseCommerceWebViewD5.loadUrl(stringExtra, map);
        }
    }

    @Override // ry0.AbstractC3052o
    public void onBackPressed() {
        CustomWebView customWebViewD5 = D5();
        if (customWebViewD5 == null || !customWebViewD5.canGoBack()) {
            super.onBackPressed();
            return;
        }
        BaseCommerceWebView baseCommerceWebViewD5 = D5();
        if (baseCommerceWebViewD5 != null) {
            baseCommerceWebViewD5.goBack();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ry0.AbstractC3052o
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Intent intent = getIntent();
        Intrinsics.i(intent, "getIntent(...)");
        j6(intent);
    }

    public void onNewIntent(Intent intent) {
        Intrinsics.j(intent, "intent");
        super/*com.kakao.talk.activity.d*/.onNewIntent(intent);
        j6(intent);
    }

    public void onWebviewFinish() {
        finish();
    }
}
