package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ProgressBar;
import androidx.core.view.insets.ProtectionLayout;
import com.kakao.talk.activity.main.MainTabAppBarLayout;
import com.kakao.talk.commerce.ui.shopper.CommerceShopperRefreshLayout;
import com.kakao.talk.core.ui.widget.TdAppBar;
import com.kakao.talk.core.ui.widget.emptyview.TdEmptyView;

/* JADX INFO: renamed from: es.j4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FragmentCommerceShopperTabBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2215j4 implements H5.a {
    public final ProtectionLayout a;
    public final MainTabAppBarLayout b;
    public final ProgressBar c;
    public final ProtectionLayout d;
    public final TdEmptyView e;
    public final CommerceShopperRefreshLayout f;
    public final TdAppBar g;
    public final ViewStub h;

    public C2215j4(ProtectionLayout protectionLayout, MainTabAppBarLayout mainTabAppBarLayout, ProgressBar progressBar, ProtectionLayout protectionLayout2, TdEmptyView tdEmptyView, CommerceShopperRefreshLayout commerceShopperRefreshLayout, TdAppBar tdAppBar, ViewStub viewStub) {
        this.a = protectionLayout;
        this.b = mainTabAppBarLayout;
        this.c = progressBar;
        this.d = protectionLayout2;
        this.e = tdEmptyView;
        this.f = commerceShopperRefreshLayout;
        this.g = tdAppBar;
        this.h = viewStub;
    }

    public static C2215j4 a(View view) {
        int i = 2131362085;
        MainTabAppBarLayout mainTabAppBarLayoutA = H5.b.a(view, 2131362085);
        if (mainTabAppBarLayoutA != null) {
            i = 2131366038;
            ProgressBar progressBar = (ProgressBar) H5.b.a(view, 2131366038);
            if (progressBar != null) {
                ProtectionLayout protectionLayout = (ProtectionLayout) view;
                i = 2131366168;
                TdEmptyView tdEmptyView = (TdEmptyView) H5.b.a(view, 2131366168);
                if (tdEmptyView != null) {
                    i = 2131366859;
                    CommerceShopperRefreshLayout commerceShopperRefreshLayout = (CommerceShopperRefreshLayout) H5.b.a(view, 2131366859);
                    if (commerceShopperRefreshLayout != null) {
                        i = 2131367184;
                        TdAppBar tdAppBar = (TdAppBar) H5.b.a(view, 2131367184);
                        if (tdAppBar != null) {
                            i = 2131367803;
                            ViewStub viewStub = (ViewStub) H5.b.a(view, 2131367803);
                            if (viewStub != null) {
                                return new C2215j4(protectionLayout, mainTabAppBarLayoutA, progressBar, protectionLayout, tdEmptyView, commerceShopperRefreshLayout, tdAppBar, viewStub);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2215j4 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static C2215j4 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559472, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ProtectionLayout getRoot() {
        return this.a;
    }
}
