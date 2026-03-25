package Ar;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.snackbar.BaseTransientBottomBar;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: TdSnackBar.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J_\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011¢\u0006\u0004\b\u0014\u0010\u0015J_\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00162\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011¢\u0006\u0004\b\u0017\u0010\u0018Jc\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00162\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\b\u0001\u0010\u0019\u001a\u00020\u000b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0001\u0010\u001a\u001a\u00020\u000b2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011¢\u0006\u0004\b\u001b\u0010\u001cJ]\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00162\b\b\u0003\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011¢\u0006\u0004\b\u001e\u0010\u001fJ?\u0010\"\u001a\u00020\u00122\u0006\u0010!\u001a\u00020 2\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\b\u0003\u0010\u001d\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\"\u0010#¨\u0006$"}, d2 = {"LAr/h;", "", "<init>", "()V", "Landroid/view/View;", "parentView", "anchorView", "", "contentMessage", "LAr/m;", "thumbnail", "", "duration", "", "hasNavigationBarHeightPadding", "", "actionString", "Lkotlin/Function0;", "", "action", "k", "(Landroid/view/View;Landroid/view/View;Ljava/lang/CharSequence;LAr/m;IZLjava/lang/String;Lkotlin/jvm/functions/Function0;)V", "Landroid/view/ViewGroup;", "n", "(Landroid/view/ViewGroup;Landroid/view/View;Ljava/lang/CharSequence;LAr/m;IZLjava/lang/String;Lkotlin/jvm/functions/Function0;)V", "contentMessageResId", "actionStringResId", "m", "(Landroid/view/ViewGroup;Landroid/view/View;ILAr/m;IZILkotlin/jvm/functions/Function0;)V", "anchorViewId", "l", "(Landroid/view/ViewGroup;ILjava/lang/CharSequence;LAr/m;IZLjava/lang/String;Lkotlin/jvm/functions/Function0;)V", "LAr/l;", "snackBar", "g", "(LAr/l;Landroid/view/View;Landroid/view/View;IZ)V", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class h {
    public static final h a = new h();

    /* JADX INFO: compiled from: TdSnackBar.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Ar/h$a", "Landroid/view/ViewTreeObserver$OnPreDrawListener;", "", "onPreDraw", "()Z", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a implements ViewTreeObserver.OnPreDrawListener {
        public final /* synthetic */ l C;

        public a(l lVar) {
            this.C = lVar;
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            this.C.K().getViewTreeObserver().removeOnPreDrawListener(this);
            CoordinatorLayout.f layoutParams = this.C.K().getLayoutParams();
            CoordinatorLayout.f fVar = layoutParams instanceof CoordinatorLayout.f ? layoutParams : null;
            if (fVar == null) {
                return true;
            }
            fVar.o((CoordinatorLayout.c) null);
            return true;
        }
    }

    /* JADX INFO: compiled from: TdSnackBar.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J!\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Ar/h$b", "Lcom/google/android/material/snackbar/BaseTransientBottomBar$r;", "LAr/l;", "transientBottomBar", "", "event", "", "c", "(LAr/l;I)V", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b extends BaseTransientBottomBar.r<l> {
        public final /* synthetic */ View a;
        public final /* synthetic */ ViewTreeObserver.OnDrawListener b;

        public b(View view, ViewTreeObserver.OnDrawListener onDrawListener) {
            this.a = view;
            this.b = onDrawListener;
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void a(l transientBottomBar, int event) {
            super.a(transientBottomBar, event);
            ViewTreeObserver viewTreeObserver = this.a.getViewTreeObserver();
            if (viewTreeObserver != null) {
                viewTreeObserver.removeOnDrawListener(this.b);
            }
        }
    }

    public static /* synthetic */ void h(h hVar, l lVar, View view, View view2, int i, boolean z, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            view2 = null;
        }
        View view3 = view2;
        if ((i2 & 8) != 0) {
            i = -1;
        }
        int i3 = i;
        if ((i2 & 16) != 0) {
            z = false;
        }
        hVar.g(lVar, view, view3, i3, z);
    }

    public static final void i(l lVar, View view) {
        lVar.A();
    }

    public static final void j(l lVar, l lVar2) {
        int[] iArr = new int[2];
        View viewD = lVar.D();
        if (viewD != null) {
            viewD.getLocationOnScreen(iArr);
        }
        int i = iArr[1];
        lVar.K().getLocationOnScreen(new int[2]);
        lVar2.K().setTranslationY(((i - (r0[1] - lVar2.K().getTranslationY())) - lVar2.K().getHeight()) - (16 * Resources.getSystem().getDisplayMetrics().density));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static /* synthetic */ void o(h hVar, View view, View view2, CharSequence charSequence, m mVar, int i, boolean z, String str, Function0 function0, int i2, Object obj) throws NoWhenBranchMatchedException {
        if ((i2 & 2) != 0) {
            view2 = null;
        }
        if ((i2 & 8) != 0) {
            mVar = null;
        }
        if ((i2 & 16) != 0) {
            i = 3000;
        }
        if ((i2 & 32) != 0) {
            z = false;
        }
        hVar.k(view, view2, charSequence, mVar, i, z, str, function0);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static /* synthetic */ void p(h hVar, ViewGroup viewGroup, int i, CharSequence charSequence, m mVar, int i2, boolean z, String str, Function0 function0, int i3, Object obj) throws NoWhenBranchMatchedException {
        if ((i3 & 2) != 0) {
            i = -1;
        }
        int i4 = i;
        if ((i3 & 8) != 0) {
            mVar = null;
        }
        m mVar2 = mVar;
        if ((i3 & 16) != 0) {
            i2 = 3000;
        }
        hVar.l(viewGroup, i4, charSequence, mVar2, i2, (i3 & 32) != 0 ? false : z, str, function0);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static /* synthetic */ void q(h hVar, ViewGroup viewGroup, View view, int i, m mVar, int i2, boolean z, int i3, Function0 function0, int i4, Object obj) throws NoWhenBranchMatchedException {
        if ((i4 & 2) != 0) {
            view = null;
        }
        if ((i4 & 8) != 0) {
            mVar = null;
        }
        if ((i4 & 16) != 0) {
            i2 = 3000;
        }
        if ((i4 & 32) != 0) {
            z = false;
        }
        hVar.m(viewGroup, view, i, mVar, i2, z, i3, function0);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static /* synthetic */ void r(h hVar, ViewGroup viewGroup, View view, CharSequence charSequence, m mVar, int i, boolean z, String str, Function0 function0, int i2, Object obj) throws NoWhenBranchMatchedException {
        if ((i2 & 2) != 0) {
            view = null;
        }
        if ((i2 & 8) != 0) {
            mVar = null;
        }
        if ((i2 & 16) != 0) {
            i = 3000;
        }
        if ((i2 & 32) != 0) {
            z = false;
        }
        hVar.n(viewGroup, view, charSequence, mVar, i, z, str, function0);
    }

    public static final void s(Function0 function0, View view) {
        function0.invoke();
    }

    public static final void t(Function0 function0, View view) {
        function0.invoke();
    }

    public static final void u(Function0 function0, View view) {
        function0.invoke();
    }

    public static final void v(Function0 function0, View view) {
        function0.invoke();
    }

    public final void g(final l snackBar, View parentView, View anchorView, int anchorViewId, boolean hasNavigationBarHeightPadding) {
        int iN;
        Context context = parentView.getContext();
        snackBar.Z(1);
        snackBar.Y(anchorView);
        if (anchorViewId != -1) {
            snackBar.X(anchorViewId);
        }
        View viewK = snackBar.K();
        viewK.setOnClickListener(new View.OnClickListener() { // from class: Ar.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                h.i(snackBar, view);
            }
        });
        Intrinsics.g(viewK);
        ViewGroup.LayoutParams layoutParams = viewK.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        float f = 13;
        marginLayoutParams.leftMargin = (int) (Resources.getSystem().getDisplayMetrics().density * f);
        marginLayoutParams.rightMargin = (int) (f * Resources.getSystem().getDisplayMetrics().density);
        int i = (int) (16 * Resources.getSystem().getDisplayMetrics().density);
        if (hasNavigationBarHeightPadding) {
            r50.i iVar = r50.i.a;
            Resources resources = context.getResources();
            Intrinsics.i(resources, "getResources(...)");
            iN = iVar.n(resources);
        } else {
            iN = 0;
        }
        marginLayoutParams.bottomMargin = i + iN;
        viewK.setLayoutParams(marginLayoutParams);
        viewK.setPadding(0, 0, 0, 0);
        snackBar.K().getViewTreeObserver().addOnPreDrawListener(new a(snackBar));
        View viewD = snackBar.D();
        if (viewD != null) {
            ViewTreeObserver.OnDrawListener onDrawListener = new ViewTreeObserver.OnDrawListener() { // from class: Ar.e
                @Override // android.view.ViewTreeObserver.OnDrawListener
                public final void onDraw() {
                    h.j(snackBar, snackBar);
                }
            };
            snackBar.u(new b(viewD, onDrawListener));
            ViewTreeObserver viewTreeObserver = viewD.getViewTreeObserver();
            if (viewTreeObserver != null) {
                viewTreeObserver.addOnDrawListener(onDrawListener);
            }
        }
        snackBar.K().setAccessibilityLiveRegion(2);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void k(View parentView, View anchorView, CharSequence contentMessage, m thumbnail, int duration, boolean hasNavigationBarHeightPadding, String actionString, final Function0<Unit> action) throws NoWhenBranchMatchedException {
        Intrinsics.j(parentView, "parentView");
        Intrinsics.j(contentMessage, "contentMessage");
        Intrinsics.j(actionString, "actionString");
        Intrinsics.j(action, "action");
        l lVarC = l.INSTANCE.c(parentView, contentMessage, duration);
        if (thumbnail != null) {
            lVarC.u0(thumbnail);
        }
        lVarC.s0(actionString, new View.OnClickListener() { // from class: Ar.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                h.u(action, view);
            }
        });
        h(a, lVarC, parentView, anchorView, 0, hasNavigationBarHeightPadding, 8, null);
        lVarC.e0();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void l(ViewGroup parentView, int anchorViewId, CharSequence contentMessage, m thumbnail, int duration, boolean hasNavigationBarHeightPadding, String actionString, final Function0<Unit> action) throws NoWhenBranchMatchedException {
        Intrinsics.j(parentView, "parentView");
        Intrinsics.j(contentMessage, "contentMessage");
        Intrinsics.j(actionString, "actionString");
        Intrinsics.j(action, "action");
        l lVarC = l.INSTANCE.c(parentView, contentMessage, duration);
        if (thumbnail != null) {
            lVarC.u0(thumbnail);
        }
        lVarC.s0(actionString, new View.OnClickListener() { // from class: Ar.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                h.t(action, view);
            }
        });
        h(a, lVarC, parentView, null, anchorViewId, hasNavigationBarHeightPadding, 4, null);
        lVarC.e0();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void m(ViewGroup parentView, View anchorView, int contentMessageResId, m thumbnail, int duration, boolean hasNavigationBarHeightPadding, int actionStringResId, final Function0<Unit> action) throws NoWhenBranchMatchedException {
        Intrinsics.j(parentView, "parentView");
        Intrinsics.j(action, "action");
        l lVarB = l.INSTANCE.b(parentView, contentMessageResId, duration);
        if (thumbnail != null) {
            lVarB.u0(thumbnail);
        }
        lVarB.r0(actionStringResId, new View.OnClickListener() { // from class: Ar.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                h.s(action, view);
            }
        });
        h(a, lVarB, parentView, anchorView, 0, hasNavigationBarHeightPadding, 8, null);
        lVarB.e0();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void n(ViewGroup parentView, View anchorView, CharSequence contentMessage, m thumbnail, int duration, boolean hasNavigationBarHeightPadding, String actionString, final Function0<Unit> action) throws NoWhenBranchMatchedException {
        Intrinsics.j(parentView, "parentView");
        Intrinsics.j(contentMessage, "contentMessage");
        Intrinsics.j(actionString, "actionString");
        Intrinsics.j(action, "action");
        l lVarC = l.INSTANCE.c(parentView, contentMessage, duration);
        if (thumbnail != null) {
            lVarC.u0(thumbnail);
        }
        lVarC.s0(actionString, new View.OnClickListener() { // from class: Ar.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                h.v(action, view);
            }
        });
        h(a, lVarC, parentView, anchorView, 0, hasNavigationBarHeightPadding, 8, null);
        lVarC.e0();
    }
}
