package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.kakao.talk.core.ui.widget.SquircleImageView;

/* JADX INFO: renamed from: es.w5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FriendFeedChipSuggestStatusMessageViewHolderBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2449w5 implements H5.a {
    public final FrameLayout a;
    public final FrameLayout b;
    public final LinearLayout c;
    public final ImageView d;
    public final TextView e;
    public final ImageView f;
    public final SquircleImageView g;
    public final TextView h;
    public final TextView i;

    public C2449w5(FrameLayout frameLayout, FrameLayout frameLayout2, LinearLayout linearLayout, ImageView imageView, TextView textView, ImageView imageView2, SquircleImageView squircleImageView, TextView textView2, TextView textView3) {
        this.a = frameLayout;
        this.b = frameLayout2;
        this.c = linearLayout;
        this.d = imageView;
        this.e = textView;
        this.f = imageView2;
        this.g = squircleImageView;
        this.h = textView2;
        this.i = textView3;
    }

    public static C2449w5 a(View view) {
        int i = 2131362499;
        FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131362499);
        if (frameLayout != null) {
            i = 2131362986;
            LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131362986);
            if (linearLayout != null) {
                i = 2131363083;
                ImageView imageView = (ImageView) H5.b.a(view, 2131363083);
                if (imageView != null) {
                    i = 2131363260;
                    TextView textView = (TextView) H5.b.a(view, 2131363260);
                    if (textView != null) {
                        i = 2131365247;
                        ImageView imageView2 = (ImageView) H5.b.a(view, 2131365247);
                        if (imageView2 != null) {
                            i = 2131365996;
                            SquircleImageView squircleImageView = (SquircleImageView) H5.b.a(view, 2131365996);
                            if (squircleImageView != null) {
                                i = 2131366723;
                                TextView textView2 = (TextView) H5.b.a(view, 2131366723);
                                if (textView2 != null) {
                                    i = 2131367632;
                                    TextView textView3 = (TextView) H5.b.a(view, 2131367632);
                                    if (textView3 != null) {
                                        return new C2449w5((FrameLayout) view, frameLayout, linearLayout, imageView, textView, imageView2, squircleImageView, textView2, textView3);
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

    public static C2449w5 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559551, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FrameLayout getRoot() {
        return this.a;
    }
}
