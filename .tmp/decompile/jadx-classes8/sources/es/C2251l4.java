package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.kakao.talk.core.ui.widget.topshadow.TopShadow;

/* JADX INFO: renamed from: es.l4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FragmentEditProfileDdayOrderBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2251l4 implements H5.a {
    public final ConstraintLayout a;
    public final RecyclerView b;
    public final TopShadow c;

    public C2251l4(ConstraintLayout constraintLayout, RecyclerView recyclerView, TopShadow topShadow) {
        this.a = constraintLayout;
        this.b = recyclerView;
        this.c = topShadow;
    }

    public static C2251l4 a(View view) {
        int i = 2131366287;
        RecyclerView recyclerViewA = H5.b.a(view, 2131366287);
        if (recyclerViewA != null) {
            i = 2131367240;
            TopShadow topShadow = (TopShadow) H5.b.a(view, 2131367240);
            if (topShadow != null) {
                return new C2251l4((ConstraintLayout) view, recyclerViewA, topShadow);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2251l4 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static C2251l4 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559474, viewGroup, false);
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
