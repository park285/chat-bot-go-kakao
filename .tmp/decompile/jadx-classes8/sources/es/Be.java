package es;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.kakao.talk.activity.friend.feed.CoverTextView;
import com.kakao.talk.widget.RoundedImageView;

/* JADX INFO: compiled from: ProfileFeedCoverTypeBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Be implements H5.a {
    public final LinearLayout a;
    public final RoundedImageView b;
    public final FrameLayout c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final CoverTextView g;
    public final FrameLayout h;
    public final LinearLayout i;
    public final View j;

    public Be(LinearLayout linearLayout, RoundedImageView roundedImageView, FrameLayout frameLayout, TextView textView, TextView textView2, TextView textView3, CoverTextView coverTextView, FrameLayout frameLayout2, LinearLayout linearLayout2, View view) {
        this.a = linearLayout;
        this.b = roundedImageView;
        this.c = frameLayout;
        this.d = textView;
        this.e = textView2;
        this.f = textView3;
        this.g = coverTextView;
        this.h = frameLayout2;
        this.i = linearLayout2;
        this.j = view;
    }

    public static Be a(View view) {
        int i = 2131365950;
        RoundedImageView roundedImageViewA = H5.b.a(view, 2131365950);
        if (roundedImageViewA != null) {
            i = 2131365953;
            FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131365953);
            if (frameLayout != null) {
                i = 2131365955;
                TextView textView = (TextView) H5.b.a(view, 2131365955);
                if (textView != null) {
                    i = 2131365956;
                    TextView textView2 = (TextView) H5.b.a(view, 2131365956);
                    if (textView2 != null) {
                        i = 2131365957;
                        TextView textView3 = (TextView) H5.b.a(view, 2131365957);
                        if (textView3 != null) {
                            i = 2131365961;
                            CoverTextView coverTextViewA = H5.b.a(view, 2131365961);
                            if (coverTextViewA != null) {
                                i = 2131365962;
                                FrameLayout frameLayout2 = (FrameLayout) H5.b.a(view, 2131365962);
                                if (frameLayout2 != null) {
                                    i = 2131365983;
                                    LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131365983);
                                    if (linearLayout != null) {
                                        i = 2131365986;
                                        View viewA = H5.b.a(view, 2131365986);
                                        if (viewA != null) {
                                            return new Be((LinearLayout) view, roundedImageViewA, frameLayout, textView, textView2, textView3, coverTextViewA, frameLayout2, linearLayout, viewA);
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
