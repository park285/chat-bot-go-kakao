package com.kakao.talk.core.ui.widget.fastscroll;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.kakao.talk.core.ui.widget.fastscroll.FastScroller;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import wr.b;
import wr.c;
import xr.AbstractC3314b;

/* JADX INFO: compiled from: FastScroller.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u001c\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u0006¢\u0006\u0004\b\u001c\u0010\u001dJ7\u0010$\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\u0006H\u0014¢\u0006\u0004\b$\u0010%J\u0017\u0010'\u001a\u00020\f2\u0006\u0010&\u001a\u00020\u0006H\u0016¢\u0006\u0004\b'\u0010\u0019J\u0015\u0010(\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b(\u0010\u000eJ\r\u0010)\u001a\u00020\u001e¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\fH\u0003¢\u0006\u0004\b+\u0010,J\u0017\u0010/\u001a\u00020\n2\u0006\u0010.\u001a\u00020-H\u0002¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\fH\u0002¢\u0006\u0004\b1\u0010,J\u0017\u00102\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b2\u0010\u000eJ'\u00106\u001a\u00020\n2\u0006\u00103\u001a\u00020\n2\u0006\u00104\u001a\u00020\n2\u0006\u00105\u001a\u00020\nH\u0002¢\u0006\u0004\b6\u00107R\u0014\u0010;\u001a\u0002088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0018\u0010A\u001a\u0004\u0018\u00010>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u0018\u0010C\u001a\u0004\u0018\u00010>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010@R\u0018\u0010G\u001a\u0004\u0018\u00010D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0016\u0010J\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u0016\u0010K\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010IR\u0016\u0010N\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR(\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u00105\u001a\u0004\u0018\u00010\u000f8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010RR\u0018\u0010V\u001a\u0004\u0018\u00010S8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010UR\u0016\u0010X\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010BR\u0016\u0010Z\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010BR\u0016\u0010\\\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010BR\u0016\u0010^\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010IR\u0016\u0010\u001a\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010IR\u0016\u0010\u001b\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010IR\u0014\u0010b\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\ba\u0010IR\u0014\u0010d\u001a\u00020\u001e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bc\u0010*¨\u0006e"}, d2 = {"Lcom/kakao/talk/core/ui/widget/fastscroll/FastScroller;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "relativePos", "", "setRecyclerViewPosition", "(F)V", "Lxr/b;", "viewProvider", "setViewProvider", "(Lxr/b;)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "setRecyclerView", "(Landroidx/recyclerview/widget/RecyclerView;)V", "orientation", "setOrientation", "(I)V", "itemHeight", "itemColCount", "i", "(II)V", "", "changed", "l", "t", "r", "b", "onLayout", "(ZIIII)V", "visibility", "setVisibility", "setScrollerPosition", "j", "()Z", "e", "()V", "Landroid/view/MotionEvent;", "event", "c", "(Landroid/view/MotionEvent;)F", "g", "k", "min", "max", "value", "d", "(FFF)F", "Lwr/b;", "C", "Lwr/b;", "scrollListener", "D", "Landroidx/recyclerview/widget/RecyclerView;", "Landroid/view/View;", "E", "Landroid/view/View;", "bubble", "F", "handle", "Landroid/widget/TextView;", "G", "Landroid/widget/TextView;", "bubbleTextView", "H", "I", "bubbleOffset", "maxVisibility", "J", "Z", "manuallyChangingPosition", "K", "Lxr/b;", "getViewProvider", "()Lxr/b;", "Lwr/c;", "L", "Lwr/c;", "titleProvider", "M", "downRawPosY", "N", "yCoOrdinate", "O", "downPosYInHandleView", "P", "targetPosition", "Q", "R", "S", "touchSlop", "h", "isRecyclerViewNotScrollable", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class FastScroller extends LinearLayout {

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public final b scrollListener;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public RecyclerView recyclerView;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public View bubble;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public View handle;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    public TextView bubbleTextView;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    public int bubbleOffset;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    public int maxVisibility;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    public boolean manuallyChangingPosition;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    public AbstractC3314b viewProvider;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    public c titleProvider;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    public float downRawPosY;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    public float yCoOrdinate;

    /* JADX INFO: renamed from: O, reason: from kotlin metadata */
    public float downPosYInHandleView;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    public int targetPosition;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    public int itemHeight;

    /* JADX INFO: renamed from: R, reason: from kotlin metadata */
    public int itemColCount;

    /* JADX INFO: renamed from: S, reason: from kotlin metadata */
    public final int touchSlop;

    /* JADX INFO: compiled from: FastScroller.kt */
    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\b\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0007¨\u0006\t"}, d2 = {"com/kakao/talk/core/ui/widget/fastscroll/FastScroller$a", "Landroid/view/ViewGroup$OnHierarchyChangeListener;", "Landroid/view/View;", "parent", "child", "", "onChildViewAdded", "(Landroid/view/View;Landroid/view/View;)V", "onChildViewRemoved", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a implements ViewGroup.OnHierarchyChangeListener {
        public a() {
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewAdded(View parent, View child) {
            Intrinsics.j(parent, "parent");
            Intrinsics.j(child, "child");
            FastScroller.this.g();
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewRemoved(View parent, View child) {
            Intrinsics.j(parent, "parent");
            Intrinsics.j(child, "child");
            FastScroller.this.g();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public FastScroller(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.j(context, "context");
    }

    public static final boolean f(FastScroller fastScroller, View view, MotionEvent motionEvent) {
        LinearLayoutManager linearLayoutManager;
        AbstractC3314b abstractC3314b;
        AbstractC3314b abstractC3314b2;
        fastScroller.requestDisallowInterceptTouchEvent(true);
        if (motionEvent.getAction() == 0) {
            RecyclerView recyclerView = fastScroller.recyclerView;
            RecyclerView.p layoutManager = recyclerView != null ? recyclerView.getLayoutManager() : null;
            linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
            if (linearLayoutManager != null) {
                linearLayoutManager.setRecycleChildrenOnDetach(true);
            }
            if (fastScroller.titleProvider != null && (abstractC3314b2 = fastScroller.viewProvider) != null) {
                abstractC3314b2.e();
            }
            fastScroller.manuallyChangingPosition = true;
            fastScroller.downRawPosY = motionEvent.getRawY();
            fastScroller.downPosYInHandleView = motionEvent.getY();
            float rawY = motionEvent.getRawY();
            View view2 = fastScroller.handle;
            fastScroller.yCoOrdinate = rawY - (view2 != null ? view2.getY() : 0.0f);
            return true;
        }
        if (motionEvent.getAction() == 2) {
            fastScroller.manuallyChangingPosition = true;
            Intrinsics.g(motionEvent);
            float fC = fastScroller.c(motionEvent);
            float rawY2 = motionEvent.getRawY() - fastScroller.downRawPosY;
            if (Math.abs(motionEvent.getY() - fastScroller.downPosYInHandleView) > fastScroller.touchSlop) {
                if (Math.abs(rawY2 - ((fastScroller.handle != null ? r7.getHeight() : 0) / 2)) > 2.0f) {
                    fastScroller.setScrollerPosition(fC);
                    fastScroller.setRecyclerViewPosition(fC);
                }
            }
            return true;
        }
        if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
            return false;
        }
        RecyclerView recyclerView2 = fastScroller.recyclerView;
        RecyclerView.p layoutManager2 = recyclerView2 != null ? recyclerView2.getLayoutManager() : null;
        linearLayoutManager = layoutManager2 instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager2 : null;
        if (linearLayoutManager != null) {
            linearLayoutManager.setRecycleChildrenOnDetach(false);
        }
        fastScroller.manuallyChangingPosition = false;
        if (fastScroller.titleProvider != null && (abstractC3314b = fastScroller.viewProvider) != null) {
            abstractC3314b.f();
        }
        fastScroller.downRawPosY = 0.0f;
        fastScroller.downPosYInHandleView = 0.0f;
        return true;
    }

    private final void setRecyclerViewPosition(float relativePos) {
        int i;
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView == null || recyclerView.getAdapter() == null) {
            return;
        }
        RecyclerView.h adapter = recyclerView.getAdapter();
        int itemCount = adapter != null ? adapter.getItemCount() : 0;
        int iD = (int) d(0.0f, itemCount - 1, (int) (itemCount * relativePos));
        if (this.itemHeight <= 0 || (i = this.itemColCount) <= 0) {
            this.targetPosition = iD;
            recyclerView.scrollToPosition(iD);
        } else if (this.targetPosition / i != iD / i) {
            this.targetPosition = iD;
            k(relativePos);
        }
        c cVar = this.titleProvider;
        String strP = cVar != null ? cVar.p(iD) : null;
        TextView textView = this.bubbleTextView;
        if (textView != null) {
            textView.setText(strP);
        }
        if (strP == null || strP.length() == 0) {
            TextView textView2 = this.bubbleTextView;
            if (textView2 != null) {
                textView2.setVisibility(8);
                return;
            }
            return;
        }
        TextView textView3 = this.bubbleTextView;
        if (textView3 != null) {
            textView3.setVisibility(0);
        }
    }

    public final float c(MotionEvent event) {
        if (this.handle != null) {
            return (event.getRawY() - this.yCoOrdinate) / (getHeight() - r0.getHeight());
        }
        return 0.0f;
    }

    public final float d(float min, float max, float value) {
        Object objB;
        try {
            Result.Companion companion = Result.D;
            objB = Result.b(Float.valueOf(kotlin.ranges.b.q(value, Math.min(min, max), Math.max(min, max))));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.D;
            objB = Result.b(ResultKt.a(th));
        }
        Float fValueOf = Float.valueOf(max);
        if (Result.g(objB)) {
            objB = fValueOf;
        }
        return ((Number) objB).floatValue();
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public final void e() {
        View view = this.handle;
        if (view != null) {
            view.setOnTouchListener(new View.OnTouchListener() { // from class: wr.a
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view2, MotionEvent motionEvent) {
                    return FastScroller.f(this.C, view2, motionEvent);
                }
            });
        }
    }

    public final void g() {
        RecyclerView.h adapter;
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView != null) {
            if (recyclerView.getAdapter() == null || (((adapter = recyclerView.getAdapter()) != null && adapter.getItemCount() == 0) || recyclerView.getChildAt(0) == null || h() || this.maxVisibility != 0)) {
                super.setVisibility(4);
            } else {
                super.setVisibility(0);
            }
        }
    }

    public final AbstractC3314b getViewProvider() {
        return this.viewProvider;
    }

    public final boolean h() {
        int height;
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView != null) {
            int childCount = recyclerView.getChildCount();
            int i = 0;
            while (true) {
                if (i >= childCount) {
                    height = 0;
                    break;
                }
                View childAt = recyclerView.getChildAt(i);
                if (childAt.getHeight() > 0) {
                    height = childAt.getHeight();
                    break;
                }
                i++;
            }
            RecyclerView.h adapter = recyclerView.getAdapter();
            if (height * (adapter != null ? adapter.getItemCount() : 0) <= recyclerView.getHeight()) {
                return true;
            }
        }
        return false;
    }

    public final void i(int itemHeight, int itemColCount) {
        this.itemHeight = itemHeight;
        this.itemColCount = itemColCount;
    }

    public final boolean j() {
        if (this.handle != null && !this.manuallyChangingPosition) {
            RecyclerView recyclerView = this.recyclerView;
            if ((recyclerView != null ? recyclerView.getChildCount() : 0) > 0) {
                return true;
            }
        }
        return false;
    }

    public final void k(float relativePos) {
        RecyclerView recyclerView = this.recyclerView;
        int iComputeVerticalScrollRange = recyclerView != null ? recyclerView.computeVerticalScrollRange() : 0;
        RecyclerView recyclerView2 = this.recyclerView;
        int iComputeVerticalScrollOffset = recyclerView2 != null ? recyclerView2.computeVerticalScrollOffset() : 0;
        int iD = ((int) d(0.0f, iComputeVerticalScrollRange, (int) (relativePos * (iComputeVerticalScrollRange - (this.recyclerView != null ? r3.getHeight() : 0))))) - iComputeVerticalScrollOffset;
        if (iD != 0) {
            RecyclerView recyclerView3 = this.recyclerView;
            RecyclerView.p layoutManager = recyclerView3 != null ? recyclerView3.getLayoutManager() : null;
            if (!(layoutManager instanceof LinearLayoutManager)) {
                RecyclerView recyclerView4 = this.recyclerView;
                if (recyclerView4 != null) {
                    recyclerView4.scrollToPosition(this.targetPosition);
                    return;
                }
                return;
            }
            int i = this.targetPosition / this.itemColCount;
            int iMax = i != 0 ? (iComputeVerticalScrollOffset + iD) - (i * this.itemHeight) : 0;
            if (iMax > 0) {
                iMax = Math.min(iMax, (int) (Math.random() * ((double) this.itemHeight)));
            } else if (iMax < 0) {
                iMax = Math.max(iMax, (int) (Math.random() * ((double) (-this.itemHeight))));
            }
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
            int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
            int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
            int i2 = this.targetPosition;
            if (iFindFirstVisibleItemPosition > i2 || i2 > iFindLastVisibleItemPosition) {
                linearLayoutManager.scrollToPositionWithOffset(i2, iMax);
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean changed, int l, int t, int r, int b) {
        RecyclerView recyclerView;
        super.onLayout(changed, l, t, r, b);
        e();
        AbstractC3314b abstractC3314b = this.viewProvider;
        this.bubbleOffset = abstractC3314b != null ? abstractC3314b.b() : 0;
        if (isInEditMode() || (recyclerView = this.recyclerView) == null) {
            return;
        }
        this.scrollListener.a(recyclerView);
    }

    @Override // android.widget.LinearLayout
    public void setOrientation(int orientation) {
        super.setOrientation(orientation == 0 ? 1 : 0);
    }

    public final void setRecyclerView(RecyclerView recyclerView) {
        Intrinsics.j(recyclerView, "recyclerView");
        this.recyclerView = recyclerView;
        if (recyclerView.getAdapter() instanceof c) {
            c adapter = recyclerView.getAdapter();
            this.titleProvider = adapter instanceof c ? adapter : null;
        }
        recyclerView.addOnScrollListener(this.scrollListener);
        g();
        recyclerView.setOnHierarchyChangeListener(new a());
    }

    public final void setScrollerPosition(float relativePos) {
        View view = this.bubble;
        View view2 = this.handle;
        if (view == null || view2 == null) {
            return;
        }
        view.setY(d(0.0f, getHeight() - view.getHeight(), ((getHeight() - view2.getHeight()) * relativePos) + this.bubbleOffset));
        view2.setY(d(0.0f, getHeight() - view2.getHeight(), relativePos * (getHeight() - view2.getHeight())));
    }

    public final void setViewProvider(AbstractC3314b viewProvider) {
        Intrinsics.j(viewProvider, "viewProvider");
        removeAllViews();
        this.viewProvider = viewProvider;
        viewProvider.n(this);
        this.bubble = viewProvider.k(this);
        this.handle = viewProvider.m(this);
        this.bubbleTextView = viewProvider.j();
        addView(this.bubble);
        addView(this.handle);
    }

    @Override // android.view.View
    public void setVisibility(int visibility) {
        this.maxVisibility = visibility;
        g();
    }

    public /* synthetic */ FastScroller(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public FastScroller(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.j(context, "context");
        this.scrollListener = new b(this);
        this.targetPosition = -1;
        this.touchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
        setClipChildren(false);
        this.maxVisibility = getVisibility();
    }
}
