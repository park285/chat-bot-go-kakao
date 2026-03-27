package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.widget.RoundedImageView;

/* JADX INFO: renamed from: es.xg, reason: case insensitive filesystem */
/* JADX INFO: compiled from: TchRecommendationNearbyPostsHorizontalItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2478xg implements H5.a {
    public final ConstraintLayout a;
    public final RoundedImageView b;
    public final ImageView c;
    public final LinearLayout d;
    public final TextView e;
    public final TextView f;
    public final TextView g;
    public final TextView h;

    public C2478xg(ConstraintLayout constraintLayout, RoundedImageView roundedImageView, ImageView imageView, LinearLayout linearLayout, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        this.a = constraintLayout;
        this.b = roundedImageView;
        this.c = imageView;
        this.d = linearLayout;
        this.e = textView;
        this.f = textView2;
        this.g = textView3;
        this.h = textView4;
    }

    public static C2478xg a(View view) {
        int i = 2131364380;
        RoundedImageView roundedImageViewA = H5.b.a(view, 2131364380);
        if (roundedImageViewA != null) {
            i = 2131364509;
            ImageView imageView = (ImageView) H5.b.a(view, 2131364509);
            if (imageView != null) {
                i = 2131364837;
                LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131364837);
                if (linearLayout != null) {
                    i = 2131367309;
                    TextView textView = (TextView) H5.b.a(view, 2131367309);
                    if (textView != null) {
                        i = 2131367372;
                        TextView textView2 = (TextView) H5.b.a(view, 2131367372);
                        if (textView2 != null) {
                            i = 2131367436;
                            TextView textView3 = (TextView) H5.b.a(view, 2131367436);
                            if (textView3 != null) {
                                i = 2131367503;
                                TextView textView4 = (TextView) H5.b.a(view, 2131367503);
                                if (textView4 != null) {
                                    return new C2478xg((ConstraintLayout) view, roundedImageViewA, imageView, linearLayout, textView, textView2, textView3, textView4);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2478xg c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131561597, viewGroup, false);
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
