package An;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Size;
import androidx.appcompat.widget.AppCompatImageView;
import com.kakao.talk.bubble.universal.data.model.UniversalLinkData;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import sn.UniversalViewRenderState;
import wn.UniversalContentData;
import wn.UniversalExtraData;
import wn.UniversalViewData;

/* JADX INFO: renamed from: An.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: UniversalViewAnimatedImage.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ)\u0010\u0012\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0018\u001a\u00020\u00172\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0016\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001e\u001a\u00020\u00078\u0006X\u0086D¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010\"\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!¨\u0006#"}, d2 = {"LAn/c;", "LAn/w;", "Lsn/q;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lwn/j;", "viewData", "Lsn/p;", "state", "Lcom/kakao/talk/bubble/universal/data/model/UniversalLinkData;", "fallbackLink", "", "e", "(Lwn/j;Lsn/p;Lcom/kakao/talk/bubble/universal/data/model/UniversalLinkData;)Z", "Lwn/b;", "contentData", "isCaptureMode", "", "g", "(Lwn/b;Z)V", "N", "I", "getIMAGE_SIZE_LIMIT", "()I", "IMAGE_SIZE_LIMIT", "Lkotlin/ranges/IntRange;", "O", "Lkotlin/ranges/IntRange;", "PLAY_COUNT_LIMIT", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C0521c extends w implements sn.q {

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    public final int IMAGE_SIZE_LIMIT;

    /* JADX INFO: renamed from: O, reason: from kotlin metadata */
    public final IntRange PLAY_COUNT_LIMIT;

    public /* synthetic */ C0521c(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public static final Unit o(C0521c c0521c, Exception exc) {
        c0521c.j();
        return Unit.a;
    }

    public static final boolean p(C0521c c0521c, hC.c cVar) {
        Intrinsics.j(cVar, "it");
        c0521c.k();
        return false;
    }

    @Override // An.w, sn.q
    public boolean e(UniversalViewData viewData, UniversalViewRenderState state, UniversalLinkData fallbackLink) {
        Intrinsics.j(viewData, "viewData");
        Intrinsics.j(state, "state");
        if (!l(viewData, state)) {
            return false;
        }
        h(viewData.getLayoutData().getStyle());
        UniversalContentData contentData = viewData.getContentData();
        UniversalExtraData extra = state.getExtra();
        g(contentData, extra != null ? extra.getIsCaptrueMode() : false);
        d(viewData, fallbackLink, state);
        b(viewData);
        return true;
    }

    public final void g(UniversalContentData contentData, boolean isCaptureMode) {
        String src = contentData != null ? contentData.getSrc() : null;
        if (src == null || src.length() == 0 || Intrinsics.e(src, getPrevSrc())) {
            return;
        }
        setPrevSrc(src);
        if (isCaptureMode) {
            com.bumptech.glide.j jVarJ = com.bumptech.glide.b.w(getImageView()).h().R0(src).j(com.bumptech.glide.load.resource.bitmap.k.b);
            int i = this.IMAGE_SIZE_LIMIT;
            Intrinsics.g(jVarJ.c0(i, i).K0(getImageView()));
        } else {
            hC.a aVar = hC.a.a;
            AppCompatImageView imageView = getImageView();
            int i2 = this.IMAGE_SIZE_LIMIT;
            Size size = new Size(i2, i2);
            Float repeat = contentData.getRepeat();
            hC.a.i(aVar, imageView, src, (Integer) null, (Integer) null, (String) null, size, repeat != null ? kotlin.ranges.b.s((int) repeat.floatValue(), this.PLAY_COUNT_LIMIT) : 1, false, new Function1() { // from class: An.a
                public final Object invoke(Object obj) {
                    return C0521c.o(this.C, (Exception) obj);
                }
            }, (Function0) null, new Function1() { // from class: An.b
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(C0521c.p(this.C, (hC.c) obj));
                }
            }, 668, (Object) null);
        }
    }

    public final int getIMAGE_SIZE_LIMIT() {
        return this.IMAGE_SIZE_LIMIT;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public C0521c(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.j(context, "context");
        this.IMAGE_SIZE_LIMIT = 800;
        this.PLAY_COUNT_LIMIT = new IntRange(1, 5);
    }
}
