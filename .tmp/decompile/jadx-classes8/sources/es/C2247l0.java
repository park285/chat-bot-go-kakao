package es;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.theme.widget.ThemeConstraintLayout;
import com.kakao.talk.theme.widget.ThemeTextView;

/* JADX INFO: renamed from: es.l0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AiSummaryChatRoomItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2247l0 implements H5.a {
    public final ThemeConstraintLayout a;
    public final TextView b;
    public final TextView c;
    public final CardView d;
    public final ThemeConstraintLayout e;
    public final ImageView f;
    public final ThemeTextView g;
    public final FrameLayout h;
    public final ConstraintLayout i;
    public final ThemeConstraintLayout j;
    public final TextView k;
    public final TextView l;
    public final TextView m;

    public C2247l0(ThemeConstraintLayout themeConstraintLayout, TextView textView, TextView textView2, CardView cardView, ThemeConstraintLayout themeConstraintLayout2, ImageView imageView, ThemeTextView themeTextView, FrameLayout frameLayout, ConstraintLayout constraintLayout, ThemeConstraintLayout themeConstraintLayout3, TextView textView3, TextView textView4, TextView textView5) {
        this.a = themeConstraintLayout;
        this.b = textView;
        this.c = textView2;
        this.d = cardView;
        this.e = themeConstraintLayout2;
        this.f = imageView;
        this.g = themeTextView;
        this.h = frameLayout;
        this.i = constraintLayout;
        this.j = themeConstraintLayout3;
        this.k = textView3;
        this.l = textView4;
        this.m = textView5;
    }

    public static C2247l0 a(View view) {
        int i = 2131362022;
        TextView textView = (TextView) H5.b.a(view, 2131362022);
        if (textView != null) {
            i = 2131362634;
            TextView textView2 = (TextView) H5.b.a(view, 2131362634);
            if (textView2 != null) {
                i = 2131363264;
                CardView cardViewA = H5.b.a(view, 2131363264);
                if (cardViewA != null) {
                    i = 2131364113;
                    ThemeConstraintLayout themeConstraintLayoutA = H5.b.a(view, 2131364113);
                    if (themeConstraintLayoutA != null) {
                        i = 2131364606;
                        ImageView imageView = (ImageView) H5.b.a(view, 2131364606);
                        if (imageView != null) {
                            i = 2131365340;
                            ThemeTextView themeTextViewA = H5.b.a(view, 2131365340);
                            if (themeTextViewA != null) {
                                i = 2131365341;
                                FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131365341);
                                if (frameLayout != null) {
                                    i = 2131366528;
                                    ConstraintLayout constraintLayoutA = H5.b.a(view, 2131366528);
                                    if (constraintLayoutA != null) {
                                        ThemeConstraintLayout themeConstraintLayout = (ThemeConstraintLayout) view;
                                        i = 2131366841;
                                        TextView textView3 = (TextView) H5.b.a(view, 2131366841);
                                        if (textView3 != null) {
                                            i = 2131366842;
                                            TextView textView4 = (TextView) H5.b.a(view, 2131366842);
                                            if (textView4 != null) {
                                                i = 2131366843;
                                                TextView textView5 = (TextView) H5.b.a(view, 2131366843);
                                                if (textView5 != null) {
                                                    return new C2247l0(themeConstraintLayout, textView, textView2, cardViewA, themeConstraintLayoutA, imageView, themeTextViewA, frameLayout, constraintLayoutA, themeConstraintLayout, textView3, textView4, textView5);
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
    public ThemeConstraintLayout getRoot() {
        return this.a;
    }
}
