package com.kakao.talk.bubble.leverage.view.content;

import Xm.a;
import an.C1580b;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TableLayout;
import android.widget.TextView;
import com.kakao.talk.bubble.leverage.model.Content;
import com.kakao.talk.bubble.leverage.model.LeverageAttachment;
import com.kakao.talk.bubble.leverage.model.component.Header;
import com.kakao.talk.bubble.leverage.model.component.ItemList;
import com.kakao.talk.bubble.leverage.model.component.Link;
import com.kakao.talk.bubble.leverage.model.component.TextAttribute;
import com.kakao.talk.bubble.leverage.model.component.TextItem;
import com.kakao.talk.bubble.leverage.model.component.Thumbnail;
import com.kakao.talk.bubble.leverage.model.component.ThumbnailListItem;
import com.kakao.talk.bubble.leverage.model.component.ThumbnailTitle;
import com.kakao.talk.bubble.leverage.model.component.TitleDesc;
import com.kakao.talk.bubble.leverage.model.content.NotiContent;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: NotiViewItem.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 :2\u00020\u0001:\u0001;B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u0010\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0012\u0010\fJ\u0017\u0010\u0013\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0003¢\u0006\u0004\b\u0013\u0010\fJ\u0017\u0010\u0014\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0014\u0010\fJ\u0017\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u001dH\u0002¢\u0006\u0004\b \u0010\u001fJ\u0017\u0010!\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b!\u0010\fJ\u0017\u0010\"\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\"\u0010\fJ\u0017\u0010#\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b#\u0010\fJ\u0017\u0010$\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b$\u0010\fJ\u0017\u0010%\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b%\u0010\fJ\u0017\u0010&\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b&\u0010\fJ\u000f\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u001dH\u0002¢\u0006\u0004\b*\u0010\u001fJ\u000f\u0010+\u001a\u00020\u001dH\u0002¢\u0006\u0004\b+\u0010\u001fJ\u000f\u0010,\u001a\u00020\u001dH\u0002¢\u0006\u0004\b,\u0010\u001fJ\u000f\u0010-\u001a\u00020\u001dH\u0002¢\u0006\u0004\b-\u0010\u001fR\"\u00105\u001a\u00020.8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\u0016\u00109\u001a\u0002068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108¨\u0006<"}, d2 = {"Lcom/kakao/talk/bubble/leverage/view/content/t;", "Lcom/kakao/talk/bubble/leverage/view/content/e;", "Landroid/content/Context;", "context", "Lcom/kakao/talk/bubble/leverage/model/LeverageAttachment;", "leverageAttachment", "<init>", "(Landroid/content/Context;Lcom/kakao/talk/bubble/leverage/model/LeverageAttachment;)V", "Landroid/view/ViewGroup;", "layout", "", "d1", "(Landroid/view/ViewGroup;)V", "root", "Lcom/kakao/talk/bubble/leverage/model/component/Header;", "header", "u1", "(Landroid/view/ViewGroup;Lcom/kakao/talk/bubble/leverage/model/component/Header;)V", "t1", "s1", "v1", "Landroid/widget/TableLayout;", "tableLayout", "q1", "(Landroid/widget/TableLayout;)V", "", "title", "f1", "(Ljava/lang/String;)Ljava/lang/String;", "", "l1", "()Z", "h1", "r", "V0", "r1", "o1", "p1", "n1", "", "g1", "()I", "m1", "k1", "j1", "i1", "Lcom/kakao/talk/bubble/leverage/model/content/NotiContent;", "x", "Lcom/kakao/talk/bubble/leverage/model/content/NotiContent;", "e1", "()Lcom/kakao/talk/bubble/leverage/model/content/NotiContent;", "setContent", "(Lcom/kakao/talk/bubble/leverage/model/content/NotiContent;)V", "content", "LXm/a;", "y", "LXm/a;", "thumbnailListLayout", "z", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class t extends e {

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public NotiContent content;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    public Xm.a thumbnailListLayout;
    public static final int A = 8;

    /* JADX INFO: compiled from: NotiViewItem.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J!\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/kakao/talk/bubble/leverage/view/content/t$b", "LXm/a$b;", "Lcom/kakao/talk/bubble/leverage/model/component/Thumbnail;", "thumbnail", "", "viewItem", "", "a", "(Lcom/kakao/talk/bubble/leverage/model/component/Thumbnail;Ljava/lang/Object;)F", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class b implements a.b {
        public b() {
        }

        @Override // Xm.a.b
        public float a(Thumbnail thumbnail, Object viewItem) {
            Intrinsics.j(viewItem, "viewItem");
            float width = (thumbnail == null || thumbnail.getWidth() == 0) ? 1.0f : thumbnail.getWidth() / thumbnail.getHeight();
            if (t.this.S()) {
                if (t.this.getContent().i()) {
                    return 1.0f;
                }
                return Math.min(Math.max(width, 0.75f), 2.0f);
            }
            if (t.this.getContent().i()) {
                return 1.0f;
            }
            if (((t) viewItem).e0()) {
                return Math.min(Math.max(width, 1.0f), 2.0f);
            }
            return thumbnail != null ? thumbnail.e() : false ? t.this.getContext().getResources().getDimensionPixelSize(2131165350) / ((int) (38 * Resources.getSystem().getDisplayMetrics().density)) : Math.min(Math.max(width, 0.75f), 2.0f);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(Context context, LeverageAttachment leverageAttachment) {
        super(context, leverageAttachment.getLeverageInfo());
        Intrinsics.j(context, "context");
        Intrinsics.j(leverageAttachment, "leverageAttachment");
        Content content = leverageAttachment.getContent();
        Intrinsics.h(content, "null cannot be cast to non-null type com.kakao.talk.bubble.leverage.model.content.NotiContent");
        this.content = (NotiContent) content;
        this.thumbnailListLayout = new Xm.a(this.content.getThumbnailCnt(), this.content.s());
    }

    private final void d1(ViewGroup layout) {
        if (h1()) {
            View viewInflate = getInflater().inflate(2131559960, layout, false);
            ViewGroup.LayoutParams layoutParams = viewInflate.getLayoutParams();
            Intrinsics.h(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
            int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(2131165317);
            layoutParams2.setMarginStart(dimensionPixelSize);
            layoutParams2.setMarginEnd(dimensionPixelSize);
            viewInflate.setLayoutParams(layoutParams2);
            layout.addView(viewInflate);
        }
    }

    private final String f1(String title) {
        if (!r50.h.a.c() || StringsKt__StringsKt.z0(title) || title.length() <= 6) {
            return title;
        }
        return ((Object) title.subSequence(0, 6)) + "…";
    }

    private final boolean h1() {
        Header header = this.content.getHeader();
        if (header == null || !header.e()) {
            Header header2 = this.content.getHeader();
            if (header2 == null || !header2.f()) {
                return false;
            }
            List<ThumbnailListItem> listS = this.content.s();
            if (listS != null && !listS.isEmpty()) {
                return false;
            }
        }
        return true;
    }

    private final boolean l1() {
        if (this.content.p() != null) {
            return !r0.isEmpty();
        }
        return false;
    }

    private final void q1(TableLayout tableLayout) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        if (r50.h.a.c()) {
            gradientDrawable.setSize((int) (5 * Resources.getSystem().getDisplayMetrics().density), (int) (2 * Resources.getSystem().getDisplayMetrics().density));
        } else {
            float f = 5;
            gradientDrawable.setSize((int) (Resources.getSystem().getDisplayMetrics().density * f), (int) (f * Resources.getSystem().getDisplayMetrics().density));
        }
        tableLayout.setDividerDrawable(gradientDrawable);
    }

    @SuppressLint({"CheckResult"})
    private final void s1(ViewGroup layout) {
        List listTake;
        String strD;
        CharSequence charSequenceC;
        if (l1()) {
            TableLayout tableLayout = (TableLayout) layout.findViewById(2131364975);
            tableLayout.removeAllViews();
            Intrinsics.g(tableLayout);
            E0(tableLayout, C1580b.a.ListItem.getValue());
            n.A0(this, tableLayout, null, false, 4, null);
            List<ItemList> listP = this.content.p();
            if (listP == null || (listTake = CollectionsKt.take(listP, 10)) == null) {
                return;
            }
            List<ItemList> list = listTake;
            ArrayList<View> arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (ItemList itemList : list) {
                TextAttribute descAttr = null;
                View viewInflate = LayoutInflater.from(getContext()).inflate(g1(), (ViewGroup) null, false);
                TextView textView = (TextView) viewInflate.findViewById(2131364977);
                TitleDesc titleDesc = itemList.getTitleDesc();
                CharSequence charSequence = "";
                if (titleDesc == null || (strD = titleDesc.d()) == null) {
                    strD = "";
                }
                textView.setText(f1(strD));
                Intrinsics.g(textView);
                TitleDesc titleDesc2 = itemList.getTitleDesc();
                Wm.b.d(textView, titleDesc2 != null ? titleDesc2.getTitleAttr() : null);
                x(textView);
                TextView textView2 = (TextView) viewInflate.findViewById(2131364976);
                TitleDesc titleDesc3 = itemList.getTitleDesc();
                if (titleDesc3 != null && (charSequenceC = titleDesc3.c()) != null) {
                    charSequence = charSequenceC;
                }
                textView2.setText(charSequence);
                Intrinsics.g(textView2);
                TitleDesc titleDesc4 = itemList.getTitleDesc();
                if (titleDesc4 != null) {
                    descAttr = titleDesc4.getDescAttr();
                }
                Wm.b.d(textView2, descAttr);
                x(textView2);
                arrayList.add(viewInflate);
            }
            for (View view : arrayList) {
                if (tableLayout != null) {
                    tableLayout.addView(view);
                    if (m1()) {
                        tableLayout.setPadding(tableLayout.getPaddingLeft(), (int) (11 * Resources.getSystem().getDisplayMetrics().density), tableLayout.getPaddingRight(), tableLayout.getPaddingBottom());
                    } else {
                        tableLayout.setPadding(tableLayout.getPaddingLeft(), (int) (6 * Resources.getSystem().getDisplayMetrics().density), tableLayout.getPaddingRight(), tableLayout.getPaddingBottom());
                    }
                    if (j1() || i1()) {
                        tableLayout.setPadding(tableLayout.getPaddingLeft(), tableLayout.getPaddingTop(), tableLayout.getPaddingRight(), (int) (14 * Resources.getSystem().getDisplayMetrics().density));
                    } else {
                        tableLayout.setPadding(tableLayout.getPaddingLeft(), tableLayout.getPaddingTop(), tableLayout.getPaddingRight(), 0);
                    }
                }
            }
            Intrinsics.g(tableLayout);
            q1(tableLayout);
        }
    }

    private final void t1(ViewGroup layout) {
        t tVar;
        if (!m1()) {
            LinearLayout linearLayout = (LinearLayout) layout.findViewById(2131364986);
            if (linearLayout != null) {
                s50.h.e(linearLayout);
                return;
            }
            return;
        }
        ThumbnailTitle thumbnailTitle = this.content.getThumbnailTitle();
        if (thumbnailTitle != null) {
            LinearLayout linearLayout2 = (LinearLayout) layout.findViewById(2131364986);
            if (linearLayout2 != null) {
                s50.h.o(linearLayout2);
                E0(linearLayout2, C1580b.a.ThumbnailTitle.getValue());
                tVar = this;
                n.A0(tVar, linearLayout2, null, false, 4, null);
            } else {
                tVar = this;
            }
            yK.e.u(yK.e.e(yK.c.a.f().y(2131231711).o(), 0, 1, (Object) null), thumbnailTitle.a(), (ImageView) layout.findViewById(2131364360), (yK.d) null, 4, (Object) null);
            TextView textView = (TextView) layout.findViewById(2131364987);
            if (textView != null) {
                textView.setText(thumbnailTitle.b());
                tVar.x(textView);
            }
        }
    }

    private final void u1(ViewGroup root, Header header) {
        ViewGroup viewGroup = (ViewGroup) root.findViewById(2131364995);
        TextView textView = (TextView) root.findViewById(2131365001);
        ImageView imageView = (ImageView) root.findViewById(2131364996);
        if (header != null) {
            String icon = header.getIcon();
            if (icon != null && !StringsKt__StringsKt.z0(icon)) {
                yK.e.u(G(), header.getIcon(), imageView, (yK.d) null, 4, (Object) null);
            } else if (imageView != null) {
                s50.h.e(imageView);
            }
            if (textView != null) {
                Wm.b.a(textView, true);
                textView.setText(header.c());
                Link link = header.getLink();
                if (link != null && link.i()) {
                    textView.setContentDescription(textView.getText());
                    P40.a.p(P40.a.a, textView, (String) null, 2, (Object) null);
                }
                x(textView);
                TitleDesc titleDesc = header.getTitleDesc();
                Wm.b.d(textView, titleDesc != null ? titleDesc.getTitleAttr() : null);
            }
            if (viewGroup != null) {
                viewGroup.setVisibility(header.f() ? 0 : 8);
                E0(viewGroup, C1580b.a.Header.getValue());
                n.A0(this, viewGroup, header.getLink(), false, 4, null);
            }
        }
    }

    private final void v1(ViewGroup layout) {
        this.thumbnailListLayout.k(new b());
        this.thumbnailListLayout.e(layout, this);
        this.thumbnailListLayout.f(layout, false, this, getLeverageInfo(), h1());
    }

    @Override // com.kakao.talk.bubble.leverage.view.content.n
    public void V0(ViewGroup layout) {
        Intrinsics.j(layout, "layout");
        v1(layout);
        if (h1()) {
            u1(layout, this.content.getHeader());
            ViewGroup viewGroup = (ViewGroup) layout.findViewById(2131364967);
            if (viewGroup != null) {
                s50.h.e(viewGroup);
            }
        } else {
            r1(layout);
        }
        t1(layout);
        o1(layout);
        s1(layout);
        p1(layout);
        n1(layout);
        View viewFindViewById = layout.findViewById(2131362533);
        Intrinsics.h(viewFindViewById, "null cannot be cast to non-null type android.view.ViewGroup");
        S0((ViewGroup) viewFindViewById, this.content.m(), this.content.n());
    }

    /* JADX INFO: renamed from: e1, reason: from getter */
    public final NotiContent getContent() {
        return this.content;
    }

    public final int g1() {
        return r50.h.a.c() ? 2131559957 : 2131559956;
    }

    public final boolean i1() {
        if (this.content.m() != null) {
            return !r0.isEmpty();
        }
        return false;
    }

    public final boolean j1() {
        String strD;
        TextItem textItem = this.content.getTextItem();
        if (textItem == null || (strD = textItem.d()) == null) {
            return false;
        }
        return !StringsKt__StringsKt.z0(strD);
    }

    public final boolean k1() {
        Header header = this.content.getHeader();
        if (header != null) {
            return header.f();
        }
        return false;
    }

    public final boolean m1() {
        String strB;
        ThumbnailTitle thumbnailTitle = this.content.getThumbnailTitle();
        if (thumbnailTitle == null || (strB = thumbnailTitle.b()) == null) {
            return false;
        }
        return !StringsKt__StringsKt.z0(strB);
    }

    public final void n1(ViewGroup layout) {
        if (i1()) {
            View viewFindViewById = layout.findViewById(2131362533);
            ViewGroup viewGroup = viewFindViewById instanceof ViewGroup ? (ViewGroup) viewFindViewById : null;
            if (viewGroup != null) {
                p(viewGroup, this.content.m(), this.content.n());
            }
            if (getFooterType() == 2) {
                View viewFindViewById2 = layout.findViewById(2131362321);
                Intrinsics.i(viewFindViewById2, "findViewById(...)");
                viewFindViewById2.setPadding(viewFindViewById2.getPaddingLeft(), viewFindViewById2.getPaddingTop(), viewFindViewById2.getPaddingRight(), (int) (11 * Resources.getSystem().getDisplayMetrics().density));
            } else {
                View viewFindViewById3 = layout.findViewById(2131362321);
                Intrinsics.i(viewFindViewById3, "findViewById(...)");
                viewFindViewById3.setPadding(viewFindViewById3.getPaddingLeft(), viewFindViewById3.getPaddingTop(), viewFindViewById3.getPaddingRight(), 0);
            }
        }
    }

    public final void o1(ViewGroup layout) {
        if (!m1()) {
            View viewFindViewById = layout.findViewById(2131364986);
            if (viewFindViewById != null) {
                viewFindViewById.setBackgroundResource(0);
                return;
            }
            return;
        }
        if (l1() || j1()) {
            View viewFindViewById2 = layout.findViewById(2131364986);
            if (viewFindViewById2 != null) {
                viewFindViewById2.setBackgroundResource(2131235695);
                return;
            }
            return;
        }
        View viewFindViewById3 = layout.findViewById(2131364986);
        if (viewFindViewById3 != null) {
            viewFindViewById3.setBackgroundResource(0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0118  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void p1(android.view.ViewGroup r11) {
        /*
            Method dump skipped, instruction units count: 366
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.bubble.leverage.view.content.t.p1(android.view.ViewGroup):void");
    }

    @Override // com.kakao.talk.bubble.leverage.view.content.n
    public void r(ViewGroup layout) {
        Intrinsics.j(layout, "layout");
        super.r(layout);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        d1(layout);
        Xm.a aVar = this.thumbnailListLayout;
        Intrinsics.g(layoutInflaterFrom);
        aVar.a(layoutInflaterFrom, layout);
        int i = 0;
        View viewInflate = layoutInflaterFrom.inflate(2131558893, (ViewGroup) null, false);
        layout.addView(viewInflate);
        Intrinsics.h(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        String serviceName = getLeverageInfo().getServiceName();
        if (serviceName != null && !StringsKt__StringsKt.z0(serviceName)) {
            i = 2;
        }
        G0(i);
    }

    public final void r1(ViewGroup layout) {
        TextView textView;
        if (!k1()) {
            TextView textView2 = (TextView) layout.findViewById(2131364971);
            if (textView2 != null) {
                s50.h.e(textView2);
                return;
            }
            return;
        }
        Header header = this.content.getHeader();
        if (header == null || (textView = (TextView) layout.findViewById(2131364971)) == null) {
            return;
        }
        textView.setText(header.c());
        s50.h.o(textView);
        TitleDesc titleDesc = header.getTitleDesc();
        Wm.b.d(textView, titleDesc != null ? titleDesc.getTitleAttr() : null);
        x(textView);
        E0(textView, C1580b.a.Header.getValue());
        n.A0(this, textView, null, false, 4, null);
    }
}
