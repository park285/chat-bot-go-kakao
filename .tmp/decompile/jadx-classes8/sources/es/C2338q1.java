package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.theme.widget.ThemeTextView;

/* JADX INFO: renamed from: es.q1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChatLogReactionItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2338q1 implements H5.a {
    public final ConstraintLayout a;
    public final LinearLayout b;
    public final ThemeTextView c;
    public final ImageView d;
    public final FrameLayout e;
    public final View f;
    public final ThemeTextView g;

    public C2338q1(ConstraintLayout constraintLayout, LinearLayout linearLayout, ThemeTextView themeTextView, ImageView imageView, FrameLayout frameLayout, View view, ThemeTextView themeTextView2) {
        this.a = constraintLayout;
        this.b = linearLayout;
        this.c = themeTextView;
        this.d = imageView;
        this.e = frameLayout;
        this.f = view;
        this.g = themeTextView2;
    }

    public static C2338q1 a(View view) {
        int i = 2131361909;
        LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131361909);
        if (linearLayout != null) {
            i = 2131361911;
            ThemeTextView themeTextViewA = H5.b.a(view, 2131361911);
            if (themeTextViewA != null) {
                i = 2131361916;
                ImageView imageView = (ImageView) H5.b.a(view, 2131361916);
                if (imageView != null) {
                    i = 2131361919;
                    FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131361919);
                    if (frameLayout != null) {
                        i = 2131366438;
                        View viewA = H5.b.a(view, 2131366438);
                        if (viewA != null) {
                            i = 2131367246;
                            ThemeTextView themeTextViewA2 = H5.b.a(view, 2131367246);
                            if (themeTextViewA2 != null) {
                                return new C2338q1((ConstraintLayout) view, linearLayout, themeTextViewA, imageView, frameLayout, viewA, themeTextViewA2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2338q1 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131558827, viewGroup, false);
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
