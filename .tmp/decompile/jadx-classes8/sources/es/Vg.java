package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import androidx.fragment.app.FragmentContainerView;
import com.kakao.talk.core.ui.widget.TdSquareButton;
import com.kakao.talk.core.ui.widget.emptyview.TdEmptyView;

/* JADX INFO: compiled from: TranslationBottomSheetLayoutBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Vg implements H5.a {
    public final RelativeLayout a;
    public final RelativeLayout b;
    public final TdSquareButton c;
    public final RelativeLayout d;
    public final FragmentContainerView e;
    public final View f;
    public final ProgressBar g;
    public final TdEmptyView h;
    public final Xg i;

    public Vg(RelativeLayout relativeLayout, RelativeLayout relativeLayout2, TdSquareButton tdSquareButton, RelativeLayout relativeLayout3, FragmentContainerView fragmentContainerView, View view, ProgressBar progressBar, TdEmptyView tdEmptyView, Xg xg) {
        this.a = relativeLayout;
        this.b = relativeLayout2;
        this.c = tdSquareButton;
        this.d = relativeLayout3;
        this.e = fragmentContainerView;
        this.f = view;
        this.g = progressBar;
        this.h = tdEmptyView;
        this.i = xg;
    }

    public static Vg a(View view) {
        RelativeLayout relativeLayout = (RelativeLayout) view;
        int i = 2131363020;
        TdSquareButton tdSquareButton = (TdSquareButton) H5.b.a(view, 2131363020);
        if (tdSquareButton != null) {
            i = 2131363021;
            RelativeLayout relativeLayout2 = (RelativeLayout) H5.b.a(view, 2131363021);
            if (relativeLayout2 != null) {
                i = 2131363958;
                FragmentContainerView fragmentContainerViewA = H5.b.a(view, 2131363958);
                if (fragmentContainerViewA != null) {
                    i = 2131364102;
                    View viewA = H5.b.a(view, 2131364102);
                    if (viewA != null) {
                        i = 2131366038;
                        ProgressBar progressBar = (ProgressBar) H5.b.a(view, 2131366038);
                        if (progressBar != null) {
                            i = 2131366168;
                            TdEmptyView tdEmptyView = (TdEmptyView) H5.b.a(view, 2131366168);
                            if (tdEmptyView != null) {
                                i = 2131367265;
                                View viewA2 = H5.b.a(view, 2131367265);
                                if (viewA2 != null) {
                                    return new Vg(relativeLayout, relativeLayout, tdSquareButton, relativeLayout2, fragmentContainerViewA, viewA, progressBar, tdEmptyView, Xg.a(viewA2));
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static Vg c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131561638, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.a;
    }
}
