package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.kakao.adfit.ads.focus.FocusAdIconView;
import com.kakao.talk.core.ui.widget.SquircleImageView;
import com.kakao.talk.theme.widget.ThemeFrameLayout;
import com.kakao.talk.theme.widget.ThemeImageView;

/* JADX INFO: compiled from: FriendListChipUpdatedFriendAdViewHolderBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class T5 implements H5.a {
    public final FocusAdIconView a;
    public final ThemeFrameLayout b;
    public final ThemeImageView c;
    public final TextView d;
    public final SquircleImageView e;
    public final View f;

    public T5(FocusAdIconView focusAdIconView, ThemeFrameLayout themeFrameLayout, ThemeImageView themeImageView, TextView textView, SquircleImageView squircleImageView, View view) {
        this.a = focusAdIconView;
        this.b = themeFrameLayout;
        this.c = themeImageView;
        this.d = textView;
        this.e = squircleImageView;
        this.f = view;
    }

    public static T5 a(View view) {
        int i = 2131361955;
        ThemeFrameLayout themeFrameLayoutA = H5.b.a(view, 2131361955);
        if (themeFrameLayoutA != null) {
            i = 2131361956;
            ThemeImageView themeImageViewA = H5.b.a(view, 2131361956);
            if (themeImageViewA != null) {
                i = 2131365411;
                TextView textView = (TextView) H5.b.a(view, 2131365411);
                if (textView != null) {
                    i = 2131365996;
                    SquircleImageView squircleImageView = (SquircleImageView) H5.b.a(view, 2131365996);
                    if (squircleImageView != null) {
                        i = 2131366158;
                        View viewA = H5.b.a(view, 2131366158);
                        if (viewA != null) {
                            return new T5((FocusAdIconView) view, themeFrameLayoutA, themeImageViewA, textView, squircleImageView, viewA);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static T5 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559578, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FocusAdIconView getRoot() {
        return this.a;
    }
}
