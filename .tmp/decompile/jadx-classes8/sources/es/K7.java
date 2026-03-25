package es;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.theme.widget.ThemeTextView;

/* JADX INFO: compiled from: ItemSettingDescriptionBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class K7 implements H5.a {
    public final ConstraintLayout a;
    public final ConstraintLayout b;
    public final TextView c;
    public final ImageView d;
    public final ThemeTextView e;

    public K7(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, TextView textView, ImageView imageView, ThemeTextView themeTextView) {
        this.a = constraintLayout;
        this.b = constraintLayout2;
        this.c = textView;
        this.d = imageView;
        this.e = themeTextView;
    }

    public static K7 a(View view) {
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        int i = 2131363611;
        TextView textView = (TextView) H5.b.a(view, 2131363611);
        if (textView != null) {
            i = 2131364313;
            ImageView imageView = (ImageView) H5.b.a(view, 2131364313);
            if (imageView != null) {
                i = 2131367516;
                ThemeTextView themeTextViewA = H5.b.a(view, 2131367516);
                if (themeTextViewA != null) {
                    return new K7(constraintLayout, constraintLayout, textView, imageView, themeTextViewA);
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
