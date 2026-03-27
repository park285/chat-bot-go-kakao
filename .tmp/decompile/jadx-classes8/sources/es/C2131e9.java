package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.textview.MaterialTextView;

/* JADX INFO: renamed from: es.e9, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LayoutProfileReactionCongratsBottomBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2131e9 implements H5.a {
    public final ConstraintLayout a;
    public final ImageView b;
    public final MaterialTextView c;

    public C2131e9(ConstraintLayout constraintLayout, ImageView imageView, MaterialTextView materialTextView) {
        this.a = constraintLayout;
        this.b = imageView;
        this.c = materialTextView;
    }

    public static C2131e9 a(View view) {
        int i = 2131364313;
        ImageView imageView = (ImageView) H5.b.a(view, 2131364313);
        if (imageView != null) {
            i = 2131367516;
            MaterialTextView materialTextViewA = H5.b.a(view, 2131367516);
            if (materialTextViewA != null) {
                return new C2131e9((ConstraintLayout) view, imageView, materialTextViewA);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2131e9 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static C2131e9 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560311, viewGroup, false);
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
