package com.kakao.talk.commerce.ui.gift.mini.sub;

import S2.L0;
import S2.O;
import S2.i0;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import com.kakao.talk.commerce.base.BaseCommerceWebView;
import es.C2198i4;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import ry0.AbstractC3268f;
import ry0.C3040c;
import ry0.C3042e;
import ry0.C3276k;

/* JADX INFO: compiled from: CommerceGiftSubMiniWebViewBottomSheetDialogFragment.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 62\u00020\u0001:\u00017B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J+\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u001b\u0010\u001b\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001d\u0010 \u001a\u0004\u0018\u00010\b8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001d\u0010#\u001a\u0004\u0018\u00010\b8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\u001d\u001a\u0004\b\"\u0010\u001fR\u001d\u0010(\u001a\u0004\u0018\u00010$8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b%\u0010\u001d\u001a\u0004\b&\u0010'R\u001b\u0010-\u001a\u00020)8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b*\u0010\u001d\u001a\u0004\b+\u0010,R\u0014\u00101\u001a\u00020.8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b/\u00100R\u0014\u00105\u001a\u0002028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b3\u00104¨\u00068"}, d2 = {"Lcom/kakao/talk/commerce/ui/gift/mini/sub/a;", "Ltp/f;", "<init>", "()V", "", "Q4", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/content/DialogInterface;", "dialog", "onDismiss", "(Landroid/content/DialogInterface;)V", "Les/i4;", "S", "Lkotlin/properties/ReadOnlyProperty;", "M4", "()Les/i4;", "binding", "T", "Lkotlin/Lazy;", "V3", "()Landroid/view/ViewGroup;", "errorRefreshView", "U", "a4", "nativeHeaderView", "Lpp/e;", "V", "O4", "()Lpp/e;", "webChromeClient", "Ltp/k;", "W", "P4", "()Ltp/k;", "webViewClient", "Lcom/kakao/talk/commerce/base/BaseCommerceWebView;", "T3", "()Lcom/kakao/talk/commerce/base/BaseCommerceWebView;", "commerceWebView", "Lcom/kakao/talk/commerce/ui/gift/mini/sub/CommerceGiftSubMiniWebViewActivity;", "N4", "()Lcom/kakao/talk/commerce/ui/gift/mini/sub/CommerceGiftSubMiniWebViewActivity;", "commerceGiftSubMiniWebViewActivity", "X", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class a extends AbstractC3268f {

    /* JADX INFO: renamed from: S, reason: from kotlin metadata */
    public final ReadOnlyProperty binding = b50.a.a(this, b.C);

    /* JADX INFO: renamed from: T, reason: from kotlin metadata */
    public final Lazy errorRefreshView = LazyKt__LazyJVMKt.b(new Function0() { // from class: up.b
        public final Object invoke() {
            return com.kakao.talk.commerce.ui.gift.mini.sub.a.L4(this.C);
        }
    });

    /* JADX INFO: renamed from: U, reason: from kotlin metadata */
    public final Lazy nativeHeaderView = LazyKt__LazyJVMKt.b(new Function0() { // from class: up.c
        public final Object invoke() {
            return com.kakao.talk.commerce.ui.gift.mini.sub.a.T4(this.C);
        }
    });

    /* JADX INFO: renamed from: V, reason: from kotlin metadata */
    public final Lazy webChromeClient = LazyKt__LazyJVMKt.b(new Function0() { // from class: up.d
        public final Object invoke() {
            return com.kakao.talk.commerce.ui.gift.mini.sub.a.V4(this.C);
        }
    });

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    public final Lazy webViewClient = LazyKt__LazyJVMKt.b(new Function0() { // from class: up.e
        public final Object invoke() {
            return com.kakao.talk.commerce.ui.gift.mini.sub.a.W4(this.C);
        }
    });
    public static final /* synthetic */ KProperty<Object>[] Y = {Reflection.l(new PropertyReference1Impl(a.class, "binding", "getBinding()Lcom/kakao/talk/databinding/FragmentCommerceGiftSubMiniWebviewForBottomSheetBinding;", 0))};

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int Z = 8;

    /* JADX INFO: renamed from: com.kakao.talk.commerce.ui.gift.mini.sub.a$a, reason: collision with other inner class name and from kotlin metadata */
    /* JADX INFO: compiled from: CommerceGiftSubMiniWebViewBottomSheetDialogFragment.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/kakao/talk/commerce/ui/gift/mini/sub/a$a;", "", "<init>", "()V", "", "url", "title", "Lcom/kakao/talk/commerce/ui/gift/mini/sub/a;", "a", "(Ljava/lang/String;Ljava/lang/String;)Lcom/kakao/talk/commerce/ui/gift/mini/sub/a;", "EXTRA_URL", "Ljava/lang/String;", "EXTRA_TITLE", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final a a(String url, String title) {
            Intrinsics.j(url, "url");
            a aVar = new a();
            aVar.setArguments(N2.c.b(new Pair[]{TuplesKt.a("EXTRA_URL", url), TuplesKt.a("EXTRA_TITLE", title)}));
            return aVar;
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: CommerceGiftSubMiniWebViewBottomSheetDialogFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class b extends FunctionReferenceImpl implements Function1<View, C2198i4> {
        public static final b C = new b();

        public b() {
            super(1, C2198i4.class, "bind", "bind(Landroid/view/View;)Lcom/kakao/talk/databinding/FragmentCommerceGiftSubMiniWebviewForBottomSheetBinding;", 0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C2198i4 invoke(View view) {
            Intrinsics.j(view, "p0");
            return C2198i4.a(view);
        }
    }

    /* JADX INFO: compiled from: CommerceGiftSubMiniWebViewBottomSheetDialogFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class d implements O {
        public d() {
        }

        public final L0 a(View view, L0 l0) {
            Intrinsics.j(view, "v");
            Intrinsics.j(l0, "windowInsets");
            G2.b bVarF = l0.f(L0.m.h() | L0.m.b());
            Intrinsics.i(bVarF, "getInsets(...)");
            view.setPadding(bVarF.a, bVarF.b, bVarF.c, view.getPaddingBottom());
            View viewB4 = a.this.b4();
            viewB4.setPadding(viewB4.getPaddingLeft(), viewB4.getPaddingTop(), viewB4.getPaddingRight(), bVarF.d);
            AbstractC3268f.v4(a.this, 100L, 0.0f, 2, null);
            return l0;
        }
    }

    /* JADX INFO: compiled from: CommerceGiftSubMiniWebViewBottomSheetDialogFragment.kt */
    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J3\u0010\u000b\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"com/kakao/talk/commerce/ui/gift/mini/sub/a$e", "Lpp/e;", "", "skipWaitingDialog", "()Z", "Landroid/webkit/WebView;", "view", "isDialog", "isUserGesture", "Landroid/os/Message;", "resultMsg", "onCreateWindow", "(Landroid/webkit/WebView;ZZLandroid/os/Message;)Z", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class e extends C3042e {
        /* JADX WARN: Multi-variable type inference failed */
        public e(C3040c c3040c, CommerceGiftSubMiniWebViewActivity commerceGiftSubMiniWebViewActivity, ProgressBar progressBar, BaseCommerceWebView baseCommerceWebView) {
            super(c3040c, commerceGiftSubMiniWebViewActivity, progressBar, null, baseCommerceWebView, 8, null);
        }

        @Override // ry0.C3042e
        public boolean onCreateWindow(WebView view, boolean isDialog, boolean isUserGesture, Message resultMsg) {
            WebView.HitTestResult hitTestResult = view != null ? view.getHitTestResult() : null;
            if (hitTestResult == null || hitTestResult.getType() != 7) {
                return super.onCreateWindow(view, isDialog, isUserGesture, resultMsg);
            }
            String extra = hitTestResult.getExtra();
            if (extra == null) {
                return super.onCreateWindow(view, isDialog, isUserGesture, resultMsg);
            }
            view.loadUrl(extra);
            return true;
        }

        public boolean skipWaitingDialog() {
            return true;
        }
    }

    /* JADX INFO: compiled from: CommerceGiftSubMiniWebViewBottomSheetDialogFragment.kt */
    @Metadata(d1 = {"\u0000-\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J#\u0010\u000b\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"com/kakao/talk/commerce/ui/gift/mini/sub/a$f", "Ltp/k;", "Landroid/net/Uri;", "uri", "", "i", "(Landroid/net/Uri;)Z", "Landroid/webkit/WebView;", "view", "", "url", "shouldOverrideUrlLoading", "(Landroid/webkit/WebView;Ljava/lang/String;)Z", "webView", "", "onPageFinished", "(Landroid/webkit/WebView;Ljava/lang/String;)V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class f extends C3276k {
        public f(CommerceGiftSubMiniWebViewActivity commerceGiftSubMiniWebViewActivity, ViewGroup viewGroup, ViewGroup viewGroup2, Function1<? super C3276k.a, Unit> function1) {
            super(commerceGiftSubMiniWebViewActivity, viewGroup, viewGroup2, function1);
        }

        @Override // ry0.AbstractC3058u
        public boolean i(Uri uri) {
            Intrinsics.j(uri, "uri");
            return true;
        }

        @Override // ry0.C3276k, rp.L, ry0.AbstractC3058u
        public void onPageFinished(WebView webView, String url) {
            super.onPageFinished(webView, url);
            if (!a.this.isAdded() || a.this.getView() == null) {
                return;
            }
            ProgressBar progressBar = a.this.M4().e;
            Intrinsics.i(progressBar, "progressBar");
            progressBar.setVisibility(8);
        }

        @Override // ry0.C3276k
        public boolean shouldOverrideUrlLoading(WebView view, String url) {
            Uri uri;
            String host;
            if (url == null || (uri = Uri.parse(url)) == null) {
                return super.shouldOverrideUrlLoading(view, url);
            }
            String scheme = uri.getScheme();
            if (scheme != null && scheme.hashCode() == 96801 && scheme.equals("app") && (host = uri.getHost()) != null && host.hashCode() == 3172656 && host.equals("gift")) {
                List<String> pathSegments = uri.getPathSegments();
                Intrinsics.i(pathSegments, "getPathSegments(...)");
                if (Intrinsics.e((String) CollectionsKt.getOrNull(pathSegments, 0), "sub")) {
                    List<String> pathSegments2 = uri.getPathSegments();
                    Intrinsics.i(pathSegments2, "getPathSegments(...)");
                    if (Intrinsics.e((String) CollectionsKt.getOrNull(pathSegments2, 1), "closeWebView")) {
                        a.this.N4().G6(uri.getQueryParameter("response"));
                        return true;
                    }
                }
            }
            return super.shouldOverrideUrlLoading(view, url);
        }
    }

    public static final ViewGroup L4(a aVar) {
        return (ViewGroup) aVar.M4().getRoot().findViewById(2131363507);
    }

    private final void Q4() {
        String string;
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString("EXTRA_TITLE")) == null) {
            M4().d.d.setText("");
        } else {
            M4().d.d.setText(string);
        }
        M4().d.c.setOnClickListener(new View.OnClickListener() { // from class: up.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                com.kakao.talk.commerce.ui.gift.mini.sub.a.R4(this.C, view);
            }
        });
        M4().d.b.setOnClickListener(new View.OnClickListener() { // from class: up.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                com.kakao.talk.commerce.ui.gift.mini.sub.a.S4(this.C, view);
            }
        });
    }

    public static final void R4(a aVar, View view) {
        aVar.N4().z5();
    }

    public static final void S4(a aVar, View view) {
        if (aVar.T3().canGoBack()) {
            aVar.T3().goBack();
        } else {
            aVar.N4().z5();
        }
    }

    public static final ViewGroup T4(a aVar) {
        return (ViewGroup) aVar.M4().getRoot().findViewById(2131365417);
    }

    public static final L0 U4(View view, L0 l0) {
        Intrinsics.j(view, "<unused var>");
        Intrinsics.j(l0, "windowInsets");
        return l0;
    }

    public static final e V4(a aVar) {
        return new e(aVar.O3(), aVar.N4(), aVar.M4().e, aVar.M4().f);
    }

    public static final f W4(final a aVar) {
        return aVar.new f(aVar.N4(), aVar.V3(), aVar.a4(), new Function1() { // from class: up.f
            public final Object invoke(Object obj) {
                return com.kakao.talk.commerce.ui.gift.mini.sub.a.X4(this.C, (C3276k.a) obj);
            }
        });
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit X4(final a aVar, C3276k.a aVar2) throws NoWhenBranchMatchedException {
        Intrinsics.j(aVar2, "event");
        if (Intrinsics.e(aVar2, C3276k.a.C0498a.a)) {
            aVar.dismiss();
        } else if (aVar2 instanceof C3276k.a.Refresh) {
            CommerceGiftSubMiniWebViewActivity commerceGiftSubMiniWebViewActivityN4 = aVar.N4();
            Intent intent = aVar.requireActivity().getIntent();
            Intrinsics.i(intent, "getIntent(...)");
            commerceGiftSubMiniWebViewActivityN4.o6(intent);
        } else if (aVar2 instanceof C3276k.a.UpdateBottomSheetHeight) {
            aVar.c4().x2(((C3276k.a.UpdateBottomSheetHeight) aVar2).getHeight());
        } else if (aVar2 instanceof C3276k.a.UpdateRegExpression) {
            aVar.c4().v2(((C3276k.a.UpdateRegExpression) aVar2).getEncodedParams());
        } else if (aVar2 instanceof C3276k.a.UpdateBottomSheetHeightIfNeeded) {
            aVar.c4().A2(((C3276k.a.UpdateBottomSheetHeightIfNeeded) aVar2).getUrl());
        } else {
            if (!(aVar2 instanceof C3276k.a.b)) {
                throw new NoWhenBranchMatchedException();
            }
            ViewGroup viewGroupA4 = aVar.a4();
            if (viewGroupA4 != null) {
                viewGroupA4.post(new Runnable() { // from class: up.i
                    @Override // java.lang.Runnable
                    public final void run() {
                        com.kakao.talk.commerce.ui.gift.mini.sub.a.Y4(this.C);
                    }
                });
            }
        }
        return Unit.a;
    }

    public static final void Y4(a aVar) {
        AbstractC3268f.v4(aVar, 100L, 0.0f, 2, null);
    }

    public final C2198i4 M4() {
        Object value = this.binding.getValue(this, Y[0]);
        Intrinsics.i(value, "getValue(...)");
        return (C2198i4) value;
    }

    public final CommerceGiftSubMiniWebViewActivity N4() {
        CommerceGiftSubMiniWebViewActivity commerceGiftSubMiniWebViewActivityRequireActivity = requireActivity();
        Intrinsics.h(commerceGiftSubMiniWebViewActivityRequireActivity, "null cannot be cast to non-null type com.kakao.talk.commerce.ui.gift.mini.sub.CommerceGiftSubMiniWebViewActivity");
        return commerceGiftSubMiniWebViewActivityRequireActivity;
    }

    public C3042e O4() {
        return (C3042e) this.webChromeClient.getValue();
    }

    public C3276k P4() {
        return (C3276k) this.webViewClient.getValue();
    }

    @Override // ry0.AbstractC3268f
    public BaseCommerceWebView T3() {
        BaseCommerceWebView baseCommerceWebView = M4().f;
        Intrinsics.i(baseCommerceWebView, "webview");
        return baseCommerceWebView;
    }

    @Override // ry0.AbstractC3268f
    public ViewGroup V3() {
        return (ViewGroup) this.errorRefreshView.getValue();
    }

    @Override // ry0.AbstractC3268f
    public ViewGroup a4() {
        return (ViewGroup) this.nativeHeaderView.getValue();
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.j(inflater, "inflater");
        View viewInflate = inflater.inflate(2131559471, container, false);
        t4(viewInflate.getRootView());
        r4(viewInflate.findViewById(2131364102));
        View viewB4 = b4();
        Intrinsics.h(viewB4, "null cannot be cast to non-null type android.widget.FrameLayout");
        return (FrameLayout) viewB4;
    }

    @Override // ry0.AbstractC3268f
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.j(dialog, "dialog");
        super.onDismiss(dialog);
        N4().z5();
    }

    @Override // ry0.AbstractC3268f
    public void onViewCreated(View view, Bundle savedInstanceState) {
        String string;
        Intrinsics.j(view, "view");
        super.onViewCreated(view, savedInstanceState);
        c4().w2(100);
        CommerceGiftSubMiniWebViewActivity commerceGiftSubMiniWebViewActivityN4 = N4();
        commerceGiftSubMiniWebViewActivityN4.Y5("GIFT-MINI-SUB");
        commerceGiftSubMiniWebViewActivityN4.P5(commerceGiftSubMiniWebViewActivityN4.D5());
        Bundle arguments = getArguments();
        if (arguments != null && (string = arguments.getString("EXTRA_URL")) != null) {
            if (!N20.c.g(string, new String[]{".kakao.com"})) {
                dismiss();
            }
            T3().loadUrl(string);
        }
        Q4();
        Object parent = M4().getRoot().getParent();
        View view2 = parent instanceof View ? (View) parent : null;
        if (view2 != null) {
            i0.H0(view2, new O() { // from class: up.a
                public final L0 a(View view3, L0 l0) {
                    return com.kakao.talk.commerce.ui.gift.mini.sub.a.U4(view3, l0);
                }
            });
        }
        FrameLayout root = M4().getRoot();
        Intrinsics.i(root, "getRoot(...)");
        if (root.isAttachedToWindow()) {
            i0.H0(root.getRootView(), new d());
        } else {
            root.addOnAttachStateChangeListener(new c(root, this));
        }
    }

    /* JADX INFO: compiled from: View.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"com/kakao/talk/commerce/ui/gift/mini/sub/a$c", "Landroid/view/View$OnAttachStateChangeListener;", "Landroid/view/View;", "view", "", "onViewAttachedToWindow", "(Landroid/view/View;)V", "onViewDetachedFromWindow", "core-ktx_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class c implements View.OnAttachStateChangeListener {
        public final /* synthetic */ View C;
        public final /* synthetic */ a D;

        public c(View view, a aVar) {
            this.C = view;
            this.D = aVar;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            this.C.removeOnAttachStateChangeListener(this);
            i0.H0(view.getRootView(), this.D.new d());
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }
}
