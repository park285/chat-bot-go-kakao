package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.kakao.talk.core.ui.widget.topshadow.TopShadow;

/* JADX INFO: renamed from: es.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ActivityFolderChatEditorBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2264m implements H5.a {
    public final ConstraintLayout a;
    public final ConstraintLayout b;
    public final FrameLayout c;
    public final RecyclerView d;
    public final TopShadow e;

    public C2264m(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, FrameLayout frameLayout, RecyclerView recyclerView, TopShadow topShadow) {
        this.a = constraintLayout;
        this.b = constraintLayout2;
        this.c = frameLayout;
        this.d = recyclerView;
        this.e = topShadow;
    }

    public static C2264m a(View view) {
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        int i = 2131366033;
        FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131366033);
        if (frameLayout != null) {
            i = 2131366149;
            RecyclerView recyclerViewA = H5.b.a(view, 2131366149);
            if (recyclerViewA != null) {
                i = 2131367240;
                TopShadow topShadow = (TopShadow) H5.b.a(view, 2131367240);
                if (topShadow != null) {
                    return new C2264m(constraintLayout, constraintLayout, frameLayout, recyclerViewA, topShadow);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2264m c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static C2264m d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131558458, viewGroup, false);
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
