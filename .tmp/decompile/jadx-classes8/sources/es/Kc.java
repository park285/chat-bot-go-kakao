package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.imagekiller.RecyclingImageView;

/* JADX INFO: compiled from: PlusFriendPostWriteItemVideoViewBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Kc implements H5.a {
    public final ConstraintLayout a;
    public final View b;
    public final RecyclingImageView c;

    public Kc(ConstraintLayout constraintLayout, View view, RecyclingImageView recyclingImageView) {
        this.a = constraintLayout;
        this.b = view;
        this.c = recyclingImageView;
    }

    public static Kc a(View view) {
        int i = 2131363056;
        View viewA = H5.b.a(view, 2131363056);
        if (viewA != null) {
            i = 2131367712;
            RecyclingImageView recyclingImageViewA = H5.b.a(view, 2131367712);
            if (recyclingImageViewA != null) {
                return new Kc((ConstraintLayout) view, viewA, recyclingImageViewA);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static Kc c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560740, viewGroup, false);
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
