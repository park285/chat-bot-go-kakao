package Br;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.view.View;
import android.widget.ScrollView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SupportShadowScrollChangeListener.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0007\n\u0002\b\u0016\b\u0017\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J9\u0010\u000e\u001a\u00020\r2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J1\u0010\u0019\u001a\u00020\u00152\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\r0\u00142\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\r0\u0017H\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u0007\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0007\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001d\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001e\u0010\u001cR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b#\u0010 \u001a\u0004\b$\u0010\"R\u0016\u0010(\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010*\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010'R\u0016\u0010,\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010'R\u0016\u0010.\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010'R\u0016\u00100\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010'R\u0016\u00102\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010'R\u0016\u00105\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0016\u00106\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u00104R\u0018\u00109\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0018\u0010:\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u00108¨\u0006;"}, d2 = {"LBr/D;", "Landroid/view/View$OnScrollChangeListener;", "Landroid/view/View;", "topShadow", "bottomShadow", "<init>", "(Landroid/view/View;Landroid/view/View;)V", "v", "", "scrollX", "scrollY", "oldScrollX", "oldScrollY", "", "onScrollChange", "(Landroid/view/View;IIII)V", "", "isVisible", "l", "(Z)V", "Lkotlin/Function1;", "Landroid/animation/ValueAnimator;", "onUpdate", "Lkotlin/Function0;", "onAnimationEnd", "j", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)Landroid/animation/ValueAnimator;", "s", "()V", "m", "p", "a", "Landroid/view/View;", "getTopShadow", "()Landroid/view/View;", "b", "getBottomShadow", "", "c", "F", "topShadowAlpha", "d", "bottomShadowAlpha", "e", "prevTopShadowAlpha", "f", "nextTopShadowAlpha", "g", "prevBottomShadowAlpha", "h", "nextBottomShadowAlpha", "i", "Z", "topShadowAnimStatus", "bottomShadowAnimStatus", "k", "Landroid/animation/ValueAnimator;", "topShadowFadeAnim", "bottomShadowFadeAnim", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public class D implements View.OnScrollChangeListener {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final View topShadow;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final View bottomShadow;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public float topShadowAlpha;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public float bottomShadowAlpha;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public float prevTopShadowAlpha;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public float nextTopShadowAlpha;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public float prevBottomShadowAlpha;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public float nextBottomShadowAlpha;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public boolean topShadowAnimStatus;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public boolean bottomShadowAnimStatus;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public ValueAnimator topShadowFadeAnim;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public ValueAnimator bottomShadowFadeAnim;

    /* JADX INFO: compiled from: SupportShadowScrollChangeListener.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0006¨\u0006\n"}, d2 = {"Br/D$a", "Landroid/animation/Animator$AnimatorListener;", "Landroid/animation/Animator;", "animation", "", "onAnimationRepeat", "(Landroid/animation/Animator;)V", "onAnimationEnd", "onAnimationCancel", "onAnimationStart", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

    public D(View view, View view2) {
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

    public static final void k(Function1 function1, ValueAnimator valueAnimator) {
        Intrinsics.j(valueAnimator, "it");
        function1.invoke(valueAnimator);
    }

    public static final Unit n(D d) {
        d.bottomShadowAnimStatus = false;
        return Unit.a;
    }

    public static final Unit o(D d, ValueAnimator valueAnimator) {
        Intrinsics.j(valueAnimator, "it");
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.h(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        float f = (d.prevBottomShadowAlpha * (1 - fFloatValue)) + (d.nextBottomShadowAlpha * fFloatValue);
        d.bottomShadowAlpha = f;
        View view = d.bottomShadow;
        if (view != null) {
            view.setAlpha(f);
        }
        return Unit.a;
    }

    public static final Unit q(D d, ValueAnimator valueAnimator) {
        Intrinsics.j(valueAnimator, "it");
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.h(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        float f = (d.prevBottomShadowAlpha * (1 - fFloatValue)) + (d.nextBottomShadowAlpha * fFloatValue);
        d.bottomShadowAlpha = f;
        View view = d.bottomShadow;
        if (view != null) {
            view.setAlpha(f);
        }
        return Unit.a;
    }

    public static final Unit r(D d) {
        d.bottomShadowAnimStatus = false;
        return Unit.a;
    }

    public static final Unit t(D d, ValueAnimator valueAnimator) {
        Intrinsics.j(valueAnimator, "it");
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.h(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        float f = (d.prevTopShadowAlpha * (1 - fFloatValue)) + (d.nextTopShadowAlpha * fFloatValue);
        d.topShadowAlpha = f;
        View view = d.topShadow;
        if (view != null) {
            view.setAlpha(f);
        }
        return Unit.a;
    }

    public static final Unit u(D d) {
        d.topShadowAnimStatus = false;
        return Unit.a;
    }

    public static final Unit w(D d, ValueAnimator valueAnimator) {
        Intrinsics.j(valueAnimator, "it");
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.h(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        float f = (d.prevTopShadowAlpha * (1 - fFloatValue)) + (d.nextTopShadowAlpha * fFloatValue);
        d.topShadowAlpha = f;
        View view = d.topShadow;
        if (view != null) {
            view.setAlpha(f);
        }
        return Unit.a;
    }

    public static final Unit x(D d) {
        d.topShadowAnimStatus = false;
        return Unit.a;
    }

    @SuppressLint({"Recycle"})
    public final ValueAnimator j(final Function1<? super ValueAnimator, Unit> onUpdate, Function0<Unit> onAnimationEnd) {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setDuration(250L);
        valueAnimator.setInterpolator(new H3.b());
        valueAnimator.setFloatValues(0.0f, 1.0f);
        valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: Br.C
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                D.k(onUpdate, valueAnimator2);
            }
        });
        valueAnimator.addListener(new a(onAnimationEnd));
        return valueAnimator;
    }

    public final void l(boolean isVisible) {
        View view = this.bottomShadow;
        if (view != null) {
            view.setAlpha(isVisible ? 1.0f : 0.0f);
            this.nextBottomShadowAlpha = 1.0f;
        }
    }

    public final void m() {
        this.prevBottomShadowAlpha = this.bottomShadowAlpha;
        this.nextBottomShadowAlpha = 1.0f;
        ValueAnimator valueAnimator = this.bottomShadowFadeAnim;
        if (valueAnimator != null) {
            valueAnimator.pause();
        }
        ValueAnimator valueAnimatorJ = j(new Function1() { // from class: Br.A
            public final Object invoke(Object obj) {
                return D.o(this.C, (ValueAnimator) obj);
            }
        }, new Function0() { // from class: Br.B
            public final Object invoke() {
                return D.n(this.C);
            }
        });
        this.bottomShadowFadeAnim = valueAnimatorJ;
        if (valueAnimatorJ != null) {
            valueAnimatorJ.start();
        }
    }

    @Override // android.view.View.OnScrollChangeListener
    public void onScrollChange(View v, int scrollX, int scrollY, int oldScrollX, int oldScrollY) {
        if (v instanceof ScrollView) {
            if (scrollY > 0 && this.nextTopShadowAlpha != 1.0f) {
                s();
            } else if (scrollY == 0 && this.nextTopShadowAlpha != 0.0f) {
                v();
            }
            if (scrollY > 0) {
                ScrollView scrollView = (ScrollView) v;
                if (scrollView.getHeight() + scrollY < scrollView.getChildAt(0).getBottom() && this.nextBottomShadowAlpha != 1.0f) {
                    m();
                    return;
                }
            }
            if (scrollY > 0) {
                ScrollView scrollView2 = (ScrollView) v;
                if (scrollView2.getHeight() + scrollY < scrollView2.getChildAt(0).getBottom() || this.nextBottomShadowAlpha == 0.0f) {
                    return;
                }
                p();
            }
        }
    }

    public final void p() {
        this.prevBottomShadowAlpha = this.bottomShadowAlpha;
        this.nextBottomShadowAlpha = 0.0f;
        ValueAnimator valueAnimator = this.bottomShadowFadeAnim;
        if (valueAnimator != null) {
            valueAnimator.pause();
        }
        ValueAnimator valueAnimatorJ = j(new Function1() { // from class: Br.w
            public final Object invoke(Object obj) {
                return D.q(this.C, (ValueAnimator) obj);
            }
        }, new Function0() { // from class: Br.x
            public final Object invoke() {
                return D.r(this.C);
            }
        });
        this.bottomShadowFadeAnim = valueAnimatorJ;
        if (valueAnimatorJ != null) {
            valueAnimatorJ.start();
        }
    }

    public final void s() {
        this.prevTopShadowAlpha = this.topShadowAlpha;
        this.nextTopShadowAlpha = 1.0f;
        ValueAnimator valueAnimator = this.topShadowFadeAnim;
        if (valueAnimator != null) {
            valueAnimator.pause();
        }
        ValueAnimator valueAnimatorJ = j(new Function1() { // from class: Br.u
            public final Object invoke(Object obj) {
                return D.t(this.C, (ValueAnimator) obj);
            }
        }, new Function0() { // from class: Br.v
            public final Object invoke() {
                return D.u(this.C);
            }
        });
        this.topShadowFadeAnim = valueAnimatorJ;
        if (valueAnimatorJ != null) {
            valueAnimatorJ.start();
        }
    }

    public final void v() {
        this.prevTopShadowAlpha = this.topShadowAlpha;
        this.nextTopShadowAlpha = 0.0f;
        ValueAnimator valueAnimator = this.topShadowFadeAnim;
        if (valueAnimator != null) {
            valueAnimator.pause();
        }
        ValueAnimator valueAnimatorJ = j(new Function1() { // from class: Br.y
            public final Object invoke(Object obj) {
                return D.w(this.C, (ValueAnimator) obj);
            }
        }, new Function0() { // from class: Br.z
            public final Object invoke() {
                return D.x(this.C);
            }
        });
        this.topShadowFadeAnim = valueAnimatorJ;
        if (valueAnimatorJ != null) {
            valueAnimatorJ.start();
        }
    }

    public /* synthetic */ D(View view, View view2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : view, (i & 2) != 0 ? null : view2);
    }
}
