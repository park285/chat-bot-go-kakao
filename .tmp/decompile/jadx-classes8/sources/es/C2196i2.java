package es;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.google.android.material.button.MaterialButton;
import com.kakao.talk.activity.chatroom.BannerLayout;
import com.kakao.talk.activity.chatroom.spam.view.SpamView;
import com.kakao.talk.core.ui.widget.TdSquareButton;
import com.kakao.talk.util.view.FontSizeAdjustableThemeTextView;

/* JADX INFO: renamed from: es.i2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChatRoomSpamReportBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2196i2 implements H5.a {
    public final LinearLayout a;
    public final LinearLayout b;
    public final ImageView c;
    public final ImageView d;
    public final FontSizeAdjustableThemeTextView e;
    public final FontSizeAdjustableThemeTextView f;
    public final MaterialButton g;
    public final BannerLayout h;
    public final SpamView i;
    public final TdSquareButton j;

    public C2196i2(LinearLayout linearLayout, LinearLayout linearLayout2, ImageView imageView, ImageView imageView2, FontSizeAdjustableThemeTextView fontSizeAdjustableThemeTextView, FontSizeAdjustableThemeTextView fontSizeAdjustableThemeTextView2, MaterialButton materialButton, BannerLayout bannerLayout, SpamView spamView, TdSquareButton tdSquareButton) {
        this.a = linearLayout;
        this.b = linearLayout2;
        this.c = imageView;
        this.d = imageView2;
        this.e = fontSizeAdjustableThemeTextView;
        this.f = fontSizeAdjustableThemeTextView2;
        this.g = materialButton;
        this.h = bannerLayout;
        this.i = spamView;
        this.j = tdSquareButton;
    }

    public static C2196i2 a(View view) {
        LinearLayout linearLayout = (LinearLayout) view;
        int i = 2131362852;
        ImageView imageView = (ImageView) H5.b.a(view, 2131362852);
        if (imageView != null) {
            i = 2131364182;
            ImageView imageView2 = (ImageView) H5.b.a(view, 2131364182);
            if (imageView2 != null) {
                i = 2131365277;
                FontSizeAdjustableThemeTextView fontSizeAdjustableThemeTextViewA = H5.b.a(view, 2131365277);
                if (fontSizeAdjustableThemeTextViewA != null) {
                    i = 2131365279;
                    FontSizeAdjustableThemeTextView fontSizeAdjustableThemeTextViewA2 = H5.b.a(view, 2131365279);
                    if (fontSizeAdjustableThemeTextViewA2 != null) {
                        i = 2131366202;
                        MaterialButton materialButtonA = H5.b.a(view, 2131366202);
                        if (materialButtonA != null) {
                            i = 2131366674;
                            BannerLayout bannerLayoutA = H5.b.a(view, 2131366674);
                            if (bannerLayoutA != null) {
                                i = 2131366673;
                                SpamView spamViewA = H5.b.a(view, 2131366673);
                                if (spamViewA != null) {
                                    i = 2131367713;
                                    TdSquareButton tdSquareButton = (TdSquareButton) H5.b.a(view, 2131367713);
                                    if (tdSquareButton != null) {
                                        return new C2196i2(linearLayout, linearLayout, imageView, imageView2, fontSizeAdjustableThemeTextViewA, fontSizeAdjustableThemeTextViewA2, materialButtonA, bannerLayoutA, spamViewA, tdSquareButton);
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
    public LinearLayout getRoot() {
        return this.a;
    }
}
