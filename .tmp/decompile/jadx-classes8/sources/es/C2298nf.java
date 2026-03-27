package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.google.android.material.tabs.TabLayout;
import com.kakao.talk.theme.widget.ThemeTextView;

/* JADX INFO: renamed from: es.nf, reason: case insensitive filesystem */
/* JADX INFO: compiled from: QrMainActivityBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2298nf implements H5.a {
    public final LinearLayout a;
    public final LinearLayout b;
    public final FrameLayout c;
    public final View d;
    public final TabLayout e;
    public final LinearLayout f;
    public final ThemeTextView g;
    public final ThemeTextView h;

    public C2298nf(LinearLayout linearLayout, LinearLayout linearLayout2, FrameLayout frameLayout, View view, TabLayout tabLayout, LinearLayout linearLayout3, ThemeTextView themeTextView, ThemeTextView themeTextView2) {
        this.a = linearLayout;
        this.b = linearLayout2;
        this.c = frameLayout;
        this.d = view;
        this.e = tabLayout;
        this.f = linearLayout3;
        this.g = themeTextView;
        this.h = themeTextView2;
    }

    public static C2298nf a(View view) {
        int i = 2131362302;
        LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131362302);
        if (linearLayout != null) {
            i = 2131362999;
            FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131362999);
            if (frameLayout != null) {
                i = 2131363264;
                View viewA = H5.b.a(view, 2131363264);
                if (viewA != null) {
                    i = 2131366879;
                    TabLayout tabLayoutA = H5.b.a(view, 2131366879);
                    if (tabLayoutA != null) {
                        i = 2131367006;
                        LinearLayout linearLayout2 = (LinearLayout) H5.b.a(view, 2131367006);
                        if (linearLayout2 != null) {
                            i = 2131367354;
                            ThemeTextView themeTextViewA = H5.b.a(view, 2131367354);
                            if (themeTextViewA != null) {
                                i = 2131367466;
                                ThemeTextView themeTextViewA2 = H5.b.a(view, 2131367466);
                                if (themeTextViewA2 != null) {
                                    return new C2298nf((LinearLayout) view, linearLayout, frameLayout, viewA, tabLayoutA, linearLayout2, themeTextViewA, themeTextViewA2);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2298nf c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static C2298nf d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560917, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.a;
    }
}
