package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.core.ui.widget.TdSquareButton;
import com.kakao.talk.core.ui.widget.TdTextButton;
import com.kakao.talk.theme.widget.ThemeTextView;

/* JADX INFO: compiled from: FragmentArsAuthRequestDaynightBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class T3 implements H5.a {
    public final ScrollView a;
    public final TdTextButton b;
    public final TdSquareButton c;
    public final ConstraintLayout d;
    public final ImageView e;
    public final LinearLayout f;
    public final TextView g;
    public final ThemeTextView h;
    public final TextView i;
    public final TextView j;
    public final TextView k;

    public T3(ScrollView scrollView, TdTextButton tdTextButton, TdSquareButton tdSquareButton, ConstraintLayout constraintLayout, ImageView imageView, LinearLayout linearLayout, TextView textView, ThemeTextView themeTextView, TextView textView2, TextView textView3, TextView textView4) {
        this.a = scrollView;
        this.b = tdTextButton;
        this.c = tdSquareButton;
        this.d = constraintLayout;
        this.e = imageView;
        this.f = linearLayout;
        this.g = textView;
        this.h = themeTextView;
        this.i = textView2;
        this.j = textView3;
        this.k = textView4;
    }

    public static T3 a(View view) {
        int i = 2131362382;
        TdTextButton tdTextButton = (TdTextButton) H5.b.a(view, 2131362382);
        if (tdTextButton != null) {
            i = 2131362465;
            TdSquareButton tdSquareButton = (TdSquareButton) H5.b.a(view, 2131362465);
            if (tdSquareButton != null) {
                i = 2131362986;
                ConstraintLayout constraintLayoutA = H5.b.a(view, 2131362986);
                if (constraintLayoutA != null) {
                    i = 2131364501;
                    ImageView imageView = (ImageView) H5.b.a(view, 2131364501);
                    if (imageView != null) {
                        i = 2131364880;
                        LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131364880);
                        if (linearLayout != null) {
                            i = 2131367307;
                            TextView textView = (TextView) H5.b.a(view, 2131367307);
                            if (textView != null) {
                                i = 2131367335;
                                ThemeTextView themeTextViewA = H5.b.a(view, 2131367335);
                                if (themeTextViewA != null) {
                                    i = 2131367364;
                                    TextView textView2 = (TextView) H5.b.a(view, 2131367364);
                                    if (textView2 != null) {
                                        i = 2131367428;
                                        TextView textView3 = (TextView) H5.b.a(view, 2131367428);
                                        if (textView3 != null) {
                                            i = 2131367504;
                                            TextView textView4 = (TextView) H5.b.a(view, 2131367504);
                                            if (textView4 != null) {
                                                return new T3((ScrollView) view, tdTextButton, tdSquareButton, constraintLayoutA, imageView, linearLayout, textView, themeTextViewA, textView2, textView3, textView4);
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

    public static T3 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static T3 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559455, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ScrollView getRoot() {
        return this.a;
    }
}
