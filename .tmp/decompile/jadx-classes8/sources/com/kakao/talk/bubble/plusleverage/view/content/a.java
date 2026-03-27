package com.kakao.talk.bubble.plusleverage.view.content;

import IZ.V;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.kakao.talk.application.App;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PlusCaroulselCardRecyclerDecoration.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 \u00192\u00020\u0001:\u0001\u001aB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J/\u0010\u0011\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001b"}, d2 = {"Lcom/kakao/talk/bubble/plusleverage/view/content/a;", "Landroidx/recyclerview/widget/RecyclerView$o;", "Landroid/content/Context;", "context", "", "hasTail", "<init>", "(Landroid/content/Context;Z)V", "Landroid/graphics/Rect;", "outRect", "Landroid/view/View;", "view", "Landroidx/recyclerview/widget/RecyclerView;", "parent", "Landroidx/recyclerview/widget/RecyclerView$B;", "state", "", "getItemOffsets", "(Landroid/graphics/Rect;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$B;)V", "C", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "D", "Z", "E", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class a extends RecyclerView.o {

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int F = 8;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public final boolean hasTail;

    /* JADX INFO: renamed from: com.kakao.talk.bubble.plusleverage.view.content.a$a, reason: collision with other inner class name and from kotlin metadata */
    /* JADX INFO: compiled from: PlusCaroulselCardRecyclerDecoration.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\bJ\u0015\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/kakao/talk/bubble/plusleverage/view/content/a$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "a", "(Landroid/content/Context;)I", "b", "c", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int a(Context context) {
            Intrinsics.j(context, "context");
            Resources resources = context.getResources();
            return (int) (resources.getDimension(2131165454) + resources.getDimension(2131165449) + resources.getDimension(2131165458) + resources.getDimension(2131165314));
        }

        public final int b(Context context) {
            int iWidth;
            Intrinsics.j(context, "context");
            Resources resources = context.getResources();
            if (V.a.H(context) && (context instanceof Activity)) {
                try {
                    Rect rect = new Rect();
                    ((Activity) context).getWindow().getDecorView().getWindowVisibleDisplayFrame(rect);
                    iWidth = rect.width();
                } catch (Exception unused) {
                    iWidth = 0;
                }
            } else {
                iWidth = 0;
            }
            if (iWidth <= 0) {
                iWidth = resources.getDisplayMetrics().widthPixels;
            }
            if (resources.getConfiguration().orientation != 2 && !r50.i.a.r(App.I.a())) {
                return (int) ((iWidth - a(context)) - resources.getDimension(2131165350));
            }
            if (g00.h.a.b(context)) {
                iWidth = (int) (((double) iWidth) * 0.55d);
            }
            int dimension = ((int) resources.getDimension(2131165350)) + ((int) resources.getDimension(2131166191));
            int iA = iWidth - (a(context) + dimension);
            while (true) {
                int i = iA - dimension;
                if (i <= 0) {
                    return ((int) resources.getDimension(2131166191)) + iA;
                }
                iA = i;
            }
        }

        public final int c(Context context) {
            int iWidth;
            Intrinsics.j(context, "context");
            Resources resources = context.getResources();
            if (V.a.H(context) && (context instanceof Activity)) {
                try {
                    Rect rect = new Rect();
                    ((Activity) context).getWindow().getDecorView().getWindowVisibleDisplayFrame(rect);
                    iWidth = rect.width();
                } catch (Exception unused) {
                    iWidth = 0;
                }
            } else {
                iWidth = 0;
            }
            if (iWidth <= 0) {
                iWidth = resources.getDisplayMetrics().widthPixels;
            }
            if (g00.h.a.b(context)) {
                iWidth = (int) (((double) iWidth) * 0.55d);
            }
            int iA = a(context) + ((iWidth - a(context)) / 2);
            int dimension = ((int) resources.getDimension(2131165350)) + ((int) resources.getDimension(2131166191));
            return ((a(context) + dimension) + (dimension / 2)) - iA;
        }

        public Companion() {
        }
    }

    public a(Context context, boolean z) {
        Intrinsics.j(context, "context");
        this.context = context;
        this.hasTail = z;
    }

    public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.B state) {
        Intrinsics.j(outRect, "outRect");
        Intrinsics.j(view, "view");
        Intrinsics.j(parent, "parent");
        Intrinsics.j(state, "state");
        if (parent.getChildAdapterPosition(view) == (parent.getAdapter() != null ? r4.getItemCount() - 1 : 0)) {
            outRect.right = this.hasTail ? 0 : INSTANCE.b(this.context);
        } else {
            outRect.right = (int) this.context.getResources().getDimension(2131166191);
        }
    }
}
