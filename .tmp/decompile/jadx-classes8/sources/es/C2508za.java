package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.kakao.talk.core.ui.widget.topshadow.TopShadow;

/* JADX INFO: renamed from: es.za, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MultiProfileChangeActivityBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2508za implements H5.a {
    public final RelativeLayout a;
    public final RecyclerView b;
    public final TopShadow c;

    public C2508za(RelativeLayout relativeLayout, RecyclerView recyclerView, TopShadow topShadow) {
        this.a = relativeLayout;
        this.b = recyclerView;
        this.c = topShadow;
    }

    public static C2508za a(View view) {
        int i = 2131366298;
        RecyclerView recyclerViewA = H5.b.a(view, 2131366298);
        if (recyclerViewA != null) {
            i = 2131367240;
            TopShadow topShadow = (TopShadow) H5.b.a(view, 2131367240);
            if (topShadow != null) {
                return new C2508za((RelativeLayout) view, recyclerViewA, topShadow);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2508za c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static C2508za d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560502, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.a;
    }
}
