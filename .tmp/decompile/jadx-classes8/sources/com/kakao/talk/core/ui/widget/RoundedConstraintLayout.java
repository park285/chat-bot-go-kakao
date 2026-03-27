package com.kakao.talk.core.ui.widget;

import O40.c;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: RoundedConstraintLayout.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b-\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ/\u0010\u0012\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0014H\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u0006¢\u0006\u0004\b\u001a\u0010\u001dJ-\u0010#\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u001e2\u0006\u0010!\u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020\u001e¢\u0006\u0004\b#\u0010$J\u0015\u0010&\u001a\u00020\u00112\u0006\u0010%\u001a\u00020\u001e¢\u0006\u0004\b&\u0010'J\u0017\u0010)\u001a\u00020\u00112\b\b\u0001\u0010(\u001a\u00020\u0006¢\u0006\u0004\b)\u0010\u001dJ\u000f\u0010*\u001a\u00020\u0011H\u0002¢\u0006\u0004\b*\u0010+J\u001f\u0010.\u001a\u00020\u00112\u0006\u0010,\u001a\u00020\u00062\u0006\u0010-\u001a\u00020\u0006H\u0002¢\u0006\u0004\b.\u0010/J\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\r\u00100J\u001f\u00102\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u00101\u001a\u00020\u0006H\u0002¢\u0006\u0004\b2\u00103J\u0017\u00104\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b4\u0010\u0017R\u0014\u00107\u001a\u00020\u00068\u0002X\u0082D¢\u0006\u0006\n\u0004\b5\u00106R\u0014\u00109\u001a\u00020\u00068\u0002X\u0082D¢\u0006\u0006\n\u0004\b8\u00106R\u0014\u0010;\u001a\u00020\u00068\u0002X\u0082D¢\u0006\u0006\n\u0004\b:\u00106R\u0014\u0010=\u001a\u00020\u00068\u0002X\u0082D¢\u0006\u0006\n\u0004\b<\u00106R\u0014\u0010?\u001a\u00020\u00068\u0002X\u0082D¢\u0006\u0006\n\u0004\b>\u00106R\u0014\u0010A\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u00106R\u0014\u0010B\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00106R\u0014\u0010D\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u00106R\u0016\u0010G\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0016\u0010I\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u00106R\u0014\u0010K\u001a\u00020\n8\u0002X\u0082D¢\u0006\u0006\n\u0004\bJ\u0010<R\u0016\u0010O\u001a\u00020L8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bM\u0010NR\u0016\u0010Q\u001a\u00020L8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bP\u0010NR\u0014\u0010U\u001a\u00020R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010TR\u0014\u0010W\u001a\u00020R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010TR\u0016\u0010Y\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010FR\u0016\u0010[\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u00106R\u0014\u0010^\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\\\u0010]R$\u0010f\u001a\u0004\u0018\u00010_8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b`\u0010a\u001a\u0004\bb\u0010c\"\u0004\bd\u0010eR\u0016\u0010h\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010F¨\u0006i"}, d2 = {"Lcom/kakao/talk/core/ui/widget/RoundedConstraintLayout;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "getDefaultRadius", "()F", "w", "h", "oldw", "oldh", "", "onSizeChanged", "(IIII)V", "Landroid/graphics/Canvas;", "canvas", "dispatchDraw", "(Landroid/graphics/Canvas;)V", "Landroid/graphics/RectF;", "rect", "setRadius", "(Landroid/graphics/RectF;)V", "radius", "(I)V", "", "leftTop", "rightTop", "rightBottom", "leftBottom", "x", "(ZZZZ)V", "enable", "setRoundEnabled", "(Z)V", "color", "setBorderColor", "u", "()V", "width", "height", "A", "(II)V", "(Landroid/graphics/Canvas;)I", "sc", "v", "(Landroid/graphics/Canvas;I)V", "t", "C", "I", "roundNone", "D", "roundTopLeft", "E", "roundTopRight", "F", "roundBottomRight", "G", "roundBottomLeft", "H", "roundTop", "roundBottom", "J", "roundAll", "K", "Z", "useSaveLayer", "L", "roundFlag", "M", "defaultRadius", "Landroid/graphics/Paint;", "N", "Landroid/graphics/Paint;", "maskPaint", "O", "borderPaint", "Landroid/graphics/Path;", "P", "Landroid/graphics/Path;", "maskPath", "Q", "maskBorderPath", "R", "useBorderMask", "S", "borderColor", "T", "Landroid/graphics/RectF;", "radiusRect", "Landroid/graphics/drawable/Drawable;", "U", "Landroid/graphics/drawable/Drawable;", "getMForeground", "()Landroid/graphics/drawable/Drawable;", "setMForeground", "(Landroid/graphics/drawable/Drawable;)V", "mForeground", "V", "isRoundEnabled", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class RoundedConstraintLayout extends ConstraintLayout {

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public final int roundNone;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public final int roundTopLeft;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public final int roundTopRight;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public final int roundBottomRight;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    public final int roundBottomLeft;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    public final int roundTop;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    public final int roundBottom;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    public final int roundAll;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    public boolean useSaveLayer;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    public int roundFlag;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    public final float defaultRadius;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    public Paint maskPaint;

    /* JADX INFO: renamed from: O, reason: from kotlin metadata */
    public Paint borderPaint;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    public final Path maskPath;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    public final Path maskBorderPath;

    /* JADX INFO: renamed from: R, reason: from kotlin metadata */
    public boolean useBorderMask;

    /* JADX INFO: renamed from: S, reason: from kotlin metadata */
    public int borderColor;

    /* JADX INFO: renamed from: T, reason: from kotlin metadata */
    public final RectF radiusRect;

    /* JADX INFO: renamed from: U, reason: from kotlin metadata */
    public Drawable mForeground;

    /* JADX INFO: renamed from: V, reason: from kotlin metadata */
    public boolean isRoundEnabled;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public RoundedConstraintLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.j(context, "context");
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final float getDefaultRadius() {
        return TypedValue.applyDimension(1, this.defaultRadius, getResources().getDisplayMetrics());
    }

    public final void A(int width, int height) {
        if (width == 0 || height == 0) {
            return;
        }
        int i = this.roundFlag;
        int i2 = this.roundTopLeft;
        float f = (i & i2) == i2 ? this.radiusRect.left : 0.0f;
        int i3 = this.roundTopRight;
        float f2 = (i & i3) == i3 ? this.radiusRect.top : 0.0f;
        int i4 = this.roundBottomLeft;
        float f3 = (i & i4) == i4 ? this.radiusRect.right : 0.0f;
        int i5 = this.roundBottomRight;
        float f4 = (i & i5) == i5 ? this.radiusRect.bottom : 0.0f;
        float[] fArr = {f, f, f2, f2, f4, f4, f3, f3};
        RectF rectF = new RectF(0.0f, 0.0f, width, height);
        this.maskPath.reset();
        this.maskPath.setFillType(Path.FillType.EVEN_ODD);
        Path path = this.maskPath;
        Path.Direction direction = Path.Direction.CW;
        path.addRoundRect(rectF, fArr, direction);
        this.maskPath.addRect(rectF, direction);
        this.maskBorderPath.set(this.maskPath);
    }

    public void dispatchDraw(Canvas canvas) {
        Intrinsics.j(canvas, "canvas");
        if (!this.isRoundEnabled) {
            super.dispatchDraw(canvas);
            return;
        }
        int iW = w(canvas);
        super.dispatchDraw(canvas);
        t(canvas);
        Path path = this.maskPath;
        Paint paint = this.maskPaint;
        Paint paint2 = null;
        if (paint == null) {
            Intrinsics.B("maskPaint");
            paint = null;
        }
        canvas.drawPath(path, paint);
        v(canvas, iW);
        if (this.useBorderMask) {
            Path path2 = this.maskBorderPath;
            Paint paint3 = this.borderPaint;
            if (paint3 == null) {
                Intrinsics.B("borderPaint");
            } else {
                paint2 = paint3;
            }
            canvas.drawPath(path2, paint2);
        }
    }

    public final Drawable getMForeground() {
        return this.mForeground;
    }

    public void onSizeChanged(int w, int h, int oldw, int oldh) {
        A(w, h);
        Drawable drawable = this.mForeground;
        if (drawable != null) {
            drawable.setBounds(0, 0, w, h);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setBorderColor(int color) {
        this.borderColor = D2.b.getColor(getContext(), color);
        Paint paint = this.borderPaint;
        if (paint == null) {
            Intrinsics.B("borderPaint");
            paint = null;
        }
        paint.setColor(this.borderColor);
        invalidate();
    }

    public final void setMForeground(Drawable drawable) {
        this.mForeground = drawable;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setRadius(RectF rect) {
        Intrinsics.j(rect, "rect");
        this.radiusRect.set(rect);
        A(getMeasuredWidth(), getMeasuredHeight());
    }

    public final void setRoundEnabled(boolean enable) {
        this.isRoundEnabled = enable;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void t(Canvas canvas) {
        Drawable drawable = this.mForeground;
        if (drawable != null) {
            drawable.setBounds(getLeft(), getTop(), getRight(), getBottom());
        }
        Drawable drawable2 = this.mForeground;
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
    }

    public final void u() {
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setColor(-16777216);
        PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
        paint.setXfermode(new PorterDuffXfermode(mode));
        this.maskPaint = paint;
        Paint paint2 = new Paint();
        paint2.setStrokeWidth(this.defaultRadius * Resources.getSystem().getDisplayMetrics().density);
        paint2.setColor(this.borderColor);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setXfermode(new PorterDuffXfermode(mode));
        this.borderPaint = paint2;
    }

    public final void v(Canvas canvas, int sc) {
        if (this.useSaveLayer) {
            canvas.restoreToCount(sc);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int w(Canvas canvas) {
        if (this.useSaveLayer) {
            return canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null);
        }
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void x(boolean leftTop, boolean rightTop, boolean rightBottom, boolean leftBottom) {
        int i = this.roundNone;
        this.roundFlag = i;
        if (leftTop) {
            this.roundFlag = this.roundTopLeft | i;
        }
        if (rightTop) {
            this.roundFlag |= this.roundTopRight;
        }
        if (rightBottom) {
            this.roundFlag |= this.roundBottomRight;
        }
        if (leftBottom) {
            this.roundFlag |= this.roundBottomLeft;
        }
        A(getMeasuredWidth(), getMeasuredHeight());
    }

    public /* synthetic */ RoundedConstraintLayout(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public RoundedConstraintLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.j(context, "context");
        this.roundTopLeft = 1;
        this.roundTopRight = 2;
        this.roundBottomRight = 4;
        this.roundBottomLeft = 8;
        int i2 = 2 | 1;
        this.roundTop = i2;
        int i3 = 4 | 8;
        this.roundBottom = i3;
        int i4 = i2 | i3;
        this.roundAll = i4;
        this.useSaveLayer = true;
        this.roundFlag = this.roundNone;
        this.defaultRadius = 3.0f;
        this.maskPath = new Path();
        this.maskBorderPath = new Path();
        RectF rectF = new RectF();
        this.radiusRect = rectF;
        this.isRoundEnabled = true;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, c.a);
        Intrinsics.i(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        float dimension = typedArrayObtainStyledAttributes.getDimension(c.c, getDefaultRadius());
        rectF.bottom = dimension;
        rectF.right = dimension;
        rectF.left = dimension;
        rectF.top = dimension;
        this.roundFlag = typedArrayObtainStyledAttributes.getInt(c.d, i4);
        this.borderColor = typedArrayObtainStyledAttributes.getColor(c.b, 0);
        this.useSaveLayer = typedArrayObtainStyledAttributes.getBoolean(c.f, true);
        this.useBorderMask = typedArrayObtainStyledAttributes.getBoolean(c.e, false);
        typedArrayObtainStyledAttributes.recycle();
        u();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setRadius(int radius) {
        float f = radius;
        this.radiusRect.set(f, f, f, f);
        A(getMeasuredWidth(), getMeasuredHeight());
    }
}
