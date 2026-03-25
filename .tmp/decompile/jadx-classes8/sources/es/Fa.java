package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import com.kakao.talk.core.ui.widget.TdCheckBox;
import com.kakao.talk.core.ui.widget.TdRoundButton;
import com.kakao.talk.theme.widget.ThemeLinearLayout;
import com.kakao.talk.theme.widget.ThemeTextView;
import com.kakao.talk.widget.ProfileView;
import com.kakao.talk.widget.WrapWidthTextView;

/* JADX INFO: compiled from: MultiProfileDesignatedFriendItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Fa implements H5.a {
    public final ThemeLinearLayout a;
    public final TdRoundButton b;
    public final TdCheckBox c;
    public final ImageButton d;
    public final WrapWidthTextView e;
    public final ThemeTextView f;
    public final ImageView g;
    public final ProfileView h;
    public final FrameLayout i;

    public Fa(ThemeLinearLayout themeLinearLayout, TdRoundButton tdRoundButton, TdCheckBox tdCheckBox, ImageButton imageButton, WrapWidthTextView wrapWidthTextView, ThemeTextView themeTextView, ImageView imageView, ProfileView profileView, FrameLayout frameLayout) {
        this.a = themeLinearLayout;
        this.b = tdRoundButton;
        this.c = tdCheckBox;
        this.d = imageButton;
        this.e = wrapWidthTextView;
        this.f = themeTextView;
        this.g = imageView;
        this.h = profileView;
        this.i = frameLayout;
    }

    public static Fa a(View view) {
        int i = 2131362514;
        TdRoundButton tdRoundButton = (TdRoundButton) H5.b.a(view, 2131362514);
        if (tdRoundButton != null) {
            i = 2131362680;
            TdCheckBox tdCheckBox = (TdCheckBox) H5.b.a(view, 2131362680);
            if (tdCheckBox != null) {
                i = 2131363317;
                ImageButton imageButton = (ImageButton) H5.b.a(view, 2131363317);
                if (imageButton != null) {
                    i = 2131365277;
                    WrapWidthTextView wrapWidthTextViewA = H5.b.a(view, 2131365277);
                    if (wrapWidthTextViewA != null) {
                        i = 2131365411;
                        ThemeTextView themeTextViewA = H5.b.a(view, 2131365411);
                        if (themeTextViewA != null) {
                            i = 2131365449;
                            ImageView imageView = (ImageView) H5.b.a(view, 2131365449);
                            if (imageView != null) {
                                i = 2131365925;
                                ProfileView profileViewA = H5.b.a(view, 2131365925);
                                if (profileViewA != null) {
                                    i = 2131365992;
                                    FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131365992);
                                    if (frameLayout != null) {
                                        return new Fa((ThemeLinearLayout) view, tdRoundButton, tdCheckBox, imageButton, wrapWidthTextViewA, themeTextViewA, imageView, profileViewA, frameLayout);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static Fa c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560508, viewGroup, false);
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
