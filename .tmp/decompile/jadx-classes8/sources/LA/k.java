package LA;

import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.view.animation.OvershootInterpolator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FloatingMetricsAnimator.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0013\b\u0007\u0018\u00002\u00020\u0001B)\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bB9\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\u0007\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u000fR\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0004\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0012R\u0016\u0010\u0005\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0012R\u0016\u0010\u0006\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0012R\u0016\u0010\n\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0015R\u0016\u0010\u000b\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0015R\u0011\u0010\u001a\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u001c\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0019R\u0011\u0010\u001f\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"LLA/k;", "Landroid/animation/ValueAnimator;", "", "srcX", "srcY", "destX", "destY", "<init>", "(IIII)V", "", "srcAlpha", "destAlpha", "(IIIIFF)V", "", "b", "()V", "f", "C", "I", "D", "E", "F", "G", "H", "d", "()I", "targetX", "e", "targetY", "c", "()F", "targetAlpha", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SuppressLint({"Recycle"})
public final class k extends ValueAnimator {

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public int srcX;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public int srcY;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public int destX;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public int destY;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    public float srcAlpha;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    public float destAlpha;

    public k(int i, int i2, int i3, int i4) {
        this.srcAlpha = 1.0f;
        this.destAlpha = 1.0f;
        f();
        this.srcX = i;
        this.srcY = i2;
        this.destX = i3;
        this.destY = i4;
    }

    public final void b() {
        if (isStarted() || isRunning()) {
            cancel();
        }
        removeAllUpdateListeners();
        removeAllListeners();
    }

    public final float c() {
        float f = this.srcAlpha;
        float f2 = this.destAlpha - f;
        Object animatedValue = getAnimatedValue();
        Intrinsics.h(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        return Math.max(Math.min(f + (f2 * ((Float) animatedValue).floatValue()), 1.0f), 0.0f);
    }

    public final int d() {
        int i = this.srcX;
        float f = i;
        float f2 = this.destX - i;
        Object animatedValue = getAnimatedValue();
        Intrinsics.h(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        return (int) (f + (f2 * ((Float) animatedValue).floatValue()));
    }

    public final int e() {
        int i = this.srcY;
        float f = i;
        float f2 = this.destY - i;
        Object animatedValue = getAnimatedValue();
        Intrinsics.h(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        return (int) (f + (f2 * ((Float) animatedValue).floatValue()));
    }

    public final void f() {
        setDuration(400L);
        setFloatValues(0.0f, 1.0f);
        setInterpolator(new OvershootInterpolator(1.5f));
    }

    public k(int i, int i2, int i3, int i4, float f, float f2) {
        this.srcAlpha = 1.0f;
        this.destAlpha = 1.0f;
        f();
        this.srcX = i;
        this.srcY = i2;
        this.destX = i3;
        this.destY = i4;
        this.srcAlpha = f;
        this.destAlpha = f2;
    }
}
