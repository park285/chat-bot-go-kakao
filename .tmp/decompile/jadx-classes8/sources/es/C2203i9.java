package es;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: renamed from: es.i9, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LayoutSuspendedProfileWarningBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2203i9 implements H5.a {
    public final ConstraintLayout a;
    public final ImageView b;
    public final TextView c;

    public C2203i9(ConstraintLayout constraintLayout, ImageView imageView, TextView textView) {
        this.a = constraintLayout;
        this.b = imageView;
        this.c = textView;
    }

    public static C2203i9 a(View view) {
        int i = 2131366853;
        ImageView imageView = (ImageView) H5.b.a(view, 2131366853);
        if (imageView != null) {
            i = 2131366854;
            TextView textView = (TextView) H5.b.a(view, 2131366854);
            if (textView != null) {
                return new C2203i9((ConstraintLayout) view, imageView, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.a;
    }
}
