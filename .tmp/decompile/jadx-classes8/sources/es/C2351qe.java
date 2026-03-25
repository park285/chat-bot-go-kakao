package es;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: renamed from: es.qe, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ProfileEditTabBannerLayoutBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2351qe implements H5.a {
    public final ConstraintLayout a;
    public final ImageView b;
    public final TextView c;

    public C2351qe(ConstraintLayout constraintLayout, ImageView imageView, TextView textView) {
        this.a = constraintLayout;
        this.b = imageView;
        this.c = textView;
    }

    public static C2351qe a(View view) {
        int i = 2131363391;
        ImageView imageView = (ImageView) H5.b.a(view, 2131363391);
        if (imageView != null) {
            i = 2131363393;
            TextView textView = (TextView) H5.b.a(view, 2131363393);
            if (textView != null) {
                return new C2351qe((ConstraintLayout) view, imageView, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.a;
    }
}
