package es;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.activity.chatroom.BannerLayout;
import com.kakao.talk.core.ui.widget.TdSquareButton;
import com.kakao.talk.util.view.FontSizeAdjustableThemeTextView;
import com.kakao.talk.widget.ProfileView;

/* JADX INFO: compiled from: VoiceroomChatroomNoticeLayoutBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class ph implements H5.a {
    public final BannerLayout a;
    public final AppCompatImageView b;
    public final ImageButton c;
    public final ConstraintLayout d;
    public final TdSquareButton e;
    public final FrameLayout f;
    public final FontSizeAdjustableThemeTextView g;
    public final ProfileView h;
    public final FontSizeAdjustableThemeTextView i;

    public ph(BannerLayout bannerLayout, AppCompatImageView appCompatImageView, ImageButton imageButton, ConstraintLayout constraintLayout, TdSquareButton tdSquareButton, FrameLayout frameLayout, FontSizeAdjustableThemeTextView fontSizeAdjustableThemeTextView, ProfileView profileView, FontSizeAdjustableThemeTextView fontSizeAdjustableThemeTextView2) {
        this.a = bannerLayout;
        this.b = appCompatImageView;
        this.c = imageButton;
        this.d = constraintLayout;
        this.e = tdSquareButton;
        this.f = frameLayout;
        this.g = fontSizeAdjustableThemeTextView;
        this.h = profileView;
        this.i = fontSizeAdjustableThemeTextView2;
    }

    public static ph a(View view) {
        int i = 2131362095;
        AppCompatImageView appCompatImageViewA = H5.b.a(view, 2131362095);
        if (appCompatImageViewA != null) {
            i = 2131362852;
            ImageButton imageButton = (ImageButton) H5.b.a(view, 2131362852);
            if (imageButton != null) {
                i = 2131362947;
                ConstraintLayout constraintLayoutA = H5.b.a(view, 2131362947);
                if (constraintLayoutA != null) {
                    i = 2131364581;
                    TdSquareButton tdSquareButton = (TdSquareButton) H5.b.a(view, 2131364581);
                    if (tdSquareButton != null) {
                        i = 2131364905;
                        FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131364905);
                        if (frameLayout != null) {
                            i = 2131365685;
                            FontSizeAdjustableThemeTextView fontSizeAdjustableThemeTextViewA = H5.b.a(view, 2131365685);
                            if (fontSizeAdjustableThemeTextViewA != null) {
                                i = 2131365925;
                                ProfileView profileViewA = H5.b.a(view, 2131365925);
                                if (profileViewA != null) {
                                    i = 2131367154;
                                    FontSizeAdjustableThemeTextView fontSizeAdjustableThemeTextViewA2 = H5.b.a(view, 2131367154);
                                    if (fontSizeAdjustableThemeTextViewA2 != null) {
                                        return new ph((BannerLayout) view, appCompatImageViewA, imageButton, constraintLayoutA, tdSquareButton, frameLayout, fontSizeAdjustableThemeTextViewA, profileViewA, fontSizeAdjustableThemeTextViewA2);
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

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public BannerLayout getRoot() {
        return this.a;
    }
}
