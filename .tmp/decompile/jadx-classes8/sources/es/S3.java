package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.kakao.talk.core.ui.widget.TdSquareButton;
import com.kakao.talk.core.ui.widget.TdTextButton;
import com.kakao.talk.theme.widget.ThemeTextView;

/* JADX INFO: compiled from: FragmentArsAuthRequestBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class S3 implements H5.a {
    public final ScrollView a;
    public final TdTextButton b;
    public final TdSquareButton c;
    public final ImageView d;
    public final LinearLayout e;
    public final TextView f;
    public final ThemeTextView g;
    public final TextView h;
    public final TextView i;
    public final TextView j;

    public S3(ScrollView scrollView, TdTextButton tdTextButton, TdSquareButton tdSquareButton, ImageView imageView, LinearLayout linearLayout, TextView textView, ThemeTextView themeTextView, TextView textView2, TextView textView3, TextView textView4) {
        this.a = scrollView;
        this.b = tdTextButton;
        this.c = tdSquareButton;
        this.d = imageView;
        this.e = linearLayout;
        this.f = textView;
        this.g = themeTextView;
        this.h = textView2;
        this.i = textView3;
        this.j = textView4;
    }

    public static S3 a(View view) {
        int i = 2131362382;
        TdTextButton tdTextButton = (TdTextButton) H5.b.a(view, 2131362382);
        if (tdTextButton != null) {
            i = 2131362465;
            TdSquareButton tdSquareButton = (TdSquareButton) H5.b.a(view, 2131362465);
            if (tdSquareButton != null) {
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
                                            return new S3((ScrollView) view, tdTextButton, tdSquareButton, imageView, linearLayout, textView, themeTextViewA, textView2, textView3, textView4);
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

    public static S3 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static S3 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559454, viewGroup, false);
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
