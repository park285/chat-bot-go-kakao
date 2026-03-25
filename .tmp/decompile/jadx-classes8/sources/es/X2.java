package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import com.kakao.talk.theme.widget.ThemeImageView;

/* JADX INFO: compiled from: DialogCreatedPlusfriendProfileBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class X2 implements H5.a {
    public final CardView a;
    public final TextView b;
    public final TextView c;
    public final ThemeImageView d;
    public final ThemeImageView e;
    public final TextView f;
    public final TextView g;

    public X2(CardView cardView, TextView textView, TextView textView2, ThemeImageView themeImageView, ThemeImageView themeImageView2, TextView textView3, TextView textView4) {
        this.a = cardView;
        this.b = textView;
        this.c = textView2;
        this.d = themeImageView;
        this.e = themeImageView2;
        this.f = textView3;
        this.g = textView4;
    }

    public static X2 a(View view) {
        int i = 2131362381;
        TextView textView = (TextView) H5.b.a(view, 2131362381);
        if (textView != null) {
            i = 2131362451;
            TextView textView2 = (TextView) H5.b.a(view, 2131362451);
            if (textView2 != null) {
                i = 2131364370;
                ThemeImageView themeImageViewA = H5.b.a(view, 2131364370);
                if (themeImageViewA != null) {
                    i = 2131364371;
                    ThemeImageView themeImageViewA2 = H5.b.a(view, 2131364371);
                    if (themeImageViewA2 != null) {
                        i = 2131367060;
                        TextView textView3 = (TextView) H5.b.a(view, 2131367060);
                        if (textView3 != null) {
                            i = 2131367061;
                            TextView textView4 = (TextView) H5.b.a(view, 2131367061);
                            if (textView4 != null) {
                                return new X2((CardView) view, textView, textView2, themeImageViewA, themeImageViewA2, textView3, textView4);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static X2 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559357, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public CardView getRoot() {
        return this.a;
    }
}
