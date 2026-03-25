package Ar;

import Ar.a;
import Ar.m;
import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.imageview.ShapeableImageView;
import com.google.android.material.snackbar.BaseTransientBottomBar;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import nr.E;

/* JADX INFO: compiled from: TdTransientBottomBar.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u0000 %2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001&B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ!\u0010\u000e\u001a\u00020\u00002\b\b\u0001\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0012\u001a\u00020\u00002\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001b\u0010\"\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0014\u0010$\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u001e¨\u0006'"}, d2 = {"LAr/l;", "Lcom/google/android/material/snackbar/BaseTransientBottomBar;", "Landroid/view/ViewGroup;", "parent", "Lnr/E;", "content", "LV9/a;", "callback", "<init>", "(Landroid/view/ViewGroup;Lnr/E;LV9/a;)V", "", "resId", "Landroid/view/View$OnClickListener;", "listener", "r0", "(ILandroid/view/View$OnClickListener;)LAr/l;", "", "text", "s0", "(Ljava/lang/CharSequence;Landroid/view/View$OnClickListener;)LAr/l;", "LAr/m;", "thumbnail", "", "u0", "(LAr/m;)V", "Landroid/view/View;", "q0", "(LAr/m;)Landroid/view/View;", "H", "Lnr/E;", "I", "Lkotlin/Lazy;", "p0", "()I", "snackBarMaxWidth", "J", "maxInlineActionWidth", "K", "b", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class l extends BaseTransientBottomBar<l> {

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int L = 8;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    public final E content;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    public final Lazy snackBarMaxWidth;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    public final int maxInlineActionWidth;

    /* JADX INFO: compiled from: TdTransientBottomBar.kt */
    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\b\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0007¨\u0006\t"}, d2 = {"Ar/l$a", "LV9/a;", "", "delay", "duration", "", "a", "(II)V", "b", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a implements V9.a {
        public final /* synthetic */ E C;

        public a(E e) {
            this.C = e;
        }

        public void a(int delay, int duration) {
            this.C.c.setAlpha(0.0f);
            this.C.c.animate().alpha(1.0f).setStartDelay(delay).setDuration(duration).start();
        }

        public void b(int delay, int duration) {
            this.C.c.setAlpha(1.0f);
            this.C.c.animate().alpha(0.0f).setStartDelay(delay).setDuration(duration).start();
        }
    }

    /* JADX INFO: renamed from: Ar.l$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: TdTransientBottomBar.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ%\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"LAr/l$b;", "", "<init>", "()V", "Landroid/view/View;", "view", "", "text", "", "duration", "LAr/l;", "c", "(Landroid/view/View;Ljava/lang/CharSequence;I)LAr/l;", "textResId", "b", "(Landroid/view/View;II)LAr/l;", "Landroid/view/ViewGroup;", "a", "(Landroid/view/View;)Landroid/view/ViewGroup;", "viewGroup", "e", "(Landroid/view/ViewGroup;Ljava/lang/CharSequence;I)LAr/l;", "d", "(Landroid/view/ViewGroup;II)LAr/l;", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ViewGroup a(View view) {
            ViewGroup viewGroup = null;
            while (!(view instanceof CoordinatorLayout)) {
                if (view instanceof FrameLayout) {
                    if (((FrameLayout) view).getId() == 16908290) {
                        return (ViewGroup) view;
                    }
                    viewGroup = (ViewGroup) view;
                }
                if (view != null) {
                    Object parent = view.getParent();
                    view = parent instanceof View ? (View) parent : null;
                }
                if (view == null) {
                    return viewGroup;
                }
            }
            return (ViewGroup) view;
        }

        public final l b(View view, int textResId, int duration) {
            Intrinsics.j(view, "view");
            ViewGroup viewGroupA = a(view);
            if (viewGroupA != null) {
                return d(viewGroupA, textResId, duration);
            }
            throw new IllegalArgumentException("No suitable parent found from the given view. Please provide a valid view.");
        }

        public final l c(View view, CharSequence text, int duration) {
            Intrinsics.j(view, "view");
            Intrinsics.j(text, "text");
            ViewGroup viewGroupA = a(view);
            if (viewGroupA != null) {
                return e(viewGroupA, text, duration);
            }
            throw new IllegalArgumentException("No suitable parent found from the given view. Please provide a valid view.");
        }

        public final l d(ViewGroup viewGroup, int textResId, int duration) {
            E eC = E.c(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
            Intrinsics.i(eC, "inflate(...)");
            eC.d.setText(viewGroup.getContext().getString(textResId));
            l lVar = new l(viewGroup, eC, null, 4, null);
            lVar.a0(duration);
            return lVar;
        }

        public final l e(ViewGroup viewGroup, CharSequence text, int duration) {
            E eC = E.c(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
            Intrinsics.i(eC, "inflate(...)");
            eC.d.setText(text);
            l lVar = new l(viewGroup, eC, null, 4, null);
            lVar.a0(duration);
            return lVar;
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: View.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001JW\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"androidx/core/view/ViewKt$doOnNextLayout$1", "Landroid/view/View$OnLayoutChangeListener;", "Landroid/view/View;", "view", "", "left", "top", "right", "bottom", "oldLeft", "oldTop", "oldRight", "oldBottom", "", "onLayoutChange", "(Landroid/view/View;IIIIIIII)V", "core-ktx_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class c implements View.OnLayoutChangeListener {
        public c() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int left, int top, int right, int bottom, int oldLeft, int oldTop, int oldRight, int oldBottom) {
            view.removeOnLayoutChangeListener(this);
            AppCompatTextView appCompatTextView = l.this.content.b;
            Intrinsics.i(appCompatTextView, "btn");
            s50.h.h(appCompatTextView, (View) null, l.this.content.b.getLeft() - l.this.content.c.getLeft(), 14, 16, 14, 1, (Object) null);
        }
    }

    public /* synthetic */ l(ViewGroup viewGroup, E e, V9.a aVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(viewGroup, e, (i & 4) != 0 ? new a(e) : aVar);
    }

    public static final void t0(View.OnClickListener onClickListener, l lVar, View view) {
        onClickListener.onClick(view);
        lVar.B(1);
    }

    public static final int v0(l lVar) {
        return lVar.E().getResources().getDimensionPixelSize(S2.k.a);
    }

    public final int p0() {
        return ((Number) this.snackBarMaxWidth.getValue()).intValue();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final View q0(m thumbnail) throws NoWhenBranchMatchedException {
        if (!(thumbnail instanceof m.Image)) {
            if (!(thumbnail instanceof m.Profile)) {
                throw new NoWhenBranchMatchedException();
            }
            View profileView = ((m.Profile) thumbnail).getProfileView();
            profileView.setLayoutParams(new ViewGroup.LayoutParams((int) (Resources.getSystem().getDisplayMetrics().density * 32.0f), (int) (Resources.getSystem().getDisplayMetrics().density * 32.0f)));
            return profileView;
        }
        ShapeableImageView shapeableImageView = new ShapeableImageView(E());
        shapeableImageView.setLayoutParams(new ViewGroup.LayoutParams((int) (Resources.getSystem().getDisplayMetrics().density * 36.0f), (int) (Resources.getSystem().getDisplayMetrics().density * 36.0f)));
        shapeableImageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        shapeableImageView.setShapeAppearanceModel(shapeableImageView.getShapeAppearanceModel().v().q(0, Resources.getSystem().getDisplayMetrics().density * 6.0f).m());
        m.Image image = (m.Image) thumbnail;
        Ar.a imageType = image.getImageType();
        if (imageType instanceof a.DrawableImage) {
            shapeableImageView.setImageResource(((a.DrawableImage) image.getImageType()).getResId());
            return shapeableImageView;
        }
        if (imageType instanceof a.BitmapImage) {
            shapeableImageView.setImageBitmap(((a.BitmapImage) image.getImageType()).getBitmap());
            return shapeableImageView;
        }
        if (!(imageType instanceof a.URIImage)) {
            throw new NoWhenBranchMatchedException();
        }
        shapeableImageView.setImageURI(((a.URIImage) image.getImageType()).getUri());
        return shapeableImageView;
    }

    public final l r0(int resId, View.OnClickListener listener) {
        return s0(E().getText(resId), listener);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final l s0(CharSequence text, final View.OnClickListener listener) {
        if (TextUtils.isEmpty(text) || listener == null) {
            AppCompatTextView appCompatTextView = this.content.b;
            Intrinsics.i(appCompatTextView, "btn");
            appCompatTextView.setVisibility(8);
            this.content.b.setOnClickListener(null);
        } else {
            AppCompatTextView appCompatTextView2 = this.content.b;
            Intrinsics.i(appCompatTextView2, "btn");
            appCompatTextView2.setVisibility(0);
            AppCompatTextView appCompatTextView3 = this.content.b;
            Context contextE = E();
            Intrinsics.i(contextE, "getContext(...)");
            appCompatTextView3.setTypeface(Typeface.create(W40.d.c(contextE, 0, (Typeface) null, 3, (Object) null), 600, false));
            this.content.b.setText(text);
            this.content.b.setOnClickListener(new View.OnClickListener() { // from class: Ar.j
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    l.t0(listener, this, view);
                }
            });
        }
        androidx.constraintlayout.widget.d dVar = new androidx.constraintlayout.widget.d();
        dVar.p(this.content.c);
        this.content.b.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        if (this.content.b.getMeasuredWidth() < this.maxInlineActionWidth) {
            int i = S2.m.Q0;
            dVar.t(i, 3, 0, 3, (int) (Resources.getSystem().getDisplayMetrics().density * 10.0f));
            dVar.t(i, 4, 0, 4, (int) (Resources.getSystem().getDisplayMetrics().density * 10.0f));
            int i2 = S2.m.m;
            dVar.s(i, 7, i2, 6);
            dVar.t(i2, 6, i, 7, (int) (Resources.getSystem().getDisplayMetrics().density * 8.0f));
            dVar.s(i2, 3, i, 3);
            dVar.s(i2, 4, i, 4);
            AppCompatTextView appCompatTextView4 = this.content.b;
            Intrinsics.i(appCompatTextView4, "btn");
            s50.h.h(appCompatTextView4, (View) null, 16, 14, 16, 14, 1, (Object) null);
        } else {
            int i3 = S2.m.Q0;
            dVar.t(i3, 3, 0, 3, (int) (Resources.getSystem().getDisplayMetrics().density * 12.0f));
            dVar.n(i3, 4);
            dVar.s(i3, 7, 0, 7);
            int i4 = S2.m.m;
            dVar.n(i4, 6);
            dVar.t(i4, 3, i3, 4, (int) (Resources.getSystem().getDisplayMetrics().density * 12.0f));
            dVar.t(i4, 4, 0, 4, (int) (Resources.getSystem().getDisplayMetrics().density * 12.0f));
            AppCompatTextView appCompatTextView5 = this.content.b;
            Intrinsics.i(appCompatTextView5, "btn");
            if (!appCompatTextView5.isLaidOut() || appCompatTextView5.isLayoutRequested()) {
                appCompatTextView5.addOnLayoutChangeListener(new c());
            } else {
                AppCompatTextView appCompatTextView6 = this.content.b;
                Intrinsics.i(appCompatTextView6, "btn");
                s50.h.h(appCompatTextView6, (View) null, this.content.b.getLeft() - this.content.c.getLeft(), 14, 16, 14, 1, (Object) null);
            }
        }
        dVar.i(this.content.c);
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void u0(m thumbnail) throws NoWhenBranchMatchedException {
        Intrinsics.j(thumbnail, "thumbnail");
        this.content.c.setMinHeight((int) (Resources.getSystem().getDisplayMetrics().density * 60.0f));
        View viewQ0 = q0(thumbnail);
        viewQ0.setId(View.generateViewId());
        this.content.c.addView(viewQ0);
        androidx.constraintlayout.widget.d dVar = new androidx.constraintlayout.widget.d();
        dVar.p(this.content.c);
        dVar.s(viewQ0.getId(), 6, 0, 6);
        int id = viewQ0.getId();
        int i = S2.m.Q0;
        dVar.s(id, 3, i, 3);
        dVar.s(viewQ0.getId(), 4, i, 4);
        dVar.t(i, 6, viewQ0.getId(), 7, (int) (Resources.getSystem().getDisplayMetrics().density * 10.0f));
        dVar.i(this.content.c);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(ViewGroup viewGroup, E e, V9.a aVar) {
        int iC;
        super(viewGroup, e.getRoot(), aVar);
        Intrinsics.j(viewGroup, "parent");
        Intrinsics.j(e, "content");
        Intrinsics.j(aVar, "callback");
        this.content = e;
        this.snackBarMaxWidth = LazyKt__LazyJVMKt.b(new Function0() { // from class: Ar.k
            public final Object invoke() {
                return Integer.valueOf(l.v0(this.C));
            }
        });
        r50.i iVar = r50.i.a;
        Context contextE = E();
        Intrinsics.i(contextE, "getContext(...)");
        if (iVar.r(contextE)) {
            iC = r50.j.c(Integer.valueOf(p0() / 2), (int) (160 * Resources.getSystem().getDisplayMetrics().density));
        } else {
            Intrinsics.i(E(), "getContext(...)");
            iC = r50.j.c(Float.valueOf((iVar.j(r5) - (26 * Resources.getSystem().getDisplayMetrics().density)) / 2), (int) (212 * Resources.getSystem().getDisplayMetrics().density));
        }
        this.maxInlineActionWidth = iC;
        BaseTransientBottomBar.t tVar = ((BaseTransientBottomBar) this).i;
        tVar.setBackgroundColor(D2.b.getColor(tVar.getContext(), R.color.transparent));
        e.c.setMinHeight((int) (Resources.getSystem().getDisplayMetrics().density * 50.0f));
    }
}
