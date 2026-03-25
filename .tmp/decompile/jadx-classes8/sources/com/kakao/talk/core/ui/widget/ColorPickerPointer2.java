package com.kakao.talk.core.ui.widget;

import S2.j;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ColorPickerPointer2.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0007\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0005*\u0001K\b\u0007\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J@\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00012\u0006\u0010\u0017\u001a\u00020\u00162!\u0010\u001c\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u00020\u00120\u0018¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\u0012¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0012H\u0002¢\u0006\u0004\b!\u0010 R\"\u0010(\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\"\u00100\u001a\u00020)8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\"\u00104\u001a\u00020)8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u0010+\u001a\u0004\b2\u0010-\"\u0004\b3\u0010/R\"\u00107\u001a\u00020)8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010+\u001a\u0004\b5\u0010-\"\u0004\b6\u0010/R\"\u0010;\u001a\u00020)8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u0010+\u001a\u0004\b9\u0010-\"\u0004\b:\u0010/R\"\u0010?\u001a\u00020)8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b<\u0010+\u001a\u0004\b=\u0010-\"\u0004\b>\u0010/R\"\u0010B\u001a\u00020)8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010+\u001a\u0004\b@\u0010-\"\u0004\bA\u0010/R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR3\u0010\u001c\u001a\u001f\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0014\u0010J\u001a\u00020G8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010IR\u0014\u0010N\u001a\u00020K8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010M¨\u0006O"}, d2 = {"Lcom/kakao/talk/core/ui/widget/ColorPickerPointer2;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "Landroid/view/MotionEvent;", "event", "", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "Landroid/graphics/Canvas;", "canvas", "", "onDraw", "(Landroid/graphics/Canvas;)V", "container", "Landroid/graphics/Bitmap;", "capturedBitmap", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "color", "onTouchUp", "d", "(Landroid/view/View;Landroid/graphics/Bitmap;Lkotlin/jvm/functions/Function1;)V", "c", "()V", "e", "C", "I", "getPickedColor", "()I", "setPickedColor", "(I)V", "pickedColor", "", "D", "F", "getViewMargin", "()F", "setViewMargin", "(F)V", "viewMargin", "E", "getPointerPaddingBottom", "setPointerPaddingBottom", "pointerPaddingBottom", "getColorChipRadius", "setColorChipRadius", "colorChipRadius", "G", "getColorChipY", "setColorChipY", "colorChipY", "H", "getLastX", "setLastX", "lastX", "getLastY", "setLastY", "lastY", "J", "Landroid/graphics/Bitmap;", "K", "Lkotlin/jvm/functions/Function1;", "Landroid/graphics/Paint;", "L", "Landroid/graphics/Paint;", "colorChipPaint", "com/kakao/talk/core/ui/widget/ColorPickerPointer2$b", "M", "Lcom/kakao/talk/core/ui/widget/ColorPickerPointer2$b;", "touchBehavior", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class ColorPickerPointer2 extends View {

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public int pickedColor;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public float viewMargin;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public float pointerPaddingBottom;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public float colorChipRadius;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    public float colorChipY;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    public float lastX;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    public float lastY;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    public Bitmap capturedBitmap;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    public Function1<? super Integer, Unit> onTouchUp;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    public final Paint colorChipPaint;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    public final b touchBehavior;

    /* JADX INFO: compiled from: View.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001JW\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"com/kakao/talk/core/ui/widget/ColorPickerPointer2$a", "Landroid/view/View$OnLayoutChangeListener;", "Landroid/view/View;", "view", "", "left", "top", "right", "bottom", "oldLeft", "oldTop", "oldRight", "oldBottom", "", "onLayoutChange", "(Landroid/view/View;IIIIIIII)V", "core-ktx_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class a implements View.OnLayoutChangeListener {
        public a() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int left, int top, int right, int bottom, int oldLeft, int oldTop, int oldRight, int oldBottom) {
            view.removeOnLayoutChangeListener(this);
            ColorPickerPointer2.this.e();
        }
    }

    /* JADX INFO: compiled from: ColorPickerPointer2.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0015\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0016\u0010\t\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\bR\u0016\u0010\u000b\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\b¨\u0006\f"}, d2 = {"com/kakao/talk/core/ui/widget/ColorPickerPointer2$b", "", "Landroid/view/MotionEvent;", "event", "", "a", "(Landroid/view/MotionEvent;)V", "", "F", "initX", "b", "initY", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class b {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public float initX;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public float initY;

        public b() {
        }

        public final void a(MotionEvent event) {
            Intrinsics.j(event, "event");
            int action = event.getAction() & 255;
            if (action == 0) {
                this.initX = event.getX();
                this.initY = event.getY();
                return;
            }
            if (action == 1) {
                ColorPickerPointer2 colorPickerPointer2 = ColorPickerPointer2.this;
                colorPickerPointer2.setLastX(colorPickerPointer2.getX());
                ColorPickerPointer2 colorPickerPointer22 = ColorPickerPointer2.this;
                colorPickerPointer22.setLastY(colorPickerPointer22.getY());
                Function1 function1 = ColorPickerPointer2.this.onTouchUp;
                if (function1 != null) {
                    function1.invoke(Integer.valueOf(ColorPickerPointer2.this.getPickedColor()));
                    return;
                }
                return;
            }
            if (action != 2) {
                return;
            }
            float x = (ColorPickerPointer2.this.getX() + event.getX()) - this.initX;
            float y = (ColorPickerPointer2.this.getY() + event.getY()) - this.initY;
            float width = (ColorPickerPointer2.this.getWidth() * 0.5f) + x;
            float height = (ColorPickerPointer2.this.getHeight() + y) - ColorPickerPointer2.this.getPointerPaddingBottom();
            Object parent = ColorPickerPointer2.this.getParent();
            Intrinsics.h(parent, "null cannot be cast to non-null type android.view.View");
            View view = (View) parent;
            Pair pairA = TuplesKt.a(Integer.valueOf(view.getWidth()), Integer.valueOf(view.getHeight()));
            int iIntValue = ((Number) pairA.c()).intValue();
            int iIntValue2 = ((Number) pairA.d()).intValue();
            ColorPickerPointer2 colorPickerPointer23 = ColorPickerPointer2.this;
            if (width < colorPickerPointer23.getViewMargin()) {
                x = ColorPickerPointer2.this.getViewMargin() + (-(ColorPickerPointer2.this.getWidth() * 0.5f));
            } else {
                float f = iIntValue;
                if (width > f - ColorPickerPointer2.this.getViewMargin()) {
                    x = (f - (ColorPickerPointer2.this.getWidth() * 0.5f)) - ColorPickerPointer2.this.getViewMargin();
                }
            }
            colorPickerPointer23.setX(x);
            ColorPickerPointer2 colorPickerPointer24 = ColorPickerPointer2.this;
            if (height < colorPickerPointer24.getViewMargin()) {
                y = ColorPickerPointer2.this.getViewMargin() + (-ColorPickerPointer2.this.getHeight());
            } else if (height > iIntValue2 - ColorPickerPointer2.this.getViewMargin()) {
                y = (iIntValue2 - ColorPickerPointer2.this.getHeight()) - ColorPickerPointer2.this.getViewMargin();
            }
            colorPickerPointer24.setY(y);
            ColorPickerPointer2.this.e();
            ColorPickerPointer2.this.invalidate();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ColorPickerPointer2(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.j(context, "context");
    }

    public final void c() {
        this.pickedColor = 0;
        this.capturedBitmap = null;
        this.onTouchUp = null;
        setTranslationX(0.0f);
        setTranslationY(0.0f);
        setVisibility(8);
    }

    public final void d(View container, Bitmap capturedBitmap, Function1<? super Integer, Unit> onTouchUp) {
        Intrinsics.j(container, "container");
        Intrinsics.j(capturedBitmap, "capturedBitmap");
        Intrinsics.j(onTouchUp, "onTouchUp");
        ViewGroup.LayoutParams layoutParams = container.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        }
        layoutParams.width = capturedBitmap.getWidth();
        layoutParams.height = capturedBitmap.getHeight();
        container.setLayoutParams(layoutParams);
        float f = this.lastX;
        if (f > 0.0f && this.lastY > 0.0f) {
            setX(f);
            setY(this.lastY);
        }
        this.capturedBitmap = capturedBitmap;
        this.onTouchUp = onTouchUp;
        setVisibility(0);
        addOnLayoutChangeListener(new a());
    }

    public final void e() {
        Bitmap bitmap = this.capturedBitmap;
        if (bitmap != null) {
            this.pickedColor = bitmap.getPixel((int) (getX() + (getWidth() * 0.5f)), (int) ((getY() + getHeight()) - this.pointerPaddingBottom));
        }
    }

    public final float getColorChipRadius() {
        return this.colorChipRadius;
    }

    public final float getColorChipY() {
        return this.colorChipY;
    }

    public final float getLastX() {
        return this.lastX;
    }

    public final float getLastY() {
        return this.lastY;
    }

    public final int getPickedColor() {
        return this.pickedColor;
    }

    public final float getPointerPaddingBottom() {
        return this.pointerPaddingBottom;
    }

    public final float getViewMargin() {
        return this.viewMargin;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Intrinsics.j(canvas, "canvas");
        float width = getWidth() * 0.5f;
        float f = this.colorChipY;
        float f2 = this.colorChipRadius;
        Paint paint = this.colorChipPaint;
        paint.setColor(this.pickedColor);
        Unit unit = Unit.a;
        canvas.drawCircle(width, f, f2, paint);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        Intrinsics.j(event, "event");
        this.touchBehavior.a(event);
        return true;
    }

    public final void setColorChipRadius(float f) {
        this.colorChipRadius = f;
    }

    public final void setColorChipY(float f) {
        this.colorChipY = f;
    }

    public final void setLastX(float f) {
        this.lastX = f;
    }

    public final void setLastY(float f) {
        this.lastY = f;
    }

    public final void setPickedColor(int i) {
        this.pickedColor = i;
    }

    public final void setPointerPaddingBottom(float f) {
        this.pointerPaddingBottom = f;
    }

    public final void setViewMargin(float f) {
        this.viewMargin = f;
    }

    public /* synthetic */ ColorPickerPointer2(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? 0 : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ColorPickerPointer2(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        Intrinsics.j(context, "context");
        this.viewMargin = 1.0f;
        this.colorChipRadius = 30.0f;
        this.colorChipY = 30.0f;
        Paint paint = new Paint();
        paint.setShadowLayer(Resources.getSystem().getDisplayMetrics().density * 4.0f, 0.0f, 0.0f, D2.b.getColor(context, j.O0));
        this.colorChipPaint = paint;
        this.touchBehavior = new b();
    }
}
