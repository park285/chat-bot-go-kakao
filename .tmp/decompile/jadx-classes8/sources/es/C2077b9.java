package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: renamed from: es.b9, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LayoutProfileLevelUpCategoryListBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2077b9 implements H5.a {
    public final ConstraintLayout a;
    public final CardView b;
    public final CardView c;
    public final ImageView d;
    public final ImageView e;
    public final TextView f;
    public final TextView g;

    public C2077b9(ConstraintLayout constraintLayout, CardView cardView, CardView cardView2, ImageView imageView, ImageView imageView2, TextView textView, TextView textView2) {
        this.a = constraintLayout;
        this.b = cardView;
        this.c = cardView2;
        this.d = imageView;
        this.e = imageView2;
        this.f = textView;
        this.g = textView2;
    }

    public static C2077b9 a(View view) {
        int i = 2131362581;
        CardView cardViewA = H5.b.a(view, 2131362581);
        if (cardViewA != null) {
            i = 2131362582;
            CardView cardViewA2 = H5.b.a(view, 2131362582);
            if (cardViewA2 != null) {
                i = 2131364339;
                ImageView imageView = (ImageView) H5.b.a(view, 2131364339);
                if (imageView != null) {
                    i = 2131364340;
                    ImageView imageView2 = (ImageView) H5.b.a(view, 2131364340);
                    if (imageView2 != null) {
                        i = 2131367537;
                        TextView textView = (TextView) H5.b.a(view, 2131367537);
                        if (textView != null) {
                            i = 2131367538;
                            TextView textView2 = (TextView) H5.b.a(view, 2131367538);
                            if (textView2 != null) {
                                return new C2077b9((ConstraintLayout) view, cardViewA, cardViewA2, imageView, imageView2, textView, textView2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2077b9 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560308, viewGroup, false);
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
