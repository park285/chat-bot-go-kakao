package tn;

import Cf.q;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UniversalUnsupportedCoverItemUniversal.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0011\u001a\u00020\r8\u0016X\u0096D¢\u0006\f\n\u0004\b\u000b\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Ltn/j;", "Ltn/c;", "Landroid/content/Context;", "context", "Landroid/view/ViewGroup;", "container", "Landroid/view/View$OnLongClickListener;", "onLongClickListener", "<init>", "(Landroid/content/Context;Landroid/view/ViewGroup;Landroid/view/View$OnLongClickListener;)V", "", "e", "()V", "", "I", "c", "()I", "layoutResId", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class j extends c {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final int layoutResId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(Context context, ViewGroup viewGroup, View.OnLongClickListener onLongClickListener) {
        super(context, viewGroup, onLongClickListener);
        Intrinsics.j(context, "context");
        Intrinsics.j(viewGroup, "container");
        this.layoutResId = 2131558859;
    }

    @Override // tn.c
    /* JADX INFO: renamed from: c, reason: from getter */
    public int getLayoutResId() {
        return this.layoutResId;
    }

    @Override // tn.c
    public void e() {
        q.a.c(d());
    }
}
