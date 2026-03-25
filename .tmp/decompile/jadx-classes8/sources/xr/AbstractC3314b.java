package xr;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.kakao.talk.core.ui.widget.fastscroll.FastScroller;
import kotlin.Metadata;

/* JADX INFO: renamed from: xr.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ScrollerViewProvider.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH&¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u000e\u001a\u0004\u0018\u00010\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH&¢\u0006\u0004\b\u000e\u0010\rJ\u0011\u0010\u0010\u001a\u0004\u0018\u00010\u000fH&¢\u0006\u0004\b\u0010\u0010\u0011J\u0011\u0010\u0013\u001a\u0004\u0018\u00010\u0012H$¢\u0006\u0004\b\u0013\u0010\u0014J\u0011\u0010\u0015\u001a\u0004\u0018\u00010\u0012H$¢\u0006\u0004\b\u0015\u0010\u0014J\r\u0010\u0016\u001a\u00020\u0006¢\u0006\u0004\b\u0016\u0010\u0003J\r\u0010\u0017\u001a\u00020\u0006¢\u0006\u0004\b\u0017\u0010\u0003J\r\u0010\u0018\u001a\u00020\u0006¢\u0006\u0004\b\u0018\u0010\u0003J\r\u0010\u0019\u001a\u00020\u0006¢\u0006\u0004\b\u0019\u0010\u0003R(\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u001a\u001a\u0004\u0018\u00010\u00048\u0004@BX\u0084\u000e¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001e\u0010\"\u001a\u0004\u0018\u00010\u00128B@\u0002X\u0082\u000e¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\u0014R\u001e\u0010$\u001a\u0004\u0018\u00010\u00128B@\u0002X\u0082\u000e¢\u0006\f\n\u0004\b#\u0010 \u001a\u0004\b\u001b\u0010\u0014R\u0016\u0010'\u001a\u0004\u0018\u00010%8DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b#\u0010&R\u0014\u0010*\u001a\u00020(8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010)¨\u0006+"}, d2 = {"Lxr/b;", "", "<init>", "()V", "Lcom/kakao/talk/core/ui/widget/fastscroll/FastScroller;", "scroller", "", "n", "(Lcom/kakao/talk/core/ui/widget/fastscroll/FastScroller;)V", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "m", "(Landroid/view/ViewGroup;)Landroid/view/View;", "k", "Landroid/widget/TextView;", "j", "()Landroid/widget/TextView;", "Lxr/c;", "l", "()Lxr/c;", "i", "e", "f", "h", "g", "value", "a", "Lcom/kakao/talk/core/ui/widget/fastscroll/FastScroller;", "getScroller", "()Lcom/kakao/talk/core/ui/widget/fastscroll/FastScroller;", "b", "Lxr/c;", "d", "handleBehavior", "c", "bubbleBehavior", "Landroid/content/Context;", "()Landroid/content/Context;", "context", "", "()I", "bubbleOffset", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class AbstractC3314b {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public FastScroller scroller;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public InterfaceC3315c handleBehavior;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public InterfaceC3315c bubbleBehavior;

    public final InterfaceC3315c a() {
        if (this.bubbleBehavior == null) {
            this.bubbleBehavior = i();
        }
        return this.bubbleBehavior;
    }

    public abstract int b();

    public final Context c() {
        FastScroller fastScroller = this.scroller;
        if (fastScroller != null) {
            return fastScroller.getContext();
        }
        return null;
    }

    public final InterfaceC3315c d() {
        if (this.handleBehavior == null) {
            this.handleBehavior = l();
        }
        return this.handleBehavior;
    }

    public final void e() {
        InterfaceC3315c interfaceC3315cD = d();
        if (interfaceC3315cD != null) {
            interfaceC3315cD.a();
        }
        InterfaceC3315c interfaceC3315cA = a();
        if (interfaceC3315cA != null) {
            interfaceC3315cA.a();
        }
    }

    public final void f() {
        InterfaceC3315c interfaceC3315cD = d();
        if (interfaceC3315cD != null) {
            interfaceC3315cD.c();
        }
        InterfaceC3315c interfaceC3315cA = a();
        if (interfaceC3315cA != null) {
            interfaceC3315cA.c();
        }
    }

    public final void g() {
        InterfaceC3315c interfaceC3315cD = d();
        if (interfaceC3315cD != null) {
            interfaceC3315cD.b();
        }
        InterfaceC3315c interfaceC3315cA = a();
        if (interfaceC3315cA != null) {
            interfaceC3315cA.b();
        }
    }

    public final void h() {
        InterfaceC3315c interfaceC3315cD = d();
        if (interfaceC3315cD != null) {
            interfaceC3315cD.d();
        }
        InterfaceC3315c interfaceC3315cA = a();
        if (interfaceC3315cA != null) {
            interfaceC3315cA.d();
        }
    }

    public abstract InterfaceC3315c i();

    public abstract TextView j();

    public abstract View k(ViewGroup container);

    public abstract InterfaceC3315c l();

    public abstract View m(ViewGroup container);

    public final void n(FastScroller scroller) {
        this.scroller = scroller;
    }
}
