package in;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.flexbox.FlexboxLayout;
import com.kakao.talk.bubble.plusleverage.model.component.PlusCatalogListItem;
import com.kakao.talk.bubble.plusleverage.model.component.PlusLink;
import com.kakao.talk.bubble.plusleverage.model.component.PlusThumbnail;
import com.kakao.talk.plusfriend.view.AspectRatioRecyclingImageView;
import es.G1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PlusCatalogListAdapter.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u001c\u0010\b\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\u00070\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0003\u001a\u00020\u00028\u0014X\u0094\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lin/d;", "Lin/b;", "Les/G1;", "binding", "Lkotlin/Function2;", "Landroid/view/View;", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusLink;", "", "clickListener", "Landroid/view/View$OnLongClickListener;", "onLongClickListener", "<init>", "(Les/G1;Lkotlin/jvm/functions/Function2;Landroid/view/View$OnLongClickListener;)V", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusCatalogListItem;", "item", "", "needToResize", "n0", "(Lcom/kakao/talk/bubble/plusleverage/model/component/PlusCatalogListItem;Z)V", "F", "Les/G1;", "v0", "()Les/G1;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class d extends b {

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public final G1 binding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(G1 g1, Function2<? super View, ? super PlusLink, Unit> function2, View.OnLongClickListener onLongClickListener) {
        super(g1, function2, onLongClickListener);
        Intrinsics.j(g1, "binding");
        Intrinsics.j(function2, "clickListener");
        this.binding = g1;
    }

    @Override // in.b
    public void n0(PlusCatalogListItem item, boolean needToResize) {
        Intrinsics.j(item, "item");
        if (needToResize) {
            getBinding().i.setAspectRatio(0.5f);
        }
        AspectRatioRecyclingImageView aspectRatioRecyclingImageView = getBinding().i;
        PlusThumbnail thumbnail = item.getThumbnail();
        aspectRatioRecyclingImageView.setScaleType(thumbnail != null ? thumbnail.c() : null);
        com.bumptech.glide.k kVarW = com.bumptech.glide.b.w(getBinding().i);
        PlusThumbnail thumbnail2 = item.getThumbnail();
        kVarW.w(thumbnail2 != null ? thumbnail2.getThumbnailUrl() : null).d0(2131231856).K0(getBinding().i);
        getBinding().k.setText(item.getTitle());
        if (item.t()) {
            FlexboxLayout flexboxLayout = getBinding().c;
            Intrinsics.i(flexboxLayout, "discountLayout");
            s50.h.o(flexboxLayout);
            String generalPriceDescription = item.getGeneralPriceDescription();
            if (generalPriceDescription != null && generalPriceDescription.length() != 0) {
                TextView textView = getBinding().e;
                Intrinsics.i(textView, "discountPriceDescription");
                s50.h.o(textView);
                getBinding().e.setText(item.getGeneralPriceDescription());
            }
            getBinding().d.setText(PlusCatalogListItem.j(item, item.getGeneralPrice(), false, 2, null));
        }
        if (item.u()) {
            FlexboxLayout flexboxLayout2 = getBinding().h;
            Intrinsics.i(flexboxLayout2, "specialPriceLayout");
            s50.h.o(flexboxLayout2);
            getBinding().g.setText(item.getSpecialPriceDescription());
            getBinding().f.setText(PlusCatalogListItem.j(item, item.getSpecialPrice(), false, 2, null));
        }
        String description = item.getDescription();
        if (description != null && description.length() != 0) {
            TextView textView2 = getBinding().b;
            Intrinsics.i(textView2, "description");
            s50.h.o(textView2);
            getBinding().b.setText(item.getDescription());
        }
        q0().invoke(((RecyclerView.F) this).itemView, item.getLink());
        ((RecyclerView.F) this).itemView.setOnLongClickListener(getOnLongClickListener());
    }

    /* JADX INFO: renamed from: v0, reason: from getter */
    public G1 getBinding() {
        return this.binding;
    }
}
