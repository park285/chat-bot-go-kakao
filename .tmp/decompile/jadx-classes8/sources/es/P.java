package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.insets.ProtectionLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.kakao.talk.core.ui.widget.emptyview.TdEmptyView;
import com.kakao.talk.core.ui.widget.topshadow.TopShadow;
import com.kakao.talk.widget.InputBoxWidget;

/* JADX INFO: compiled from: ActivitySettingSearchBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class P implements H5.a {
    public final ProtectionLayout a;
    public final TdEmptyView b;
    public final RecyclerView c;
    public final InputBoxWidget d;
    public final Toolbar e;
    public final TopShadow f;

    public P(ProtectionLayout protectionLayout, TdEmptyView tdEmptyView, RecyclerView recyclerView, InputBoxWidget inputBoxWidget, Toolbar toolbar, TopShadow topShadow) {
        this.a = protectionLayout;
        this.b = tdEmptyView;
        this.c = recyclerView;
        this.d = inputBoxWidget;
        this.e = toolbar;
        this.f = topShadow;
    }

    public static P a(View view) {
        int i = 2131363469;
        TdEmptyView tdEmptyView = (TdEmptyView) H5.b.a(view, 2131363469);
        if (tdEmptyView != null) {
            i = 2131366152;
            RecyclerView recyclerViewA = H5.b.a(view, 2131366152);
            if (recyclerViewA != null) {
                i = 2131367170;
                InputBoxWidget inputBoxWidgetA = H5.b.a(view, 2131367170);
                if (inputBoxWidgetA != null) {
                    i = 2131367184;
                    Toolbar toolbarA = H5.b.a(view, 2131367184);
                    if (toolbarA != null) {
                        i = 2131367240;
                        TopShadow topShadow = (TopShadow) H5.b.a(view, 2131367240);
                        if (topShadow != null) {
                            return new P((ProtectionLayout) view, tdEmptyView, recyclerViewA, inputBoxWidgetA, toolbarA, topShadow);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static P c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static P d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131558495, viewGroup, false);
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
