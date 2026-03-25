package es;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.activity.chatroom.BannerLayout;
import com.kakao.talk.core.ui.widget.TdSquareButton;
import com.kakao.talk.util.view.FontSizeAdjustableThemeTextView;
import com.kakao.talk.widget.ProfileView;
import com.kakao.talk.widget.RoundedImageView;

/* JADX INFO: renamed from: es.u9, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LinkifyNoticeLayoutBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2417u9 implements H5.a {
    public final BannerLayout a;
    public final Barrier b;
    public final ConstraintLayout c;
    public final ImageButton d;
    public final RoundedImageView e;
    public final TdSquareButton f;
    public final FrameLayout g;
    public final ImageView h;
    public final ProfileView i;
    public final FontSizeAdjustableThemeTextView j;
    public final FontSizeAdjustableThemeTextView k;

    public C2417u9(BannerLayout bannerLayout, Barrier barrier, ConstraintLayout constraintLayout, ImageButton imageButton, RoundedImageView roundedImageView, TdSquareButton tdSquareButton, FrameLayout frameLayout, ImageView imageView, ProfileView profileView, FontSizeAdjustableThemeTextView fontSizeAdjustableThemeTextView, FontSizeAdjustableThemeTextView fontSizeAdjustableThemeTextView2) {
        this.a = bannerLayout;
        this.b = barrier;
        this.c = constraintLayout;
        this.d = imageButton;
        this.e = roundedImageView;
        this.f = tdSquareButton;
        this.g = frameLayout;
        this.h = imageView;
        this.i = profileView;
        this.j = fontSizeAdjustableThemeTextView;
        this.k = fontSizeAdjustableThemeTextView2;
    }

    public static C2417u9 a(View view) {
        int i = 2131362187;
        Barrier barrierA = H5.b.a(view, 2131362187);
        if (barrierA != null) {
            i = 2131362845;
            ConstraintLayout constraintLayoutA = H5.b.a(view, 2131362845);
            if (constraintLayoutA != null) {
                i = 2131362852;
                ImageButton imageButton = (ImageButton) H5.b.a(view, 2131362852);
                if (imageButton != null) {
                    i = 2131363334;
                    RoundedImageView roundedImageViewA = H5.b.a(view, 2131363334);
                    if (roundedImageViewA != null) {
                        i = 2131364031;
                        TdSquareButton tdSquareButton = (TdSquareButton) H5.b.a(view, 2131364031);
                        if (tdSquareButton != null) {
                            i = 2131364905;
                            FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131364905);
                            if (frameLayout != null) {
                                i = 2131365072;
                                ImageView imageView = (ImageView) H5.b.a(view, 2131365072);
                                if (imageView != null) {
                                    i = 2131365925;
                                    ProfileView profileViewA = H5.b.a(view, 2131365925);
                                    if (profileViewA != null) {
                                        i = 2131366790;
                                        FontSizeAdjustableThemeTextView fontSizeAdjustableThemeTextViewA = H5.b.a(view, 2131366790);
                                        if (fontSizeAdjustableThemeTextViewA != null) {
                                            i = 2131367154;
                                            FontSizeAdjustableThemeTextView fontSizeAdjustableThemeTextViewA2 = H5.b.a(view, 2131367154);
                                            if (fontSizeAdjustableThemeTextViewA2 != null) {
                                                return new C2417u9((BannerLayout) view, barrierA, constraintLayoutA, imageButton, roundedImageViewA, tdSquareButton, frameLayout, imageView, profileViewA, fontSizeAdjustableThemeTextViewA, fontSizeAdjustableThemeTextViewA2);
                                            }
                                        }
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
