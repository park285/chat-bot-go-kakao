package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.core.ui.widget.ScalableImageView;

/* JADX INFO: renamed from: es.k8, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ItemViewChatToolSlotBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2237k8 implements H5.a {
    public final ConstraintLayout a;
    public final ScalableImageView b;
    public final ConstraintLayout c;
    public final TextView d;

    public C2237k8(ConstraintLayout constraintLayout, ScalableImageView scalableImageView, ConstraintLayout constraintLayout2, TextView textView) {
        this.a = constraintLayout;
        this.b = scalableImageView;
        this.c = constraintLayout2;
        this.d = textView;
    }

    public static C2237k8 a(View view) {
        int i = 2131364536;
        ScalableImageView scalableImageView = (ScalableImageView) H5.b.a(view, 2131364536);
        if (scalableImageView != null) {
            i = 2131364878;
            ConstraintLayout constraintLayoutA = H5.b.a(view, 2131364878);
            if (constraintLayoutA != null) {
                i = 2131367397;
                TextView textView = (TextView) H5.b.a(view, 2131367397);
                if (textView != null) {
                    return new C2237k8((ConstraintLayout) view, scalableImageView, constraintLayoutA, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2237k8 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560089, viewGroup, false);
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
