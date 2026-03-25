package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.button.MaterialButton;
import com.kakao.talk.core.ui.widget.SquircleImageView;

/* JADX INFO: renamed from: es.r5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FriendFeedChipSuggestBirthdayFriendViewHolderBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2359r5 implements H5.a {
    public final ConstraintLayout a;
    public final View b;
    public final ImageView c;
    public final LinearLayout d;
    public final TextView e;
    public final TextView f;
    public final TextView g;
    public final View h;
    public final RelativeLayout i;
    public final SquircleImageView j;
    public final MaterialButton k;
    public final MaterialButton l;

    public C2359r5(ConstraintLayout constraintLayout, View view, ImageView imageView, LinearLayout linearLayout, TextView textView, TextView textView2, TextView textView3, View view2, RelativeLayout relativeLayout, SquircleImageView squircleImageView, MaterialButton materialButton, MaterialButton materialButton2) {
        this.a = constraintLayout;
        this.b = view;
        this.c = imageView;
        this.d = linearLayout;
        this.e = textView;
        this.f = textView2;
        this.g = textView3;
        this.h = view2;
        this.i = relativeLayout;
        this.j = squircleImageView;
        this.k = materialButton;
        this.l = materialButton2;
    }

    public static C2359r5 a(View view) {
        int i = 2131362551;
        View viewA = H5.b.a(view, 2131362551);
        if (viewA != null) {
            i = 2131363083;
            ImageView imageView = (ImageView) H5.b.a(view, 2131363083);
            if (imageView != null) {
                i = 2131363196;
                LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131363196);
                if (linearLayout != null) {
                    i = 2131363197;
                    TextView textView = (TextView) H5.b.a(view, 2131363197);
                    if (textView != null) {
                        i = 2131363198;
                        TextView textView2 = (TextView) H5.b.a(view, 2131363198);
                        if (textView2 != null) {
                            i = 2131363260;
                            TextView textView3 = (TextView) H5.b.a(view, 2131363260);
                            if (textView3 != null) {
                                i = 2131363264;
                                View viewA2 = H5.b.a(view, 2131363264);
                                if (viewA2 != null) {
                                    i = 2131365943;
                                    RelativeLayout relativeLayout = (RelativeLayout) H5.b.a(view, 2131365943);
                                    if (relativeLayout != null) {
                                        i = 2131365996;
                                        SquircleImageView squircleImageView = (SquircleImageView) H5.b.a(view, 2131365996);
                                        if (squircleImageView != null) {
                                            i = 2131366451;
                                            MaterialButton materialButtonA = H5.b.a(view, 2131366451);
                                            if (materialButtonA != null) {
                                                i = 2131366455;
                                                MaterialButton materialButtonA2 = H5.b.a(view, 2131366455);
                                                if (materialButtonA2 != null) {
                                                    return new C2359r5((ConstraintLayout) view, viewA, imageView, linearLayout, textView, textView2, textView3, viewA2, relativeLayout, squircleImageView, materialButtonA, materialButtonA2);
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

    public static C2359r5 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559546, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.a;
    }
}
