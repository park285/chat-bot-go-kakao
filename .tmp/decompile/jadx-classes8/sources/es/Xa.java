package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.kakao.talk.core.ui.widget.topshadow.TopShadow;

/* JADX INFO: compiled from: NotificationSoundBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Xa implements H5.a {
    public final ConstraintLayout a;
    public final TopShadow b;
    public final RecyclerView c;
    public final TopShadow d;

    public Xa(ConstraintLayout constraintLayout, TopShadow topShadow, RecyclerView recyclerView, TopShadow topShadow2) {
        this.a = constraintLayout;
        this.b = topShadow;
        this.c = recyclerView;
        this.d = topShadow2;
    }

    public static Xa a(View view) {
        int i = 2131362323;
        TopShadow topShadow = (TopShadow) H5.b.a(view, 2131362323);
        if (topShadow != null) {
            i = 2131366641;
            RecyclerView recyclerViewA = H5.b.a(view, 2131366641);
            if (recyclerViewA != null) {
                i = 2131367241;
                TopShadow topShadow2 = (TopShadow) H5.b.a(view, 2131367241);
                if (topShadow2 != null) {
                    return new Xa((ConstraintLayout) view, topShadow, recyclerViewA, topShadow2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static Xa c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static Xa d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560547, viewGroup, false);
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
