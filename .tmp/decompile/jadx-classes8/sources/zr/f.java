package zr;

import S2.j;
import S2.k;
import S2.l;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.o0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.kakao.talk.core.ui.widget.ColorMode;
import h3.C3035a;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import nr.D;
import nr.n;

/* JADX INFO: compiled from: TdPopupWindow.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0007\u0018\u0000 S2\u00020\u0001:\u00010BA\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0018\u00010\b¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0015\u0010\u0013J\u000f\u0010\u0016\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0018\u0010\u0017J\u001b\u0010\u001c\u001a\u00020\u00002\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001f\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u0010¢\u0006\u0004\b\u001f\u0010 J+\u0010!\u001a\u00020\u00002\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0014\u001a\u00020\u0010¢\u0006\u0004\b!\u0010\"J\r\u0010#\u001a\u00020\n¢\u0006\u0004\b#\u0010\u0017J\r\u0010$\u001a\u00020\n¢\u0006\u0004\b$\u0010\u0017J%\u0010(\u001a\u00020\n2\b\b\u0001\u0010%\u001a\u00020\u00102\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\n0&¢\u0006\u0004\b(\u0010)J\u001b\u0010+\u001a\u00020\u00002\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019¢\u0006\u0004\b+\u0010\u001dJ\u001b\u0010-\u001a\u00020\n2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\n0&¢\u0006\u0004\b-\u0010.J\r\u0010/\u001a\u00020\n¢\u0006\u0004\b/\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\"\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u00109\u001a\u0002068\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b7\u00108R\u0018\u0010=\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0014\u0010?\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010>R\u0018\u0010A\u001a\u0006\u0012\u0002\b\u00030\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010@R\u001a\u0010D\u001a\b\u0012\u0004\u0012\u00020\u001a0B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010CR\u001a\u0010E\u001a\b\u0012\u0004\u0012\u00020\u001a0B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010CR\u0016\u0010H\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010GR$\u0010O\u001a\u0004\u0018\u00010I8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b#\u0010J\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR\u0014\u0010R\u001a\u00020\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bP\u0010QR\u0014\u0010U\u001a\u00020\u00108BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bS\u0010TR\u0014\u0010W\u001a\u00020\u00108BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bV\u0010TR\u0011\u0010Y\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\bX\u0010Q¨\u0006Z"}, d2 = {"Lzr/f;", "", "Landroid/content/Context;", "context", "Landroidx/recyclerview/widget/RecyclerView$h;", "customAdapter", "Lcom/kakao/talk/core/ui/widget/ColorMode;", "colorMode", "Lkotlin/Function1;", "", "", "onShowStateChanged", "<init>", "(Landroid/content/Context;Landroidx/recyclerview/widget/RecyclerView$h;Lcom/kakao/talk/core/ui/widget/ColorMode;Lkotlin/jvm/functions/Function1;)V", "Landroid/view/View;", "anchorView", "", "xOffset", "g", "(Landroid/view/View;I)I", "yOffset", "h", "q", "()V", "i", "", "Ljr/f;", "list", "C", "(Ljava/util/List;)Lzr/f;", "mode", "r", "(I)Lzr/f;", "w", "(Landroid/view/View;II)Lzr/f;", "k", "B", "titleRes", "Lkotlin/Function0;", "listener", "f", "(ILkotlin/jvm/functions/Function0;)V", "items", "s", "dismissListener", "t", "(Lkotlin/jvm/functions/Function0;)V", "p", "a", "Landroid/content/Context;", "b", "Lcom/kakao/talk/core/ui/widget/ColorMode;", "c", "Lkotlin/jvm/functions/Function1;", "Lnr/D;", "d", "Lnr/D;", "bindingContent", "Landroid/widget/PopupWindow;", "e", "Landroid/widget/PopupWindow;", "popupWindow", "Z", "useCustomAdapter", "Landroidx/recyclerview/widget/RecyclerView$h;", "adapter", "", "Ljava/util/List;", "menuList", "bottomFixedItemList", "j", "I", "mInputMethodMode", "Lor/a;", "Lor/a;", "getTdDebugOverlayDelegator", "()Lor/a;", "v", "(Lor/a;)V", "tdDebugOverlayDelegator", "n", "()Z", "useFixedBottom", "l", "()I", "popupWindowHeight", "m", "popupWindowWidth", "o", "isShowing", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class f {
    public static final int m = 8;
    public static final int n = (int) (Resources.getSystem().getDisplayMetrics().density * 8.0f);
    public static final int o = (int) (Resources.getSystem().getDisplayMetrics().density * 12.0f);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final ColorMode colorMode;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Function1<Boolean, Unit> onShowStateChanged;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public D bindingContent;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public PopupWindow popupWindow;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final boolean useCustomAdapter;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final RecyclerView.h<?> adapter;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final List<S2.f> menuList;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final List<S2.f> bottomFixedItemList;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public int mInputMethodMode;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public C3035a tdDebugOverlayDelegator;

    /* JADX INFO: compiled from: TdPopupWindow.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ColorMode.values().length];
            try {
                iArr[ColorMode.DayNight.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ColorMode.DayOnly.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ColorMode.NightOnly.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    /* JADX INFO: compiled from: TdPopupWindow.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"zr/f$c", "Ljr/f;", "", "onClick", "()V", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c extends S2.f {
        public final /* synthetic */ Function0<Unit> d;
        public final /* synthetic */ f e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Function0<Unit> function0, f fVar, String str) {
            super(str, 0, 2, (DefaultConstructorMarker) null);
            this.d = function0;
            this.e = fVar;
            Intrinsics.g(str);
        }

        @Override // S2.d
        public void onClick() {
            this.d.invoke();
            this.e.k();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public f(Context context, RecyclerView.h<?> hVar, ColorMode colorMode, Function1<? super Boolean, Unit> function1) {
        Intrinsics.j(context, "context");
        Intrinsics.j(colorMode, "colorMode");
        this.context = context;
        this.colorMode = colorMode;
        this.onShowStateChanged = function1;
        this.useCustomAdapter = hVar != null;
        this.adapter = hVar == null ? new i(context, colorMode) : hVar;
        this.menuList = new ArrayList();
        this.bottomFixedItemList = new ArrayList();
    }

    public static final void A(f fVar) {
        Function1<Boolean, Unit> function1 = fVar.onShowStateChanged;
        if (function1 != null) {
            function1.invoke(Boolean.FALSE);
        }
    }

    public static final void j(S2.f fVar, View view) {
        fVar.performClick();
    }

    public static final void u(Function0 function0, f fVar) {
        function0.invoke();
    }

    public static /* synthetic */ f x(f fVar, View view, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = 0;
        }
        return fVar.w(view, i, i2);
    }

    public static final Unit y(f fVar, S2.f fVar2) {
        Intrinsics.j(fVar2, "it");
        fVar2.performClick();
        fVar.k();
        return Unit.a;
    }

    public static final boolean z(PopupWindow popupWindow, f fVar, View view, MotionEvent motionEvent) {
        if (!popupWindow.isShowing()) {
            return true;
        }
        fVar.k();
        return true;
    }

    public final void B() {
        PopupWindow popupWindow = this.popupWindow;
        if (popupWindow != null) {
            popupWindow.update(m(), l());
        }
        D d = this.bindingContent;
        if (d == null) {
            Intrinsics.B("bindingContent");
            d = null;
        }
        ConstraintLayout root = d.getRoot();
        Intrinsics.i(root, "getRoot(...)");
        ViewGroup.LayoutParams layoutParams = root.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        }
        layoutParams.height = l();
        root.setLayoutParams(layoutParams);
    }

    public final f C(List<? extends S2.f> list) {
        Intrinsics.j(list, "list");
        this.bottomFixedItemList.clear();
        this.bottomFixedItemList.addAll(list);
        return this;
    }

    public final void f(int titleRes, Function0<Unit> listener) {
        Intrinsics.j(listener, "listener");
        q();
        this.menuList.add(new c(listener, this, this.context.getString(titleRes)));
    }

    public final int g(View anchorView, int xOffset) {
        int[] iArr = new int[2];
        anchorView.getLocationInWindow(iArr);
        return (iArr[0] <= this.context.getResources().getDisplayMetrics().widthPixels / 2 ? n : ((-m()) + anchorView.getWidth()) - n) + xOffset;
    }

    public final int h(View anchorView, int yOffset) {
        int[] iArr = new int[2];
        anchorView.getLocationInWindow(iArr);
        return iArr[1] <= this.context.getResources().getDisplayMetrics().heightPixels / 2 ? (-o) + yOffset : (((-l()) - anchorView.getHeight()) + o) - yOffset;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void i() throws NoWhenBranchMatchedException {
        int i;
        D d = null;
        this.bindingContent = D.c(LayoutInflater.from(this.context), null, false);
        if (n()) {
            D d2 = this.bindingContent;
            if (d2 == null) {
                Intrinsics.B("bindingContent");
                d2 = null;
            }
            LinearLayout linearLayout = d2.b;
            Intrinsics.i(linearLayout, "bottomContainer");
            linearLayout.setVisibility(0);
            for (final S2.f fVar : this.bottomFixedItemList) {
                LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.context);
                D d3 = this.bindingContent;
                if (d3 == null) {
                    Intrinsics.B("bindingContent");
                    d3 = null;
                }
                n nVarC = n.c(layoutInflaterFrom, d3.b, true);
                int iB = S2.b.b(this.context, j.l0, this.colorMode);
                TextView textView = nVarC.b;
                textView.setTextColor(iB);
                Context context = textView.getContext();
                Intrinsics.i(context, "getContext(...)");
                textView.setText(fVar.getName(context));
                if (fVar.g()) {
                    Drawable drawableB = v.a.b(this.context, fVar.getDrawableResId());
                    if (drawableB != null) {
                        drawableB.setTint(iB);
                    } else {
                        drawableB = null;
                    }
                    nVarC.b.setCompoundDrawablesWithIntrinsicBounds(drawableB, (Drawable) null, (Drawable) null, (Drawable) null);
                }
                int i2 = b.a[this.colorMode.ordinal()];
                if (i2 == 1) {
                    i = l.i;
                } else if (i2 == 2) {
                    i = l.j;
                } else {
                    if (i2 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    i = l.t;
                }
                nVarC.getRoot().setBackgroundResource(i);
                nVarC.getRoot().setOnClickListener(new View.OnClickListener() { // from class: zr.d
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        f.j(fVar, view);
                    }
                });
            }
        } else {
            D d4 = this.bindingContent;
            if (d4 == null) {
                Intrinsics.B("bindingContent");
                d4 = null;
            }
            LinearLayout linearLayout2 = d4.b;
            Intrinsics.i(linearLayout2, "bottomContainer");
            linearLayout2.setVisibility(8);
        }
        D d5 = this.bindingContent;
        if (d5 == null) {
            Intrinsics.B("bindingContent");
            d5 = null;
        }
        d5.c.setBackgroundColor(S2.b.b(this.context, j.w0, this.colorMode));
        if (this.colorMode == ColorMode.NightOnly) {
            D d6 = this.bindingContent;
            if (d6 == null) {
                Intrinsics.B("bindingContent");
                d6 = null;
            }
            d6.getRoot().setBorderColor(j.V1);
        }
        D d7 = this.bindingContent;
        if (d7 == null) {
            Intrinsics.B("bindingContent");
        } else {
            d = d7;
        }
        RecyclerView recyclerView = d.d;
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
        recyclerView.setAdapter(this.adapter);
    }

    public final void k() {
        PopupWindow popupWindow = this.popupWindow;
        if (popupWindow != null) {
            popupWindow.dismiss();
        }
    }

    public final int l() {
        float fE = wx0.b.e(this.context.getResources().getDisplayMetrics().heightPixels * 0.7f);
        D d = this.bindingContent;
        D d2 = null;
        if (d == null) {
            Intrinsics.B("bindingContent");
            d = null;
        }
        d.getRoot().measure(0, 0);
        D d3 = this.bindingContent;
        if (d3 == null) {
            Intrinsics.B("bindingContent");
        } else {
            d2 = d3;
        }
        int measuredHeight = d2.getRoot().getMeasuredHeight();
        return ((float) measuredHeight) > fE ? (int) fE : measuredHeight;
    }

    public final int m() {
        int dimensionPixelSize = this.context.getResources().getDimensionPixelSize(k.n);
        int dimensionPixelSize2 = this.context.getResources().getDimensionPixelSize(k.m);
        D d = this.bindingContent;
        if (d != null) {
            D d2 = null;
            if (d == null) {
                Intrinsics.B("bindingContent");
                d = null;
            }
            d.c.measure(0, 0);
            D d3 = this.bindingContent;
            if (d3 == null) {
                Intrinsics.B("bindingContent");
                d3 = null;
            }
            if (d3.c.getMeasuredWidth() != 0) {
                D d4 = this.bindingContent;
                if (d4 == null) {
                    Intrinsics.B("bindingContent");
                } else {
                    d2 = d4;
                }
                return kotlin.ranges.b.m(dimensionPixelSize2, kotlin.ranges.b.h(dimensionPixelSize, d2.c.getMeasuredWidth()));
            }
        }
        return dimensionPixelSize;
    }

    public final boolean n() {
        return !this.bottomFixedItemList.isEmpty();
    }

    public final boolean o() {
        PopupWindow popupWindow = this.popupWindow;
        if (popupWindow != null) {
            return popupWindow.isShowing();
        }
        return false;
    }

    public final void p() {
        if (o()) {
            k();
        }
    }

    public final void q() {
        if (this.useCustomAdapter) {
            throw new RuntimeException("You have custom adapter! Deny add item directly. Please Use a custom adapter!");
        }
    }

    public final f r(int mode) {
        this.mInputMethodMode = mode;
        return this;
    }

    public final f s(List<? extends S2.f> items) {
        Intrinsics.j(items, "items");
        q();
        this.menuList.clear();
        this.menuList.addAll(items);
        return this;
    }

    public final void t(final Function0<Unit> dismissListener) {
        Intrinsics.j(dismissListener, "dismissListener");
        PopupWindow popupWindow = this.popupWindow;
        if (popupWindow != null) {
            popupWindow.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: zr.e
                @Override // android.widget.PopupWindow.OnDismissListener
                public final void onDismiss() {
                    f.u(dismissListener, this);
                }
            });
        }
    }

    public void v(C3035a c3035a) {
        this.tdDebugOverlayDelegator = c3035a;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final f w(View anchorView, int xOffset, int yOffset) throws NoWhenBranchMatchedException {
        if (anchorView != null) {
            v(new C3035a(o0.a(anchorView)));
            i();
            final PopupWindow popupWindow = new PopupWindow(this.context);
            popupWindow.setInputMethodMode(this.mInputMethodMode);
            popupWindow.setElevation(this.colorMode == ColorMode.NightOnly ? 0.0f : this.context.getResources().getDimension(k.l));
            popupWindow.setBackgroundDrawable(D2.b.getDrawable(this.context, l.J));
            D d = this.bindingContent;
            D d2 = null;
            if (d == null) {
                Intrinsics.B("bindingContent");
                d = null;
            }
            RecyclerView.h adapter = d.d.getAdapter();
            i iVar = adapter instanceof i ? (i) adapter : null;
            if (iVar != null) {
                iVar.B(this.menuList);
                iVar.C(new Function1() { // from class: zr.a
                    public final Object invoke(Object obj) {
                        return f.y(this.C, (S2.f) obj);
                    }
                });
            }
            popupWindow.setWidth(m());
            popupWindow.setHeight(-2);
            D d3 = this.bindingContent;
            if (d3 == null) {
                Intrinsics.B("bindingContent");
            } else {
                d2 = d3;
            }
            popupWindow.setContentView(d2.getRoot());
            popupWindow.setFocusable(true);
            popupWindow.showAsDropDown(anchorView, g(anchorView, xOffset), h(anchorView, yOffset));
            popupWindow.getContentView().setOnTouchListener(new View.OnTouchListener() { // from class: zr.b
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    return f.z(popupWindow, this, view, motionEvent);
                }
            });
            popupWindow.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: zr.c
                @Override // android.widget.PopupWindow.OnDismissListener
                public final void onDismiss() {
                    f.A(this.C);
                }
            });
            this.popupWindow = popupWindow;
            Function1<Boolean, Unit> function1 = this.onShowStateChanged;
            if (function1 != null) {
                function1.invoke(Boolean.TRUE);
            }
        }
        return this;
    }

    public /* synthetic */ f(Context context, RecyclerView.h hVar, ColorMode colorMode, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : hVar, (i & 4) != 0 ? ColorMode.DayNight : colorMode, (i & 8) != 0 ? null : function1);
    }
}
