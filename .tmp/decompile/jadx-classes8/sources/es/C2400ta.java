package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.kakao.talk.imagekiller.RecyclingImageView;
import com.kakao.talk.theme.widget.ThemeTextView;

/* JADX INFO: renamed from: es.ta, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MoreTabServiceItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2400ta implements H5.a {
    public final LinearLayout a;
    public final ThemeTextView b;
    public final RecyclingImageView c;
    public final ImageView d;
    public final TextView e;
    public final FrameLayout f;

    public C2400ta(LinearLayout linearLayout, ThemeTextView themeTextView, RecyclingImageView recyclingImageView, ImageView imageView, TextView textView, FrameLayout frameLayout) {
        this.a = linearLayout;
        this.b = themeTextView;
        this.c = recyclingImageView;
        this.d = imageView;
        this.e = textView;
        this.f = frameLayout;
    }

    public static C2400ta a(View view) {
        int i = 2131363995;
        ThemeTextView themeTextViewA = H5.b.a(view, 2131363995);
        if (themeTextViewA != null) {
            i = 2131364182;
            RecyclingImageView recyclingImageViewA = H5.b.a(view, 2131364182);
            if (recyclingImageViewA != null) {
                i = 2131365451;
                ImageView imageView = (ImageView) H5.b.a(view, 2131365451);
                if (imageView != null) {
                    i = 2131367313;
                    TextView textView = (TextView) H5.b.a(view, 2131367313);
                    if (textView != null) {
                        i = 2131367749;
                        FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131367749);
                        if (frameLayout != null) {
                            return new C2400ta((LinearLayout) view, themeTextViewA, recyclingImageViewA, imageView, textView, frameLayout);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2400ta c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560464, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.a;
    }
}
