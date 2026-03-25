package Br;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.view.View;
import androidx.core.widget.NestedScrollView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: renamed from: Br.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SupportShadowNestedScrollChangeListener.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0007\n\u0002\b\u0017\b\u0017\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J7\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J1\u0010\u001a\u001a\u00020\u00162\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u000e0\u00152\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0018H\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001e\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001f\u0010\u001dJ\u000f\u0010 \u001a\u00020\u000eH\u0002¢\u0006\u0004\b \u0010\u001dR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010!\u001a\u0004\b\"\u0010#R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b$\u0010!\u001a\u0004\b%\u0010#R\u0016\u0010)\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010+\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010(R\u0016\u0010-\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010(R\u0016\u0010/\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010(R\u0016\u00101\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010(R\u0016\u00103\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u0010(R\u0016\u00106\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u00108\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00105R\u0018\u0010:\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u00109R\u0018\u0010<\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u00109¨\u0006="}, d2 = {"LBr/j;", "Landroidx/core/widget/NestedScrollView$e;", "Landroid/view/View;", "topShadow", "bottomShadow", "<init>", "(Landroid/view/View;Landroid/view/View;)V", "Landroidx/core/widget/NestedScrollView;", "v", "", "scrollX", "scrollY", "oldScrollX", "oldScrollY", "", "a", "(Landroidx/core/widget/NestedScrollView;IIII)V", "", "isVisible", "m", "(Z)V", "Lkotlin/Function1;", "Landroid/animation/ValueAnimator;", "onUpdate", "Lkotlin/Function0;", "onAnimationEnd", "k", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)Landroid/animation/ValueAnimator;", "t", "()V", "w", "n", "q", "Landroid/view/View;", "getTopShadow", "()Landroid/view/View;", "b", "getBottomShadow", "", "c", "F", "topShadowAlpha", "d", "bottomShadowAlpha", "e", "prevTopShadowAlpha", "f", "nextTopShadowAlpha", "g", "prevBottomShadowAlpha", "h", "nextBottomShadowAlpha", "i", "Z", "topShadowAnimStatus", "j", "bottomShadowAnimStatus", "Landroid/animation/ValueAnimator;", "topShadowFadeAnim", "l", "bottomShadowFadeAnim", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public class C0544j implements NestedScrollView.e {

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

    /* JADX INFO: renamed from: Br.j$a */
    /* JADX INFO: compiled from: SupportShadowNestedScrollChangeListener.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0006¨\u0006\n"}, d2 = {"Br/j$a", "Landroid/animation/Animator$AnimatorListener;", "Landroid/animation/Animator;", "animation", "", "onAnimationRepeat", "(Landroid/animation/Animator;)V", "onAnimationEnd", "onAnimationCancel", "onAnimationStart", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

    public C0544j(View view, View view2) {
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

    public static final void l(Function1 function1, ValueAnimator valueAnimator) {
        Intrinsics.j(valueAnimator, "it");
        function1.invoke(valueAnimator);
    }

    public static final Unit o(C0544j c0544j) {
        c0544j.bottomShadowAnimStatus = false;
        return Unit.a;
    }

    public static final Unit p(C0544j c0544j, ValueAnimator valueAnimator) {
        Intrinsics.j(valueAnimator, "it");
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.h(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        float f = (c0544j.prevBottomShadowAlpha * (1 - fFloatValue)) + (c0544j.nextBottomShadowAlpha * fFloatValue);
        c0544j.bottomShadowAlpha = f;
        View view = c0544j.bottomShadow;
        if (view != null) {
            view.setAlpha(f);
        }
        return Unit.a;
    }

    public static final Unit r(C0544j c0544j, ValueAnimator valueAnimator) {
        Intrinsics.j(valueAnimator, "it");
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.h(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        float f = (c0544j.prevBottomShadowAlpha * (1 - fFloatValue)) + (c0544j.nextBottomShadowAlpha * fFloatValue);
        c0544j.bottomShadowAlpha = f;
        View view = c0544j.bottomShadow;
        if (view != null) {
            view.setAlpha(f);
        }
        return Unit.a;
    }

    public static final Unit s(C0544j c0544j) {
        c0544j.bottomShadowAnimStatus = false;
        return Unit.a;
    }

    public static final Unit u(C0544j c0544j, ValueAnimator valueAnimator) {
        Intrinsics.j(valueAnimator, "it");
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.h(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        float f = (c0544j.prevTopShadowAlpha * (1 - fFloatValue)) + (c0544j.nextTopShadowAlpha * fFloatValue);
        c0544j.topShadowAlpha = f;
        View view = c0544j.topShadow;
        if (view != null) {
            view.setAlpha(f);
        }
        return Unit.a;
    }

    public static final Unit v(C0544j c0544j) {
        c0544j.topShadowAnimStatus = false;
        return Unit.a;
    }

    public static final Unit x(C0544j c0544j, ValueAnimator valueAnimator) {
        Intrinsics.j(valueAnimator, "it");
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.h(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        float f = (c0544j.prevTopShadowAlpha * (1 - fFloatValue)) + (c0544j.nextTopShadowAlpha * fFloatValue);
        c0544j.topShadowAlpha = f;
        View view = c0544j.topShadow;
        if (view != null) {
            view.setAlpha(f);
        }
        return Unit.a;
    }

    public static final Unit y(C0544j c0544j) {
        c0544j.topShadowAnimStatus = false;
        return Unit.a;
    }

    public void a(NestedScrollView v, int scrollX, int scrollY, int oldScrollX, int oldScrollY) {
        Intrinsics.j(v, "v");
        if (scrollY > 0 && this.nextTopShadowAlpha != 1.0f) {
            t();
        } else if (scrollY == 0 && this.nextTopShadowAlpha != 0.0f) {
            w();
        }
        if (scrollY > 0 && this.nextBottomShadowAlpha != 1.0f) {
            n();
        } else {
            if (scrollY <= 0 || v.getHeight() + scrollY < v.getChildAt(0).getBottom() || this.nextBottomShadowAlpha == 0.0f) {
                return;
            }
            q();
        }
    }

    @SuppressLint({"Recycle"})
    public final ValueAnimator k(final Function1<? super ValueAnimator, Unit> onUpdate, Function0<Unit> onAnimationEnd) {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setDuration(250L);
        valueAnimator.setInterpolator(new H3.b());
        valueAnimator.setFloatValues(0.0f, 1.0f);
        valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: Br.i
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                C0544j.l(onUpdate, valueAnimator2);
            }
        });
        valueAnimator.addListener(new a(onAnimationEnd));
        return valueAnimator;
    }

    public final void m(boolean isVisible) {
        View view = this.bottomShadow;
        if (view != null) {
            view.setAlpha(isVisible ? 1.0f : 0.0f);
            this.nextBottomShadowAlpha = 1.0f;
        }
    }

    public final void n() {
        this.prevBottomShadowAlpha = this.bottomShadowAlpha;
        this.nextBottomShadowAlpha = 1.0f;
        ValueAnimator valueAnimator = this.bottomShadowFadeAnim;
        if (valueAnimator != null) {
            valueAnimator.pause();
        }
        ValueAnimator valueAnimatorK = k(new Function1() { // from class: Br.g
            public final Object invoke(Object obj) {
                return C0544j.p(this.C, (ValueAnimator) obj);
            }
        }, new Function0() { // from class: Br.h
            public final Object invoke() {
                return C0544j.o(this.C);
            }
        });
        this.bottomShadowFadeAnim = valueAnimatorK;
        if (valueAnimatorK != null) {
            valueAnimatorK.start();
        }
    }

    public final void q() {
        this.prevBottomShadowAlpha = this.bottomShadowAlpha;
        this.nextBottomShadowAlpha = 0.0f;
        ValueAnimator valueAnimator = this.bottomShadowFadeAnim;
        if (valueAnimator != null) {
            valueAnimator.pause();
        }
        ValueAnimator valueAnimatorK = k(new Function1() { // from class: Br.c
            public final Object invoke(Object obj) {
                return C0544j.r(this.C, (ValueAnimator) obj);
            }
        }, new Function0() { // from class: Br.d
            public final Object invoke() {
                return C0544j.s(this.C);
            }
        });
        this.bottomShadowFadeAnim = valueAnimatorK;
        if (valueAnimatorK != null) {
            valueAnimatorK.start();
        }
    }

    public final void t() {
        this.prevTopShadowAlpha = this.topShadowAlpha;
        this.nextTopShadowAlpha = 1.0f;
        ValueAnimator valueAnimator = this.topShadowFadeAnim;
        if (valueAnimator != null) {
            valueAnimator.pause();
        }
        ValueAnimator valueAnimatorK = k(new Function1() { // from class: Br.a
            public final Object invoke(Object obj) {
                return C0544j.u(this.C, (ValueAnimator) obj);
            }
        }, new Function0() { // from class: Br.b
            public final Object invoke() {
                return C0544j.v(this.C);
            }
        });
        this.topShadowFadeAnim = valueAnimatorK;
        if (valueAnimatorK != null) {
            valueAnimatorK.start();
        }
    }

    public final void w() {
        this.prevTopShadowAlpha = this.topShadowAlpha;
        this.nextTopShadowAlpha = 0.0f;
        ValueAnimator valueAnimator = this.topShadowFadeAnim;
        if (valueAnimator != null) {
            valueAnimator.pause();
        }
        ValueAnimator valueAnimatorK = k(new Function1() { // from class: Br.e
            public final Object invoke(Object obj) {
                return C0544j.x(this.C, (ValueAnimator) obj);
            }
        }, new Function0() { // from class: Br.f
            public final Object invoke() {
                return C0544j.y(this.C);
            }
        });
        this.topShadowFadeAnim = valueAnimatorK;
        if (valueAnimatorK != null) {
            valueAnimatorK.start();
        }
    }
}
