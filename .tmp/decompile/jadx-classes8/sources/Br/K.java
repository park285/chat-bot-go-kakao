package Br;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: TopShadowScrollListener.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\u000b¢\u0006\u0004\b\u0010\u0010\u000fJ\u000f\u0010\u0012\u001a\u00020\u0011H\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0016\u0010\u001b\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001d\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001aR\u0016\u0010\u001e\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001aR\u0016\u0010\"\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0018\u0010%\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006&"}, d2 = {"LBr/K;", "Landroidx/recyclerview/widget/RecyclerView$u;", "Landroid/view/View;", "topShadow", "<init>", "(Landroid/view/View;)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "", "dx", "dy", "", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", "h", "()V", "i", "Landroid/animation/ValueAnimator;", "f", "()Landroid/animation/ValueAnimator;", "C", "Landroid/view/View;", "getTopShadow", "()Landroid/view/View;", "", "D", "F", "topShadowAlpha", "E", "prevTopShadowAlpha", "nextTopShadowAlpha", "", "G", "Z", "topShadowAnimStatus", "H", "Landroid/animation/ValueAnimator;", "topShadowFadeAnim", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class K extends RecyclerView.u {

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public final View topShadow;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public float topShadowAlpha;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public float prevTopShadowAlpha;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public float nextTopShadowAlpha;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    public boolean topShadowAnimStatus;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    public ValueAnimator topShadowFadeAnim;

    /* JADX INFO: compiled from: TopShadowScrollListener.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0006¨\u0006\n"}, d2 = {"Br/K$a", "Landroid/animation/Animator$AnimatorListener;", "Landroid/animation/Animator;", "animation", "", "onAnimationRepeat", "(Landroid/animation/Animator;)V", "onAnimationEnd", "onAnimationCancel", "onAnimationStart", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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
            K.this.topShadowAnimStatus = false;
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

    public K(View view) {
        Intrinsics.j(view, "topShadow");
        this.topShadow = view;
        if (view.getVisibility() != 0) {
            s50.h.o(view);
        }
        view.setAlpha(0.0f);
    }

    public static final void g(K k, ValueAnimator valueAnimator) {
        Intrinsics.j(valueAnimator, "it");
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.h(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        float f = (k.prevTopShadowAlpha * (1 - fFloatValue)) + (k.nextTopShadowAlpha * fFloatValue);
        k.topShadowAlpha = f;
        k.topShadow.setAlpha(f);
    }

    @SuppressLint({"Recycle"})
    public final ValueAnimator f() {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setDuration(this.topShadow.getContext().getResources().getInteger(Kp.i.a));
        valueAnimator.setInterpolator(new H3.b());
        valueAnimator.setFloatValues(0.0f, 1.0f);
        valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: Br.J
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                K.g(this.C, valueAnimator2);
            }
        });
        valueAnimator.addListener(new a());
        return valueAnimator;
    }

    public final void h() {
        this.prevTopShadowAlpha = this.topShadowAlpha;
        this.nextTopShadowAlpha = 1.0f;
        ValueAnimator valueAnimator = this.topShadowFadeAnim;
        if (valueAnimator != null) {
            valueAnimator.pause();
        }
        ValueAnimator valueAnimatorF = f();
        this.topShadowFadeAnim = valueAnimatorF;
        if (valueAnimatorF != null) {
            valueAnimatorF.start();
        }
    }

    public final void i() {
        this.prevTopShadowAlpha = this.topShadowAlpha;
        this.nextTopShadowAlpha = 0.0f;
        ValueAnimator valueAnimator = this.topShadowFadeAnim;
        if (valueAnimator != null) {
            valueAnimator.pause();
        }
        ValueAnimator valueAnimatorF = f();
        this.topShadowFadeAnim = valueAnimatorF;
        if (valueAnimatorF != null) {
            valueAnimatorF.start();
        }
    }

    public void onScrolled(RecyclerView recyclerView, int dx, int dy) {
        Intrinsics.j(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, dx, dy);
        int iComputeVerticalScrollOffset = recyclerView.computeVerticalScrollOffset();
        if (iComputeVerticalScrollOffset > 0 && this.nextTopShadowAlpha != 1.0f) {
            h();
        } else {
            if (iComputeVerticalScrollOffset != 0 || this.nextTopShadowAlpha == 0.0f) {
                return;
            }
            i();
        }
    }
}
