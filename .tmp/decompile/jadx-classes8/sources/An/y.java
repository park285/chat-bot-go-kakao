package An;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.view.View;
import com.kakao.talk.bubble.universal.data.model.UniversalLinkData;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import sn.UniversalViewRenderState;
import wn.UniversalContentData;
import wn.UniversalStyleData;
import wn.UniversalViewData;

/* JADX INFO: compiled from: UniversalViewLine.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001(B\u0011\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J)\u0010\u000e\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u0016H\u0014¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001d\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010!\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010$\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010'\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010&¨\u0006)"}, d2 = {"LAn/y;", "Landroid/view/View;", "Lsn/q;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Lwn/j;", "viewData", "Lsn/p;", "state", "Lcom/kakao/talk/bubble/universal/data/model/UniversalLinkData;", "fallbackLink", "", "e", "(Lwn/j;Lsn/p;Lcom/kakao/talk/bubble/universal/data/model/UniversalLinkData;)Z", "", "wSpec", "hSpec", "", "onMeasure", "(II)V", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "Landroid/graphics/Paint;", "C", "Landroid/graphics/Paint;", "paint", "LAn/y$a;", "D", "LAn/y$a;", "lineType", "E", "I", "lineColor", "", "F", "lineWidthPx", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class y extends View implements sn.q {

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public final Paint paint;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public a lineType;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public int lineColor;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public float lineWidthPx;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: UniversalViewLine.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"LAn/y$a;", "", "<init>", "(Ljava/lang/String;I)V", "SOLID", "DASH", "DOT", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;
        public static final a SOLID = new a("SOLID", 0);
        public static final a DASH = new a("DASH", 1);
        public static final a DOT = new a("DOT", 2);

        private static final /* synthetic */ a[] $values() {
            return new a[]{SOLID, DASH, DOT};
        }

        static {
            a[] aVarArr$values = $values();
            $VALUES = aVarArr$values;
            $ENTRIES = EnumEntriesKt.a(aVarArr$values);
        }

        private a(String str, int i) {
        }

        public static EnumEntries<a> getEntries() {
            return $ENTRIES;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }
    }

    /* JADX INFO: compiled from: UniversalViewLine.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[a.values().length];
            try {
                iArr[a.SOLID.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[a.DASH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[a.DOT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public y(Context context) {
        super(context);
        Intrinsics.j(context, "context");
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(Resources.getSystem().getDisplayMetrics().density * 0.5f);
        this.paint = paint;
        this.lineType = a.SOLID;
        this.lineColor = -16777216;
        this.lineWidthPx = paint.getStrokeWidth();
    }

    public static final Unit b(UniversalViewRenderState universalViewRenderState, UniversalViewData universalViewData, UniversalLinkData universalLinkData, View view) {
        UniversalLinkData link;
        Intrinsics.j(view, "it");
        m clickDelegate = universalViewRenderState.getClickDelegate();
        UniversalContentData contentData = universalViewData.getContentData();
        if (contentData != null && (link = contentData.getLink()) != null) {
            universalLinkData = link;
        }
        clickDelegate.a(universalLinkData, universalViewData.getValidCid(), universalViewData.getTid());
        return Unit.a;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // sn.q
    public boolean e(final UniversalViewData viewData, final UniversalViewRenderState state, final UniversalLinkData fallbackLink) throws NoWhenBranchMatchedException {
        DashPathEffect dashPathEffect;
        Integer numU;
        Intrinsics.j(viewData, "viewData");
        Intrinsics.j(state, "state");
        UniversalStyleData style = viewData.getLayoutData().getStyle();
        DashPathEffect dashPathEffect2 = null;
        String lineType = style != null ? style.getLineType() : null;
        this.lineType = Intrinsics.e(lineType, "dash") ? a.DASH : Intrinsics.e(lineType, "dot") ? a.DOT : a.SOLID;
        un.b bVar = un.b.a;
        Context context = getContext();
        Intrinsics.i(context, "getContext(...)");
        UniversalStyleData style2 = viewData.getLayoutData().getStyle();
        Integer numA = bVar.a(context, style2 != null ? style2.getColor() : null);
        int iIntValue = numA != null ? numA.intValue() : -16777216;
        this.lineColor = iIntValue;
        this.paint.setColor(iIntValue);
        Paint paint = this.paint;
        String height = viewData.getLayoutData().getHeight();
        paint.setStrokeWidth((height == null || (numU = iy0.r.u(height)) == null) ? this.lineWidthPx : numU.floatValue() * Resources.getSystem().getDisplayMetrics().density);
        Paint paint2 = this.paint;
        int i = b.a[this.lineType.ordinal()];
        if (i != 1) {
            if (i == 2) {
                dashPathEffect = new DashPathEffect(new float[]{10.0f, 10.0f}, 0.0f);
            } else {
                if (i != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                dashPathEffect = new DashPathEffect(new float[]{6.0f, 6.0f}, 0.0f);
            }
            dashPathEffect2 = dashPathEffect;
        }
        paint2.setPathEffect(dashPathEffect2);
        requestLayout();
        invalidate();
        s50.h.m(this, 0L, new Function1() { // from class: An.x
            public final Object invoke(Object obj) {
                return y.b(state, viewData, fallbackLink, (View) obj);
            }
        }, 1, (Object) null);
        return true;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Intrinsics.j(canvas, "canvas");
        super.onDraw(canvas);
        float paddingTop = getPaddingTop() + (this.paint.getStrokeWidth() / 2);
        canvas.drawLine(getPaddingLeft(), paddingTop, getWidth() - getPaddingRight(), paddingTop, this.paint);
    }

    @Override // android.view.View
    public void onMeasure(int wSpec, int hSpec) {
        setMeasuredDimension(View.MeasureSpec.getSize(wSpec), View.resolveSize(((int) this.paint.getStrokeWidth()) + getPaddingTop() + getPaddingBottom(), hSpec));
    }
}
