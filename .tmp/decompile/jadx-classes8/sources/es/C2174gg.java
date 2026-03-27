package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.widget.RoundedFrameLayout;

/* JADX INFO: renamed from: es.gg, reason: case insensitive filesystem */
/* JADX INFO: compiled from: TchBadgeModuleViewBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2174gg implements H5.a {
    public final ConstraintLayout a;
    public final ImageView b;
    public final RoundedFrameLayout c;
    public final TextView d;

    public C2174gg(ConstraintLayout constraintLayout, ImageView imageView, RoundedFrameLayout roundedFrameLayout, TextView textView) {
        this.a = constraintLayout;
        this.b = imageView;
        this.c = roundedFrameLayout;
        this.d = textView;
    }

    public static C2174gg a(View view) {
        int i = 2131364297;
        ImageView imageView = (ImageView) H5.b.a(view, 2131364297);
        if (imageView != null) {
            i = 2131364925;
            RoundedFrameLayout roundedFrameLayoutA = H5.b.a(view, 2131364925);
            if (roundedFrameLayoutA != null) {
                i = 2131367091;
                TextView textView = (TextView) H5.b.a(view, 2131367091);
                if (textView != null) {
                    return new C2174gg((ConstraintLayout) view, imageView, roundedFrameLayoutA, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2174gg c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131561576, viewGroup, false);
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
