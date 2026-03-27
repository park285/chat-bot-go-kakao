package ry0;

import Bq.f;
import Kp.j;
import Kp.l;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ry0.EnumC1925a;

/* JADX INFO: renamed from: Dq.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MediaPermissionSettingViewHolder.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 \u000f2\u00020\u0001:\u0001\u0010B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\u000bR \u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0011"}, d2 = {"LDq/f;", "Landroidx/recyclerview/widget/RecyclerView$F;", "Landroid/view/View;", "itemView", "Lkotlin/Function1;", "LBq/f;", "", "onItemClick", "<init>", "(Landroid/view/View;Lkotlin/jvm/functions/Function1;)V", "u0", "()V", "p0", "C", "Lkotlin/jvm/functions/Function1;", "D", "a", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C0597f extends RecyclerView.F {

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public final Function1<f, Unit> onItemClick;

    /* JADX INFO: renamed from: Dq.f$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: MediaPermissionSettingViewHolder.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"LDq/f$a;", "", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "Lkotlin/Function1;", "LBq/f;", "", "onItemClick", "LDq/f;", "a", "(Landroid/view/ViewGroup;Lkotlin/jvm/functions/Function1;)LDq/f;", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final C0597f a(ViewGroup parent, Function1<? super f, Unit> onItemClick) {
            Intrinsics.j(parent, "parent");
            Intrinsics.j(onItemClick, "onItemClick");
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(j.e, parent, false);
            Intrinsics.g(viewInflate);
            return new C0597f(viewInflate, onItemClick);
        }

        public Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C0597f(View view, Function1<? super f, Unit> function1) {
        super(view);
        Intrinsics.j(view, "itemView");
        Intrinsics.j(function1, "onItemClick");
        this.onItemClick = function1;
    }

    public static final void q0(C0597f c0597f, View view) {
        EnumC1925a.C020.action(76).e("r", "m").h();
        c0597f.onItemClick.invoke(f.d.a);
    }

    private final void u0() {
        ((RecyclerView.F) this).itemView.setContentDescription(((RecyclerView.F) this).itemView.getContext().getString(l.y) + ", " + ((RecyclerView.F) this).itemView.getContext().getString(l.x));
    }

    public final void p0() {
        ((RecyclerView.F) this).itemView.setOnClickListener(new View.OnClickListener() { // from class: Dq.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C0597f.q0(this.C, view);
            }
        });
        u0();
    }
}
