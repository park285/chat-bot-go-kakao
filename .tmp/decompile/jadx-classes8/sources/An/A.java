package An;

import android.content.Context;
import android.graphics.Outline;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.widget.ImageView;
import com.kakao.talk.bubble.universal.data.model.UniversalLinkData;
import com.kakao.talk.core.ui.widget.SquircleImageView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import sn.UniversalViewRenderState;
import wn.UniversalContentData;
import wn.UniversalViewData;

/* JADX INFO: compiled from: UniversalViewProfileImage.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J)\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"LAn/A;", "Lcom/kakao/talk/core/ui/widget/SquircleImageView;", "Lsn/q;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lwn/j;", "viewData", "Lsn/p;", "state", "", "m", "(Lwn/j;Lsn/p;)Z", "Lcom/kakao/talk/bubble/universal/data/model/UniversalLinkData;", "fallbackLink", "e", "(Lwn/j;Lsn/p;Lcom/kakao/talk/bubble/universal/data/model/UniversalLinkData;)Z", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class A extends SquircleImageView implements sn.q {

    /* JADX INFO: compiled from: UniversalViewProfileImage.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"An/A$a", "Landroid/view/ViewOutlineProvider;", "Landroid/view/View;", "view", "Landroid/graphics/Outline;", "outline", "", "getOutline", "(Landroid/view/View;Landroid/graphics/Outline;)V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a extends ViewOutlineProvider {
        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            Intrinsics.j(view, "view");
            Intrinsics.j(outline, "outline");
            outline.setOval(0, 0, view.getWidth(), view.getHeight());
        }
    }

    public /* synthetic */ A(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public static final Unit l(UniversalViewRenderState universalViewRenderState, UniversalViewData universalViewData, UniversalLinkData universalLinkData, View view) {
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
    @Override // sn.q
    public boolean e(final UniversalViewData viewData, final UniversalViewRenderState state, final UniversalLinkData fallbackLink) {
        Intrinsics.j(viewData, "viewData");
        Intrinsics.j(state, "state");
        if (!m(viewData, state)) {
            return false;
        }
        UniversalContentData contentData = viewData.getContentData();
        if (contentData != null) {
            contentData.getUsrId();
        }
        Unit unit = Unit.a;
        String src = contentData != null ? contentData.getSrc() : null;
        if (src == null || StringsKt__StringsKt.z0(src)) {
            String srcId = contentData != null ? contentData.getSrcId() : null;
            if (srcId == null || StringsKt__StringsKt.z0(srcId)) {
                setImageResource(2131232601);
            } else {
                try {
                    Integer numValueOf = Integer.valueOf(getContext().getResources().getIdentifier(contentData != null ? contentData.getSrcId() : null, "drawable", getContext().getPackageName()));
                    Integer num = numValueOf.intValue() != 0 ? numValueOf : null;
                    setImageResource(num != null ? num.intValue() : 2131232601);
                } catch (Exception unused) {
                    setImageResource(2131232601);
                }
            }
        } else {
            Intrinsics.g(com.bumptech.glide.b.v(getContext()).w(contentData != null ? contentData.getSrc() : null).k(2131232601).K0(this));
        }
        s50.h.m(this, 0L, new Function1() { // from class: An.z
            public final Object invoke(Object obj) {
                return A.l(state, viewData, fallbackLink, (View) obj);
            }
        }, 1, (Object) null);
        return true;
    }

    public final boolean m(UniversalViewData viewData, UniversalViewRenderState state) {
        Intrinsics.j(viewData, "viewData");
        Intrinsics.j(state, "state");
        UniversalContentData contentData = viewData.getContentData();
        if ((contentData != null ? contentData.getSrc() : null) != null) {
            return true;
        }
        UniversalContentData contentData2 = viewData.getContentData();
        return (contentData2 != null ? contentData2.getUsrId() : null) != null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public A(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.j(context, "context");
        setClipToOutline(true);
        setOutlineProvider(new a());
        setScaleType(ImageView.ScaleType.CENTER_CROP);
    }
}
