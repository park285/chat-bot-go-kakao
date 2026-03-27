package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.card.MaterialCardView;
import com.kakao.talk.core.ui.widget.TdSquareButton;
import com.kakao.talk.widget.ProfileView;

/* JADX INFO: compiled from: TchRecommendationProfileItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Ag implements H5.a {
    public final MaterialCardView a;
    public final TdSquareButton b;
    public final ImageView c;
    public final ProfileView d;
    public final ConstraintLayout e;
    public final TextView f;
    public final TextView g;

    public Ag(MaterialCardView materialCardView, TdSquareButton tdSquareButton, ImageView imageView, ProfileView profileView, ConstraintLayout constraintLayout, TextView textView, TextView textView2) {
        this.a = materialCardView;
        this.b = tdSquareButton;
        this.c = imageView;
        this.d = profileView;
        this.e = constraintLayout;
        this.f = textView;
        this.g = textView2;
    }

    public static Ag a(View view) {
        int i = 2131362367;
        TdSquareButton tdSquareButton = (TdSquareButton) H5.b.a(view, 2131362367);
        if (tdSquareButton != null) {
            i = 2131364253;
            ImageView imageView = (ImageView) H5.b.a(view, 2131364253);
            if (imageView != null) {
                i = 2131364281;
                ProfileView profileViewA = H5.b.a(view, 2131364281);
                if (profileViewA != null) {
                    i = 2131364866;
                    ConstraintLayout constraintLayoutA = H5.b.a(view, 2131364866);
                    if (constraintLayoutA != null) {
                        i = 2131367063;
                        TextView textView = (TextView) H5.b.a(view, 2131367063);
                        if (textView != null) {
                            i = 2131367064;
                            TextView textView2 = (TextView) H5.b.a(view, 2131367064);
                            if (textView2 != null) {
                                return new Ag((MaterialCardView) view, tdSquareButton, imageView, profileViewA, constraintLayoutA, textView, textView2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static Ag c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131561600, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MaterialCardView getRoot() {
        return this.a;
    }
}
