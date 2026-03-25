package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: renamed from: es.i8, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ItemViewChatToolMediaUnknownBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2202i8 implements H5.a {
    public final ConstraintLayout a;

    public C2202i8(ConstraintLayout constraintLayout) {
        this.a = constraintLayout;
    }

    public static C2202i8 a(View view) {
        if (view != null) {
            return new C2202i8((ConstraintLayout) view);
        }
        throw new NullPointerException("rootView");
    }

    public static C2202i8 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560087, viewGroup, false);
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
