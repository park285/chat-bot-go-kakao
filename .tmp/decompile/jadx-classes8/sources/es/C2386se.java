package es;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;

/* JADX INFO: renamed from: es.se, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ProfileEditorAppBarLayoutBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2386se implements H5.a {
    public final LinearLayout a;
    public final AppCompatImageView b;
    public final AppCompatImageView c;
    public final TextView d;
    public final AppCompatTextView e;
    public final AppCompatImageView f;

    public C2386se(LinearLayout linearLayout, AppCompatImageView appCompatImageView, AppCompatImageView appCompatImageView2, TextView textView, AppCompatTextView appCompatTextView, AppCompatImageView appCompatImageView3) {
        this.a = linearLayout;
        this.b = appCompatImageView;
        this.c = appCompatImageView2;
        this.d = textView;
        this.e = appCompatTextView;
        this.f = appCompatImageView3;
    }

    public static C2386se a(View view) {
        int i = 2131362223;
        AppCompatImageView appCompatImageViewA = H5.b.a(view, 2131362223);
        if (appCompatImageViewA != null) {
            i = 2131362856;
            AppCompatImageView appCompatImageViewA2 = H5.b.a(view, 2131362856);
            if (appCompatImageViewA2 != null) {
                i = 2131363370;
                TextView textView = (TextView) H5.b.a(view, 2131363370);
                if (textView != null) {
                    i = 2131363401;
                    AppCompatTextView appCompatTextViewA = H5.b.a(view, 2131363401);
                    if (appCompatTextViewA != null) {
                        i = 2131366750;
                        AppCompatImageView appCompatImageViewA3 = H5.b.a(view, 2131366750);
                        if (appCompatImageViewA3 != null) {
                            return new C2386se((LinearLayout) view, appCompatImageViewA, appCompatImageViewA2, textView, appCompatTextViewA, appCompatImageViewA3);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.a;
    }
}
