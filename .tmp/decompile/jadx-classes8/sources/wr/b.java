package wr;

import androidx.recyclerview.widget.RecyclerView;
import com.kakao.talk.core.ui.widget.fastscroll.FastScroller;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import xr.AbstractC3314b;

/* JADX INFO: compiled from: RecyclerViewScrollListener.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u0010\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0012\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0018\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lwr/b;", "Landroidx/recyclerview/widget/RecyclerView$u;", "Lcom/kakao/talk/core/ui/widget/fastscroll/FastScroller;", "scroller", "<init>", "(Lcom/kakao/talk/core/ui/widget/fastscroll/FastScroller;)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "", "newScrollState", "", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", "rv", "dx", "dy", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", "a", "(Landroidx/recyclerview/widget/RecyclerView;)V", "C", "Lcom/kakao/talk/core/ui/widget/fastscroll/FastScroller;", "D", "I", "oldScrollState", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class b extends RecyclerView.u {

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public final FastScroller scroller;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public int oldScrollState;

    public b(FastScroller fastScroller) {
        Intrinsics.j(fastScroller, "scroller");
        this.scroller = fastScroller;
    }

    public final void a(RecyclerView rv) {
        Intrinsics.j(rv, "rv");
        this.scroller.setScrollerPosition(rv.computeVerticalScrollOffset() / (rv.computeVerticalScrollRange() - rv.computeVerticalScrollExtent()));
    }

    public void onScrollStateChanged(RecyclerView recyclerView, int newScrollState) {
        Intrinsics.j(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, newScrollState);
        if (this.oldScrollState == newScrollState) {
            return;
        }
        AbstractC3314b viewProvider = this.scroller.getViewProvider();
        if (viewProvider != null) {
            if (newScrollState == 0) {
                viewProvider.g();
            } else if (newScrollState == 1) {
                viewProvider.h();
            }
        }
        this.oldScrollState = newScrollState;
    }

    public void onScrolled(RecyclerView rv, int dx, int dy) {
        Intrinsics.j(rv, "rv");
        if (this.scroller.j()) {
            a(rv);
        }
    }
}
