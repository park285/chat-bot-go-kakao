package An;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.google.android.flexbox.FlexboxLayout;
import com.kakao.talk.bubble.universal.data.model.UniversalChipData;
import com.kakao.talk.bubble.universal.data.model.UniversalLinkData;
import com.kakao.talk.util.view.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import sn.UniversalViewRenderState;
import wn.UniversalContentData;
import wn.UniversalStyleData;
import wn.UniversalViewData;

/* JADX INFO: compiled from: UniversalViewChipList.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b\u0014\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B'\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ)\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\bH\u0014¢\u0006\u0004\b\u0018\u0010\u0019J9\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u001c\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\u00172\u0006\u0010\u0015\u001a\u00020\bH\u0002¢\u0006\u0004\b \u0010!J\u001b\u0010\"\u001a\u00020\u0017*\u00020\u001d2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\"\u0010#J\u001b\u0010%\u001a\u00020\u0017*\u00020\u001d2\u0006\u0010$\u001a\u00020\fH\u0002¢\u0006\u0004\b%\u0010&R\"\u0010.\u001a\u00020'8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\"\u00102\u001a\u00020'8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b/\u0010)\u001a\u0004\b0\u0010+\"\u0004\b1\u0010-R\"\u00106\u001a\u00020'8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b3\u0010)\u001a\u0004\b4\u0010+\"\u0004\b5\u0010-R\u0016\u00108\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u0010\u001eR\u0014\u0010:\u001a\u00020\b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b9\u0010\u001e¨\u0006;"}, d2 = {"LAn/l;", "Lcom/google/android/flexbox/FlexboxLayout;", "Lcom/kakao/talk/util/view/a;", "Lsn/q;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lwn/j;", "viewData", "Lsn/p;", "state", "Lcom/kakao/talk/bubble/universal/data/model/UniversalLinkData;", "fallbackLink", "", "e", "(Lwn/j;Lsn/p;Lcom/kakao/talk/bubble/universal/data/model/UniversalLinkData;)Z", "widthMeasureSpec", "heightMeasureSpec", "", "onMeasure", "(II)V", "Lcom/kakao/talk/bubble/universal/data/model/UniversalChipData;", "chipData", "index", "LAn/g;", "I", "(Lcom/kakao/talk/bubble/universal/data/model/UniversalChipData;Lwn/j;Lsn/p;Lcom/kakao/talk/bubble/universal/data/model/UniversalLinkData;I)LAn/g;", "G", "(I)V", "H", "(LAn/g;Lcom/kakao/talk/bubble/universal/data/model/UniversalChipData;)V", "elementData", "O", "(LAn/g;Lwn/j;)V", "", "T", "F", "getDefaultFontSize", "()F", "setDefaultFontSize", "(F)V", "defaultFontSize", "U", "getMaxPixelFontSize", "setMaxPixelFontSize", "maxPixelFontSize", "V", "getMinPixelFontSize", "setMinPixelFontSize", "minPixelFontSize", "W", "lastChipMaxWidth", "V0", "CHIP_COUNT_LIMIT", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class l extends FlexboxLayout implements com.kakao.talk.util.view.a, sn.q {

    /* JADX INFO: renamed from: T, reason: from kotlin metadata */
    public float defaultFontSize;

    /* JADX INFO: renamed from: U, reason: from kotlin metadata */
    public float maxPixelFontSize;

    /* JADX INFO: renamed from: V, reason: from kotlin metadata */
    public float minPixelFontSize;

    /* JADX INFO: renamed from: V0, reason: from kotlin metadata */
    public final int CHIP_COUNT_LIMIT;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    public int lastChipMaxWidth;

    public /* synthetic */ l(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public static final Unit J(UniversalViewRenderState universalViewRenderState, UniversalLinkData universalLinkData, UniversalViewData universalViewData, int i, View view) {
        Intrinsics.j(view, "it");
        universalViewRenderState.getClickDelegate().a(universalLinkData, universalViewData.getValidCid() + "_" + i, universalViewData.getTid());
        return Unit.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit K(g gVar) {
        gVar.setClickable(false);
        gVar.setFocusable(false);
        return Unit.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final boolean L(l lVar, View view) {
        return lVar.performLongClick();
    }

    public static final Unit N(UniversalViewRenderState universalViewRenderState, UniversalLinkData universalLinkData, UniversalViewData universalViewData, View view) {
        Intrinsics.j(view, "it");
        universalViewRenderState.getClickDelegate().a(universalLinkData, universalViewData.getValidCid(), universalViewData.getTid());
        return Unit.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void G(int widthMeasureSpec) {
        int mode = View.MeasureSpec.getMode(widthMeasureSpec);
        int iH = (mode == Integer.MIN_VALUE || mode == 1073741824) ? kotlin.ranges.b.h((View.MeasureSpec.getSize(widthMeasureSpec) - getPaddingLeft()) - getPaddingRight(), 0) : -1;
        if (iH <= 0 || iH == this.lastChipMaxWidth) {
            return;
        }
        this.lastChipMaxWidth = iH;
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            AppCompatTextView childAt = getChildAt(i);
            AppCompatTextView appCompatTextView = childAt instanceof g ? (g) childAt : null;
            if (appCompatTextView != null) {
                appCompatTextView.setMaxWidth(iH);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void H(g gVar, UniversalChipData universalChipData) {
        Drawable drawableMutate;
        String srcId = universalChipData.getSrcId();
        if (srcId == null || StringsKt__StringsKt.z0(srcId)) {
            String src = universalChipData.getSrc();
            if (src == null || StringsKt__StringsKt.z0(src)) {
                return;
            }
            com.bumptech.glide.b.v(gVar.getContext()).w(universalChipData.getSrc()).H0(new a(gVar));
            return;
        }
        Drawable drawableD = un.b.a.d(gVar.getContext(), universalChipData.getSrcId());
        if (drawableD == null || (drawableMutate = drawableD.mutate()) == null) {
            return;
        }
        int intrinsicWidth = drawableMutate.getIntrinsicWidth();
        int intrinsicHeight = drawableMutate.getIntrinsicHeight();
        if (intrinsicWidth <= 0 || intrinsicHeight <= 0) {
            int i = (int) (18 * Resources.getSystem().getDisplayMetrics().density);
            drawableMutate.setBounds(0, 0, i, i);
        }
        gVar.setIcon(drawableMutate);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [An.g, android.view.View, android.widget.TextView] */
    public final g I(UniversalChipData chipData, final UniversalViewData viewData, final UniversalViewRenderState state, UniversalLinkData fallbackLink, final int index) {
        Context context = getContext();
        Intrinsics.i(context, "getContext(...)");
        final ?? gVar = new g(context);
        gVar.setSingleLine(true);
        gVar.setMaxLines(1);
        gVar.setEllipsize(TextUtils.TruncateAt.END);
        gVar.setText(chipData.getT());
        H(gVar, chipData);
        O(gVar, viewData);
        final UniversalLinkData link = chipData.getLink();
        if (link != null) {
            s50.h.m((View) gVar, 0L, new Function1() { // from class: An.i
                public final Object invoke(Object obj) {
                    return l.J(state, link, viewData, index, (View) obj);
                }
            }, 1, (Object) null);
        } else {
            new Function0() { // from class: An.j
                public final Object invoke() {
                    return l.K(gVar);
                }
            };
        }
        gVar.setOnLongClickListener(new View.OnLongClickListener() { // from class: An.k
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                return l.L(this.C, view);
            }
        });
        return gVar;
    }

    public void M(TextView textView) {
        a.a.c(this, textView);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void O(g gVar, UniversalViewData universalViewData) {
        float fFloatValue;
        float f;
        Float maxFontSize;
        un.b bVar = un.b.a;
        Context context = gVar.getContext();
        UniversalStyleData style = universalViewData.getLayoutData().getStyle();
        Float fB = bVar.b(context, style != null ? style.getFontSize() : null);
        setDefaultFontSize((fB != null ? fB.floatValue() : 13.0f) + com.kakao.talk.activity.setting.e.Companion.c());
        UniversalStyleData style2 = universalViewData.getLayoutData().getStyle();
        if (style2 == null || (maxFontSize = style2.getMaxFontSize()) == null) {
            fFloatValue = Resources.getSystem().getDisplayMetrics().density;
            f = 20.0f;
        } else {
            fFloatValue = maxFontSize.floatValue();
            f = Resources.getSystem().getDisplayMetrics().density;
        }
        setMaxPixelFontSize(fFloatValue * f);
        M(gVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // sn.q
    public boolean e(final UniversalViewData viewData, final UniversalViewRenderState state, UniversalLinkData fallbackLink) {
        final UniversalLinkData link;
        Intrinsics.j(viewData, "viewData");
        Intrinsics.j(state, "state");
        UniversalContentData contentData = viewData.getContentData();
        List<UniversalChipData> listE = contentData != null ? contentData.e() : null;
        if (listE == null) {
            listE = CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listE.iterator();
        while (true) {
            boolean z = true;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            String t = ((UniversalChipData) next).getT();
            if (t != null && !StringsKt__StringsKt.z0(t)) {
                z = false;
            }
            if (!z) {
                arrayList.add(next);
            }
        }
        List listTake = CollectionsKt.take(arrayList, this.CHIP_COUNT_LIMIT);
        if (listTake.isEmpty()) {
            return false;
        }
        removeAllViews();
        setVisibility(0);
        setFlexDirection(0);
        setFlexWrap(1);
        setAlignItems(4);
        UniversalContentData contentData2 = viewData.getContentData();
        if (contentData2 == null || (link = contentData2.getLink()) == null) {
            link = fallbackLink;
        }
        if (link != null) {
            s50.h.m(this, 0L, new Function1() { // from class: An.h
                public final Object invoke(Object obj) {
                    return l.N(state, link, viewData, (View) obj);
                }
            }, 1, (Object) null);
        } else {
            setOnClickListener(null);
            setClickable(false);
        }
        int i = 0;
        for (Object obj : listTake) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            AppCompatTextView appCompatTextViewI = I((UniversalChipData) obj, viewData, state, fallbackLink, i);
            FlexboxLayout.LayoutParams layoutParams = new FlexboxLayout.LayoutParams(-2, -2);
            float f = 4;
            layoutParams.setMargins(0, 0, (int) (Resources.getSystem().getDisplayMetrics().density * f), (int) (f * Resources.getSystem().getDisplayMetrics().density));
            addView(appCompatTextViewI, layoutParams);
            i = i2;
        }
        requestLayout();
        return true;
    }

    public float getDefaultFontSize() {
        return this.defaultFontSize;
    }

    public float getMaxPixelFontSize() {
        return this.maxPixelFontSize;
    }

    public float getMinPixelFontSize() {
        return this.minPixelFontSize;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [An.l, android.view.ViewGroup] */
    /* JADX WARN: Type inference failed for: r11v1, types: [android.view.ViewGroup] */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [An.l, com.google.android.flexbox.FlexboxLayout] */
    /* JADX WARN: Type inference failed for: r5v2, types: [android.view.ViewGroup] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [android.view.ViewGroup] */
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        ?? r5;
        int i;
        ?? r52;
        int i2;
        if (getChildCount() > 0) {
            int childCount = getChildCount();
            int i3 = 0;
            int iMax = 0;
            ?? r11 = this;
            while (i3 < childCount) {
                View childAt = r11.getChildAt(i3);
                if (childAt.getVisibility() != 8) {
                    childAt.setMinimumHeight(0);
                    r52 = r11;
                    i2 = widthMeasureSpec;
                    r52.measureChildWithMargins(childAt, i2, 0, View.MeasureSpec.makeMeasureSpec(0, 0), 0);
                    iMax = Math.max(iMax, childAt.getMeasuredHeight());
                } else {
                    r52 = r11;
                    i2 = widthMeasureSpec;
                }
                i3++;
                r11 = r52;
                widthMeasureSpec = i2;
            }
            r5 = r11;
            i = widthMeasureSpec;
            if (iMax > 0) {
                int childCount2 = r5.getChildCount();
                for (int i4 = 0; i4 < childCount2; i4++) {
                    View childAt2 = r5.getChildAt(i4);
                    if (childAt2.getVisibility() != 8) {
                        childAt2.setMinimumHeight(iMax);
                    }
                }
            }
        } else {
            r5 = this;
            i = widthMeasureSpec;
        }
        r5.G(i);
        super.onMeasure(i, heightMeasureSpec);
    }

    public void setDefaultFontSize(float f) {
        this.defaultFontSize = f;
    }

    public void setMaxPixelFontSize(float f) {
        this.maxPixelFontSize = f;
    }

    public void setMinPixelFontSize(float f) {
        this.minPixelFontSize = f;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public l(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.j(context, "context");
        this.defaultFontSize = com.kakao.talk.activity.setting.e.Companion.c() + 13.0f;
        this.minPixelFontSize = Resources.getSystem().getDisplayMetrics().density * 11.0f;
        this.lastChipMaxWidth = -1;
        this.CHIP_COUNT_LIMIT = 5;
    }

    /* JADX INFO: compiled from: UniversalViewChipList.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J)\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0010\u0010\u0005\u001a\f\u0012\u0006\b\u0000\u0012\u00020\u0002\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\n\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"An/l$a", "LC7/c;", "Landroid/graphics/drawable/Drawable;", "resource", "LD7/d;", "transition", "", "e", "(Landroid/graphics/drawable/Drawable;LD7/d;)V", "placeholder", "f", "(Landroid/graphics/drawable/Drawable;)V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a extends C7.c<Drawable> {
        public final /* synthetic */ g F;

        public a(g gVar) {
            this.F = gVar;
        }

        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public void k(Drawable resource, D7.d<? super Drawable> transition) {
            Intrinsics.j(resource, "resource");
            this.F.setIcon(resource);
            this.F.requestLayout();
        }

        public void f(Drawable placeholder) {
        }
    }
}
