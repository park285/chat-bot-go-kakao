package Br;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: TopShadowScrollChangeListener.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0017\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J9\u0010\r\u001a\u00020\f2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0014\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001c\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001d\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u001bR\u0016\u0010\u001f\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001bR\u0016\u0010\"\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010!R\u0018\u0010$\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010#¨\u0006%"}, d2 = {"LBr/H;", "Landroid/view/View$OnScrollChangeListener;", "Landroid/view/View;", "topShadow", "<init>", "(Landroid/view/View;)V", "v", "", "scrollX", "scrollY", "oldScrollX", "oldScrollY", "", "onScrollChange", "(Landroid/view/View;IIII)V", "Landroid/animation/ValueAnimator;", "c", "()Landroid/animation/ValueAnimator;", "e", "()V", "f", "a", "Landroid/view/View;", "getTopShadow", "()Landroid/view/View;", "", "b", "F", "topShadowAlpha", "prevTopShadowAlpha", "d", "nextTopShadowAlpha", "", "Z", "topShadowAnimStatus", "Landroid/animation/ValueAnimator;", "topShadowFadeAnim", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public class H implements View.OnScrollChangeListener {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final View topShadow;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public float topShadowAlpha;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public float prevTopShadowAlpha;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public float nextTopShadowAlpha;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public boolean topShadowAnimStatus;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public ValueAnimator topShadowFadeAnim;

    /* JADX INFO: compiled from: TopShadowScrollChangeListener.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0006¨\u0006\n"}, d2 = {"Br/H$a", "Landroid/animation/Animator$AnimatorListener;", "Landroid/animation/Animator;", "animation", "", "onAnimationRepeat", "(Landroid/animation/Animator;)V", "onAnimationEnd", "onAnimationCancel", "onAnimationStart", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a implements Animator.AnimatorListener {
        public a() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animation) {
            Intrinsics.j(animation, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            Intrinsics.j(animation, "animation");
            H.this.topShadowAnimStatus = false;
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

    public H(View view) {
        Intrinsics.j(view, "topShadow");
        this.topShadow = view;
        if (view.getVisibility() != 0) {
            s50.h.o(view);
        }
        view.setAlpha(0.0f);
    }

    public static final void d(H h, ValueAnimator valueAnimator) {
        Intrinsics.j(valueAnimator, "it");
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.h(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        float f = (h.prevTopShadowAlpha * (1 - fFloatValue)) + (h.nextTopShadowAlpha * fFloatValue);
        h.topShadowAlpha = f;
        h.topShadow.setAlpha(f);
    }

    @SuppressLint({"Recycle"})
    public final ValueAnimator c() {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setDuration(this.topShadow.getContext().getResources().getInteger(Kp.i.a));
        valueAnimator.setInterpolator(new H3.b());
        valueAnimator.setFloatValues(0.0f, 1.0f);
        valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: Br.G
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                H.d(this.C, valueAnimator2);
            }
        });
        valueAnimator.addListener(new a());
        return valueAnimator;
    }

    public final void e() {
        this.prevTopShadowAlpha = this.topShadowAlpha;
        this.nextTopShadowAlpha = 1.0f;
        ValueAnimator valueAnimator = this.topShadowFadeAnim;
        if (valueAnimator != null) {
            valueAnimator.pause();
        }
        ValueAnimator valueAnimatorC = c();
        this.topShadowFadeAnim = valueAnimatorC;
        if (valueAnimatorC != null) {
            valueAnimatorC.start();
        }
    }

    public final void f() {
        this.prevTopShadowAlpha = this.topShadowAlpha;
        this.nextTopShadowAlpha = 0.0f;
        ValueAnimator valueAnimator = this.topShadowFadeAnim;
        if (valueAnimator != null) {
            valueAnimator.pause();
        }
        ValueAnimator valueAnimatorC = c();
        this.topShadowFadeAnim = valueAnimatorC;
        if (valueAnimatorC != null) {
            valueAnimatorC.start();
        }
    }

    @Override // android.view.View.OnScrollChangeListener
    public void onScrollChange(View v, int scrollX, int scrollY, int oldScrollX, int oldScrollY) {
        if (scrollY > 0 && this.nextTopShadowAlpha != 1.0f) {
            e();
        } else {
            if (scrollY != 0 || this.nextTopShadowAlpha == 0.0f) {
                return;
            }
            f();
        }
    }
}
