package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.kakao.talk.core.ui.widget.SquircleImageView;
import com.kakao.talk.core.ui.widget.TdRoundButton;
import com.kakao.talk.friendv2.widget.FriendTabConstraintWrapLinearLayout;
import com.kakao.talk.theme.widget.ThemeConstraintLayout;

/* JADX INFO: renamed from: es.c6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FriendTabBirthdayFriendsFriendViewHolderBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2092c6 implements H5.a {
    public final ThemeConstraintLayout a;
    public final ImageView b;
    public final ImageView c;
    public final TextView d;
    public final TextView e;
    public final LinearLayout f;
    public final TextView g;
    public final View h;
    public final TdRoundButton i;
    public final SquircleImageView j;
    public final FriendTabConstraintWrapLinearLayout k;

    public C2092c6(ThemeConstraintLayout themeConstraintLayout, ImageView imageView, ImageView imageView2, TextView textView, TextView textView2, LinearLayout linearLayout, TextView textView3, View view, TdRoundButton tdRoundButton, SquircleImageView squircleImageView, FriendTabConstraintWrapLinearLayout friendTabConstraintWrapLinearLayout) {
        this.a = themeConstraintLayout;
        this.b = imageView;
        this.c = imageView2;
        this.d = textView;
        this.e = textView2;
        this.f = linearLayout;
        this.g = textView3;
        this.h = view;
        this.i = tdRoundButton;
        this.j = squircleImageView;
        this.k = friendTabConstraintWrapLinearLayout;
    }

    public static C2092c6 a(View view) {
        int i = 2131362552;
        ImageView imageView = (ImageView) H5.b.a(view, 2131362552);
        if (imageView != null) {
            i = 2131363083;
            ImageView imageView2 = (ImageView) H5.b.a(view, 2131363083);
            if (imageView2 != null) {
                i = 2131363124;
                TextView textView = (TextView) H5.b.a(view, 2131363124);
                if (textView != null) {
                    i = 2131363190;
                    TextView textView2 = (TextView) H5.b.a(view, 2131363190);
                    if (textView2 != null) {
                        i = 2131363196;
                        LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131363196);
                        if (linearLayout != null) {
                            i = 2131363260;
                            TextView textView3 = (TextView) H5.b.a(view, 2131363260);
                            if (textView3 != null) {
                                i = 2131363270;
                                View viewA = H5.b.a(view, 2131363270);
                                if (viewA != null) {
                                    i = 2131364030;
                                    TdRoundButton tdRoundButton = (TdRoundButton) H5.b.a(view, 2131364030);
                                    if (tdRoundButton != null) {
                                        i = 2131365996;
                                        SquircleImageView squircleImageView = (SquircleImageView) H5.b.a(view, 2131365996);
                                        if (squircleImageView != null) {
                                            i = 2131366011;
                                            FriendTabConstraintWrapLinearLayout friendTabConstraintWrapLinearLayoutA = H5.b.a(view, 2131366011);
                                            if (friendTabConstraintWrapLinearLayoutA != null) {
                                                return new C2092c6((ThemeConstraintLayout) view, imageView, imageView2, textView, textView2, linearLayout, textView3, viewA, tdRoundButton, squircleImageView, friendTabConstraintWrapLinearLayoutA);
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

    public static C2092c6 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559588, viewGroup, false);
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
