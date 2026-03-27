package es;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.activity.chatroom.BannerLayout;
import com.kakao.talk.activity.chatroom.spam.view.SpamView;
import com.kakao.talk.util.view.FontSizeAdjustableThemeTextView;

/* JADX INFO: renamed from: es.f2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChatRoomPlusSpamReportBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2142f2 implements H5.a {
    public final LinearLayout a;
    public final BannerLayout b;
    public final ConstraintLayout c;
    public final TextView d;
    public final FontSizeAdjustableThemeTextView e;
    public final ImageView f;
    public final LinearLayout g;
    public final ImageView h;
    public final FontSizeAdjustableThemeTextView i;
    public final FontSizeAdjustableThemeTextView j;
    public final FontSizeAdjustableThemeTextView k;
    public final LinearLayout l;
    public final SpamView m;
    public final BannerLayout n;
    public final View o;
    public final ImageView p;

    public C2142f2(LinearLayout linearLayout, BannerLayout bannerLayout, ConstraintLayout constraintLayout, TextView textView, FontSizeAdjustableThemeTextView fontSizeAdjustableThemeTextView, ImageView imageView, LinearLayout linearLayout2, ImageView imageView2, FontSizeAdjustableThemeTextView fontSizeAdjustableThemeTextView2, FontSizeAdjustableThemeTextView fontSizeAdjustableThemeTextView3, FontSizeAdjustableThemeTextView fontSizeAdjustableThemeTextView4, LinearLayout linearLayout3, SpamView spamView, BannerLayout bannerLayout2, View view, ImageView imageView3) {
        this.a = linearLayout;
        this.b = bannerLayout;
        this.c = constraintLayout;
        this.d = textView;
        this.e = fontSizeAdjustableThemeTextView;
        this.f = imageView;
        this.g = linearLayout2;
        this.h = imageView2;
        this.i = fontSizeAdjustableThemeTextView2;
        this.j = fontSizeAdjustableThemeTextView3;
        this.k = fontSizeAdjustableThemeTextView4;
        this.l = linearLayout3;
        this.m = spamView;
        this.n = bannerLayout2;
        this.o = view;
        this.p = imageView3;
    }

    public static C2142f2 a(View view) {
        int i = 2131361966;
        BannerLayout bannerLayoutA = H5.b.a(view, 2131361966);
        if (bannerLayoutA != null) {
            i = 2131361981;
            ConstraintLayout constraintLayoutA = H5.b.a(view, 2131361981);
            if (constraintLayoutA != null) {
                i = 2131361982;
                TextView textView = (TextView) H5.b.a(view, 2131361982);
                if (textView != null) {
                    i = 2131361983;
                    FontSizeAdjustableThemeTextView fontSizeAdjustableThemeTextViewA = H5.b.a(view, 2131361983);
                    if (fontSizeAdjustableThemeTextViewA != null) {
                        i = 2131361985;
                        ImageView imageView = (ImageView) H5.b.a(view, 2131361985);
                        if (imageView != null) {
                            LinearLayout linearLayout = (LinearLayout) view;
                            i = 2131362852;
                            ImageView imageView2 = (ImageView) H5.b.a(view, 2131362852);
                            if (imageView2 != null) {
                                i = 2131365277;
                                FontSizeAdjustableThemeTextView fontSizeAdjustableThemeTextViewA2 = H5.b.a(view, 2131365277);
                                if (fontSizeAdjustableThemeTextViewA2 != null) {
                                    i = 2131365279;
                                    FontSizeAdjustableThemeTextView fontSizeAdjustableThemeTextViewA3 = H5.b.a(view, 2131365279);
                                    if (fontSizeAdjustableThemeTextViewA3 != null) {
                                        i = 2131365292;
                                        FontSizeAdjustableThemeTextView fontSizeAdjustableThemeTextViewA4 = H5.b.a(view, 2131365292);
                                        if (fontSizeAdjustableThemeTextViewA4 != null) {
                                            i = 2131366675;
                                            LinearLayout linearLayout2 = (LinearLayout) H5.b.a(view, 2131366675);
                                            if (linearLayout2 != null) {
                                                i = 2131366673;
                                                SpamView spamViewA = H5.b.a(view, 2131366673);
                                                if (spamViewA != null) {
                                                    i = 2131366938;
                                                    BannerLayout bannerLayoutA2 = H5.b.a(view, 2131366938);
                                                    if (bannerLayoutA2 != null) {
                                                        i = 2131367661;
                                                        View viewA = H5.b.a(view, 2131367661);
                                                        if (viewA != null) {
                                                            i = 2131367790;
                                                            ImageView imageView3 = (ImageView) H5.b.a(view, 2131367790);
                                                            if (imageView3 != null) {
                                                                return new C2142f2(linearLayout, bannerLayoutA, constraintLayoutA, textView, fontSizeAdjustableThemeTextViewA, imageView, linearLayout, imageView2, fontSizeAdjustableThemeTextViewA2, fontSizeAdjustableThemeTextViewA3, fontSizeAdjustableThemeTextViewA4, linearLayout2, spamViewA, bannerLayoutA2, viewA, imageView3);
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
