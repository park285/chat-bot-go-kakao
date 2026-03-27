package An;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.kakao.talk.bubble.universal.data.model.UniversalLinkData;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import sn.UniversalViewRenderState;
import wn.UniversalContentData;
import wn.UniversalViewData;

/* JADX INFO: compiled from: UniversalViewCoupon.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b1\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J)\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020\u001d2\u0006\u0010!\u001a\u00020 H\u0014¢\u0006\u0004\b\"\u0010#R\u0014\u0010'\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010)\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010&R\u0014\u0010-\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010/\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010,R\u0014\u00103\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u00107\u001a\u0002048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0014\u00109\u001a\u0002048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00106R\u0014\u0010;\u001a\u0002048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u00106R\u0014\u0010?\u001a\u00020<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u0014\u0010A\u001a\u00020<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010>R\u0014\u0010C\u001a\u00020<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010>R\u0014\u0010E\u001a\u00020<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010>R\u0014\u0010G\u001a\u00020<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010>R\u0014\u0010I\u001a\u00020<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010>R\u0014\u0010K\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010.R\u0016\u0010M\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010.R\u0016\u0010O\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010.R\u001b\u0010T\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010SR\u001b\u0010W\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bU\u0010Q\u001a\u0004\bV\u0010SR\u001b\u0010Z\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bX\u0010Q\u001a\u0004\bY\u0010SR\u0014\u0010\\\u001a\u00020\u00138\u0002X\u0082D¢\u0006\u0006\n\u0004\b[\u0010.R\u0014\u0010^\u001a\u00020\u00138\u0002X\u0082D¢\u0006\u0006\n\u0004\b]\u0010.R\u0016\u0010`\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u00108R\u001b\u0010c\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\ba\u0010Q\u001a\u0004\bb\u0010SR\u0016\u0010f\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010eR\u0016\u0010h\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010eR\u0014\u0010j\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bi\u00108R\u0014\u0010l\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bk\u00108¨\u0006m"}, d2 = {"LAn/t;", "Landroid/widget/LinearLayout;", "Lsn/q;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lwn/j;", "viewData", "Lsn/p;", "state", "", "o", "(Lwn/j;Lsn/p;)Z", "color", "", "alpha", "k", "(IF)I", "Lcom/kakao/talk/bubble/universal/data/model/UniversalLinkData;", "fallbackLink", "e", "(Lwn/j;Lsn/p;Lcom/kakao/talk/bubble/universal/data/model/UniversalLinkData;)Z", "widthMeasureSpec", "heightMeasureSpec", "", "onMeasure", "(II)V", "Landroid/graphics/Canvas;", "canvas", "dispatchDraw", "(Landroid/graphics/Canvas;)V", "Landroid/view/View;", "C", "Landroid/view/View;", "leftLayout", "D", "rightLayout", "Landroid/widget/TextView;", "E", "Landroid/widget/TextView;", "title", "F", "desc", "Landroid/widget/ImageView;", "G", "Landroid/widget/ImageView;", "couponIcon", "Landroid/graphics/Paint;", "H", "Landroid/graphics/Paint;", "borderPaint", "I", "dashPaint", "J", "fillPaint", "Landroid/graphics/Path;", "K", "Landroid/graphics/Path;", "punchHolePath", "L", "holePath", "M", "outlinePath", "N", "clipPath", "O", "leftFillPath", "P", "rightFillPath", "Q", "cornerRadius", "R", "punchHoleSize", "S", "rightAreaWidth", "T", "Lkotlin/Lazy;", "getGRAY900s", "()I", "GRAY900s", "U", "getGRAY550s", "GRAY550s", "V", "getGRAY150a", "GRAY150a", "W", "BG_ALPHA", "V0", "BORDER_ALPHA", "i1", "baseThemeColor", "x1", "getDefaultBlue", "defaultBlue", "y1", "Z", "isRich", "A1", "hasDesc", "B1", "HEIGHT_WITH_DESC", "C1", "HEIGHT_WITHOUT_DESC", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class t extends LinearLayout implements sn.q {

    /* JADX INFO: renamed from: A1, reason: from kotlin metadata */
    public boolean hasDesc;

    /* JADX INFO: renamed from: B1, reason: from kotlin metadata */
    public final int HEIGHT_WITH_DESC;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public final View leftLayout;

    /* JADX INFO: renamed from: C1, reason: from kotlin metadata */
    public final int HEIGHT_WITHOUT_DESC;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public final View rightLayout;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public final TextView title;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public final TextView desc;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    public final ImageView couponIcon;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    public final Paint borderPaint;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    public final Paint dashPaint;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    public final Paint fillPaint;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    public final Path punchHolePath;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    public final Path holePath;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    public final Path outlinePath;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    public final Path clipPath;

    /* JADX INFO: renamed from: O, reason: from kotlin metadata */
    public final Path leftFillPath;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    public final Path rightFillPath;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    public final float cornerRadius;

    /* JADX INFO: renamed from: R, reason: from kotlin metadata */
    public float punchHoleSize;

    /* JADX INFO: renamed from: S, reason: from kotlin metadata */
    public float rightAreaWidth;

    /* JADX INFO: renamed from: T, reason: from kotlin metadata */
    public final Lazy GRAY900s;

    /* JADX INFO: renamed from: U, reason: from kotlin metadata */
    public final Lazy GRAY550s;

    /* JADX INFO: renamed from: V, reason: from kotlin metadata */
    public final Lazy GRAY150a;

    /* JADX INFO: renamed from: V0, reason: from kotlin metadata */
    public final float BORDER_ALPHA;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    public final float BG_ALPHA;

    /* JADX INFO: renamed from: i1, reason: from kotlin metadata */
    public int baseThemeColor;

    /* JADX INFO: renamed from: x1, reason: from kotlin metadata */
    public final Lazy defaultBlue;

    /* JADX INFO: renamed from: y1, reason: from kotlin metadata */
    public boolean isRich;

    public /* synthetic */ t(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    private final int getDefaultBlue() {
        return ((Number) this.defaultBlue.getValue()).intValue();
    }

    private final int getGRAY150a() {
        return ((Number) this.GRAY150a.getValue()).intValue();
    }

    private final int getGRAY550s() {
        return ((Number) this.GRAY550s.getValue()).intValue();
    }

    private final int getGRAY900s() {
        return ((Number) this.GRAY900s.getValue()).intValue();
    }

    public static final int h(Context context) {
        return W40.d.e(context, 2131100100);
    }

    public static final int i(Context context) {
        return W40.d.e(context, 2131100107);
    }

    public static final int j(Context context) {
        return W40.d.e(context, 2131100113);
    }

    private final int k(int color, float alpha) {
        return (kotlin.ranges.b.r((int) (255 * alpha), 0, 255) << 24) | (color & 16777215);
    }

    public static final int l(Context context) {
        return W40.d.e(context, 2131100068);
    }

    public static final Unit m(UniversalViewRenderState universalViewRenderState, UniversalLinkData universalLinkData, UniversalViewData universalViewData, View view) {
        Intrinsics.j(view, "it");
        universalViewRenderState.getClickDelegate().a(universalLinkData, universalViewData.getValidCid(), universalViewData.getTid());
        return Unit.a;
    }

    public static final Unit n(UniversalViewRenderState universalViewRenderState, UniversalLinkData universalLinkData, UniversalViewData universalViewData, View view) {
        Intrinsics.j(view, "it");
        universalViewRenderState.getClickDelegate().a(universalLinkData, universalViewData.getValidCid() + "_action", universalViewData.getTid());
        return Unit.a;
    }

    private final boolean o(UniversalViewData viewData, UniversalViewRenderState state) {
        UniversalLinkData link;
        UniversalContentData contentData = viewData.getContentData();
        String t = contentData != null ? contentData.getT() : null;
        return (t == null || StringsKt__StringsKt.z0(t) || (link = viewData.getContentData().getLink()) == null || !link.i()) ? false : true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        Intrinsics.j(canvas, "canvas");
        float width = getWidth();
        float height = getHeight();
        if (width <= 0.0f || height <= 0.0f) {
            return;
        }
        float f = width - this.rightAreaWidth;
        float strokeWidth = this.borderPaint.getStrokeWidth() / 2.0f;
        float f2 = this.punchHoleSize / 2.0f;
        this.clipPath.reset();
        Path path = this.clipPath;
        float f3 = width - strokeWidth;
        float f4 = height - strokeWidth;
        RectF rectF = new RectF(strokeWidth, strokeWidth, f3, f4);
        float f5 = this.cornerRadius;
        Path.Direction direction = Path.Direction.CW;
        path.addRoundRect(rectF, f5, f5, direction);
        this.holePath.reset();
        this.holePath.addCircle(f, strokeWidth, f2, direction);
        this.holePath.addCircle(f, f4, f2, direction);
        canvas.save();
        canvas.clipPath(this.clipPath);
        this.fillPaint.setColor(k(this.baseThemeColor, this.BG_ALPHA));
        this.rightFillPath.reset();
        this.rightFillPath.addRect(new RectF(f, strokeWidth, f3, f4), direction);
        Path path2 = this.rightFillPath;
        Path path3 = this.holePath;
        Path.Op op2 = Path.Op.DIFFERENCE;
        path2.op(path3, op2);
        canvas.drawPath(this.rightFillPath, this.fillPaint);
        if (this.isRich) {
            this.leftFillPath.reset();
            this.leftFillPath.addRect(new RectF(strokeWidth, strokeWidth, f, f4), direction);
            this.leftFillPath.op(this.holePath, op2);
            canvas.drawPath(this.leftFillPath, this.fillPaint);
        }
        this.punchHolePath.reset();
        float f6 = 2;
        this.punchHolePath.moveTo(f, strokeWidth + f2 + (Resources.getSystem().getDisplayMetrics().density * f6));
        this.punchHolePath.lineTo(f, (f4 - f2) - (f6 * Resources.getSystem().getDisplayMetrics().density));
        canvas.drawPath(this.punchHolePath, this.dashPaint);
        canvas.restore();
        this.outlinePath.reset();
        Path path4 = this.outlinePath;
        RectF rectF2 = new RectF(strokeWidth, strokeWidth, f3, f4);
        float f7 = this.cornerRadius;
        path4.addRoundRect(rectF2, f7, f7, direction);
        this.outlinePath.op(this.holePath, op2);
        canvas.drawPath(this.outlinePath, this.borderPaint);
        super.dispatchDraw(canvas);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x005b  */
    @Override // sn.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean e(final wn.UniversalViewData r12, final sn.UniversalViewRenderState r13, final com.kakao.talk.bubble.universal.data.model.UniversalLinkData r14) {
        /*
            Method dump skipped, instruction units count: 304
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: An.t.e(wn.j, sn.p, com.kakao.talk.bubble.universal.data.model.UniversalLinkData):boolean");
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        int size = View.MeasureSpec.getSize(widthMeasureSpec);
        int measuredHeight = getMeasuredHeight();
        this.rightAreaWidth = measuredHeight;
        this.leftLayout.measure(View.MeasureSpec.makeMeasureSpec(kotlin.ranges.b.h(size - measuredHeight, 0), 1073741824), View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824));
        this.rightLayout.measure(View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824), View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824));
        setMeasuredDimension(size, measuredHeight);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public t(final Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.j(context, "context");
        Paint paint = new Paint(1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        float f = (float) 0.5d;
        paint.setStrokeWidth(Resources.getSystem().getDisplayMetrics().density * f);
        this.borderPaint = paint;
        Paint paint2 = new Paint(1);
        paint2.setStyle(style);
        paint2.setStrokeWidth(f * Resources.getSystem().getDisplayMetrics().density);
        paint2.setPathEffect(new DashPathEffect(new float[]{6.0f, 4.0f}, 0.0f));
        this.dashPaint = paint2;
        Paint paint3 = new Paint(1);
        paint3.setStyle(Paint.Style.FILL);
        this.fillPaint = paint3;
        this.punchHolePath = new Path();
        this.holePath = new Path();
        this.outlinePath = new Path();
        this.clipPath = new Path();
        this.leftFillPath = new Path();
        this.rightFillPath = new Path();
        this.cornerRadius = 6 * Resources.getSystem().getDisplayMetrics().density;
        this.punchHoleSize = 11 * Resources.getSystem().getDisplayMetrics().density;
        this.GRAY900s = LazyKt__LazyJVMKt.b(new Function0() { // from class: An.n
            public final Object invoke() {
                return Integer.valueOf(t.j(context));
            }
        });
        this.GRAY550s = LazyKt__LazyJVMKt.b(new Function0() { // from class: An.o
            public final Object invoke() {
                return Integer.valueOf(t.i(context));
            }
        });
        this.GRAY150a = LazyKt__LazyJVMKt.b(new Function0() { // from class: An.p
            public final Object invoke() {
                return Integer.valueOf(t.h(context));
            }
        });
        this.BG_ALPHA = 0.05f;
        this.BORDER_ALPHA = 0.2f;
        this.defaultBlue = LazyKt__LazyJVMKt.b(new Function0() { // from class: An.q
            public final Object invoke() {
                return Integer.valueOf(t.l(context));
            }
        });
        this.HEIGHT_WITH_DESC = (int) (52 * Resources.getSystem().getDisplayMetrics().density);
        this.HEIGHT_WITHOUT_DESC = (int) (36 * Resources.getSystem().getDisplayMetrics().density);
        setOrientation(0);
        LayoutInflater.from(context).inflate(2131561641, (ViewGroup) this, true);
        this.leftLayout = findViewById(2131364956);
        this.title = (TextView) findViewById(2131367154);
        this.desc = (TextView) findViewById(2131363178);
        this.couponIcon = (ImageView) findViewById(2131363037);
        this.rightLayout = findViewById(2131366249);
        setBackground(null);
        setWillNotDraw(false);
    }
}
