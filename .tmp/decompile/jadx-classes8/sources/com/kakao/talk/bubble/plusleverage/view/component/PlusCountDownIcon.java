package com.kakao.talk.bubble.plusleverage.view.component;

import D2.b;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.View;
import com.kakao.talk.bubble.plusleverage.view.component.PlusCountDownIcon;
import i50.h;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import r50.j;

/* JADX INFO: compiled from: PlusCountDownIcon.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0006¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001b\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001d\u001a\u00020\u00188\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001c\u0010\u001aR\u0014\u0010!\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010\"\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010 R\u0016\u0010$\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010\u001aR\u0016\u0010&\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010\u001aR\u0016\u0010(\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010\u001aR\u0014\u0010*\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010 R\u001c\u0010.\u001a\u00020\u00068B@\u0002X\u0082\u000e¢\u0006\f\n\u0004\b+\u0010'\u001a\u0004\b,\u0010-R\u001b\u00104\u001a\u00020/8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103¨\u00065"}, d2 = {"Lcom/kakao/talk/bubble/plusleverage/view/component/PlusCountDownIcon;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroid/graphics/Canvas;", "canvas", "", "onDraw", "(Landroid/graphics/Canvas;)V", "", "milliseconds", "setCountDownTime", "(J)V", "angle", "c", "(I)V", "d", "()V", "", "C", "F", "strokeWidth", "D", "circleAlpha", "Landroid/graphics/Paint;", "E", "Landroid/graphics/Paint;", "circlePaint", "accentPaint", "G", "initialAngle", "H", "accentAngle", "I", "accentSweepAngle", "J", "textPaint", "K", "getDisplayTime", "()I", "displayTime", "Landroid/graphics/RectF;", "L", "Lkotlin/Lazy;", "getRectF", "()Landroid/graphics/RectF;", "rectF", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class PlusCountDownIcon extends View {

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public final float strokeWidth;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public final float circleAlpha;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public final Paint circlePaint;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public final Paint accentPaint;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    public float initialAngle;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    public float accentAngle;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    public float accentSweepAngle;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    public final Paint textPaint;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    public int displayTime;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    public final Lazy rectF;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PlusCountDownIcon(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.j(context, "context");
    }

    public static final RectF b(PlusCountDownIcon plusCountDownIcon) {
        RectF rectF = new RectF();
        float f = plusCountDownIcon.strokeWidth;
        float f2 = 2;
        rectF.set((f / f2) + 0.0f, (f / f2) + 0.0f, plusCountDownIcon.getWidth() - (plusCountDownIcon.strokeWidth / f2), plusCountDownIcon.getHeight() - (plusCountDownIcon.strokeWidth / f2));
        return rectF;
    }

    private final int getDisplayTime() {
        return j.c(Integer.valueOf(this.displayTime), 0) % 10;
    }

    private final RectF getRectF() {
        return (RectF) this.rectF.getValue();
    }

    public final void c(int angle) {
        float f = angle % 360.0f;
        if (this.accentAngle > f) {
            this.displayTime = getDisplayTime() - 1;
            d();
        }
        this.accentAngle = f;
        invalidate();
    }

    public final void d() {
        h.a.b(20L, 30);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Intrinsics.j(canvas, "canvas");
        canvas.drawOval(getRectF(), this.circlePaint);
        canvas.drawText(String.valueOf(getDisplayTime()), getWidth() / 2.0f, (getHeight() / 2.0f) - ((this.textPaint.descent() + this.textPaint.ascent()) / 2), this.textPaint);
        canvas.drawArc(getRectF(), this.accentAngle + this.initialAngle, this.accentSweepAngle, false, this.accentPaint);
    }

    public final void setCountDownTime(long milliseconds) {
        this.displayTime = (int) (milliseconds / ((long) 1000));
        d();
    }

    public /* synthetic */ PlusCountDownIcon(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PlusCountDownIcon(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.j(context, "context");
        float f = 2 * Resources.getSystem().getDisplayMetrics().density;
        this.strokeWidth = f;
        this.circleAlpha = 0.25f;
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setColor(b.getColor(context, 2131100206));
        paint.setAlpha((int) (255 * 0.25f));
        paint.setStrokeWidth(f);
        this.circlePaint = paint;
        Paint paint2 = new Paint();
        paint2.setAntiAlias(true);
        paint2.setStyle(style);
        paint2.setStrokeWidth(f);
        paint2.setColor(b.getColor(context, 2131100206));
        this.accentPaint = paint2;
        this.initialAngle = 270.0f;
        this.accentSweepAngle = 90.0f;
        Paint paint3 = new Paint();
        paint3.setAntiAlias(true);
        paint3.setTextSize(11 * Resources.getSystem().getDisplayMetrics().density);
        paint3.setTypeface(Typeface.DEFAULT_BOLD);
        paint3.setColor(b.getColor(context, 2131100206));
        paint3.setTextAlign(Paint.Align.CENTER);
        this.textPaint = paint3;
        this.displayTime = 1;
        this.rectF = LazyKt__LazyJVMKt.b(new Function0() { // from class: in.f
            public final Object invoke() {
                return PlusCountDownIcon.b(this.C);
            }
        });
    }
}
