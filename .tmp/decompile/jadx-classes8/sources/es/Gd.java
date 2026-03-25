package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.plusfriend.view.PlusChipView;

/* JADX INFO: compiled from: PlusScheduleTemplateItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Gd implements H5.a {
    public final ConstraintLayout a;
    public final ImageView b;
    public final View c;
    public final FrameLayout d;
    public final ImageView e;
    public final PlusChipView f;
    public final TextView g;
    public final TextView h;
    public final TextView i;
    public final TextView j;

    public Gd(ConstraintLayout constraintLayout, ImageView imageView, View view, FrameLayout frameLayout, ImageView imageView2, PlusChipView plusChipView, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        this.a = constraintLayout;
        this.b = imageView;
        this.c = view;
        this.d = frameLayout;
        this.e = imageView2;
        this.f = plusChipView;
        this.g = textView;
        this.h = textView2;
        this.i = textView3;
        this.j = textView4;
    }

    public static Gd a(View view) {
        int i = 2131362095;
        ImageView imageView = (ImageView) H5.b.a(view, 2131362095);
        if (imageView != null) {
            i = 2131363264;
            View viewA = H5.b.a(view, 2131363264);
            if (viewA != null) {
                i = 2131363888;
                FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131363888);
                if (frameLayout != null) {
                    i = 2131364196;
                    ImageView imageView2 = (ImageView) H5.b.a(view, 2131364196);
                    if (imageView2 != null) {
                        i = 2131367312;
                        PlusChipView plusChipViewA = H5.b.a(view, 2131367312);
                        if (plusChipViewA != null) {
                            i = 2131367345;
                            TextView textView = (TextView) H5.b.a(view, 2131367345);
                            if (textView != null) {
                                i = 2131367412;
                                TextView textView2 = (TextView) H5.b.a(view, 2131367412);
                                if (textView2 != null) {
                                    i = 2131367503;
                                    TextView textView3 = (TextView) H5.b.a(view, 2131367503);
                                    if (textView3 != null) {
                                        i = 2131367504;
                                        TextView textView4 = (TextView) H5.b.a(view, 2131367504);
                                        if (textView4 != null) {
                                            return new Gd((ConstraintLayout) view, imageView, viewA, frameLayout, imageView2, plusChipViewA, textView, textView2, textView3, textView4);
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

    public static Gd c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560794, viewGroup, false);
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
