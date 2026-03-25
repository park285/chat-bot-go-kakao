package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.kakao.talk.core.ui.widget.SquircleImageView;
import com.kakao.talk.theme.widget.ThemeRelativeLayout;

/* JADX INFO: compiled from: FriendListChipLayoutEntryViewHolderBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Q5 implements H5.a {
    public final ThemeRelativeLayout a;
    public final ImageView b;
    public final TextView c;
    public final LinearLayout d;
    public final SquircleImageView e;
    public final TextView f;

    public Q5(ThemeRelativeLayout themeRelativeLayout, ImageView imageView, TextView textView, LinearLayout linearLayout, SquircleImageView squircleImageView, TextView textView2) {
        this.a = themeRelativeLayout;
        this.b = imageView;
        this.c = textView;
        this.d = linearLayout;
        this.e = squircleImageView;
        this.f = textView2;
    }

    public static Q5 a(View view) {
        int i = 2131362095;
        ImageView imageView = (ImageView) H5.b.a(view, 2131362095);
        if (imageView != null) {
            i = 2131363024;
            TextView textView = (TextView) H5.b.a(view, 2131363024);
            if (textView != null) {
                i = 2131363025;
                LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131363025);
                if (linearLayout != null) {
                    i = 2131365996;
                    SquircleImageView squircleImageView = (SquircleImageView) H5.b.a(view, 2131365996);
                    if (squircleImageView != null) {
                        i = 2131367154;
                        TextView textView2 = (TextView) H5.b.a(view, 2131367154);
                        if (textView2 != null) {
                            return new Q5((ThemeRelativeLayout) view, imageView, textView, linearLayout, squircleImageView, textView2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static Q5 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559575, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ThemeRelativeLayout getRoot() {
        return this.a;
    }
}
