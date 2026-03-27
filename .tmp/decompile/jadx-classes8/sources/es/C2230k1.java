package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: renamed from: es.k1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChatBotManagingToolbarBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2230k1 implements H5.a {
    public final ConstraintLayout a;
    public final ImageView b;
    public final TextView c;

    public C2230k1(ConstraintLayout constraintLayout, ImageView imageView, TextView textView) {
        this.a = constraintLayout;
        this.b = imageView;
        this.c = textView;
    }

    public static C2230k1 a(View view) {
        int i = 2131362198;
        ImageView imageView = (ImageView) H5.b.a(view, 2131362198);
        if (imageView != null) {
            i = 2131367185;
            TextView textView = (TextView) H5.b.a(view, 2131367185);
            if (textView != null) {
                return new C2230k1((ConstraintLayout) view, imageView, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2230k1 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static C2230k1 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131558821, viewGroup, false);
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
