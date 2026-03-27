package com.kakao.talk.core.ui.widget.dialog.picker;

import R40.e;
import S2.o;
import S2.p;
import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.StateListDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.text.SpannableString;
import android.text.style.StyleSpan;
import android.text.style.TextAppearanceSpan;
import androidx.appcompat.widget.AppCompatCheckedTextView;
import com.kakao.talk.core.ui.widget.dialog.picker.TalkCalendarView;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: TalkDayView.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0007\u0018\u0000 Q2\u00020\u0001:\u0001 B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ%\u0010\u0010\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J7\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001d\u0010\nJ\u001f\u0010 \u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u001f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\bH\u0002¢\u0006\u0004\b\"\u0010\nR\u0016\u0010%\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010'\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010$R\u0014\u0010)\u001a\u00020\r8\u0002X\u0082D¢\u0006\u0006\n\u0004\b(\u0010$R\u0016\u0010+\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010$R\u001c\u0010\f\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\f\n\u0004\b,\u0010(\u0012\u0004\b-\u0010\nR(\u00104\u001a\u0004\u0018\u00010.2\b\u0010/\u001a\u0004\u0018\u00010.8\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b0\u00101\"\u0004\b2\u00103R(\u00107\u001a\u0004\u0018\u00010.2\b\u0010/\u001a\u0004\u0018\u00010.8\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b5\u00101\"\u0004\b6\u00103R\u0018\u00109\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00101R*\u0010?\u001a\u00020\u000b2\u0006\u0010/\u001a\u00020\u000b8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b:\u0010(\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\u0014\u0010A\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010(R\u0014\u0010E\u001a\u00020B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\u0014\u0010G\u001a\u00020B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010DR\u0014\u0010I\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010(R*\u0010P\u001a\u00020\u00042\u0006\u0010/\u001a\u00020\u00048\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010O¨\u0006R"}, d2 = {"Lcom/kakao/talk/core/ui/widget/dialog/picker/c;", "Landroidx/appcompat/widget/AppCompatCheckedTextView;", "Landroid/content/Context;", "context", "LR40/e;", "day", "<init>", "(Landroid/content/Context;LR40/e;)V", "", "e", "()V", "", "showOtherDates", "", "inRange", "inMonth", "d", "(IZZ)V", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "changed", "left", "top", "right", "bottom", "onLayout", "(ZIIII)V", "b", "width", "height", "a", "(II)V", "c", "G", "Z", "isInRange", "H", "isInMonth", "I", "isDecoratedDisabled", "J", "isToday", "K", "getShowOtherDates$annotations", "Landroid/graphics/drawable/Drawable;", "value", "L", "Landroid/graphics/drawable/Drawable;", "setSelectionDrawable", "(Landroid/graphics/drawable/Drawable;)V", "selectionDrawable", "M", "setCustomBackground", "customBackground", "N", "mCircleDrawable", "O", "getSelectionColor", "()I", "setSelectionColor", "(I)V", "selectionColor", "P", "fadeTime", "Landroid/graphics/Rect;", "Q", "Landroid/graphics/Rect;", "circleDrawableRect", "R", "tempRect", "S", "circleDrawablePadding", "T", "LR40/e;", "getDate", "()LR40/e;", "setDate", "(LR40/e;)V", "date", "U", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SuppressLint({"ViewConstructor"})
@SourceDebugExtension
public final class c extends AppCompatCheckedTextView {

    /* JADX INFO: renamed from: U, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int V = 8;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    public boolean isInRange;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    public boolean isInMonth;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    public final boolean isDecoratedDisabled;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    public boolean isToday;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    public int showOtherDates;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    public Drawable selectionDrawable;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    public Drawable customBackground;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    public Drawable mCircleDrawable;

    /* JADX INFO: renamed from: O, reason: from kotlin metadata */
    public int selectionColor;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    public final int fadeTime;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    public final Rect circleDrawableRect;

    /* JADX INFO: renamed from: R, reason: from kotlin metadata */
    public final Rect tempRect;

    /* JADX INFO: renamed from: S, reason: from kotlin metadata */
    public final int circleDrawablePadding;

    /* JADX INFO: renamed from: T, reason: from kotlin metadata */
    public e date;

    /* JADX INFO: renamed from: com.kakao.talk.core.ui.widget.dialog.picker.c$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: TalkDayView.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/kakao/talk/core/ui/widget/dialog/picker/c$a;", "", "<init>", "()V", "", "color", "fadeTime", "Landroid/graphics/Rect;", "bounds", "Landroid/graphics/drawable/Drawable;", "b", "(IILandroid/graphics/Rect;)Landroid/graphics/drawable/Drawable;", "c", "(I)Landroid/graphics/drawable/Drawable;", "d", "(ILandroid/graphics/Rect;)Landroid/graphics/drawable/Drawable;", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Drawable b(int color, int fadeTime, Rect bounds) {
            StateListDrawable stateListDrawable = new StateListDrawable();
            stateListDrawable.setExitFadeDuration(fadeTime);
            stateListDrawable.addState(new int[]{R.attr.state_checked}, c(color));
            stateListDrawable.addState(new int[]{R.attr.state_pressed}, d(color, bounds));
            stateListDrawable.addState(new int[0], c(0));
            return stateListDrawable;
        }

        public final Drawable c(int color) {
            ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
            shapeDrawable.getPaint().setColor(color);
            return shapeDrawable;
        }

        public final Drawable d(int color, Rect bounds) {
            ColorStateList colorStateListValueOf = ColorStateList.valueOf(color);
            Intrinsics.i(colorStateListValueOf, "valueOf(...)");
            return new RippleDrawable(colorStateListValueOf, null, c(-1));
        }

        public Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public c(Context context, e eVar) {
        super(context);
        Intrinsics.j(context, "context");
        Intrinsics.j(eVar, "day");
        this.isInRange = true;
        this.isInMonth = true;
        this.showOtherDates = 4;
        this.selectionColor = -7829368;
        this.circleDrawableRect = new Rect();
        this.tempRect = new Rect();
        this.circleDrawablePadding = (int) (Resources.getSystem().getDisplayMetrics().density * 1.5f);
        this.date = eVar;
        setGravity(17);
        setTextAlignment(4);
        setDate(eVar);
        this.fadeTime = getResources().getInteger(R.integer.config_shortAnimTime);
        setTextSize(2, 12.0f);
        P40.a.p(P40.a.a, this, (String) null, 2, (Object) null);
        setPadding(getPaddingLeft(), getPaddingTop(), getPaddingRight(), (int) (4 * Resources.getSystem().getDisplayMetrics().density));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void e() {
        ArrayList arrayList = new ArrayList();
        if (this.isToday) {
            String string = getContext().getString(o.r);
            Intrinsics.i(string, "getString(...)");
            arrayList.add(string);
        }
        e eVar = this.date;
        Context context = getContext();
        Intrinsics.i(context, "getContext(...)");
        arrayList.add(eVar.b(context).toString());
        setContentDescription(CollectionsKt.joinToString$default(arrayList, ", ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void setCustomBackground(Drawable drawable) {
        Drawable.ConstantState constantState;
        this.customBackground = (drawable == null || (constantState = drawable.getConstantState()) == null) ? null : constantState.newDrawable(getResources());
        invalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void setSelectionDrawable(Drawable drawable) {
        Drawable.ConstantState constantState;
        this.selectionDrawable = (drawable == null || (constantState = drawable.getConstantState()) == null) ? null : constantState.newDrawable(getResources());
        b();
    }

    public final void a(int width, int height) {
        int iMin = Math.min(height, width);
        int iAbs = Math.abs(height - width) / 2;
        if (width >= height) {
            int i = iMin + iAbs;
            this.tempRect.set(iAbs, 0, i, height);
            this.circleDrawableRect.set(iAbs, 0, i, height);
        } else {
            int i2 = iMin + iAbs;
            this.tempRect.set(0, iAbs, width, i2);
            float f = 2;
            this.circleDrawableRect.set(0, iAbs - ((int) (Resources.getSystem().getDisplayMetrics().density * f)), width, i2 - ((int) (f * Resources.getSystem().getDisplayMetrics().density)));
        }
        Rect rect = this.circleDrawableRect;
        int i3 = this.circleDrawablePadding;
        rect.inset(i3, i3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b() {
        Drawable drawable = this.selectionDrawable;
        if (drawable != null) {
            setBackground(drawable);
            return;
        }
        Drawable drawableB = INSTANCE.b(this.selectionColor, this.fadeTime, this.circleDrawableRect);
        this.mCircleDrawable = drawableB;
        setBackground(drawableB);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c() {
        boolean z = this.isInMonth && this.isInRange && !this.isDecoratedDisabled;
        super/*android.view.View*/.setEnabled(this.isInRange && !this.isDecoratedDisabled);
        TalkCalendarView.Companion cVar = TalkCalendarView.INSTANCE;
        boolean zD = cVar.d(this.showOtherDates);
        boolean z2 = cVar.e(this.showOtherDates) || zD;
        boolean zC = cVar.c(this.showOtherDates);
        boolean z3 = this.isInMonth;
        if (!z3 && zD) {
            z = true;
        }
        boolean z4 = this.isInRange;
        if (!z4 && z2) {
            z |= z3;
        }
        if (this.isDecoratedDisabled && zC) {
            z |= z3 && z4;
        }
        if (!z3 && z) {
            setTextColor(getTextColors().getColorForState(new int[]{-16842910}, -7829368));
        }
        setVisibility(z ? 0 : 4);
    }

    public final void d(int showOtherDates, boolean inRange, boolean inMonth) {
        this.showOtherDates = showOtherDates;
        this.isInMonth = inMonth;
        this.isInRange = inRange;
        c();
        e();
    }

    public final e getDate() {
        return this.date;
    }

    public final int getSelectionColor() {
        return this.selectionColor;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onDraw(Canvas canvas) {
        Intrinsics.j(canvas, "canvas");
        Drawable drawable = this.customBackground;
        if (drawable != null) {
            drawable.setBounds(this.tempRect);
        }
        Drawable drawable2 = this.customBackground;
        if (drawable2 != null) {
            drawable2.setState(getDrawableState());
        }
        Drawable drawable3 = this.customBackground;
        if (drawable3 != null) {
            drawable3.draw(canvas);
        }
        Drawable drawable4 = this.mCircleDrawable;
        if (drawable4 != null) {
            drawable4.setBounds(this.circleDrawableRect);
        }
        super/*android.view.View*/.onDraw(canvas);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onLayout(boolean changed, int left, int top, int right, int bottom) {
        super/*android.view.View*/.onLayout(changed, left, top, right, bottom);
        a(right - left, bottom - top);
        b();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setDate(e eVar) {
        Intrinsics.j(eVar, "value");
        this.date = eVar;
        String strValueOf = String.valueOf(e.e(eVar, false, 1, (Object) null));
        boolean zE = Intrinsics.e(e.F.b(eVar.h()), eVar);
        this.isToday = zE;
        CharSequence charSequence = strValueOf;
        if (zE) {
            SpannableString spannableString = new SpannableString(strValueOf);
            spannableString.setSpan(new TextAppearanceSpan(getContext(), p.q0), 0, strValueOf.length(), 33);
            spannableString.setSpan(new StyleSpan(1), 0, strValueOf.length(), 33);
            charSequence = spannableString;
        }
        setText(charSequence);
    }

    public final void setSelectionColor(int i) {
        this.selectionColor = i;
        b();
    }

    private static /* synthetic */ void getShowOtherDates$annotations() {
    }
}
