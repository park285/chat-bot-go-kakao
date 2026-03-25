package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ScrollView;
import com.kakao.talk.activity.chatroom.BannerLayout;
import com.kakao.talk.core.ui.widget.TdSquareButton;
import com.kakao.talk.util.view.FontSizeAdjustableThemeTextView;
import com.kakao.talk.widget.ProfileView;

/* JADX INFO: compiled from: PreMultiChatRoomSettingBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Wd implements H5.a {
    public final BannerLayout a;
    public final TdSquareButton b;
    public final FontSizeAdjustableThemeTextView c;
    public final ProfileView d;
    public final ScrollView e;
    public final TdSquareButton f;
    public final FontSizeAdjustableThemeTextView g;

    public Wd(BannerLayout bannerLayout, TdSquareButton tdSquareButton, FontSizeAdjustableThemeTextView fontSizeAdjustableThemeTextView, ProfileView profileView, ScrollView scrollView, TdSquareButton tdSquareButton2, FontSizeAdjustableThemeTextView fontSizeAdjustableThemeTextView2) {
        this.a = bannerLayout;
        this.b = tdSquareButton;
        this.c = fontSizeAdjustableThemeTextView;
        this.d = profileView;
        this.e = scrollView;
        this.f = tdSquareButton2;
        this.g = fontSizeAdjustableThemeTextView2;
    }

    public static Wd a(View view) {
        int i = 2131362852;
        TdSquareButton tdSquareButton = (TdSquareButton) H5.b.a(view, 2131362852);
        if (tdSquareButton != null) {
            i = 2131363178;
            FontSizeAdjustableThemeTextView fontSizeAdjustableThemeTextViewA = H5.b.a(view, 2131363178);
            if (fontSizeAdjustableThemeTextViewA != null) {
                i = 2131365925;
                ProfileView profileViewA = H5.b.a(view, 2131365925);
                if (profileViewA != null) {
                    i = 2131366333;
                    ScrollView scrollView = (ScrollView) H5.b.a(view, 2131366333);
                    if (scrollView != null) {
                        i = 2131366490;
                        TdSquareButton tdSquareButton2 = (TdSquareButton) H5.b.a(view, 2131366490);
                        if (tdSquareButton2 != null) {
                            i = 2131367154;
                            FontSizeAdjustableThemeTextView fontSizeAdjustableThemeTextViewA2 = H5.b.a(view, 2131367154);
                            if (fontSizeAdjustableThemeTextViewA2 != null) {
                                return new Wd((BannerLayout) view, tdSquareButton, fontSizeAdjustableThemeTextViewA, profileViewA, scrollView, tdSquareButton2, fontSizeAdjustableThemeTextViewA2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static Wd c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static Wd d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560814, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public BannerLayout getRoot() {
        return this.a;
    }
}
