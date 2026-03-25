package es;

import android.view.View;
import android.widget.ImageButton;
import android.widget.ScrollView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.activity.chatroom.BannerLayout;
import com.kakao.talk.core.ui.widget.TdSquareButton;
import com.kakao.talk.util.view.FontSizeAdjustableThemeTextView;

/* JADX INFO: compiled from: WarehouseLinkInvitedChatroomNoticeLayoutBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class xh implements H5.a {
    public final BannerLayout a;
    public final TdSquareButton b;
    public final ConstraintLayout c;
    public final ImageButton d;
    public final FontSizeAdjustableThemeTextView e;
    public final ScrollView f;

    public xh(BannerLayout bannerLayout, TdSquareButton tdSquareButton, ConstraintLayout constraintLayout, ImageButton imageButton, FontSizeAdjustableThemeTextView fontSizeAdjustableThemeTextView, ScrollView scrollView) {
        this.a = bannerLayout;
        this.b = tdSquareButton;
        this.c = constraintLayout;
        this.d = imageButton;
        this.e = fontSizeAdjustableThemeTextView;
        this.f = scrollView;
    }

    public static xh a(View view) {
        int i = 2131362694;
        TdSquareButton tdSquareButton = (TdSquareButton) H5.b.a(view, 2131362694);
        if (tdSquareButton != null) {
            i = 2131362845;
            ConstraintLayout constraintLayoutA = H5.b.a(view, 2131362845);
            if (constraintLayoutA != null) {
                i = 2131362852;
                ImageButton imageButton = (ImageButton) H5.b.a(view, 2131362852);
                if (imageButton != null) {
                    i = 2131367154;
                    FontSizeAdjustableThemeTextView fontSizeAdjustableThemeTextViewA = H5.b.a(view, 2131367154);
                    if (fontSizeAdjustableThemeTextViewA != null) {
                        i = 2131367162;
                        ScrollView scrollView = (ScrollView) H5.b.a(view, 2131367162);
                        if (scrollView != null) {
                            return new xh((BannerLayout) view, tdSquareButton, constraintLayoutA, imageButton, fontSizeAdjustableThemeTextViewA, scrollView);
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
