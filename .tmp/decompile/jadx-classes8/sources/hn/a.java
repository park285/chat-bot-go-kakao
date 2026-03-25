package hn;

import android.content.res.Resources;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: PlusLeverageUtils.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J/\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0012¨\u0006\u0015"}, d2 = {"Lhn/a;", "Landroidx/recyclerview/widget/RecyclerView$o;", "", "itemSize", "<init>", "(I)V", "Landroid/graphics/Rect;", "outRect", "Landroid/view/View;", "view", "Landroidx/recyclerview/widget/RecyclerView;", "parent", "Landroidx/recyclerview/widget/RecyclerView$B;", "state", "", "getItemOffsets", "(Landroid/graphics/Rect;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$B;)V", "C", "I", "D", "halfMargin", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class a extends RecyclerView.o {

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public final int itemSize;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public final int halfMargin = (int) (4 * Resources.getSystem().getDisplayMetrics().density);

    public a(int i) {
        this.itemSize = i;
    }

    public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.B state) {
        Intrinsics.j(outRect, "outRect");
        Intrinsics.j(view, "view");
        Intrinsics.j(parent, "parent");
        Intrinsics.j(state, "state");
        super.getItemOffsets(outRect, view, parent, state);
        int i = this.itemSize;
        if (i <= 0) {
            return;
        }
        boolean z = i % 2 != 0;
        int childAdapterPosition = parent.getChildAdapterPosition(view);
        if (z) {
            if (childAdapterPosition != 0) {
                if (childAdapterPosition % 2 == 0) {
                    outRect.left = this.halfMargin;
                } else {
                    outRect.right = this.halfMargin;
                }
            }
        } else if (childAdapterPosition % 2 == 0) {
            outRect.right = this.halfMargin;
        } else {
            outRect.left = this.halfMargin;
        }
        if (childAdapterPosition < this.itemSize - 2) {
            outRect.bottom = (int) (11 * Resources.getSystem().getDisplayMetrics().density);
        }
    }
}
