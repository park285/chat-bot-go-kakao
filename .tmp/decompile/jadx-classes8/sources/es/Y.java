package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.insets.ProtectionLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.kakao.talk.plusfriend.video.view.TchStoreMediaToolbar;

/* JADX INFO: compiled from: ActivityTchStoreMediaViewerBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Y implements H5.a {
    public final ProtectionLayout a;
    public final ConstraintLayout b;
    public final RecyclerView c;
    public final TchStoreMediaToolbar d;

    public Y(ProtectionLayout protectionLayout, ConstraintLayout constraintLayout, RecyclerView recyclerView, TchStoreMediaToolbar tchStoreMediaToolbar) {
        this.a = protectionLayout;
        this.b = constraintLayout;
        this.c = recyclerView;
        this.d = tchStoreMediaToolbar;
    }

    public static Y a(View view) {
        int i = 2131365161;
        ConstraintLayout constraintLayoutA = H5.b.a(view, 2131365161);
        if (constraintLayoutA != null) {
            i = 2131366152;
            RecyclerView recyclerViewA = H5.b.a(view, 2131366152);
            if (recyclerViewA != null) {
                i = 2131367184;
                TchStoreMediaToolbar tchStoreMediaToolbarA = H5.b.a(view, 2131367184);
                if (tchStoreMediaToolbarA != null) {
                    return new Y((ProtectionLayout) view, constraintLayoutA, recyclerViewA, tchStoreMediaToolbarA);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static Y c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static Y d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131558506, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ProtectionLayout getRoot() {
        return this.a;
    }
}
