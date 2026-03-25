package es;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.activity.chatroom.BannerLayout;
import com.kakao.talk.core.ui.widget.TdSquareButton;
import com.kakao.talk.util.view.FontSizeAdjustableThemeTextView;

/* JADX INFO: compiled from: CecallChatRoomNoticeLayoutBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class W0 implements H5.a {
    public final BannerLayout a;
    public final AppCompatImageView b;
    public final AppCompatImageView c;
    public final ImageButton d;
    public final ConstraintLayout e;
    public final TdSquareButton f;
    public final FrameLayout g;
    public final FontSizeAdjustableThemeTextView h;
    public final FontSizeAdjustableThemeTextView i;

    public W0(BannerLayout bannerLayout, AppCompatImageView appCompatImageView, AppCompatImageView appCompatImageView2, ImageButton imageButton, ConstraintLayout constraintLayout, TdSquareButton tdSquareButton, FrameLayout frameLayout, FontSizeAdjustableThemeTextView fontSizeAdjustableThemeTextView, FontSizeAdjustableThemeTextView fontSizeAdjustableThemeTextView2) {
        this.a = bannerLayout;
        this.b = appCompatImageView;
        this.c = appCompatImageView2;
        this.d = imageButton;
        this.e = constraintLayout;
        this.f = tdSquareButton;
        this.g = frameLayout;
        this.h = fontSizeAdjustableThemeTextView;
        this.i = fontSizeAdjustableThemeTextView2;
    }

    public static W0 a(View view) {
        int i = 2131362095;
        AppCompatImageView appCompatImageViewA = H5.b.a(view, 2131362095);
        if (appCompatImageViewA != null) {
            i = 2131362563;
            AppCompatImageView appCompatImageViewA2 = H5.b.a(view, 2131362563);
            if (appCompatImageViewA2 != null) {
                i = 2131362852;
                ImageButton imageButton = (ImageButton) H5.b.a(view, 2131362852);
                if (imageButton != null) {
                    i = 2131362947;
                    ConstraintLayout constraintLayoutA = H5.b.a(view, 2131362947);
                    if (constraintLayoutA != null) {
                        i = 2131364581;
                        TdSquareButton tdSquareButton = (TdSquareButton) H5.b.a(view, 2131364581);
                        if (tdSquareButton != null) {
                            i = 2131364863;
                            FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131364863);
                            if (frameLayout != null) {
                                i = 2131365685;
                                FontSizeAdjustableThemeTextView fontSizeAdjustableThemeTextViewA = H5.b.a(view, 2131365685);
                                if (fontSizeAdjustableThemeTextViewA != null) {
                                    i = 2131367154;
                                    FontSizeAdjustableThemeTextView fontSizeAdjustableThemeTextViewA2 = H5.b.a(view, 2131367154);
                                    if (fontSizeAdjustableThemeTextViewA2 != null) {
                                        return new W0((BannerLayout) view, appCompatImageViewA, appCompatImageViewA2, imageButton, constraintLayoutA, tdSquareButton, frameLayout, fontSizeAdjustableThemeTextViewA, fontSizeAdjustableThemeTextViewA2);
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
