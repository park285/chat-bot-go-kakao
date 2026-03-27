package ry0;

import android.content.res.Resources;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import wx0.b;

/* JADX INFO: renamed from: Dq.T, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MediaStoreGridItemDecoration.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001c\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001e\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001b¨\u0006\u001f"}, d2 = {"LDq/T;", "Landroidx/recyclerview/widget/RecyclerView$o;", "<init>", "()V", "Landroid/graphics/Rect;", "outRect", "Landroid/view/View;", "view", "Landroidx/recyclerview/widget/RecyclerView;", "parent", "Landroidx/recyclerview/widget/RecyclerView$B;", "state", "", "getItemOffsets", "(Landroid/graphics/Rect;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$B;)V", "h", "(Landroid/graphics/Rect;)V", "", "position", "Landroidx/recyclerview/widget/GridLayoutManager;", "layoutManager", "g", "(ILandroidx/recyclerview/widget/GridLayoutManager;Landroid/graphics/Rect;)V", "", "f", "(Landroidx/recyclerview/widget/GridLayoutManager;I)Z", "C", "I", "colSpace", "D", "gridSpace", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C0567T extends RecyclerView.o {

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public final int colSpace = b.e(Resources.getSystem().getDisplayMetrics().density * 2.0f);

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public final int gridSpace = b.e(Resources.getSystem().getDisplayMetrics().density * 3.0f);

    public final boolean f(GridLayoutManager layoutManager, int position) {
        return position >= 0 && layoutManager.C().f(position) == layoutManager.y();
    }

    public final void g(int position, GridLayoutManager layoutManager, Rect outRect) {
        int iY = position % layoutManager.y();
        if (iY == 0) {
            outRect.right = this.colSpace;
        } else if (iY == layoutManager.y() - 1) {
            outRect.left = this.colSpace;
        } else {
            outRect.left = iY + (-1) == 0 ? b.e(this.colSpace / 2.0f) : this.colSpace;
            outRect.right = b.e(this.colSpace / 2.0f);
        }
        outRect.bottom = this.gridSpace;
    }

    public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.B state) {
        Intrinsics.j(outRect, "outRect");
        Intrinsics.j(view, "view");
        Intrinsics.j(parent, "parent");
        Intrinsics.j(state, "state");
        super.getItemOffsets(outRect, view, parent, state);
        int childAdapterPosition = parent.getChildAdapterPosition(view);
        RecyclerView.p layoutManager = parent.getLayoutManager();
        GridLayoutManager gridLayoutManager = layoutManager instanceof GridLayoutManager ? (GridLayoutManager) layoutManager : null;
        if (gridLayoutManager == null) {
            return;
        }
        if (f(gridLayoutManager, childAdapterPosition)) {
            h(outRect);
        } else {
            g(childAdapterPosition, gridLayoutManager, outRect);
        }
    }

    public final void h(Rect outRect) {
        int i = this.colSpace;
        outRect.right = i;
        outRect.left = i;
        outRect.bottom = this.gridSpace;
    }
}
