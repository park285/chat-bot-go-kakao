package An;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.kakao.talk.bubble.universal.data.model.UniversalLinkData;
import com.kakao.talk.util.KLinkify;
import com.kakao.talk.util.view.a;
import java.util.List;
import jp.EnumC2843a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ry0.C3323c;
import sn.UniversalViewRenderState;
import wn.UniversalContentData;
import wn.UniversalExtraData;
import wn.UniversalStyleData;
import wn.UniversalViewData;

/* JADX INFO: compiled from: UniversalViewText.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b&\n\u0002\u0010 \n\u0002\b\u000f\b\u0017\u0018\u0000 ]2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001^B'\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J)\u0010\u0015\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\bH\u0014¢\u0006\u0004\b\u001a\u0010\u001bJ!\u0010\u001f\u001a\u00020\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\u00102\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010#\u001a\u00020\u00192\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!¢\u0006\u0004\b#\u0010$J\u0017\u0010'\u001a\u00020&2\u0006\u0010%\u001a\u00020\fH\u0002¢\u0006\u0004\b'\u0010(J\u0017\u0010*\u001a\u00020)2\u0006\u0010%\u001a\u00020\fH\u0002¢\u0006\u0004\b*\u0010+J\u0017\u0010,\u001a\u00020\u00192\u0006\u0010%\u001a\u00020\fH\u0002¢\u0006\u0004\b,\u0010-J\u0017\u0010.\u001a\u00020\u00192\u0006\u0010%\u001a\u00020\fH\u0002¢\u0006\u0004\b.\u0010-J)\u0010/\u001a\u00020\u00192\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b/\u00100R\"\u00107\u001a\u00020!8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\"\u0010;\u001a\u00020!8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b8\u00102\u001a\u0004\b9\u00104\"\u0004\b:\u00106R\"\u0010?\u001a\u00020!8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b<\u00102\u001a\u0004\b=\u00104\"\u0004\b>\u00106R\u0016\u0010A\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u0010@R\u0018\u0010D\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0018\u0010F\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010CR\u0018\u0010I\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u0018\u0010K\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010HR\u0018\u0010M\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010HR\u0018\u0010O\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010HR\u001e\u0010S\u001a\n\u0012\u0004\u0012\u00020&\u0018\u00010P8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010RR$\u0010Z\u001a\u0004\u0018\u00010&8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bT\u0010U\u001a\u0004\bV\u0010W\"\u0004\bX\u0010YR\u0016\u0010\\\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010G¨\u0006_"}, d2 = {"LAn/C;", "Landroidx/appcompat/widget/AppCompatTextView;", "Lsn/q;", "Lcom/kakao/talk/util/view/a;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lwn/j;", "viewData", "Lsn/p;", "state", "", "p", "(Lwn/j;Lsn/p;)Z", "Lcom/kakao/talk/bubble/universal/data/model/UniversalLinkData;", "fallbackLink", "e", "(Lwn/j;Lsn/p;Lcom/kakao/talk/bubble/universal/data/model/UniversalLinkData;)Z", "widthMeasureSpec", "heightMeasureSpec", "", "onMeasure", "(II)V", "enableLinkify", "Lwn/e;", "extra", "l", "(Ljava/lang/Boolean;Lwn/e;)V", "", "fontSize", "i", "(Ljava/lang/Float;)V", "elementData", "", "o", "(Lwn/j;)Ljava/lang/String;", "", "n", "(Lwn/j;)Ljava/lang/CharSequence;", "j", "(Lwn/j;)V", "m", "g", "(Lwn/j;Lsn/p;Lcom/kakao/talk/bubble/universal/data/model/UniversalLinkData;)V", "C", "F", "getDefaultFontSize", "()F", "setDefaultFontSize", "(F)V", "defaultFontSize", "D", "getMaxPixelFontSize", "setMaxPixelFontSize", "maxPixelFontSize", "E", "getMinPixelFontSize", "setMinPixelFontSize", "minPixelFontSize", "Ljava/lang/CharSequence;", "lastText", "G", "Ljava/lang/Integer;", "lastTextColor", "H", "lastGravity", "I", "Ljava/lang/Float;", "lastMaxLines", "J", "lastFontSizeSp", "K", "lastMaxSize", "L", "lastMinSize", "", "M", "Ljava/util/List;", "lastTextStyle", "N", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "id", "O", "stableWidth", "P", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public class C extends AppCompatTextView implements sn.q, com.kakao.talk.util.view.a {
    public static final int Q = 8;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public float defaultFontSize;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public float maxPixelFontSize;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public float minPixelFontSize;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public CharSequence lastText;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    public Integer lastTextColor;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    public Integer lastGravity;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    public Float lastMaxLines;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    public Float lastFontSizeSp;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    public Float lastMaxSize;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    public Float lastMinSize;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    public List<String> lastTextStyle;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    public String id;

    /* JADX INFO: renamed from: O, reason: from kotlin metadata */
    public int stableWidth;

    public /* synthetic */ C(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public static final Unit h(UniversalViewRenderState universalViewRenderState, UniversalViewData universalViewData, UniversalLinkData universalLinkData, View view) {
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

    public static /* synthetic */ void k(C c, Float f, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: applyFontSize");
        }
        if ((i & 1) != 0) {
            f = null;
        }
        c.i(f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // sn.q
    public boolean e(UniversalViewData viewData, UniversalViewRenderState state, UniversalLinkData fallbackLink) {
        List<String> listQ;
        Intrinsics.j(viewData, "viewData");
        Intrinsics.j(state, "state");
        if (!p(viewData, state)) {
            return false;
        }
        if (!Intrinsics.e(o(viewData), this.lastText)) {
            this.stableWidth = 0;
            setText(n(viewData));
            this.lastText = getText();
        }
        this.id = viewData.getLayoutData().getId();
        UniversalStyleData style = viewData.getLayoutData().getStyle();
        if (style != null && (listQ = style.q()) != null) {
            UniversalContentData contentData = viewData.getContentData();
            if (contentData != null ? Intrinsics.e(contentData.getMarkdown(), Boolean.TRUE) : false) {
                listQ = null;
            }
            if (listQ != null && !Intrinsics.e(listQ, this.lastTextStyle)) {
                C3323c.a(this, listQ);
                this.lastTextStyle = listQ;
            }
        }
        UniversalContentData contentData2 = viewData.getContentData();
        l(contentData2 != null ? contentData2.getLinkify() : null, state.getExtra());
        j(viewData);
        m(viewData);
        g(viewData, state, fallbackLink);
        setEllipsize(TextUtils.TruncateAt.END);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void g(final UniversalViewData viewData, final UniversalViewRenderState state, final UniversalLinkData fallbackLink) {
        UniversalContentData contentData = viewData.getContentData();
        if (contentData != null ? Intrinsics.e(contentData.getLinkify(), Boolean.TRUE) : false) {
            setOnClickListener(null);
        } else {
            s50.h.m(this, 0L, new Function1() { // from class: An.B
                public final Object invoke(Object obj) {
                    return C.h(state, viewData, fallbackLink, (View) obj);
                }
            }, 1, (Object) null);
        }
    }

    public float getDefaultFontSize() {
        return this.defaultFontSize;
    }

    public final String getId() {
        return this.id;
    }

    public float getMaxPixelFontSize() {
        return this.maxPixelFontSize;
    }

    public float getMinPixelFontSize() {
        return this.minPixelFontSize;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void i(Float fontSize) {
        setDefaultFontSize(fontSize != null ? fontSize.floatValue() + com.kakao.talk.activity.setting.e.Companion.c() : com.kakao.talk.activity.setting.e.Companion.a());
        initTextSize(this);
    }

    public void initTextSize(TextView textView) {
        a.a.c(this, textView);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void j(UniversalViewData elementData) {
        Float minFontSize;
        Float maxFontSize;
        un.b bVar = un.b.a;
        Context context = getContext();
        UniversalStyleData style = elementData.getLayoutData().getStyle();
        Float fB = bVar.b(context, style != null ? style.getFontSize() : null);
        float fFloatValue = fB != null ? fB.floatValue() + com.kakao.talk.activity.setting.e.Companion.c() : com.kakao.talk.activity.setting.e.Companion.a();
        UniversalStyleData style2 = elementData.getLayoutData().getStyle();
        float fFloatValue2 = 0.0f;
        float fFloatValue3 = (style2 == null || (maxFontSize = style2.getMaxFontSize()) == null) ? 0.0f : maxFontSize.floatValue() * Resources.getSystem().getDisplayMetrics().density;
        UniversalStyleData style3 = elementData.getLayoutData().getStyle();
        if (style3 != null && (minFontSize = style3.getMinFontSize()) != null) {
            fFloatValue2 = Resources.getSystem().getDisplayMetrics().density * minFontSize.floatValue();
        }
        if (Intrinsics.a(fFloatValue, this.lastFontSizeSp) && Intrinsics.a(fFloatValue3, this.lastMaxSize) && Intrinsics.a(fFloatValue2, this.lastMinSize)) {
            return;
        }
        this.lastFontSizeSp = Float.valueOf(fFloatValue);
        this.lastMaxSize = Float.valueOf(fFloatValue3);
        this.lastMinSize = Float.valueOf(fFloatValue2);
        setDefaultFontSize(fFloatValue);
        setMaxPixelFontSize(fFloatValue3);
        setMinPixelFontSize(fFloatValue2);
        initTextSize(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void l(Boolean enableLinkify, UniversalExtraData extra) {
        EnumC2843a chatRoomType;
        Long openLinkId;
        Long chatRoomId;
        Boolean needToKeepLinkifySpan;
        if (Intrinsics.e(enableLinkify, Boolean.TRUE)) {
            if (extra != null && (needToKeepLinkifySpan = extra.getNeedToKeepLinkifySpan()) != null) {
                setTag(2131365073, needToKeepLinkifySpan);
            }
            if (extra != null && (chatRoomId = extra.getChatRoomId()) != null) {
                setTag(2131366904, Long.valueOf(chatRoomId.longValue()));
            }
            if (extra != null && (openLinkId = extra.getOpenLinkId()) != null) {
                setTag(2131366905, Long.valueOf(openLinkId.longValue()));
            }
            setTag(2131366372, null);
            if (extra != null && (chatRoomType = extra.getChatRoomType()) != null) {
                setTag(2131362664, chatRoomType);
            }
            KLinkify.l(KLinkify.a, this, (KLinkify.h) null, 2, (Object) null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void m(UniversalViewData elementData) {
        String color;
        Float maxLine;
        Integer textAlign;
        un.b bVar = un.b.a;
        Context context = getContext();
        Intrinsics.i(context, "getContext(...)");
        UniversalStyleData style = elementData.getLayoutData().getStyle();
        if (style == null || (color = style.getColor()) == null) {
            color = "@gray900s";
        }
        Integer numA = bVar.a(context, color);
        if (numA != null) {
            int iIntValue = numA.intValue();
            Integer num = this.lastTextColor;
            if (num == null || iIntValue != num.intValue()) {
                this.lastTextColor = Integer.valueOf(iIntValue);
                setTextColor(iIntValue);
            }
        }
        UniversalStyleData style2 = elementData.getLayoutData().getStyle();
        if (style2 != null && (textAlign = style2.getTextAlign()) != null) {
            int iIntValue2 = textAlign.intValue();
            Integer num2 = this.lastGravity;
            if (num2 == null || iIntValue2 != num2.intValue()) {
                this.lastGravity = Integer.valueOf(iIntValue2);
                setGravity(iIntValue2);
            }
        }
        UniversalStyleData style3 = elementData.getLayoutData().getStyle();
        if (style3 == null || (maxLine = style3.getMaxLine()) == null) {
            return;
        }
        if (maxLine.floatValue() <= 0.0f) {
            maxLine = null;
        }
        if (maxLine != null) {
            float fFloatValue = maxLine.floatValue();
            if (Intrinsics.a(fFloatValue, this.lastMaxLines)) {
                return;
            }
            this.lastMaxLines = Float.valueOf(fFloatValue);
            setMaxLines((int) fFloatValue);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final CharSequence n(UniversalViewData elementData) {
        String strO = o(elementData);
        UniversalContentData contentData = elementData.getContentData();
        if (!(contentData != null ? Intrinsics.e(contentData.getMarkdown(), Boolean.TRUE) : false)) {
            return strO;
        }
        MM.a chatBubbleFacade = yM.t.D().getChatBubbleFacade();
        Context context = getContext();
        Intrinsics.i(context, "getContext(...)");
        return chatBubbleFacade.e(context, strO, (List) null, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String o(UniversalViewData elementData) {
        un.b bVar = un.b.a;
        Context context = getContext();
        Intrinsics.i(context, "getContext(...)");
        UniversalContentData contentData = elementData.getContentData();
        String txt = contentData != null ? contentData.getTxt() : null;
        UniversalContentData contentData2 = elementData.getContentData();
        String strE = bVar.e(context, txt, contentData2 != null ? contentData2.getTxtId() : null);
        return strE == null ? "" : strE;
    }

    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int mode = View.MeasureSpec.getMode(widthMeasureSpec);
        int size = View.MeasureSpec.getSize(widthMeasureSpec);
        if (this.stableWidth == 0 && mode == 1073741824 && size > 0) {
            this.stableWidth = size;
        }
        int i = this.stableWidth;
        if (i > 0 && mode != 1073741824) {
            widthMeasureSpec = View.MeasureSpec.makeMeasureSpec(i, 1073741824);
        }
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
    }

    public boolean p(UniversalViewData viewData, UniversalViewRenderState state) {
        Intrinsics.j(viewData, "viewData");
        Intrinsics.j(state, "state");
        UniversalContentData contentData = viewData.getContentData();
        String txt = contentData != null ? contentData.getTxt() : null;
        if (txt != null && txt.length() != 0) {
            return true;
        }
        UniversalContentData contentData2 = viewData.getContentData();
        String txtId = contentData2 != null ? contentData2.getTxtId() : null;
        return (txtId == null || txtId.length() == 0) ? false : true;
    }

    public void setDefaultFontSize(float f) {
        this.defaultFontSize = f;
    }

    public final void setId(String str) {
        this.id = str;
    }

    public void setMaxPixelFontSize(float f) {
        this.maxPixelFontSize = f;
    }

    public void setMinPixelFontSize(float f) {
        this.minPixelFontSize = f;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public C(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.j(context, "context");
        this.defaultFontSize = com.kakao.talk.activity.setting.e.Companion.a();
        this.minPixelFontSize = Resources.getSystem().getDisplayMetrics().density * 11.0f;
        this.lastText = "";
        setBreakStrategy(0);
        setHyphenationFrequency(0);
        setEllipsize(TextUtils.TruncateAt.END);
    }
}
