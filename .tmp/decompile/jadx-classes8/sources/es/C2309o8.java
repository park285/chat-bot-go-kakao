package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.insets.ProtectionLayout;
import com.kakao.talk.activity.main.MainTabAppBarLayout;
import com.kakao.talk.core.ui.widget.TdAppBar;
import com.kakao.talk.core.ui.widget.emptyview.TdEmptyView;
import com.kakao.talk.web.EasyWebLayout;

/* JADX INFO: renamed from: es.o8, reason: case insensitive filesystem */
/* JADX INFO: compiled from: JpEasyWebViewLayoutBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2309o8 implements H5.a {
    public final ProtectionLayout a;
    public final MainTabAppBarLayout b;
    public final EasyWebLayout c;
    public final TdEmptyView d;
    public final ProtectionLayout e;
    public final TdAppBar f;

    public C2309o8(ProtectionLayout protectionLayout, MainTabAppBarLayout mainTabAppBarLayout, EasyWebLayout easyWebLayout, TdEmptyView tdEmptyView, ProtectionLayout protectionLayout2, TdAppBar tdAppBar) {
        this.a = protectionLayout;
        this.b = mainTabAppBarLayout;
        this.c = easyWebLayout;
        this.d = tdEmptyView;
        this.e = protectionLayout2;
        this.f = tdAppBar;
    }

    public static C2309o8 a(View view) {
        int i = 2131362078;
        MainTabAppBarLayout mainTabAppBarLayoutA = H5.b.a(view, 2131362078);
        if (mainTabAppBarLayoutA != null) {
            i = 2131363341;
            EasyWebLayout easyWebLayoutA = H5.b.a(view, 2131363341);
            if (easyWebLayoutA != null) {
                i = 2131363464;
                TdEmptyView tdEmptyView = (TdEmptyView) H5.b.a(view, 2131363464);
                if (tdEmptyView != null) {
                    ProtectionLayout protectionLayout = (ProtectionLayout) view;
                    i = 2131367184;
                    TdAppBar tdAppBar = (TdAppBar) H5.b.a(view, 2131367184);
                    if (tdAppBar != null) {
                        return new C2309o8(protectionLayout, mainTabAppBarLayoutA, easyWebLayoutA, tdEmptyView, protectionLayout, tdAppBar);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2309o8 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560096, viewGroup, false);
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
