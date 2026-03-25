package pr;

import S2.j;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: renamed from: pr.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: TdBadgeDrawable.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\r\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004+)-%BC\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0003\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ/\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001b\u0010\u000eJ\u0017\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010!\u001a\u00020\u00142\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\b!\u0010\"J\u0019\u0010%\u001a\u00020\u00142\b\b\u0002\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b%\u0010&J\u001f\u0010)\u001a\u00020\u00062\u0006\u0010'\u001a\u00020\u00062\u0006\u0010(\u001a\u00020\u0006H\u0002¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u0014H\u0002¢\u0006\u0004\b+\u0010,R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010/R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u00100R\u0014\u0010\b\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u00100R\u0016\u0010$\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u00106\u001a\u0002038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0014\u00108\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00100R\u0014\u0010:\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u00100R\u0016\u0010<\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010/R\u0016\u0010>\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010/R\u001a\u0010C\u001a\u00020?8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\b-\u0010BR\u0014\u0010G\u001a\u00020D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010F\u0082\u0001\u0004HIJK¨\u0006L"}, d2 = {"Lpr/b;", "Landroid/graphics/drawable/Drawable;", "Landroid/content/Context;", "context", "", "bgColorResId", "", "fontSp", "maxFontSp", "paddingHDp", "paddingVDp", "<init>", "(Landroid/content/Context;IFFFF)V", "getIntrinsicWidth", "()I", "getIntrinsicHeight", "left", "top", "right", "bottom", "", "setBounds", "(IIII)V", "Landroid/graphics/Canvas;", "canvas", "draw", "(Landroid/graphics/Canvas;)V", "getOpacity", "alpha", "setAlpha", "(I)V", "Landroid/graphics/ColorFilter;", "colorFilter", "setColorFilter", "(Landroid/graphics/ColorFilter;)V", "", "text", "c", "(Ljava/lang/String;)V", "defaultSp", "maxSp", "b", "(FF)F", "d", "()V", "a", "Landroid/content/Context;", "I", "F", "e", "Ljava/lang/String;", "Landroid/graphics/Rect;", "f", "Landroid/graphics/Rect;", "textBounds", "g", "paddingV", "h", "paddingH", "i", "intrinsicWidth", "j", "intrinsicHeight", "Landroid/graphics/Paint;", "k", "Landroid/graphics/Paint;", "()Landroid/graphics/Paint;", "bgPaint", "Landroid/text/TextPaint;", "l", "Landroid/text/TextPaint;", "textPaint", "Lpr/b$a;", "Lpr/b$b;", "Lpr/b$c;", "Lpr/b$d;", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public abstract class AbstractC3063b extends Drawable {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final int bgColorResId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final float fontSp;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final float maxFontSp;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public String text;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final Rect textBounds;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final float paddingV;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final float paddingH;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public int intrinsicWidth;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public int intrinsicHeight;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final Paint bgPaint;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final TextPaint textPaint;

    /* JADX INFO: renamed from: pr.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: TdBadgeDrawable.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lpr/b$b;", "Lpr/b;", "Landroid/content/Context;", "context", "", "maxFontSp", "<init>", "(Landroid/content/Context;F)V", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class C0463b extends AbstractC3063b {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0463b(Context context, float f) {
            super(context, j.e1, 11.0f, f, 6.0f, 4.0f, null);
            Intrinsics.j(context, "context");
        }
    }

    /* JADX INFO: renamed from: pr.b$c */
    /* JADX INFO: compiled from: TdBadgeDrawable.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\tJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0017\u001a\u0004\u0018\u00010\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lpr/b$c;", "Lpr/b;", "Landroid/content/Context;", "context", "", "resId", "<init>", "(Landroid/content/Context;I)V", "getIntrinsicWidth", "()I", "getIntrinsicHeight", "Landroid/graphics/Canvas;", "canvas", "", "draw", "(Landroid/graphics/Canvas;)V", "", "text", "c", "(Ljava/lang/String;)V", "Landroid/graphics/drawable/Drawable;", "m", "Landroid/graphics/drawable/Drawable;", "drawable", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c extends AbstractC3063b {

        /* JADX INFO: renamed from: m, reason: from kotlin metadata */
        public final Drawable drawable;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Context context, int i) {
            super(context, 0, 0.0f, 0.0f, 0.0f, 0.0f, 62, null);
            Intrinsics.j(context, "context");
            this.drawable = D2.b.getDrawable(context, i);
        }

        @Override // pr.AbstractC3063b
        public void c(String text) {
            Intrinsics.j(text, "text");
        }

        @Override // pr.AbstractC3063b, android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            Intrinsics.j(canvas, "canvas");
            Drawable drawable = this.drawable;
            if (drawable != null) {
                drawable.draw(canvas);
            }
        }

        @Override // pr.AbstractC3063b, android.graphics.drawable.Drawable
        public int getIntrinsicHeight() {
            Drawable drawable = this.drawable;
            if (drawable != null) {
                return drawable.getIntrinsicHeight();
            }
            return -1;
        }

        @Override // pr.AbstractC3063b, android.graphics.drawable.Drawable
        public int getIntrinsicWidth() {
            Drawable drawable = this.drawable;
            if (drawable != null) {
                return drawable.getIntrinsicWidth();
            }
            return -1;
        }
    }

    /* JADX INFO: renamed from: pr.b$d */
    /* JADX INFO: compiled from: TdBadgeDrawable.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lpr/b$d;", "Lpr/b;", "Landroid/content/Context;", "context", "", "maxFontSp", "<init>", "(Landroid/content/Context;F)V", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class d extends AbstractC3063b {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Context context, float f) {
            super(context, j.e1, 10.0f, f, 5.0f, 4.0f, null);
            Intrinsics.j(context, "context");
        }
    }

    public /* synthetic */ AbstractC3063b(Context context, int i, float f, float f2, float f3, float f4, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, i, f, f2, f3, f4);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Paint getBgPaint() {
        return this.bgPaint;
    }

    public final float b(float defaultSp, float maxSp) {
        float f = defaultSp * this.context.getResources().getDisplayMetrics().scaledDensity;
        float f2 = maxSp * this.context.getResources().getDisplayMetrics().density;
        return f > f2 ? f2 : f;
    }

    public void c(String text) {
        Intrinsics.j(text, "text");
        this.text = text;
        d();
    }

    public final void d() {
        Pair pairA;
        TextPaint textPaint = this.textPaint;
        String str = this.text;
        textPaint.getTextBounds(str, 0, str.length(), this.textBounds);
        if (this.text.length() <= 1) {
            float fH = kotlin.ranges.b.h(this.textBounds.width(), this.textBounds.height()) + (this.paddingV * 2);
            pairA = TuplesKt.a(Float.valueOf(fH), Float.valueOf(fH));
        } else {
            float f = 2;
            pairA = TuplesKt.a(Float.valueOf(this.textBounds.width() + (this.paddingH * f)), Float.valueOf(this.textBounds.height() + (this.paddingV * f)));
        }
        float fFloatValue = ((Number) pairA.c()).floatValue();
        float fFloatValue2 = ((Number) pairA.d()).floatValue();
        int i = (int) fFloatValue;
        this.intrinsicWidth = i;
        int i2 = (int) fFloatValue2;
        this.intrinsicHeight = i2;
        super.setBounds(0, 0, i, i2);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Intrinsics.j(canvas, "canvas");
        if (this.text.length() == 0) {
            return;
        }
        Rect bounds = getBounds();
        Intrinsics.i(bounds, "getBounds(...)");
        float fCenterX = bounds.centerX();
        float fCenterY = bounds.centerY();
        canvas.drawRoundRect(new RectF(bounds), bounds.height() / 2.0f, bounds.height() / 2.0f, this.bgPaint);
        canvas.drawText(this.text, fCenterX, fCenterY - ((this.textPaint.descent() + this.textPaint.ascent()) / 2), this.textPaint);
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.intrinsicHeight;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.intrinsicWidth;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public /* synthetic */ AbstractC3063b(Context context, int i, float f, float f2, float f3, float f4, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? -1 : i, (i2 & 4) != 0 ? 0.0f : f, (i2 & 8) != 0 ? 0.0f : f2, (i2 & 16) != 0 ? 0.0f : f3, (i2 & 32) != 0 ? 0.0f : f4, null);
    }

    /* JADX INFO: renamed from: pr.b$a */
    /* JADX INFO: compiled from: TdBadgeDrawable.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lpr/b$a;", "Lpr/b;", "Landroid/content/Context;", "context", "", "sizeDp", "<init>", "(Landroid/content/Context;I)V", "", "text", "", "c", "(Ljava/lang/String;)V", "getIntrinsicWidth", "()I", "getIntrinsicHeight", "Landroid/graphics/Canvas;", "canvas", "draw", "(Landroid/graphics/Canvas;)V", "m", "I", "sizePx", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class a extends AbstractC3063b {

        /* JADX INFO: renamed from: m, reason: from kotlin metadata */
        public final int sizePx;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context, int i) {
            super(context, j.e1, 0.0f, 0.0f, 0.0f, 0.0f, 60, null);
            Intrinsics.j(context, "context");
            this.sizePx = (int) (i * Resources.getSystem().getDisplayMetrics().density);
        }

        @Override // pr.AbstractC3063b
        public void c(String text) {
            Intrinsics.j(text, "text");
        }

        @Override // pr.AbstractC3063b, android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            Intrinsics.j(canvas, "canvas");
            int i = this.sizePx;
            float f = 2;
            canvas.drawCircle(i / f, i / f, i / f, getBgPaint());
        }

        @Override // pr.AbstractC3063b, android.graphics.drawable.Drawable
        public int getIntrinsicHeight() {
            return this.sizePx;
        }

        @Override // pr.AbstractC3063b, android.graphics.drawable.Drawable
        public int getIntrinsicWidth() {
            return this.sizePx;
        }

        public /* synthetic */ a(Context context, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(context, (i2 & 2) != 0 ? 4 : i);
        }
    }

    public AbstractC3063b(Context context, int i, float f, float f2, float f3, float f4) {
        float fB;
        this.context = context;
        this.bgColorResId = i;
        this.fontSp = f;
        this.maxFontSp = f2;
        this.text = "";
        this.textBounds = new Rect();
        this.paddingV = f4 * Resources.getSystem().getDisplayMetrics().density;
        this.paddingH = f3 * Resources.getSystem().getDisplayMetrics().density;
        this.intrinsicWidth = -1;
        this.intrinsicHeight = -1;
        Paint paint = new Paint(1);
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        if (i > 0) {
            paint.setColor(context.getColor(i));
        }
        this.bgPaint = paint;
        TextPaint textPaint = new TextPaint(1);
        textPaint.setStyle(style);
        textPaint.setColor(-1);
        textPaint.setTypeface(Typeface.DEFAULT_BOLD);
        textPaint.setTextAlign(Paint.Align.CENTER);
        if (f2 > 0.0f) {
            fB = b(f, f2);
        } else {
            fB = Resources.getSystem().getDisplayMetrics().scaledDensity * f;
        }
        textPaint.setTextSize(fB);
        this.textPaint = textPaint;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int alpha) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setBounds(int left, int top, int right, int bottom) {
    }
}
