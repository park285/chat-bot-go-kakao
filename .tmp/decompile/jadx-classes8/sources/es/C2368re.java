package es;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: renamed from: es.re, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ProfileEditViewcountEditViewBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2368re implements H5.a {
    public final ConstraintLayout a;
    public final RecyclerView b;
    public final FrameLayout c;
    public final ImageView d;
    public final C2415u7 e;
    public final TextView f;

    public C2368re(ConstraintLayout constraintLayout, RecyclerView recyclerView, FrameLayout frameLayout, ImageView imageView, C2415u7 c2415u7, TextView textView) {
        this.a = constraintLayout;
        this.b = recyclerView;
        this.c = frameLayout;
        this.d = imageView;
        this.e = c2415u7;
        this.f = textView;
    }

    public static C2368re a(View view) {
        int i = 2131362881;
        RecyclerView recyclerViewA = H5.b.a(view, 2131362881);
        if (recyclerViewA != null) {
            i = 2131364084;
            FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131364084);
            if (frameLayout != null) {
                i = 2131365936;
                ImageView imageView = (ImageView) H5.b.a(view, 2131365936);
                if (imageView != null) {
                    i = 2131366733;
                    View viewA = H5.b.a(view, 2131366733);
                    if (viewA != null) {
                        C2415u7 c2415u7A = C2415u7.a(viewA);
                        i = 2131367554;
                        TextView textView = (TextView) H5.b.a(view, 2131367554);
                        if (textView != null) {
                            return new C2368re((ConstraintLayout) view, recyclerViewA, frameLayout, imageView, c2415u7A, textView);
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
