package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import com.kakao.talk.core.ui.widget.TdCheckBox;
import com.kakao.talk.theme.widget.ThemeImageView;
import com.kakao.talk.theme.widget.ThemeTextView;

/* JADX INFO: compiled from: PlusFriendPostUnpublishListItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Ic implements H5.a {
    public final ConstraintLayout a;
    public final TdCheckBox b;
    public final Guideline c;
    public final Guideline d;
    public final ThemeImageView e;
    public final ThemeImageView f;
    public final ThemeImageView g;
    public final FrameLayout h;
    public final ThemeTextView i;
    public final ThemeTextView j;
    public final ThemeTextView k;
    public final ThemeTextView l;

    public Ic(ConstraintLayout constraintLayout, TdCheckBox tdCheckBox, Guideline guideline, Guideline guideline2, ThemeImageView themeImageView, ThemeImageView themeImageView2, ThemeImageView themeImageView3, FrameLayout frameLayout, ThemeTextView themeTextView, ThemeTextView themeTextView2, ThemeTextView themeTextView3, ThemeTextView themeTextView4) {
        this.a = constraintLayout;
        this.b = tdCheckBox;
        this.c = guideline;
        this.d = guideline2;
        this.e = themeImageView;
        this.f = themeImageView2;
        this.g = themeImageView3;
        this.h = frameLayout;
        this.i = themeTextView;
        this.j = themeTextView2;
        this.k = themeTextView3;
        this.l = themeTextView4;
    }

    public static Ic a(View view) {
        int i = 2131362686;
        TdCheckBox tdCheckBox = (TdCheckBox) H5.b.a(view, 2131362686);
        if (tdCheckBox != null) {
            i = 2131364089;
            Guideline guidelineA = H5.b.a(view, 2131364089);
            if (guidelineA != null) {
                i = 2131364096;
                Guideline guidelineA2 = H5.b.a(view, 2131364096);
                if (guidelineA2 != null) {
                    i = 2131364275;
                    ThemeImageView themeImageViewA = H5.b.a(view, 2131364275);
                    if (themeImageViewA != null) {
                        i = 2131364286;
                        ThemeImageView themeImageViewA2 = H5.b.a(view, 2131364286);
                        if (themeImageViewA2 != null) {
                            i = 2131364293;
                            ThemeImageView themeImageViewA3 = H5.b.a(view, 2131364293);
                            if (themeImageViewA3 != null) {
                                i = 2131364294;
                                FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131364294);
                                if (frameLayout != null) {
                                    i = 2131367023;
                                    ThemeTextView themeTextViewA = H5.b.a(view, 2131367023);
                                    if (themeTextViewA != null) {
                                        i = 2131367087;
                                        ThemeTextView themeTextViewA2 = H5.b.a(view, 2131367087);
                                        if (themeTextViewA2 != null) {
                                            i = 2131367088;
                                            ThemeTextView themeTextViewA3 = H5.b.a(view, 2131367088);
                                            if (themeTextViewA3 != null) {
                                                i = 2131367435;
                                                ThemeTextView themeTextViewA4 = H5.b.a(view, 2131367435);
                                                if (themeTextViewA4 != null) {
                                                    return new Ic((ConstraintLayout) view, tdCheckBox, guidelineA, guidelineA2, themeImageViewA, themeImageViewA2, themeImageViewA3, frameLayout, themeTextViewA, themeTextViewA2, themeTextViewA3, themeTextViewA4);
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

    public static Ic c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560734, viewGroup, false);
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
