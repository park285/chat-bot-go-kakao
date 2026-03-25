package An;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Outline;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import com.bumptech.glide.load.engine.GlideException;
import com.kakao.talk.bubble.universal.data.model.UniversalLinkData;
import com.kakao.talk.imagekiller.RecyclingImageView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import sn.UniversalViewRenderState;
import wn.UniversalContentData;
import wn.UniversalExtraData;
import wn.UniversalStyleData;
import wn.UniversalViewData;

/* JADX INFO: compiled from: UniversalViewImage.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0014\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0017\u0018\u0000 L2\u00020\u00012\u00020\u0002:\u0001MB'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ!\u0010\u0010\u001a\u00020\u000f2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0019\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ)\u0010\u001d\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\u000f2\b\u0010 \u001a\u0004\u0018\u00010\u001f¢\u0006\u0004\b!\u0010\"J\r\u0010#\u001a\u00020\u000f¢\u0006\u0004\b#\u0010$J\r\u0010%\u001a\u00020\u000f¢\u0006\u0004\b%\u0010$J'\u0010&\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b&\u0010'J\u0015\u0010(\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b(\u0010)J\r\u0010*\u001a\u00020\u000f¢\u0006\u0004\b*\u0010$J\r\u0010+\u001a\u00020\u000f¢\u0006\u0004\b+\u0010$R\u0017\u00101\u001a\u00020,8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u0016\u00104\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0018\u00108\u001a\u0004\u0018\u0001058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0016\u0010;\u001a\u0002098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010:R\u0016\u0010=\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u00103R$\u0010E\u001a\u0004\u0018\u00010>8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR\u0018\u0010F\u001a\u0004\u0018\u00010>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u0010@R\u0018\u0010H\u001a\u0004\u0018\u00010>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010@R\u0018\u0010K\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010J¨\u0006N"}, d2 = {"LAn/w;", "Landroid/widget/FrameLayout;", "Lsn/q;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lwn/b;", "contentData", "", "isCaptureMode", "", "g", "(Lwn/b;Z)V", "Landroid/graphics/drawable/GradientDrawable;", "getOrCreateBackground", "()Landroid/graphics/drawable/GradientDrawable;", "Lwn/j;", "viewData", "Lsn/p;", "state", "l", "(Lwn/j;Lsn/p;)Z", "Lcom/kakao/talk/bubble/universal/data/model/UniversalLinkData;", "fallbackLink", "e", "(Lwn/j;Lsn/p;Lcom/kakao/talk/bubble/universal/data/model/UniversalLinkData;)Z", "Lwn/g;", "styleData", "h", "(Lwn/g;)V", "k", "()V", "j", "d", "(Lwn/j;Lcom/kakao/talk/bubble/universal/data/model/UniversalLinkData;Lsn/p;)V", "b", "(Lwn/j;)V", "c", "i", "Landroidx/appcompat/widget/AppCompatImageView;", "C", "Landroidx/appcompat/widget/AppCompatImageView;", "getImageView", "()Landroidx/appcompat/widget/AppCompatImageView;", "imageView", "D", "I", "currentBackgroundColor", "", "E", "[F", "currentCornerRadii", "", "F", "currentBorderWidth", "G", "currentBorderColor", "", "H", "Ljava/lang/String;", "getPrevSrc", "()Ljava/lang/String;", "setPrevSrc", "(Ljava/lang/String;)V", "prevSrc", "prevSrcId", "J", "prevAltText", "K", "Landroid/graphics/drawable/GradientDrawable;", "bgDrawable", "L", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public class w extends FrameLayout implements sn.q {
    public static final int M = 8;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public final AppCompatImageView imageView;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public int currentBackgroundColor;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public float[] currentCornerRadii;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public float currentBorderWidth;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    public int currentBorderColor;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    public String prevSrc;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    public String prevSrcId;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    public String prevAltText;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    public GradientDrawable bgDrawable;

    /* JADX INFO: compiled from: UniversalViewImage.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"An/w$b", "Landroid/view/ViewOutlineProvider;", "Landroid/view/View;", "view", "Landroid/graphics/Outline;", "outline", "", "getOutline", "(Landroid/view/View;Landroid/graphics/Outline;)V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b extends ViewOutlineProvider {
        public final /* synthetic */ GradientDrawable a;

        public b(GradientDrawable gradientDrawable) {
            this.a = gradientDrawable;
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            Intrinsics.j(view, "view");
            Intrinsics.j(outline, "outline");
            outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), this.a.getCornerRadius());
        }
    }

    /* JADX INFO: compiled from: UniversalViewImage.kt */
    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J)\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0010\u0010\u0005\u001a\f\u0012\u0006\b\u0000\u0012\u00020\u0002\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"An/w$c", "LC7/c;", "Landroid/graphics/Bitmap;", "resource", "LD7/d;", "transition", "", "e", "(Landroid/graphics/Bitmap;LD7/d;)V", "Landroid/graphics/drawable/Drawable;", "placeholder", "f", "(Landroid/graphics/drawable/Drawable;)V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c extends C7.c<Bitmap> {
        public final /* synthetic */ String G;

        public c(String str) {
            this.G = str;
        }

        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public void k(Bitmap resource, D7.d<? super Bitmap> transition) {
            Intrinsics.j(resource, "resource");
            w.this.setPrevSrc(this.G);
            w.this.getImageView().setImageBitmap(resource);
            w.this.k();
        }

        public void f(Drawable placeholder) {
            w.this.getImageView().setImageDrawable(placeholder);
        }
    }

    /* JADX INFO: compiled from: UniversalViewImage.kt */
    @Metadata(d1 = {"\u00001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J?\u0010\f\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ9\u0010\u0010\u001a\u00020\n2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"An/w$d", "LB7/h;", "Landroid/graphics/drawable/Drawable;", "resource", "", "model", "LC7/j;", "target", "Ll7/a;", "dataSource", "", "isFirstResource", "a", "(Landroid/graphics/drawable/Drawable;Ljava/lang/Object;LC7/j;Ll7/a;Z)Z", "Lcom/bumptech/glide/load/engine/GlideException;", "e", "h", "(Lcom/bumptech/glide/load/engine/GlideException;Ljava/lang/Object;LC7/j;Z)Z", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class d implements B7.h<Drawable> {
        public final /* synthetic */ String D;

        public d(String str) {
            this.D = str;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean i(Drawable resource, Object model, C7.j<Drawable> target, l7.a dataSource, boolean isFirstResource) {
            Intrinsics.j(resource, "resource");
            Intrinsics.j(model, "model");
            Intrinsics.j(dataSource, "dataSource");
            w.this.setPrevSrc(this.D);
            w.this.k();
            return false;
        }

        public boolean h(GlideException e, Object model, C7.j<Drawable> target, boolean isFirstResource) {
            Intrinsics.j(target, "target");
            w.this.j();
            return false;
        }
    }

    public /* synthetic */ w(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public static final Unit f(UniversalViewRenderState universalViewRenderState, UniversalViewData universalViewData, UniversalLinkData universalLinkData, View view) {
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

    private final void g(UniversalContentData contentData, boolean isCaptureMode) {
        String srcId = contentData != null ? contentData.getSrcId() : null;
        String strA = contentData != null ? wn.c.a(contentData) : null;
        if (!Intrinsics.e(srcId, this.prevSrcId)) {
            this.imageView.setImageDrawable(srcId != null ? un.b.a.d(getContext(), srcId) : null);
            this.prevSrcId = srcId;
        }
        if (strA == null || strA.length() == 0 || Intrinsics.e(strA, this.prevSrc)) {
            return;
        }
        if (isCaptureMode) {
            Intrinsics.g(com.bumptech.glide.b.w(this).h().R0(strA).g(com.bumptech.glide.load.engine.i.a).H0(new c(strA)));
            return;
        }
        B7.i iVarI = new B7.i().o(l7.b.DEFAULT).g(com.bumptech.glide.load.engine.i.a).p0(false).h().i();
        Intrinsics.i(iVarI, "dontTransform(...)");
        com.bumptech.glide.j jVarW = com.bumptech.glide.b.w(this.imageView).w(strA);
        Intrinsics.i(jVarW, "load(...)");
        Intrinsics.g(com.bumptech.glide.b.w(this.imageView).w(strA).z0(iVarI).Z0(jVarW).y0(new d(strA)).K0(this.imageView));
    }

    private final GradientDrawable getOrCreateBackground() {
        GradientDrawable gradientDrawable = this.bgDrawable;
        if (gradientDrawable != null) {
            return gradientDrawable;
        }
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setShape(0);
        this.bgDrawable = gradientDrawable2;
        setBackground(gradientDrawable2);
        return gradientDrawable2;
    }

    public final void b(UniversalViewData viewData) {
        Intrinsics.j(viewData, "viewData");
        UniversalContentData contentData = viewData.getContentData();
        String alt = contentData != null ? contentData.getAlt() : null;
        if (alt == null) {
            alt = "";
        }
        if (Intrinsics.e(alt, this.prevAltText)) {
            return;
        }
        this.imageView.setContentDescription(alt);
        setContentDescription(alt);
    }

    public final void c() {
        int i = (int) (this.currentBorderWidth * Resources.getSystem().getDisplayMetrics().density);
        float[] fArr = this.currentCornerRadii;
        GradientDrawable gradientDrawableB = Companion.C0000a.a.b(this.currentBackgroundColor, fArr, i, this.currentBorderColor);
        setBackground(gradientDrawableB);
        boolean z = false;
        if (fArr != null) {
            int length = fArr.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    break;
                }
                if (fArr[i2] > 0.0f) {
                    z = true;
                    break;
                }
                i2++;
            }
        }
        if (z != getClipToOutline()) {
            setClipToOutline(z);
            setOutlineProvider(z ? new b(gradientDrawableB) : ViewOutlineProvider.BACKGROUND);
        }
    }

    public final void d(final UniversalViewData viewData, final UniversalLinkData fallbackLink, final UniversalViewRenderState state) {
        Intrinsics.j(viewData, "viewData");
        Intrinsics.j(state, "state");
        setClickable(true);
        setFocusable(true);
        s50.h.m(this, 0L, new Function1() { // from class: An.u
            public final Object invoke(Object obj) {
                return w.f(state, viewData, fallbackLink, (View) obj);
            }
        }, 1, (Object) null);
    }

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

    public final AppCompatImageView getImageView() {
        return this.imageView;
    }

    public final String getPrevSrc() {
        return this.prevSrc;
    }

    public final void h(UniversalStyleData styleData) {
        ImageView.ScaleType scaleType;
        un.b bVar = un.b.a;
        Context context = getContext();
        Intrinsics.i(context, "getContext(...)");
        Integer numA = bVar.a(context, styleData != null ? styleData.getBorderColor() : null);
        Context context2 = getContext();
        Intrinsics.i(context2, "getContext(...)");
        Integer numA2 = bVar.a(context2, styleData != null ? styleData.getBackgroundColor() : null);
        this.currentBackgroundColor = numA2 != null ? numA2.intValue() : 0;
        Float fB = bVar.b(getContext(), styleData != null ? styleData.getRadius() : null);
        this.currentCornerRadii = fB != null ? new float[]{fB.floatValue() * Resources.getSystem().getDisplayMetrics().density} : null;
        this.currentBorderWidth = numA != null ? 1.0f : 0.0f;
        this.currentBorderColor = numA != null ? numA.intValue() : 0;
        AppCompatImageView appCompatImageView = this.imageView;
        if (styleData == null || (scaleType = styleData.getScaleType()) == null) {
            scaleType = ImageView.ScaleType.CENTER_CROP;
        }
        appCompatImageView.setScaleType(scaleType);
        c();
    }

    public final void i() {
        com.bumptech.glide.b.v(getContext().getApplicationContext()).n(this.imageView);
    }

    public final void j() {
        this.imageView.setBackgroundColor(getContext().getColor(2131099885));
    }

    public final boolean l(UniversalViewData viewData, UniversalViewRenderState state) {
        Intrinsics.j(viewData, "viewData");
        Intrinsics.j(state, "state");
        UniversalContentData contentData = viewData.getContentData();
        String src = contentData != null ? contentData.getSrc() : null;
        if (src != null && src.length() != 0) {
            return true;
        }
        UniversalContentData contentData2 = viewData.getContentData();
        String srcId = contentData2 != null ? contentData2.getSrcId() : null;
        return (srcId == null || srcId.length() == 0) ? false : true;
    }

    public final void setPrevSrc(String str) {
        this.prevSrc = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public w(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.j(context, "context");
        RecyclingImageView recyclingImageView = new RecyclingImageView(context);
        recyclingImageView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        this.imageView = recyclingImageView;
        addView(recyclingImageView);
    }

    public final void k() {
    }
}
