package Br;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SupportShadowRecyclerViewScrollChangeListener.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0007\n\u0002\b\u0017\b\u0017\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J'\u0010\r\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J1\u0010\u0018\u001a\u00020\u00142\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\f0\u00132\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\f0\u0016H\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001c\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001d\u0010\u001bJ\u000f\u0010\u001e\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001e\u0010\u001bR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001f\u001a\u0004\b \u0010!R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u001f\u001a\u0004\b#\u0010!R\u0016\u0010'\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010(\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010&R\u0016\u0010*\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010&R\u0016\u0010,\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010&R\u0016\u0010.\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010&R\u0016\u00100\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010&R\u0016\u00103\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u00105\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00102R\u0018\u00108\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0018\u0010:\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u00107¨\u0006;"}, d2 = {"LBr/t;", "Landroidx/recyclerview/widget/RecyclerView$u;", "Landroid/view/View;", "topShadow", "bottomShadow", "<init>", "(Landroid/view/View;Landroid/view/View;)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "", "dx", "dy", "", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", "", "isVisible", "q", "(Z)V", "Lkotlin/Function1;", "Landroid/animation/ValueAnimator;", "onUpdate", "Lkotlin/Function0;", "onAnimationEnd", "n", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)Landroid/animation/ValueAnimator;", "x", "()V", "C", "r", "u", "Landroid/view/View;", "getTopShadow", "()Landroid/view/View;", "D", "getBottomShadow", "", "E", "F", "topShadowAlpha", "bottomShadowAlpha", "G", "prevTopShadowAlpha", "H", "nextTopShadowAlpha", "I", "prevBottomShadowAlpha", "J", "nextBottomShadowAlpha", "K", "Z", "topShadowAnimStatus", "L", "bottomShadowAnimStatus", "M", "Landroid/animation/ValueAnimator;", "topShadowFadeAnim", "N", "bottomShadowFadeAnim", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public class t extends RecyclerView.u {

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public final View topShadow;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public final View bottomShadow;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public float topShadowAlpha;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public float bottomShadowAlpha;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    public float prevTopShadowAlpha;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    public float nextTopShadowAlpha;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    public float prevBottomShadowAlpha;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    public float nextBottomShadowAlpha;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    public boolean topShadowAnimStatus;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    public boolean bottomShadowAnimStatus;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    public ValueAnimator topShadowFadeAnim;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    public ValueAnimator bottomShadowFadeAnim;

    /* JADX INFO: compiled from: SupportShadowRecyclerViewScrollChangeListener.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0006¨\u0006\n"}, d2 = {"Br/t$a", "Landroid/animation/Animator$AnimatorListener;", "Landroid/animation/Animator;", "animation", "", "onAnimationRepeat", "(Landroid/animation/Animator;)V", "onAnimationEnd", "onAnimationCancel", "onAnimationStart", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a implements Animator.AnimatorListener {
        public final /* synthetic */ Function0<Unit> C;

        public a(Function0<Unit> function0) {
            this.C = function0;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animation) {
            Intrinsics.j(animation, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            Intrinsics.j(animation, "animation");
            this.C.invoke();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animation) {
            Intrinsics.j(animation, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            Intrinsics.j(animation, "animation");
        }
    }

    public t(View view, View view2) {
        this.topShadow = view;
        this.bottomShadow = view2;
        if (view != null && view.getVisibility() != 0) {
            s50.h.o(view);
        }
        if (view2 != null && view2.getVisibility() != 0) {
            s50.h.o(view2);
        }
        if (view != null) {
            view.setAlpha(0.0f);
        }
        if (view2 != null) {
            view2.setAlpha(0.0f);
        }
    }

    public static final Unit A(t tVar, ValueAnimator valueAnimator) {
        Intrinsics.j(valueAnimator, "it");
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.h(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        float f = (tVar.prevTopShadowAlpha * (1 - fFloatValue)) + (tVar.nextTopShadowAlpha * fFloatValue);
        tVar.topShadowAlpha = f;
        View view = tVar.topShadow;
        if (view != null) {
            view.setAlpha(f);
        }
        return Unit.a;
    }

    public static final Unit B(t tVar) {
        tVar.topShadowAnimStatus = false;
        return Unit.a;
    }

    public static final Unit E(t tVar, ValueAnimator valueAnimator) {
        Intrinsics.j(valueAnimator, "it");
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.h(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        float f = (tVar.prevTopShadowAlpha * (1 - fFloatValue)) + (tVar.nextTopShadowAlpha * fFloatValue);
        tVar.topShadowAlpha = f;
        View view = tVar.topShadow;
        if (view != null) {
            view.setAlpha(f);
        }
        return Unit.a;
    }

    public static final Unit F(t tVar) {
        tVar.topShadowAnimStatus = false;
        return Unit.a;
    }

    public static final void p(Function1 function1, ValueAnimator valueAnimator) {
        Intrinsics.j(valueAnimator, "it");
        function1.invoke(valueAnimator);
    }

    public static final Unit s(t tVar) {
        tVar.bottomShadowAnimStatus = false;
        return Unit.a;
    }

    public static final Unit t(t tVar, ValueAnimator valueAnimator) {
        Intrinsics.j(valueAnimator, "it");
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.h(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        float f = (tVar.prevBottomShadowAlpha * (1 - fFloatValue)) + (tVar.nextBottomShadowAlpha * fFloatValue);
        tVar.bottomShadowAlpha = f;
        View view = tVar.bottomShadow;
        if (view != null) {
            view.setAlpha(f);
        }
        return Unit.a;
    }

    public static final Unit v(t tVar, ValueAnimator valueAnimator) {
        Intrinsics.j(valueAnimator, "it");
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.h(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        float f = (tVar.prevBottomShadowAlpha * (1 - fFloatValue)) + (tVar.nextBottomShadowAlpha * fFloatValue);
        tVar.bottomShadowAlpha = f;
        View view = tVar.bottomShadow;
        if (view != null) {
            view.setAlpha(f);
        }
        return Unit.a;
    }

    public static final Unit w(t tVar) {
        tVar.bottomShadowAnimStatus = false;
        return Unit.a;
    }

    public final void C() {
        this.prevTopShadowAlpha = this.topShadowAlpha;
        this.nextTopShadowAlpha = 0.0f;
        ValueAnimator valueAnimator = this.topShadowFadeAnim;
        if (valueAnimator != null) {
            valueAnimator.pause();
        }
        ValueAnimator valueAnimatorN = n(new Function1() { // from class: Br.k
            public final Object invoke(Object obj) {
                return t.E(this.C, (ValueAnimator) obj);
            }
        }, new Function0() { // from class: Br.l
            public final Object invoke() {
                return t.F(this.C);
            }
        });
        this.topShadowFadeAnim = valueAnimatorN;
        if (valueAnimatorN != null) {
            valueAnimatorN.start();
        }
    }

    @SuppressLint({"Recycle"})
    public final ValueAnimator n(final Function1<? super ValueAnimator, Unit> onUpdate, Function0<Unit> onAnimationEnd) {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setDuration(250L);
        valueAnimator.setInterpolator(new H3.b());
        valueAnimator.setFloatValues(0.0f, 1.0f);
        valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: Br.s
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                t.p(onUpdate, valueAnimator2);
            }
        });
        valueAnimator.addListener(new a(onAnimationEnd));
        return valueAnimator;
    }

    public void onScrolled(RecyclerView recyclerView, int dx, int dy) {
        Intrinsics.j(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, dx, dy);
        int iComputeVerticalScrollOffset = recyclerView.computeVerticalScrollOffset();
        if (iComputeVerticalScrollOffset > 0 && this.nextTopShadowAlpha != 1.0f) {
            x();
        } else if (iComputeVerticalScrollOffset == 0 && this.nextTopShadowAlpha != 0.0f) {
            C();
        }
        if (iComputeVerticalScrollOffset > 0 && this.nextBottomShadowAlpha != 1.0f) {
            r();
        } else {
            if (iComputeVerticalScrollOffset <= 0 || recyclerView.canScrollVertically(1) || this.nextBottomShadowAlpha == 0.0f) {
                return;
            }
            u();
        }
    }

    public final void q(boolean isVisible) {
        View view = this.bottomShadow;
        if (view != null) {
            view.setAlpha(isVisible ? 1.0f : 0.0f);
            this.nextBottomShadowAlpha = 1.0f;
        }
    }

    public final void r() {
        this.prevBottomShadowAlpha = this.bottomShadowAlpha;
        this.nextBottomShadowAlpha = 1.0f;
        ValueAnimator valueAnimator = this.bottomShadowFadeAnim;
        if (valueAnimator != null) {
            valueAnimator.pause();
        }
        ValueAnimator valueAnimatorN = n(new Function1() { // from class: Br.o
            public final Object invoke(Object obj) {
                return t.t(this.C, (ValueAnimator) obj);
            }
        }, new Function0() { // from class: Br.p
            public final Object invoke() {
                return t.s(this.C);
            }
        });
        this.bottomShadowFadeAnim = valueAnimatorN;
        if (valueAnimatorN != null) {
            valueAnimatorN.start();
        }
    }

    public final void u() {
        this.prevBottomShadowAlpha = this.bottomShadowAlpha;
        this.nextBottomShadowAlpha = 0.0f;
        ValueAnimator valueAnimator = this.bottomShadowFadeAnim;
        if (valueAnimator != null) {
            valueAnimator.pause();
        }
        ValueAnimator valueAnimatorN = n(new Function1() { // from class: Br.q
            public final Object invoke(Object obj) {
                return t.v(this.C, (ValueAnimator) obj);
            }
        }, new Function0() { // from class: Br.r
            public final Object invoke() {
                return t.w(this.C);
            }
        });
        this.bottomShadowFadeAnim = valueAnimatorN;
        if (valueAnimatorN != null) {
            valueAnimatorN.start();
        }
    }

    public final void x() {
        this.prevTopShadowAlpha = this.topShadowAlpha;
        this.nextTopShadowAlpha = 1.0f;
        ValueAnimator valueAnimator = this.topShadowFadeAnim;
        if (valueAnimator != null) {
            valueAnimator.pause();
        }
        ValueAnimator valueAnimatorN = n(new Function1() { // from class: Br.m
            public final Object invoke(Object obj) {
                return t.A(this.C, (ValueAnimator) obj);
            }
        }, new Function0() { // from class: Br.n
            public final Object invoke() {
                return t.B(this.C);
            }
        });
        this.topShadowFadeAnim = valueAnimatorN;
        if (valueAnimatorN != null) {
            valueAnimatorN.start();
        }
    }
}
