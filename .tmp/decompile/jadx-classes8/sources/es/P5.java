package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.kakao.talk.core.ui.widget.SquircleImageView;
import com.kakao.talk.friendv2.widget.FriendTabConstraintWrapLinearLayout;
import com.kakao.talk.theme.widget.ThemeConstraintLayout;

/* JADX INFO: compiled from: FriendListChipFriendViewHolderBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class P5 implements H5.a {
    public final ThemeConstraintLayout a;
    public final ImageView b;
    public final TextView c;
    public final ImageView d;
    public final SquircleImageView e;
    public final FriendTabConstraintWrapLinearLayout f;
    public final ImageView g;
    public final TextView h;

    public P5(ThemeConstraintLayout themeConstraintLayout, ImageView imageView, TextView textView, ImageView imageView2, SquircleImageView squircleImageView, FriendTabConstraintWrapLinearLayout friendTabConstraintWrapLinearLayout, ImageView imageView3, TextView textView2) {
        this.a = themeConstraintLayout;
        this.b = imageView;
        this.c = textView;
        this.d = imageView2;
        this.e = squircleImageView;
        this.f = friendTabConstraintWrapLinearLayout;
        this.g = imageView3;
        this.h = textView2;
    }

    public static P5 a(View view) {
        int i = 2131363083;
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
                        i = 2131366011;
                        FriendTabConstraintWrapLinearLayout friendTabConstraintWrapLinearLayoutA = H5.b.a(view, 2131366011);
                        if (friendTabConstraintWrapLinearLayoutA != null) {
                            i = 2131366158;
                            ImageView imageView3 = (ImageView) H5.b.a(view, 2131366158);
                            if (imageView3 != null) {
                                i = 2131366723;
                                TextView textView2 = (TextView) H5.b.a(view, 2131366723);
                                if (textView2 != null) {
                                    return new P5((ThemeConstraintLayout) view, imageView, textView, imageView2, squircleImageView, friendTabConstraintWrapLinearLayoutA, imageView3, textView2);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static P5 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559574, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ThemeConstraintLayout getRoot() {
        return this.a;
    }
}
