package in;

import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.animation.AccelerateInterpolator;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import hn.c;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: PlusOptionButton.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001B'\b\u0005\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0012\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0015\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\u0016\u0010\u0014J\u0017\u0010\u0019\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u0017H\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\n¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010\u001f\u001a\u00020\r2\b\b\u0001\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010!\u001a\u00020\r2\b\b\u0001\u0010\u001e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b!\u0010\"J/\u0010'\u001a\u00020\r2\u0006\u0010#\u001a\u00020\u00062\u0006\u0010$\u001a\u00020\u00062\u0006\u0010%\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u0006H\u0014¢\u0006\u0004\b'\u0010(J\u0015\u0010*\u001a\u00020\r2\u0006\u0010)\u001a\u00020\u0006¢\u0006\u0004\b*\u0010\"J\u0015\u0010-\u001a\u00020\r2\u0006\u0010,\u001a\u00020+¢\u0006\u0004\b-\u0010.J\u001f\u00102\u001a\u00020\r2\u0006\u00100\u001a\u00020/2\b\b\u0002\u00101\u001a\u00020/¢\u0006\u0004\b2\u00103J\u001f\u00105\u001a\u00020\r2\u0006\u00104\u001a\u00020/2\b\b\u0002\u00101\u001a\u00020/¢\u0006\u0004\b5\u00103J\u001f\u00107\u001a\u00020\r2\u0006\u00106\u001a\u00020/2\b\b\u0002\u00101\u001a\u00020/¢\u0006\u0004\b7\u00103J\r\u00108\u001a\u00020\r¢\u0006\u0004\b8\u0010\u0011R\u0016\u0010:\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u00105R\u0016\u0010<\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u00105R\u0016\u0010=\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u00102R\u0016\u0010>\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00102R\u0014\u0010B\u001a\u00020?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u0014\u0010E\u001a\u00020C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010DR\u0014\u0010H\u001a\u00020F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u0010GR\u001b\u0010N\u001a\u00020I8DX\u0084\u0084\u0002¢\u0006\f\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010MR\u001b\u0010S\u001a\u00020O8DX\u0084\u0084\u0002¢\u0006\f\n\u0004\bP\u0010K\u001a\u0004\bQ\u0010RR\u001b\u0010V\u001a\u00020O8DX\u0084\u0084\u0002¢\u0006\f\n\u0004\bT\u0010K\u001a\u0004\bU\u0010RR\u0016\u00100\u001a\u00020/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010WR\u0016\u00104\u001a\u00020/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010WR\u0016\u00106\u001a\u00020/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010WR*\u0010^\u001a\u00020\u00062\u0006\u0010Z\u001a\u00020\u00068\u0006@GX\u0086\u000e¢\u0006\u0012\n\u0004\b[\u00102\u001a\u0004\b\\\u0010\u0014\"\u0004\b]\u0010\"R\"\u0010`\u001a\u00020/8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b_\u0010W\u001a\u0004\b`\u0010a\"\u0004\bb\u0010cR\u0016\u0010d\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00105\u0082\u0001\u0002ef¨\u0006g"}, d2 = {"Lin/s;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "width", "height", "", "configurePath", "(FF)V", "M", "()V", "H", "getBorderColor", "()I", "getTextColor", "getBackgroundColor", "Landroid/graphics/Canvas;", "canvas", "dispatchDraw", "(Landroid/graphics/Canvas;)V", "radius", "setCornerRadius", "(F)V", "color", "E", "(IF)V", "setBackgroundColor", "(I)V", "w", "h", "oldw", "oldh", "onSizeChanged", "(IIII)V", "index", "setNumberingIcon", "", "text", "setText", "(Ljava/lang/String;)V", "", "isSelect", "force", "I", "(ZZ)V", "isCorrect", "F", "isActive", "B", "R", "C", "cornerRadius", "D", "borderWidth", "clippedBackgroundColor", "borderColor", "Landroid/graphics/Path;", "G", "Landroid/graphics/Path;", "borderPath", "Landroid/graphics/Paint;", "Landroid/graphics/Paint;", "borderPaint", "Landroid/graphics/RectF;", "Landroid/graphics/RectF;", "cornerOval", "Landroid/widget/ImageView;", "J", "Lkotlin/Lazy;", "getNumberView", "()Landroid/widget/ImageView;", "numberView", "Landroid/widget/TextView;", "K", "getTitleTextView", "()Landroid/widget/TextView;", "titleTextView", "L", "getDescriptionTextView", "descriptionTextView", "Z", "N", "O", "value", "P", "getParticipationRate", "setParticipationRate", "participationRate", "Q", "isAnimated", "()Z", "setAnimated", "(Z)V", "animatedWidth", "Lin/n;", "Lin/x;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public abstract class s extends ConstraintLayout {

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public float cornerRadius;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public float borderWidth;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public int clippedBackgroundColor;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public int borderColor;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    public final Path borderPath;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    public final Paint borderPaint;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    public final RectF cornerOval;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    public final Lazy numberView;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    public final Lazy titleTextView;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    public final Lazy descriptionTextView;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    public boolean isSelect;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    public boolean isCorrect;

    /* JADX INFO: renamed from: O, reason: from kotlin metadata */
    public boolean isActive;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    public int participationRate;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    public boolean isAnimated;

    /* JADX INFO: renamed from: R, reason: from kotlin metadata */
    public float animatedWidth;

    public /* synthetic */ s(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, attributeSet, i);
    }

    public static final ImageView A(Context context, AttributeSet attributeSet, int i) {
        ImageView imageView = new ImageView(context, attributeSet, i);
        imageView.setLayoutParams(new ConstraintLayout.b(-2, -2));
        imageView.setId(2131366089);
        return imageView;
    }

    public static /* synthetic */ void C(s sVar, boolean z, boolean z2, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setActiveState");
        }
        if ((i & 2) != 0) {
            z2 = false;
        }
        sVar.B(z, z2);
    }

    public static /* synthetic */ void G(s sVar, boolean z, boolean z2, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setCorrectState");
        }
        if ((i & 2) != 0) {
            z2 = false;
        }
        sVar.F(z, z2);
    }

    public static /* synthetic */ void J(s sVar, boolean z, boolean z2, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setSelect");
        }
        if ((i & 2) != 0) {
            z2 = false;
        }
        sVar.I(z, z2);
    }

    public static final TextView L(Context context, AttributeSet attributeSet, int i) {
        TextView textView = new TextView(context, attributeSet, i);
        ConstraintLayout.b bVar = new ConstraintLayout.b(0, -2);
        bVar.a0 = true;
        textView.setLayoutParams(bVar);
        textView.setTextSize(1, 15.0f);
        textView.setTextColor(textView.getResources().getColor(2131100206, null));
        textView.setId(2131366090);
        textView.setIncludeFontPadding(false);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        return textView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void P(s sVar, ValueAnimator valueAnimator) {
        Intrinsics.j(valueAnimator, "it");
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.h(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        sVar.animatedWidth = ((Float) animatedValue).floatValue() * sVar.getWidth();
        sVar.invalidate();
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0025, code lost:
    
        if (r5.isActive != false) goto L8;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final int getBackgroundColor() {
        /*
            r5 = this;
            boolean r0 = r5.isSelect
            r1 = 2131100208(0x7f060230, float:1.781279E38)
            r2 = 1025758986(0x3d23d70a, float:0.04)
            r3 = 2131100167(0x7f060207, float:1.7812708E38)
            r4 = 1036831949(0x3dcccccd, float:0.1)
            if (r0 == 0) goto L1f
            boolean r0 = r5.isActive
            if (r0 == 0) goto L28
            boolean r0 = r5.isCorrect
            if (r0 == 0) goto L1b
        L18:
            r1 = r3
        L19:
            r2 = r4
            goto L28
        L1b:
            r1 = 2131100225(0x7f060241, float:1.7812825E38)
            goto L19
        L1f:
            boolean r0 = r5.isCorrect
            if (r0 == 0) goto L28
            boolean r0 = r5.isActive
            if (r0 == 0) goto L28
            goto L18
        L28:
            android.content.res.Resources r5 = r5.getResources()
            r0 = 0
            int r5 = r5.getColor(r1, r0)
            r0 = 255(0xff, float:3.57E-43)
            float r0 = (float) r0
            float r0 = r0 * r2
            int r0 = java.lang.Math.round(r0)
            int r5 = G2.a.k(r5, r0)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: in.s.getBackgroundColor():int");
    }

    private final int getBorderColor() {
        if (this.isSelect) {
            return this.isCorrect ? this.isActive ? 2131100167 : 2131100202 : this.isActive ? 2131100225 : 2131100202;
        }
        return 2131100193;
    }

    private final int getTextColor() {
        if (this.isCorrect) {
            return 2131100167;
        }
        return this.isSelect ? this.isActive ? 2131100225 : 2131100202 : this.isActive ? 2131100206 : 2131100202;
    }

    public static final TextView x(Context context, AttributeSet attributeSet, int i) {
        TextView textView = new TextView(context, attributeSet, i);
        textView.setLayoutParams(new ConstraintLayout.b(-2, -2));
        textView.setTypeface(textView.getTypeface(), 1);
        textView.setTextSize(1, 13.0f);
        textView.setIncludeFontPadding(false);
        textView.setVisibility(8);
        textView.setId(2131366088);
        return textView;
    }

    public final void B(boolean isActive, boolean force) {
        this.isActive = isActive;
        if (force) {
            R();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void E(int color, float width) {
        this.borderColor = color;
        this.borderWidth = width * Resources.getSystem().getDisplayMetrics().density;
        invalidate();
    }

    public final void F(boolean isCorrect, boolean force) {
        this.isCorrect = isCorrect;
        if (force) {
            R();
        }
    }

    public final void H() {
        if (this.isCorrect) {
            getNumberView().setImageResource(c.j.d.getIcon());
        } else if (this.isSelect) {
            if (this.isActive) {
                getNumberView().setImageResource(c.a.d.getIcon());
            } else {
                getNumberView().setImageResource(c.C0372c.d.getIcon());
            }
        }
    }

    public final void I(boolean isSelect, boolean force) {
        this.isSelect = isSelect;
        if (force) {
            R();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void M() {
        if (this.isAnimated) {
            this.animatedWidth = (this.participationRate / 100.0f) * getWidth();
            return;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, this.participationRate / 100.0f);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: in.r
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                s.P(this.C, valueAnimator);
            }
        });
        valueAnimatorOfFloat.setDuration(500L);
        valueAnimatorOfFloat.setInterpolator(new AccelerateInterpolator());
        valueAnimatorOfFloat.start();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void R() {
        int textColor = getTextColor();
        int borderColor = getBorderColor();
        int backgroundColor = getBackgroundColor();
        H();
        getTitleTextView().setTextColor(getResources().getColor(textColor, null));
        if (this.isCorrect || this.isSelect) {
            Wm.b.a(getTitleTextView(), true);
        }
        getDescriptionTextView().setTextColor(getResources().getColor(textColor, null));
        E(getResources().getColor(borderColor, null), 2.0f);
        setBackgroundColor(backgroundColor);
    }

    public final void configurePath(float width, float height) {
        RectF rectF = this.cornerOval;
        if (rectF.right == width && rectF.bottom == height) {
            return;
        }
        rectF.right = width;
        rectF.bottom = height;
        float[] fArr = new float[8];
        for (int i = 0; i < 8; i++) {
            fArr[i] = this.cornerRadius;
        }
        this.borderPath.rewind();
        this.borderPath.addRoundRect(this.cornerOval, fArr, Path.Direction.CW);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        Intrinsics.j(canvas, "canvas");
        configurePath(getWidth(), getHeight());
        if (this.cornerRadius >= 0.0f) {
            canvas.clipPath(this.borderPath);
        }
        if (this.clippedBackgroundColor != 0) {
            float f = this.animatedWidth;
            float height = getHeight();
            Paint paint = new Paint();
            paint.setColor(this.clippedBackgroundColor);
            Unit unit = Unit.a;
            canvas2 = canvas;
            canvas2.drawRect(0.0f, 0.0f, f, height, paint);
        } else {
            canvas2 = canvas;
        }
        super.dispatchDraw(canvas2);
        this.borderPaint.setColor(this.borderColor);
        this.borderPaint.setStrokeWidth(this.borderWidth);
        canvas2.drawPath(this.borderPath, this.borderPaint);
    }

    public final TextView getDescriptionTextView() {
        return (TextView) this.descriptionTextView.getValue();
    }

    public final ImageView getNumberView() {
        return (ImageView) this.numberView.getValue();
    }

    public final int getParticipationRate() {
        return this.participationRate;
    }

    public final TextView getTitleTextView() {
        return (TextView) this.titleTextView.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onSizeChanged(int w, int h, int oldw, int oldh) {
        int i;
        if (w == oldw || (i = this.participationRate) <= 0) {
            return;
        }
        this.animatedWidth = (i / 100.0f) * w;
        invalidate();
    }

    public final void setAnimated(boolean z) {
        this.isAnimated = z;
    }

    public void setBackgroundColor(int color) {
        if (this.clippedBackgroundColor != color) {
            this.clippedBackgroundColor = color;
            this.animatedWidth = 0.0f;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setCornerRadius(float radius) {
        this.cornerRadius = radius;
        invalidate();
    }

    public final void setNumberingIcon(int index) {
        getNumberView().setImageResource(hn.c.INSTANCE.a(String.valueOf(index + 1)).getIcon());
    }

    @SuppressLint({"SetTextI18n"})
    public final void setParticipationRate(int i) {
        this.participationRate = i;
        if (i >= 0) {
            getDescriptionTextView().setText(i + "%");
            s50.h.o(getDescriptionTextView());
        } else {
            s50.h.e(getDescriptionTextView());
        }
        M();
    }

    public final void setText(String text) {
        Intrinsics.j(text, "text");
        getTitleTextView().setText(text);
    }

    @JvmOverloads
    public s(final Context context, final AttributeSet attributeSet, final int i) {
        super(context, attributeSet, i);
        this.cornerRadius = -1.0f;
        this.borderPath = new Path();
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        this.borderPaint = paint;
        this.cornerOval = new RectF();
        this.numberView = LazyKt__LazyJVMKt.b(new Function0() { // from class: in.o
            public final Object invoke() {
                return s.A(context, attributeSet, i);
            }
        });
        this.titleTextView = LazyKt__LazyJVMKt.b(new Function0() { // from class: in.p
            public final Object invoke() {
                return s.L(context, attributeSet, i);
            }
        });
        this.descriptionTextView = LazyKt__LazyJVMKt.b(new Function0() { // from class: in.q
            public final Object invoke() {
                return s.x(context, attributeSet, i);
            }
        });
        this.isActive = true;
        this.participationRate = -1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, Kd.a.v0);
        Intrinsics.i(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.cornerRadius = typedArrayObtainStyledAttributes.getDimension(3, -1.0f);
        this.borderWidth = typedArrayObtainStyledAttributes.getDimension(1, 0.0f);
        this.borderColor = typedArrayObtainStyledAttributes.getColor(0, 0);
        this.clippedBackgroundColor = typedArrayObtainStyledAttributes.getColor(2, 0);
        Unit unit = Unit.a;
        typedArrayObtainStyledAttributes.recycle();
    }
}
