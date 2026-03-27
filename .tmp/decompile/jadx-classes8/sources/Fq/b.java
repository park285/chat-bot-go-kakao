package Fq;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorSet;
import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import xr.C3316d;
import xr.InterfaceC3315c;

/* JADX INFO: compiled from: MediaHandleBehavior.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001:\u0001\tB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\nJ\u000f\u0010\r\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000fR\u0016\u0010\u0012\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u0011¨\u0006\u0013"}, d2 = {"LFq/b;", "Lxr/c;", "Lxr/d;", "visibilityManager", "LFq/b$a;", "grabManager", "<init>", "(Lxr/d;LFq/b$a;)V", "", "a", "()V", "c", "d", "b", "Lxr/d;", "LFq/b$a;", "", "Z", "isGrabbed", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class b implements InterfaceC3315c {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final C3316d visibilityManager;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final a grabManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public boolean isGrabbed;

    /* JADX INFO: compiled from: MediaHandleBehavior.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\nB%\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\t¢\u0006\u0004\b\f\u0010\u000bR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000eR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u000e¨\u0006\u000f"}, d2 = {"LFq/b$a;", "", "Landroid/view/View;", "handle", "", "grabAnimator", "releaseAnimator", "<init>", "(Landroid/view/View;II)V", "", "a", "()V", "b", "Landroid/animation/AnimatorSet;", "Landroid/animation/AnimatorSet;", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public AnimatorSet grabAnimator;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public AnimatorSet releaseAnimator;

        /* JADX INFO: renamed from: Fq.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MediaHandleBehavior.kt */
        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00002\b\b\u0001\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00002\b\b\u0001\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\tJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000fR\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u0010R\u0016\u0010\n\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u0010¨\u0006\u0011"}, d2 = {"LFq/b$a$a;", "", "Landroid/view/View;", "handle", "<init>", "(Landroid/view/View;)V", "", "grabAnimator", "b", "(I)LFq/b$a$a;", "releaseAnimator", "c", "LFq/b$a;", "a", "()LFq/b$a;", "Landroid/view/View;", "I", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class C0035a {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            public final View handle;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            public int grabAnimator;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata */
            public int releaseAnimator;

            public C0035a(View view) {
                Intrinsics.j(view, "handle");
                this.handle = view;
                this.grabAnimator = -1;
                this.releaseAnimator = -1;
            }

            public final a a() {
                return new a(this.handle, this.grabAnimator, this.releaseAnimator);
            }

            public final C0035a b(int grabAnimator) {
                this.grabAnimator = grabAnimator;
                return this;
            }

            public final C0035a c(int releaseAnimator) {
                this.releaseAnimator = releaseAnimator;
                return this;
            }
        }

        public a(View view, int i, int i2) {
            Intrinsics.j(view, "handle");
            if (i != -1) {
                Animator animatorLoadAnimator = AnimatorInflater.loadAnimator(view.getContext(), i);
                Intrinsics.h(animatorLoadAnimator, "null cannot be cast to non-null type android.animation.AnimatorSet");
                AnimatorSet animatorSet = (AnimatorSet) animatorLoadAnimator;
                this.grabAnimator = animatorSet;
                Intrinsics.g(animatorSet);
                animatorSet.setTarget(view);
            }
            if (i2 != -1) {
                Animator animatorLoadAnimator2 = AnimatorInflater.loadAnimator(view.getContext(), i2);
                Intrinsics.h(animatorLoadAnimator2, "null cannot be cast to non-null type android.animation.AnimatorSet");
                AnimatorSet animatorSet2 = (AnimatorSet) animatorLoadAnimator2;
                this.releaseAnimator = animatorSet2;
                Intrinsics.g(animatorSet2);
                animatorSet2.setTarget(view);
            }
        }

        public final void a() {
            AnimatorSet animatorSet = this.releaseAnimator;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            AnimatorSet animatorSet2 = this.grabAnimator;
            if (animatorSet2 != null) {
                animatorSet2.start();
            }
        }

        public final void b() {
            AnimatorSet animatorSet = this.grabAnimator;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            AnimatorSet animatorSet2 = this.releaseAnimator;
            if (animatorSet2 != null) {
                animatorSet2.start();
            }
        }
    }

    public b(C3316d c3316d, a aVar) {
        Intrinsics.j(c3316d, "visibilityManager");
        Intrinsics.j(aVar, "grabManager");
        this.visibilityManager = c3316d;
        this.grabManager = aVar;
    }

    @Override // xr.InterfaceC3315c
    public void a() {
        this.isGrabbed = true;
        this.visibilityManager.e();
        this.grabManager.a();
    }

    @Override // xr.InterfaceC3315c
    public void b() {
        if (this.isGrabbed) {
            return;
        }
        this.visibilityManager.c();
    }

    @Override // xr.InterfaceC3315c
    public void c() {
        this.isGrabbed = false;
        this.visibilityManager.c();
        this.grabManager.b();
    }

    @Override // xr.InterfaceC3315c
    public void d() {
        this.visibilityManager.e();
    }
}
