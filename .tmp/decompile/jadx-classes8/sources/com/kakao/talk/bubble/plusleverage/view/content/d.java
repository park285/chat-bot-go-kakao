package com.kakao.talk.bubble.plusleverage.view.content;

import an.C1582d;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.kakao.talk.bubble.plusleverage.model.PlusLeverageInfo;
import com.kakao.talk.bubble.plusleverage.model.component.PlusCarouselTail;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PlusCarouselCardTailViewItem.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0012B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000f\u0010\u000eR\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/kakao/talk/bubble/plusleverage/view/content/d;", "Lcom/kakao/talk/bubble/plusleverage/view/content/e;", "Landroid/content/Context;", "context", "Lcom/kakao/talk/bubble/plusleverage/model/PlusLeverageInfo;", "leverageInfo", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusCarouselTail;", "tail", "<init>", "(Landroid/content/Context;Lcom/kakao/talk/bubble/plusleverage/model/PlusLeverageInfo;Lcom/kakao/talk/bubble/plusleverage/model/component/PlusCarouselTail;)V", "Landroid/view/ViewGroup;", "layout", "", "y", "(Landroid/view/ViewGroup;)V", "p1", "B", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusCarouselTail;", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class d extends e {

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    public PlusCarouselTail tail;

    /* JADX INFO: compiled from: PlusCarouselCardTailViewItem.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\n\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\tR\u0017\u0010\u0010\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/kakao/talk/bubble/plusleverage/view/content/d$a;", "", "Landroid/view/ViewGroup;", "layout", "<init>", "(Lcom/kakao/talk/bubble/plusleverage/view/content/d;Landroid/view/ViewGroup;)V", "Landroid/view/View;", "a", "Landroid/view/View;", "()Landroid/view/View;", "tailContent", "Landroid/widget/ImageView;", "b", "Landroid/widget/ImageView;", "getMoreIcon", "()Landroid/widget/ImageView;", "moreIcon", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final View tailContent;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final ImageView moreIcon;
        public final /* synthetic */ d c;

        public a(d dVar, ViewGroup viewGroup) {
            Intrinsics.j(viewGroup, "layout");
            this.c = dVar;
            View viewFindViewById = viewGroup.findViewById(2131366934);
            Intrinsics.i(viewFindViewById, "findViewById(...)");
            this.tailContent = viewFindViewById;
            View viewFindViewById2 = viewGroup.findViewById(2131365348);
            Intrinsics.i(viewFindViewById2, "findViewById(...)");
            this.moreIcon = (ImageView) viewFindViewById2;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final View getTailContent() {
            return this.tailContent;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Context context, PlusLeverageInfo plusLeverageInfo, PlusCarouselTail plusCarouselTail) {
        super(context, plusLeverageInfo);
        Intrinsics.j(context, "context");
        Intrinsics.j(plusLeverageInfo, "leverageInfo");
        Intrinsics.j(plusCarouselTail, "tail");
        this.tail = plusCarouselTail;
    }

    @Override // com.kakao.talk.bubble.plusleverage.view.content.n
    public void p1(ViewGroup layout) {
        Intrinsics.j(layout, "layout");
        a aVar = new a(this, layout);
        Y0(aVar.getTailContent(), C1582d.a.CarouselTail.getValue());
        n.W0(this, aVar.getTailContent(), this.tail.getLink(), false, 4, null);
    }

    @Override // com.kakao.talk.bubble.plusleverage.view.content.n
    public void y(ViewGroup layout) {
        Intrinsics.j(layout, "layout");
        layout.setImportantForAccessibility(2);
        layout.addView(getInflater().inflate(2131560779, layout, false));
    }
}
