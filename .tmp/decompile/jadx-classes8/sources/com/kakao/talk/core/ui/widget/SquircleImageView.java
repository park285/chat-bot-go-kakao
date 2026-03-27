package com.kakao.talk.core.ui.widget;

import IZ.a2;
import Kp.e;
import Kp.n;
import S2.j;
import W40.d;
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
import androidx.appcompat.widget.AppCompatImageView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ry0.C1100y;

/* JADX INFO: compiled from: SquircleImageView.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0017\u0018\u0000 K2\u00020\u0001:\u0001LB'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0012\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b\u0012\u0010\u0011J/\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u0019H\u0014¢\u0006\u0004\b\u001d\u0010\u001cJ\u001b\u0010 \u001a\u00020\f2\f\b\u0001\u0010\u001f\u001a\u00020\u001e\"\u00020\u0006¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\f2\b\b\u0001\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b\"\u0010!R \u0010'\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010$\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010+\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010-\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010*R\u0014\u00101\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0014\u00103\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00100R\u0014\u00105\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00100R\u0016\u00108\u001a\u0002068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u0010/R\u0016\u0010:\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u00107R\u0016\u0010<\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010*R\u0016\u0010>\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u00107R\"\u0010F\u001a\u00020?8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\u0016\u0010J\u001a\u00020G8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010I¨\u0006M"}, d2 = {"Lcom/kakao/talk/core/ui/widget/SquircleImageView;", "Landroidx/appcompat/widget/AppCompatImageView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "width", "height", "", "updatePath", "(II)V", "color", "setBorderColor", "(I)V", "setFillColor", "w", "h", "oldw", "oldh", "onSizeChanged", "(IIII)V", "Landroid/graphics/Canvas;", "canvas", "draw", "(Landroid/graphics/Canvas;)V", "onDraw", "", "resIds", "setGlassDrawable", "([I)V", "setGlassDrawables", "", "Landroid/graphics/drawable/Drawable;", "C", "Ljava/util/List;", "glassDrawables", "Landroid/graphics/Paint;", "D", "Landroid/graphics/Paint;", "maskPaint", "E", "borderPaint", "Landroid/graphics/Path;", "F", "Landroid/graphics/Path;", "maskPath", "G", "fillPath", "H", "borderPath", "", "I", "borderWidth", "J", "fillColor", "K", "fillPaint", "L", "borderColor", "", "M", "Z", "getBorderEnable", "()Z", "setBorderEnable", "(Z)V", "borderEnable", "Lcom/kakao/talk/core/ui/widget/SquircleImageView$a$a;", "N", "Lcom/kakao/talk/core/ui/widget/SquircleImageView$a$a;", "maskType", "O", "a", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public class SquircleImageView extends AppCompatImageView {
    public static final int P = 8;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public List<? extends Drawable> glassDrawables;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public Paint maskPaint;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public Paint borderPaint;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public final Path maskPath;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    public final Path fillPath;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    public final Path borderPath;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    public float borderWidth;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    public int fillColor;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    public Paint fillPaint;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    public int borderColor;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    public boolean borderEnable;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    public Companion.EnumC0279a maskType;

    /* JADX INFO: compiled from: SquircleImageView.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Companion.EnumC0279a.values().length];
            try {
                iArr[Companion.EnumC0279a.Whole.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Companion.EnumC0279a.LeftTop.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Companion.EnumC0279a.LeftBottom.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Companion.EnumC0279a.RightBottom.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            a = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SquircleImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.j(context, "context");
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void updatePath(int width, int height) throws NoWhenBranchMatchedException {
        if (width == 0 || height == 0) {
            return;
        }
        int i = b.a[this.maskType.ordinal()];
        int i2 = 1;
        if (i == 1) {
            i2 = 0;
        } else if (i != 2) {
            i2 = 3;
            if (i == 3) {
                i2 = 2;
            } else if (i != 4) {
                throw new NoWhenBranchMatchedException();
            }
        }
        Path pathB = C1100y.b(i2);
        Path path = this.maskPath;
        path.reset();
        path.set(pathB);
        Path path2 = this.borderPath;
        path2.reset();
        path2.set(pathB);
        if (this.fillColor != 0) {
            Path path3 = this.fillPath;
            path3.reset();
            path3.set(pathB);
        }
        float f = width;
        float f2 = height;
        C1100y.c(this.maskPath, f, f2, 0.0f);
        if (this.fillColor != 0) {
            C1100y.c(this.fillPath, f, f2, 0.0f);
        }
        Path path4 = this.borderPath;
        float f3 = this.borderWidth;
        C1100y.c(path4, f - f3, f2 - f3, f3 / 2.0f);
        this.maskPath.setFillType(Path.FillType.EVEN_ODD);
        this.maskPath.addRect(new RectF(0.0f, 0.0f, f, f2), Path.Direction.CW);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void draw(Canvas canvas) {
        Intrinsics.j(canvas, "canvas");
        int width = getWidth();
        int height = getHeight();
        if (this.fillColor != 0) {
            canvas.drawPath(this.fillPath, this.fillPaint);
        }
        int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, width, height, null);
        super/*android.view.View*/.draw(canvas);
        canvas.drawPath(this.maskPath, this.maskPaint);
        canvas.restoreToCount(iSaveLayer);
    }

    public final boolean getBorderEnable() {
        return this.borderEnable;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onDraw(Canvas canvas) {
        List<? extends Drawable> list;
        Intrinsics.j(canvas, "canvas");
        super/*android.view.View*/.onDraw(canvas);
        List<? extends Drawable> list2 = this.glassDrawables;
        if (list2 != null && !list2.isEmpty() && (list = this.glassDrawables) != null) {
            for (Drawable drawable : list) {
                if (drawable != null) {
                    drawable.setBounds(0, 0, getWidth(), getHeight());
                }
                if (drawable != null) {
                    drawable.draw(canvas);
                }
            }
        }
        if (this.borderEnable) {
            canvas.drawPath(this.borderPath, this.borderPaint);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void onSizeChanged(int w, int h, int oldw, int oldh) throws NoWhenBranchMatchedException {
        updatePath(w, h);
    }

    public final void setBorderColor(int color) {
        this.borderColor = color;
        this.borderPaint.setColor(color);
    }

    public final void setBorderEnable(boolean z) {
        this.borderEnable = z;
    }

    public final void setFillColor(int color) {
        this.fillColor = color;
        this.fillPaint.setColor(color);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setGlassDrawable(int... resIds) {
        Intrinsics.j(resIds, "resIds");
        ArrayList arrayList = new ArrayList();
        for (int i : resIds) {
            if (i != 0) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(D2.b.getDrawable(getContext(), ((Number) it.next()).intValue()));
        }
        this.glassDrawables = arrayList2;
        invalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setGlassDrawables(int[] resIds) {
        Intrinsics.j(resIds, "resIds");
        ArrayList arrayList = new ArrayList();
        for (int i : resIds) {
            if (i != 0) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(D2.b.getDrawable(getContext(), ((Number) it.next()).intValue()));
        }
        this.glassDrawables = arrayList2;
        invalidate();
    }

    public /* synthetic */ SquircleImageView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SquircleImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.j(context, "context");
        this.maskPaint = new Paint();
        this.borderPaint = new Paint();
        this.maskPath = new Path();
        this.fillPath = new Path();
        this.borderPath = new Path();
        this.borderWidth = Resources.getSystem().getDisplayMetrics().density * 0.5f;
        this.fillPaint = new Paint();
        this.borderEnable = true;
        this.maskType = Companion.EnumC0279a.Whole;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, n.d);
            this.fillColor = typedArrayObtainStyledAttributes.getColor(n.h, 0);
            this.borderColor = typedArrayObtainStyledAttributes.getColor(n.e, 0);
            this.borderWidth = typedArrayObtainStyledAttributes.getDimension(n.g, this.borderWidth);
            this.borderEnable = typedArrayObtainStyledAttributes.getBoolean(n.f, true);
            this.maskType = Companion.EnumC0279a.INSTANCE.a(typedArrayObtainStyledAttributes.getInt(n.i, 0));
            typedArrayObtainStyledAttributes.recycle();
        }
        if (this.fillColor != 0) {
            Paint paint = this.fillPaint;
            paint.setStyle(Paint.Style.FILL);
            paint.setAntiAlias(true);
            paint.setColor(this.fillColor);
        }
        Paint paint2 = this.maskPaint;
        paint2.setAntiAlias(true);
        paint2.setColor(-16777216);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        Paint paint3 = this.borderPaint;
        paint3.setAntiAlias(true);
        paint3.setStyle(Paint.Style.STROKE);
        int color = this.borderColor;
        if (color == 0) {
            if (a2.m.c().b0(d.d(context))) {
                color = D2.b.getColor(context, j.Z);
            } else {
                color = D2.b.getColor(context, e.c);
            }
        }
        paint3.setColor(color);
        this.borderPaint.setStrokeWidth(this.borderWidth);
    }
}
