package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.kakao.talk.core.ui.widget.TdRadioButton;
import com.kakao.talk.theme.widget.ThemeLinearLayout;
import com.kakao.talk.theme.widget.ThemeTextView;
import com.kakao.talk.widget.ProfileView;
import com.kakao.talk.widget.WrapWidthTextView;

/* JADX INFO: compiled from: MultiProfileChangeItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Aa implements H5.a {
    public final ThemeLinearLayout a;
    public final TdRadioButton b;
    public final WrapWidthTextView c;
    public final ThemeTextView d;
    public final ProfileView e;

    public Aa(ThemeLinearLayout themeLinearLayout, TdRadioButton tdRadioButton, WrapWidthTextView wrapWidthTextView, ThemeTextView themeTextView, ProfileView profileView) {
        this.a = themeLinearLayout;
        this.b = tdRadioButton;
        this.c = wrapWidthTextView;
        this.d = themeTextView;
        this.e = profileView;
    }

    public static Aa a(View view) {
        int i = 2131362680;
        TdRadioButton tdRadioButton = (TdRadioButton) H5.b.a(view, 2131362680);
        if (tdRadioButton != null) {
            i = 2131365277;
            WrapWidthTextView wrapWidthTextViewA = H5.b.a(view, 2131365277);
            if (wrapWidthTextViewA != null) {
                i = 2131365411;
                ThemeTextView themeTextViewA = H5.b.a(view, 2131365411);
                if (themeTextViewA != null) {
                    i = 2131365925;
                    ProfileView profileViewA = H5.b.a(view, 2131365925);
                    if (profileViewA != null) {
                        return new Aa((ThemeLinearLayout) view, tdRadioButton, wrapWidthTextViewA, themeTextViewA, profileViewA);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static Aa c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560503, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ThemeLinearLayout getRoot() {
        return this.a;
    }
}
