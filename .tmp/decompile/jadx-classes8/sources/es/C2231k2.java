package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.util.view.FontSizeAdjustableThemeTextView;

/* JADX INFO: renamed from: es.k2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChatRoomSpamViewBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2231k2 implements H5.a {
    public final View a;
    public final ImageView b;
    public final FontSizeAdjustableThemeTextView c;
    public final ConstraintLayout d;
    public final TextView e;
    public final TextView f;
    public final TextView g;
    public final ImageView h;
    public final FontSizeAdjustableThemeTextView i;
    public final ConstraintLayout j;
    public final View k;
    public final View l;
    public final ImageView m;
    public final FontSizeAdjustableThemeTextView n;
    public final ConstraintLayout o;

    public C2231k2(View view, ImageView imageView, FontSizeAdjustableThemeTextView fontSizeAdjustableThemeTextView, ConstraintLayout constraintLayout, TextView textView, TextView textView2, TextView textView3, ImageView imageView2, FontSizeAdjustableThemeTextView fontSizeAdjustableThemeTextView2, ConstraintLayout constraintLayout2, View view2, View view3, ImageView imageView3, FontSizeAdjustableThemeTextView fontSizeAdjustableThemeTextView3, ConstraintLayout constraintLayout3) {
        this.a = view;
        this.b = imageView;
        this.c = fontSizeAdjustableThemeTextView;
        this.d = constraintLayout;
        this.e = textView;
        this.f = textView2;
        this.g = textView3;
        this.h = imageView2;
        this.i = fontSizeAdjustableThemeTextView2;
        this.j = constraintLayout2;
        this.k = view2;
        this.l = view3;
        this.m = imageView3;
        this.n = fontSizeAdjustableThemeTextView3;
        this.o = constraintLayout3;
    }

    public static C2231k2 a(View view) {
        int i = 2131361972;
        ImageView imageView = (ImageView) H5.b.a(view, 2131361972);
        if (imageView != null) {
            i = 2131361973;
            FontSizeAdjustableThemeTextView fontSizeAdjustableThemeTextViewA = H5.b.a(view, 2131361973);
            if (fontSizeAdjustableThemeTextViewA != null) {
                i = 2131361974;
                ConstraintLayout constraintLayoutA = H5.b.a(view, 2131361974);
                if (constraintLayoutA != null) {
                    i = 2131362135;
                    TextView textView = (TextView) H5.b.a(view, 2131362135);
                    if (textView != null) {
                        i = 2131362136;
                        TextView textView2 = (TextView) H5.b.a(view, 2131362136);
                        if (textView2 != null) {
                            i = 2131362137;
                            TextView textView3 = (TextView) H5.b.a(view, 2131362137);
                            if (textView3 != null) {
                                i = 2131362248;
                                ImageView imageView2 = (ImageView) H5.b.a(view, 2131362248);
                                if (imageView2 != null) {
                                    i = 2131362249;
                                    FontSizeAdjustableThemeTextView fontSizeAdjustableThemeTextViewA2 = H5.b.a(view, 2131362249);
                                    if (fontSizeAdjustableThemeTextViewA2 != null) {
                                        i = 2131362250;
                                        ConstraintLayout constraintLayoutA2 = H5.b.a(view, 2131362250);
                                        if (constraintLayoutA2 != null) {
                                            i = 2131363265;
                                            View viewA = H5.b.a(view, 2131363265);
                                            if (viewA != null) {
                                                i = 2131363266;
                                                View viewA2 = H5.b.a(view, 2131363266);
                                                if (viewA2 != null) {
                                                    i = 2131366203;
                                                    ImageView imageView3 = (ImageView) H5.b.a(view, 2131366203);
                                                    if (imageView3 != null) {
                                                        i = 2131366204;
                                                        FontSizeAdjustableThemeTextView fontSizeAdjustableThemeTextViewA3 = H5.b.a(view, 2131366204);
                                                        if (fontSizeAdjustableThemeTextViewA3 != null) {
                                                            i = 2131366205;
                                                            ConstraintLayout constraintLayoutA3 = H5.b.a(view, 2131366205);
                                                            if (constraintLayoutA3 != null) {
                                                                return new C2231k2(view, imageView, fontSizeAdjustableThemeTextViewA, constraintLayoutA, textView, textView2, textView3, imageView2, fontSizeAdjustableThemeTextViewA2, constraintLayoutA2, viewA, viewA2, imageView3, fontSizeAdjustableThemeTextViewA3, constraintLayoutA3);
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

    public static C2231k2 b(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(2131559172, viewGroup);
        return a(viewGroup);
    }

    public View getRoot() {
        return this.a;
    }
}
