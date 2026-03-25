package Ry0;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.y;
import com.kakao.talk.application.App;
import com.kakao.talk.bubble.plusleverage.view.content.a;
import g00.h;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import r50.i;

/* JADX INFO: renamed from: gn.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PlusCarouselSnapHelper.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0015\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0017\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0014¨\u0006\u0018"}, d2 = {"Lgn/g;", "Landroidx/recyclerview/widget/y;", "<init>", "()V", "Landroid/content/Context;", "context", "", "t", "(Landroid/content/Context;)I", "", "u", "(Landroid/content/Context;)Z", "Landroidx/recyclerview/widget/RecyclerView$p;", "layoutManager", "Landroid/view/View;", "targetView", "", "c", "(Landroidx/recyclerview/widget/RecyclerView$p;Landroid/view/View;)[I", "f", "I", "moveAmountH", "g", "moveAmountL", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C2528g extends y {

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public int moveAmountH;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public int moveAmountL;

    private final int t(Context context) {
        if (context.getResources().getConfiguration().orientation != 2 && !i.a.r(App.I.a())) {
            if (this.moveAmountH == 0) {
                this.moveAmountH = (a.INSTANCE.b(context) - ((int) context.getResources().getDimension(2131166191))) / 2;
            }
            return this.moveAmountH;
        }
        if (u(context)) {
            if (this.moveAmountL == 0) {
                this.moveAmountL = a.INSTANCE.c(context) * (-1);
            }
            return this.moveAmountL;
        }
        if (this.moveAmountL == 0) {
            this.moveAmountL = (a.INSTANCE.b(context) - ((int) context.getResources().getDimension(2131166191))) / 2;
        }
        return this.moveAmountL;
    }

    private final boolean u(Context context) {
        int i = context.getResources().getDisplayMetrics().widthPixels;
        if (h.a.b(context)) {
            i = (int) (((double) i) * 0.55d);
        }
        return i > (((int) context.getResources().getDimension(2131165350)) + (((int) context.getResources().getDimension(2131166191)) / 2)) * 2;
    }

    public int[] c(RecyclerView.p layoutManager, View targetView) {
        Intrinsics.j(layoutManager, "layoutManager");
        Intrinsics.j(targetView, "targetView");
        int[] iArrC = super.c(layoutManager, targetView);
        if (iArrC != null) {
            int i = iArrC[0];
            Context context = targetView.getContext();
            Intrinsics.i(context, "getContext(...)");
            iArrC[0] = i + t(context);
        }
        return iArrC;
    }
}
