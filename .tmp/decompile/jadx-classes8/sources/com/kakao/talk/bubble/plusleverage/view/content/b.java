package com.kakao.talk.bubble.plusleverage.view.content;

import an.C1582d;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.kakao.talk.application.App;
import com.kakao.talk.bubble.plusleverage.model.PlusLeverageInfo;
import com.kakao.talk.bubble.plusleverage.model.component.PlusCarouselHead;
import com.kakao.talk.bubble.plusleverage.model.component.PlusLink;
import com.kakao.talk.bubble.plusleverage.model.component.PlusThumbnail;
import com.kakao.talk.bubble.plusleverage.model.component.PlusTitleDesc;
import com.kakao.talk.widget.RoundedImageView;
import iy0.s;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: PlusCarouselCardHeadViewItem.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\r\b\u0007\u0018\u0000 (2\u00020\u0001:\u0002)*B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ/\u0010\u0016\u001a\u00020\f2\n\u0010\u0011\u001a\u00060\u0010R\u00020\u00002\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J/\u0010\u001a\u001a\u00020\f2\n\u0010\u0011\u001a\u00060\u0010R\u00020\u00002\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ!\u0010 \u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0004\b \u0010!R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'¨\u0006+"}, d2 = {"Lcom/kakao/talk/bubble/plusleverage/view/content/b;", "Lcom/kakao/talk/bubble/plusleverage/view/content/e;", "Landroid/content/Context;", "context", "Lcom/kakao/talk/bubble/plusleverage/model/PlusLeverageInfo;", "leverageInfo", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusCarouselHead;", "head", "<init>", "(Landroid/content/Context;Lcom/kakao/talk/bubble/plusleverage/model/PlusLeverageInfo;Lcom/kakao/talk/bubble/plusleverage/model/component/PlusCarouselHead;)V", "Landroid/view/ViewGroup;", "layout", "", "y", "(Landroid/view/ViewGroup;)V", "p1", "Lcom/kakao/talk/bubble/plusleverage/view/content/b$a;", "holder", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusThumbnail;", "background", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusLink;", "link", "x1", "(Lcom/kakao/talk/bubble/plusleverage/view/content/b$a;Lcom/kakao/talk/bubble/plusleverage/model/component/PlusThumbnail;Lcom/kakao/talk/bubble/plusleverage/model/component/PlusLink;)V", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusTitleDesc;", "titleDesc", "z1", "(Lcom/kakao/talk/bubble/plusleverage/view/content/b$a;Lcom/kakao/talk/bubble/plusleverage/model/component/PlusTitleDesc;Lcom/kakao/talk/bubble/plusleverage/model/component/PlusLink;)V", "Landroid/widget/TextView;", "textView", "", "text", "y1", "(Landroid/widget/TextView;Ljava/lang/CharSequence;)V", "B", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusCarouselHead;", "getHead", "()Lcom/kakao/talk/bubble/plusleverage/model/component/PlusCarouselHead;", "setHead", "(Lcom/kakao/talk/bubble/plusleverage/model/component/PlusCarouselHead;)V", "C", "a", "b", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class b extends e {
    public static final int D = 8;
    public static final int E = 5;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    public PlusCarouselHead head;

    /* JADX INFO: compiled from: PlusCarouselCardHeadViewItem.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0010\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u0007\u0010\u000fR\u0017\u0010\u0011\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\t\u0010\b\u001a\u0004\b\r\u0010\nR\u0017\u0010\u0013\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0012\u0010\b\u001a\u0004\b\u0012\u0010\nR\u0017\u0010\u0019\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u001a\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u0015\u0010\u0018¨\u0006\u001b"}, d2 = {"Lcom/kakao/talk/bubble/plusleverage/view/content/b$a;", "", "Landroid/view/ViewGroup;", "layout", "<init>", "(Lcom/kakao/talk/bubble/plusleverage/view/content/b;Landroid/view/ViewGroup;)V", "Landroid/view/View;", "a", "Landroid/view/View;", "c", "()Landroid/view/View;", "frame", "Lcom/kakao/talk/widget/RoundedImageView;", "b", "Lcom/kakao/talk/widget/RoundedImageView;", "()Lcom/kakao/talk/widget/RoundedImageView;", "backgroundImage", "dummyView", "d", "textBox", "Landroid/widget/TextView;", "e", "Landroid/widget/TextView;", "f", "()Landroid/widget/TextView;", "txtTitle", "txtDesc", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final View frame;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final RoundedImageView backgroundImage;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final View dummyView;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public final View textBox;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public final TextView txtTitle;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        public final TextView txtDesc;
        public final /* synthetic */ b g;

        public a(b bVar, ViewGroup viewGroup) {
            Intrinsics.j(viewGroup, "layout");
            this.g = bVar;
            View viewFindViewById = viewGroup.findViewById(2131362144);
            Intrinsics.i(viewFindViewById, "findViewById(...)");
            this.frame = viewFindViewById;
            RoundedImageView roundedImageViewFindViewById = viewGroup.findViewById(2131362145);
            Intrinsics.i(roundedImageViewFindViewById, "findViewById(...)");
            this.backgroundImage = roundedImageViewFindViewById;
            View viewFindViewById2 = viewGroup.findViewById(2131363332);
            Intrinsics.i(viewFindViewById2, "findViewById(...)");
            this.dummyView = viewFindViewById2;
            View viewFindViewById3 = viewGroup.findViewById(2131366974);
            Intrinsics.i(viewFindViewById3, "findViewById(...)");
            this.textBox = viewFindViewById3;
            View viewFindViewById4 = viewGroup.findViewById(2131364985);
            Intrinsics.i(viewFindViewById4, "findViewById(...)");
            this.txtTitle = (TextView) viewFindViewById4;
            View viewFindViewById5 = viewGroup.findViewById(2131364984);
            Intrinsics.i(viewFindViewById5, "findViewById(...)");
            this.txtDesc = (TextView) viewFindViewById5;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final RoundedImageView getBackgroundImage() {
            return this.backgroundImage;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final View getDummyView() {
            return this.dummyView;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final View getFrame() {
            return this.frame;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final View getTextBox() {
            return this.textBox;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final TextView getTxtDesc() {
            return this.txtDesc;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final TextView getTxtTitle() {
            return this.txtTitle;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Context context, PlusLeverageInfo plusLeverageInfo, PlusCarouselHead plusCarouselHead) {
        super(context, plusLeverageInfo);
        Intrinsics.j(context, "context");
        Intrinsics.j(plusLeverageInfo, "leverageInfo");
        Intrinsics.j(plusCarouselHead, "head");
        this.head = plusCarouselHead;
    }

    @Override // com.kakao.talk.bubble.plusleverage.view.content.n
    public void p1(ViewGroup layout) {
        Intrinsics.j(layout, "layout");
        a aVar = new a(this, layout);
        x1(aVar, this.head.getBackground(), this.head.getLink());
        z1(aVar, this.head.getTitleDesc(), this.head.getLink());
    }

    public final void x1(a holder, PlusThumbnail background, PlusLink link) {
        RoundedImageView backgroundImage = holder.getBackgroundImage();
        View dummyView = holder.getDummyView();
        int dimensionPixelSize = App.I.a().getResources().getDimensionPixelSize(2131165350);
        if (getAspectRatio() != 1.0f) {
            dummyView.getLayoutParams().height = (int) (dimensionPixelSize / getAspectRatio());
        }
        Y0(holder.getFrame(), C1582d.a.CarouselHead.getValue());
        n.W0(this, holder.getFrame(), link, false, 4, null);
        if (background != null) {
            float fMin = background.getHeight() != 0 ? Math.min(Math.max(background.getWidth() / background.getHeight(), 0.75f), 2.0f) : 1.0f;
            float aspectRatio = getAspectRatio();
            if (fMin >= aspectRatio) {
                backgroundImage.getLayoutParams().height = (int) (dimensionPixelSize / aspectRatio);
            } else {
                backgroundImage.getLayoutParams().height = (int) (dimensionPixelSize / fMin);
            }
            w0(backgroundImage, background, ImageView.ScaleType.CENTER_CROP);
        }
    }

    @Override // com.kakao.talk.bubble.plusleverage.view.content.n
    public void y(ViewGroup layout) {
        Intrinsics.j(layout, "layout");
        layout.setImportantForAccessibility(2);
        layout.addView(getInflater().inflate(2131560778, layout, false));
    }

    public final void y1(TextView textView, CharSequence text) {
        String string;
        if (text == null || (string = text.toString()) == null) {
            string = "";
        }
        textView.setText(s.S(string, " ", " ", false, 4, (Object) null));
    }

    public final void z1(a holder, PlusTitleDesc titleDesc, PlusLink link) {
        String strB;
        String strA;
        String strA2;
        if (titleDesc == null || (((strB = titleDesc.b()) == null || StringsKt__StringsKt.z0(strB)) && ((strA = titleDesc.a()) == null || StringsKt__StringsKt.z0(strA)))) {
            s50.h.e(holder.getTextBox());
            return;
        }
        Y0(holder.getTextBox(), C1582d.a.CarouselHead.getValue());
        n.W0(this, holder.getTextBox(), link, false, 4, null);
        TextView txtTitle = holder.getTxtTitle();
        TextView txtDesc = holder.getTxtDesc();
        int i = E;
        txtTitle.setMaxLines(i);
        txtDesc.setMaxLines(i);
        String strB2 = titleDesc.b();
        if (strB2 != null && !StringsKt__StringsKt.z0(strB2) && (strA2 = titleDesc.a()) != null && !StringsKt__StringsKt.z0(strA2)) {
            txtTitle.setMaxLines(2);
            txtDesc.setMaxLines(3);
        }
        E(txtTitle);
        E(txtDesc);
        String strB3 = titleDesc.b();
        if (strB3 == null || StringsKt__StringsKt.z0(strB3)) {
            s50.h.e(txtTitle);
        } else {
            y1(txtTitle, titleDesc.b());
        }
        String strA3 = titleDesc.a();
        if (strA3 == null || StringsKt__StringsKt.z0(strA3)) {
            s50.h.e(txtDesc);
        } else {
            y1(txtDesc, titleDesc.a());
        }
        if (txtTitle.getVisibility() == 0) {
            txtTitle.setImportantForAccessibility(2);
        }
    }
}
