package An;

import IZ.a2;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Space;
import android.widget.TextView;
import com.google.android.flexbox.FlexboxLayout;
import com.google.android.material.button.MaterialButton;
import com.kakao.talk.bubble.universal.data.model.UniversalButtonData;
import com.kakao.talk.bubble.universal.data.model.UniversalLinkData;
import com.kakao.talk.core.ui.widget.TdSquareButton;
import com.kakao.talk.util.view.a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import sn.UniversalViewRenderState;
import wn.UniversalContentData;
import wn.UniversalExtraData;
import wn.UniversalStyleData;
import wn.UniversalViewData;

/* JADX INFO: compiled from: UniversalViewButtonList.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\"\b\u0007\u0018\u0000 E2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001FB'\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J)\u0010\u0015\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J/\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001b\u0010\u001f\u001a\u00020\u001e*\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001f\u0010 J\u001b\u0010!\u001a\u00020\u001e*\u00020\u001a2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b!\u0010\"J/\u0010)\u001a\u00020#2\u0006\u0010$\u001a\u00020#2\u0006\u0010&\u001a\u00020%2\u0006\u0010'\u001a\u00020%2\u0006\u0010(\u001a\u00020%H\u0002¢\u0006\u0004\b)\u0010*J\u001b\u0010,\u001a\u00020\u001e*\u00020\u001a2\u0006\u0010+\u001a\u00020\fH\u0002¢\u0006\u0004\b,\u0010-J\u001f\u0010/\u001a\u00020\u001e2\u0006\u0010\u0019\u001a\u00020\b2\u0006\u0010.\u001a\u00020\bH\u0002¢\u0006\u0004\b/\u00100J!\u00103\u001a\u00020\u00102\b\u00101\u001a\u0004\u0018\u00010\u00102\u0006\u00102\u001a\u00020\u0017H\u0002¢\u0006\u0004\b3\u00104J\u0017\u00105\u001a\u00020\u00102\u0006\u00102\u001a\u00020\u0017H\u0002¢\u0006\u0004\b5\u00106R\"\u0010<\u001a\u00020%8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b7\u0010\u001b\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\"\u0010@\u001a\u00020%8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b=\u0010\u001b\u001a\u0004\b>\u00109\"\u0004\b?\u0010;R\"\u0010D\u001a\u00020%8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bA\u0010\u001b\u001a\u0004\bB\u00109\"\u0004\bC\u0010;¨\u0006G"}, d2 = {"LAn/f;", "Lcom/google/android/flexbox/FlexboxLayout;", "Lsn/q;", "Lcom/kakao/talk/util/view/a;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lwn/j;", "viewData", "Lsn/p;", "state", "", "P", "(Lwn/j;Lsn/p;)Z", "Lcom/kakao/talk/bubble/universal/data/model/UniversalLinkData;", "fallbackLink", "e", "(Lwn/j;Lsn/p;Lcom/kakao/talk/bubble/universal/data/model/UniversalLinkData;)Z", "Lcom/kakao/talk/bubble/universal/data/model/UniversalButtonData;", "buttonData", "index", "Lcom/kakao/talk/core/ui/widget/TdSquareButton;", "F", "(Lcom/kakao/talk/bubble/universal/data/model/UniversalButtonData;Lwn/j;Lsn/p;I)Lcom/kakao/talk/core/ui/widget/TdSquareButton;", "isHighlight", "", "N", "(Lcom/kakao/talk/core/ui/widget/TdSquareButton;Z)V", "M", "(Lcom/kakao/talk/core/ui/widget/TdSquareButton;Lcom/kakao/talk/bubble/universal/data/model/UniversalButtonData;)V", "Landroid/graphics/drawable/Drawable;", "drawable", "", "width", "height", "size", "I", "(Landroid/graphics/drawable/Drawable;FFF)Landroid/graphics/drawable/Drawable;", "elementData", "O", "(Lcom/kakao/talk/core/ui/widget/TdSquareButton;Lwn/j;)V", "total", "E", "(II)V", "isMine", "button", "J", "(Ljava/lang/Boolean;Lcom/kakao/talk/bubble/universal/data/model/UniversalButtonData;)Z", "K", "(Lcom/kakao/talk/bubble/universal/data/model/UniversalButtonData;)Z", "T", "getDefaultFontSize", "()F", "setDefaultFontSize", "(F)V", "defaultFontSize", "U", "getMaxPixelFontSize", "setMaxPixelFontSize", "maxPixelFontSize", "V", "getMinPixelFontSize", "setMinPixelFontSize", "minPixelFontSize", "W", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class f extends FlexboxLayout implements sn.q, com.kakao.talk.util.view.a {

    /* JADX INFO: renamed from: T, reason: from kotlin metadata */
    public float defaultFontSize;

    /* JADX INFO: renamed from: U, reason: from kotlin metadata */
    public float maxPixelFontSize;

    /* JADX INFO: renamed from: V, reason: from kotlin metadata */
    public float minPixelFontSize;
    public static final int V0 = 8;

    public /* synthetic */ f(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public static final Unit G(UniversalViewRenderState universalViewRenderState, UniversalButtonData universalButtonData, UniversalViewData universalViewData, int i, View view) {
        Intrinsics.j(view, "it");
        universalViewRenderState.getClickDelegate().a(universalButtonData.getLink(), universalViewData.getValidCid() + "_" + i, universalViewData.getTid());
        return Unit.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final boolean H(f fVar, View view) {
        return fVar.performLongClick();
    }

    private final boolean P(UniversalViewData viewData, UniversalViewRenderState state) {
        List<UniversalButtonData> listD;
        UniversalContentData contentData = viewData.getContentData();
        if (contentData != null && (listD = contentData.d()) != null) {
            List<UniversalButtonData> list = listD;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                for (UniversalButtonData universalButtonData : list) {
                    UniversalExtraData extra = state.getExtra();
                    if (J(extra != null ? extra.getIsMine() : null, universalButtonData) && K(universalButtonData)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void E(int index, int total) {
        if (total <= 1 || index >= total - 1) {
            return;
        }
        addView(new Space(getContext()), getFlexDirection() == 0 ? new FlexboxLayout.LayoutParams((int) (4 * Resources.getSystem().getDisplayMetrics().density), -1) : new FlexboxLayout.LayoutParams(-1, (int) (4 * Resources.getSystem().getDisplayMetrics().density)));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [android.view.View, android.widget.TextView, com.kakao.talk.core.ui.widget.TdSquareButton] */
    public final TdSquareButton F(final UniversalButtonData buttonData, final UniversalViewData viewData, final UniversalViewRenderState state, final int index) throws NoWhenBranchMatchedException {
        Context context = getContext();
        Intrinsics.i(context, "getContext(...)");
        ?? tdSquareButton = new TdSquareButton(context, null, 0, 0, 14, null);
        tdSquareButton.setId(View.generateViewId());
        tdSquareButton.setSize(TdSquareButton.SquareButtonSize.Medium);
        tdSquareButton.setText(buttonData.getTxt());
        tdSquareButton.setMaxLines(100);
        N(tdSquareButton, Intrinsics.e(buttonData.getHighlight(), Boolean.TRUE));
        M(tdSquareButton, buttonData);
        O(tdSquareButton, viewData);
        s50.h.m((View) tdSquareButton, 0L, new Function1() { // from class: An.d
            public final Object invoke(Object obj) {
                return f.G(state, buttonData, viewData, index, (View) obj);
            }
        }, 1, (Object) null);
        tdSquareButton.setOnLongClickListener(new View.OnLongClickListener() { // from class: An.e
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                return f.H(this.C, view);
            }
        });
        return tdSquareButton;
    }

    public final Drawable I(Drawable drawable, float width, float height, float size) {
        if (width > height) {
            int i = (int) ((size - height) / 2);
            return new InsetDrawable(drawable, 0, i, 0, i);
        }
        if (height <= width) {
            return drawable;
        }
        int i2 = (int) ((size - width) / 2);
        return new InsetDrawable(drawable, i2, 0, i2, 0);
    }

    public final boolean J(Boolean isMine, UniversalButtonData button) {
        String lowerCase;
        String display = button.getDisplay();
        if (display != null) {
            lowerCase = display.toLowerCase(Locale.ROOT);
            Intrinsics.i(lowerCase, "toLowerCase(...)");
        } else {
            lowerCase = null;
        }
        if (Intrinsics.e(lowerCase, "sender")) {
            return Intrinsics.e(isMine, Boolean.TRUE);
        }
        if (Intrinsics.e(lowerCase, "receiver")) {
            return Intrinsics.e(isMine, Boolean.FALSE);
        }
        return true;
    }

    public final boolean K(UniversalButtonData button) {
        UniversalLinkData link;
        String txt = button.getTxt();
        return (txt == null || StringsKt__StringsKt.z0(txt) || (link = button.getLink()) == null || !link.i()) ? false : true;
    }

    public void L(TextView textView) {
        a.a.c(this, textView);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void M(TdSquareButton tdSquareButton, UniversalButtonData universalButtonData) {
        tdSquareButton.setIconTint((ColorStateList) null);
        String strA = wn.a.a(universalButtonData);
        String srcId = universalButtonData.getSrcId();
        if (srcId == null || StringsKt__StringsKt.z0(srcId)) {
            if (strA == null || StringsKt__StringsKt.z0(strA)) {
                return;
            }
            com.bumptech.glide.b.v(tdSquareButton.getContext()).w(strA).H0(new b(tdSquareButton));
            return;
        }
        Drawable drawableD = un.b.a.d(tdSquareButton.getContext(), universalButtonData.getSrcId());
        if (drawableD == null) {
            return;
        }
        float intrinsicWidth = drawableD.getIntrinsicWidth() / Resources.getSystem().getDisplayMetrics().density;
        float intrinsicHeight = drawableD.getIntrinsicHeight() / Resources.getSystem().getDisplayMetrics().density;
        float fC = com.kakao.talk.activity.setting.e.Companion.c() + intrinsicWidth;
        float f = (fC / intrinsicWidth) * intrinsicHeight;
        float fMin = Math.min(fC * Resources.getSystem().getDisplayMetrics().scaledDensity, intrinsicWidth * 2.0f * Resources.getSystem().getDisplayMetrics().density);
        float fMin2 = Math.min(f * Resources.getSystem().getDisplayMetrics().scaledDensity, intrinsicHeight * 2.0f * Resources.getSystem().getDisplayMetrics().density);
        float fMax = Math.max(fMin, fMin2);
        tdSquareButton.setIcon(I(drawableD, fMin, fMin2, fMax));
        tdSquareButton.setIconSize((int) fMax);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void N(TdSquareButton tdSquareButton, boolean z) {
        int i;
        int i2;
        boolean zC0 = a2.m.c().c0();
        int i3 = 2131100187;
        if (z) {
            i = 2131099903;
            i2 = 2131099932;
        } else if (zC0) {
            i = 2131099895;
            i2 = 2131099915;
            i3 = 2131101541;
        } else {
            i = 2131099894;
            i2 = 2131099914;
        }
        tdSquareButton.setBackgroundTintList(tdSquareButton.getContext().getColorStateList(i));
        tdSquareButton.setTextColor(tdSquareButton.getContext().getColorStateList(i2));
        tdSquareButton.setRippleColor(ColorStateList.valueOf(tdSquareButton.getContext().getColor(i3)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void O(TdSquareButton tdSquareButton, UniversalViewData universalViewData) {
        Float maxFontSize;
        un.b bVar = un.b.a;
        Context context = tdSquareButton.getContext();
        UniversalStyleData style = universalViewData.getLayoutData().getStyle();
        Float fB = bVar.b(context, style != null ? style.getFontSize() : null);
        setDefaultFontSize(fB != null ? fB.floatValue() + com.kakao.talk.activity.setting.e.Companion.c() : com.kakao.talk.activity.setting.e.Companion.a());
        UniversalStyleData style2 = universalViewData.getLayoutData().getStyle();
        setMaxPixelFontSize((style2 == null || (maxFontSize = style2.getMaxFontSize()) == null) ? 0.0f : maxFontSize.floatValue() * Resources.getSystem().getDisplayMetrics().density);
        L(tdSquareButton);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // sn.q
    public boolean e(UniversalViewData viewData, UniversalViewRenderState state, UniversalLinkData fallbackLink) throws NoWhenBranchMatchedException {
        FlexboxLayout.LayoutParams layoutParams;
        Integer direction;
        Intrinsics.j(viewData, "viewData");
        Intrinsics.j(state, "state");
        UniversalContentData contentData = viewData.getContentData();
        List<UniversalButtonData> listD = contentData != null ? contentData.d() : null;
        if (listD == null) {
            listD = CollectionsKt.emptyList();
        }
        if (!P(viewData, state)) {
            return false;
        }
        removeAllViews();
        setVisibility(0);
        UniversalContentData contentData2 = viewData.getContentData();
        setFlexDirection((contentData2 == null || (direction = contentData2.getDirection()) == null || direction.intValue() != 0) ? 2 : 0);
        setAlignItems(4);
        int i = getFlexDirection() != 0 ? 5 : 2;
        ArrayList arrayList = new ArrayList();
        for (Object obj : listD) {
            UniversalButtonData universalButtonData = (UniversalButtonData) obj;
            UniversalExtraData extra = state.getExtra();
            if (J(extra != null ? extra.getIsMine() : null, universalButtonData) && K(universalButtonData)) {
                arrayList.add(obj);
            }
        }
        int iMin = Math.min(arrayList.size(), i);
        int i2 = 0;
        for (Object obj2 : CollectionsKt.take(arrayList, iMin)) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            MaterialButton materialButtonF = F((UniversalButtonData) obj2, viewData, state, i2);
            if (getFlexDirection() == 0) {
                layoutParams = new FlexboxLayout.LayoutParams(0, -2);
                layoutParams.b(1.0f);
            } else {
                layoutParams = new FlexboxLayout.LayoutParams(-1, -2);
            }
            addView(materialButtonF, layoutParams);
            E(i2, iMin);
            i2 = i3;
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
    public f(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.j(context, "context");
        this.defaultFontSize = com.kakao.talk.activity.setting.e.Companion.a();
        this.minPixelFontSize = Resources.getSystem().getDisplayMetrics().density * 11.0f;
    }

    /* JADX INFO: compiled from: UniversalViewButtonList.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J)\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0010\u0010\u0005\u001a\f\u0012\u0006\b\u0000\u0012\u00020\u0002\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\n\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"An/f$b", "LC7/c;", "Landroid/graphics/drawable/Drawable;", "resource", "LD7/d;", "transition", "", "e", "(Landroid/graphics/drawable/Drawable;LD7/d;)V", "placeholder", "f", "(Landroid/graphics/drawable/Drawable;)V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class b extends C7.c<Drawable> {
        public final /* synthetic */ TdSquareButton F;

        public b(TdSquareButton tdSquareButton) {
            this.F = tdSquareButton;
        }

        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public void k(Drawable resource, D7.d<? super Drawable> transition) {
            Intrinsics.j(resource, "resource");
            float fMin = Math.min((14 + com.kakao.talk.activity.setting.e.Companion.c()) * Resources.getSystem().getDisplayMetrics().scaledDensity, 28 * Resources.getSystem().getDisplayMetrics().density);
            this.F.setIcon(resource);
            this.F.setIconSize((int) fMin);
        }

        public void f(Drawable placeholder) {
        }
    }
}
