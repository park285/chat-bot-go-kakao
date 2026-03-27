package Fq;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.kakao.talk.core.ui.widget.fastscroll.FastScroller;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: MediaFastScrollBarController.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR*\u0010\"\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001b8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b\u0017\u0010!¨\u0006#"}, d2 = {"LFq/a;", "", "Lcom/kakao/talk/core/ui/widget/fastscroll/FastScroller;", "fastScroller", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Landroid/view/View;", "paddingView", "<init>", "(Lcom/kakao/talk/core/ui/widget/fastscroll/FastScroller;Landroidx/recyclerview/widget/RecyclerView;Landroid/view/View;)V", "", "height", "", "b", "(I)V", "a", "()V", "Lcom/kakao/talk/core/ui/widget/fastscroll/FastScroller;", "getFastScroller", "()Lcom/kakao/talk/core/ui/widget/fastscroll/FastScroller;", "Landroidx/recyclerview/widget/RecyclerView;", "getRecyclerView", "()Landroidx/recyclerview/widget/RecyclerView;", "c", "Landroid/view/View;", "getPaddingView", "()Landroid/view/View;", "", "value", "d", "Z", "getEnable", "()Z", "(Z)V", "enable", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final FastScroller fastScroller;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final RecyclerView recyclerView;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final View paddingView;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public boolean enable;

    public a(FastScroller fastScroller, RecyclerView recyclerView, View view) {
        Intrinsics.j(fastScroller, "fastScroller");
        Intrinsics.j(recyclerView, "recyclerView");
        Intrinsics.j(view, "paddingView");
        this.fastScroller = fastScroller;
        this.recyclerView = recyclerView;
        this.paddingView = view;
        fastScroller.setRecyclerView(recyclerView);
        fastScroller.setViewProvider(new c());
    }

    public final void a() {
        if (this.enable) {
            View view = this.paddingView;
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            }
            layoutParams.height = 0;
            view.setLayoutParams(layoutParams);
        }
    }

    public final void b(int height) {
        if (this.enable) {
            View view = this.paddingView;
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            }
            layoutParams.height = height;
            view.setLayoutParams(layoutParams);
        }
    }

    public final void c(boolean z) {
        if (z) {
            this.fastScroller.setVisibility(0);
        } else {
            this.fastScroller.setVisibility(8);
        }
        this.enable = z;
    }
}
