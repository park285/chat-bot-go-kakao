package xr;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.util.Property;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: renamed from: xr.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: VisibilityAnimationManager.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0003\u0013\u000e\u000fB)\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\rJ\u000f\u0010\u0010\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0010\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0015R\u0014\u0010\u0006\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0015R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0016R\u0014\u0010\u0019\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0018R\u0014\u0010\u001a\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0018¨\u0006\u001c"}, d2 = {"Lxr/d;", "", "Landroid/view/View;", "view", "", "pivotXRelative", "pivotYRelative", "", "hideDelay", "<init>", "(Landroid/view/View;FFI)V", "", "e", "()V", "c", "d", "f", "a", "Landroid/view/View;", "b", "()Landroid/view/View;", "F", "I", "Landroid/animation/ObjectAnimator;", "Landroid/animation/ObjectAnimator;", "hideAnimator", "showAnimator", "g", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C3316d {
    public static final int h = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final View view;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final float pivotXRelative;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final float pivotYRelative;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final int hideDelay;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final ObjectAnimator hideAnimator;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final ObjectAnimator showAnimator;

    /* JADX INFO: renamed from: xr.d$a */
    /* JADX INFO: compiled from: VisibilityAnimationManager.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006R\"\u0010\u000f\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"xr/d$a", "Landroid/animation/AnimatorListenerAdapter;", "Landroid/animation/Animator;", "animation", "", "onAnimationEnd", "(Landroid/animation/Animator;)V", "onAnimationCancel", "", "C", "Z", "getWasCanceled", "()Z", "setWasCanceled", "(Z)V", "wasCanceled", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: C, reason: from kotlin metadata */
        public boolean wasCanceled;

        public a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animation) {
            Intrinsics.j(animation, "animation");
            super.onAnimationCancel(animation);
            this.wasCanceled = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            Intrinsics.j(animation, "animation");
            super.onAnimationEnd(animation);
            if (this.wasCanceled) {
                C3316d.this.d();
            } else {
                C3316d.this.getView().setVisibility(4);
            }
            this.wasCanceled = false;
        }
    }

    /* JADX INFO: renamed from: xr.d$b */
    /* JADX INFO: compiled from: VisibilityAnimationManager.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u0007\n\u0002\b\n\b'\u0018\u0000*\n\b\u0000\u0010\u0002*\u0004\u0018\u00010\u00012\u00020\u0003B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00028\u0000H&¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0005\u001a\u00020\u00048\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\f\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\"\u0010\t\u001a\u00020\b8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\"\u0010\u001c\u001a\u00020\u00168\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\"\u0010\u001f\u001a\u00020\u00168\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u0018\u001a\u0004\b\u001d\u0010\u0019\"\u0004\b\u001e\u0010\u001b¨\u0006 "}, d2 = {"Lxr/d$b;", "Lxr/d;", "T", "", "Landroid/view/View;", "view", "<init>", "(Landroid/view/View;)V", "", "hideDelay", "f", "(I)Lxr/d$b;", "a", "()Lxr/d;", "Landroid/view/View;", "e", "()Landroid/view/View;", "b", "I", "()I", "setHideDelay", "(I)V", "", "c", "F", "()F", "setPivotX", "(F)V", "pivotX", "d", "setPivotY", "pivotY", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static abstract class b<T extends C3316d> {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final View view;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public int hideDelay;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public float pivotX;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public float pivotY;

        public b(View view) {
            Intrinsics.j(view, "view");
            this.view = view;
            this.hideDelay = 1000;
            this.pivotX = 0.5f;
            this.pivotY = 0.5f;
        }

        public abstract T a();

        /* JADX INFO: renamed from: b, reason: from getter */
        public final int getHideDelay() {
            return this.hideDelay;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final float getPivotX() {
            return this.pivotX;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final float getPivotY() {
            return this.pivotY;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final View getView() {
            return this.view;
        }

        public final b<T> f(int hideDelay) {
            this.hideDelay = hideDelay;
            return this;
        }
    }

    /* JADX INFO: renamed from: xr.d$c */
    /* JADX INFO: compiled from: VisibilityAnimationManager.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lxr/d$c;", "Lxr/d$b;", "Lxr/d;", "Landroid/view/View;", "view", "<init>", "(Landroid/view/View;)V", "a", "()Lxr/d;", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c extends b<C3316d> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(View view) {
            super(view);
            Intrinsics.j(view, "view");
        }

        @Override // xr.C3316d.b
        public C3316d a() {
            return new C3316d(getView(), getPivotX(), getPivotY(), getHideDelay(), null);
        }
    }

    public /* synthetic */ C3316d(View view, float f, float f2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(view, f, f2, i);
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final View getView() {
        return this.view;
    }

    public final void c() {
        f();
        this.hideAnimator.start();
    }

    public final void d() {
        View view = this.view;
        view.setAlpha(1.0f);
        view.setScaleY(1.0f);
        view.setScaleX(1.0f);
    }

    public final void e() {
        if (this.hideAnimator.isStarted()) {
            this.hideAnimator.cancel();
        } else {
            if (this.view.getVisibility() == 0) {
                return;
            }
            this.view.setVisibility(0);
            f();
            this.showAnimator.start();
        }
    }

    public final void f() {
        this.view.setPivotX(this.pivotXRelative * r0.getMeasuredWidth());
        this.view.setPivotY(this.pivotYRelative * r0.getMeasuredHeight());
    }

    public C3316d(View view, float f, float f2, int i) {
        this.view = view;
        this.pivotXRelative = f;
        this.pivotYRelative = f2;
        this.hideDelay = i;
        Property property = View.SCALE_X;
        PropertyValuesHolder propertyValuesHolderOfFloat = PropertyValuesHolder.ofFloat((Property<?, Float>) property, 1.0f, 0.0f);
        Property property2 = View.SCALE_Y;
        PropertyValuesHolder propertyValuesHolderOfFloat2 = PropertyValuesHolder.ofFloat((Property<?, Float>) property2, 1.0f, 0.0f);
        Property property3 = View.ALPHA;
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(view, propertyValuesHolderOfFloat, propertyValuesHolderOfFloat2, PropertyValuesHolder.ofFloat((Property<?, Float>) property3, 1.0f, 0.0f));
        objectAnimatorOfPropertyValuesHolder.setInterpolator(new AccelerateInterpolator());
        objectAnimatorOfPropertyValuesHolder.setDuration(200L);
        Intrinsics.i(objectAnimatorOfPropertyValuesHolder, "apply(...)");
        this.hideAnimator = objectAnimatorOfPropertyValuesHolder;
        ObjectAnimator objectAnimatorOfPropertyValuesHolder2 = ObjectAnimator.ofPropertyValuesHolder(view, PropertyValuesHolder.ofFloat((Property<?, Float>) property, 0.0f, 1.0f), PropertyValuesHolder.ofFloat((Property<?, Float>) property2, 0.0f, 1.0f), PropertyValuesHolder.ofFloat((Property<?, Float>) property3, 0.0f, 1.0f));
        objectAnimatorOfPropertyValuesHolder2.setDuration(200L);
        objectAnimatorOfPropertyValuesHolder2.setInterpolator(new DecelerateInterpolator());
        Intrinsics.i(objectAnimatorOfPropertyValuesHolder2, "apply(...)");
        this.showAnimator = objectAnimatorOfPropertyValuesHolder2;
        objectAnimatorOfPropertyValuesHolder.setStartDelay(i);
        objectAnimatorOfPropertyValuesHolder.addListener(new a());
        f();
    }
}
