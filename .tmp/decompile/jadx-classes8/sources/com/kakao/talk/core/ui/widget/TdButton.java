package com.kakao.talk.core.ui.widget;

import IZ.a2;
import S2.i;
import S2.j;
import S2.p;
import S2.q;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import com.google.android.material.button.MaterialButton;
import com.kakao.talk.core.ui.widget.ColorMode;
import com.kakao.talk.core.ui.widget.TdButton;
import com.kakao.talk.core.ui.widget.a;
import h3.C3035a;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ry0.AbstractC3096b;
import ry0.AbstractC3097c;
import u9.c;
import u9.l;
import z.d;

/* JADX INFO: compiled from: TdButton.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b'\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u00019B1\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\b¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\b¢\u0006\u0004\b\u0012\u0010\u0010J\u000f\u0010\u0013\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0015\u0010\u0014J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001a\u001a\u00020\u000e2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u000eH&¢\u0006\u0004\b \u0010\u0014R\u001a\u0010&\u001a\u00020!8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u001a\u0010,\u001a\u00020'8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u001a\u00102\u001a\u00020-8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u001b\u00108\u001a\u0002038DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107¨\u0006:"}, d2 = {"Lcom/kakao/talk/core/ui/widget/TdButton;", "Lcom/google/android/material/button/MaterialButton;", "Lcom/kakao/talk/core/ui/widget/a;", "", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "resId", "", "setTextAppearance", "(I)V", "lines", "setLines", "onAttachedToWindow", "()V", "onDetachedFromWindow", "Landroid/os/Parcelable;", "onSaveInstanceState", "()Landroid/os/Parcelable;", "state", "onRestoreInstanceState", "(Landroid/os/Parcelable;)V", "Lcom/kakao/talk/core/ui/widget/ColorMode;", "colorMode", "setColorMode", "(Lcom/kakao/talk/core/ui/widget/ColorMode;)V", "k", "Lqr/b;", "W", "Lqr/b;", "getColorModeDelegate", "()Lqr/b;", "colorModeDelegate", "Lqr/c;", "V0", "Lqr/c;", "getCustomThemeDelegate", "()Lqr/c;", "customThemeDelegate", "Lor/a;", "i1", "Lor/a;", "getTdDebugOverlayDelegator", "()Lor/a;", "tdDebugOverlayDelegator", "LIZ/a2;", "x1", "Lkotlin/Lazy;", "getThemeManager", "()LIZ/a2;", "themeManager", "TdButtonSavedState", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SuppressLint({"CustomViewStyleable"})
public abstract class TdButton extends MaterialButton implements com.kakao.talk.core.ui.widget.a {

    /* JADX INFO: renamed from: V0, reason: from kotlin metadata */
    public final AbstractC3097c customThemeDelegate;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    public final AbstractC3096b colorModeDelegate;

    /* JADX INFO: renamed from: i1, reason: from kotlin metadata */
    public final C3035a tdDebugOverlayDelegator;

    /* JADX INFO: renamed from: x1, reason: from kotlin metadata */
    public final Lazy themeManager;

    /* JADX INFO: compiled from: TdButton.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0011\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/kakao/talk/core/ui/widget/TdButton$TdButtonSavedState;", "Landroid/view/View$BaseSavedState;", "Landroid/os/Parcelable;", "state", "Lcom/kakao/talk/core/ui/widget/ColorMode;", "colorMode", "<init>", "(Landroid/os/Parcelable;Lcom/kakao/talk/core/ui/widget/ColorMode;)V", "Landroid/os/Parcel;", "dest", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "C", "Landroid/os/Parcelable;", "getState", "()Landroid/os/Parcelable;", "D", "Lcom/kakao/talk/core/ui/widget/ColorMode;", "a", "()Lcom/kakao/talk/core/ui/widget/ColorMode;", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static class TdButtonSavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<TdButtonSavedState> CREATOR = new a();

        /* JADX INFO: renamed from: C, reason: from kotlin metadata */
        public final Parcelable state;

        /* JADX INFO: renamed from: D, reason: from kotlin metadata */
        public final ColorMode colorMode;

        /* JADX INFO: compiled from: TdButton.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a implements Parcelable.Creator<TdButtonSavedState> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final TdButtonSavedState createFromParcel(Parcel parcel) {
                Intrinsics.j(parcel, "parcel");
                return new TdButtonSavedState(parcel.readParcelable(TdButtonSavedState.class.getClassLoader()), ColorMode.CREATOR.createFromParcel(parcel));
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final TdButtonSavedState[] newArray(int i) {
                return new TdButtonSavedState[i];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TdButtonSavedState(Parcelable parcelable, ColorMode colorMode) {
            super(parcelable);
            Intrinsics.j(colorMode, "colorMode");
            this.state = parcelable;
            this.colorMode = colorMode;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final ColorMode getColorMode() {
            return this.colorMode;
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            Intrinsics.j(dest, "dest");
            dest.writeParcelable(this.state, flags);
            this.colorMode.writeToParcel(dest, flags);
        }
    }

    /* JADX INFO: compiled from: TdButton.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/kakao/talk/core/ui/widget/TdButton$a", "Lqr/b;", "Lcom/kakao/talk/core/ui/widget/ColorMode;", "colorMode", "", "onColorModeUpdated", "(Lcom/kakao/talk/core/ui/widget/ColorMode;)V", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a extends AbstractC3096b {
        public a() {
        }

        @Override // ry0.AbstractC3096b
        public void onColorModeUpdated(ColorMode colorMode) {
            Intrinsics.j(colorMode, "colorMode");
            TdButton.this.k();
        }
    }

    /* JADX INFO: compiled from: TdButton.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/kakao/talk/core/ui/widget/TdButton$b", "Lqr/c;", "", "isAllowed", "", "onUpdated", "(Z)V", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b extends AbstractC3097c {
        public b() {
        }

        @Override // ry0.AbstractC3097c
        public void onUpdated(boolean isAllowed) {
            TdButton.this.k();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TdButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.j(context, "context");
    }

    public static final a2 n() {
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

    public final a2 getThemeManager() {
        return (a2) this.themeManager.getValue();
    }

    public abstract void k();

    public boolean l(Context context, a2 a2Var) {
        return a.C0284a.a(this, context, a2Var);
    }

    public void m(ColorMode colorMode, ColorMode colorMode2, boolean z) {
        a.C0284a.b(this, colorMode, colorMode2, z);
    }

    public void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onDetachedFromWindow() {
        super/*android.view.View*/.onDetachedFromWindow();
    }

    public void onRestoreInstanceState(Parcelable state) {
        if (!(state instanceof TdButtonSavedState)) {
            super.onRestoreInstanceState(state);
            return;
        }
        TdButtonSavedState tdButtonSavedState = (TdButtonSavedState) state;
        super.onRestoreInstanceState(tdButtonSavedState.getSuperState());
        AbstractC3096b.updateColorMode$default(getColorModeDelegate(), tdButtonSavedState.getColorMode(), false, 2, null);
    }

    public Parcelable onSaveInstanceState() {
        return new TdButtonSavedState(super.onSaveInstanceState(), getColorModeDelegate().getColorMode());
    }

    public final void setColorMode(ColorMode colorMode) {
        Intrinsics.j(colorMode, "colorMode");
        AbstractC3096b.updateColorMode$default(getColorModeDelegate(), colorMode, false, 2, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setLines(int lines) {
        super/*android.widget.TextView*/.setLines(lines);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setTextAppearance(int resId) {
        super/*android.widget.TextView*/.setTextAppearance(resId);
    }

    public /* synthetic */ TdButton(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? c.B : i, (i3 & 8) != 0 ? l.h : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public TdButton(Context context, AttributeSet attributeSet, int i, int i2) {
        super(new d(context, i2), attributeSet, i);
        Intrinsics.j(context, "context");
        this.colorModeDelegate = new a();
        this.customThemeDelegate = new b();
        this.tdDebugOverlayDelegator = new C3035a(null, 1, null);
        this.themeManager = LazyKt__LazyJVMKt.b(new Function0() { // from class: qr.g
            public final Object invoke() {
                return TdButton.n();
            }
        });
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{i.b});
        ColorMode.Companion companion = ColorMode.INSTANCE;
        ColorMode colorModeA = companion.a(typedArrayObtainStyledAttributes.getInt(0, ColorMode.DayNight.ordinal()));
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, q.v, i, i2);
        m(colorModeA, companion.a(typedArrayObtainStyledAttributes2.getInt(q.w, colorModeA.ordinal())), false);
        getCustomThemeDelegate().setCustomThemeAllow(typedArrayObtainStyledAttributes2.getBoolean(q.x, true), false);
        typedArrayObtainStyledAttributes2.recycle();
        setLines(1);
        setEllipsize(TextUtils.TruncateAt.END);
        setInsetTop(0);
        setInsetBottom(0);
        setStateListAnimator(null);
        setIncludeFontPadding(false);
        setMinHeight(0);
        setMinimumHeight(0);
        setMinWidth(0);
        setMinimumWidth(0);
        setElevation(0.0f);
        setIconGravity(2);
        setRippleColor(ColorStateList.valueOf(context.getColor(j.G0)));
        setTextAppearance(p.c);
    }
}
