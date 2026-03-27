package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.kakao.talk.core.ui.widget.emptyview.TdEmptyView;
import com.kakao.talk.web.EasyWebLayout;

/* JADX INFO: renamed from: es.n8, reason: case insensitive filesystem */
/* JADX INFO: compiled from: JpCommonWebViewLayoutBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2291n8 implements H5.a {
    public final FrameLayout a;
    public final EasyWebLayout b;
    public final TdEmptyView c;

    public C2291n8(FrameLayout frameLayout, EasyWebLayout easyWebLayout, TdEmptyView tdEmptyView) {
        this.a = frameLayout;
        this.b = easyWebLayout;
        this.c = tdEmptyView;
    }

    public static C2291n8 a(View view) {
        int i = 2131363341;
        EasyWebLayout easyWebLayoutA = H5.b.a(view, 2131363341);
        if (easyWebLayoutA != null) {
            i = 2131363464;
            TdEmptyView tdEmptyView = (TdEmptyView) H5.b.a(view, 2131363464);
            if (tdEmptyView != null) {
                return new C2291n8((FrameLayout) view, easyWebLayoutA, tdEmptyView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2291n8 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static C2291n8 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560095, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FrameLayout getRoot() {
        return this.a;
    }
}
