package es;

import android.view.View;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: FragmentTchCardSystemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class T4 implements H5.a {
    public final ConstraintLayout a;
    public final RecyclerView b;
    public final Q8 c;
    public final FrameLayout d;

    public T4(ConstraintLayout constraintLayout, RecyclerView recyclerView, Q8 q8, FrameLayout frameLayout) {
        this.a = constraintLayout;
        this.b = recyclerView;
        this.c = q8;
        this.d = frameLayout;
    }

    public static T4 a(View view) {
        int i = 2131366284;
        RecyclerView recyclerViewA = H5.b.a(view, 2131366284);
        if (recyclerViewA != null) {
            i = 2131366752;
            View viewA = H5.b.a(view, 2131366752);
            if (viewA != null) {
                Q8 q8A = Q8.a(viewA);
                FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131366753);
                if (frameLayout != null) {
                    return new T4((ConstraintLayout) view, recyclerViewA, q8A, frameLayout);
                }
                i = 2131366753;
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.a;
    }
}
