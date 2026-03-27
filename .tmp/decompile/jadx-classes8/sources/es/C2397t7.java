package es;

import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: renamed from: es.t7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ItemProfileStickerPollListBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2397t7 implements H5.a {
    public final ConstraintLayout a;
    public final EditText b;
    public final ImageView c;
    public final ImageView d;
    public final ImageView e;
    public final ProgressBar f;
    public final TextView g;

    public C2397t7(ConstraintLayout constraintLayout, EditText editText, ImageView imageView, ImageView imageView2, ImageView imageView3, ProgressBar progressBar, TextView textView) {
        this.a = constraintLayout;
        this.b = editText;
        this.c = imageView;
        this.d = imageView2;
        this.e = imageView3;
        this.f = progressBar;
        this.g = textView;
    }

    public static C2397t7 a(View view) {
        int i = 2131363516;
        EditText editText = (EditText) H5.b.a(view, 2131363516);
        if (editText != null) {
            i = 2131364516;
            ImageView imageView = (ImageView) H5.b.a(view, 2131364516);
            if (imageView != null) {
                i = 2131364527;
                ImageView imageView2 = (ImageView) H5.b.a(view, 2131364527);
                if (imageView2 != null) {
                    i = 2131364552;
                    ImageView imageView3 = (ImageView) H5.b.a(view, 2131364552);
                    if (imageView3 != null) {
                        i = 2131366038;
                        ProgressBar progressBar = (ProgressBar) H5.b.a(view, 2131366038);
                        if (progressBar != null) {
                            i = 2131367443;
                            TextView textView = (TextView) H5.b.a(view, 2131367443);
                            if (textView != null) {
                                return new C2397t7((ConstraintLayout) view, editText, imageView, imageView2, imageView3, progressBar, textView);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.a;
    }
}
