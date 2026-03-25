package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.kakao.talk.core.ui.widget.emptyview.TdEmptyView;

/* JADX INFO: renamed from: es.a2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChatRoomPickerFragmentBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2051a2 implements H5.a {
    public final FrameLayout a;
    public final C2507z9 b;
    public final ConstraintLayout c;
    public final LinearLayout d;
    public final RecyclerView e;
    public final TdEmptyView f;
    public final ProgressBar g;
    public final RecyclerView h;

    public C2051a2(FrameLayout frameLayout, C2507z9 c2507z9, ConstraintLayout constraintLayout, LinearLayout linearLayout, RecyclerView recyclerView, TdEmptyView tdEmptyView, ProgressBar progressBar, RecyclerView recyclerView2) {
        this.a = frameLayout;
        this.b = c2507z9;
        this.c = constraintLayout;
        this.d = linearLayout;
        this.e = recyclerView;
        this.f = tdEmptyView;
        this.g = progressBar;
        this.h = recyclerView2;
    }

    public static C2051a2 a(View view) {
        int i = 2131361947;
        View viewA = H5.b.a(view, 2131361947);
        if (viewA != null) {
            C2507z9 c2507z9A = C2507z9.a(viewA);
            i = 2131362661;
            ConstraintLayout constraintLayoutA = H5.b.a(view, 2131362661);
            if (constraintLayoutA != null) {
                i = 2131363000;
                LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131363000);
                if (linearLayout != null) {
                    i = 2131364488;
                    RecyclerView recyclerViewA = H5.b.a(view, 2131364488);
                    if (recyclerViewA != null) {
                        i = 2131364910;
                        TdEmptyView tdEmptyView = (TdEmptyView) H5.b.a(view, 2131364910);
                        if (tdEmptyView != null) {
                            i = 2131365109;
                            ProgressBar progressBar = (ProgressBar) H5.b.a(view, 2131365109);
                            if (progressBar != null) {
                                i = 2131366428;
                                RecyclerView recyclerViewA2 = H5.b.a(view, 2131366428);
                                if (recyclerViewA2 != null) {
                                    return new C2051a2((FrameLayout) view, c2507z9A, constraintLayoutA, linearLayout, recyclerViewA, tdEmptyView, progressBar, recyclerViewA2);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2051a2 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559158, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FrameLayout getRoot() {
        return this.a;
    }
}
