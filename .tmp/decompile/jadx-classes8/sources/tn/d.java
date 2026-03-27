package tn;

import Cf.q;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UniversalFallbackCoverItemUniversal.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0014¢\u0006\u0004\b\r\u0010\u000eR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000fR\u001a\u0010\u0015\u001a\u00020\u00108\u0016X\u0096D¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Ltn/d;", "Ltn/c;", "Landroid/content/Context;", "context", "Landroid/view/ViewGroup;", "container", "", "customTitle", "Landroid/view/View$OnLongClickListener;", "onLongClickListener", "<init>", "(Landroid/content/Context;Landroid/view/ViewGroup;Ljava/lang/String;Landroid/view/View$OnLongClickListener;)V", "", "e", "()V", "Ljava/lang/String;", "", "f", "I", "c", "()I", "layoutResId", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class d extends c {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final String customTitle;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final int layoutResId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Context context, ViewGroup viewGroup, String str, View.OnLongClickListener onLongClickListener) {
        super(context, viewGroup, onLongClickListener);
        Intrinsics.j(context, "context");
        Intrinsics.j(viewGroup, "container");
        this.customTitle = str;
        this.layoutResId = 2131558856;
    }

    @Override // tn.c
    /* JADX INFO: renamed from: c, reason: from getter */
    public int getLayoutResId() {
        return this.layoutResId;
    }

    @Override // tn.c
    public void e() {
        q.a.b(d(), this.customTitle);
    }
}
