package ry0;

import android.transition.Fade;
import android.transition.TransitionManager;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.squareup.picasso.f;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import yK.c;

/* JADX INFO: renamed from: Ep.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CommerceGiftSplashHelper.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0017B/\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0018R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u001aR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u001a¨\u0006\u001b"}, d2 = {"LEp/j;", "", "Landroid/view/ViewGroup;", "parent", "splashLayout", "Landroid/widget/ImageView;", "splashImageView", "splashLogoImageView", "<init>", "(Landroid/view/ViewGroup;Landroid/view/ViewGroup;Landroid/widget/ImageView;Landroid/widget/ImageView;)V", "", "e", "()V", "LEp/j$a;", "splashData", "f", "(LEp/j$a;)V", "", "d", "()Z", "isVisible", "c", "(Z)V", "a", "Landroid/view/ViewGroup;", "b", "Landroid/widget/ImageView;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C0627j {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final ViewGroup parent;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final ViewGroup splashLayout;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final ImageView splashImageView;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final ImageView splashLogoImageView;

    /* JADX INFO: renamed from: Ep.j$a, reason: from toString */
    /* JADX INFO: compiled from: CommerceGiftSplashHelper.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, d2 = {"LEp/j$a;", "", "", "url", "", "duration", "<init>", "(Ljava/lang/String;J)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "J", "()J", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class GiftSplashData {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final String url;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final long duration;

        public GiftSplashData(String str, long j) {
            Intrinsics.j(str, "url");
            this.url = str;
            this.duration = j;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final long getDuration() {
            return this.duration;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof GiftSplashData)) {
                return false;
            }
            GiftSplashData giftSplashData = (GiftSplashData) other;
            return Intrinsics.e(this.url, giftSplashData.url) && this.duration == giftSplashData.duration;
        }

        public int hashCode() {
            return (this.url.hashCode() * 31) + Long.hashCode(this.duration);
        }

        public String toString() {
            return "GiftSplashData(url=" + this.url + ", duration=" + this.duration + ")";
        }
    }

    /* JADX INFO: renamed from: Ep.j$b */
    /* JADX INFO: compiled from: CommerceGiftSplashHelper.kt */
    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\u0007\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Ep/j$b", "Lcom/squareup/picasso/f;", "", "a", "()V", "Ljava/lang/Exception;", "e", "b", "(Ljava/lang/Exception;)V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b implements f {
        public b() {
        }

        public void a() {
            C0627j.this.c(true);
        }

        public void b(Exception e) {
            C0627j.this.c(true);
        }
    }

    public C0627j(ViewGroup viewGroup, ViewGroup viewGroup2, ImageView imageView, ImageView imageView2) {
        this.parent = viewGroup;
        this.splashLayout = viewGroup2;
        this.splashImageView = imageView;
        this.splashLogoImageView = imageView2;
    }

    public static final void g(C0627j c0627j) {
        c0627j.e();
    }

    public final void c(boolean isVisible) {
        if (d()) {
            Fade fade = new Fade();
            fade.setDuration(600L);
            fade.addTarget(this.splashLayout);
            Fade fade2 = new Fade();
            fade2.setDuration(400L);
            fade2.addTarget(this.splashImageView);
            fade2.addTarget(this.splashLogoImageView);
            ViewGroup viewGroup = this.parent;
            if (isVisible) {
                fade = fade2;
            }
            TransitionManager.beginDelayedTransition(viewGroup, fade);
            ViewGroup viewGroup2 = this.splashLayout;
            if (viewGroup2 != null) {
                viewGroup2.setVisibility(isVisible ? 0 : 8);
            }
            ImageView imageView = this.splashImageView;
            if (imageView != null) {
                imageView.setVisibility(isVisible ? 0 : 8);
            }
            ImageView imageView2 = this.splashLogoImageView;
            if (imageView2 != null) {
                imageView2.setVisibility(isVisible ? 0 : 8);
            }
        }
    }

    public final boolean d() {
        return (this.splashLayout == null || this.splashImageView == null || this.splashLogoImageView == null) ? false : true;
    }

    public final void e() {
        c(false);
    }

    public final void f(GiftSplashData splashData) {
        Intrinsics.j(splashData, "splashData");
        if (splashData.getUrl().length() != 0 && d()) {
            ViewGroup viewGroup = this.splashLayout;
            if (viewGroup != null) {
                viewGroup.setVisibility(0);
            }
            c.a.j().m(splashData.getUrl()).g(2131232019).n(this.splashImageView, new b());
            ViewGroup viewGroup2 = this.splashLayout;
            if (viewGroup2 != null) {
                viewGroup2.postDelayed(new Runnable() { // from class: Ep.i
                    @Override // java.lang.Runnable
                    public final void run() {
                        C0627j.g(this.C);
                    }
                }, splashData.getDuration());
            }
        }
    }
}
