package es;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.kakao.talk.core.ui.widget.TdCheckBox;
import com.kakao.talk.theme.widget.ThemeButton;
import com.kakao.talk.theme.widget.ThemeRelativeLayout;
import com.kakao.talk.theme.widget.ThemeTextView;
import com.kakao.talk.widget.CheckableLinearLayout;

/* JADX INFO: renamed from: es.o0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AudioBottomSheetFragmentBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2301o0 implements H5.a {
    public final LinearLayout a;
    public final FrameLayout b;
    public final RecyclerView c;
    public final ThemeButton d;
    public final TdCheckBox e;
    public final ThemeButton f;
    public final AppCompatImageButton g;
    public final AppCompatImageButton h;
    public final ThemeTextView i;
    public final AppCompatImageButton j;
    public final ThemeButton k;
    public final CheckableLinearLayout l;
    public final ThemeTextView m;
    public final ConstraintLayout n;
    public final TextView o;
    public final ThemeRelativeLayout p;

    public C2301o0(LinearLayout linearLayout, FrameLayout frameLayout, RecyclerView recyclerView, ThemeButton themeButton, TdCheckBox tdCheckBox, ThemeButton themeButton2, AppCompatImageButton appCompatImageButton, AppCompatImageButton appCompatImageButton2, ThemeTextView themeTextView, AppCompatImageButton appCompatImageButton3, ThemeButton themeButton3, CheckableLinearLayout checkableLinearLayout, ThemeTextView themeTextView2, ConstraintLayout constraintLayout, TextView textView, ThemeRelativeLayout themeRelativeLayout) {
        this.a = linearLayout;
        this.b = frameLayout;
        this.c = recyclerView;
        this.d = themeButton;
        this.e = tdCheckBox;
        this.f = themeButton2;
        this.g = appCompatImageButton;
        this.h = appCompatImageButton2;
        this.i = themeTextView;
        this.j = appCompatImageButton3;
        this.k = themeButton3;
        this.l = checkableLinearLayout;
        this.m = themeTextView2;
        this.n = constraintLayout;
        this.o = textView;
        this.p = themeRelativeLayout;
    }

    public static C2301o0 a(View view) {
        int i = 2131362059;
        FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131362059);
        if (frameLayout != null) {
            i = 2131362060;
            RecyclerView recyclerViewA = H5.b.a(view, 2131362060);
            if (recyclerViewA != null) {
                i = 2131362567;
                ThemeButton themeButtonA = H5.b.a(view, 2131362567);
                if (themeButtonA != null) {
                    i = 2131362686;
                    TdCheckBox tdCheckBox = (TdCheckBox) H5.b.a(view, 2131362686);
                    if (tdCheckBox != null) {
                        i = 2131365819;
                        ThemeButton themeButtonA2 = H5.b.a(view, 2131365819);
                        if (themeButtonA2 != null) {
                            i = 2131366142;
                            AppCompatImageButton appCompatImageButtonA = H5.b.a(view, 2131366142);
                            if (appCompatImageButtonA != null) {
                                i = 2131366143;
                                AppCompatImageButton appCompatImageButtonA2 = H5.b.a(view, 2131366143);
                                if (appCompatImageButtonA2 != null) {
                                    i = 2131366145;
                                    ThemeTextView themeTextViewA = H5.b.a(view, 2131366145);
                                    if (themeTextViewA != null) {
                                        i = 2131366146;
                                        AppCompatImageButton appCompatImageButtonA3 = H5.b.a(view, 2131366146);
                                        if (appCompatImageButtonA3 != null) {
                                            i = 2131366445;
                                            ThemeButton themeButtonA3 = H5.b.a(view, 2131366445);
                                            if (themeButtonA3 != null) {
                                                i = 2131366579;
                                                CheckableLinearLayout checkableLinearLayoutA = H5.b.a(view, 2131366579);
                                                if (checkableLinearLayoutA != null) {
                                                    i = 2131366677;
                                                    ThemeTextView themeTextViewA2 = H5.b.a(view, 2131366677);
                                                    if (themeTextViewA2 != null) {
                                                        i = 2131367255;
                                                        ConstraintLayout constraintLayoutA = H5.b.a(view, 2131367255);
                                                        if (constraintLayoutA != null) {
                                                            i = 2131367505;
                                                            TextView textView = (TextView) H5.b.a(view, 2131367505);
                                                            if (textView != null) {
                                                                i = 2131367778;
                                                                ThemeRelativeLayout themeRelativeLayoutA = H5.b.a(view, 2131367778);
                                                                if (themeRelativeLayoutA != null) {
                                                                    return new C2301o0((LinearLayout) view, frameLayout, recyclerViewA, themeButtonA, tdCheckBox, themeButtonA2, appCompatImageButtonA, appCompatImageButtonA2, themeTextViewA, appCompatImageButtonA3, themeButtonA3, checkableLinearLayoutA, themeTextViewA2, constraintLayoutA, textView, themeRelativeLayoutA);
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
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.a;
    }
}
