package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.kakao.talk.core.ui.widget.TdCheckBox;
import com.kakao.talk.theme.widget.ThemeTextView;
import com.kakao.talk.theme.widget.ThemeToolBar;
import com.kakao.talk.widget.SafeViewPager;

/* JADX INFO: compiled from: MediaEditViewLayoutBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class M9 implements H5.a {
    public final LinearLayout a;
    public final FrameLayout b;
    public final H9 c;
    public final View d;
    public final ThemeTextView e;
    public final J9 f;
    public final I9 g;
    public final SafeViewPager h;
    public final ImageButton i;
    public final TextView j;
    public final TdCheckBox k;
    public final ThemeTextView l;
    public final ThemeTextView m;
    public final L9 n;
    public final ThemeToolBar o;

    public M9(LinearLayout linearLayout, FrameLayout frameLayout, H9 h9, View view, ThemeTextView themeTextView, J9 j9, I9 i9, SafeViewPager safeViewPager, ImageButton imageButton, TextView textView, TdCheckBox tdCheckBox, ThemeTextView themeTextView2, ThemeTextView themeTextView3, L9 l9, ThemeToolBar themeToolBar) {
        this.a = linearLayout;
        this.b = frameLayout;
        this.c = h9;
        this.d = view;
        this.e = themeTextView;
        this.f = j9;
        this.g = i9;
        this.h = safeViewPager;
        this.i = imageButton;
        this.j = textView;
        this.k = tdCheckBox;
        this.l = themeTextView2;
        this.m = themeTextView3;
        this.n = l9;
        this.o = themeToolBar;
    }

    public static M9 a(View view) {
        int i = 2131362315;
        FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131362315);
        if (frameLayout != null) {
            i = 2131362903;
            View viewA = H5.b.a(view, 2131362903);
            if (viewA != null) {
                H9 h9A = H9.a(viewA);
                i = 2131363242;
                View viewA2 = H5.b.a(view, 2131363242);
                if (viewA2 != null) {
                    i = 2131364264;
                    ThemeTextView themeTextViewA = H5.b.a(view, 2131364264);
                    if (themeTextViewA != null) {
                        i = 2131365175;
                        View viewA3 = H5.b.a(view, 2131365175);
                        if (viewA3 != null) {
                            J9 j9A = J9.a(viewA3);
                            i = 2131365232;
                            View viewA4 = H5.b.a(view, 2131365232);
                            if (viewA4 != null) {
                                I9 i9A = I9.a(viewA4);
                                i = 2131365670;
                                SafeViewPager safeViewPagerA = H5.b.a(view, 2131365670);
                                if (safeViewPagerA != null) {
                                    i = 2131366310;
                                    ImageButton imageButton = (ImageButton) H5.b.a(view, 2131366310);
                                    if (imageButton != null) {
                                        i = 2131366419;
                                        TextView textView = (TextView) H5.b.a(view, 2131366419);
                                        if (textView != null) {
                                            i = 2131366420;
                                            TdCheckBox tdCheckBox = (TdCheckBox) H5.b.a(view, 2131366420);
                                            if (tdCheckBox != null) {
                                                i = 2131366429;
                                                ThemeTextView themeTextViewA2 = H5.b.a(view, 2131366429);
                                                if (themeTextViewA2 != null) {
                                                    i = 2131366448;
                                                    ThemeTextView themeTextViewA3 = H5.b.a(view, 2131366448);
                                                    if (themeTextViewA3 != null) {
                                                        i = 2131366800;
                                                        View viewA5 = H5.b.a(view, 2131366800);
                                                        if (viewA5 != null) {
                                                            L9 l9A = L9.a(viewA5);
                                                            i = 2131367184;
                                                            ThemeToolBar themeToolBarA = H5.b.a(view, 2131367184);
                                                            if (themeToolBarA != null) {
                                                                return new M9((LinearLayout) view, frameLayout, h9A, viewA2, themeTextViewA, j9A, i9A, safeViewPagerA, imageButton, textView, tdCheckBox, themeTextViewA2, themeTextViewA3, l9A, themeToolBarA);
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static M9 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560425, viewGroup, false);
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
