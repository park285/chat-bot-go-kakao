package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.core.ui.widget.TdSquareButton;
import com.kakao.talk.theme.widget.ThemeTextView;
import com.kakao.talk.widget.ProfileView;

/* JADX INFO: renamed from: es.t8, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LayoutAddFriendProfileBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2398t8 implements H5.a {
    public final LinearLayout a;
    public final TdSquareButton b;
    public final TdSquareButton c;
    public final TdSquareButton d;
    public final TdSquareButton e;
    public final TdSquareButton f;
    public final TdSquareButton g;
    public final ConstraintLayout h;
    public final AppCompatImageView i;
    public final LinearLayout j;
    public final LinearLayout k;
    public final ThemeTextView l;
    public final ProfileView m;
    public final ImageView n;
    public final ThemeTextView o;
    public final ThemeTextView p;
    public final ThemeTextView q;

    public C2398t8(LinearLayout linearLayout, TdSquareButton tdSquareButton, TdSquareButton tdSquareButton2, TdSquareButton tdSquareButton3, TdSquareButton tdSquareButton4, TdSquareButton tdSquareButton5, TdSquareButton tdSquareButton6, ConstraintLayout constraintLayout, AppCompatImageView appCompatImageView, LinearLayout linearLayout2, LinearLayout linearLayout3, ThemeTextView themeTextView, ProfileView profileView, ImageView imageView, ThemeTextView themeTextView2, ThemeTextView themeTextView3, ThemeTextView themeTextView4) {
        this.a = linearLayout;
        this.b = tdSquareButton;
        this.c = tdSquareButton2;
        this.d = tdSquareButton3;
        this.e = tdSquareButton4;
        this.f = tdSquareButton5;
        this.g = tdSquareButton6;
        this.h = constraintLayout;
        this.i = appCompatImageView;
        this.j = linearLayout2;
        this.k = linearLayout3;
        this.l = themeTextView;
        this.m = profileView;
        this.n = imageView;
        this.o = themeTextView2;
        this.p = themeTextView3;
        this.q = themeTextView4;
    }

    public static C2398t8 a(View view) {
        int i = 2131362367;
        TdSquareButton tdSquareButton = (TdSquareButton) H5.b.a(view, 2131362367);
        if (tdSquareButton != null) {
            i = 2131362379;
            TdSquareButton tdSquareButton2 = (TdSquareButton) H5.b.a(view, 2131362379);
            if (tdSquareButton2 != null) {
                i = 2131362438;
                TdSquareButton tdSquareButton3 = (TdSquareButton) H5.b.a(view, 2131362438);
                if (tdSquareButton3 != null) {
                    i = 2131362444;
                    TdSquareButton tdSquareButton4 = (TdSquareButton) H5.b.a(view, 2131362444);
                    if (tdSquareButton4 != null) {
                        i = 2131362450;
                        TdSquareButton tdSquareButton5 = (TdSquareButton) H5.b.a(view, 2131362450);
                        if (tdSquareButton5 != null) {
                            i = 2131362490;
                            TdSquareButton tdSquareButton6 = (TdSquareButton) H5.b.a(view, 2131362490);
                            if (tdSquareButton6 != null) {
                                i = 2131362966;
                                ConstraintLayout constraintLayoutA = H5.b.a(view, 2131362966);
                                if (constraintLayoutA != null) {
                                    i = 2131363975;
                                    AppCompatImageView appCompatImageViewA = H5.b.a(view, 2131363975);
                                    if (appCompatImageViewA != null) {
                                        i = 2131364862;
                                        LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131364862);
                                        if (linearLayout != null) {
                                            i = 2131364875;
                                            LinearLayout linearLayout2 = (LinearLayout) H5.b.a(view, 2131364875);
                                            if (linearLayout2 != null) {
                                                i = 2131365561;
                                                ThemeTextView themeTextViewA = H5.b.a(view, 2131365561);
                                                if (themeTextViewA != null) {
                                                    i = 2131365925;
                                                    ProfileView profileViewA = H5.b.a(view, 2131365925);
                                                    if (profileViewA != null) {
                                                        i = 2131365995;
                                                        ImageView imageView = (ImageView) H5.b.a(view, 2131365995);
                                                        if (imageView != null) {
                                                            i = 2131366723;
                                                            ThemeTextView themeTextViewA2 = H5.b.a(view, 2131366723);
                                                            if (themeTextViewA2 != null) {
                                                                i = 2131367526;
                                                                ThemeTextView themeTextViewA3 = H5.b.a(view, 2131367526);
                                                                if (themeTextViewA3 != null) {
                                                                    i = 2131367574;
                                                                    ThemeTextView themeTextViewA4 = H5.b.a(view, 2131367574);
                                                                    if (themeTextViewA4 != null) {
                                                                        return new C2398t8((LinearLayout) view, tdSquareButton, tdSquareButton2, tdSquareButton3, tdSquareButton4, tdSquareButton5, tdSquareButton6, constraintLayoutA, appCompatImageViewA, linearLayout, linearLayout2, themeTextViewA, profileViewA, imageView, themeTextViewA2, themeTextViewA3, themeTextViewA4);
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
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2398t8 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560210, viewGroup, false);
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
