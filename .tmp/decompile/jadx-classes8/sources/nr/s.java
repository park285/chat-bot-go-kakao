package nr;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.kakao.talk.theme.widget.ThemeImageView;
import com.kakao.talk.theme.widget.ThemeLinearLayout;
import com.kakao.talk.theme.widget.ThemeTextView;

/* JADX INFO: compiled from: TdAppBarBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class s implements H5.a {
    public final View a;
    public final ThemeLinearLayout b;
    public final FrameLayout c;
    public final ThemeTextView d;
    public final ThemeTextView e;
    public final LinearLayout f;
    public final ConstraintLayout g;
    public final ThemeImageView h;
    public final ThemeTextView i;
    public final ThemeLinearLayout j;
    public final RecyclerView k;
    public final ThemeTextView l;
    public final ImageView m;
    public final ThemeTextView n;
    public final ThemeLinearLayout o;
    public final ConstraintLayout p;

    public s(View view, ThemeLinearLayout themeLinearLayout, FrameLayout frameLayout, ThemeTextView themeTextView, ThemeTextView themeTextView2, LinearLayout linearLayout, ConstraintLayout constraintLayout, ThemeImageView themeImageView, ThemeTextView themeTextView3, ThemeLinearLayout themeLinearLayout2, RecyclerView recyclerView, ThemeTextView themeTextView4, ImageView imageView, ThemeTextView themeTextView5, ThemeLinearLayout themeLinearLayout3, ConstraintLayout constraintLayout2) {
        this.a = view;
        this.b = themeLinearLayout;
        this.c = frameLayout;
        this.d = themeTextView;
        this.e = themeTextView2;
        this.f = linearLayout;
        this.g = constraintLayout;
        this.h = themeImageView;
        this.i = themeTextView3;
        this.j = themeLinearLayout2;
        this.k = recyclerView;
        this.l = themeTextView4;
        this.m = imageView;
        this.n = themeTextView5;
        this.o = themeLinearLayout3;
        this.p = constraintLayout2;
    }

    public static s a(View view) {
        ThemeTextView themeTextViewA;
        ThemeTextView themeTextViewA2;
        ConstraintLayout constraintLayoutA;
        ThemeImageView themeImageViewA;
        ThemeTextView themeTextViewA3;
        ThemeLinearLayout themeLinearLayoutA;
        RecyclerView recyclerViewA;
        ThemeTextView themeTextViewA4;
        ThemeTextView themeTextViewA5;
        ThemeLinearLayout themeLinearLayoutA2;
        ConstraintLayout constraintLayoutA2;
        int i = S2.m.S0;
        ThemeLinearLayout themeLinearLayoutA3 = H5.b.a(view, i);
        if (themeLinearLayoutA3 != null) {
            i = S2.m.T0;
            FrameLayout frameLayout = (FrameLayout) H5.b.a(view, i);
            if (frameLayout != null && (themeTextViewA = H5.b.a(view, (i = S2.m.U0))) != null && (themeTextViewA2 = H5.b.a(view, (i = S2.m.V0))) != null) {
                i = S2.m.W0;
                LinearLayout linearLayout = (LinearLayout) H5.b.a(view, i);
                if (linearLayout != null && (constraintLayoutA = H5.b.a(view, (i = S2.m.X0))) != null && (themeImageViewA = H5.b.a(view, (i = S2.m.Y0))) != null && (themeTextViewA3 = H5.b.a(view, (i = S2.m.Z0))) != null && (themeLinearLayoutA = H5.b.a(view, (i = S2.m.a1))) != null && (recyclerViewA = H5.b.a(view, (i = S2.m.b1))) != null && (themeTextViewA4 = H5.b.a(view, (i = S2.m.c1))) != null) {
                    i = S2.m.d1;
                    ImageView imageView = (ImageView) H5.b.a(view, i);
                    if (imageView != null && (themeTextViewA5 = H5.b.a(view, (i = S2.m.e1))) != null && (themeLinearLayoutA2 = H5.b.a(view, (i = S2.m.f1))) != null && (constraintLayoutA2 = H5.b.a(view, (i = S2.m.g1))) != null) {
                        return new s(view, themeLinearLayoutA3, frameLayout, themeTextViewA, themeTextViewA2, linearLayout, constraintLayoutA, themeImageViewA, themeTextViewA3, themeLinearLayoutA, recyclerViewA, themeTextViewA4, imageView, themeTextViewA5, themeLinearLayoutA2, constraintLayoutA2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static s b(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(S2.n.u, viewGroup);
        return a(viewGroup);
    }

    public View getRoot() {
        return this.a;
    }
}
