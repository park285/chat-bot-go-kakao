package zr;

import S2.j;
import S2.l;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;
import com.kakao.talk.core.ui.widget.ColorMode;
import com.kakao.talk.theme.widget.ThemeTextView;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import nr.m;

/* JADX INFO: compiled from: TdPopupWindowAdapter.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u00013B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\r\u001a\u00020\f2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0015\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J#\u0010\u0019\u001a\u00020\f2\n\u0010\u0017\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R(\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0#8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010\u000eR?\u00102\u001a\u001f\u0012\u0013\u0012\u00110\n¢\u0006\f\b*\u0012\b\b+\u0012\u0004\b\b(,\u0012\u0004\u0012\u00020\f\u0018\u00010)8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b\u001b\u00101¨\u00064"}, d2 = {"Lzr/i;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Lzr/i$a;", "Landroid/content/Context;", "context", "Lcom/kakao/talk/core/ui/widget/ColorMode;", "colorMode", "<init>", "(Landroid/content/Context;Lcom/kakao/talk/core/ui/widget/ColorMode;)V", "", "Ljr/f;", "list", "", "B", "(Ljava/util/List;)V", "", "getItemCount", "()I", "Landroid/view/ViewGroup;", "parent", "viewType", "A", "(Landroid/view/ViewGroup;I)Lzr/i$a;", "holder", "position", "w", "(Lzr/i$a;I)V", "C", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "D", "Lcom/kakao/talk/core/ui/widget/ColorMode;", "v", "()Lcom/kakao/talk/core/ui/widget/ColorMode;", "", "E", "Ljava/util/List;", "getList", "()Ljava/util/List;", "setList", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "item", "F", "Lkotlin/jvm/functions/Function1;", "getOnClickListener", "()Lkotlin/jvm/functions/Function1;", "(Lkotlin/jvm/functions/Function1;)V", "onClickListener", "a", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class i extends RecyclerView.h<a> {

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public final ColorMode colorMode;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public List<S2.f> list;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public Function1<? super S2.f, Unit> onClickListener;

    /* JADX INFO: compiled from: TdPopupWindowAdapter.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lzr/i$a;", "Landroidx/recyclerview/widget/RecyclerView$F;", "Lnr/m;", "binding", "<init>", "(Lzr/i;Lnr/m;)V", "Ljr/f;", "item", "Lkotlin/Function0;", "", "onItemClick", "p0", "(Ljr/f;Lkotlin/jvm/functions/Function0;)V", "C", "Lnr/m;", "getBinding", "()Lnr/m;", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public final class a extends RecyclerView.F {

        /* JADX INFO: renamed from: C, reason: from kotlin metadata */
        public final m binding;
        public final /* synthetic */ i D;

        /* JADX INFO: renamed from: zr.i$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: TdPopupWindowAdapter.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class C0517a {
            public static final /* synthetic */ int[] a;

            static {
                int[] iArr = new int[ColorMode.values().length];
                try {
                    iArr[ColorMode.DayNight.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[ColorMode.NightOnly.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[ColorMode.DayOnly.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(i iVar, m mVar) {
            super(mVar.getRoot());
            Intrinsics.j(mVar, "binding");
            this.D = iVar;
            this.binding = mVar;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final void p0(S2.f item, final Function0<Unit> onItemClick) throws NoWhenBranchMatchedException {
            Intrinsics.j(item, "item");
            Intrinsics.j(onItemClick, "onItemClick");
            String name = item.getName(this.D.getContext());
            String strD = item.d();
            ((RecyclerView.F) this).itemView.setOnClickListener(new View.OnClickListener() { // from class: zr.h
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    onItemClick.invoke();
                }
            });
            int iB = S2.b.b(this.D.getContext(), item.getTextColor(), this.D.getColorMode());
            ThemeTextView themeTextView = this.binding.c;
            themeTextView.setText(name);
            themeTextView.setSingleLine(item.getSingleLine());
            if (!item.getSingleLine()) {
                themeTextView.setMaxLines(2);
            }
            if (strD != null) {
                this.binding.b.setText(strD);
            }
            AppCompatTextView appCompatTextView = this.binding.b;
            Intrinsics.i(appCompatTextView, "txtCount");
            appCompatTextView.setVisibility(strD != null ? 0 : 8);
            if (item.g()) {
                Drawable drawableB = v.a.b(this.D.getContext(), item.getDrawableResId());
                Drawable drawableB2 = v.a.b(this.D.getContext(), l.T);
                if (drawableB2 != null) {
                    LayerDrawable layerDrawable = drawableB2 instanceof LayerDrawable ? (LayerDrawable) drawableB2 : null;
                    if (layerDrawable != null) {
                        layerDrawable.setDrawableByLayerId(S2.m.Z, drawableB);
                    }
                } else {
                    drawableB2 = null;
                }
                if (drawableB2 != null) {
                    H2.a.n(drawableB2, iB);
                }
                this.binding.c.setCompoundDrawablesWithIntrinsicBounds(drawableB2, (Drawable) null, (Drawable) null, (Drawable) null);
            }
            this.binding.c.setTextColor(S2.b.b(this.D.getContext(), item.getTextColor(), this.D.getColorMode()));
            this.binding.b.setTextColor(S2.b.b(this.D.getContext(), j.e0, this.D.getColorMode()));
            int i = C0517a.a[this.D.getColorMode().ordinal()];
            if (i == 1) {
                this.binding.getRoot().setBackgroundResource(l.i);
            } else if (i == 2) {
                this.binding.getRoot().setBackgroundResource(l.t);
            } else {
                if (i != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                this.binding.getRoot().setBackgroundResource(l.j);
            }
            View view = ((RecyclerView.F) this).itemView;
            StringBuilder sb = new StringBuilder();
            sb.append(this.binding.c.getText());
            AppCompatTextView appCompatTextView2 = this.binding.b;
            Intrinsics.i(appCompatTextView2, "txtCount");
            if (appCompatTextView2.getVisibility() == 0) {
                sb.append(", ");
                sb.append(strD);
            }
            view.setContentDescription(sb.toString());
            P40.a aVar = P40.a.a;
            View view2 = ((RecyclerView.F) this).itemView;
            Intrinsics.i(view2, "itemView");
            P40.a.p(aVar, view2, (String) null, 2, (Object) null);
        }
    }

    public i(Context context, ColorMode colorMode) {
        Intrinsics.j(context, "context");
        Intrinsics.j(colorMode, "colorMode");
        this.context = context;
        this.colorMode = colorMode;
        this.list = new ArrayList();
    }

    public static final Unit x(i iVar, int i) {
        Function1<? super S2.f, Unit> function1 = iVar.onClickListener;
        if (function1 != null) {
            function1.invoke(iVar.list.get(i));
        }
        return Unit.a;
    }

    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.j(parent, "parent");
        m mVarC = m.c(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.i(mVarC, "inflate(...)");
        return new a(this, mVarC);
    }

    @JvmName
    public final void B(List<? extends S2.f> list) {
        Intrinsics.j(list, "list");
        this.list.clear();
        this.list.addAll(list);
        notifyDataSetChanged();
    }

    public final void C(Function1<? super S2.f, Unit> function1) {
        this.onClickListener = function1;
    }

    public final Context getContext() {
        return this.context;
    }

    public int getItemCount() {
        return this.list.size();
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    public final ColorMode getColorMode() {
        return this.colorMode;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(a holder, final int position) throws NoWhenBranchMatchedException {
        Intrinsics.j(holder, "holder");
        holder.p0(this.list.get(position), new Function0() { // from class: zr.g
            public final Object invoke() {
                return i.x(this.C, position);
            }
        });
    }
}
