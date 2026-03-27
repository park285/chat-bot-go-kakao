package es;

import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.theme.widget.ThemeTextView;

/* JADX INFO: renamed from: es.wa, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MoreTabWeatherInfoForecastBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2454wa implements H5.a {
    public final ConstraintLayout a;
    public final ImageView b;
    public final ThemeTextView c;
    public final ThemeTextView d;

    public C2454wa(ConstraintLayout constraintLayout, ImageView imageView, ThemeTextView themeTextView, ThemeTextView themeTextView2) {
        this.a = constraintLayout;
        this.b = imageView;
        this.c = themeTextView;
        this.d = themeTextView2;
    }

    public static C2454wa a(View view) {
        int i = 2131364532;
        ImageView imageView = (ImageView) H5.b.a(view, 2131364532);
        if (imageView != null) {
            i = 2131367383;
            ThemeTextView themeTextViewA = H5.b.a(view, 2131367383);
            if (themeTextViewA != null) {
                i = 2131367384;
                ThemeTextView themeTextViewA2 = H5.b.a(view, 2131367384);
                if (themeTextViewA2 != null) {
                    return new C2454wa((ConstraintLayout) view, imageView, themeTextViewA, themeTextViewA2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.a;
    }
}
