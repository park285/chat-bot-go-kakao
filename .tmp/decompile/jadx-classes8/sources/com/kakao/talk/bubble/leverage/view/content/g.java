package com.kakao.talk.bubble.leverage.view.content;

import Xm.a;
import an.C1580b;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.kakao.talk.bubble.leverage.model.Content;
import com.kakao.talk.bubble.leverage.model.LeverageAttachment;
import com.kakao.talk.bubble.leverage.model.component.ButtonListItem;
import com.kakao.talk.bubble.leverage.model.component.Commerce;
import com.kakao.talk.bubble.leverage.model.component.Link;
import com.kakao.talk.bubble.leverage.model.component.Profile;
import com.kakao.talk.bubble.leverage.model.component.Style;
import com.kakao.talk.bubble.leverage.model.component.TextAttribute;
import com.kakao.talk.bubble.leverage.model.component.TextItem;
import com.kakao.talk.bubble.leverage.model.component.Thumbnail;
import com.kakao.talk.bubble.leverage.model.component.TitleDesc;
import com.kakao.talk.bubble.leverage.model.content.CommerceContent;
import com.kakao.talk.widget.ProfileView;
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
import mf.O3;

/* JADX INFO: compiled from: CommerceViewItem.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 N2\u00020\u0001:\u0002OPB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0011\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0016\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0017\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0018\u0010\u0015J\u0017\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0019\u0010\u0015J\u0017\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u001a\u0010\u0015J\u0017\u0010\u001b\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u001b\u0010\u0015J\u0017\u0010\u001c\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u001c\u0010\u0015J!\u0010\u001f\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J)\u0010(\u001a\u00020'2\b\u0010\"\u001a\u0004\u0018\u00010!2\u0006\u0010$\u001a\u00020#2\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b(\u0010)J)\u0010*\u001a\u00020'2\b\u0010\"\u001a\u0004\u0018\u00010!2\u0006\u0010$\u001a\u00020#2\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b*\u0010)J!\u0010+\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010&\u001a\u0004\u0018\u00010%H\u0002¢\u0006\u0004\b+\u0010,J\u0017\u0010-\u001a\u00020#2\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b-\u0010.J\u001f\u00100\u001a\u00020'2\u0006\u0010&\u001a\u00020%2\u0006\u0010/\u001a\u00020!H\u0002¢\u0006\u0004\b0\u00101J!\u00104\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u00122\b\u00103\u001a\u0004\u0018\u000102H\u0002¢\u0006\u0004\b4\u00105J'\u00109\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u00122\u000e\u00108\u001a\n\u0012\u0004\u0012\u000207\u0018\u000106H\u0002¢\u0006\u0004\b9\u0010:J!\u0010>\u001a\u00020\f2\b\u0010<\u001a\u0004\u0018\u00010;2\u0006\u0010=\u001a\u00020\nH\u0002¢\u0006\u0004\b>\u0010?J\u001b\u0010B\u001a\u00020\n2\n\u0010A\u001a\u00060@R\u00020\u0000H\u0002¢\u0006\u0004\bB\u0010CR\u0016\u0010G\u001a\u00020D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0016\u0010K\u001a\u00020H8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0016\u0010M\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010L¨\u0006Q"}, d2 = {"Lcom/kakao/talk/bubble/leverage/view/content/g;", "Lcom/kakao/talk/bubble/leverage/view/content/e;", "Landroid/content/Context;", "context", "Lcom/kakao/talk/bubble/leverage/model/LeverageAttachment;", "leverageAttachment", "<init>", "(Landroid/content/Context;Lcom/kakao/talk/bubble/leverage/model/LeverageAttachment;)V", "Landroid/widget/TextView;", "textView", "", "text", "", "m1", "(Landroid/widget/TextView;Ljava/lang/CharSequence;)V", "Lcom/kakao/talk/bubble/leverage/model/component/Link;", "z", "()Lcom/kakao/talk/bubble/leverage/model/component/Link;", "Landroid/view/ViewGroup;", "layout", "r", "(Landroid/view/ViewGroup;)V", "V0", "u1", "h1", "s1", "i1", "g1", "t1", "Lcom/kakao/talk/bubble/leverage/model/component/Profile;", "profile", "p1", "(Landroid/view/ViewGroup;Lcom/kakao/talk/bubble/leverage/model/component/Profile;)V", "", "priceValue", "", "showCurrencyUnit", "Lcom/kakao/talk/bubble/leverage/model/component/Commerce;", "commerce", "", "o1", "(Ljava/lang/Double;ZLcom/kakao/talk/bubble/leverage/model/component/Commerce;)Ljava/lang/String;", "e1", "n1", "(Landroid/view/ViewGroup;Lcom/kakao/talk/bubble/leverage/model/component/Commerce;)V", "r1", "(Lcom/kakao/talk/bubble/leverage/model/component/Commerce;)Z", "value", "j1", "(Lcom/kakao/talk/bubble/leverage/model/component/Commerce;D)Ljava/lang/String;", "Lcom/kakao/talk/bubble/leverage/model/component/TextItem;", "textItem", "q1", "(Landroid/view/ViewGroup;Lcom/kakao/talk/bubble/leverage/model/component/TextItem;)V", "", "Lcom/kakao/talk/bubble/leverage/model/component/ButtonListItem;", "buttonListItems", "l1", "(Landroid/view/ViewGroup;Ljava/util/List;)V", "Landroid/view/View;", "view", "desc", "f1", "(Landroid/view/View;Ljava/lang/CharSequence;)V", "Lcom/kakao/talk/bubble/leverage/view/content/g$a;", "viewHolder", "k1", "(Lcom/kakao/talk/bubble/leverage/view/content/g$a;)Ljava/lang/CharSequence;", "Lcom/kakao/talk/bubble/leverage/model/content/CommerceContent;", "x", "Lcom/kakao/talk/bubble/leverage/model/content/CommerceContent;", "commerceContent", "LXm/a;", "y", "LXm/a;", "thumbnailListLayout", "Z", "commerceInfoVisible", "A", "a", "b", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class g extends e {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int B = 8;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public CommerceContent commerceContent;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    public Xm.a thumbnailListLayout;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    public boolean commerceInfoVisible;

    /* JADX INFO: compiled from: CommerceViewItem.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0011\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0013\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0012\u0010\b\u001a\u0004\b\u0012\u0010\nR\u0017\u0010\u0015\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u000f\u0010\b\u001a\u0004\b\u0014\u0010\nR\u0017\u0010\u0016\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0014\u0010\b\u001a\u0004\b\r\u0010\nR\u0017\u0010\u0017\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\t\u0010\b\u001a\u0004\b\u0007\u0010\n¨\u0006\u0018"}, d2 = {"Lcom/kakao/talk/bubble/leverage/view/content/g$a;", "", "Landroid/view/ViewGroup;", "layout", "<init>", "(Lcom/kakao/talk/bubble/leverage/view/content/g;Landroid/view/ViewGroup;)V", "Landroid/widget/TextView;", "a", "Landroid/widget/TextView;", "f", "()Landroid/widget/TextView;", "title", "Landroid/widget/LinearLayout;", "b", "Landroid/widget/LinearLayout;", "d", "()Landroid/widget/LinearLayout;", "priceInfo", "c", "price", "e", "regularPrice", "discountRate", "discountAmount", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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
        public final /* synthetic */ g g;

        public a(g gVar, ViewGroup viewGroup) {
            Intrinsics.j(viewGroup, "layout");
            this.g = gVar;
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

    /* JADX INFO: renamed from: com.kakao.talk.bubble.leverage.view.content.g$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: CommerceViewItem.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/kakao/talk/bubble/leverage/view/content/g$b;", "", "<init>", "()V", "Landroid/view/ViewGroup;", "viewGroup", "", "b", "(Landroid/view/ViewGroup;)V", "", "MIN_IMAGE_VIEW_RATIO", "F", "MAX_IMAGE_VIEW_RATIO", "", "EMPTY_COMMERCE_VALUE", "Ljava/lang/String;", "", "SPLIT_MAX_LENGTH", "I", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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
                    g.INSTANCE.b((ViewGroup) view);
                } else {
                    view.setImportantForAccessibility(2);
                    view.setFocusable(false);
                }
            }
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: CommerceViewItem.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J!\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/kakao/talk/bubble/leverage/view/content/g$c", "LXm/a$b;", "Lcom/kakao/talk/bubble/leverage/model/component/Thumbnail;", "thumbnail", "", "viewItem", "", "a", "(Lcom/kakao/talk/bubble/leverage/model/component/Thumbnail;Ljava/lang/Object;)F", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c implements a.b {
        public c() {
        }

        @Override // Xm.a.b
        public float a(Thumbnail thumbnail, Object viewItem) {
            Intrinsics.j(viewItem, "viewItem");
            float width = (thumbnail == null || thumbnail.getWidth() == 0) ? 1.0f : thumbnail.getWidth() / thumbnail.getHeight();
            if (g.this.commerceContent.i()) {
                return 1.0f;
            }
            return Math.min(Math.max(width, 0.75f), 2.0f);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(Context context, LeverageAttachment leverageAttachment) {
        super(context, leverageAttachment.getLeverageInfo());
        Intrinsics.j(context, "context");
        Intrinsics.j(leverageAttachment, "leverageAttachment");
        Content content = leverageAttachment.getContent();
        Intrinsics.h(content, "null cannot be cast to non-null type com.kakao.talk.bubble.leverage.model.content.CommerceContent");
        this.commerceContent = (CommerceContent) content;
        this.thumbnailListLayout = new Xm.a(this.commerceContent.getThumbnailCnt(), this.commerceContent.t());
    }

    private final void m1(TextView textView, CharSequence text) {
        com.kakao.talk.util.h.g(com.kakao.talk.util.h.a, textView, text, false, 1.0f, C(), getChatLog(), (TextAttribute) null, L0() && O3.q(C()), 64, (Object) null);
    }

    @Override // com.kakao.talk.bubble.leverage.view.content.n
    public void V0(ViewGroup layout) {
        Intrinsics.j(layout, "layout");
        t1(layout);
        s1(layout);
        u1(layout);
    }

    public final String e1(Double priceValue, boolean showCurrencyUnit, Commerce commerce) {
        if (priceValue == null || !yx0.d.b(0.0d, 9.999999999E9d).a(priceValue)) {
            return "";
        }
        String strJ1 = j1(commerce, priceValue.doubleValue());
        String currencyUnit = commerce.getCurrencyUnit();
        if (currencyUnit == null || StringsKt__StringsKt.z0(currencyUnit) || !showCurrencyUnit) {
            return strJ1;
        }
        if (commerce.j()) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.a;
            String str = String.format("%s%s", Arrays.copyOf(new Object[]{strJ1, commerce.getCurrencyUnit()}, 2));
            Intrinsics.i(str, "format(...)");
            return str;
        }
        StringCompanionObject stringCompanionObject2 = StringCompanionObject.a;
        String str2 = String.format("%s%s", Arrays.copyOf(new Object[]{commerce.getCurrencyUnit(), strJ1}, 2));
        Intrinsics.i(str2, "format(...)");
        return str2;
    }

    public final void f1(View view, CharSequence desc) {
        if (view == null) {
            return;
        }
        view.setContentDescription(desc);
        view.setFocusable(true);
        view.setImportantForAccessibility(1);
        INSTANCE.b((ViewGroup) view);
    }

    public final void g1(ViewGroup layout) {
        View viewFindViewById = layout.findViewById(2131362533);
        Intrinsics.h(viewFindViewById, "null cannot be cast to non-null type android.view.ViewGroup");
        p((ViewGroup) viewFindViewById, this.commerceContent.m(), this.commerceContent.n());
    }

    public final void h1(ViewGroup layout) {
        this.thumbnailListLayout.a(getInflater(), layout);
    }

    public final void i1(ViewGroup layout) {
        layout.addView(getInflater().inflate(2131558874, layout, false));
    }

    public final String j1(Commerce commerce, double value) {
        if (commerce.j()) {
            String str = new DecimalFormat("#,##0").format(value);
            Intrinsics.g(str);
            return str;
        }
        String str2 = new DecimalFormat("#,##0.00").format(value);
        Intrinsics.g(str2);
        return str2;
    }

    public final CharSequence k1(a viewHolder) {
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

    public final void l1(ViewGroup layout, List<ButtonListItem> buttonListItems) {
        View viewFindViewById = layout.findViewById(2131362533);
        Intrinsics.h(viewFindViewById, "null cannot be cast to non-null type android.view.ViewGroup");
        boolean zS0 = S0((ViewGroup) viewFindViewById, buttonListItems, this.commerceContent.n());
        if (this.commerceInfoVisible || !zS0) {
            return;
        }
        this.commerceInfoVisible = true;
    }

    public final void n1(ViewGroup layout, Commerce commerce) {
        View viewFindViewById = layout.findViewById(2131362905);
        if (commerce == null || !commerce.isValid()) {
            if (viewFindViewById != null) {
                s50.h.e(viewFindViewById);
                return;
            }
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
        String strO1 = o1(commerce.getDiscountPrice(), true, commerce);
        String strO12 = o1(commerce.getRegularPrice(), !commerce.g(), commerce);
        if (!commerce.g()) {
            strO1 = strO12;
        }
        price.setText(strO1);
        regularPrice.setText(strO12);
        regularPrice.setPaintFlags(regularPrice.getPaintFlags() | 16);
        s50.h.p(regularPrice, commerce.g());
        if (commerce.i()) {
            s50.h.o(discountRate);
            discountRate.setText(commerce.getFixedRate() + "%");
        } else {
            s50.h.e(discountRate);
        }
        if (this.commerceContent.j() || getShowFixedAmount()) {
            String strE1 = commerce.h() ? e1(commerce.getFixedAmount(), true, commerce) : "";
            discountAmount.setText(strE1);
            s50.h.q(discountAmount, strE1.length() > 0);
        } else {
            s50.h.e(discountAmount);
        }
        if (r1(commerce)) {
            priceInfo.setOrientation(1);
        } else {
            priceInfo.setOrientation(0);
        }
        f1(viewFindViewById, k1(aVar));
    }

    public final String o1(Double priceValue, boolean showCurrencyUnit, Commerce commerce) {
        String strE1;
        return (priceValue == null || (strE1 = e1(priceValue, showCurrencyUnit, commerce)) == null) ? "" : strE1;
    }

    public final void p1(ViewGroup layout, Profile profile) {
        View viewFindViewById = layout.findViewById(2131364978);
        if (profile == null || !profile.isValid()) {
            if (viewFindViewById != null) {
                s50.h.e(viewFindViewById);
            }
            View viewFindViewById2 = layout.findViewById(2131366024);
            if (viewFindViewById2 != null) {
                s50.h.e(viewFindViewById2);
            }
        } else {
            ProfileView profileViewFindViewById = layout.findViewById(2131365996);
            profileViewFindViewById.setDefaultProfileColor(2131101896);
            profileViewFindViewById.load(profile.c());
            TextView textView = (TextView) layout.findViewById(2131364979);
            String strD = profile.d();
            if (strD != null && !StringsKt__StringsKt.z0(strD)) {
                textView.setText(profile.d());
                Intrinsics.g(textView);
                TitleDesc titleDesc = profile.getTitleDesc();
                Wm.b.d(textView, titleDesc != null ? titleDesc.getTitleAttr() : null);
            }
            View viewFindViewById3 = layout.findViewById(2131366024);
            if (viewFindViewById3 != null) {
                s50.h.p(viewFindViewById3, this.commerceContent.getCommerce() != null);
            }
            Intrinsics.g(viewFindViewById);
            E0(viewFindViewById, C1580b.a.Profile.getValue());
            n.A0(this, viewFindViewById, profile.getLink(), false, 4, null);
        }
        if (viewFindViewById == null || viewFindViewById.getVisibility() != 0 || this.commerceInfoVisible) {
            return;
        }
        this.commerceInfoVisible = true;
    }

    public final void q1(ViewGroup layout, TextItem textItem) {
        String strD;
        String strA;
        String strA2;
        View viewFindViewById;
        View viewFindViewById2 = layout.findViewById(2131364988);
        if (textItem == null || (((strD = textItem.d()) == null || StringsKt__StringsKt.z0(strD)) && ((strA = textItem.a()) == null || StringsKt__StringsKt.z0(strA)))) {
            if (viewFindViewById2 != null) {
                s50.h.e(viewFindViewById2);
            }
            View viewFindViewById3 = layout.findViewById(2131362906);
            if (viewFindViewById3 != null) {
                s50.h.e(viewFindViewById3);
                return;
            }
            return;
        }
        View viewFindViewById4 = layout.findViewById(2131362905);
        Intrinsics.i(viewFindViewById4, "findViewById(...)");
        if (viewFindViewById4.getVisibility() == 0 && (viewFindViewById = layout.findViewById(2131362906)) != null) {
            s50.h.o(viewFindViewById);
        }
        Intrinsics.g(viewFindViewById2);
        E0(viewFindViewById2, C1580b.a.TextItem.getValue());
        n.A0(this, viewFindViewById2, textItem.getLink(), false, 4, null);
        TextView textView = (TextView) viewFindViewById2.findViewById(2131364990);
        TextView textView2 = (TextView) viewFindViewById2.findViewById(2131364989);
        String strD2 = textItem.d();
        if (strD2 == null || StringsKt__StringsKt.z0(strD2)) {
            Intrinsics.g(textView);
            m1(textView, textItem.a());
            TitleDesc titleDesc = textItem.getTitleDesc();
            Wm.b.d(textView, titleDesc != null ? titleDesc.getDescAttr() : null);
        } else {
            Intrinsics.g(textView);
            m1(textView, textItem.d());
            TitleDesc titleDesc2 = textItem.getTitleDesc();
            Wm.b.d(textView, titleDesc2 != null ? titleDesc2.getTitleAttr() : null);
        }
        String strD3 = textItem.d();
        if (strD3 != null && !StringsKt__StringsKt.z0(strD3) && (strA2 = textItem.a()) != null && !StringsKt__StringsKt.z0(strA2)) {
            Intrinsics.g(textView2);
            m1(textView2, textItem.a());
            TitleDesc titleDesc3 = textItem.getTitleDesc();
            Wm.b.d(textView2, titleDesc3 != null ? titleDesc3.getDescAttr() : null);
        } else if (textView2 != null) {
            s50.h.e(textView2);
        }
        Style style = textItem.getStyle();
        if (style != null) {
            textView.setGravity(Style.b(style, 0, 1, null));
            textView2.setGravity(Style.b(style, 0, 1, null));
            String titleColor = style.getTitleColor();
            if (titleColor != null) {
                if (iy0.s.J("Red", titleColor, true)) {
                    textView.setTextColor(D2.b.getColor(getContext(), 2131102282));
                } else if (iy0.s.J("Blue", titleColor, true)) {
                    textView.setTextColor(D2.b.getColor(getContext(), 2131099827));
                }
            }
        }
        n.A0(this, textView, textItem.getLink(), false, 4, null);
        n.A0(this, textView2, textItem.getLink(), false, 4, null);
        if (viewFindViewById2.getVisibility() != 0 || this.commerceInfoVisible) {
            return;
        }
        this.commerceInfoVisible = true;
    }

    @Override // com.kakao.talk.bubble.leverage.view.content.n
    public void r(ViewGroup layout) {
        Intrinsics.j(layout, "layout");
        super.r(layout);
        layout.setPadding(layout.getPaddingLeft(), layout.getPaddingTop(), layout.getPaddingRight(), 0);
        layout.removeAllViews();
        h1(layout);
        i1(layout);
        g1(layout);
    }

    public final boolean r1(Commerce commerce) {
        String strS;
        String string;
        Integer fixedRate;
        Double regularPrice = commerce.getRegularPrice();
        String str = "";
        if (regularPrice == null || (strS = iy0.s.S(iy0.s.S(j1(commerce, regularPrice.doubleValue()), ",", "", false, 4, (Object) null), ".", "", false, 4, (Object) null)) == null) {
            strS = "";
        }
        Double fixedAmount = commerce.getFixedAmount();
        if (fixedAmount == null || (string = iy0.s.S(iy0.s.S(j1(commerce, fixedAmount.doubleValue()), ",", "", false, 4, (Object) null), ".", "", false, 4, (Object) null)) == null) {
            string = "";
        }
        if (commerce.g()) {
            if (!commerce.i() || ((fixedRate = commerce.getFixedRate()) != null && (string = fixedRate.toString()) != null)) {
                str = string;
            }
            if (strS.length() + str.length() > 10) {
                return true;
            }
        }
        return false;
    }

    public final void s1(ViewGroup layout) {
        Xm.a aVar = this.thumbnailListLayout;
        aVar.k(new c());
        aVar.e(layout, this);
        Xm.a.g(aVar, layout, !this.commerceInfoVisible, this, null, false, 24, null);
    }

    public final void t1(ViewGroup layout) {
        p1(layout, this.commerceContent.getProfile());
        n1(layout, this.commerceContent.getCommerce());
        q1(layout, this.commerceContent.getTextItem());
        l1(layout, this.commerceContent.m());
    }

    public void u1(ViewGroup layout) {
        Intrinsics.j(layout, "layout");
        layout.setPadding(layout.getPaddingLeft(), layout.getPaddingTop(), layout.getPaddingRight(), getFooterType() == 2 ? (int) (11 * Resources.getSystem().getDisplayMetrics().density) : 0);
    }

    @Override // com.kakao.talk.bubble.leverage.view.content.n
    public Link z() {
        return this.commerceContent.getLink();
    }
}
