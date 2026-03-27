package qv;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.r;
import androidx.recyclerview.widget.x;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DrawerNaviCenterScroller.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0014¢\u0006\u0004\b\u0012\u0010\u0013J'\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001d\u001a\u00020\u00118\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lqv/a;", "Landroidx/recyclerview/widget/r;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/view/View;", "targetView", "Landroidx/recyclerview/widget/RecyclerView$B;", "state", "Landroidx/recyclerview/widget/RecyclerView$A$a;", "action", "", "o", "(Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView$B;Landroidx/recyclerview/widget/RecyclerView$A$a;)V", "Landroid/util/DisplayMetrics;", "displayMetrics", "", "v", "(Landroid/util/DisplayMetrics;)F", "Landroidx/recyclerview/widget/RecyclerView$p;", "layoutManager", "Landroidx/recyclerview/widget/x;", "helper", "", "D", "(Landroidx/recyclerview/widget/RecyclerView$p;Landroid/view/View;Landroidx/recyclerview/widget/x;)I", "q", "F", "MILLISECONDS_PER_INCH", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class a extends r {

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public final float MILLISECONDS_PER_INCH;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Context context) {
        super(context);
        Intrinsics.j(context, "context");
        this.MILLISECONDS_PER_INCH = 100.0f;
    }

    public final int D(RecyclerView.p layoutManager, View targetView, x helper) {
        return (helper.g(targetView) + (helper.e(targetView) / 2)) - (layoutManager.getClipToPadding() ? helper.m() + (helper.n() / 2) : helper.h() / 2);
    }

    public void o(View targetView, RecyclerView.B state, RecyclerView.A.a action) {
        Intrinsics.j(targetView, "targetView");
        Intrinsics.j(state, "state");
        Intrinsics.j(action, "action");
        LinearLayoutManager linearLayoutManagerE = e();
        LinearLayoutManager linearLayoutManager = linearLayoutManagerE instanceof LinearLayoutManager ? linearLayoutManagerE : null;
        if (linearLayoutManager != null) {
            x xVarA = x.a(linearLayoutManager);
            Intrinsics.i(xVarA, "createHorizontalHelper(...)");
            int iD = D(linearLayoutManager, targetView, xVarA);
            int iW = w(iD);
            if (iW > 0) {
                action.d(iD, 0, iW, ((r) this).j);
            }
        }
    }

    public float v(DisplayMetrics displayMetrics) {
        return displayMetrics != null ? this.MILLISECONDS_PER_INCH / displayMetrics.densityDpi : super.v(displayMetrics);
    }
}
