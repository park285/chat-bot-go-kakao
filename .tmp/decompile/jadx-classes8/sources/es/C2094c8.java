package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: renamed from: es.c8, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ItemViewChatToolMediaCameraBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2094c8 implements H5.a {
    public final ConstraintLayout a;

    public C2094c8(ConstraintLayout constraintLayout) {
        this.a = constraintLayout;
    }

    public static C2094c8 a(View view) {
        if (view != null) {
            return new C2094c8((ConstraintLayout) view);
        }
        throw new NullPointerException("rootView");
    }

    public static C2094c8 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560081, viewGroup, false);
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
