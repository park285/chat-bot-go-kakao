package es;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.kakao.talk.imagekiller.RecyclingImageView;
import com.kakao.talk.widget.RoundedImageView;

/* JADX INFO: compiled from: ProfileFeedNoticeBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Me implements H5.a {
    public final FrameLayout a;
    public final ImageButton b;
    public final View c;
    public final RoundedImageView d;
    public final RecyclingImageView e;
    public final TextView f;
    public final TextView g;
    public final TextView h;
    public final LinearLayout i;

    public Me(FrameLayout frameLayout, ImageButton imageButton, View view, RoundedImageView roundedImageView, RecyclingImageView recyclingImageView, TextView textView, TextView textView2, TextView textView3, LinearLayout linearLayout) {
        this.a = frameLayout;
        this.b = imageButton;
        this.c = view;
        this.d = roundedImageView;
        this.e = recyclingImageView;
        this.f = textView;
        this.g = textView2;
        this.h = textView3;
        this.i = linearLayout;
    }

    public static Me a(View view) {
        int i = 2131362855;
        ImageButton imageButton = (ImageButton) H5.b.a(view, 2131362855);
        if (imageButton != null) {
            i = 2131365948;
            View viewA = H5.b.a(view, 2131365948);
            if (viewA != null) {
                i = 2131365950;
                RoundedImageView roundedImageViewA = H5.b.a(view, 2131365950);
                if (roundedImageViewA != null) {
                    i = 2131365952;
                    RecyclingImageView recyclingImageViewA = H5.b.a(view, 2131365952);
                    if (recyclingImageViewA != null) {
                        i = 2131365955;
                        TextView textView = (TextView) H5.b.a(view, 2131365955);
                        if (textView != null) {
                            i = 2131365956;
                            TextView textView2 = (TextView) H5.b.a(view, 2131365956);
                            if (textView2 != null) {
                                i = 2131365958;
                                TextView textView3 = (TextView) H5.b.a(view, 2131365958);
                                if (textView3 != null) {
                                    i = 2131365984;
                                    LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131365984);
                                    if (linearLayout != null) {
                                        return new Me((FrameLayout) view, imageButton, viewA, roundedImageViewA, recyclingImageViewA, textView, textView2, textView3, linearLayout);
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
    public FrameLayout getRoot() {
        return this.a;
    }
}
