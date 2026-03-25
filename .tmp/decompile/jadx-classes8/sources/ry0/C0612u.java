package ry0;

import Eq.b;
import android.content.Context;
import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import wq.InterfaceC3309a;
import wq.h;

/* JADX INFO: renamed from: Dq.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MediaStoreDragSelectionManager.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001b\u0010$\u001a\u00020\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#¨\u0006%"}, d2 = {"LDq/u;", "", "Landroid/content/Context;", "context", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "LDq/U;", "pagingAdapter", "LDq/X;", "viewModel", "<init>", "(Landroid/content/Context;Landroidx/recyclerview/widget/RecyclerView;LDq/U;LDq/X;)V", "LEq/b;", "g", "()LEq/b;", "a", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "b", "Landroidx/recyclerview/widget/RecyclerView;", "i", "()Landroidx/recyclerview/widget/RecyclerView;", "c", "LDq/U;", "h", "()LDq/U;", "d", "LDq/X;", "j", "()LDq/X;", "LEq/a;", "e", "Lkotlin/Lazy;", "f", "()LEq/a;", "dragAutoScroller", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C0612u {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final RecyclerView recyclerView;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final C0568U pagingAdapter;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final AbstractC0571X viewModel;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Lazy dragAutoScroller;

    /* JADX INFO: renamed from: Dq.u$a */
    /* JADX INFO: compiled from: MediaStoreDragSelectionManager.kt */
    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\n\u001a\u00020\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Dq/u$a", "LEq/b$b;", "Landroidx/recyclerview/widget/RecyclerView$F;", "viewHolder", "", "d", "(Landroidx/recyclerview/widget/RecyclerView$F;)V", "Landroid/view/MotionEvent;", "event", "", "c", "(Landroidx/recyclerview/widget/RecyclerView$F;Landroid/view/MotionEvent;)Z", "a", "()V", "e", "b", "(Landroid/view/MotionEvent;)V", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a implements b.InterfaceC0018b {
        public a() {
        }

        @Override // Eq.b.InterfaceC0018b
        public void a() {
            C0612u.this.f().i();
            C0612u.this.getPagingAdapter().J();
        }

        @Override // Eq.b.InterfaceC0018b
        public void b(MotionEvent e) {
            Intrinsics.j(e, "e");
            int height = C0612u.this.getRecyclerView().getHeight() / 8;
            if (e.getY() > C0612u.this.getRecyclerView().getHeight() - height) {
                C0612u.this.f().f();
            } else if (e.getY() < height) {
                C0612u.this.f().h();
            } else {
                C0612u.this.f().g();
            }
        }

        @Override // Eq.b.InterfaceC0018b
        public boolean c(RecyclerView.F viewHolder, MotionEvent event) {
            Intrinsics.j(event, "event");
            if (viewHolder == null) {
                return true;
            }
            boolean z = ((long) C0612u.this.getViewModel().L2().size()) >= C0612u.this.getViewModel().H0().getMaxSelectCount();
            boolean zIsEmpty = C0612u.this.getViewModel().L2().isEmpty();
            if (!z && !zIsEmpty) {
                C0612u.this.getPagingAdapter().L(viewHolder.getBindingAdapterPosition());
                return true;
            }
            if (z) {
                C0612u.this.getViewModel().s2(new InterfaceC3309a.OverMaxSelectCount((int) C0612u.this.getViewModel().H0().getMaxSelectCount()));
            }
            C0612u.this.f().i();
            C0612u.this.getPagingAdapter().J();
            return false;
        }

        @Override // Eq.b.InterfaceC0018b
        public void d(RecyclerView.F viewHolder) {
            Intrinsics.j(viewHolder, "viewHolder");
            if ((viewHolder instanceof C0594c) || (viewHolder instanceof C0590Y) || (viewHolder instanceof C0597f) || (viewHolder instanceof C0607p) || (C0612u.this.getViewModel().H0() instanceof h.b)) {
                return;
            }
            C0612u.this.getPagingAdapter().P(viewHolder.getBindingAdapterPosition());
            C0612u.this.getRecyclerView().getParent().requestDisallowInterceptTouchEvent(true);
        }
    }

    public C0612u(Context context, RecyclerView recyclerView, C0568U c0568u, AbstractC0571X abstractC0571X) {
        Intrinsics.j(context, "context");
        Intrinsics.j(recyclerView, "recyclerView");
        Intrinsics.j(c0568u, "pagingAdapter");
        Intrinsics.j(abstractC0571X, "viewModel");
        this.context = context;
        this.recyclerView = recyclerView;
        this.pagingAdapter = c0568u;
        this.viewModel = abstractC0571X;
        this.dragAutoScroller = LazyKt__LazyJVMKt.b(new Function0() { // from class: Dq.s
            public final Object invoke() {
                return C0612u.d(this.C);
            }
        });
    }

    public static final Eq.a d(C0612u c0612u) {
        return new Eq.a(c0612u.recyclerView, 0, new Function0() { // from class: Dq.t
            public final Object invoke() {
                return Boolean.valueOf(C0612u.e());
            }
        }, 2, null);
    }

    public static final boolean e() {
        return false;
    }

    public final Eq.a f() {
        return (Eq.a) this.dragAutoScroller.getValue();
    }

    public final b g() {
        return new b(this.context, new a());
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final C0568U getPagingAdapter() {
        return this.pagingAdapter;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final RecyclerView getRecyclerView() {
        return this.recyclerView;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final AbstractC0571X getViewModel() {
        return this.viewModel;
    }
}
