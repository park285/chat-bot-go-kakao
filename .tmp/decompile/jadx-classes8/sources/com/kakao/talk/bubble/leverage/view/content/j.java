package com.kakao.talk.bubble.leverage.view.content;

import Xm.a;
import an.C1580b;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TableLayout;
import android.widget.TextView;
import com.kakao.talk.bubble.leverage.model.Content;
import com.kakao.talk.bubble.leverage.model.LeverageAttachment;
import com.kakao.talk.bubble.leverage.model.component.AlimtalkHeader;
import com.kakao.talk.bubble.leverage.model.component.ButtonListItem;
import com.kakao.talk.bubble.leverage.model.component.Header;
import com.kakao.talk.bubble.leverage.model.component.ImageTitle;
import com.kakao.talk.bubble.leverage.model.component.ItemList;
import com.kakao.talk.bubble.leverage.model.component.ItemListSummary;
import com.kakao.talk.bubble.leverage.model.component.Link;
import com.kakao.talk.bubble.leverage.model.component.Profile;
import com.kakao.talk.bubble.leverage.model.component.Social;
import com.kakao.talk.bubble.leverage.model.component.Style;
import com.kakao.talk.bubble.leverage.model.component.TextAttribute;
import com.kakao.talk.bubble.leverage.model.component.TextItem;
import com.kakao.talk.bubble.leverage.model.component.Thumbnail;
import com.kakao.talk.bubble.leverage.model.component.ThumbnailListItem;
import com.kakao.talk.bubble.leverage.model.component.TitleDesc;
import com.kakao.talk.bubble.leverage.model.content.FeedContent;
import com.kakao.talk.widget.EllipsizeTextView;
import com.kakao.talk.widget.ProfileView;
import com.kakao.talk.widget.RoundedImageView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import mf.O3;

