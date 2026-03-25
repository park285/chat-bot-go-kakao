package ry0;

import Bq.f;
import Kp.j;
import Kp.l;
import P40.a;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ry0.EnumC1925a;
import s50.b;
import vq.C3304b;
import vq.EnumC3303a;

/* JADX INFO: renamed from: Dq.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MediaCameraViewHolder.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 \u00122\u00020\u0001:\u0001\u0013B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\r\u001a\u00020\u00062\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u000f\u001a\u00020\u00062\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002¢\u0006\u0004\b\u000f\u0010\u000eR \u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, d2 = {"LDq/c;", "Landroidx/recyclerview/widget/RecyclerView$F;", "Landroid/view/View;", "itemView", "Lkotlin/Function1;", "LBq/f;", "", "onItemClick", "<init>", "(Landroid/view/View;Lkotlin/jvm/functions/Function1;)V", "", "Lvq/a;", "acceptedTypes", "p0", "(Ljava/util/List;)V", "u0", "C", "Lkotlin/jvm/functions/Function1;", "D", "a", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C0594c extends RecyclerView.F {

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public final Function1<f, Unit> onItemClick;

    /* JADX INFO: renamed from: Dq.c$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: MediaCameraViewHolder.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"LDq/c$a;", "", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "Lkotlin/Function1;", "LBq/f;", "", "onItemClick", "LDq/c;", "a", "(Landroid/view/ViewGroup;Lkotlin/jvm/functions/Function1;)LDq/c;", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final C0594c a(ViewGroup parent, Function1<? super f, Unit> onItemClick) {
            Intrinsics.j(parent, "parent");
            Intrinsics.j(onItemClick, "onItemClick");
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(j.d, parent, false);
            Intrinsics.g(viewInflate);
            return new C0594c(viewInflate, onItemClick);
        }

        public Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C0594c(View view, Function1<? super f, Unit> function1) {
        super(view);
        Intrinsics.j(view, "itemView");
        Intrinsics.j(function1, "onItemClick");
        this.onItemClick = function1;
    }

    public static final void q0(List list, C0594c c0594c, View view) {
        if (C3304b.b(list) || b.c(0L, 1, (Object) null)) {
            EnumC1925a.C020.action(63).h();
            c0594c.onItemClick.invoke(f.b.a);
        }
    }

    public final void p0(final List<? extends EnumC3303a> acceptedTypes) {
        Intrinsics.j(acceptedTypes, "acceptedTypes");
        ((RecyclerView.F) this).itemView.setOnClickListener(new View.OnClickListener() { // from class: Dq.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C0594c.q0(acceptedTypes, this, view);
            }
        });
        u0(acceptedTypes);
    }

    public final void u0(List<? extends EnumC3303a> acceptedTypes) {
        if (C3304b.b(acceptedTypes)) {
            View view = ((RecyclerView.F) this).itemView;
            view.setContentDescription(view.getContext().getString(l.F));
        } else if (C3304b.c(acceptedTypes)) {
            View view2 = ((RecyclerView.F) this).itemView;
            view2.setContentDescription(view2.getContext().getString(l.G));
        } else if (C3304b.d(acceptedTypes)) {
            View view3 = ((RecyclerView.F) this).itemView;
            view3.setContentDescription(view3.getContext().getString(l.I));
        }
        a aVar = a.a;
        View view4 = ((RecyclerView.F) this).itemView;
        Intrinsics.i(view4, "itemView");
        a.p(aVar, view4, (String) null, 2, (Object) null);
    }
}
