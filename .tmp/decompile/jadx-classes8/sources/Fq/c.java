package Fq;

import Fq.b;
import Kp.h;
import Kp.j;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import xr.AbstractC3314b;
import xr.C3313a;
import xr.C3316d;
import xr.InterfaceC3315c;

/* JADX INFO: compiled from: MediaScrollerViewProvider.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\t\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0014¢\u0006\u0004\b\u0010\u0010\u000fR\u0016\u0010\u0013\u001a\u00020\n8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0016\u001a\u00020\u00068\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0018\u001a\u00020\u00068\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0017\u0010\u0015R\u0014\u0010\u001c\u001a\u00020\u00198VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"LFq/c;", "Lxr/b;", "<init>", "()V", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "m", "(Landroid/view/ViewGroup;)Landroid/view/View;", "k", "Landroid/widget/TextView;", "j", "()Landroid/widget/TextView;", "Lxr/c;", "l", "()Lxr/c;", "i", "d", "Landroid/widget/TextView;", "bubbleTextView", "e", "Landroid/view/View;", "bubble", "f", "handle", "", "b", "()I", "bubbleOffset", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class c extends AbstractC3314b {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public TextView bubbleTextView;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public View bubble;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public View handle;

    @Override // xr.AbstractC3314b
    public int b() {
        View view = this.handle;
        View view2 = null;
        if (view == null) {
            Intrinsics.B("handle");
            view = null;
        }
        float height = view.getHeight() / 2.0f;
        View view3 = this.bubble;
        if (view3 == null) {
            Intrinsics.B("bubble");
        } else {
            view2 = view3;
        }
        return (int) (height - (view2.getHeight() / 2.0f));
    }

    @Override // xr.AbstractC3314b
    public InterfaceC3315c i() {
        View view = this.bubble;
        if (view == null) {
            Intrinsics.B("bubble");
            view = null;
        }
        return new C3313a(new C3316d.c(view).f(0).a());
    }

    @Override // xr.AbstractC3314b
    public TextView j() {
        TextView textView = this.bubbleTextView;
        if (textView != null) {
            return textView;
        }
        Intrinsics.B("bubbleTextView");
        return null;
    }

    @Override // xr.AbstractC3314b
    public View k(ViewGroup container) {
        View viewInflate = LayoutInflater.from(c()).inflate(j.n, (ViewGroup) null, false);
        viewInflate.setVisibility(4);
        this.bubbleTextView = (TextView) viewInflate.findViewById(h.v);
        this.bubble = viewInflate;
        return viewInflate;
    }

    @Override // xr.AbstractC3314b
    public InterfaceC3315c l() {
        View view = this.handle;
        View view2 = null;
        if (view == null) {
            Intrinsics.B("handle");
            view = null;
        }
        C3316d c3316dA = new C3316d.c(view).f(1000).a();
        View view3 = this.handle;
        if (view3 == null) {
            Intrinsics.B("handle");
        } else {
            view2 = view3;
        }
        return new b(c3316dA, new b.a.C0035a(view2).b(-1).c(-1).a());
    }

    @Override // xr.AbstractC3314b
    public View m(ViewGroup container) {
        View viewInflate = LayoutInflater.from(c()).inflate(j.m, (ViewGroup) null, false);
        viewInflate.setVisibility(4);
        this.handle = viewInflate;
        return viewInflate;
    }
}
