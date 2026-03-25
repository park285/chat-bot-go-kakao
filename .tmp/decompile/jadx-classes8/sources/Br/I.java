package Br;

import android.view.View;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TopShadowScrollExt.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0019\u0010\u0006\u001a\u00020\u0003*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0019\u0010\t\u001a\u00020\u0003*\u00020\b2\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/recyclerview/widget/RecyclerView;", "Landroid/view/View;", "topShadow", "", "a", "(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/View;)V", "c", "(Landroid/view/View;Landroid/view/View;)V", "Landroidx/core/widget/NestedScrollView;", "b", "(Landroidx/core/widget/NestedScrollView;Landroid/view/View;)V", "core_realRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class I {
    public static final void a(RecyclerView recyclerView, View view) {
        Intrinsics.j(recyclerView, "<this>");
        Intrinsics.j(view, "topShadow");
        if (recyclerView.getLayoutManager() instanceof LinearLayoutManager) {
            recyclerView.addOnScrollListener(new K(view));
        }
    }

    public static final void b(NestedScrollView nestedScrollView, View view) {
        Intrinsics.j(nestedScrollView, "<this>");
        Intrinsics.j(view, "topShadow");
        nestedScrollView.setOnScrollChangeListener(new F(view));
    }

    public static final void c(View view, View view2) {
        Intrinsics.j(view, "<this>");
        Intrinsics.j(view2, "topShadow");
        view.setOnScrollChangeListener(new H(view2));
    }
}
