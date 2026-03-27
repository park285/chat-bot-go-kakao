package LA;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FloatingMetricsAnimator.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00009\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0014\b\u0007\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u001c\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001b\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001e\u001a\u00020\u001c8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001d¨\u0006\u001f"}, d2 = {"LLA/j;", "", "LLA/q;", "owner", "Lkotlin/Function0;", "", "animationEndListener", "<init>", "(LLA/q;Lkotlin/jvm/functions/Function0;)V", "LLA/k;", "animator", "f", "(LLA/k;)V", "a", "LLA/q;", "b", "Lkotlin/jvm/functions/Function0;", "c", "LLA/k;", "floatingMetricsAnimator", "LA/j$a", "d", "LLA/j$a;", "animatorListenerAdapter", "Landroid/animation/ValueAnimator$AnimatorUpdateListener;", "e", "Landroid/animation/ValueAnimator$AnimatorUpdateListener;", "animatorUpdateListener", "LLA/h;", "()LLA/h;", "metrics", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class j {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final q owner;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Function0<Unit> animationEndListener;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public k floatingMetricsAnimator;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final a animatorListenerAdapter;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final ValueAnimator.AnimatorUpdateListener animatorUpdateListener;

    /* JADX INFO: compiled from: FloatingMetricsAnimator.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"LA/j$a", "Landroid/animation/AnimatorListenerAdapter;", "Landroid/animation/Animator;", "animation", "", "onAnimationEnd", "(Landroid/animation/Animator;)V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a extends AnimatorListenerAdapter {
        public a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            Intrinsics.j(animation, "animation");
            j.this.owner.g();
            Function0 function0 = j.this.animationEndListener;
            if (function0 != null) {
                function0.invoke();
            }
        }
    }

    public j(q qVar, Function0<Unit> function0) {
        Intrinsics.j(qVar, "owner");
        this.owner = qVar;
        this.animationEndListener = function0;
        this.animatorListenerAdapter = new a();
        this.animatorUpdateListener = new ValueAnimator.AnimatorUpdateListener() { // from class: LA.i
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                j.d(this.C, valueAnimator);
            }
        };
    }

    public static final void d(j jVar, ValueAnimator valueAnimator) {
        Intrinsics.j(valueAnimator, "it");
        FloatingCoordinate coordinate = jVar.e().getCoordinate();
        k kVar = jVar.floatingMetricsAnimator;
        if (kVar != null) {
            coordinate.getActual().x = kVar.d();
            coordinate.getActual().y = kVar.e();
            coordinate.getActual().alpha = kVar.c();
            coordinate.getLatest().set(kVar.d(), kVar.e());
        }
        jVar.owner.g();
    }

    public final FloatingMetrics e() {
        return this.owner.h();
    }

    public final void f(k animator) {
        Intrinsics.j(animator, "animator");
        animator.addUpdateListener(this.animatorUpdateListener);
        animator.addListener(this.animatorListenerAdapter);
        this.floatingMetricsAnimator = animator;
    }

    public /* synthetic */ j(q qVar, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(qVar, (i & 2) != 0 ? null : function0);
    }
}
