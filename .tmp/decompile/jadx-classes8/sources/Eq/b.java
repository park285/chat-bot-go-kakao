package Eq;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DragSelectionListener.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001:\u0002!\u0010B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001d\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010 \u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006\""}, d2 = {"LEq/b;", "Landroidx/recyclerview/widget/RecyclerView$z;", "Landroid/content/Context;", "context", "LEq/b$b;", "callback", "<init>", "(Landroid/content/Context;LEq/b$b;)V", "Landroidx/recyclerview/widget/RecyclerView;", "rv", "Landroid/view/MotionEvent;", "e", "", "c", "(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/MotionEvent;)Z", "", "a", "(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/MotionEvent;)V", "Landroidx/recyclerview/widget/RecyclerView$F;", "g", "(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/MotionEvent;)Landroidx/recyclerview/widget/RecyclerView$F;", "C", "LEq/b$b;", "D", "Landroidx/recyclerview/widget/RecyclerView$F;", "selectViewHolder", "Landroid/view/GestureDetector;", "E", "Landroid/view/GestureDetector;", "gestureDetector", "F", "Z", "dragSelectable", "b", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class b extends RecyclerView.z {

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public final InterfaceC0018b callback;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public RecyclerView.F selectViewHolder;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public final GestureDetector gestureDetector;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public boolean dragSelectable;

    /* JADX INFO: compiled from: DragSelectionListener.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0080\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"LEq/b$a;", "Landroid/view/GestureDetector$SimpleOnGestureListener;", "<init>", "(LEq/b;)V", "Landroid/view/MotionEvent;", "e", "", "onLongPress", "(Landroid/view/MotionEvent;)V", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class a extends GestureDetector.SimpleOnGestureListener {
        public a() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent e) {
            Intrinsics.j(e, "e");
            RecyclerView.F f = b.this.selectViewHolder;
            if (f != null) {
                b bVar = b.this;
                if (f.getBindingAdapterPosition() < 0) {
                    return;
                }
                bVar.dragSelectable = true;
                bVar.callback.d(f);
            }
        }
    }

    /* JADX INFO: renamed from: Eq.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DragSelectionListener.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\n\u001a\u00020\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0004H&¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0007H&¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"LEq/b$b;", "", "Landroidx/recyclerview/widget/RecyclerView$F;", "viewHolder", "", "d", "(Landroidx/recyclerview/widget/RecyclerView$F;)V", "Landroid/view/MotionEvent;", "event", "", "c", "(Landroidx/recyclerview/widget/RecyclerView$F;Landroid/view/MotionEvent;)Z", "a", "()V", "e", "b", "(Landroid/view/MotionEvent;)V", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface InterfaceC0018b {
        void a();

        void b(MotionEvent e);

        boolean c(RecyclerView.F viewHolder, MotionEvent event);

        void d(RecyclerView.F viewHolder);
    }

    public b(Context context, InterfaceC0018b interfaceC0018b) {
        Intrinsics.j(context, "context");
        Intrinsics.j(interfaceC0018b, "callback");
        this.callback = interfaceC0018b;
        this.gestureDetector = new GestureDetector(context, new a());
    }

    public void a(RecyclerView rv, MotionEvent e) {
        Intrinsics.j(rv, "rv");
        Intrinsics.j(e, "e");
        int action = e.getAction();
        if (action != 1) {
            if (action == 2) {
                RecyclerView.F fG = g(rv, e);
                if (this.dragSelectable) {
                    if (!Intrinsics.e(this.selectViewHolder, fG)) {
                        this.selectViewHolder = fG;
                        this.dragSelectable = this.callback.c(fG, e);
                    }
                    if (this.dragSelectable) {
                        this.callback.b(e);
                        return;
                    }
                    return;
                }
                return;
            }
            if (action != 6) {
                return;
            }
        }
        this.callback.a();
        this.selectViewHolder = null;
        this.dragSelectable = false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x002b, code lost:
    
        if (r3 != 6) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean c(androidx.recyclerview.widget.RecyclerView r6, android.view.MotionEvent r7) {
        /*
            r5 = this;
            java.lang.String r0 = "rv"
            kotlin.jvm.internal.Intrinsics.j(r6, r0)
            java.lang.String r0 = "e"
            kotlin.jvm.internal.Intrinsics.j(r7, r0)
            android.view.GestureDetector r0 = r5.gestureDetector
            boolean r0 = r0.onTouchEvent(r7)
            r1 = 0
            r2 = 1
            if (r0 != 0) goto L1b
            boolean r0 = r5.dragSelectable
            if (r0 == 0) goto L19
            goto L1b
        L19:
            r0 = r1
            goto L1c
        L1b:
            r0 = r2
        L1c:
            int r3 = r7.getAction()
            if (r3 == 0) goto L51
            if (r3 == r2) goto L4b
            r4 = 2
            if (r3 == r4) goto L2e
            r2 = 5
            if (r3 == r2) goto L51
            r6 = 6
            if (r3 == r6) goto L4b
            goto L4a
        L2e:
            androidx.recyclerview.widget.RecyclerView$F r1 = r5.selectViewHolder
            if (r1 == 0) goto L4a
            boolean r1 = r5.dragSelectable
            if (r1 == 0) goto L4a
            androidx.recyclerview.widget.RecyclerView$F r6 = r5.g(r6, r7)
            androidx.recyclerview.widget.RecyclerView$F r0 = r5.selectViewHolder
            boolean r0 = kotlin.jvm.internal.Intrinsics.e(r0, r6)
            if (r0 != 0) goto L49
            r5.selectViewHolder = r6
            Eq.b$b r5 = r5.callback
            r5.c(r6, r7)
        L49:
            return r2
        L4a:
            return r0
        L4b:
            r6 = 0
            r5.selectViewHolder = r6
            r5.dragSelectable = r1
            return r0
        L51:
            androidx.recyclerview.widget.RecyclerView$F r6 = r5.g(r6, r7)
            r5.selectViewHolder = r6
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: Eq.b.c(androidx.recyclerview.widget.RecyclerView, android.view.MotionEvent):boolean");
    }

    public final RecyclerView.F g(RecyclerView rv, MotionEvent e) {
        View viewFindChildViewUnder = rv.findChildViewUnder(e.getX(), e.getY());
        if (viewFindChildViewUnder != null) {
            return rv.findContainingViewHolder(viewFindChildViewUnder);
        }
        return null;
    }
}
