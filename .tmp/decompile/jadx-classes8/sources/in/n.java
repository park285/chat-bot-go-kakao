package in;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.application.App;
import com.kakao.talk.bubble.plusleverage.model.component.PlusThumbnail;
import com.kakao.talk.imagekiller.h;
import com.kakao.talk.imagekiller.j;
import com.kakao.talk.plusfriend.view.AspectRatioRecyclingImageView;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: PlusImageOptionButton.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eR\u0016\u0010\u0012\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0018\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001b\u0010\u001d\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lin/n;", "Lin/s;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusThumbnail;", "thumbnail", "", "W", "(Lcom/kakao/talk/bubble/plusleverage/model/component/PlusThumbnail;)V", "Lcom/kakao/talk/imagekiller/h;", "S", "Lcom/kakao/talk/imagekiller/h;", "imageHttpWorker", "Lcom/kakao/talk/plusfriend/view/AspectRatioRecyclingImageView;", "T", "Lkotlin/Lazy;", "getImageView", "()Lcom/kakao/talk/plusfriend/view/AspectRatioRecyclingImageView;", "imageView", "Landroid/widget/TextView;", "U", "getReferenceText", "()Landroid/widget/TextView;", "referenceText", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class n extends s {

    /* JADX INFO: renamed from: S, reason: from kotlin metadata */
    public com.kakao.talk.imagekiller.h imageHttpWorker;

    /* JADX INFO: renamed from: T, reason: from kotlin metadata */
    public final Lazy imageView;

    /* JADX INFO: renamed from: U, reason: from kotlin metadata */
    public final Lazy referenceText;

    public /* synthetic */ n(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public static final AspectRatioRecyclingImageView V(Context context, AttributeSet attributeSet, int i) {
        AspectRatioRecyclingImageView aspectRatioRecyclingImageView = new AspectRatioRecyclingImageView(context, attributeSet, i);
        ConstraintLayout.b bVar = new ConstraintLayout.b(-1, (int) (92 * Resources.getSystem().getDisplayMetrics().density));
        bVar.i = 0;
        bVar.t = 0;
        bVar.v = 0;
        aspectRatioRecyclingImageView.setLayoutParams(bVar);
        aspectRatioRecyclingImageView.setId(2131366087);
        aspectRatioRecyclingImageView.setAspectRatio(0.6666667f);
        aspectRatioRecyclingImageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        return aspectRatioRecyclingImageView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void X(n nVar, ImageView imageView, boolean z, h.a aVar) {
        if (z) {
            return;
        }
        imageView.setImageDrawable(new ColorDrawable(D2.b.getColor(nVar.getContext(), 2131100188)));
    }

    public static final TextView Y(Context context, AttributeSet attributeSet, int i, n nVar) {
        TextView textView = new TextView(context, attributeSet, i);
        ConstraintLayout.b bVar = new ConstraintLayout.b(0, -2);
        bVar.j = nVar.getImageView().getId();
        bVar.s = nVar.getNumberView().getId();
        bVar.v = 0;
        textView.setLayoutParams(bVar);
        textView.setMaxLines(1);
        textView.setText("가나다라");
        textView.setTextSize(1, 15.0f);
        textView.setId(2131366091);
        textView.setIncludeFontPadding(false);
        float f = 8;
        s50.h.k(textView, Integer.valueOf((int) (4 * Resources.getSystem().getDisplayMetrics().density)), Integer.valueOf((int) (f * Resources.getSystem().getDisplayMetrics().density)), Integer.valueOf((int) (Resources.getSystem().getDisplayMetrics().density * f)), (Integer) null, 8, (Object) null);
        s50.h.f(textView);
        return textView;
    }

    private final AspectRatioRecyclingImageView getImageView() {
        return (AspectRatioRecyclingImageView) this.imageView.getValue();
    }

    private final TextView getReferenceText() {
        return (TextView) this.referenceText.getValue();
    }

    public final void W(PlusThumbnail thumbnail) {
        h.a aVar = new h.a(thumbnail != null ? thumbnail.getThumbnailUrl() : null);
        aVar.u(getImageView().getWidth());
        aVar.s(getImageView().getHeight());
        com.kakao.talk.imagekiller.h hVar = this.imageHttpWorker;
        hVar.z(2131231856);
        hVar.p(aVar, getImageView(), new j.g() { // from class: in.k
            public final void b0(ImageView imageView, boolean z, Object obj) {
                n.X(this.C, imageView, z, (h.a) obj);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public n(final Context context, final AttributeSet attributeSet, final int i) {
        super(context, attributeSet, i, null);
        Intrinsics.j(context, "context");
        this.imageHttpWorker = new com.kakao.talk.imagekiller.h(App.I.a());
        this.imageView = LazyKt__LazyJVMKt.b(new Function0() { // from class: in.l
            public final Object invoke() {
                return n.V(context, attributeSet, i);
            }
        });
        this.referenceText = LazyKt__LazyJVMKt.b(new Function0() { // from class: in.m
            public final Object invoke() {
                return n.Y(context, attributeSet, i, this);
            }
        });
        float f = 8;
        setPadding(0, 0, 0, (int) (Resources.getSystem().getDisplayMetrics().density * f));
        addView(getImageView());
        addView(getReferenceText());
        ImageView numberView = getNumberView();
        ConstraintLayout.b layoutParams = numberView.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        }
        ConstraintLayout.b bVar = layoutParams;
        bVar.t = 0;
        bVar.i = getReferenceText().getId();
        bVar.l = getReferenceText().getId();
        numberView.setLayoutParams(bVar);
        s50.h.k(numberView, Integer.valueOf((int) (Resources.getSystem().getDisplayMetrics().density * f)), (Integer) null, (Integer) null, (Integer) null, 14, (Object) null);
        addView(numberView);
        TextView titleTextView = getTitleTextView();
        ConstraintLayout.b layoutParams2 = titleTextView.getLayoutParams();
        if (layoutParams2 == null) {
            throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        }
        ConstraintLayout.b bVar2 = layoutParams2;
        bVar2.t = getReferenceText().getId();
        bVar2.i = getReferenceText().getId();
        bVar2.v = getReferenceText().getId();
        titleTextView.setLayoutParams(bVar2);
        addView(titleTextView);
        TextView descriptionTextView = getDescriptionTextView();
        ConstraintLayout.b layoutParams3 = descriptionTextView.getLayoutParams();
        if (layoutParams3 == null) {
            throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        }
        ConstraintLayout.b bVar3 = layoutParams3;
        bVar3.j = getTitleTextView().getId();
        bVar3.v = 0;
        bVar3.l = 0;
        bVar3.H = 1.0f;
        descriptionTextView.setLayoutParams(bVar3);
        s50.h.k(descriptionTextView, (Integer) null, Integer.valueOf((int) (f * Resources.getSystem().getDisplayMetrics().density)), Integer.valueOf((int) (4 * Resources.getSystem().getDisplayMetrics().density)), (Integer) null, 9, (Object) null);
        addView(descriptionTextView);
    }
}
