package com.kakao.talk.bubble.leverage.view.content;

import an.C1580b;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.kakao.talk.bubble.leverage.model.LeverageInfo;
import com.kakao.talk.bubble.leverage.model.component.CarouselTail;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CarouselCardTailViewItem.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0012B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000f\u0010\u000eR\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/kakao/talk/bubble/leverage/view/content/d;", "Lcom/kakao/talk/bubble/leverage/view/content/e;", "Landroid/content/Context;", "context", "Lcom/kakao/talk/bubble/leverage/model/LeverageInfo;", "leverageInfo", "Lcom/kakao/talk/bubble/leverage/model/component/CarouselTail;", "tail", "<init>", "(Landroid/content/Context;Lcom/kakao/talk/bubble/leverage/model/LeverageInfo;Lcom/kakao/talk/bubble/leverage/model/component/CarouselTail;)V", "Landroid/view/ViewGroup;", "layout", "", "r", "(Landroid/view/ViewGroup;)V", "V0", "x", "Lcom/kakao/talk/bubble/leverage/model/component/CarouselTail;", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class d extends e {

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public CarouselTail tail;

    /* JADX INFO: compiled from: CarouselCardTailViewItem.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\n\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\tR\u0017\u0010\u0010\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0016\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/kakao/talk/bubble/leverage/view/content/d$a;", "", "Landroid/view/ViewGroup;", "layout", "<init>", "(Lcom/kakao/talk/bubble/leverage/view/content/d;Landroid/view/ViewGroup;)V", "Landroid/view/View;", "a", "Landroid/view/View;", "()Landroid/view/View;", "tailContent", "Landroid/widget/ImageView;", "b", "Landroid/widget/ImageView;", "getMoreIcon", "()Landroid/widget/ImageView;", "moreIcon", "Landroid/widget/TextView;", "c", "Landroid/widget/TextView;", "getMoreText", "()Landroid/widget/TextView;", "moreText", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final View tailContent;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final ImageView moreIcon;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final TextView moreText;
        public final /* synthetic */ d d;

        public a(d dVar, ViewGroup viewGroup) {
            Intrinsics.j(viewGroup, "layout");
            this.d = dVar;
            View viewFindViewById = viewGroup.findViewById(2131366934);
            Intrinsics.i(viewFindViewById, "findViewById(...)");
            this.tailContent = viewFindViewById;
            View viewFindViewById2 = viewGroup.findViewById(2131365348);
            Intrinsics.i(viewFindViewById2, "findViewById(...)");
            this.moreIcon = (ImageView) viewFindViewById2;
            View viewFindViewById3 = viewGroup.findViewById(2131365350);
            Intrinsics.i(viewFindViewById3, "findViewById(...)");
            this.moreText = (TextView) viewFindViewById3;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final View getTailContent() {
            return this.tailContent;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Context context, LeverageInfo leverageInfo, CarouselTail carouselTail) {
        super(context, leverageInfo);
        Intrinsics.j(context, "context");
        Intrinsics.j(leverageInfo, "leverageInfo");
        Intrinsics.j(carouselTail, "tail");
        this.tail = carouselTail;
    }

    @Override // com.kakao.talk.bubble.leverage.view.content.n
    public void V0(ViewGroup layout) {
        Intrinsics.j(layout, "layout");
        a aVar = new a(this, layout);
        E0(aVar.getTailContent(), C1580b.a.CarouselTail.getValue());
        n.A0(this, aVar.getTailContent(), this.tail.getLink(), false, 4, null);
    }

    @Override // com.kakao.talk.bubble.leverage.view.content.n
    public void r(ViewGroup layout) {
        Intrinsics.j(layout, "layout");
        layout.setImportantForAccessibility(2);
        layout.addView(getInflater().inflate(2131558800, layout, false));
    }
}