/* JADX INFO: compiled from: FeedViewItem.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000¾\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 k2\u00020\u0001:\u0002lmB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0010\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0011\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0012\u0010\u000eJ\u0017\u0010\u0013\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0013\u0010\u000eJ\u0017\u0010\u0014\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0014\u0010\u000eJ\u0017\u0010\u0015\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0015\u0010\u000eJ\u0017\u0010\u0016\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0016\u0010\u000eJ!\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u000b2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ!\u0010\u001c\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u000b2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0004\b\u001c\u0010\u001bJ!\u0010\u001f\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J!\u0010#\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0002¢\u0006\u0004\b#\u0010$J!\u0010'\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010&\u001a\u0004\u0018\u00010%H\u0002¢\u0006\u0004\b'\u0010(J)\u0010-\u001a\u00020\b2\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020+2\b\u0010&\u001a\u0004\u0018\u00010%H\u0002¢\u0006\u0004\b-\u0010.J\u0017\u0010/\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0003¢\u0006\u0004\b/\u0010\u000eJ\u0017\u00102\u001a\u0002002\u0006\u00101\u001a\u000200H\u0002¢\u0006\u0004\b2\u00103J\u0017\u00105\u001a\u00020\b2\u0006\u0010*\u001a\u000204H\u0002¢\u0006\u0004\b5\u00106J\u000f\u00108\u001a\u000207H\u0002¢\u0006\u0004\b8\u00109J'\u0010=\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u000e\u0010<\u001a\n\u0012\u0004\u0012\u00020;\u0018\u00010:H\u0002¢\u0006\u0004\b=\u0010>J5\u0010G\u001a\u00020\b2\u0006\u0010@\u001a\u00020?2\b\u0010B\u001a\u0004\u0018\u00010A2\b\u0010D\u001a\u0004\u0018\u00010C2\b\u0010F\u001a\u0004\u0018\u00010EH\u0002¢\u0006\u0004\bG\u0010HJ\u001f\u0010K\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010J\u001a\u00020IH\u0002¢\u0006\u0004\bK\u0010LJ\u000f\u0010M\u001a\u000207H\u0002¢\u0006\u0004\bM\u00109J\u0017\u0010P\u001a\u00020\b2\u0006\u0010O\u001a\u00020NH\u0002¢\u0006\u0004\bP\u0010QJ\u0011\u0010R\u001a\u0004\u0018\u00010CH\u0016¢\u0006\u0004\bR\u0010SJ\u0017\u0010T\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\bT\u0010\u000eJ\u0017\u0010U\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\bU\u0010\u000eJ\u0017\u0010V\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\bV\u0010\u000eJ\u0017\u0010W\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\bW\u0010\u000eR\"\u0010_\u001a\u00020X8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\\"\u0004\b]\u0010^R0\u0010d\u001a\u001e\u0012\u0004\u0012\u00020I\u0012\u0004\u0012\u0002070`j\u000e\u0012\u0004\u0012\u00020I\u0012\u0004\u0012\u000207`a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u0010cR\u0016\u0010g\u001a\u00020e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010fR\u0016\u0010j\u001a\u0002078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010i¨\u0006n"}, d2 = {"Lcom/kakao/talk/bubble/leverage/view/content/j;", "Lcom/kakao/talk/bubble/leverage/view/content/e;", "Landroid/content/Context;", "context", "Lcom/kakao/talk/bubble/leverage/model/LeverageAttachment;", "leverageAttachment", "<init>", "(Landroid/content/Context;Lcom/kakao/talk/bubble/leverage/model/LeverageAttachment;)V", "", "l1", "()V", "Landroid/view/ViewGroup;", "layout", "g1", "(Landroid/view/ViewGroup;)V", "C1", "d1", "A1", "h1", "f1", "B1", "e1", "x1", "root", "Lcom/kakao/talk/bubble/leverage/model/component/Header;", "header", "y1", "(Landroid/view/ViewGroup;Lcom/kakao/talk/bubble/leverage/model/component/Header;)V", "r1", "Lcom/kakao/talk/bubble/leverage/model/component/Profile;", "profile", "t1", "(Landroid/view/ViewGroup;Lcom/kakao/talk/bubble/leverage/model/component/Profile;)V", "Lcom/kakao/talk/bubble/leverage/model/component/TextItem;", "textItem", "w1", "(Landroid/view/ViewGroup;Lcom/kakao/talk/bubble/leverage/model/component/TextItem;)V", "Lcom/kakao/talk/bubble/leverage/model/component/Social;", "social", "v1", "(Landroid/view/ViewGroup;Lcom/kakao/talk/bubble/leverage/model/component/Social;)V", "Landroid/view/View;", "view", "", "socialType", "u1", "(Landroid/view/View;ILcom/kakao/talk/bubble/leverage/model/component/Social;)V", "s1", "", "title", "j1", "(Ljava/lang/String;)Ljava/lang/String;", "Landroid/widget/TableLayout;", "p1", "(Landroid/widget/TableLayout;)V", "", "m1", "()Z", "", "Lcom/kakao/talk/bubble/leverage/model/component/ButtonListItem;", "buttonListItems", "n1", "(Landroid/view/ViewGroup;Ljava/util/List;)V", "Landroid/widget/TextView;", "textView", "", "text", "Lcom/kakao/talk/bubble/leverage/model/component/Link;", "link", "Lcom/kakao/talk/bubble/leverage/model/component/TextAttribute;", "textAttribute", "o1", "(Landroid/widget/TextView;Ljava/lang/CharSequence;Lcom/kakao/talk/bubble/leverage/model/component/Link;Lcom/kakao/talk/bubble/leverage/model/component/TextAttribute;)V", "Lcom/kakao/talk/bubble/leverage/view/content/j$b;", "type", "q1", "(Landroid/view/ViewGroup;Lcom/kakao/talk/bubble/leverage/view/content/j$b;)V", "k1", "Landroid/widget/LinearLayout;", "container", "z1", "(Landroid/widget/LinearLayout;)V", "z", "()Lcom/kakao/talk/bubble/leverage/model/component/Link;", "r", "s", "V0", "D1", "Lcom/kakao/talk/bubble/leverage/model/content/FeedContent;", "x", "Lcom/kakao/talk/bubble/leverage/model/content/FeedContent;", "i1", "()Lcom/kakao/talk/bubble/leverage/model/content/FeedContent;", "setContent", "(Lcom/kakao/talk/bubble/leverage/model/content/FeedContent;)V", "content", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "y", "Ljava/util/HashMap;", "itemValidMap", "LXm/a;", "LXm/a;", "thumbnailListLayout", "A", "Z", "feedInfoVisible", "B", "b", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class j extends e {
    public static final int C = 8;

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    public boolean feedInfoVisible;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public FeedContent content;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    public final HashMap<b, Boolean> itemValidMap;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    public Xm.a thumbnailListLayout;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: FeedViewItem.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/kakao/talk/bubble/leverage/view/content/j$b;", "", "<init>", "(Ljava/lang/String;I)V", "HD", "PR", "THT", "IMT", "ITL", "ILS", "TI", "BU", "SO", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ b[] $VALUES;
        public static final b HD = new b("HD", 0);
        public static final b PR = new b("PR", 1);
        public static final b THT = new b("THT", 2);
        public static final b IMT = new b("IMT", 3);
        public static final b ITL = new b("ITL", 4);
        public static final b ILS = new b("ILS", 5);
        public static final b TI = new b("TI", 6);
        public static final b BU = new b("BU", 7);
        public static final b SO = new b("SO", 8);

        private static final /* synthetic */ b[] $values() {
            return new b[]{HD, PR, THT, IMT, ITL, ILS, TI, BU, SO};
        }

        static {
            b[] bVarArr$values = $values();
            $VALUES = bVarArr$values;
            $ENTRIES = EnumEntriesKt.a(bVarArr$values);
        }

        private b(String str, int i) {
        }

        public static EnumEntries<b> getEntries() {
            return $ENTRIES;
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) $VALUES.clone();
        }
    }

    /* JADX INFO: compiled from: FeedViewItem.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class c {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[b.values().length];
            try {
                iArr[b.HD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[b.PR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[b.IMT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[b.THT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[b.ITL.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            a = iArr;
        }
    }

    /* JADX INFO: compiled from: FeedViewItem.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J!\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/kakao/talk/bubble/leverage/view/content/j$d", "LXm/a$b;", "Lcom/kakao/talk/bubble/leverage/model/component/Thumbnail;", "thumbnail", "", "viewItem", "", "a", "(Lcom/kakao/talk/bubble/leverage/model/component/Thumbnail;Ljava/lang/Object;)F", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class d implements a.b {
        public d() {
        }

        @Override // Xm.a.b
        public float a(Thumbnail thumbnail, Object viewItem) {
            Intrinsics.j(viewItem, "viewItem");
            float width = (thumbnail == null || thumbnail.getWidth() == 0) ? 1.0f : thumbnail.getWidth() / thumbnail.getHeight();
            if (j.this.S()) {
                if (j.this.getContent().i()) {
                    return 1.0f;
                }
                return Math.min(Math.max(width, 0.75f), 2.0f);
            }
            if (j.this.getContent().i()) {
                return 1.0f;
            }
            if (((j) viewItem).e0()) {
                return Math.min(Math.max(width, 1.0f), 2.0f);
            }
            return thumbnail != null ? thumbnail.e() : false ? j.this.getContext().getResources().getDimensionPixelSize(2131165350) / ((int) (38 * Resources.getSystem().getDisplayMetrics().density)) : Math.min(Math.max(width, 0.75f), 2.0f);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(Context context, LeverageAttachment leverageAttachment) {
        super(context, leverageAttachment.getLeverageInfo());
        Intrinsics.j(context, "context");
        Intrinsics.j(leverageAttachment, "leverageAttachment");
        Content content = leverageAttachment.getContent();
        Intrinsics.h(content, "null cannot be cast to non-null type com.kakao.talk.bubble.leverage.model.content.FeedContent");
        this.content = (FeedContent) content;
        this.itemValidMap = new HashMap<>();
        this.thumbnailListLayout = new Xm.a(this.content.getThumbnailCnt(), this.content.A());
        Social social = this.content.getSocial();
        if (social != null) {
            social.c(3);
        }
        l1();
    }

    private final void B1(ViewGroup layout) {
        this.thumbnailListLayout.k(new d());
        ViewGroup viewGroup = (ViewGroup) layout.findViewById(2131367122);
        ViewGroup.LayoutParams layoutParams = viewGroup != null ? viewGroup.getLayoutParams() : null;
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            if (this.feedInfoVisible || getFooterType() != 2) {
                marginLayoutParams.bottomMargin = 0;
            } else {
                marginLayoutParams.bottomMargin = (int) (11 * Resources.getSystem().getDisplayMetrics().density);
                this.feedInfoVisible = true;
            }
        }
        this.thumbnailListLayout.e(layout, this);
        this.thumbnailListLayout.f(layout, !this.feedInfoVisible, this, getLeverageInfo(), k1() || getLeverageInfo().A());
        this.itemValidMap.put(b.THT, Boolean.valueOf(this.content.getThumbnailCnt() > 0));
    }

    private final void C1(ViewGroup layout) {
        if (k1()) {
            y1(layout, this.content.getHeader());
            ViewGroup viewGroup = (ViewGroup) layout.findViewById(2131364967);
            if (viewGroup != null) {
                s50.h.e(viewGroup);
            }
        } else {
            r1(layout, this.content.getHeader());
        }
        t1(layout, this.content.getProfile());
        x1(layout);
        s1(layout);
        w1(layout, this.content.getTextItem());
        v1(layout, this.content.getSocial());
        n1(layout, this.content.o());
    }

    private final void e1(ViewGroup layout) {
        View viewFindViewById = layout.findViewById(2131362533);
        Intrinsics.h(viewFindViewById, "null cannot be cast to non-null type android.view.ViewGroup");
        p((ViewGroup) viewFindViewById, this.content.o(), this.content.p());
    }

    private final void f1(ViewGroup layout) {
        this.thumbnailListLayout.a(getInflater(), layout);
    }

    private final void g1(ViewGroup layout) {
        layout.setImportantForAccessibility(2);
        if (e0()) {
            layout.addView(getInflater().inflate(2131558878, layout, false));
        } else {
            layout.addView(getInflater().inflate(2131558877, layout, false));
        }
    }

    private final void n1(ViewGroup layout, List<ButtonListItem> buttonListItems) {
        View viewFindViewById = layout.findViewById(2131362321);
        View viewFindViewById2 = layout.findViewById(2131362533);
        Intrinsics.h(viewFindViewById2, "null cannot be cast to non-null type android.view.ViewGroup");
        boolean zS0 = S0((ViewGroup) viewFindViewById2, buttonListItems, this.content.p());
        this.itemValidMap.put(b.BU, Boolean.valueOf(zS0));
        if (!this.feedInfoVisible && zS0) {
            this.feedInfoVisible = true;
        }
        Boolean bool = this.itemValidMap.get(b.SO);
        Boolean bool2 = Boolean.TRUE;
        if (Intrinsics.e(bool, bool2) || Intrinsics.e(this.itemValidMap.get(b.TI), bool2) || Intrinsics.e(this.itemValidMap.get(b.ITL), bool2) || Intrinsics.e(this.itemValidMap.get(b.IMT), bool2) || ((Intrinsics.e(this.itemValidMap.get(b.HD), bool2) && !k1()) || Intrinsics.e(this.itemValidMap.get(b.PR), bool2))) {
            Intrinsics.g(viewFindViewById);
            viewFindViewById.setPadding(viewFindViewById.getPaddingLeft(), 0, viewFindViewById.getPaddingRight(), viewFindViewById.getPaddingBottom());
        } else {
            Intrinsics.g(viewFindViewById);
            viewFindViewById.setPadding(viewFindViewById.getPaddingLeft(), (int) (11 * Resources.getSystem().getDisplayMetrics().density), viewFindViewById.getPaddingRight(), viewFindViewById.getPaddingBottom());
        }
    }

    private final void t1(ViewGroup layout, Profile profile) {
        j jVar;
        View viewFindViewById = layout.findViewById(2131364978);
        if (Intrinsics.e(this.itemValidMap.get(b.HD), Boolean.TRUE)) {
            if (viewFindViewById != null) {
                s50.h.e(viewFindViewById);
                return;
            }
            return;
        }
        if (profile == null || !profile.isValid()) {
            jVar = this;
            if (viewFindViewById != null) {
                s50.h.e(viewFindViewById);
            }
        } else {
            ProfileView profileViewFindViewById = layout.findViewById(2131365996);
            if (profileViewFindViewById != null) {
                profileViewFindViewById.setDefaultProfileColor(2131101896);
                profileViewFindViewById.load(profile.c());
            }
            String strD = profile.d();
            if (strD != null && !StringsKt__StringsKt.z0(strD)) {
                TextView textView = (TextView) layout.findViewById(2131364979);
                textView.setText(profile.d());
                textView.setContentDescription(profile.d());
                P40.a aVar = P40.a.a;
                Intrinsics.g(textView);
                P40.a.p(aVar, textView, (String) null, 2, (Object) null);
                x(textView);
                TitleDesc titleDesc = profile.getTitleDesc();
                Wm.b.d(textView, titleDesc != null ? titleDesc.getTitleAttr() : null);
            }
            Intrinsics.g(viewFindViewById);
            E0(viewFindViewById, C1580b.a.Profile.getValue());
            jVar = this;
            n.A0(jVar, viewFindViewById, profile.getLink(), false, 4, null);
        }
        HashMap<b, Boolean> map = jVar.itemValidMap;
        b bVar = b.PR;
        boolean z = false;
        if (viewFindViewById != null && viewFindViewById.getVisibility() == 0) {
            z = true;
        }
        map.put(bVar, Boolean.valueOf(z));
        if (viewFindViewById == null || viewFindViewById.getVisibility() != 0 || jVar.feedInfoVisible) {
            return;
        }
        jVar.feedInfoVisible = true;
    }

    private final void w1(ViewGroup layout, TextItem textItem) {
        View viewFindViewById = layout.findViewById(2131364988);
        if (textItem == null || !textItem.isValid()) {
            if (viewFindViewById != null) {
                s50.h.e(viewFindViewById);
                return;
            }
            return;
        }
        if (Intrinsics.e(this.itemValidMap.get(b.ITL), Boolean.TRUE) && Intrinsics.e(this.itemValidMap.get(b.ILS), Boolean.FALSE)) {
            Intrinsics.g(viewFindViewById);
            viewFindViewById.setPadding(viewFindViewById.getPaddingLeft(), 0, viewFindViewById.getPaddingRight(), viewFindViewById.getPaddingBottom());
        } else {
            Intrinsics.g(viewFindViewById);
            viewFindViewById.setPadding(viewFindViewById.getPaddingLeft(), (int) (11 * Resources.getSystem().getDisplayMetrics().density), viewFindViewById.getPaddingRight(), viewFindViewById.getPaddingBottom());
        }
        E0(viewFindViewById, C1580b.a.TextItem.getValue());
        n.A0(this, viewFindViewById, textItem.getLink(), false, 4, null);
        EllipsizeTextView ellipsizeTextView = (TextView) viewFindViewById.findViewById(2131364990);
        EllipsizeTextView ellipsizeTextView2 = (TextView) viewFindViewById.findViewById(2131364989);
        ellipsizeTextView2.setTextColor(D2.b.getColor(getContext(), c0() ? 2131099884 : 2131099880));
        if (textItem.f()) {
            ellipsizeTextView.setMaxLines(500);
            if (ellipsizeTextView instanceof EllipsizeTextView) {
                ellipsizeTextView.setMaxLength(1500);
            }
            ellipsizeTextView2.setMaxLines(500);
            if (ellipsizeTextView2 instanceof EllipsizeTextView) {
                ellipsizeTextView2.setMaxLength(1500);
            }
        } else {
            ellipsizeTextView.setMaxLines(4);
            ellipsizeTextView2.setMaxLines(4);
            TitleDesc titleDesc = textItem.getTitleDesc();
            if (titleDesc != null && titleDesc.f()) {
                ellipsizeTextView.setMaxLines(2);
                ellipsizeTextView2.setMaxLines(2);
            }
        }
        if (textItem.d() != null) {
            Intrinsics.g(ellipsizeTextView);
            String strD = textItem.d();
            Link link = textItem.getLink();
            TitleDesc titleDesc2 = textItem.getTitleDesc();
            o1(ellipsizeTextView, strD, link, titleDesc2 != null ? titleDesc2.getTitleAttr() : null);
            TitleDesc titleDesc3 = textItem.getTitleDesc();
            Wm.b.d(ellipsizeTextView, titleDesc3 != null ? titleDesc3.getTitleAttr() : null);
        } else {
            Intrinsics.g(ellipsizeTextView);
            String strA = textItem.a();
            if (strA == null) {
                strA = "";
            }
            Link link2 = textItem.getLink();
            TitleDesc titleDesc4 = textItem.getTitleDesc();
            o1(ellipsizeTextView, strA, link2, titleDesc4 != null ? titleDesc4.getDescAttr() : null);
            TitleDesc titleDesc5 = textItem.getTitleDesc();
            Wm.b.d(ellipsizeTextView, titleDesc5 != null ? titleDesc5.getDescAttr() : null);
        }
        Intrinsics.g(ellipsizeTextView2);
        String strA2 = textItem.a();
        String str = strA2 != null ? strA2 : "";
        Link link3 = textItem.getLink();
        TitleDesc titleDesc6 = textItem.getTitleDesc();
        o1(ellipsizeTextView2, str, link3, titleDesc6 != null ? titleDesc6.getDescAttr() : null);
        TitleDesc titleDesc7 = textItem.getTitleDesc();
        Wm.b.d(ellipsizeTextView2, titleDesc7 != null ? titleDesc7.getDescAttr() : null);
        Style style = textItem.getStyle();
        if (style != null) {
            ellipsizeTextView.setGravity(Style.b(style, 0, 1, null));
            ellipsizeTextView2.setGravity(Style.b(style, 0, 1, null));
            String titleColor = style.getTitleColor();
            if (titleColor != null) {
                if (iy0.s.J("Red", titleColor, true)) {
                    ellipsizeTextView.setTextColor(D2.b.getColor(getContext(), 2131102282));
                } else if (iy0.s.J("Blue", titleColor, true)) {
                    ellipsizeTextView.setTextColor(D2.b.getColor(getContext(), 2131099827));
                }
            }
        }
        x(ellipsizeTextView);
        x(ellipsizeTextView2);
        TitleDesc titleDesc8 = textItem.getTitleDesc();
        if (titleDesc8 != null && !titleDesc8.f()) {
            s50.h.e(ellipsizeTextView2);
        }
        n.A0(this, ellipsizeTextView, textItem.getLink(), false, 4, null);
        n.A0(this, ellipsizeTextView2, textItem.getLink(), false, 4, null);
        this.itemValidMap.put(b.TI, Boolean.valueOf(viewFindViewById.getVisibility() == 0));
        if (viewFindViewById.getVisibility() != 0 || this.feedInfoVisible) {
            return;
        }
        this.feedInfoVisible = true;
    }

    public final void A1(ViewGroup layout) {
        String strA;
        String strC;
        String strB;
        if (!getLeverageInfo().A() || getLeverageInfo().getAlmh() == null) {
            return;
        }
        TextView textView = (TextView) layout.findViewById(2131367576);
        RoundedImageView roundedImageViewFindViewById = layout.findViewById(2131362143);
        AlimtalkHeader almh = getLeverageInfo().getAlmh();
        if (almh != null && (strB = almh.b()) != null) {
            textView.setText(strB);
        }
        try {
            AlimtalkHeader almh2 = getLeverageInfo().getAlmh();
            if (almh2 != null && (strC = almh2.c()) != null) {
                textView.setTextColor(Color.parseColor(strC));
            }
            AlimtalkHeader almh3 = getLeverageInfo().getAlmh();
            if (almh3 == null || (strA = almh3.a()) == null) {
                return;
            }
            roundedImageViewFindViewById.setImageTintList(ColorStateList.valueOf(Color.parseColor(strA)));
        } catch (Exception unused) {
        }
    }

    public void D1(ViewGroup layout) {
        Intrinsics.j(layout, "layout");
        if (e0()) {
            layout.setPadding(layout.getPaddingLeft(), layout.getPaddingTop(), layout.getPaddingRight(), 0);
        } else {
            layout.setPadding(layout.getPaddingLeft(), layout.getPaddingTop(), layout.getPaddingRight(), getFooterType() == 2 ? (int) (11 * Resources.getSystem().getDisplayMetrics().density) : 0);
        }
    }

    @Override // com.kakao.talk.bubble.leverage.view.content.n
    public void V0(ViewGroup layout) {
        Intrinsics.j(layout, "layout");
        C1(layout);
        B1(layout);
        A1(layout);
        Iterator<Map.Entry<b, Boolean>> it = this.itemValidMap.entrySet().iterator();
        while (it.hasNext()) {
            q1(layout, it.next().getKey());
        }
        D1(layout);
        if (e0()) {
            View viewFindViewById = layout.findViewById(2131367731);
            Intrinsics.i(viewFindViewById, "findViewById(...)");
            viewFindViewById.setVisibility(this.feedInfoVisible ? 0 : 8);
        }
    }

    public final void d1(ViewGroup layout) {
        if (getLeverageInfo().A()) {
            layout.addView(getInflater().inflate(2131560212, layout, false));
            FrameLayout frameLayout = (FrameLayout) layout.findViewById(2131363090);
            if (frameLayout != null) {
                s50.h.o(frameLayout);
            }
        }
    }

    public final void h1(ViewGroup layout) {
        if (k1()) {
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

    /* JADX INFO: renamed from: i1, reason: from getter */
    public final FeedContent getContent() {
        return this.content;
    }

    public final String j1(String title) {
        if (StringsKt__StringsKt.z0(title) || title.length() <= 6) {
            return title;
        }
        return ((Object) title.subSequence(0, 6)) + "…";
    }

    public final boolean k1() {
        Header header = this.content.getHeader();
        if (header == null || !header.e()) {
            Header header2 = this.content.getHeader();
            if (header2 == null || !header2.f()) {
                return false;
            }
            List<ThumbnailListItem> listA = this.content.A();
            if (listA != null && !listA.isEmpty()) {
                return false;
            }
        }
        return true;
    }

    public final void l1() {
        this.itemValidMap.clear();
        HashMap<b, Boolean> map = this.itemValidMap;
        b bVar = b.HD;
        Boolean bool = Boolean.FALSE;
        map.put(bVar, bool);
        this.itemValidMap.put(b.PR, bool);
        this.itemValidMap.put(b.IMT, bool);
        this.itemValidMap.put(b.THT, bool);
        this.itemValidMap.put(b.ITL, bool);
        this.itemValidMap.put(b.ILS, bool);
        this.itemValidMap.put(b.TI, bool);
        this.itemValidMap.put(b.SO, bool);
        this.itemValidMap.put(b.BU, bool);
    }

    public final boolean m1() {
        if (this.content.s() != null) {
            return !r0.isEmpty();
        }
        return false;
    }

    public final void o1(TextView textView, CharSequence text, Link link, TextAttribute textAttribute) {
        com.kakao.talk.util.h.a.f(textView, text, true, 1.0f, C(), getChatLog(), textAttribute, L0() && O3.q(C()));
        if (text == null || StringsKt__StringsKt.z0(text) || link == null || !link.isValid()) {
            return;
        }
        textView.setContentDescription(textView.getText());
        P40.a.p(P40.a.a, textView, (String) null, 2, (Object) null);
    }

    public final void p1(TableLayout view) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setSize((int) (5 * Resources.getSystem().getDisplayMetrics().density), (int) (2 * Resources.getSystem().getDisplayMetrics().density));
        view.setDividerDrawable(gradientDrawable);
    }

    public final void q1(ViewGroup layout, b type) {
        View viewFindViewById;
        View viewFindViewById2;
        int[] iArr = c.a;
        int i = iArr[type.ordinal()];
        if (i == 1 || i == 2) {
            Boolean bool = this.itemValidMap.get(b.IMT);
            Boolean bool2 = Boolean.TRUE;
            i = (Intrinsics.e(bool, bool2) || Intrinsics.e(this.itemValidMap.get(b.THT), bool2) || Intrinsics.e(this.itemValidMap.get(b.ITL), bool2) || Intrinsics.e(this.itemValidMap.get(b.TI), bool2) || Intrinsics.e(this.itemValidMap.get(b.SO), bool2)) ? 2131235695 : 0;
            int i2 = iArr[type.ordinal()];
            if (i2 != 1) {
                if (i2 == 2 && (viewFindViewById = layout.findViewById(2131364978)) != null) {
                    viewFindViewById.setBackgroundResource(i);
                    return;
                }
                return;
            }
            if (k1()) {
                View viewFindViewById3 = layout.findViewById(2131364995);
                if (viewFindViewById3 != null) {
                    viewFindViewById3.setBackgroundResource(i);
                    return;
                }
                return;
            }
            View viewFindViewById4 = layout.findViewById(2131364967);
            if (viewFindViewById4 != null) {
                viewFindViewById4.setBackgroundResource(i);
                return;
            }
            return;
        }
        if (i != 3 && i != 4) {
            if (i != 5) {
                return;
            }
            Boolean bool3 = this.itemValidMap.get(b.ILS);
            Boolean bool4 = Boolean.TRUE;
            if (Intrinsics.e(bool3, bool4) && (Intrinsics.e(this.itemValidMap.get(b.TI), bool4) || Intrinsics.e(this.itemValidMap.get(b.SO), bool4))) {
                i = 2131235695;
            }
            View viewFindViewById5 = layout.findViewById(2131364975);
            if (viewFindViewById5 != null) {
                viewFindViewById5.setBackgroundResource(i);
                return;
            }
            return;
        }
        Boolean bool5 = this.itemValidMap.get(b.ITL);
        Boolean bool6 = Boolean.TRUE;
        i = (Intrinsics.e(bool5, bool6) || Intrinsics.e(this.itemValidMap.get(b.TI), bool6) || Intrinsics.e(this.itemValidMap.get(b.SO), bool6)) ? 2131235695 : 0;
        int i3 = iArr[type.ordinal()];
        if (i3 != 3) {
            if (i3 == 4 && (viewFindViewById2 = layout.findViewById(2131364986)) != null) {
                viewFindViewById2.setBackgroundResource(i);
                return;
            }
            return;
        }
        View viewFindViewById6 = layout.findViewById(2131364972);
        if (viewFindViewById6 != null) {
            viewFindViewById6.setBackgroundResource(i);
        }
    }

    @Override // com.kakao.talk.bubble.leverage.view.content.n
    public void r(ViewGroup layout) {
        Intrinsics.j(layout, "layout");
        super.r(layout);
        View viewFindViewById = layout.findViewById(2131362947);
        Intrinsics.i(viewFindViewById, "findViewById(...)");
        z1((LinearLayout) viewFindViewById);
        d1(layout);
        h1(layout);
        f1(layout);
        g1(layout);
        e1(layout);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00ab  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void r1(android.view.ViewGroup r11, com.kakao.talk.bubble.leverage.model.component.Header r12) {
        /*
            r10 = this;
            r0 = 2131364967(0x7f0a0c67, float:1.8349786E38)
            android.view.View r0 = r11.findViewById(r0)
            r2 = r0
            android.view.ViewGroup r2 = (android.view.ViewGroup) r2
            r0 = 2131364971(0x7f0a0c6b, float:1.8349794E38)
            android.view.View r0 = r11.findViewById(r0)
            android.widget.TextView r0 = (android.widget.TextView) r0
            r1 = 2131364970(0x7f0a0c6a, float:1.8349792E38)
            android.view.View r11 = r11.findViewById(r1)
            r5 = r11
            android.widget.ImageView r5 = (android.widget.ImageView) r5
            java.util.HashMap<com.kakao.talk.bubble.leverage.view.content.j$b, java.lang.Boolean> r11 = r10.itemValidMap
            com.kakao.talk.bubble.leverage.view.content.j$b r1 = com.kakao.talk.bubble.leverage.view.content.j.b.HD
            r9 = 0
            if (r12 == 0) goto L29
            boolean r3 = r12.f()
            goto L2a
        L29:
            r3 = r9
        L2a:
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            r11.put(r1, r3)
            r11 = 1
            if (r12 == 0) goto Lab
            java.lang.String r1 = r12.getIcon()
            if (r1 == 0) goto L55
            boolean r1 = kotlin.text.StringsKt__StringsKt.z0(r1)
            if (r1 == 0) goto L41
            goto L55
        L41:
            if (r5 == 0) goto L46
            s50.h.o(r5)
        L46:
            yK.e r3 = r10.G()
            java.lang.String r4 = r12.getIcon()
            r7 = 4
            r8 = 0
            r6 = 0
            yK.e.u(r3, r4, r5, r6, r7, r8)
            goto L5a
        L55:
            if (r5 == 0) goto L5a
            s50.h.e(r5)
        L5a:
            r1 = 0
            if (r0 == 0) goto L86
            Wm.b.a(r0, r11)
            java.lang.String r3 = r12.c()
            r0.setText(r3)
            java.lang.CharSequence r3 = r0.getText()
            r0.setContentDescription(r3)
            P40.a r3 = P40.a.a
            r4 = 2
            P40.a.p(r3, r0, r1, r4, r1)
            r10.x(r0)
            com.kakao.talk.bubble.leverage.model.component.TitleDesc r3 = r12.getTitleDesc()
            if (r3 == 0) goto L82
            com.kakao.talk.bubble.leverage.model.component.TextAttribute r3 = r3.getTitleAttr()
            goto L83
        L82:
            r3 = r1
        L83:
            Wm.b.d(r0, r3)
        L86:
            if (r2 == 0) goto La9
            boolean r0 = r12.f()
            if (r0 == 0) goto L8f
            goto L91
        L8f:
            r9 = 8
        L91:
            r2.setVisibility(r9)
            an.b$a r0 = an.C1580b.a.Header
            java.lang.String r0 = r0.getValue()
            r10.E0(r2, r0)
            com.kakao.talk.bubble.leverage.model.component.Link r3 = r12.getLink()
            r5 = 4
            r6 = 0
            r4 = 0
            r1 = r10
            com.kakao.talk.bubble.leverage.view.content.n.A0(r1, r2, r3, r4, r5, r6)
            r1 = r2
        La9:
            if (r1 != 0) goto Lb2
        Lab:
            if (r2 == 0) goto Lb2
            s50.h.e(r2)
            kotlin.Unit r0 = kotlin.Unit.a
        Lb2:
            boolean r0 = r10.feedInfoVisible
            if (r0 != 0) goto Lc0
            if (r12 == 0) goto Lc0
            boolean r12 = r12.f()
            if (r12 != r11) goto Lc0
            r10.feedInfoVisible = r11
        Lc0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.bubble.leverage.view.content.j.r1(android.view.ViewGroup, com.kakao.talk.bubble.leverage.model.component.Header):void");
    }

    @Override // com.kakao.talk.bubble.leverage.view.content.n
    public void s(ViewGroup layout) {
        Intrinsics.j(layout, "layout");
        View viewFindViewById = layout.findViewById(2131365563);
        Intrinsics.i(viewFindViewById, "findViewById(...)");
        z1((LinearLayout) viewFindViewById);
    }

    @SuppressLint({"CheckResult"})
    public final void s1(ViewGroup layout) {
        String strD;
        String strC;
        ItemListSummary itemListSummary;
        ItemListSummary itemListSummary2;
        int size;
        TableLayout tableLayout = (TableLayout) layout.findViewById(2131364975);
        if (tableLayout == null) {
            return;
        }
        tableLayout.removeAllViews();
        if (!m1()) {
            s50.h.e(tableLayout);
            return;
        }
        s50.h.o(tableLayout);
        ArrayList arrayList = new ArrayList();
        int i = S() ? 5 : 10;
        List<ItemList> listS = this.content.s();
        if (listS != null) {
            List<ItemList> listS2 = this.content.s();
            Intrinsics.g(listS2);
            if (listS2.size() >= i) {
                size = i;
            } else {
                List<ItemList> listS3 = this.content.s();
                Intrinsics.g(listS3);
                size = listS3.size();
            }
            List<ItemList> listSubList = listS.subList(0, size);
            if (listSubList != null) {
                arrayList.addAll(listSubList);
            }
        }
        ItemListSummary itemListSummary3 = this.content.getItemListSummary();
        if (itemListSummary3 != null && itemListSummary3.isValid()) {
            arrayList.add(new ItemList(itemListSummary3.getTitleDesc()));
            this.itemValidMap.put(b.ILS, Boolean.TRUE);
        }
        this.feedInfoVisible = true;
        List<ItemList> listTake = CollectionsKt.take(arrayList, i + (Intrinsics.e(this.itemValidMap.get(b.ILS), Boolean.TRUE) ? 1 : 0));
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listTake, 10));
        for (ItemList itemList : listTake) {
            boolean zE = Intrinsics.e(CollectionsKt.last(arrayList), itemList);
            TextAttribute descAttr = null;
            View viewInflate = (zE && (itemListSummary2 = this.content.getItemListSummary()) != null && itemListSummary2.isValid()) ? LayoutInflater.from(getContext()).inflate(2131559954, (ViewGroup) null, false) : LayoutInflater.from(getContext()).inflate(2131559957, (ViewGroup) null, false);
            int iN = FeedContent.n(this.content, "ITL", 0, 2, null);
            TextView textView = (TextView) viewInflate.findViewById(2131364977);
            TitleDesc titleDesc = itemList.getTitleDesc();
            String str = "";
            if (titleDesc == null || (strD = titleDesc.d()) == null) {
                strD = "";
            }
            textView.setText(j1(strD));
            x(textView);
            Intrinsics.g(textView);
            TitleDesc titleDesc2 = itemList.getTitleDesc();
            Wm.b.d(textView, titleDesc2 != null ? titleDesc2.getTitleAttr() : null);
            TextView textView2 = (TextView) viewInflate.findViewById(2131364976);
            if (zE && (itemListSummary = this.content.getItemListSummary()) != null && itemListSummary.isValid()) {
                Intrinsics.g(textView2);
                Wm.b.a(textView2, true);
            }
            TitleDesc titleDesc3 = itemList.getTitleDesc();
            if (titleDesc3 != null && (strC = titleDesc3.c()) != null) {
                str = strC;
            }
            textView2.setText(str);
            textView2.setGravity(iN);
            x(textView2);
            Intrinsics.g(textView2);
            TitleDesc titleDesc4 = itemList.getTitleDesc();
            if (titleDesc4 != null) {
                descAttr = titleDesc4.getDescAttr();
            }
            Wm.b.d(textView2, descAttr);
            arrayList2.add(viewInflate);
        }
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            tableLayout.addView((View) it.next());
        }
        p1(tableLayout);
        if (!this.feedInfoVisible) {
            this.feedInfoVisible = true;
        }
        this.itemValidMap.put(b.ITL, Boolean.TRUE);
        E0(tableLayout, C1580b.a.ListItem.getValue());
        n.A0(this, tableLayout, null, false, 4, null);
    }

    public final void u1(View view, int socialType, Social social) {
        ImageView imageView = (ImageView) view.findViewById(2131366631);
        TextView textView = (TextView) view.findViewById(2131366630);
        if (social != null) {
            int iA = social.a(socialType);
            int iB = social.b(socialType);
            if (iA == 0 || iB == 0) {
                s50.h.e(view);
            } else {
                imageView.setBackgroundResource(iB);
                textView.setText(Social.INSTANCE.b(iA));
            }
        }
    }

    public final void v1(ViewGroup layout, Social social) {
        j jVar;
        int i;
        View viewFindViewById = layout.findViewById(2131366626);
        if (social == null) {
            if (viewFindViewById != null) {
                s50.h.e(viewFindViewById);
                return;
            }
            return;
        }
        int[] iArr = {2131366627, 2131366628, 2131366629};
        int[] iArrC = social.c(3);
        int iA = 0;
        for (int i2 = 0; i2 < 3; i2++) {
            View viewFindViewById2 = layout.findViewById(iArr[i2]);
            if (iArrC != null && (i = iArrC[i2]) != 0) {
                iA += social.a(i);
                Intrinsics.g(viewFindViewById2);
                u1(viewFindViewById2, iArrC[i2], social);
            } else if (viewFindViewById2 != null) {
                s50.h.e(viewFindViewById2);
            }
        }
        if (iA == 0) {
            if (viewFindViewById != null) {
                s50.h.e(viewFindViewById);
            }
            jVar = this;
        } else {
            Intrinsics.g(viewFindViewById);
            E0(viewFindViewById, C1580b.a.Social.getValue());
            jVar = this;
            n.A0(jVar, viewFindViewById, null, false, 4, null);
        }
        jVar.itemValidMap.put(b.SO, Boolean.valueOf(viewFindViewById != null && viewFindViewById.getVisibility() == 0));
        if (viewFindViewById != null && viewFindViewById.getVisibility() == 0 && !jVar.feedInfoVisible) {
            jVar.feedInfoVisible = true;
        }
        Boolean bool = jVar.itemValidMap.get(b.TI);
        Boolean bool2 = Boolean.TRUE;
        if (Intrinsics.e(bool, bool2) || (Intrinsics.e(jVar.itemValidMap.get(b.ITL), bool2) && Intrinsics.e(jVar.itemValidMap.get(b.ILS), Boolean.FALSE))) {
            Intrinsics.g(viewFindViewById);
            viewFindViewById.setPadding(viewFindViewById.getPaddingLeft(), 0, viewFindViewById.getPaddingRight(), viewFindViewById.getPaddingBottom());
        } else {
            Intrinsics.g(viewFindViewById);
            viewFindViewById.setPadding(viewFindViewById.getPaddingLeft(), (int) (11 * Resources.getSystem().getDisplayMetrics().density), viewFindViewById.getPaddingRight(), viewFindViewById.getPaddingBottom());
        }
    }

    public final void x1(ViewGroup layout) {
        j jVar;
        ImageTitle imageTitle;
        ImageTitle imageTitle2;
        String strA;
        TitleDesc titleDesc;
        ViewGroup viewGroup = (ViewGroup) layout.findViewById(2131364972);
        if (viewGroup == null) {
            return;
        }
        if (this.content.getImageTitle() == null || (imageTitle2 = this.content.getImageTitle()) == null || !imageTitle2.isValid()) {
            jVar = this;
            s50.h.e(viewGroup);
        } else {
            s50.h.o(viewGroup);
            TextView textView = (TextView) viewGroup.findViewById(2131364974);
            TextView textView2 = (TextView) viewGroup.findViewById(2131364973);
            ImageView imageView = (ImageView) viewGroup.findViewById(2131364313);
            ImageTitle imageTitle3 = this.content.getImageTitle();
            if (imageTitle3 != null && (titleDesc = imageTitle3.getTitleDesc()) != null) {
                textView.setText(titleDesc.d());
                Intrinsics.g(textView2);
                String strC = titleDesc.c();
                textView2.setVisibility(!(strC == null || StringsKt__StringsKt.z0(strC)) ? 0 : 8);
                textView2.setText(titleDesc.c());
                x(textView);
                x(textView2);
                Intrinsics.g(textView);
                Wm.b.d(textView, titleDesc.getTitleAttr());
                Wm.b.d(textView2, titleDesc.getDescAttr());
            }
            ImageTitle imageTitle4 = this.content.getImageTitle();
            if (imageTitle4 == null || (strA = imageTitle4.a()) == null) {
                Intrinsics.g(imageView);
                s50.h.e(imageView);
            } else {
                Intrinsics.g(imageView);
                s50.h.o(imageView);
                yK.e.u(yK.e.e(yK.c.a.f().o(), 0, 1, (Object) null), strA, imageView, (yK.d) null, 4, (Object) null);
            }
            E0(viewGroup, C1580b.a.ImageTitle.getValue());
            jVar = this;
            n.A0(jVar, viewGroup, null, false, 4, null);
            jVar.itemValidMap.put(b.IMT, Boolean.TRUE);
        }
        if (jVar.feedInfoVisible || (imageTitle = jVar.content.getImageTitle()) == null || !imageTitle.isValid()) {
            return;
        }
        jVar.feedInfoVisible = true;
    }

    public final void y1(ViewGroup root, Header header) {
        ViewGroup viewGroup = (ViewGroup) root.findViewById(2131364995);
        TextView textView = (TextView) root.findViewById(2131365001);
        ImageView imageView = (ImageView) root.findViewById(2131364996);
        this.itemValidMap.put(b.HD, Boolean.valueOf(header != null ? header.f() : false));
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

    @Override // com.kakao.talk.bubble.leverage.view.content.n
    public Link z() {
        return this.content.getLink();
    }

    public final void z1(LinearLayout container) {
        if (e0()) {
            container.getLayoutParams().width = getContext().getResources().getConfiguration().orientation == 1 ? -1 : r50.i.a.i(getContext()) - ((int) (53 * Resources.getSystem().getDisplayMetrics().density));
        }
    }
}
