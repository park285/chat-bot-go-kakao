package com.kakao.talk.bubble.plusleverage.view.content;

import an.C1582d;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.kakao.talk.bubble.leverage.model.component.TextAttribute;
import com.kakao.talk.bubble.plusleverage.model.PlusContent;
import com.kakao.talk.bubble.plusleverage.model.PlusLeverageAttachment;
import com.kakao.talk.bubble.plusleverage.model.component.PlusButtonListItem;
import com.kakao.talk.bubble.plusleverage.model.component.PlusCommerce;
import com.kakao.talk.bubble.plusleverage.model.component.PlusLink;
import com.kakao.talk.bubble.plusleverage.model.component.PlusProfile;
import com.kakao.talk.bubble.plusleverage.model.component.PlusStyle;
import com.kakao.talk.bubble.plusleverage.model.component.PlusTextItem;
import com.kakao.talk.bubble.plusleverage.model.component.PlusThumbnail;
import com.kakao.talk.bubble.plusleverage.model.content.PlusCommerceContent;
import com.kakao.talk.widget.ProfileView;
import in.y;
import iy0.s;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: PlusCommerceViewItem.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 O2\u00020\u0001:\u0002PQB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\fJ\u0017\u0010\u000e\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000e\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\fJ\u0017\u0010\u0010\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0010\u0010\fJ!\u0010\u0013\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0017\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J'\u0010\u001c\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0019H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ!\u0010\"\u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\u001e2\b\u0010!\u001a\u0004\u0018\u00010 H\u0002¢\u0006\u0004\b\"\u0010#J\u0011\u0010%\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\b%\u0010&J\u0017\u0010'\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b'\u0010\fJ\u0017\u0010(\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b(\u0010\fJ\u0017\u0010)\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b)\u0010\fJ'\u00100\u001a\u00020*2\u0006\u0010+\u001a\u00020*2\u0006\u0010-\u001a\u00020,2\u0006\u0010/\u001a\u00020.H\u0002¢\u0006\u0004\b0\u00101J'\u00102\u001a\u00020*2\u0006\u0010+\u001a\u00020*2\u0006\u0010-\u001a\u00020,2\u0006\u0010/\u001a\u00020.H\u0002¢\u0006\u0004\b2\u00101J\u001b\u00105\u001a\u00020 2\n\u00104\u001a\u000603R\u00020\u0000H\u0002¢\u0006\u0004\b5\u00106J!\u00107\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\b\u0010/\u001a\u0004\u0018\u00010.H\u0002¢\u0006\u0004\b7\u00108J\u0017\u00109\u001a\u00020,2\u0006\u0010/\u001a\u00020.H\u0002¢\u0006\u0004\b9\u0010:J!\u0010>\u001a\u00020\n2\b\u0010<\u001a\u0004\u0018\u00010;2\u0006\u0010=\u001a\u00020 H\u0002¢\u0006\u0004\b>\u0010?R\"\u0010G\u001a\u00020@8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR\u0016\u0010K\u001a\u00020H8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0016\u0010N\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010M¨\u0006R"}, d2 = {"Lcom/kakao/talk/bubble/plusleverage/view/content/h;", "Lcom/kakao/talk/bubble/plusleverage/view/content/e;", "Landroid/content/Context;", "context", "Lcom/kakao/talk/bubble/plusleverage/model/PlusLeverageAttachment;", "leverageAttachment", "<init>", "(Landroid/content/Context;Lcom/kakao/talk/bubble/plusleverage/model/PlusLeverageAttachment;)V", "Landroid/view/ViewGroup;", "layout", "", "A1", "(Landroid/view/ViewGroup;)V", "L1", "B1", "z1", "M1", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusProfile;", "profile", "I1", "(Landroid/view/ViewGroup;Lcom/kakao/talk/bubble/plusleverage/model/component/PlusProfile;)V", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusTextItem;", "textItem", "J1", "(Landroid/view/ViewGroup;Lcom/kakao/talk/bubble/plusleverage/model/component/PlusTextItem;)V", "", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusButtonListItem;", "buttonListItems", "E1", "(Landroid/view/ViewGroup;Ljava/util/List;)V", "Landroid/widget/TextView;", "textView", "", "text", "F1", "(Landroid/widget/TextView;Ljava/lang/CharSequence;)V", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusLink;", "G", "()Lcom/kakao/talk/bubble/plusleverage/model/component/PlusLink;", "y", "p1", "N1", "", "priceValue", "", "showCurrencyUnit", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusCommerce;", "commerce", "H1", "(Ljava/lang/String;ZLcom/kakao/talk/bubble/plusleverage/model/component/PlusCommerce;)Ljava/lang/String;", "x1", "Lcom/kakao/talk/bubble/plusleverage/view/content/h$a;", "viewHolder", "D1", "(Lcom/kakao/talk/bubble/plusleverage/view/content/h$a;)Ljava/lang/CharSequence;", "G1", "(Landroid/view/ViewGroup;Lcom/kakao/talk/bubble/plusleverage/model/component/PlusCommerce;)V", "K1", "(Lcom/kakao/talk/bubble/plusleverage/model/component/PlusCommerce;)Z", "Landroid/view/View;", "view", "desc", "y1", "(Landroid/view/View;Ljava/lang/CharSequence;)V", "Lcom/kakao/talk/bubble/plusleverage/model/content/PlusCommerceContent;", "B", "Lcom/kakao/talk/bubble/plusleverage/model/content/PlusCommerceContent;", "C1", "()Lcom/kakao/talk/bubble/plusleverage/model/content/PlusCommerceContent;", "setCommerceContent", "(Lcom/kakao/talk/bubble/plusleverage/model/content/PlusCommerceContent;)V", "commerceContent", "Lin/y;", "C", "Lin/y;", "thumbnailListLayout", "D", "Z", "commerceInfoVisible", "E", "a", "b", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class h extends e {

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int F = 8;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    public PlusCommerceContent commerceContent;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public y thumbnailListLayout;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public boolean commerceInfoVisible;

    /* JADX INFO: compiled from: PlusCommerceViewItem.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0011\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0013\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0012\u0010\b\u001a\u0004\b\u0012\u0010\nR\u0017\u0010\u0015\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u000f\u0010\b\u001a\u0004\b\u0014\u0010\nR\u0017\u0010\u0016\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0014\u0010\b\u001a\u0004\b\r\u0010\nR\u0017\u0010\u0017\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\t\u0010\b\u001a\u0004\b\u0007\u0010\n¨\u0006\u0018"}, d2 = {"Lcom/kakao/talk/bubble/plusleverage/view/content/h$a;", "", "Landroid/view/ViewGroup;", "layout", "<init>", "(Lcom/kakao/talk/bubble/plusleverage/view/content/h;Landroid/view/ViewGroup;)V", "Landroid/widget/TextView;", "a", "Landroid/widget/TextView;", "f", "()Landroid/widget/TextView;", "title", "Landroid/widget/LinearLayout;", "b", "Landroid/widget/LinearLayout;", "d", "()Landroid/widget/LinearLayout;", "priceInfo", "c", "price", "e", "regularPrice", "discountRate", "discountAmount", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final TextView title;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final LinearLayout priceInfo;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final TextView price;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public final TextView regularPrice;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public final TextView discountRate;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        public final TextView discountAmount;
        public final /* synthetic */ h g;

        public a(h hVar, ViewGroup viewGroup) {
            Intrinsics.j(viewGroup, "layout");
            this.g = hVar;
            View viewFindViewById = viewGroup.findViewById(2131367154);
            Intrinsics.i(viewFindViewById, "findViewById(...)");
            this.title = (TextView) viewFindViewById;
            View viewFindViewById2 = viewGroup.findViewById(2131365923);
            Intrinsics.i(viewFindViewById2, "findViewById(...)");
            this.priceInfo = (LinearLayout) viewFindViewById2;
            View viewFindViewById3 = viewGroup.findViewById(2131365920);
            Intrinsics.i(viewFindViewById3, "findViewById(...)");
            this.price = (TextView) viewFindViewById3;
            View viewFindViewById4 = viewGroup.findViewById(2131366173);
            Intrinsics.i(viewFindViewById4, "findViewById(...)");
            this.regularPrice = (TextView) viewFindViewById4;
            View viewFindViewById5 = viewGroup.findViewById(2131363258);
            Intrinsics.i(viewFindViewById5, "findViewById(...)");
            this.discountRate = (TextView) viewFindViewById5;
            View viewFindViewById6 = viewGroup.findViewById(2131363253);
            Intrinsics.i(viewFindViewById6, "findViewById(...)");
            this.discountAmount = (TextView) viewFindViewById6;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final TextView getDiscountAmount() {
            return this.discountAmount;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final TextView getDiscountRate() {
            return this.discountRate;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final TextView getPrice() {
            return this.price;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final LinearLayout getPriceInfo() {
            return this.priceInfo;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final TextView getRegularPrice() {
            return this.regularPrice;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final TextView getTitle() {
            return this.title;
        }
    }

    /* JADX INFO: renamed from: com.kakao.talk.bubble.plusleverage.view.content.h$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: PlusCommerceViewItem.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/kakao/talk/bubble/plusleverage/view/content/h$b;", "", "<init>", "()V", "Landroid/view/ViewGroup;", "viewGroup", "", "b", "(Landroid/view/ViewGroup;)V", "", "MIN_IMAGE_VIEW_RATIO", "F", "MAX_IMAGE_VIEW_RATIO", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void b(ViewGroup viewGroup) {
            if (viewGroup == null) {
                return;
            }
            IntRange intRangeE = kotlin.ranges.b.E(0, viewGroup.getChildCount());
            ArrayList<View> arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRangeE, 10));
            IntIterator it = intRangeE.iterator();
            while (it.hasNext()) {
                arrayList.add(viewGroup.getChildAt(it.a()));
            }
            for (View view : arrayList) {
                if (view instanceof ViewGroup) {
                    h.INSTANCE.b((ViewGroup) view);
                } else {
                    view.setImportantForAccessibility(2);
                    view.setFocusable(false);
                }
            }
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: PlusCommerceViewItem.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J!\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/kakao/talk/bubble/plusleverage/view/content/h$c", "Lin/y$b;", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusThumbnail;", "thumbnail", "", "viewItem", "", "a", "(Lcom/kakao/talk/bubble/plusleverage/model/component/PlusThumbnail;Ljava/lang/Object;)F", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c implements y.b {
        public c() {
        }

        @Override // in.y.b
        public float a(PlusThumbnail thumbnail, Object viewItem) {
            Intrinsics.j(viewItem, "viewItem");
            float width = (thumbnail == null || thumbnail.getWidth() == 0) ? 1.0f : thumbnail.getWidth() / thumbnail.getHeight();
            if (h.this.getCommerceContent().i()) {
                return 1.0f;
            }
            return Math.min(Math.max(width, 0.5f), 2.0f);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(Context context, PlusLeverageAttachment plusLeverageAttachment) {
        super(context, plusLeverageAttachment.getLeverageInfo());
        Intrinsics.j(context, "context");
        Intrinsics.j(plusLeverageAttachment, "leverageAttachment");
        PlusContent content = plusLeverageAttachment.getContent();
        Intrinsics.h(content, "null cannot be cast to non-null type com.kakao.talk.bubble.plusleverage.model.content.PlusCommerceContent");
        this.commerceContent = (PlusCommerceContent) content;
        this.thumbnailListLayout = new y(this.commerceContent.getThumbnailCnt(), this.commerceContent.t());
    }

    private final void A1(ViewGroup layout) {
        this.thumbnailListLayout.a(getInflater(), layout);
    }

    private final void B1(ViewGroup layout) {
        layout.addView(getInflater().inflate(2131558921, layout, false));
    }

    private final void E1(ViewGroup layout, List<PlusButtonListItem> buttonListItems) {
        View viewFindViewById = layout.findViewById(2131362533);
        Intrinsics.h(viewFindViewById, "null cannot be cast to non-null type android.view.ViewGroup");
        boolean zL1 = l1((ViewGroup) viewFindViewById, buttonListItems, this.commerceContent.n());
        if (this.commerceInfoVisible || !zL1) {
            return;
        }
        this.commerceInfoVisible = true;
    }

    private final void F1(TextView textView, CharSequence text) {
        com.kakao.talk.util.h.g(com.kakao.talk.util.h.a, textView, text, false, 1.0f, J(), getChatLog(), (TextAttribute) null, false, 192, (Object) null);
    }

    private final void I1(ViewGroup layout, PlusProfile profile) {
        View viewFindViewById = layout.findViewById(2131364978);
        if (profile == null || !profile.isValid()) {
            Intrinsics.g(viewFindViewById);
            s50.h.e(viewFindViewById);
            View viewFindViewById2 = layout.findViewById(2131366024);
            Intrinsics.i(viewFindViewById2, "findViewById(...)");
            s50.h.e(viewFindViewById2);
        } else {
            ProfileView profileViewFindViewById = layout.findViewById(2131365996);
            profileViewFindViewById.setDefaultProfileColor(2131101896);
            profileViewFindViewById.load(profile.b());
            TextView textView = (TextView) layout.findViewById(2131364979);
            String strC = profile.c();
            if (strC != null && !StringsKt__StringsKt.z0(strC)) {
                textView.setText(profile.c());
            }
            View viewFindViewById3 = layout.findViewById(2131366024);
            Intrinsics.i(viewFindViewById3, "findViewById(...)");
            s50.h.p(viewFindViewById3, this.commerceContent.getCommerce() != null);
            Y0(viewFindViewById, C1582d.a.Profile.getValue());
            n.W0(this, viewFindViewById, profile.getLink(), false, 4, null);
        }
        Intrinsics.g(viewFindViewById);
        if (viewFindViewById.getVisibility() != 0 || this.commerceInfoVisible) {
            return;
        }
        this.commerceInfoVisible = true;
    }

    private final void J1(ViewGroup layout, PlusTextItem textItem) {
        String strD;
        String strA;
        String strA2;
        View viewFindViewById = layout.findViewById(2131364988);
        if (textItem == null || (((strD = textItem.d()) == null || StringsKt__StringsKt.z0(strD)) && ((strA = textItem.a()) == null || StringsKt__StringsKt.z0(strA)))) {
            Intrinsics.g(viewFindViewById);
            s50.h.e(viewFindViewById);
            View viewFindViewById2 = layout.findViewById(2131362906);
            Intrinsics.i(viewFindViewById2, "findViewById(...)");
            s50.h.e(viewFindViewById2);
            return;
        }
        if (layout.findViewById(2131362905).getVisibility() == 0) {
            View viewFindViewById3 = layout.findViewById(2131362906);
            Intrinsics.i(viewFindViewById3, "findViewById(...)");
            s50.h.o(viewFindViewById3);
        }
        Y0(viewFindViewById, C1582d.a.TextItem.getValue());
        n.W0(this, viewFindViewById, textItem.getLink(), false, 4, null);
        TextView textView = (TextView) viewFindViewById.findViewById(2131364990);
        TextView textView2 = (TextView) viewFindViewById.findViewById(2131364989);
        String strD2 = textItem.d();
        if (strD2 == null || StringsKt__StringsKt.z0(strD2)) {
            Intrinsics.g(textView);
            F1(textView, textItem.a());
        } else {
            Intrinsics.g(textView);
            F1(textView, textItem.d());
        }
        String strD3 = textItem.d();
        if (strD3 == null || StringsKt__StringsKt.z0(strD3) || (strA2 = textItem.a()) == null || StringsKt__StringsKt.z0(strA2)) {
            Intrinsics.g(textView2);
            s50.h.e(textView2);
        } else {
            Intrinsics.g(textView2);
            F1(textView2, textItem.a());
        }
        PlusStyle style = textItem.getStyle();
        if (style != null) {
            textView.setGravity(PlusStyle.b(style, 0, 1, null));
            textView2.setGravity(PlusStyle.b(style, 0, 1, null));
            String titleColor = style.getTitleColor();
            if (titleColor != null) {
                if (s.J("Red", titleColor, true)) {
                    textView.setTextColor(D2.b.getColor(getContext(), 2131102282));
                } else if (s.J("Blue", titleColor, true)) {
                    textView.setTextColor(D2.b.getColor(getContext(), 2131099827));
                }
            }
        }
        n.W0(this, textView, textItem.getLink(), false, 4, null);
        n.W0(this, textView2, textItem.getLink(), false, 4, null);
        if (viewFindViewById.getVisibility() != 0 || this.commerceInfoVisible) {
            return;
        }
        this.commerceInfoVisible = true;
    }

    private final void L1(ViewGroup layout) {
        y yVar = this.thumbnailListLayout;
        yVar.k(new c());
        yVar.e(layout, this);
        y.g(yVar, layout, !this.commerceInfoVisible, this, null, false, 24, null);
    }

    private final void M1(ViewGroup layout) {
        I1(layout, this.commerceContent.getProfile());
        G1(layout, this.commerceContent.getCommerce());
        J1(layout, this.commerceContent.getTextItem());
        E1(layout, this.commerceContent.m());
    }

    private final void z1(ViewGroup layout) {
        View viewFindViewById = layout.findViewById(2131362533);
        Intrinsics.h(viewFindViewById, "null cannot be cast to non-null type android.view.ViewGroup");
        w((ViewGroup) viewFindViewById, this.commerceContent.m(), this.commerceContent.n());
    }

    /* JADX INFO: renamed from: C1, reason: from getter */
    public final PlusCommerceContent getCommerceContent() {
        return this.commerceContent;
    }

    public final CharSequence D1(a viewHolder) {
        TextView price = viewHolder.getPrice();
        TextView regularPrice = viewHolder.getRegularPrice();
        TextView discountRate = viewHolder.getDiscountRate();
        TextView discountAmount = viewHolder.getDiscountAmount();
        StringBuffer stringBuffer = new StringBuffer();
        CharSequence text = price.getText();
        if (text == null || text.length() == 0) {
            return "";
        }
        if (regularPrice.getVisibility() != 0) {
            stringBuffer.append(price.getText());
            return stringBuffer;
        }
        stringBuffer.append(getContext().getText(2132025579));
        stringBuffer.append(price.getText());
        stringBuffer.append(" ");
        stringBuffer.append(getContext().getText(2132025789));
        stringBuffer.append(regularPrice.getText());
        if (discountRate.getVisibility() == 0) {
            stringBuffer.append(" ");
            stringBuffer.append(getContext().getText(2132025580));
            stringBuffer.append(discountRate.getText());
            return stringBuffer;
        }
        if (discountAmount.getVisibility() == 0) {
            stringBuffer.append(" ");
            stringBuffer.append(getContext().getText(2132025578));
            stringBuffer.append(discountAmount.getText());
        }
        return stringBuffer;
    }

    @Override // com.kakao.talk.bubble.plusleverage.view.content.n
    public PlusLink G() {
        return this.commerceContent.getLink();
    }

    public final void G1(ViewGroup layout, PlusCommerce commerce) {
        View viewFindViewById = layout.findViewById(2131362905);
        if (commerce == null || !commerce.isValid()) {
            Intrinsics.g(viewFindViewById);
            s50.h.e(viewFindViewById);
            return;
        }
        a aVar = new a(this, layout);
        LinearLayout priceInfo = aVar.getPriceInfo();
        TextView price = aVar.getPrice();
        TextView regularPrice = aVar.getRegularPrice();
        TextView discountRate = aVar.getDiscountRate();
        TextView discountAmount = aVar.getDiscountAmount();
        if (commerce.getTitle() == null) {
            s50.h.e(aVar.getTitle());
        } else {
            s50.h.o(aVar.getTitle());
            aVar.getTitle().setText(commerce.getTitle());
        }
        String strH1 = H1(commerce.b(), true, commerce);
        String strH12 = H1(commerce.e(), StringsKt__StringsKt.z0(commerce.b()), commerce);
        if (StringsKt__StringsKt.z0(commerce.b())) {
            strH1 = strH12;
        }
        price.setText(strH1);
        regularPrice.setText(strH12);
        regularPrice.setPaintFlags(regularPrice.getPaintFlags() | 16);
        s50.h.p(regularPrice, commerce.b().length() > 0);
        if (StringsKt__StringsKt.z0(commerce.d()) || Integer.parseInt(commerce.d()) == 0) {
            s50.h.e(discountRate);
        } else {
            s50.h.o(discountRate);
            discountRate.setText(commerce.d() + "%");
        }
        if (this.commerceContent.j() || getShowFixedAmount()) {
            String strX1 = (commerce.g() && commerce.j()) ? x1(commerce.c(), true, commerce) : "";
            discountAmount.setText(strX1);
            discountAmount.setVisibility(strX1.length() == 0 ? 4 : 0);
        } else {
            s50.h.e(discountAmount);
        }
        if (K1(commerce)) {
            priceInfo.setOrientation(1);
        } else {
            priceInfo.setOrientation(0);
        }
        y1(viewFindViewById, D1(aVar));
    }

    public final String H1(String priceValue, boolean showCurrencyUnit, PlusCommerce commerce) {
        return !StringsKt__StringsKt.z0(priceValue) ? x1(priceValue, showCurrencyUnit, commerce) : "";
    }

    public final boolean K1(PlusCommerce commerce) {
        String strE = commerce.e();
        Double dR = iy0.q.r(strE);
        if (dR != null) {
            double dDoubleValue = dR.doubleValue();
            String str = commerce.i() ? new DecimalFormat("##0").format(dDoubleValue) : new DecimalFormat("##0.00").format(dDoubleValue);
            if (str != null) {
                strE = str;
            }
        }
        String strC = commerce.i() ? commerce.c().length() > 0 ? new DecimalFormat("##0").format(Double.parseDouble(commerce.c())) : commerce.c() : commerce.c().length() > 0 ? new DecimalFormat("##0.00").format(Double.parseDouble(commerce.c())) : commerce.c();
        if (commerce.b().length() > 0) {
            if (strE.length() + (!StringsKt__StringsKt.z0(commerce.d()) ? commerce.d().length() : strC.length()) > 10) {
                return true;
            }
        }
        return false;
    }

    public void N1(ViewGroup layout) {
        Intrinsics.j(layout, "layout");
        layout.setPadding(layout.getPaddingLeft(), layout.getPaddingTop(), layout.getPaddingRight(), getFooterType() == 2 ? (int) (11 * Resources.getSystem().getDisplayMetrics().density) : 0);
    }

    @Override // com.kakao.talk.bubble.plusleverage.view.content.n
    public void p1(ViewGroup layout) {
        Intrinsics.j(layout, "layout");
        M1(layout);
        L1(layout);
        N1(layout);
    }

    public final String x1(String priceValue, boolean showCurrencyUnit, PlusCommerce commerce) {
        double d = Double.parseDouble(priceValue);
        if (0.0d > d || d > 9.9999999E7d) {
            return "";
        }
        String str = commerce.i() ? new DecimalFormat("#,##0").format(d) : new DecimalFormat("#,##0.00").format(d);
        String currencyUnit = commerce.getCurrencyUnit();
        if (currencyUnit == null || StringsKt__StringsKt.z0(currencyUnit) || !showCurrencyUnit) {
            Intrinsics.g(str);
            return str;
        }
        if (commerce.i()) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.a;
            String str2 = String.format("%s%s", Arrays.copyOf(new Object[]{str, commerce.getCurrencyUnit()}, 2));
            Intrinsics.i(str2, "format(...)");
            return str2;
        }
        StringCompanionObject stringCompanionObject2 = StringCompanionObject.a;
        String str3 = String.format("%s%s", Arrays.copyOf(new Object[]{commerce.getCurrencyUnit(), str}, 2));
        Intrinsics.i(str3, "format(...)");
        return str3;
    }

    @Override // com.kakao.talk.bubble.plusleverage.view.content.n
    public void y(ViewGroup layout) {
        Intrinsics.j(layout, "layout");
        super.y(layout);
        layout.setPadding(layout.getPaddingLeft(), layout.getPaddingTop(), layout.getPaddingRight(), 0);
        layout.removeAllViews();
        A1(layout);
        B1(layout);
        z1(layout);
    }

    public final void y1(View view, CharSequence desc) {
        if (view == null) {
            return;
        }
        view.setContentDescription(desc);
        view.setFocusable(true);
        view.setImportantForAccessibility(1);
        INSTANCE.b((ViewGroup) view);
    }
}
