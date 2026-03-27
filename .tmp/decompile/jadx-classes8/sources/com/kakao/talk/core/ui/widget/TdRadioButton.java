package com.kakao.talk.core.ui.widget;

import IZ.a2;
import S2.j;
import S2.l;
import S2.m;
import S2.q;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import android.widget.CompoundButton;
import androidx.appcompat.widget.AppCompatRadioButton;
import androidx.lifecycle.B;
import com.kakao.talk.activity.i;
import com.kakao.talk.core.ui.widget.ColorMode;
import com.kakao.talk.core.ui.widget.TdRadioButton;
import com.kakao.talk.core.ui.widget.a;
import h3.C3035a;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ry0.AbstractC3096b;
import ry0.AbstractC3097c;
import ry0.C3118x;

/* JADX INFO: compiled from: TdRadioButton.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000}\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006*\u00014\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u001d\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\fJ\u0011\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0011\u001a\u00020\n*\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0013\u0010\u0013\u001a\u00020\n*\u00020\u000eH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0013\u0010\u0016\u001a\u00020\n*\u00020\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\nH\u0014¢\u0006\u0004\b\u001b\u0010\fJ\u000f\u0010\u001c\u001a\u00020\nH\u0014¢\u0006\u0004\b\u001c\u0010\fJ\u0019\u0010\u001f\u001a\u00020\n2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J\r\u0010!\u001a\u00020\n¢\u0006\u0004\b!\u0010\fJ\u0017\u0010$\u001a\u00020\n2\u0006\u0010#\u001a\u00020\"H\u0014¢\u0006\u0004\b$\u0010%J\u0015\u0010(\u001a\u00020\n2\u0006\u0010'\u001a\u00020&¢\u0006\u0004\b(\u0010)R\u001b\u0010/\u001a\u00020*8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u0016\u00102\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u0010'\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00101R\u0014\u00107\u001a\u0002048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0018\u0010:\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u001a\u0010@\u001a\u00020;8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?R\u001a\u0010F\u001a\u00020A8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bD\u0010ER\u001a\u0010L\u001a\u00020G8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010K¨\u0006M"}, d2 = {"Lcom/kakao/talk/core/ui/widget/TdRadioButton;", "Landroidx/appcompat/widget/AppCompatRadioButton;", "Lcom/kakao/talk/core/ui/widget/a;", "", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "i", "()V", "k", "Landroid/graphics/drawable/Drawable;", "m", "()Landroid/graphics/drawable/Drawable;", "j", "(Landroid/graphics/drawable/Drawable;Landroid/content/Context;)V", "l", "(Landroid/graphics/drawable/Drawable;)V", "Landroid/graphics/drawable/LayerDrawable;", "o", "(Landroid/graphics/drawable/LayerDrawable;)V", "", "getOutlineRatio", "()F", "onAttachedToWindow", "onDetachedFromWindow", "Landroid/widget/CompoundButton$OnCheckedChangeListener;", "listener", "setOnCheckedChangeListener", "(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V", "h", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "", "hapticFeedbackEnabled", "setSwipeHapticFeedback", "(Z)V", "LIZ/a2;", "G", "Lkotlin/Lazy;", "getThemeManager", "()LIZ/a2;", "themeManager", "H", "Z", "isTranslucentBackground", "I", "com/kakao/talk/core/ui/widget/TdRadioButton$b", "J", "Lcom/kakao/talk/core/ui/widget/TdRadioButton$b;", "checkedChangeListenerForHaptic", "K", "Landroid/widget/CompoundButton$OnCheckedChangeListener;", "checkedChangeListener", "Lqr/b;", "L", "Lqr/b;", "getColorModeDelegate", "()Lqr/b;", "colorModeDelegate", "Lqr/c;", "M", "Lqr/c;", "getCustomThemeDelegate", "()Lqr/c;", "customThemeDelegate", "Lor/a;", "N", "Lor/a;", "getTdDebugOverlayDelegator", "()Lor/a;", "tdDebugOverlayDelegator", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SuppressLint({"CustomViewStyleable"})
@SourceDebugExtension
public final class TdRadioButton extends AppCompatRadioButton implements com.kakao.talk.core.ui.widget.a {

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    public final Lazy themeManager;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    public boolean isTranslucentBackground;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    public boolean hapticFeedbackEnabled;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    public final b checkedChangeListenerForHaptic;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    public CompoundButton.OnCheckedChangeListener checkedChangeListener;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    public final AbstractC3096b colorModeDelegate;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    public final AbstractC3097c customThemeDelegate;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    public final C3035a tdDebugOverlayDelegator;

    /* JADX INFO: compiled from: TdRadioButton.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class a {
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

    /* JADX INFO: compiled from: TdRadioButton.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/kakao/talk/core/ui/widget/TdRadioButton$b", "Landroid/widget/CompoundButton$OnCheckedChangeListener;", "Landroid/widget/CompoundButton;", "buttonView", "", "isChecked", "", "onCheckedChanged", "(Landroid/widget/CompoundButton;Z)V", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b implements CompoundButton.OnCheckedChangeListener {
        public b() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            Intrinsics.j(buttonView, "buttonView");
            if (isChecked) {
                buttonView.performHapticFeedback(6);
            }
            CompoundButton.OnCheckedChangeListener onCheckedChangeListener = TdRadioButton.this.checkedChangeListener;
            if (onCheckedChangeListener != null) {
                onCheckedChangeListener.onCheckedChanged(buttonView, isChecked);
            }
        }
    }

    /* JADX INFO: compiled from: TdRadioButton.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/kakao/talk/core/ui/widget/TdRadioButton$c", "Lqr/b;", "Lcom/kakao/talk/core/ui/widget/ColorMode;", "colorMode", "", "onColorModeUpdated", "(Lcom/kakao/talk/core/ui/widget/ColorMode;)V", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c extends AbstractC3096b {
        public c() {
        }

        @Override // ry0.AbstractC3096b
        public void onColorModeUpdated(ColorMode colorMode) {
            Intrinsics.j(colorMode, "colorMode");
            TdRadioButton.this.h();
        }
    }

    /* JADX INFO: compiled from: TdRadioButton.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/kakao/talk/core/ui/widget/TdRadioButton$d", "Lqr/c;", "", "isAllowed", "", "onUpdated", "(Z)V", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class d extends AbstractC3097c {
        public final /* synthetic */ Context b;

        public d(Context context) {
            this.b = context;
        }

        @Override // ry0.AbstractC3097c
        public void onUpdated(boolean isAllowed) {
            if (isAllowed) {
                TdRadioButton tdRadioButton = TdRadioButton.this;
                if (tdRadioButton.n(this.b, tdRadioButton.getThemeManager())) {
                    TdRadioButton.this.i();
                    return;
                }
            }
            TdRadioButton.this.k();
        }
    }

    public /* synthetic */ TdRadioButton(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    public static final void c(TdRadioButton tdRadioButton, Context context) {
        tdRadioButton.h();
        if (tdRadioButton.getCustomThemeDelegate().getIsCustomThemeAllowed() && tdRadioButton.n(context, tdRadioButton.getThemeManager())) {
            tdRadioButton.i();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final float getOutlineRatio() {
        return kotlin.ranges.b.m(getLayoutParams().width, getLayoutParams().height) / 20.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final a2 getThemeManager() {
        return (a2) this.themeManager.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void i() {
        Drawable buttonDrawable = getButtonDrawable();
        StateListDrawable stateListDrawable = buttonDrawable instanceof StateListDrawable ? (StateListDrawable) buttonDrawable : null;
        if (stateListDrawable != null) {
            for (int[] iArr : C3118x.b()) {
                Drawable stateDrawable = stateListDrawable.getStateDrawable(stateListDrawable.findStateDrawableIndex(iArr));
                if (stateDrawable != null) {
                    Context context = getContext();
                    Intrinsics.i(context, "getContext(...)");
                    j(stateDrawable, context);
                }
            }
        }
    }

    private final void j(Drawable drawable, Context context) {
        Context context2;
        Drawable drawableFindDrawableByLayerId;
        Drawable drawableFindDrawableByLayerId2;
        Drawable drawableFindDrawableByLayerId3;
        Drawable drawableFindDrawableByLayerId4;
        Drawable drawableFindDrawableByLayerId5;
        boolean z = drawable instanceof LayerDrawable;
        LayerDrawable layerDrawable = z ? (LayerDrawable) drawable : null;
        if (layerDrawable == null || (drawableFindDrawableByLayerId5 = layerDrawable.findDrawableByLayerId(m.e)) == null) {
            context2 = context;
        } else {
            context2 = context;
            H2.a.r(drawableFindDrawableByLayerId5).setTint(a2.B(getThemeManager(), context2, m00.b.i, 0, (i.a) null, 12, (Object) null));
        }
        LayerDrawable layerDrawable2 = z ? (LayerDrawable) drawable : null;
        if (layerDrawable2 != null && (drawableFindDrawableByLayerId4 = layerDrawable2.findDrawableByLayerId(m.g)) != null) {
            H2.a.r(drawableFindDrawableByLayerId4).setTint(D2.b.getColor(context2, j.B2));
        }
        LayerDrawable layerDrawable3 = z ? (LayerDrawable) drawable : null;
        if (layerDrawable3 != null && (drawableFindDrawableByLayerId3 = layerDrawable3.findDrawableByLayerId(m.A0)) != null) {
            H2.a.r(drawableFindDrawableByLayerId3).setTint(a2.B(getThemeManager(), context2, m00.b.c, 0, (i.a) null, 12, (Object) null));
        }
        LayerDrawable layerDrawable4 = z ? (LayerDrawable) drawable : null;
        if (layerDrawable4 != null && (drawableFindDrawableByLayerId2 = layerDrawable4.findDrawableByLayerId(m.F1)) != null) {
            H2.a.r(drawableFindDrawableByLayerId2).setTint(D2.b.getColor(context2, j.B2));
        }
        LayerDrawable layerDrawable5 = z ? (LayerDrawable) drawable : null;
        if (layerDrawable5 == null || (drawableFindDrawableByLayerId = layerDrawable5.findDrawableByLayerId(m.G1)) == null) {
            return;
        }
        H2.a.r(drawableFindDrawableByLayerId).setTint(a2.B(getThemeManager(), context2, m00.b.i, 0, (i.a) null, 12, (Object) null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void k() {
        Drawable buttonDrawable = getButtonDrawable();
        StateListDrawable stateListDrawable = buttonDrawable instanceof StateListDrawable ? (StateListDrawable) buttonDrawable : null;
        if (stateListDrawable != null) {
            for (int[] iArr : C3118x.b()) {
                Drawable stateDrawable = stateListDrawable.getStateDrawable(stateListDrawable.findStateDrawableIndex(iArr));
                if (stateDrawable != null) {
                    l(stateDrawable);
                }
            }
        }
    }

    private final void l(Drawable drawable) {
        Drawable drawableFindDrawableByLayerId;
        Drawable drawableFindDrawableByLayerId2;
        Drawable drawableFindDrawableByLayerId3;
        Drawable drawableFindDrawableByLayerId4;
        Drawable drawableFindDrawableByLayerId5;
        boolean z = drawable instanceof LayerDrawable;
        LayerDrawable layerDrawable = z ? (LayerDrawable) drawable : null;
        if (layerDrawable != null && (drawableFindDrawableByLayerId5 = layerDrawable.findDrawableByLayerId(m.e)) != null) {
            H2.a.r(drawableFindDrawableByLayerId5).setTintList(null);
        }
        LayerDrawable layerDrawable2 = z ? (LayerDrawable) drawable : null;
        if (layerDrawable2 != null && (drawableFindDrawableByLayerId4 = layerDrawable2.findDrawableByLayerId(m.g)) != null) {
            H2.a.r(drawableFindDrawableByLayerId4).setTintList(null);
        }
        LayerDrawable layerDrawable3 = z ? (LayerDrawable) drawable : null;
        if (layerDrawable3 != null && (drawableFindDrawableByLayerId3 = layerDrawable3.findDrawableByLayerId(m.A0)) != null) {
            H2.a.r(drawableFindDrawableByLayerId3).setTintList(null);
        }
        LayerDrawable layerDrawable4 = z ? (LayerDrawable) drawable : null;
        if (layerDrawable4 != null && (drawableFindDrawableByLayerId2 = layerDrawable4.findDrawableByLayerId(m.F1)) != null) {
            H2.a.r(drawableFindDrawableByLayerId2).setTintList(null);
        }
        LayerDrawable layerDrawable5 = z ? (LayerDrawable) drawable : null;
        if (layerDrawable5 == null || (drawableFindDrawableByLayerId = layerDrawable5.findDrawableByLayerId(m.G1)) == null) {
            return;
        }
        H2.a.r(drawableFindDrawableByLayerId).setTintList(null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    private final Drawable m() throws NoWhenBranchMatchedException {
        Drawable drawable;
        if (this.isTranslucentBackground) {
            int i = a.a[getColorModeDelegate().getColorMode().ordinal()];
            if (i == 1) {
                drawable = D2.b.getDrawable(getContext(), l.G);
            } else if (i == 2) {
                drawable = D2.b.getDrawable(getContext(), l.H);
            } else {
                if (i != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                drawable = D2.b.getDrawable(getContext(), l.I);
            }
        } else {
            int i2 = a.a[getColorModeDelegate().getColorMode().ordinal()];
            if (i2 == 1) {
                drawable = D2.b.getDrawable(getContext(), l.D);
            } else if (i2 == 2) {
                drawable = D2.b.getDrawable(getContext(), l.E);
            } else {
                if (i2 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                drawable = D2.b.getDrawable(getContext(), l.F);
            }
        }
        if (drawable == null) {
            return null;
        }
        StateListDrawable stateListDrawable = drawable instanceof StateListDrawable ? (StateListDrawable) drawable : null;
        if (stateListDrawable != null) {
            for (int[] iArr : C3118x.b()) {
                Drawable stateDrawable = stateListDrawable.getStateDrawable(stateListDrawable.findStateDrawableIndex(iArr));
                LayerDrawable layerDrawable = stateDrawable instanceof LayerDrawable ? (LayerDrawable) stateDrawable : null;
                if (layerDrawable != null) {
                    o(layerDrawable);
                    if (this.isTranslucentBackground) {
                        Context context = getContext();
                        Intrinsics.i(context, "getContext(...)");
                        C3118x.a(layerDrawable, context, m.G1, j.m0, getColorModeDelegate().getColorMode(), 107);
                    }
                }
            }
        }
        return drawable;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void o(LayerDrawable layerDrawable) {
        int iM = kotlin.ranges.b.m(getLayoutParams().width, getLayoutParams().height);
        if (iM <= 0) {
            iM = (int) (20 * Resources.getSystem().getDisplayMetrics().density);
        }
        int iFindIndexByLayerId = layerDrawable.findIndexByLayerId(m.e);
        int i = m.g;
        int iFindIndexByLayerId2 = layerDrawable.findIndexByLayerId(i);
        int iFindIndexByLayerId3 = layerDrawable.findIndexByLayerId(m.x);
        int iFindIndexByLayerId4 = layerDrawable.findIndexByLayerId(m.G1);
        int iFindIndexByLayerId5 = layerDrawable.findIndexByLayerId(m.F1);
        if (iFindIndexByLayerId >= 0) {
            layerDrawable.setLayerSize(iFindIndexByLayerId, iM, iM);
        }
        if (iFindIndexByLayerId2 >= 0) {
            layerDrawable.setLayerSize(iFindIndexByLayerId2, iM, iM);
            Drawable drawableFindDrawableByLayerId = layerDrawable.findDrawableByLayerId(i);
            GradientDrawable gradientDrawable = drawableFindDrawableByLayerId instanceof GradientDrawable ? (GradientDrawable) drawableFindDrawableByLayerId : null;
            if (gradientDrawable != null) {
                gradientDrawable.setStroke((int) getOutlineRatio(), D2.b.getColor(getContext(), j.C0));
            }
        }
        if (iFindIndexByLayerId3 >= 0) {
            layerDrawable.setLayerSize(iFindIndexByLayerId3, iM, iM);
        }
        if (iFindIndexByLayerId4 >= 0) {
            layerDrawable.setLayerSize(iFindIndexByLayerId4, iM, iM);
            Drawable drawableFindDrawableByLayerId2 = layerDrawable.findDrawableByLayerId(i);
            GradientDrawable gradientDrawable2 = drawableFindDrawableByLayerId2 instanceof GradientDrawable ? (GradientDrawable) drawableFindDrawableByLayerId2 : null;
            if (gradientDrawable2 != null) {
                gradientDrawable2.setStroke((int) (((float) 1.5d) * Resources.getSystem().getDisplayMetrics().density * getOutlineRatio()), D2.b.getColor(getContext(), j.e0));
            }
        }
        if (iFindIndexByLayerId5 >= 0) {
            layerDrawable.setLayerSize(iFindIndexByLayerId5, iM, iM);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final a2 q() {
        return a2.m.c();
    }

    @Override // com.kakao.talk.core.ui.widget.a
    public AbstractC3096b getColorModeDelegate() {
        return this.colorModeDelegate;
    }

    public AbstractC3097c getCustomThemeDelegate() {
        return this.customThemeDelegate;
    }

    public C3035a getTdDebugOverlayDelegator() {
        return this.tdDebugOverlayDelegator;
    }

    public final void h() {
        setButtonDrawable(m());
    }

    public boolean n(Context context, a2 a2Var) {
        return a.C0284a.a(this, context, a2Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttachedToWindow() {
        super/*android.view.View*/.onAttachedToWindow();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onDetachedFromWindow() {
        super/*android.view.View*/.onDetachedFromWindow();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onDraw(Canvas canvas) {
        Intrinsics.j(canvas, "canvas");
        super/*android.view.View*/.onDraw(canvas);
        Drawable buttonDrawable = getButtonDrawable();
        if (buttonDrawable != null) {
            buttonDrawable.setAlpha(isEnabled() ? 255 : 102);
        }
    }

    public void p(ColorMode colorMode, ColorMode colorMode2, boolean z) {
        a.C0284a.b(this, colorMode, colorMode2, z);
    }

    public void setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener listener) {
        this.checkedChangeListener = listener;
    }

    public final void setSwipeHapticFeedback(boolean hapticFeedbackEnabled) {
        this.hapticFeedbackEnabled = hapticFeedbackEnabled;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public TdRadioButton(final Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.j(context, "context");
        this.themeManager = LazyKt__LazyJVMKt.b(new Function0() { // from class: qr.y
            public final Object invoke() {
                return TdRadioButton.q();
            }
        });
        this.hapticFeedbackEnabled = true;
        b bVar = new b();
        this.checkedChangeListenerForHaptic = bVar;
        this.colorModeDelegate = new c();
        this.customThemeDelegate = new d(context);
        B b2 = null;
        this.tdDebugOverlayDelegator = new C3035a(b2, 1, b2);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{S2.i.b});
        ColorMode.Companion companion = ColorMode.INSTANCE;
        ColorMode colorModeA = companion.a(typedArrayObtainStyledAttributes.getInt(0, ColorMode.DayNight.ordinal()));
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, q.v);
        p(colorModeA, companion.a(typedArrayObtainStyledAttributes2.getInt(q.w, colorModeA.ordinal())), false);
        getCustomThemeDelegate().setCustomThemeAllow(typedArrayObtainStyledAttributes2.getBoolean(q.x, true), false);
        typedArrayObtainStyledAttributes2.recycle();
        TypedArray typedArrayObtainStyledAttributes3 = context.obtainStyledAttributes(attributeSet, q.h0);
        this.isTranslucentBackground = typedArrayObtainStyledAttributes3.getBoolean(q.i0, false);
        typedArrayObtainStyledAttributes3.recycle();
        if (isInEditMode()) {
            h();
        } else {
            post(new Runnable() { // from class: qr.z
                @Override // java.lang.Runnable
                public final void run() {
                    TdRadioButton.c(this.C, context);
                }
            });
        }
        super/*android.widget.CompoundButton*/.setOnCheckedChangeListener(bVar);
    }
}
