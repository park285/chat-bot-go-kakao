package tn;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: UniversalBaseCoverItem.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\b'\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH$¢\u0006\u0004\b\r\u0010\fR\u001a\u0010\u0003\u001a\u00020\u00028\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0005\u001a\u00020\u00048\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\"\u0010\u001e\u001a\u00020\u00188\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u0014\u0010!\u001a\u00020\u001f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010 ¨\u0006\""}, d2 = {"Ltn/c;", "", "Landroid/content/Context;", "context", "Landroid/view/ViewGroup;", "container", "Landroid/view/View$OnLongClickListener;", "onLongClickListener", "<init>", "(Landroid/content/Context;Landroid/view/ViewGroup;Landroid/view/View$OnLongClickListener;)V", "", "a", "()V", "e", "Landroid/content/Context;", "b", "()Landroid/content/Context;", "Landroid/view/ViewGroup;", "getContainer", "()Landroid/view/ViewGroup;", "c", "Landroid/view/View$OnLongClickListener;", "getOnLongClickListener", "()Landroid/view/View$OnLongClickListener;", "Landroid/view/View;", "d", "Landroid/view/View;", "()Landroid/view/View;", "f", "(Landroid/view/View;)V", "rootView", "", "()I", "layoutResId", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public abstract class c {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final ViewGroup container;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final View.OnLongClickListener onLongClickListener;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public View rootView;

    public c(Context context, ViewGroup viewGroup, View.OnLongClickListener onLongClickListener) {
        Intrinsics.j(context, "context");
        Intrinsics.j(viewGroup, "container");
        this.context = context;
        this.container = viewGroup;
        this.onLongClickListener = onLongClickListener;
    }

    public final void a() {
        s50.h.o(this.container);
        this.container.removeAllViews();
        this.container.setBackground(W40.d.f(this.context, 2131231137));
        int dimensionPixelSize = this.context.getResources().getDimensionPixelSize(2131167350);
        ViewGroup viewGroup = this.container;
        ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        }
        layoutParams.width = dimensionPixelSize;
        layoutParams.height = -2;
        viewGroup.setLayoutParams(layoutParams);
        f(LayoutInflater.from(this.context).inflate(c(), this.container, true));
        this.container.setOnLongClickListener(this.onLongClickListener);
        e();
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Context getContext() {
        return this.context;
    }

    public abstract int c();

    public final View d() {
        View view = this.rootView;
        if (view != null) {
            return view;
        }
        Intrinsics.B("rootView");
        return null;
    }

    public abstract void e();

    public final void f(View view) {
        Intrinsics.j(view, "<set-?>");
        this.rootView = view;
    }
}
