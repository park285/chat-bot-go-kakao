package com.kakao.talk.core.ui.widget;

import S2.i;
import S2.j;
import S2.p;
import S2.q;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.CompoundButton;
import com.kakao.talk.core.ui.widget.ColorMode;
import com.kakao.talk.core.ui.widget.TdSwitch;
import com.kakao.talk.core.ui.widget.a;
import h3.C3035a;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import ry0.AbstractC3096b;
import ry0.AbstractC3097c;
import z.d;

/* JADX INFO: compiled from: TdSwitch.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u001b\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\fH\u0014¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\fH\u0014¢\u0006\u0004\b\u0012\u0010\u0010R\u001a\u0010\u0018\u001a\u00020\u00138\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u001e\u001a\u00020\u00198\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010$\u001a\u00020\u001f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0018\u0010'\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006("}, d2 = {"Lcom/kakao/talk/core/ui/widget/TdSwitch;", "LL9/a;", "Lcom/kakao/talk/core/ui/widget/a;", "", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Landroid/widget/CompoundButton$OnCheckedChangeListener;", "listener", "", "setOnCheckedChangeListener", "(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V", "x", "()V", "onAttachedToWindow", "onDetachedFromWindow", "Lqr/b;", "b6", "Lqr/b;", "getColorModeDelegate", "()Lqr/b;", "colorModeDelegate", "Lqr/c;", "c6", "Lqr/c;", "getCustomThemeDelegate", "()Lqr/c;", "customThemeDelegate", "Lor/a;", "d6", "Lor/a;", "getTdDebugOverlayDelegator", "()Lor/a;", "tdDebugOverlayDelegator", "e6", "Landroid/widget/CompoundButton$OnCheckedChangeListener;", "checkedChangeListener", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SuppressLint({"CustomViewStyleable"})
public final class TdSwitch extends L9.a implements com.kakao.talk.core.ui.widget.a {

    /* JADX INFO: renamed from: b6, reason: from kotlin metadata */
    public final AbstractC3096b colorModeDelegate;

    /* JADX INFO: renamed from: c6, reason: from kotlin metadata */
    public final AbstractC3097c customThemeDelegate;

    /* JADX INFO: renamed from: d6, reason: from kotlin metadata */
    public final C3035a tdDebugOverlayDelegator;

    /* JADX INFO: renamed from: e6, reason: from kotlin metadata */
    public CompoundButton.OnCheckedChangeListener checkedChangeListener;

    /* JADX INFO: compiled from: TdSwitch.kt */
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

    /* JADX INFO: compiled from: TdSwitch.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/kakao/talk/core/ui/widget/TdSwitch$b", "Lqr/b;", "Lcom/kakao/talk/core/ui/widget/ColorMode;", "colorMode", "", "onColorModeUpdated", "(Lcom/kakao/talk/core/ui/widget/ColorMode;)V", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b extends AbstractC3096b {
        public b() {
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        @Override // ry0.AbstractC3096b
        public void onColorModeUpdated(ColorMode colorMode) throws NoWhenBranchMatchedException {
            Intrinsics.j(colorMode, "colorMode");
            TdSwitch.this.x();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public TdSwitch(Context context, AttributeSet attributeSet) throws NoWhenBranchMatchedException {
        super(new d(context, p.z0), attributeSet);
        Intrinsics.j(context, "context");
        this.colorModeDelegate = new b();
        this.customThemeDelegate = new c();
        this.tdDebugOverlayDelegator = new C3035a(null, 1, null);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{i.b});
        ColorMode.Companion companion = ColorMode.INSTANCE;
        ColorMode colorModeA = companion.a(typedArrayObtainStyledAttributes.getInt(0, ColorMode.DayNight.ordinal()));
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, q.v);
        y(colorModeA, companion.a(typedArrayObtainStyledAttributes2.getInt(q.w, colorModeA.ordinal())), false);
        getCustomThemeDelegate().setCustomThemeAllow(typedArrayObtainStyledAttributes2.getBoolean(q.x, true), false);
        typedArrayObtainStyledAttributes2.recycle();
        x();
        super/*android.widget.CompoundButton*/.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: qr.B
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                TdSwitch.w(this.a, compoundButton, z);
            }
        });
    }

    public static final void w(TdSwitch tdSwitch, CompoundButton compoundButton, boolean z) {
        Intrinsics.j(compoundButton, "buttonView");
        compoundButton.performHapticFeedback(6);
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener = tdSwitch.checkedChangeListener;
        if (onCheckedChangeListener != null) {
            onCheckedChangeListener.onCheckedChanged(compoundButton, z);
        }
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

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttachedToWindow() {
        super/*android.view.View*/.onAttachedToWindow();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onDetachedFromWindow() {
        super/*android.view.View*/.onDetachedFromWindow();
    }

    public void setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener listener) {
        this.checkedChangeListener = listener;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    public final void x() throws NoWhenBranchMatchedException {
        int i = a.a[getColorModeDelegate().getColorMode().ordinal()];
        if (i == 1) {
            setTrackTintList(D2.b.getColorStateList(getContext(), j.q0));
            setThumbTintList((ColorStateList) null);
            setTrackDecorationTintList(ColorStateList.valueOf(D2.b.getColor(getContext(), j.T)));
        } else if (i == 2) {
            setTrackTintList(D2.b.getColorStateList(getContext(), j.f1));
            setThumbTintList((ColorStateList) null);
            setTrackDecorationTintList(ColorStateList.valueOf(D2.b.getColor(getContext(), j.G0)));
        } else {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            setTrackTintList(D2.b.getColorStateList(getContext(), j.S1));
            setThumbTintList((ColorStateList) null);
            setTrackDecorationTintList(ColorStateList.valueOf(D2.b.getColor(getContext(), j.t1)));
        }
    }

    public void y(ColorMode colorMode, ColorMode colorMode2, boolean z) {
        a.C0284a.b(this, colorMode, colorMode2, z);
    }

    /* JADX INFO: compiled from: TdSwitch.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/kakao/talk/core/ui/widget/TdSwitch$c", "Lqr/c;", "", "isAllowed", "", "onUpdated", "(Z)V", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c extends AbstractC3097c {
        @Override // ry0.AbstractC3097c
        public void onUpdated(boolean isAllowed) {
        }
    }
}
