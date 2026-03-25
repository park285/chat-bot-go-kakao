package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentContainerView;
import com.kakao.talk.theme.widget.ThemeView;

/* JADX INFO: renamed from: es.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ActivityMainBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2389t implements H5.a {
    public final ConstraintLayout a;
    public final ConstraintLayout b;
    public final ThemeView c;
    public final FragmentContainerView d;
    public final FragmentContainerView e;
    public final ConstraintLayout f;
    public final TextView g;
    public final FrameLayout h;

    public C2389t(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ThemeView themeView, FragmentContainerView fragmentContainerView, FragmentContainerView fragmentContainerView2, ConstraintLayout constraintLayout3, TextView textView, FrameLayout frameLayout) {
        this.a = constraintLayout;
        this.b = constraintLayout2;
        this.c = themeView;
        this.d = fragmentContainerView;
        this.e = fragmentContainerView2;
        this.f = constraintLayout3;
        this.g = textView;
        this.h = frameLayout;
    }

    public static C2389t a(View view) {
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        int i = 2131363264;
        ThemeView themeViewA = H5.b.a(view, 2131363264);
        if (themeViewA != null) {
            i = 2131365173;
            FragmentContainerView fragmentContainerViewA = H5.b.a(view, 2131365173);
            if (fragmentContainerViewA != null) {
                i = 2131366399;
                FragmentContainerView fragmentContainerViewA2 = H5.b.a(view, 2131366399);
                if (fragmentContainerViewA2 != null) {
                    i = 2131366400;
                    ConstraintLayout constraintLayoutA = H5.b.a(view, 2131366400);
                    if (constraintLayoutA != null) {
                        i = 2131367578;
                        TextView textView = (TextView) H5.b.a(view, 2131367578);
                        if (textView != null) {
                            i = 2131367579;
                            FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131367579);
                            if (frameLayout != null) {
                                return new C2389t(constraintLayout, constraintLayout, themeViewA, fragmentContainerViewA, fragmentContainerViewA2, constraintLayoutA, textView, frameLayout);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2389t c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static C2389t d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131558467, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.a;
    }
}
