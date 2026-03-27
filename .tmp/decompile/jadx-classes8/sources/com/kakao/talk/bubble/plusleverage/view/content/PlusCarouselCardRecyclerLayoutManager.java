package com.kakao.talk.bubble.plusleverage.view.content;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PlusCarouselCardRecyclerLayoutManager.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0007\u0018\u00002\u00020\u0001:\u0001%B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0014¢\u0006\u0004\b\u0012\u0010\u0013J3\u0010\u0018\u001a\u00020\b2\n\u0010\u0015\u001a\u00060\u0014R\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001b\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u0011¢\u0006\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001f\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0018\u0010$\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006&"}, d2 = {"Lcom/kakao/talk/bubble/plusleverage/view/content/PlusCarouselCardRecyclerLayoutManager;", "Landroidx/recyclerview/widget/LinearLayoutManager;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Lcom/kakao/talk/bubble/plusleverage/view/content/PlusCarouselCardRecyclerLayoutManager$a;", "listener", "", "p", "(Lcom/kakao/talk/bubble/plusleverage/view/content/PlusCarouselCardRecyclerLayoutManager$a;)V", "Landroidx/recyclerview/widget/RecyclerView;", "view", "onAttachedToWindow", "(Landroidx/recyclerview/widget/RecyclerView;)V", "Landroidx/recyclerview/widget/RecyclerView$B;", "state", "", "getExtraLayoutSpace", "(Landroidx/recyclerview/widget/RecyclerView$B;)I", "Landroidx/recyclerview/widget/RecyclerView$w;", "recycler", "widthSpec", "heightSpec", "onMeasure", "(Landroidx/recyclerview/widget/RecyclerView$w;Landroidx/recyclerview/widget/RecyclerView$B;II)V", "height", "o", "(I)V", "C", "I", "fixedHeight", "D", "Lcom/kakao/talk/bubble/plusleverage/view/content/PlusCarouselCardRecyclerLayoutManager$a;", "E", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PlusCarouselCardRecyclerLayoutManager extends LinearLayoutManager {

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public int fixedHeight;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public a listener;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public RecyclerView recyclerView;

    /* JADX INFO: compiled from: PlusCarouselCardRecyclerLayoutManager.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/bubble/plusleverage/view/content/PlusCarouselCardRecyclerLayoutManager$a;", "", "", "height", "", "a", "(I)V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface a {
        void a(int height);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlusCarouselCardRecyclerLayoutManager(Context context) {
        super(context);
        Intrinsics.j(context, "context");
    }

    public int getExtraLayoutSpace(RecyclerView.B state) {
        RecyclerView.h adapter;
        if (this.fixedHeight > 0) {
            return super.getExtraLayoutSpace(state);
        }
        int iC = bC.b.a.c(2131165350);
        RecyclerView recyclerView = this.recyclerView;
        return iC * ((recyclerView == null || (adapter = recyclerView.getAdapter()) == null) ? 0 : adapter.getItemCount());
    }

    public final void o(int height) {
        this.fixedHeight = height;
    }

    public void onAttachedToWindow(RecyclerView view) {
        super/*androidx.recyclerview.widget.RecyclerView.p*/.onAttachedToWindow(view);
        this.recyclerView = view;
    }

    public void onMeasure(RecyclerView.w recycler, RecyclerView.B state, int widthSpec, int heightSpec) {
        a aVar;
        Intrinsics.j(recycler, "recycler");
        Intrinsics.j(state, "state");
        if (this.fixedHeight == 0) {
            if (this.recyclerView == null) {
                return;
            }
            int childCount = getChildCount();
            int i = 0;
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                if (childAt == null) {
                    return;
                }
                int measuredHeight = childAt.getMeasuredHeight();
                if (measuredHeight > i) {
                    i = measuredHeight;
                }
            }
            this.fixedHeight = i;
            if (i != 0 && (aVar = this.listener) != null) {
                aVar.a(i);
            }
        }
        setMeasuredDimension(bC.b.a.c(2131165350), this.fixedHeight);
    }

    public final void p(a listener) {
        Intrinsics.j(listener, "listener");
        this.listener = listener;
    }
}
