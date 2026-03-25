package com.kakao.talk.bubble.plusleverage.view.content;

import an.C1582d;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.kakao.talk.bubble.leverage.model.component.TextAttribute;
import com.kakao.talk.bubble.plusleverage.model.PlusContent;
import com.kakao.talk.bubble.plusleverage.model.PlusLeverageAttachment;
import com.kakao.talk.bubble.plusleverage.model.component.PlusArticleListItem;
import com.kakao.talk.bubble.plusleverage.model.component.PlusButtonListItem;
import com.kakao.talk.bubble.plusleverage.model.component.PlusHeader;
import com.kakao.talk.bubble.plusleverage.model.component.PlusThumbnail;
import com.kakao.talk.bubble.plusleverage.model.content.PlusListContent;
import com.kakao.talk.widget.RoundedImageView;
import in.y;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: PlusListViewItem.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 D2\u00020\u0001:\u0001EB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\fJ!\u0010\u0012\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0014\u0010\fJ\u0017\u0010\u0015\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0015\u0010\fJ\u0017\u0010\u0016\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0016\u0010\fJ\u0017\u0010\u0017\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0017\u0010\fJ\u001f\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001c\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001c\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001d\u0010\fJ\u0017\u0010\u001e\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001e\u0010\fJ\u0017\u0010\u001f\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001f\u0010\fJ'\u0010$\u001a\u00020\n2\u0006\u0010 \u001a\u00020\u00182\u0006\u0010!\u001a\u00020\u00182\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b$\u0010%J\u0017\u0010&\u001a\u00020\n2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b&\u0010'J\u001f\u0010)\u001a\u00020(2\u0006\u0010 \u001a\u00020\u00182\u0006\u0010!\u001a\u00020\u0018H\u0002¢\u0006\u0004\b)\u0010*J'\u0010/\u001a\u00020(2\u0006\u0010,\u001a\u00020+2\u0006\u0010\t\u001a\u00020+2\u0006\u0010.\u001a\u00020-H\u0002¢\u0006\u0004\b/\u00100J'\u00102\u001a\u00020(2\u0006\u0010,\u001a\u00020+2\u0006\u00101\u001a\u00020-2\u0006\u0010 \u001a\u00020\u0018H\u0002¢\u0006\u0004\b2\u00103J\u001f\u00104\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\"2\u0006\u0010.\u001a\u00020-H\u0002¢\u0006\u0004\b4\u00105J\u001f\u00108\u001a\u00020\n2\u0006\u00106\u001a\u00020\u000e2\u0006\u00107\u001a\u00020\u000eH\u0002¢\u0006\u0004\b8\u00109J\u000f\u0010:\u001a\u00020\u0018H\u0002¢\u0006\u0004\b:\u0010;R\u0014\u0010?\u001a\u00020<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u0016\u0010C\u001a\u00020@8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010B¨\u0006F"}, d2 = {"Lcom/kakao/talk/bubble/plusleverage/view/content/o;", "Lcom/kakao/talk/bubble/plusleverage/view/content/e;", "Landroid/content/Context;", "context", "Lcom/kakao/talk/bubble/plusleverage/model/PlusLeverageAttachment;", "leverageAttachment", "<init>", "(Landroid/content/Context;Lcom/kakao/talk/bubble/plusleverage/model/PlusLeverageAttachment;)V", "Landroid/view/ViewGroup;", "layout", "", "A1", "(Landroid/view/ViewGroup;)V", "N1", "Landroid/widget/TextView;", "textView", "", "text", "G1", "(Landroid/widget/TextView;Ljava/lang/CharSequence;)V", "y", "p1", "O1", "z1", "", "resouceId", "B1", "(ILandroid/view/ViewGroup;)V", "y1", "L1", "M1", "P1", "index", "length", "Landroid/view/View;", "parent", "C1", "(IILandroid/view/View;)V", "J1", "(Landroid/view/View;)V", "", "E1", "(II)Z", "Landroid/widget/FrameLayout;", "imageFrame", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusArticleListItem;", "articleListItem", "H1", "(Landroid/widget/FrameLayout;Landroid/widget/FrameLayout;Lcom/kakao/talk/bubble/plusleverage/model/component/PlusArticleListItem;)Z", "item", "I1", "(Landroid/widget/FrameLayout;Lcom/kakao/talk/bubble/plusleverage/model/component/PlusArticleListItem;I)Z", "K1", "(Landroid/view/View;Lcom/kakao/talk/bubble/plusleverage/model/component/PlusArticleListItem;)V", "title", "description", "F1", "(Landroid/widget/TextView;Landroid/widget/TextView;)V", "D1", "()I", "Lcom/kakao/talk/bubble/plusleverage/model/content/PlusListContent;", "B", "Lcom/kakao/talk/bubble/plusleverage/model/content/PlusListContent;", "listContent", "Lin/y;", "C", "Lin/y;", "thumbnailListLayout", "D", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class o extends e {
    public static final int E = 8;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    public final PlusListContent listContent;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public y thumbnailListLayout;

    /* JADX INFO: compiled from: PlusListViewItem.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J!\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/kakao/talk/bubble/plusleverage/view/content/o$b", "Lin/y$b;", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusThumbnail;", "thumbnail", "", "viewItem", "", "a", "(Lcom/kakao/talk/bubble/plusleverage/model/component/PlusThumbnail;Ljava/lang/Object;)F", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class b implements y.b {
        public b() {
        }

        @Override // in.y.b
        public float a(PlusThumbnail thumbnail, Object viewItem) {
            Intrinsics.j(viewItem, "viewItem");
            float width = (thumbnail == null || thumbnail.getWidth() == 0) ? 1.0f : thumbnail.getWidth() / thumbnail.getHeight();
            if (o.this.f0()) {
                if (o.this.listContent.i()) {
                    return 1.0f;
                }
                return Math.min(Math.max(width, 0.5f), 2.0f);
            }
            if (o.this.listContent.i()) {
                return 1.0f;
            }
            if (((o) viewItem).c0()) {
                return Math.min(Math.max(width, 1.0f), 2.0f);
            }
            return thumbnail != null ? thumbnail.h() : false ? o.this.getContext().getResources().getDimensionPixelSize(2131165350) / (38 * Resources.getSystem().getDisplayMetrics().density) : Math.min(Math.max(width, 0.5f), 2.0f);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(Context context, PlusLeverageAttachment plusLeverageAttachment) {
        super(context, plusLeverageAttachment.getLeverageInfo());
        Intrinsics.j(context, "context");
        Intrinsics.j(plusLeverageAttachment, "leverageAttachment");
        PlusContent content = plusLeverageAttachment.getContent();
        Intrinsics.h(content, "null cannot be cast to non-null type com.kakao.talk.bubble.plusleverage.model.content.PlusListContent");
        PlusListContent plusListContent = (PlusListContent) content;
        this.listContent = plusListContent;
        this.thumbnailListLayout = new y(plusListContent.getThumbnailCnt(), plusListContent.r());
    }

    private final void A1(ViewGroup layout) {
        if (this.listContent.v()) {
            this.thumbnailListLayout.a(getInflater(), layout);
        }
    }

    private final void G1(TextView textView, CharSequence text) {
        if (text != null) {
            com.kakao.talk.util.h.g(com.kakao.talk.util.h.a, textView, text, false, 0.8f, J(), getChatLog(), (TextAttribute) null, false, 192, (Object) null);
        }
    }

    private final void N1(ViewGroup layout) {
        if (this.listContent.v()) {
            this.thumbnailListLayout.k(new b());
            this.thumbnailListLayout.e(layout, this);
            this.thumbnailListLayout.f(layout, false, this, getLeverageInfo(), D1() == 2);
        }
    }

    public final void B1(int resouceId, ViewGroup layout) {
        List<PlusArticleListItem> listM = this.listContent.m();
        if (listM == null || listM.isEmpty()) {
            return;
        }
        int size = listM.size() <= 5 ? listM.size() : 5;
        for (int i = 0; i < size; i++) {
            if (i == 0 && c0() && !s0()) {
                layout.addView(getInflater().inflate(2131558914, (ViewGroup) null));
            } else {
                layout.addView(getInflater().inflate(resouceId, (ViewGroup) null));
            }
        }
    }

    public final void C1(int index, int length, View parent) {
        if (i0() || E1(index, length)) {
            View viewFindViewById = parent.findViewById(2131362995);
            if (viewFindViewById != null) {
                viewFindViewById.setBackgroundResource(0);
                return;
            }
            return;
        }
        View viewFindViewById2 = parent.findViewById(2131362995);
        if (viewFindViewById2 != null) {
            viewFindViewById2.setBackgroundResource(2131235695);
        }
    }

    public final int D1() {
        return (this.listContent.u() ? 1 : 0) + (this.listContent.v() ? 1 : 0);
    }

    public final boolean E1(int index, int length) {
        return index == length - 1;
    }

    public final void F1(TextView title, TextView description) {
        if (description.getVisibility() == 0) {
            description.setContentDescription(description.getText());
            P40.a.p(P40.a.a, description, (String) null, 2, (Object) null);
        } else {
            title.setContentDescription(title.getText());
            P40.a.p(P40.a.a, title, (String) null, 2, (Object) null);
        }
    }

    public final boolean H1(FrameLayout imageFrame, FrameLayout layout, PlusArticleListItem articleListItem) {
        View viewFindViewById = imageFrame.findViewById(2131367139);
        Y0(viewFindViewById, C1582d.a.ListItem.value(1));
        Intrinsics.g(viewFindViewById);
        K1(viewFindViewById, articleListItem);
        View viewFindViewById2 = layout.findViewById(2131367703);
        Intrinsics.h(viewFindViewById2, "null cannot be cast to non-null type android.widget.LinearLayout");
        LinearLayout linearLayout = (LinearLayout) viewFindViewById2;
        PlusThumbnail thumbnail = articleListItem.getThumbnail();
        if (thumbnail != null) {
            View viewFindViewById3 = imageFrame.findViewById(2131365005);
            if (thumbnail.i()) {
                View viewFindViewById4 = layout.findViewById(2131364365);
                if (viewFindViewById4 != null) {
                    s50.h.o(viewFindViewById4);
                    P40.a.p(P40.a.a, viewFindViewById4, (String) null, 2, (Object) null);
                }
                if (viewFindViewById3 != null) {
                    s50.h.o(viewFindViewById3);
                }
                return true;
            }
            if (thumbnail.b() > 0) {
                s50.h.o(linearLayout);
                View viewFindViewById5 = linearLayout.findViewById(2131365825);
                Intrinsics.g(viewFindViewById5);
                s50.h.o(viewFindViewById5);
                viewFindViewById5.setContentDescription(viewFindViewById5.getContext().getString(2132026370));
                P40.a.p(P40.a.a, viewFindViewById5, (String) null, 2, (Object) null);
                if (viewFindViewById3 != null) {
                    s50.h.o(viewFindViewById3);
                }
                return true;
            }
            s50.h.e(linearLayout);
        }
        return false;
    }

    public final boolean I1(FrameLayout imageFrame, PlusArticleListItem item, int index) {
        View viewFindViewById = imageFrame.findViewById(2131367139);
        Y0(viewFindViewById, C1582d.a.ListItem.value(index + 1));
        Intrinsics.g(viewFindViewById);
        K1(viewFindViewById, item);
        LinearLayout linearLayout = (LinearLayout) viewFindViewById.findViewById(2131367704);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.setMargins(0, 0, 0, 0);
        layoutParams.gravity = 8388693;
        linearLayout.setLayoutParams(layoutParams);
        PlusThumbnail thumbnail = item.getThumbnail();
        if (thumbnail != null) {
            View viewFindViewById2 = imageFrame.findViewById(2131365005);
            if (thumbnail.i()) {
                View viewFindViewById3 = linearLayout.findViewById(2131364364);
                Intrinsics.g(viewFindViewById3);
                s50.h.o(viewFindViewById3);
                P40.a.p(P40.a.a, viewFindViewById3, (String) null, 2, (Object) null);
                Intrinsics.g(viewFindViewById2);
                s50.h.o(viewFindViewById2);
                return true;
            }
            if (thumbnail.b() > 0) {
                ImageView imageView = (ImageView) linearLayout.findViewById(2131365822);
                Intrinsics.g(imageView);
                s50.h.o(imageView);
                imageView.setContentDescription(imageView.getContext().getString(2132026370));
                P40.a.p(P40.a.a, imageView, (String) null, 2, (Object) null);
                Intrinsics.g(viewFindViewById2);
                s50.h.o(viewFindViewById2);
                return true;
            }
        }
        return false;
    }

    public final void J1(View parent) {
        if (this.listContent.s()) {
            parent.setPadding(parent.getPaddingLeft(), parent.getPaddingTop(), parent.getPaddingRight(), (int) (5 * Resources.getSystem().getDisplayMetrics().density));
        } else {
            if (i0()) {
                return;
            }
            parent.setPadding(parent.getPaddingLeft(), parent.getPaddingTop(), parent.getPaddingRight(), (int) (7 * Resources.getSystem().getDisplayMetrics().density));
        }
    }

    public final void K1(View layout, PlusArticleListItem articleListItem) {
        n.W0(this, layout, articleListItem.getLink(), false, 4, null);
        layout.setImportantForAccessibility(2);
        PlusThumbnail thumbnail = articleListItem.getThumbnail();
        if (thumbnail != null) {
            RoundedImageView roundedImageViewFindViewById = layout.findViewById(2131367124);
            roundedImageViewFindViewById.updateRadius((int) (Resources.getSystem().getDisplayMetrics().density * 1.5f));
            roundedImageViewFindViewById.setRound(RoundedImageView.Companion.getROUND_ALL());
            roundedImageViewFindViewById.setBorderStrokeWidth(0.0f);
            Intrinsics.g(roundedImageViewFindViewById);
            w0(roundedImageViewFindViewById, thumbnail, thumbnail.c());
            roundedImageViewFindViewById.setImportantForAccessibility(2);
        }
    }

    public final void L1(ViewGroup layout) {
        View viewFindViewById = layout.findViewById(2131362533);
        Intrinsics.h(viewFindViewById, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewFindViewById;
        List<PlusButtonListItem> listN = this.listContent.n();
        if (listN == null || listN.isEmpty()) {
            viewGroup.setVisibility(c0() ? 8 : 0);
            return;
        }
        s50.h.o(viewGroup);
        if (c0() || getFooterType() == 2) {
            float f = Resources.getSystem().getDisplayMetrics().density;
            i = (int) (f * 11.0f);
        }
        ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
        Intrinsics.h(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = i;
        l1(viewGroup, this.listContent.n(), this.listContent.o());
    }

    public final void M1(ViewGroup layout) {
        PlusHeader header;
        if (this.listContent.u() && (header = this.listContent.getHeader()) != null) {
            View viewFindViewById = layout.findViewById(2131364967);
            Intrinsics.i(viewFindViewById, "findViewById(...)");
            LinearLayout linearLayout = (LinearLayout) viewFindViewById;
            View viewFindViewById2 = layout.findViewById(2131365001);
            Intrinsics.i(viewFindViewById2, "findViewById(...)");
            TextView textView = (TextView) viewFindViewById2;
            View viewFindViewById3 = layout.findViewById(2131364996);
            Intrinsics.i(viewFindViewById3, "findViewById(...)");
            ImageView imageView = (ImageView) viewFindViewById3;
            String icon = header.getIcon();
            if (icon == null || StringsKt__StringsKt.z0(icon)) {
                s50.h.e(imageView);
            } else {
                s50.h.o(imageView);
                yK.e.u(O(), header.getIcon(), imageView, (yK.d) null, 4, (Object) null);
            }
            if (header.d() != null) {
                textView.setText(header.d());
                P40.a.p(P40.a.a, textView, (String) null, 2, (Object) null);
                E(textView);
            }
            View viewFindViewById4 = layout.findViewById(2131365002);
            Y0(viewFindViewById4, C1582d.a.Header.getValue());
            n.W0(this, viewFindViewById4, header.getLink(), false, 4, null);
            if (!c0() || s0()) {
                linearLayout.setGravity(8388627);
                linearLayout.setBackgroundResource(2131235695);
            } else {
                linearLayout.setGravity(17);
                linearLayout.setBackground(null);
            }
        }
    }

    public void O1(ViewGroup layout) {
        Intrinsics.j(layout, "layout");
        if (s0()) {
            layout.setPadding(layout.getPaddingLeft(), layout.getPaddingTop(), layout.getPaddingRight(), 0);
            return;
        }
        if (c0()) {
            List<PlusButtonListItem> listN = this.listContent.n();
            if (listN == null || listN.isEmpty()) {
                layout.setPadding(layout.getPaddingLeft(), layout.getPaddingTop(), layout.getPaddingRight(), (int) (5 * Resources.getSystem().getDisplayMetrics().density));
                return;
            } else {
                layout.setPadding(layout.getPaddingLeft(), layout.getPaddingTop(), layout.getPaddingRight(), 0);
                return;
            }
        }
        List<PlusButtonListItem> listN2 = this.listContent.n();
        if (listN2 == null || listN2.isEmpty()) {
            layout.setPadding(layout.getPaddingLeft(), layout.getPaddingTop(), layout.getPaddingRight(), getFooterType() == 2 ? (int) (11 * Resources.getSystem().getDisplayMetrics().density) : 0);
        } else {
            layout.setPadding(layout.getPaddingLeft(), layout.getPaddingTop(), layout.getPaddingRight(), (int) (11 * Resources.getSystem().getDisplayMetrics().density));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x013f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void P1(android.view.ViewGroup r13) {
        /*
            Method dump skipped, instruction units count: 358
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.bubble.plusleverage.view.content.o.P1(android.view.ViewGroup):void");
    }

    @Override // com.kakao.talk.bubble.plusleverage.view.content.n
    public void p1(ViewGroup layout) {
        Intrinsics.j(layout, "layout");
        M1(layout);
        N1(layout);
        P1(layout);
        L1(layout);
        O1(layout);
    }

    @Override // com.kakao.talk.bubble.plusleverage.view.content.n
    public void y(ViewGroup layout) {
        Intrinsics.j(layout, "layout");
        super.y(layout);
        layout.removeAllViews();
        z1(layout);
        A1(layout);
        if (s0()) {
            B1(2131558933, layout);
            y1(2131558912, layout);
        } else if (c0()) {
            B1(2131558915, layout);
            y1(2131558913, layout);
        } else if (this.listContent.s()) {
            B1(2131558930, layout);
            y1(2131558931, layout);
        } else {
            B1(2131558933, layout);
            y1(2131558931, layout);
        }
        if (c0() || s0()) {
            ((LinearLayout) layout.findViewById(2131362947)).getLayoutParams().width = getContext().getResources().getConfiguration().orientation == 1 ? -1 : r50.i.a.i(getContext()) - ((int) (53 * Resources.getSystem().getDisplayMetrics().density));
        }
    }

    public final void y1(int resouceId, ViewGroup layout) {
        getInflater().inflate(resouceId, layout, true);
        View viewFindViewById = layout.findViewById(2131362533);
        Intrinsics.h(viewFindViewById, "null cannot be cast to non-null type android.view.ViewGroup");
        w((ViewGroup) viewFindViewById, this.listContent.n(), this.listContent.o());
    }

    public final void z1(ViewGroup layout) {
        if (this.listContent.u()) {
            getInflater().inflate(2131558932, layout, true);
        }
    }
}
