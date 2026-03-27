package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.kakao.talk.theme.widget.ThemeTextView;
import com.kakao.talk.theme.widget.ThemeToolBar;

/* JADX INFO: renamed from: es.xa, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MoviePreviewLayoutBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2472xa implements H5.a {
    public final LinearLayout a;
    public final LinearLayout b;
    public final ImageButton c;
    public final RelativeLayout d;
    public final RelativeLayout e;
    public final LinearLayout f;
    public final ImageView g;
    public final LinearLayout h;
    public final ImageView i;
    public final ThemeToolBar j;
    public final ThemeTextView k;
    public final ThemeTextView l;

    public C2472xa(LinearLayout linearLayout, LinearLayout linearLayout2, ImageButton imageButton, RelativeLayout relativeLayout, RelativeLayout relativeLayout2, LinearLayout linearLayout3, ImageView imageView, LinearLayout linearLayout4, ImageView imageView2, ThemeToolBar themeToolBar, ThemeTextView themeTextView, ThemeTextView themeTextView2) {
        this.a = linearLayout;
        this.b = linearLayout2;
        this.c = imageButton;
        this.d = relativeLayout;
        this.e = relativeLayout2;
        this.f = linearLayout3;
        this.g = imageView;
        this.h = linearLayout4;
        this.i = imageView2;
        this.j = themeToolBar;
        this.k = themeTextView;
        this.l = themeTextView2;
    }

    public static C2472xa a(View view) {
        int i = 2131362312;
        LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131362312);
        if (linearLayout != null) {
            i = 2131362455;
            ImageButton imageButton = (ImageButton) H5.b.a(view, 2131362455);
            if (imageButton != null) {
                i = 2131363945;
                RelativeLayout relativeLayout = (RelativeLayout) H5.b.a(view, 2131363945);
                if (relativeLayout != null) {
                    i = 2131364001;
                    RelativeLayout relativeLayout2 = (RelativeLayout) H5.b.a(view, 2131364001);
                    if (relativeLayout2 != null) {
                        LinearLayout linearLayout2 = (LinearLayout) view;
                        i = 2131366073;
                        ImageView imageView = (ImageView) H5.b.a(view, 2131366073);
                        if (imageView != null) {
                            i = 2131366074;
                            LinearLayout linearLayout3 = (LinearLayout) H5.b.a(view, 2131366074);
                            if (linearLayout3 != null) {
                                i = 2131367137;
                                ImageView imageView2 = (ImageView) H5.b.a(view, 2131367137);
                                if (imageView2 != null) {
                                    i = 2131367184;
                                    ThemeToolBar themeToolBarA = H5.b.a(view, 2131367184);
                                    if (themeToolBarA != null) {
                                        i = 2131367456;
                                        ThemeTextView themeTextViewA = H5.b.a(view, 2131367456);
                                        if (themeTextViewA != null) {
                                            i = 2131367513;
                                            ThemeTextView themeTextViewA2 = H5.b.a(view, 2131367513);
                                            if (themeTextViewA2 != null) {
                                                return new C2472xa(linearLayout2, linearLayout, imageButton, relativeLayout, relativeLayout2, linearLayout2, imageView, linearLayout3, imageView2, themeToolBarA, themeTextViewA, themeTextViewA2);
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

    public static C2472xa c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static C2472xa d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560468, viewGroup, false);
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
