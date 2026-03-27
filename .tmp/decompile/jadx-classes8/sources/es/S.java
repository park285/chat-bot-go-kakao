package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.kakao.talk.core.ui.widget.topshadow.TopShadow;
import com.kakao.talk.theme.widget.ThemeBGView;

/* JADX INFO: compiled from: ActivitySilentChatroomBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class S implements H5.a {
    public final ConstraintLayout a;
    public final RecyclerView b;
    public final ThemeBGView c;
    public final TopShadow d;

    public S(ConstraintLayout constraintLayout, RecyclerView recyclerView, ThemeBGView themeBGView, TopShadow topShadow) {
        this.a = constraintLayout;
        this.b = recyclerView;
        this.c = themeBGView;
        this.d = topShadow;
    }

    public static S a(View view) {
        int i = 2131366152;
        RecyclerView recyclerViewA = H5.b.a(view, 2131366152);
        if (recyclerViewA != null) {
            i = 2131366266;
            ThemeBGView themeBGViewA = H5.b.a(view, 2131366266);
            if (themeBGViewA != null) {
                i = 2131367240;
                TopShadow topShadow = (TopShadow) H5.b.a(view, 2131367240);
                if (topShadow != null) {
                    return new S((ConstraintLayout) view, recyclerViewA, themeBGViewA, topShadow);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static S c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static S d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131558498, viewGroup, false);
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
