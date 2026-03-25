package es;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.kakao.talk.imagekiller.RecyclingImageView;
import com.kakao.talk.theme.widget.ThemeTextView;

/* JADX INFO: compiled from: ProfileFeedStatusBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Oe implements H5.a {
    public final LinearLayout a;
    public final RecyclingImageView b;
    public final FrameLayout c;
    public final ThemeTextView d;

    public Oe(LinearLayout linearLayout, RecyclingImageView recyclingImageView, FrameLayout frameLayout, ThemeTextView themeTextView) {
        this.a = linearLayout;
        this.b = recyclingImageView;
        this.c = frameLayout;
        this.d = themeTextView;
    }

    public static Oe a(View view) {
        int i = 2131365950;
        RecyclingImageView recyclingImageViewA = H5.b.a(view, 2131365950);
        if (recyclingImageViewA != null) {
            i = 2131365953;
            FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131365953);
            if (frameLayout != null) {
                i = 2131365954;
                ThemeTextView themeTextViewA = H5.b.a(view, 2131365954);
                if (themeTextViewA != null) {
                    return new Oe((LinearLayout) view, recyclingImageViewA, frameLayout, themeTextViewA);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.a;
    }
}
