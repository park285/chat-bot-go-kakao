package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.insets.ProtectionLayout;
import com.kakao.talk.plusfriend.view.PlusFriendEditInputLayout;
import com.kakao.talk.theme.widget.ThemeImageView;

/* JADX INFO: compiled from: PlusFriendActivityNameSettingBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Qb implements H5.a {
    public final ProtectionLayout a;
    public final ThemeImageView b;
    public final ThemeImageView c;
    public final PlusFriendEditInputLayout d;
    public final LinearLayout e;
    public final TextView f;
    public final TextView g;

    public Qb(ProtectionLayout protectionLayout, ThemeImageView themeImageView, ThemeImageView themeImageView2, PlusFriendEditInputLayout plusFriendEditInputLayout, LinearLayout linearLayout, TextView textView, TextView textView2) {
        this.a = protectionLayout;
        this.b = themeImageView;
        this.c = themeImageView2;
        this.d = plusFriendEditInputLayout;
        this.e = linearLayout;
        this.f = textView;
        this.g = textView2;
    }

    public static Qb a(View view) {
        int i = 2131364370;
        ThemeImageView themeImageViewA = H5.b.a(view, 2131364370);
        if (themeImageViewA != null) {
            i = 2131364371;
            ThemeImageView themeImageViewA2 = H5.b.a(view, 2131364371);
            if (themeImageViewA2 != null) {
                i = 2131365094;
                PlusFriendEditInputLayout plusFriendEditInputLayoutA = H5.b.a(view, 2131365094);
                if (plusFriendEditInputLayoutA != null) {
                    i = 2131365101;
                    LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131365101);
                    if (linearLayout != null) {
                        i = 2131367060;
                        TextView textView = (TextView) H5.b.a(view, 2131367060);
                        if (textView != null) {
                            i = 2131367061;
                            TextView textView2 = (TextView) H5.b.a(view, 2131367061);
                            if (textView2 != null) {
                                return new Qb((ProtectionLayout) view, themeImageViewA, themeImageViewA2, plusFriendEditInputLayoutA, linearLayout, textView, textView2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static Qb c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static Qb d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560659, viewGroup, false);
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
