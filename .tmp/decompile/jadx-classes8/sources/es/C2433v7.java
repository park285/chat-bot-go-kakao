package es;

import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.kakao.talk.widget.RoundedImageView;

/* JADX INFO: renamed from: es.v7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ItemProfileZzngCardBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2433v7 implements H5.a {
    public final RelativeLayout a;
    public final RoundedImageView b;
    public final RoundedImageView c;
    public final TextView d;

    public C2433v7(RelativeLayout relativeLayout, RoundedImageView roundedImageView, RoundedImageView roundedImageView2, TextView textView) {
        this.a = relativeLayout;
        this.b = roundedImageView;
        this.c = roundedImageView2;
        this.d = textView;
    }

    public static C2433v7 a(View view) {
        int i = 2131364525;
        RoundedImageView roundedImageViewA = H5.b.a(view, 2131364525);
        if (roundedImageViewA != null) {
            i = 2131364570;
            RoundedImageView roundedImageViewA2 = H5.b.a(view, 2131364570);
            if (roundedImageViewA2 != null) {
                i = 2131367504;
                TextView textView = (TextView) H5.b.a(view, 2131367504);
                if (textView != null) {
                    return new C2433v7((RelativeLayout) view, roundedImageViewA, roundedImageViewA2, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.a;
    }
}
