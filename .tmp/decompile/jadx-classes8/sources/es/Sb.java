package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.insets.ProtectionLayout;
import com.kakao.talk.plusfriend.view.PlusFriendEditInputLayout;
import com.kakao.talk.theme.widget.ThemeImageView;

/* JADX INFO: compiled from: PlusFriendActivityStatusMessageChangeBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Sb implements H5.a {
    public final ProtectionLayout a;
    public final PlusFriendEditInputLayout b;
    public final ThemeImageView c;
    public final ThemeImageView d;
    public final LinearLayout e;
    public final TextView f;
    public final TextView g;

    public Sb(ProtectionLayout protectionLayout, PlusFriendEditInputLayout plusFriendEditInputLayout, ThemeImageView themeImageView, ThemeImageView themeImageView2, LinearLayout linearLayout, TextView textView, TextView textView2) {
        this.a = protectionLayout;
        this.b = plusFriendEditInputLayout;
        this.c = themeImageView;
        this.d = themeImageView2;
        this.e = linearLayout;
        this.f = textView;
        this.g = textView2;
    }

    public static Sb a(View view) {
        int i = 2131363513;
        PlusFriendEditInputLayout plusFriendEditInputLayoutA = H5.b.a(view, 2131363513);
        if (plusFriendEditInputLayoutA != null) {
            i = 2131364370;
            ThemeImageView themeImageViewA = H5.b.a(view, 2131364370);
            if (themeImageViewA != null) {
                i = 2131364371;
                ThemeImageView themeImageViewA2 = H5.b.a(view, 2131364371);
                if (themeImageViewA2 != null) {
                    i = 2131365101;
                    LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131365101);
                    if (linearLayout != null) {
                        i = 2131367060;
                        TextView textView = (TextView) H5.b.a(view, 2131367060);
                        if (textView != null) {
                            i = 2131367061;
                            TextView textView2 = (TextView) H5.b.a(view, 2131367061);
                            if (textView2 != null) {
                                return new Sb((ProtectionLayout) view, plusFriendEditInputLayoutA, themeImageViewA, themeImageViewA2, linearLayout, textView, textView2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static Sb c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static Sb d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560661, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ProtectionLayout getRoot() {
        return this.a;
    }
}
