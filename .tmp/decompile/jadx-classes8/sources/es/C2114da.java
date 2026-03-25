package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.widget.RoundedImageView;

/* JADX INFO: renamed from: es.da, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MoreTabKakaoNowItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2114da implements H5.a {
    public final ConstraintLayout a;
    public final RoundedImageView b;

    public C2114da(ConstraintLayout constraintLayout, RoundedImageView roundedImageView) {
        this.a = constraintLayout;
        this.b = roundedImageView;
    }

    public static C2114da a(View view) {
        RoundedImageView roundedImageViewA = H5.b.a(view, 2131364233);
        if (roundedImageViewA != null) {
            return new C2114da((ConstraintLayout) view, roundedImageViewA);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(2131364233)));
    }

    public static C2114da c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560448, viewGroup, false);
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
