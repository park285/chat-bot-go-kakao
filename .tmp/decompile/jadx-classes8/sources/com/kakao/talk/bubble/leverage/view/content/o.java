package com.kakao.talk.bubble.leverage.view.content;

import Xm.a;
import an.C1580b;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.kakao.talk.bubble.leverage.model.Content;
import com.kakao.talk.bubble.leverage.model.LeverageAttachment;
import com.kakao.talk.bubble.leverage.model.component.ArticleListItem;
import com.kakao.talk.bubble.leverage.model.component.ButtonListItem;
import com.kakao.talk.bubble.leverage.model.component.Header;
import com.kakao.talk.bubble.leverage.model.component.TextAttribute;
import com.kakao.talk.bubble.leverage.model.component.Thumbnail;
import com.kakao.talk.bubble.leverage.model.component.TitleDesc;
import com.kakao.talk.bubble.leverage.model.content.ListContent;
import com.kakao.talk.widget.RoundedImageView;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import mf.O3;

/* JADX INFO: compiled from: ListViewItem.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 D2\u00020\u0001:\u0001EB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\fJ!\u0010\u0012\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0014\u0010\fJ\u0017\u0010\u0015\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0015\u0010\fJ\u0017\u0010\u0016\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0016\u0010\fJ\u0017\u0010\u0017\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0017\u0010\fJ\u001f\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001c\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001c\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001d\u0010\fJ\u0017\u0010\u001e\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001e\u0010\fJ\u0017\u0010\u001f\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001f\u0010\fJ'\u0010$\u001a\u00020\n2\u0006\u0010 \u001a\u00020\u00182\u0006\u0010!\u001a\u00020\u00182\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b$\u0010%J\u0017\u0010&\u001a\u00020\n2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b&\u0010'J\u001f\u0010)\u001a\u00020(2\u0006\u0010 \u001a\u00020\u00182\u0006\u0010!\u001a\u00020\u0018H\u0002¢\u0006\u0004\b)\u0010*J'\u0010/\u001a\u00020(2\u0006\u0010,\u001a\u00020+2\u0006\u0010\t\u001a\u00020+2\u0006\u0010.\u001a\u00020-H\u0002¢\u0006\u0004\b/\u00100J'\u00102\u001a\u00020(2\u0006\u0010,\u001a\u00020+2\u0006\u00101\u001a\u00020-2\u0006\u0010 \u001a\u00020\u0018H\u0002¢\u0006\u0004\b2\u00103J\u001f\u00104\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\"2\u0006\u0010.\u001a\u00020-H\u0002¢\u0006\u0004\b4\u00105J!\u00108\u001a\u00020\n2\u0006\u00106\u001a\u00020\u000e2\b\u00107\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b8\u00109J\u000f\u0010:\u001a\u00020\u0018H\u0002¢\u0006\u0004\b:\u0010;R\u0014\u0010?\u001a\u00020<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u0016\u0010C\u001a\u00020@8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010B¨\u0006F"}, d2 = {"Lcom/kakao/talk/bubble/leverage/view/content/o;", "Lcom/kakao/talk/bubble/leverage/view/content/e;", "Landroid/content/Context;", "context", "Lcom/kakao/talk/bubble/leverage/model/LeverageAttachment;", "leverageAttachment", "<init>", "(Landroid/content/Context;Lcom/kakao/talk/bubble/leverage/model/LeverageAttachment;)V", "Landroid/view/ViewGroup;", "layout", "", "g1", "(Landroid/view/ViewGroup;)V", "t1", "Landroid/widget/TextView;", "textView", "", "text", "m1", "(Landroid/widget/TextView;Ljava/lang/CharSequence;)V", "r", "V0", "u1", "f1", "", "resouceId", "h1", "(ILandroid/view/ViewGroup;)V", "e1", "r1", "s1", "v1", "index", "length", "Landroid/view/View;", "parent", "i1", "(IILandroid/view/View;)V", "p1", "(Landroid/view/View;)V", "", "k1", "(II)Z", "Landroid/widget/FrameLayout;", "imageFrame", "Lcom/kakao/talk/bubble/leverage/model/component/ArticleListItem;", "articleListItem", "n1", "(Landroid/widget/FrameLayout;Landroid/widget/FrameLayout;Lcom/kakao/talk/bubble/leverage/model/component/ArticleListItem;)Z", "item", "o1", "(Landroid/widget/FrameLayout;Lcom/kakao/talk/bubble/leverage/model/component/ArticleListItem;I)Z", "q1", "(Landroid/view/View;Lcom/kakao/talk/bubble/leverage/model/component/ArticleListItem;)V", "title", "description", "l1", "(Landroid/widget/TextView;Landroid/widget/TextView;)V", "j1", "()I", "Lcom/kakao/talk/bubble/leverage/model/content/ListContent;", "x", "Lcom/kakao/talk/bubble/leverage/model/content/ListContent;", "listContent", "LXm/a;", "y", "LXm/a;", "thumbnailListLayout", "z", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class o extends e {

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public final ListContent listContent;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    public Xm.a thumbnailListLayout;
    public static final int A = 8;

    /* JADX INFO: compiled from: ListViewItem.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J!\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/kakao/talk/bubble/leverage/view/content/o$b", "LXm/a$b;", "Lcom/kakao/talk/bubble/leverage/model/component/Thumbnail;", "thumbnail", "", "viewItem", "", "a", "(Lcom/kakao/talk/bubble/leverage/model/component/Thumbnail;Ljava/lang/Object;)F", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class b implements a.b {
        public b() {
        }

        @Override // Xm.a.b
        public float a(Thumbnail thumbnail, Object viewItem) {
            Intrinsics.j(viewItem, "viewItem");
            float width = (thumbnail == null || thumbnail.getWidth() == 0) ? 1.0f : thumbnail.getWidth() / thumbnail.getHeight();
            if (o.this.S()) {
                if (o.this.listContent.i()) {
                    return 1.0f;
                }
                return Math.min(Math.max(width, 0.75f), 2.0f);
            }
            if (o.this.listContent.i()) {
                return 1.0f;
            }
            if (((o) viewItem).e0()) {
                return Math.min(Math.max(width, 1.0f), 2.0f);
            }
            return thumbnail != null ? thumbnail.e() : false ? o.this.getContext().getResources().getDimensionPixelSize(2131165350) / ((int) (38 * Resources.getSystem().getDisplayMetrics().density)) : Math.min(Math.max(width, 0.75f), 2.0f);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(Context context, LeverageAttachment leverageAttachment) {
        super(context, leverageAttachment.getLeverageInfo());
        Intrinsics.j(context, "context");
        Intrinsics.j(leverageAttachment, "leverageAttachment");
        Content content = leverageAttachment.getContent();
        Intrinsics.h(content, "null cannot be cast to non-null type com.kakao.talk.bubble.leverage.model.content.ListContent");
        ListContent listContent = (ListContent) content;
        this.listContent = listContent;
        this.thumbnailListLayout = new Xm.a(listContent.getThumbnailCnt(), listContent.r());
    }

    private final void g1(ViewGroup layout) {
        if (this.listContent.v()) {
            this.thumbnailListLayout.a(getInflater(), layout);
        }
    }

    private final void m1(TextView textView, CharSequence text) {
        if (text != null) {
            com.kakao.talk.util.h.g(com.kakao.talk.util.h.a, textView, text, false, 0.8f, C(), getChatLog(), (TextAttribute) null, L0() && O3.q(C()), 64, (Object) null);
        }
    }

    private final void t1(ViewGroup layout) {
        if (this.listContent.v()) {
            this.thumbnailListLayout.k(new b());
            this.thumbnailListLayout.e(layout, this);
            this.thumbnailListLayout.f(layout, false, this, getLeverageInfo(), j1() == 2);
        }
    }

    @Override // com.kakao.talk.bubble.leverage.view.content.n
    public void V0(ViewGroup layout) {
        Intrinsics.j(layout, "layout");
        s1(layout);
        t1(layout);
        v1(layout);
        r1(layout);
        u1(layout);
    }

    public final void e1(int resouceId, ViewGroup layout) {
        getInflater().inflate(resouceId, layout, true);
        View viewFindViewById = layout.findViewById(2131362533);
        Intrinsics.h(viewFindViewById, "null cannot be cast to non-null type android.view.ViewGroup");
        p((ViewGroup) viewFindViewById, this.listContent.n(), this.listContent.o());
    }

    public final void f1(ViewGroup layout) {
        if (this.listContent.u()) {
            getInflater().inflate(2131558885, layout, true);
        }
    }

    public final void h1(int resouceId, ViewGroup layout) {
        List<ArticleListItem> listM = this.listContent.m();
        if (listM == null || listM.isEmpty()) {
            return;
        }
        int size = listM.size() <= 5 ? listM.size() : 5;
        for (int i = 0; i < size; i++) {
            if (i == 0 && W()) {
                layout.addView(getInflater().inflate(2131558870, (ViewGroup) null));
            } else {
                layout.addView(getInflater().inflate(resouceId, (ViewGroup) null));
            }
        }
    }

    public final void i1(int index, int length, View parent) {
        if (W() || k1(index, length)) {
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

    public final int j1() {
        return (this.listContent.u() ? 1 : 0) + (this.listContent.v() ? 1 : 0);
    }

    public final boolean k1(int index, int length) {
        return index == length - 1;
    }

    public final void l1(TextView title, TextView description) {
        if (description == null || description.getVisibility() != 0) {
            title.setContentDescription(title.getText());
            P40.a.p(P40.a.a, title, (String) null, 2, (Object) null);
        } else {
            description.setContentDescription(description.getText());
            P40.a.p(P40.a.a, description, (String) null, 2, (Object) null);
        }
    }

    public final boolean n1(FrameLayout imageFrame, FrameLayout layout, ArticleListItem articleListItem) {
        View viewFindViewById = imageFrame.findViewById(2131367139);
        Intrinsics.g(viewFindViewById);
        E0(viewFindViewById, C1580b.a.ListItem.value(1));
        q1(viewFindViewById, articleListItem);
        View viewFindViewById2 = layout.findViewById(2131367703);
        Intrinsics.h(viewFindViewById2, "null cannot be cast to non-null type android.widget.LinearLayout");
        LinearLayout linearLayout = (LinearLayout) viewFindViewById2;
        Thumbnail thumbnail = articleListItem.getThumbnail();
        if (thumbnail != null) {
            View viewFindViewById3 = imageFrame.findViewById(2131365005);
            if (thumbnail.f()) {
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

    public final boolean o1(FrameLayout imageFrame, ArticleListItem item, int index) {
        View viewFindViewById = imageFrame.findViewById(2131367139);
        Intrinsics.g(viewFindViewById);
        E0(viewFindViewById, C1580b.a.ListItem.value(index + 1));
        q1(viewFindViewById, item);
        LinearLayout linearLayout = (LinearLayout) viewFindViewById.findViewById(2131367704);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.setMargins(0, 0, 0, 0);
        layoutParams.gravity = 8388693;
        linearLayout.setLayoutParams(layoutParams);
        Thumbnail thumbnail = item.getThumbnail();
        if (thumbnail != null) {
            View viewFindViewById2 = imageFrame.findViewById(2131365005);
            if (thumbnail.f()) {
                View viewFindViewById3 = linearLayout.findViewById(2131364364);
                Intrinsics.g(viewFindViewById3);
                s50.h.o(viewFindViewById3);
                P40.a.p(P40.a.a, viewFindViewById3, (String) null, 2, (Object) null);
                if (viewFindViewById2 != null) {
                    s50.h.o(viewFindViewById2);
                }
                return true;
            }
            if (thumbnail.b() > 0) {
                ImageView imageView = (ImageView) linearLayout.findViewById(2131365822);
                Intrinsics.g(imageView);
                s50.h.o(imageView);
                imageView.setContentDescription(imageView.getContext().getString(2132026370));
                P40.a.p(P40.a.a, imageView, (String) null, 2, (Object) null);
                if (viewFindViewById2 != null) {
                    s50.h.o(viewFindViewById2);
                }
                return true;
            }
        }
        return false;
    }

    public final void p1(View parent) {
        if (this.listContent.s()) {
            parent.setPadding(parent.getPaddingLeft(), parent.getPaddingTop(), parent.getPaddingRight(), (int) (5 * Resources.getSystem().getDisplayMetrics().density));
        } else {
            if (W()) {
                return;
            }
            parent.setPadding(parent.getPaddingLeft(), parent.getPaddingTop(), parent.getPaddingRight(), (int) (7 * Resources.getSystem().getDisplayMetrics().density));
        }
    }

    public final void q1(View layout, ArticleListItem articleListItem) {
        n.A0(this, layout, articleListItem.getLink(), false, 4, null);
        layout.setImportantForAccessibility(2);
        Thumbnail thumbnail = articleListItem.getThumbnail();
        if (thumbnail != null) {
            RoundedImageView roundedImageViewFindViewById = layout.findViewById(2131367124);
            roundedImageViewFindViewById.updateRadius((int) (Resources.getSystem().getDisplayMetrics().density * 1.5f));
            roundedImageViewFindViewById.setRound(RoundedImageView.Companion.getROUND_ALL());
            roundedImageViewFindViewById.setBorderStrokeWidth(0.0f);
            if (thumbnail.g()) {
                Intrinsics.g(roundedImageViewFindViewById);
                i0(roundedImageViewFindViewById, thumbnail, ImageView.ScaleType.FIT_CENTER);
            } else {
                Intrinsics.g(roundedImageViewFindViewById);
                i0(roundedImageViewFindViewById, thumbnail, ImageView.ScaleType.CENTER_CROP);
            }
            roundedImageViewFindViewById.setImportantForAccessibility(2);
        }
    }

    @Override // com.kakao.talk.bubble.leverage.view.content.n
    public void r(ViewGroup layout) {
        Intrinsics.j(layout, "layout");
        super.r(layout);
        layout.removeAllViews();
        f1(layout);
        g1(layout);
        if (d0()) {
            h1(2131558886, layout);
            e1(2131558868, layout);
        } else if (e0()) {
            h1(2131558871, layout);
            e1(2131558869, layout);
        } else if (this.listContent.s()) {
            h1(2131558883, layout);
            e1(2131558884, layout);
        } else {
            h1(2131558886, layout);
            e1(2131558884, layout);
        }
        if (e0()) {
            ((LinearLayout) layout.findViewById(2131362947)).getLayoutParams().width = getContext().getResources().getConfiguration().orientation == 1 ? -1 : r50.i.a.i(getContext()) - ((int) (53 * Resources.getSystem().getDisplayMetrics().density));
        }
    }

    public final void r1(ViewGroup layout) {
        View viewFindViewById = layout.findViewById(2131362533);
        Intrinsics.h(viewFindViewById, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewFindViewById;
        List<ButtonListItem> listN = this.listContent.n();
        if (listN == null || listN.isEmpty()) {
            viewGroup.setVisibility(e0() ? 8 : 0);
            return;
        }
        s50.h.o(viewGroup);
        if (e0() || getFooterType() == 2) {
            float f = Resources.getSystem().getDisplayMetrics().density;
            i = (int) (f * 11.0f);
        }
        ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
        Intrinsics.h(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = i;
        S0(viewGroup, this.listContent.n(), this.listContent.o());
    }

    public final void s1(ViewGroup layout) {
        Header header;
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
                yK.e.u(G(), header.getIcon(), imageView, (yK.d) null, 4, (Object) null);
            }
            if (header.c() != null) {
                Wm.b.a(textView, true);
                textView.setText(header.c());
                P40.a.p(P40.a.a, textView, (String) null, 2, (Object) null);
                x(textView);
                TitleDesc titleDesc = header.getTitleDesc();
                Wm.b.d(textView, titleDesc != null ? titleDesc.getTitleAttr() : null);
            }
            View viewFindViewById4 = layout.findViewById(2131365002);
            Intrinsics.g(viewFindViewById4);
            E0(viewFindViewById4, C1580b.a.Header.getValue());
            n.A0(this, viewFindViewById4, header.getLink(), false, 4, null);
            if (W()) {
                linearLayout.setGravity(17);
                linearLayout.setBackground(null);
            } else {
                linearLayout.setGravity(8388627);
                linearLayout.setBackgroundResource(2131235695);
            }
        }
    }

    public void u1(ViewGroup layout) {
        Intrinsics.j(layout, "layout");
        if (d0()) {
            layout.setPadding(layout.getPaddingLeft(), layout.getPaddingTop(), layout.getPaddingRight(), 0);
            return;
        }
        if (e0()) {
            List<ButtonListItem> listN = this.listContent.n();
            if (listN == null || listN.isEmpty()) {
                layout.setPadding(layout.getPaddingLeft(), layout.getPaddingTop(), layout.getPaddingRight(), (int) (5 * Resources.getSystem().getDisplayMetrics().density));
                return;
            } else {
                layout.setPadding(layout.getPaddingLeft(), layout.getPaddingTop(), layout.getPaddingRight(), 0);
                return;
            }
        }
        List<ButtonListItem> listN2 = this.listContent.n();
        if (listN2 == null || listN2.isEmpty()) {
            layout.setPadding(layout.getPaddingLeft(), layout.getPaddingTop(), layout.getPaddingRight(), getFooterType() == 2 ? (int) (11 * Resources.getSystem().getDisplayMetrics().density) : 0);
        } else {
            layout.setPadding(layout.getPaddingLeft(), layout.getPaddingTop(), layout.getPaddingRight(), (int) (11 * Resources.getSystem().getDisplayMetrics().density));
        }
    }

    public final void v1(ViewGroup layout) {
        View viewFindViewById;
        TextView textView;
        List<ArticleListItem> listM = this.listContent.m();
        if (listM != null) {
            int size = listM.size() <= 5 ? listM.size() : 5;
            int i = 0;
            while (i < size) {
                View childAt = layout.getChildAt(this.j1() + i);
                Intrinsics.g(childAt);
                this.i1(i, size, childAt);
                if (this.k1(i, size)) {
                    this.p1(childAt);
                }
                ArticleListItem articleListItem = listM.get(i);
                int i2 = i + 1;
                this.E0(childAt, C1580b.a.ListItem.value(i2));
                o oVar = this;
                n.A0(oVar, childAt, articleListItem.getLink(), false, 4, null);
                TextView textView2 = (TextView) childAt.findViewById(2131364977);
                TextView textView3 = (TextView) childAt.findViewById(2131364976);
                TitleDesc titleDesc = articleListItem.getTitleDesc();
                oVar.x(textView2);
                oVar.x(textView3);
                if (titleDesc != null) {
                    String strD = titleDesc.d();
                    if (strD != null) {
                        String strC = titleDesc.c();
                        if (strC == null || StringsKt__StringsKt.z0(strC)) {
                            textView2.setMaxLines(2);
                            Intrinsics.g(textView2);
                            oVar.m1(textView2, strD);
                            if (textView3 != null) {
                                s50.h.e(textView3);
                            }
                        } else {
                            textView2.setMaxLines(2);
                            Intrinsics.g(textView2);
                            oVar.m1(textView2, strD);
                            if (textView3 != null) {
                                textView3.setMaxLines(1);
                                oVar.m1(textView3, titleDesc.c());
                                Wm.b.d(textView3, titleDesc.getDescAttr());
                            }
                        }
                        Wm.b.d(textView2, titleDesc.getTitleAttr());
                    } else {
                        String strC2 = titleDesc.c();
                        if (strC2 != null) {
                            textView2.setMaxLines(2);
                            Intrinsics.g(textView2);
                            oVar.m1(textView2, strC2);
                            Wm.b.d(textView2, titleDesc.getDescAttr());
                            if (textView3 != null) {
                                s50.h.e(textView3);
                            }
                        }
                    }
                }
                if (oVar.listContent.t() && !oVar.W() && (textView = (TextView) childAt.findViewById(2131365003)) != null) {
                    textView.setText(String.valueOf(i2));
                    s50.h.o(textView);
                }
                FrameLayout frameLayout = (FrameLayout) childAt.findViewById(2131365004);
                Thumbnail thumbnail = articleListItem.getThumbnail();
                if ((thumbnail != null ? thumbnail.getThumbnailUrl() : null) == null) {
                    if (frameLayout != null) {
                        s50.h.e(frameLayout);
                    }
                    Intrinsics.g(textView2);
                    oVar.l1(textView2, textView3);
                } else if (i == 0 && oVar.W()) {
                    Intrinsics.g(frameLayout);
                    FrameLayout frameLayout2 = (FrameLayout) childAt;
                    if (!oVar.n1(frameLayout, frameLayout2, articleListItem)) {
                        Intrinsics.g(textView2);
                        oVar.l1(textView2, textView3);
                    }
                    if (((textView2 != null && textView2.getVisibility() == 0) || (textView3 != null && textView3.getVisibility() == 0)) && (viewFindViewById = frameLayout2.findViewById(2131364273)) != null) {
                        s50.h.o(viewFindViewById);
                    }
                } else {
                    Intrinsics.g(frameLayout);
                    if (!oVar.o1(frameLayout, articleListItem, i)) {
                        Intrinsics.g(textView2);
                        oVar.l1(textView2, textView3);
                    }
                }
                this = oVar;
                i = i2;
            }
        }
    }
}
