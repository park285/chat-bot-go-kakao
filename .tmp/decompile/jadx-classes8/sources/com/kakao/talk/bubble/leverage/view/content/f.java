package com.kakao.talk.bubble.leverage.view.content;

import Ry0.C1108g;
import an.C1580b;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.C;
import androidx.recyclerview.widget.RecyclerView;
import com.kakao.talk.application.App;
import com.kakao.talk.bubble.leverage.model.Content;
import com.kakao.talk.bubble.leverage.model.LeverageAttachment;
import com.kakao.talk.bubble.leverage.model.content.CarouselContent;
import com.kakao.talk.bubble.leverage.view.content.CarouselCardRecyclerLayoutManager;
import com.kakao.talk.widget.ProfileView;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ry0.C2730t;
import v0.w;

/* JADX INFO: compiled from: CarouselViewItem.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\b\u0007\u0018\u0000 02\u00020\u0001:\u00011B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\"\u0010\u0017\u001a\u00020\u00108\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\"\u0010\u001f\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR$\u0010'\u001a\u0004\u0018\u00010 8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u0018\u0010+\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010/\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.¨\u00062"}, d2 = {"Lcom/kakao/talk/bubble/leverage/view/content/f;", "Lcom/kakao/talk/bubble/leverage/view/content/n;", "Landroid/content/Context;", "context", "Lcom/kakao/talk/bubble/leverage/model/LeverageAttachment;", "leverageAttachment", "<init>", "(Landroid/content/Context;Lcom/kakao/talk/bubble/leverage/model/LeverageAttachment;)V", "Landroid/view/ViewGroup;", "layout", "", "r", "(Landroid/view/ViewGroup;)V", "V0", "d1", "()V", "Landroidx/recyclerview/widget/RecyclerView;", "s", "Landroidx/recyclerview/widget/RecyclerView;", "g1", "()Landroidx/recyclerview/widget/RecyclerView;", "i1", "(Landroidx/recyclerview/widget/RecyclerView;)V", "recycler", "Lcom/kakao/talk/bubble/leverage/model/content/CarouselContent;", "t", "Lcom/kakao/talk/bubble/leverage/model/content/CarouselContent;", "e1", "()Lcom/kakao/talk/bubble/leverage/model/content/CarouselContent;", "setCarouselContent", "(Lcom/kakao/talk/bubble/leverage/model/content/CarouselContent;)V", "carouselContent", "Lcom/kakao/talk/widget/ProfileView;", "u", "Lcom/kakao/talk/widget/ProfileView;", "f1", "()Lcom/kakao/talk/widget/ProfileView;", "h1", "(Lcom/kakao/talk/widget/ProfileView;)V", "profileView", "Landroidx/recyclerview/widget/C;", "v", "Landroidx/recyclerview/widget/C;", "snapHelper", "", "w", "I", "sentLogPosition", "x", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class f extends n {
    public static int A;
    public static float B;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int y = 8;
    public static final w<Integer> z = new w<>(0, 1, (DefaultConstructorMarker) null);

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public RecyclerView recycler;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public CarouselContent carouselContent;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public ProfileView profileView;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public C snapHelper;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public int sentLogPosition;

    /* JADX INFO: renamed from: com.kakao.talk.bubble.leverage.view.content.f$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: CarouselViewItem.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\t¢\u0006\u0004\b\f\u0010\u0003J\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\r0\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0016\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0018\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/kakao/talk/bubble/leverage/view/content/f$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "d", "(Landroid/content/Context;)Z", "", "e", "(Landroid/content/Context;)V", "a", "", "c", "(Landroid/content/Context;)I", "", "b", "(Landroid/content/Context;)F", "Lv0/w;", "viewHeightCache", "Lv0/w;", "displayLongPixels", "I", "displayDensity", "F", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a() {
            f.z.c();
        }

        public final float b(Context context) {
            return context.getResources().getDisplayMetrics().density;
        }

        public final int c(Context context) {
            return Math.max(context.getResources().getDisplayMetrics().widthPixels, context.getResources().getDisplayMetrics().heightPixels);
        }

        public final boolean d(Context context) {
            Intrinsics.j(context, "context");
            int iC = c(context);
            float fB = b(context);
            if (f.A != iC || f.B != fB) {
                int unused = f.A;
                float unused2 = f.B;
            }
            return f.A == iC && f.B == fB;
        }

        public final void e(Context context) {
            Intrinsics.j(context, "context");
            f.A = c(context);
            f.B = b(context);
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: CarouselViewItem.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/kakao/talk/bubble/leverage/view/content/f$b", "Lcom/kakao/talk/bubble/leverage/view/content/CarouselCardRecyclerLayoutManager$a;", "", "height", "", "a", "(I)V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b implements CarouselCardRecyclerLayoutManager.a {
        public b() {
        }

        @Override // com.kakao.talk.bubble.leverage.view.content.CarouselCardRecyclerLayoutManager.a
        public void a(int height) {
            com.kakao.talk.db.model.chatlog.c chatLog = f.this.getChatLog();
            if (chatLog != null) {
                f.INSTANCE.e(f.this.getContext());
                f.z.b(chatLog.getId(), Integer.valueOf(height));
            }
            RecyclerView.h adapter = f.this.g1().getAdapter();
            Intrinsics.h(adapter, "null cannot be cast to non-null type com.kakao.talk.bubble.leverage.view.content.CarouselCardRecyclerAdapter");
            if (((Ym.b) adapter).getMaxHeight() != height) {
                RecyclerView.h adapter2 = f.this.g1().getAdapter();
                Intrinsics.h(adapter2, "null cannot be cast to non-null type com.kakao.talk.bubble.leverage.view.content.CarouselCardRecyclerAdapter");
                ((Ym.b) adapter2).x(height);
                RecyclerView.h adapter3 = f.this.g1().getAdapter();
                if (adapter3 != null) {
                    adapter3.notifyDataSetChanged();
                }
            }
        }
    }

    /* JADX INFO: compiled from: CarouselViewItem.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J'\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"com/kakao/talk/bubble/leverage/view/content/f$c", "Landroidx/recyclerview/widget/RecyclerView$u;", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "", "dx", "dy", "", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", "newState", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c extends RecyclerView.u {
        public final /* synthetic */ CarouselCardRecyclerLayoutManager D;

        public c(CarouselCardRecyclerLayoutManager carouselCardRecyclerLayoutManager) {
            this.D = carouselCardRecyclerLayoutManager;
        }

        public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
            Intrinsics.j(recyclerView, "recyclerView");
            super.onScrollStateChanged(recyclerView, newState);
            if (newState == 0) {
                com.kakao.talk.db.model.chatlog.c chatLog = f.this.getChatLog();
                Intrinsics.h(chatLog, "null cannot be cast to non-null type com.kakao.talk.db.model.chatlog.LeverageChatLog");
                ((com.kakao.talk.db.model.chatlog.h) chatLog).D2(this.D.findFirstCompletelyVisibleItemPosition());
                if (r50.i.a.r(App.I.a())) {
                    com.kakao.talk.db.model.chatlog.c chatLog2 = f.this.getChatLog();
                    Intrinsics.h(chatLog2, "null cannot be cast to non-null type com.kakao.talk.db.model.chatlog.LeverageChatLog");
                    ((com.kakao.talk.db.model.chatlog.h) chatLog2).D2(this.D.findFirstVisibleItemPosition());
                }
                com.kakao.talk.db.model.chatlog.c chatLog3 = f.this.getChatLog();
                Intrinsics.h(chatLog3, "null cannot be cast to non-null type com.kakao.talk.db.model.chatlog.LeverageChatLog");
                ((com.kakao.talk.db.model.chatlog.h) chatLog3).getLastShowItemIndex();
                f.this.g1().canScrollHorizontally(1);
            }
            com.kakao.talk.db.model.chatlog.c chatLog4 = f.this.getChatLog();
            Intrinsics.h(chatLog4, "null cannot be cast to non-null type com.kakao.talk.db.model.chatlog.LeverageChatLog");
            int lastShowItemIndex = ((com.kakao.talk.db.model.chatlog.h) chatLog4).getLastShowItemIndex();
            if (newState != 0 || lastShowItemIndex == f.this.sentLogPosition || lastShowItemIndex == -1) {
                return;
            }
            f fVar = f.this;
            com.kakao.talk.db.model.chatlog.c chatLog5 = fVar.getChatLog();
            Intrinsics.h(chatLog5, "null cannot be cast to non-null type com.kakao.talk.db.model.chatlog.LeverageChatLog");
            fVar.sentLogPosition = ((com.kakao.talk.db.model.chatlog.h) chatLog5).getLastShowItemIndex();
            C1580b c1580b = C1580b.a;
            C2730t c2730tC = f.this.C();
            com.kakao.talk.db.model.chatlog.c chatLog6 = f.this.getChatLog();
            c1580b.d(c2730tC, chatLog6 != null ? chatLog6.getId() : 0L, f.this.B().getValue(), f.this.getLeverageInfo(), f.this.sentLogPosition + 1);
            if (!f.this.getCarouselContent().u() || f.this.g1().canScrollHorizontally(1)) {
                return;
            }
            C2730t c2730tC2 = f.this.C();
            com.kakao.talk.db.model.chatlog.c chatLog7 = f.this.getChatLog();
            c1580b.d(c2730tC2, chatLog7 != null ? chatLog7.getId() : 0L, f.this.B().getValue(), f.this.getLeverageInfo(), f.this.sentLogPosition + 2);
        }

        public void onScrolled(RecyclerView recyclerView, int dx, int dy) {
            Intrinsics.j(recyclerView, "recyclerView");
            super.onScrolled(recyclerView, dx, dy);
            ProfileView profileView = f.this.getProfileView();
            if (profileView != null) {
                profileView.setAlpha(recyclerView.computeHorizontalScrollOffset() <= 100 ? Math.max(0.0f, (100 - recyclerView.computeHorizontalScrollOffset()) / 100.0f) : 0.0f);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(Context context, LeverageAttachment leverageAttachment) {
        super(context, leverageAttachment.getLeverageInfo());
        Intrinsics.j(context, "context");
        Intrinsics.j(leverageAttachment, "leverageAttachment");
        Content content = leverageAttachment.getContent();
        Intrinsics.h(content, "null cannot be cast to non-null type com.kakao.talk.bubble.leverage.model.content.CarouselContent");
        this.carouselContent = (CarouselContent) content;
    }

    @Override // com.kakao.talk.bubble.leverage.view.content.n
    public void V0(ViewGroup layout) {
        Intrinsics.j(layout, "layout");
        i1((RecyclerView) layout.findViewById(2131364964));
        d1();
    }

    public final void d1() {
        int i;
        int iIntValue;
        RecyclerView.h adapter = g1().getAdapter();
        Ym.b bVar = adapter instanceof Ym.b ? (Ym.b) adapter : null;
        if (bVar == null) {
            CarouselCardRecyclerLayoutManager carouselCardRecyclerLayoutManager = new CarouselCardRecyclerLayoutManager(getContext());
            carouselCardRecyclerLayoutManager.setOrientation(0);
            com.kakao.talk.db.model.chatlog.c chatLog = getChatLog();
            if (chatLog != null) {
                Companion companion = INSTANCE;
                if (companion.d(getContext())) {
                    iIntValue = ((Number) z.g(chatLog.getId(), 0)).intValue();
                    chatLog.getId();
                } else {
                    if (z.o() > 0) {
                        companion.a();
                    }
                    iIntValue = 0;
                }
                i = iIntValue;
            } else {
                i = 0;
            }
            carouselCardRecyclerLayoutManager.o(i);
            g1().setLayoutManager(carouselCardRecyclerLayoutManager);
            g1().setItemViewCacheSize(10);
            Ym.b bVar2 = new Ym.b(getContext(), C(), getChatLog(), getLeverageInfo(), this.carouselContent, getImageHttpWorker(), i);
            g1().setAdapter(bVar2);
            RecyclerView recyclerViewG1 = g1();
            com.kakao.talk.db.model.chatlog.c chatLog2 = getChatLog();
            Intrinsics.h(chatLog2, "null cannot be cast to non-null type com.kakao.talk.db.model.chatlog.LeverageChatLog");
            recyclerViewG1.scrollToPosition(((com.kakao.talk.db.model.chatlog.h) chatLog2).getLastShowItemIndex());
            g1().addItemDecoration(new a(getContext(), this.carouselContent.u()));
            g1().setPadding(a.INSTANCE.a(getContext()), 0, 0, 0);
            carouselCardRecyclerLayoutManager.p(new b());
            g1().addOnScrollListener(new c(carouselCardRecyclerLayoutManager));
            bVar = bVar2;
        }
        bVar.A(getRecyclerItem());
        if (r50.i.a.r(App.I.a()) && g00.h.a.b(getContext())) {
            com.kakao.talk.db.model.chatlog.c chatLog3 = getChatLog();
            Intrinsics.h(chatLog3, "null cannot be cast to non-null type com.kakao.talk.db.model.chatlog.LeverageChatLog");
            int lastShowItemIndex = ((com.kakao.talk.db.model.chatlog.h) chatLog3).getLastShowItemIndex();
            if (lastShowItemIndex > 0) {
                g1().smoothScrollToPosition(lastShowItemIndex);
                com.kakao.talk.db.model.chatlog.c chatLog4 = getChatLog();
                Intrinsics.h(chatLog4, "null cannot be cast to non-null type com.kakao.talk.db.model.chatlog.LeverageChatLog");
                ((com.kakao.talk.db.model.chatlog.h) chatLog4).getLastShowItemIndex();
            }
        }
        Object tag = g1().getTag(2131366363);
        String str = tag instanceof String ? (String) tag : null;
        if (str == null) {
            str = "";
        }
        if (!Intrinsics.e(str, getSearchKeyword())) {
            bVar.notifyDataSetChanged();
        }
        g1().setTag(2131366363, getSearchKeyword());
        if (this.snapHelper == null && g1().getOnFlingListener() == null) {
            C1108g c1108g = new C1108g();
            this.snapHelper = c1108g;
            c1108g.b(g1());
        }
    }

    /* JADX INFO: renamed from: e1, reason: from getter */
    public final CarouselContent getCarouselContent() {
        return this.carouselContent;
    }

    /* JADX INFO: renamed from: f1, reason: from getter */
    public final ProfileView getProfileView() {
        return this.profileView;
    }

    public final RecyclerView g1() {
        RecyclerView recyclerView = this.recycler;
        if (recyclerView != null) {
            return recyclerView;
        }
        Intrinsics.B("recycler");
        return null;
    }

    public final void h1(ProfileView profileView) {
        this.profileView = profileView;
    }

    public final void i1(RecyclerView recyclerView) {
        Intrinsics.j(recyclerView, "<set-?>");
        this.recycler = recyclerView;
    }

    @Override // com.kakao.talk.bubble.leverage.view.content.n
    public void r(ViewGroup layout) {
        Intrinsics.j(layout, "layout");
        View viewInflate = getInflater().inflate(2131558873, layout, false);
        if (viewInflate != null) {
            layout.addView(viewInflate);
        }
    }
}
