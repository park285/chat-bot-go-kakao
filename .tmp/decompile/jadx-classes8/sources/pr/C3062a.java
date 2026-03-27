package pr;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import w.c;

/* JADX INFO: renamed from: pr.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SpScalableDrawable.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0017\b\u0007\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\fJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0013\u0010\fJ\u0017\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0019\u001a\u00020\u00102\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010!R\u0016\u0010\b\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010%\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010!R\u0016\u0010&\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010 R\u0016\u0010(\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010 R\u0014\u0010+\u001a\u00020\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b)\u0010*R\u0014\u0010-\u001a\u00020\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b,\u0010*¨\u0006."}, d2 = {"Lpr/a;", "Lw/c;", "Landroid/content/Context;", "context", "", "drawableResId", "", "heightSp", "maxHeightDp", "<init>", "(Landroid/content/Context;IFLjava/lang/Float;)V", "getIntrinsicWidth", "()I", "getIntrinsicHeight", "Landroid/graphics/Canvas;", "canvas", "", "draw", "(Landroid/graphics/Canvas;)V", "getOpacity", "alpha", "setAlpha", "(I)V", "Landroid/graphics/ColorFilter;", "colorFilter", "setColorFilter", "(Landroid/graphics/ColorFilter;)V", "e", "()V", "D", "Landroid/content/Context;", "E", "I", "F", "G", "Ljava/lang/Float;", "H", "density", "currentW", "J", "currentH", "d", "()F", "maxPx", "c", "heightSpToPx", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C3062a extends c {

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public final int drawableResId;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public final float heightSp;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    public final Float maxHeightDp;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    public final float density;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    public int currentW;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    public int currentH;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3062a(Context context, int i, float f, Float f2) {
        super(D2.b.getDrawable(context, i));
        Intrinsics.j(context, "context");
        this.context = context;
        this.drawableResId = i;
        this.heightSp = f;
        this.maxHeightDp = f2;
        this.density = context.getResources().getDisplayMetrics().density;
        this.currentW = -1;
        this.currentH = -1;
    }

    public final float c() {
        return this.heightSp * this.context.getResources().getDisplayMetrics().scaledDensity;
    }

    public final float d() {
        Float f = this.maxHeightDp;
        if (f != null) {
            return f.floatValue() * this.density;
        }
        return Float.MAX_VALUE;
    }

    public void draw(Canvas canvas) {
        Intrinsics.j(canvas, "canvas");
        Drawable drawableA = a();
        if (drawableA != null) {
            drawableA.draw(canvas);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void e() {
        Drawable drawableA = a();
        if (drawableA == null) {
            return;
        }
        int iMax = Math.max(1, drawableA.getIntrinsicWidth());
        int iMax2 = Math.max(1, drawableA.getIntrinsicHeight());
        float fMin = Math.min(c(), d());
        if (fMin <= 0.0f) {
            return;
        }
        int iE = wx0.b.e(iMax * (fMin / iMax2));
        int iE2 = wx0.b.e(fMin);
        if (iE == this.currentW && iE2 == this.currentH) {
            return;
        }
        this.currentW = iE;
        this.currentH = iE2;
        drawableA.setBounds(0, 0, iE, iE2);
        super/*android.graphics.drawable.Drawable*/.setBounds(0, 0, this.currentW, this.currentH);
        invalidateSelf();
    }

    public int getIntrinsicHeight() {
        if (this.currentH <= 0) {
            e();
        }
        return this.currentH;
    }

    public int getIntrinsicWidth() {
        if (this.currentW <= 0) {
            e();
        }
        return this.currentW;
    }

    public int getOpacity() {
        Drawable drawableA = a();
        if (drawableA != null) {
            return drawableA.getOpacity();
        }
        return -3;
    }

    public void setAlpha(int alpha) {
        Drawable drawableA = a();
        if (drawableA != null) {
            drawableA.setAlpha(alpha);
        }
    }

    public void setColorFilter(ColorFilter colorFilter) {
        Drawable drawableA = a();
        if (drawableA != null) {
            drawableA.setColorFilter(colorFilter);
        }
    }
}
