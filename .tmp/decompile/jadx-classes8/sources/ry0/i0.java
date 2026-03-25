package ry0;

import B7.h;
import Bq.d;
import C7.j;
import Kp.l;
import S2.f;
import T2.m;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.text.format.DateUtils;
import android.util.Size;
import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.load.engine.GlideException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ry0.C3283d;

/* JADX INFO: compiled from: MediaViewHolder.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ3\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00102\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u00122\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\b0\u0012H\u0004¢\u0006\u0004\b\u0015\u0010\u0016J9\u0010\u001d\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00028\u00002\u0006\u0010\u001b\u001a\u00020\u001a2\u0010\b\u0002\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0012H\u0004¢\u0006\u0004\b\u001d\u0010\u001eJ1\u0010\u001f\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00028\u00002\u0010\b\u0002\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0012H\u0004¢\u0006\u0004\b\u001f\u0010 R$\u0010&\u001a\u0012\u0012\u0004\u0012\u00020\"0!j\b\u0012\u0004\u0012\u00020\"`#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006'"}, d2 = {"LDq/i0;", "LBq/d;", "T", "Landroidx/recyclerview/widget/RecyclerView$F;", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "", "C0", "()V", "", "dateModified", "", "w0", "(J)Ljava/lang/String;", "", "isSelected", "Lkotlin/Function0;", "onSelectItem", "onClickDetail", "u0", "(ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "Landroid/widget/ImageView;", "view", "item", "Landroid/util/Size;", "size", "onFailedListener", "x0", "(Landroid/widget/ImageView;LBq/d;Landroid/util/Size;Lkotlin/jvm/functions/Function0;)V", "B0", "(Landroid/widget/ImageView;LBq/d;Lkotlin/jvm/functions/Function0;)V", "Ljava/util/HashSet;", "", "Lkotlin/collections/HashSet;", "C", "Ljava/util/HashSet;", "actionIds", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public abstract class i0<T extends Bq.d> extends RecyclerView.F {

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public final HashSet<Integer> actionIds;

    /* JADX INFO: compiled from: MediaViewHolder.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Dq/i0$a", "Ljr/f;", "", "onClick", "()V", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a extends f {
        public final /* synthetic */ Function0<Unit> d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Function0<Unit> function0, String str) {
            super(str, 0, 2, (DefaultConstructorMarker) null);
            this.d = function0;
            Intrinsics.g(str);
        }

        @Override // S2.d
        public void onClick() {
            this.d.invoke();
        }
    }

    /* JADX INFO: compiled from: MediaViewHolder.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Dq/i0$b", "Ljr/f;", "", "onClick", "()V", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b extends f {
        public final /* synthetic */ Function0<Unit> d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Function0<Unit> function0, String str) {
            super(str, 0, 2, (DefaultConstructorMarker) null);
            this.d = function0;
            Intrinsics.g(str);
        }

        @Override // S2.d
        public void onClick() {
            this.d.invoke();
        }
    }

    /* JADX INFO: compiled from: MediaViewHolder.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Dq/i0$c", "Ljr/f;", "", "onClick", "()V", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c extends f {
        public final /* synthetic */ Function0<Unit> d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Function0<Unit> function0, String str) {
            super(str, 0, 2, (DefaultConstructorMarker) null);
            this.d = function0;
            Intrinsics.g(str);
        }

        @Override // S2.d
        public void onClick() {
            this.d.invoke();
        }
    }

    /* JADX INFO: compiled from: MediaViewHolder.kt */
    @Metadata(d1 = {"\u00001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J?\u0010\f\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ9\u0010\u0010\u001a\u00020\n2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Dq/i0$d", "LB7/h;", "Landroid/graphics/Bitmap;", "resource", "", "model", "LC7/j;", "target", "Ll7/a;", "dataSource", "", "isFirstResource", "a", "(Landroid/graphics/Bitmap;Ljava/lang/Object;LC7/j;Ll7/a;Z)Z", "Lcom/bumptech/glide/load/engine/GlideException;", "e", "h", "(Lcom/bumptech/glide/load/engine/GlideException;Ljava/lang/Object;LC7/j;Z)Z", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class d implements h<Bitmap> {
        public final /* synthetic */ Function0<Unit> C;

        public d(Function0<Unit> function0) {
            this.C = function0;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean i(Bitmap resource, Object model, j<Bitmap> target, l7.a dataSource, boolean isFirstResource) {
            Intrinsics.j(resource, "resource");
            Intrinsics.j(model, "model");
            Intrinsics.j(dataSource, "dataSource");
            return false;
        }

        public boolean h(GlideException e, Object model, j<Bitmap> target, boolean isFirstResource) {
            Intrinsics.j(target, "target");
            Function0<Unit> function0 = this.C;
            if (function0 != null) {
                function0.invoke();
            }
            return this.C != null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(View view) {
        super(view);
        Intrinsics.j(view, "itemView");
        this.actionIds = new HashSet<>();
    }

    public static final Unit A0(Function0 function0) {
        if (function0 == null) {
            return null;
        }
        function0.invoke();
        return Unit.a;
    }

    public static final boolean v0(f fVar, View view, m.a aVar) {
        Intrinsics.j(view, "<unused var>");
        fVar.performClick();
        return true;
    }

    public static final Unit z0(Function0 function0) {
        if (function0 == null) {
            return null;
        }
        function0.invoke();
        return Unit.a;
    }

    public final void B0(ImageView view, T item, Function0<Unit> onFailedListener) {
        Intrinsics.j(view, "view");
        Intrinsics.j(item, "item");
        com.bumptech.glide.j jVarD = com.bumptech.glide.b.w(view).h().O0(item.k()).n0(new E7.d(item.getUri() + item.getDateModified())).d();
        Intrinsics.i(jVarD, "centerCrop(...)");
        jVarD.Z0(com.bumptech.glide.b.w(view).h().O0(item.k()).o0(0.3f).d()).M0(new d(onFailedListener)).K0(view);
    }

    public abstract void C0();

    public final void u0(boolean isSelected, Function0<Unit> onSelectItem, Function0<Unit> onClickDetail) {
        Intrinsics.j(onSelectItem, "onSelectItem");
        Intrinsics.j(onClickDetail, "onClickDetail");
        Context context = ((RecyclerView.F) this).itemView.getContext();
        ArrayList<f> arrayList = new ArrayList();
        if (!this.actionIds.isEmpty()) {
            Iterator<T> it = this.actionIds.iterator();
            while (it.hasNext()) {
                S2.i0.l0(((RecyclerView.F) this).itemView, ((Number) it.next()).intValue());
            }
            this.actionIds.clear();
        }
        if (isSelected) {
            arrayList.add(new a(onSelectItem, context.getString(l.g)));
        } else {
            arrayList.add(new b(onSelectItem, context.getString(l.f)));
        }
        arrayList.add(new c(onClickDetail, context.getString(l.n)));
        for (final f fVar : arrayList) {
            View view = ((RecyclerView.F) this).itemView;
            Intrinsics.g(context);
            String name = fVar.getName(context);
            if (name == null) {
                name = "";
            }
            this.actionIds.add(Integer.valueOf(S2.i0.c(view, name, new m() { // from class: Dq.f0
                public final boolean a(View view2, m.a aVar) {
                    return i0.v0(fVar, view2, aVar);
                }
            })));
        }
    }

    public final String w0(long dateModified) {
        String dateTime = DateUtils.formatDateTime(((RecyclerView.F) this).itemView.getContext(), dateModified * ((long) 1000), 81);
        Intrinsics.i(dateTime, "formatDateTime(...)");
        return dateTime;
    }

    public final void x0(ImageView view, T item, Size size, final Function0<Unit> onFailedListener) {
        Unit unit;
        Intrinsics.j(view, "view");
        Intrinsics.j(item, "item");
        Intrinsics.j(size, "size");
        Uri uriK = item.k();
        if (uriK != null) {
            try {
                C3283d c3283d = C3283d.a;
                Context context = view.getContext();
                Intrinsics.i(context, "getContext(...)");
                Bitmap bitmapV = c3283d.v(context, uriK, size);
                if (bitmapV != null) {
                    view.setImageBitmap(bitmapV);
                    unit = Unit.a;
                } else {
                    unit = new Function0() { // from class: Dq.g0
                        public final Object invoke() {
                            return i0.z0(onFailedListener);
                        }
                    };
                }
                if (unit != null) {
                    return;
                }
            } catch (Exception unused) {
                if (onFailedListener != null) {
                    onFailedListener.invoke();
                    return;
                }
                return;
            }
        }
        new Function0() { // from class: Dq.h0
            public final Object invoke() {
                return i0.A0(onFailedListener);
            }
        };
    }
}
