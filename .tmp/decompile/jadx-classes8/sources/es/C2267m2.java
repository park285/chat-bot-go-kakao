package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: renamed from: es.m2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChatSideCloneRoomDialogBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2267m2 implements H5.a {
    public final ConstraintLayout a;
    public final C2285n2 b;
    public final C2285n2 c;
    public final ImageView d;
    public final TextView e;

    public C2267m2(ConstraintLayout constraintLayout, C2285n2 c2285n2, C2285n2 c2285n22, ImageView imageView, TextView textView) {
        this.a = constraintLayout;
        this.b = c2285n2;
        this.c = c2285n22;
        this.d = imageView;
        this.e = textView;
    }

    public static C2267m2 a(View view) {
        int i = 2131362850;
        View viewA = H5.b.a(view, 2131362850);
        if (viewA != null) {
            C2285n2 c2285n2A = C2285n2.a(viewA);
            i = 2131362851;
            View viewA2 = H5.b.a(view, 2131362851);
            if (viewA2 != null) {
                C2285n2 c2285n2A2 = C2285n2.a(viewA2);
                i = 2131363232;
                ImageView imageView = (ImageView) H5.b.a(view, 2131363232);
                if (imageView != null) {
                    i = 2131367154;
                    TextView textView = (TextView) H5.b.a(view, 2131367154);
                    if (textView != null) {
                        return new C2267m2((ConstraintLayout) view, c2285n2A, c2285n2A2, imageView, textView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2267m2 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559174, viewGroup, false);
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
