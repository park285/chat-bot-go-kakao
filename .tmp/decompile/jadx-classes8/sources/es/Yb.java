package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.kakao.talk.theme.widget.ThemeImageView;
import com.kakao.talk.theme.widget.ThemeTextView;

/* JADX INFO: compiled from: PlusFriendCategorySelectItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Yb implements H5.a {
    public final RelativeLayout a;
    public final ThemeImageView b;
    public final ThemeTextView c;

    public Yb(RelativeLayout relativeLayout, ThemeImageView themeImageView, ThemeTextView themeTextView) {
        this.a = relativeLayout;
        this.b = themeImageView;
        this.c = themeTextView;
    }

    public static Yb a(View view) {
        int i = 2131364516;
        ThemeImageView themeImageViewA = H5.b.a(view, 2131364516);
        if (themeImageViewA != null) {
            i = 2131367322;
            ThemeTextView themeTextViewA = H5.b.a(view, 2131367322);
            if (themeTextViewA != null) {
                return new Yb((RelativeLayout) view, themeImageViewA, themeTextViewA);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static Yb c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560672, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.a;
    }
}
