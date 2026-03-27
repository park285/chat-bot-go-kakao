package An;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import com.kakao.talk.bubble.universal.data.model.UniversalLinkData;
import com.kakao.talk.bubble.universal.data.model.UniversalTextListData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import ry0.C3323c;
import sn.UniversalViewRenderState;
import wn.UniversalContentData;
import wn.UniversalStyleData;
import wn.UniversalTextConfigData;
import wn.UniversalViewData;

/* JADX INFO: compiled from: UniversalViewTextList.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 *2\u00020\u00012\u00020\u0002:\u0001+B\u001d\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ)\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0012H\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ'\u0010\u001f\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u001f\u0010 R\u001e\u0010#\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u001c\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00190\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010\"R$\u0010)\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000b\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006,"}, d2 = {"LAn/E;", "Landroid/widget/LinearLayout;", "Lsn/q;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lwn/j;", "viewData", "Lsn/p;", "state", "Lcom/kakao/talk/bubble/universal/data/model/UniversalLinkData;", "fallbackLink", "", "e", "(Lwn/j;Lsn/p;Lcom/kakao/talk/bubble/universal/data/model/UniversalLinkData;)Z", "", "widthMeasureSpec", "heightMeasureSpec", "", "onMeasure", "(II)V", "", "Lcom/kakao/talk/bubble/universal/data/model/UniversalTextListData;", "c", "(Lwn/j;)Ljava/util/List;", "f", "(Lwn/j;)Z", "totalWidth", "b", "(Lwn/j;Lsn/p;I)V", "C", "Ljava/util/List;", "lastItems", "D", "validItems", "Lkotlin/Pair;", "E", "Lkotlin/Pair;", "pendingData", "F", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class E extends LinearLayout implements sn.q {
    public static final int G = 8;
    public static final float H = 23 * Resources.getSystem().getDisplayMetrics().density;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public List<UniversalTextListData> lastItems;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public List<UniversalTextListData> validItems;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public Pair<UniversalViewData, UniversalViewRenderState> pendingData;

    public /* synthetic */ E(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d(UniversalViewRenderState universalViewRenderState, UniversalViewData universalViewData, UniversalLinkData universalLinkData, View view) {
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

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r18v0, types: [An.C, android.view.View, android.widget.TextView, androidx.appcompat.widget.AppCompatTextView] */
    /* JADX WARN: Type inference failed for: r22v1, types: [An.C, android.view.View, android.widget.TextView, androidx.appcompat.widget.AppCompatTextView] */
    public final void b(UniversalViewData viewData, UniversalViewRenderState state, int totalWidth) {
        List<String> listEmptyList;
        Float fValueOf;
        String color;
        LinearLayout.LayoutParams layoutParams;
        List<String> listEmptyList2;
        String color2;
        List<String> list;
        int i;
        UniversalTextConfigData textListD;
        UniversalTextConfigData textListD2;
        UniversalTextConfigData textListD3;
        UniversalTextConfigData textListT;
        UniversalTextConfigData textListT2;
        UniversalTextConfigData textListT3;
        removeAllViews();
        UniversalStyleData style = viewData.getLayoutData().getStyle();
        if (style == null || (textListT3 = style.getTextListT()) == null || (listEmptyList = textListT3.c()) == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        Context context = getContext();
        Intrinsics.i(context, "getContext(...)");
        AppCompatTextView c = new C(context, null, 0, 6, null);
        C3323c.a(c, listEmptyList);
        Paint paint = new Paint(1);
        paint.setTextSize(c.getTextSize());
        Typeface typeface = c.getTypeface();
        if (typeface == null) {
            typeface = Typeface.DEFAULT;
        }
        paint.setTypeface(typeface);
        int paddingLeft = (totalWidth - getPaddingLeft()) - getPaddingRight();
        Iterator<T> it = this.validItems.iterator();
        if (it.hasNext()) {
            float fMeasureText = paint.measureText(((UniversalTextListData) it.next()).getTitle());
            while (it.hasNext()) {
                fMeasureText = Math.max(fMeasureText, paint.measureText(((UniversalTextListData) it.next()).getTitle()));
            }
            fValueOf = Float.valueOf(fMeasureText);
        } else {
            fValueOf = null;
        }
        float fFloatValue = fValueOf != null ? fValueOf.floatValue() : 0.0f;
        int i2 = (Intrinsics.e(getResources().getConfiguration().getLocales().get(0).getLanguage(), "en") || ((c.getTextSize() > H ? 1 : (c.getTextSize() == H ? 0 : -1)) > 0)) ? 1 : 0;
        float f = paddingLeft * 0.4f;
        UniversalStyleData style2 = viewData.getLayoutData().getStyle();
        Integer align = (style2 == null || (textListT2 = style2.getTextListT()) == null) ? null : textListT2.getAlign();
        un.b bVar = un.b.a;
        Context context2 = getContext();
        Intrinsics.i(context2, "getContext(...)");
        UniversalStyleData style3 = viewData.getLayoutData().getStyle();
        if (style3 == null || (textListT = style3.getTextListT()) == null || (color = textListT.getColor()) == null) {
            color = "@gray550s";
        }
        Integer numA = bVar.a(context2, color);
        int i3 = -1;
        int i4 = -2;
        if (i2 != 0) {
            layoutParams = new LinearLayout.LayoutParams(-1, -2);
        } else {
            if (fFloatValue <= f) {
                f = -2.0f;
            }
            layoutParams = new LinearLayout.LayoutParams((int) f, -2);
        }
        UniversalStyleData style4 = viewData.getLayoutData().getStyle();
        if (style4 == null || (textListD3 = style4.getTextListD()) == null || (listEmptyList2 = textListD3.c()) == null) {
            listEmptyList2 = CollectionsKt.emptyList();
        }
        UniversalStyleData style5 = viewData.getLayoutData().getStyle();
        Integer align2 = (style5 == null || (textListD2 = style5.getTextListD()) == null) ? null : textListD2.getAlign();
        Context context3 = getContext();
        Intrinsics.i(context3, "getContext(...)");
        UniversalStyleData style6 = viewData.getLayoutData().getStyle();
        if (style6 == null || (textListD = style6.getTextListD()) == null || (color2 = textListD.getColor()) == null) {
            color2 = "@gray900s";
        }
        Integer numA2 = bVar.a(context3, color2);
        LinearLayout.LayoutParams layoutParams2 = i2 != 0 ? new LinearLayout.LayoutParams(-1, -2) : new LinearLayout.LayoutParams(0, -2, 1.0f);
        for (UniversalTextListData universalTextListData : this.validItems) {
            LinearLayout linearLayout = new LinearLayout(getContext());
            linearLayout.setOrientation(i2);
            linearLayout.setLayoutParams(new LinearLayout.LayoutParams(i3, i4));
            Context context4 = getContext();
            Intrinsics.i(context4, "getContext(...)");
            ?? c2 = new C(context4, null, 0, 6, null);
            c2.setText(universalTextListData.getTitle());
            c2.setLayoutParams(layoutParams);
            c2.setGravity(align != null ? align.intValue() : 8388611);
            if (numA != null) {
                c2.setTextColor(numA.intValue());
            }
            C3323c.a(c2, listEmptyList);
            c2.setSingleLine(false);
            c2.setMaxLines(Integer.MAX_VALUE);
            if (i2 == 0) {
                list = listEmptyList;
                i = i2;
                s50.h.j((View) c2, 0, Integer.valueOf((int) (6 * Resources.getSystem().getDisplayMetrics().density)), 0, 0);
            } else {
                list = listEmptyList;
                i = i2;
            }
            C.k(c2, null, 1, null);
            Context context5 = getContext();
            Intrinsics.i(context5, "getContext(...)");
            ?? c3 = new C(context5, null, 0, 6, null);
            c3.setText(universalTextListData.getDesc());
            c3.setLayoutParams(layoutParams2);
            c3.setGravity(align2 != null ? align2.intValue() : 8388611);
            if (numA2 != null) {
                c3.setTextColor(numA2.intValue());
            }
            C3323c.a(c3, listEmptyList2);
            c3.l(universalTextListData.getLinkify(), state.getExtra());
            C.k(c3, null, 1, null);
            linearLayout.addView(c2);
            linearLayout.addView(c3);
            addView(linearLayout);
            i2 = i;
            listEmptyList = list;
            i3 = -1;
            i4 = -2;
        }
    }

    public final List<UniversalTextListData> c(UniversalViewData viewData) {
        List<UniversalTextListData> listJ;
        String desc;
        UniversalContentData contentData = viewData.getContentData();
        if (contentData == null || (listJ = contentData.j()) == null) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : listJ) {
            UniversalTextListData universalTextListData = (UniversalTextListData) obj;
            String title = universalTextListData.getTitle();
            if (title != null && !StringsKt__StringsKt.z0(title) && (desc = universalTextListData.getDesc()) != null && !StringsKt__StringsKt.z0(desc)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @Override // sn.q
    public boolean e(final UniversalViewData viewData, final UniversalViewRenderState state, final UniversalLinkData fallbackLink) {
        Intrinsics.j(viewData, "viewData");
        Intrinsics.j(state, "state");
        if (!f(viewData)) {
            return false;
        }
        if (Intrinsics.e(this.validItems, this.lastItems)) {
            return true;
        }
        this.lastItems = CollectionsKt.toList(this.validItems);
        this.pendingData = TuplesKt.a(viewData, state);
        requestLayout();
        s50.h.m(this, 0L, new Function1() { // from class: An.D
            public final Object invoke(Object obj) {
                return E.d(state, viewData, fallbackLink, (View) obj);
            }
        }, 1, (Object) null);
        return true;
    }

    public final boolean f(UniversalViewData viewData) {
        this.validItems = c(viewData);
        return !r1.isEmpty();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        Pair<UniversalViewData, UniversalViewRenderState> pair;
        int size = View.MeasureSpec.getSize(widthMeasureSpec);
        if (size > 0 && (pair = this.pendingData) != null) {
            Intrinsics.g(pair);
            b((UniversalViewData) pair.c(), (UniversalViewRenderState) pair.d(), size);
            this.pendingData = null;
        }
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public E(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.j(context, "context");
        this.validItems = CollectionsKt.emptyList();
        setOrientation(1);
    }
}
