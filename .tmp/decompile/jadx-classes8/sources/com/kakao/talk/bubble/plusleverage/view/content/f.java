package com.kakao.talk.bubble.plusleverage.view.content;

import EU.C;
import Ry0.C2528g;
import an.C1582d;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.C;
import androidx.recyclerview.widget.RecyclerView;
import com.kakao.talk.application.App;
import com.kakao.talk.bubble.plusleverage.model.PlusContent;
import com.kakao.talk.bubble.plusleverage.model.PlusLeverageAttachment;
import com.kakao.talk.bubble.plusleverage.model.component.PlusVideo;
import com.kakao.talk.bubble.plusleverage.model.content.PlusCarouselContent;
import com.kakao.talk.bubble.plusleverage.model.content.PlusFeedContent;
import com.kakao.talk.bubble.plusleverage.view.content.PlusCarouselCardRecyclerLayoutManager;
import com.kakao.talk.core.ui.widget.dialog.b;
import com.kakao.talk.plusfriend.video.view.PlusFriendPlayerNetworkAlertView;
import com.kakao.talk.widget.ProfileView;
import com.kakao.tv.player.model.enums.KakaoTVEnums;
import com.kakao.tv.player.view.KakaoTVPlayerView;
import eA.D;
import eA.I;
import jn.C2831b;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.greenrobot.eventbus.ThreadMode;
import ry0.C2730t;
import v0.w;

/* JADX INFO: compiled from: PlusCarouselViewItem.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0007\u0018\u0000 :2\u00020\u0001:\u0001;B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\rH\u0007¢\u0006\u0004\b\u000b\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0013\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0016\u0010\u0015R\"\u0010\u001e\u001a\u00020\u00178\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010&\u001a\u00020\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R$\u0010.\u001a\u0004\u0018\u00010'8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u0018\u00101\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u00100R\u0016\u00105\u001a\u0002028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0016\u00109\u001a\u0002068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108¨\u0006<"}, d2 = {"Lcom/kakao/talk/bubble/plusleverage/view/content/f;", "Lcom/kakao/talk/bubble/plusleverage/view/content/n;", "Landroid/content/Context;", "context", "Lcom/kakao/talk/bubble/plusleverage/model/PlusLeverageAttachment;", "leverageAttachment", "<init>", "(Landroid/content/Context;Lcom/kakao/talk/bubble/plusleverage/model/PlusLeverageAttachment;)V", "LeA/D;", "event", "", "onEvent", "(LeA/D;)V", "LeA/I;", "(LeA/I;)V", "Landroid/view/ViewGroup;", "layout", "y", "(Landroid/view/ViewGroup;)V", "p1", "B1", "()V", "z1", "Landroidx/recyclerview/widget/RecyclerView;", "v", "Landroidx/recyclerview/widget/RecyclerView;", "D1", "()Landroidx/recyclerview/widget/RecyclerView;", "F1", "(Landroidx/recyclerview/widget/RecyclerView;)V", "recycler", "Lcom/kakao/talk/bubble/plusleverage/model/content/PlusCarouselContent;", "w", "Lcom/kakao/talk/bubble/plusleverage/model/content/PlusCarouselContent;", "getCarouselContent", "()Lcom/kakao/talk/bubble/plusleverage/model/content/PlusCarouselContent;", "setCarouselContent", "(Lcom/kakao/talk/bubble/plusleverage/model/content/PlusCarouselContent;)V", "carouselContent", "Lcom/kakao/talk/widget/ProfileView;", "x", "Lcom/kakao/talk/widget/ProfileView;", "C1", "()Lcom/kakao/talk/widget/ProfileView;", "E1", "(Lcom/kakao/talk/widget/ProfileView;)V", "profileView", "Landroidx/recyclerview/widget/C;", "Landroidx/recyclerview/widget/C;", "snapHelper", "", "z", "I", "sentLogPosition", "", "A", "Z", "isVideoMute", "B", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class f extends n {

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int C = 8;
    public static final w<Integer> D = new w<>(0, 1, (DefaultConstructorMarker) null);
    public static int E;
    public static float F;

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    public boolean isVideoMute;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public RecyclerView recycler;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public PlusCarouselContent carouselContent;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public ProfileView profileView;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    public C snapHelper;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    public int sentLogPosition;

    /* JADX INFO: renamed from: com.kakao.talk.bubble.plusleverage.view.content.f$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: PlusCarouselViewItem.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\t¢\u0006\u0004\b\f\u0010\u0003J\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\r0\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0016\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0018\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/kakao/talk/bubble/plusleverage/view/content/f$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "d", "(Landroid/content/Context;)Z", "", "e", "(Landroid/content/Context;)V", "a", "", "c", "(Landroid/content/Context;)I", "", "b", "(Landroid/content/Context;)F", "Lv0/w;", "viewHeightCache", "Lv0/w;", "displayLongPixels", "I", "displayDensity", "F", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a() {
            f.D.c();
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
            if (f.E != iC || f.F != fB) {
                int unused = f.E;
                float unused2 = f.F;
            }
            return f.E == iC && f.F == fB;
        }

        public final void e(Context context) {
            Intrinsics.j(context, "context");
            f.E = c(context);
            f.F = b(context);
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: PlusCarouselViewItem.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/kakao/talk/bubble/plusleverage/view/content/f$b", "Lcom/kakao/talk/bubble/plusleverage/view/content/PlusCarouselCardRecyclerLayoutManager$a;", "", "height", "", "a", "(I)V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b implements PlusCarouselCardRecyclerLayoutManager.a {
        public b() {
        }

        @Override // com.kakao.talk.bubble.plusleverage.view.content.PlusCarouselCardRecyclerLayoutManager.a
        public void a(int height) {
            com.kakao.talk.db.model.chatlog.c chatLog = f.this.getChatLog();
            if (chatLog != null) {
                f.INSTANCE.e(f.this.getContext());
                f.D.b(chatLog.getId(), Integer.valueOf(height));
            }
            RecyclerView.h adapter = f.this.D1().getAdapter();
            Intrinsics.h(adapter, "null cannot be cast to non-null type com.kakao.talk.bubble.plusleverage.view.content.PlusCarouselCardRecyclerAdapter");
            if (((C2831b) adapter).getMaxHeight() != height) {
                RecyclerView.h adapter2 = f.this.D1().getAdapter();
                Intrinsics.h(adapter2, "null cannot be cast to non-null type com.kakao.talk.bubble.plusleverage.view.content.PlusCarouselCardRecyclerAdapter");
                ((C2831b) adapter2).x(height);
                RecyclerView.h adapter3 = f.this.D1().getAdapter();
                if (adapter3 != null) {
                    adapter3.notifyDataSetChanged();
                }
            }
        }
    }

    /* JADX INFO: compiled from: PlusCarouselViewItem.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J'\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"com/kakao/talk/bubble/plusleverage/view/content/f$c", "Landroidx/recyclerview/widget/RecyclerView$u;", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "", "dx", "dy", "", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", "newState", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c extends RecyclerView.u {
        public final /* synthetic */ PlusCarouselCardRecyclerLayoutManager D;

        public c(PlusCarouselCardRecyclerLayoutManager plusCarouselCardRecyclerLayoutManager) {
            this.D = plusCarouselCardRecyclerLayoutManager;
        }

        public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
            Intrinsics.j(recyclerView, "recyclerView");
            super.onScrollStateChanged(recyclerView, newState);
            if (newState == 0) {
                com.kakao.talk.db.model.chatlog.c chatLog = f.this.getChatLog();
                Intrinsics.h(chatLog, "null cannot be cast to non-null type com.kakao.talk.db.model.chatlog.PlusLeverageChatLog");
                ((com.kakao.talk.db.model.chatlog.q) chatLog).A2(this.D.findFirstCompletelyVisibleItemPosition());
                if (r50.i.a.r(App.I.a())) {
                    com.kakao.talk.db.model.chatlog.c chatLog2 = f.this.getChatLog();
                    Intrinsics.h(chatLog2, "null cannot be cast to non-null type com.kakao.talk.db.model.chatlog.PlusLeverageChatLog");
                    ((com.kakao.talk.db.model.chatlog.q) chatLog2).A2(this.D.findFirstVisibleItemPosition());
                }
                com.kakao.talk.db.model.chatlog.c chatLog3 = f.this.getChatLog();
                Intrinsics.h(chatLog3, "null cannot be cast to non-null type com.kakao.talk.db.model.chatlog.PlusLeverageChatLog");
                ((com.kakao.talk.db.model.chatlog.q) chatLog3).getLastShowItemIndex();
                if (!g00.h.a.b(f.this.getContext())) {
                    f.this.z1();
                }
            }
            com.kakao.talk.db.model.chatlog.c chatLog4 = f.this.getChatLog();
            Intrinsics.h(chatLog4, "null cannot be cast to non-null type com.kakao.talk.db.model.chatlog.PlusLeverageChatLog");
            int lastShowItemIndex = ((com.kakao.talk.db.model.chatlog.q) chatLog4).getLastShowItemIndex();
            if (newState != 0 || lastShowItemIndex == f.this.sentLogPosition || lastShowItemIndex == -1) {
                return;
            }
            f fVar = f.this;
            com.kakao.talk.db.model.chatlog.c chatLog5 = fVar.getChatLog();
            Intrinsics.h(chatLog5, "null cannot be cast to non-null type com.kakao.talk.db.model.chatlog.PlusLeverageChatLog");
            fVar.sentLogPosition = ((com.kakao.talk.db.model.chatlog.q) chatLog5).getLastShowItemIndex();
            C1582d c1582d = C1582d.a;
            C2730t c2730tJ = f.this.J();
            com.kakao.talk.db.model.chatlog.c chatLog6 = f.this.getChatLog();
            c1582d.d(c2730tJ, chatLog6 != null ? chatLog6.getId() : 0L, f.this.I().getValue(), f.this.getLeverageInfo(), f.this.sentLogPosition + 1);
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
    public f(Context context, PlusLeverageAttachment plusLeverageAttachment) {
        super(context, plusLeverageAttachment.getLeverageInfo());
        Intrinsics.j(context, "context");
        Intrinsics.j(plusLeverageAttachment, "leverageAttachment");
        PlusContent content = plusLeverageAttachment.getContent();
        Intrinsics.h(content, "null cannot be cast to non-null type com.kakao.talk.bubble.plusleverage.model.content.PlusCarouselContent");
        this.carouselContent = (PlusCarouselContent) content;
        this.isVideoMute = true;
    }

    public static final void A1(f fVar, KakaoTVPlayerView kakaoTVPlayerView, ImageView imageView, View view) {
        if (L00.p.a.c(fVar.getContext()) && kakaoTVPlayerView.h2()) {
            b.a.U(b.Companion.d(com.kakao.talk.core.ui.widget.dialog.b.INSTANCE, fVar.getContext(), null, 2, null).E(2132021286), 2132017165, null, 2, null).o(false).k0();
            return;
        }
        C.g gVar = C.g.a;
        com.kakao.talk.db.model.chatlog.c chatLog = fVar.getChatLog();
        Intrinsics.h(chatLog, "null cannot be cast to non-null type com.kakao.talk.db.model.chatlog.PlusLeverageChatLog");
        gVar.h(((com.kakao.talk.db.model.chatlog.q) chatLog).getUserId(), kakaoTVPlayerView.h2(), fVar.getLeverageInfo().getServiceId(), fVar.getLeverageInfo().getDocId(), fVar.getLeverageInfo().p());
        boolean z = !kakaoTVPlayerView.h2();
        imageView.setSelected(z);
        Tp.a.a.b(new D(44, Boolean.valueOf(z)));
        kakaoTVPlayerView.f4(z, true);
    }

    public final void B1() {
        int i;
        int iIntValue;
        RecyclerView.h adapter = D1().getAdapter();
        C2831b c2831b = adapter instanceof C2831b ? (C2831b) adapter : null;
        if (c2831b == null) {
            PlusCarouselCardRecyclerLayoutManager plusCarouselCardRecyclerLayoutManager = new PlusCarouselCardRecyclerLayoutManager(getContext());
            plusCarouselCardRecyclerLayoutManager.setOrientation(0);
            com.kakao.talk.db.model.chatlog.c chatLog = getChatLog();
            if (chatLog != null) {
                Companion companion = INSTANCE;
                if (companion.d(getContext())) {
                    iIntValue = ((Number) D.g(chatLog.getId(), 0)).intValue();
                    chatLog.getId();
                } else {
                    if (D.o() > 0) {
                        companion.a();
                    }
                    iIntValue = 0;
                }
                i = iIntValue;
            } else {
                i = 0;
            }
            plusCarouselCardRecyclerLayoutManager.o(i);
            D1().setLayoutManager(plusCarouselCardRecyclerLayoutManager);
            D1().setItemViewCacheSize(10);
            C2831b c2831b2 = new C2831b(getContext(), J(), getChatLog(), getLeverageInfo(), this.carouselContent, getImageHttpWorker(), i);
            D1().setAdapter(c2831b2);
            RecyclerView recyclerViewD1 = D1();
            com.kakao.talk.db.model.chatlog.c chatLog2 = getChatLog();
            Intrinsics.h(chatLog2, "null cannot be cast to non-null type com.kakao.talk.db.model.chatlog.PlusLeverageChatLog");
            recyclerViewD1.scrollToPosition(((com.kakao.talk.db.model.chatlog.q) chatLog2).getLastShowItemIndex());
            D1().addItemDecoration(new a(getContext(), this.carouselContent.u()));
            D1().setPadding(a.INSTANCE.a(getContext()), 0, 0, 0);
            plusCarouselCardRecyclerLayoutManager.p(new b());
            D1().addOnScrollListener(new c(plusCarouselCardRecyclerLayoutManager));
            c2831b = c2831b2;
        }
        c2831b.A(getRecyclerItem());
        if (r50.i.a.r(App.I.a()) && g00.h.a.b(getContext())) {
            com.kakao.talk.db.model.chatlog.c chatLog3 = getChatLog();
            Intrinsics.h(chatLog3, "null cannot be cast to non-null type com.kakao.talk.db.model.chatlog.PlusLeverageChatLog");
            int lastShowItemIndex = ((com.kakao.talk.db.model.chatlog.q) chatLog3).getLastShowItemIndex();
            if (lastShowItemIndex > 0) {
                D1().smoothScrollToPosition(lastShowItemIndex);
                com.kakao.talk.db.model.chatlog.c chatLog4 = getChatLog();
                Intrinsics.h(chatLog4, "null cannot be cast to non-null type com.kakao.talk.db.model.chatlog.PlusLeverageChatLog");
                ((com.kakao.talk.db.model.chatlog.q) chatLog4).getLastShowItemIndex();
            }
        }
        Object tag = D1().getTag(2131366363);
        String str = tag instanceof String ? (String) tag : null;
        if (str == null) {
            str = "";
        }
        if (!Intrinsics.e(str, getSearchKeyword())) {
            c2831b.notifyDataSetChanged();
        }
        D1().setTag(2131366363, getSearchKeyword());
        if (this.snapHelper == null && D1().getOnFlingListener() == null) {
            C2528g c2528g = new C2528g();
            this.snapHelper = c2528g;
            c2528g.b(D1());
        }
    }

    /* JADX INFO: renamed from: C1, reason: from getter */
    public final ProfileView getProfileView() {
        return this.profileView;
    }

    public final RecyclerView D1() {
        RecyclerView recyclerView = this.recycler;
        if (recyclerView != null) {
            return recyclerView;
        }
        Intrinsics.B("recycler");
        return null;
    }

    public final void E1(ProfileView profileView) {
        this.profileView = profileView;
    }

    public final void F1(RecyclerView recyclerView) {
        Intrinsics.j(recyclerView, "<set-?>");
        this.recycler = recyclerView;
    }

    @tA0.l(threadMode = ThreadMode.MAIN)
    public final void onEvent(D event) {
        KakaoTVPlayerView kakaoTVPlayerViewFindViewById;
        ImageView imageView;
        Intrinsics.j(event, "event");
        if (event.getType() == 44) {
            this.isVideoMute = !Intrinsics.e(event.getAny() instanceof Boolean ? (Boolean) r7 : null, Boolean.FALSE);
            RecyclerView.p layoutManager = D1().getLayoutManager();
            if (layoutManager == null) {
                return;
            }
            int itemCount = layoutManager.getItemCount();
            for (int i = 0; i < itemCount; i++) {
                RecyclerView.F fFindViewHolderForAdapterPosition = D1().findViewHolderForAdapterPosition(i);
                com.kakao.talk.bubble.plusleverage.view.content.c cVar = fFindViewHolderForAdapterPosition instanceof com.kakao.talk.bubble.plusleverage.view.content.c ? (com.kakao.talk.bubble.plusleverage.view.content.c) fFindViewHolderForAdapterPosition : null;
                if (cVar != null && (kakaoTVPlayerViewFindViewById = ((RecyclerView.F) cVar).itemView.findViewById(2131364603)) != null && (imageView = (ImageView) ((RecyclerView.F) cVar).itemView.findViewById(2131362446)) != null) {
                    kakaoTVPlayerViewFindViewById.f4(this.isVideoMute, true);
                    imageView.setSelected(this.isVideoMute);
                }
            }
        }
    }

    @Override // com.kakao.talk.bubble.plusleverage.view.content.n
    public void p1(ViewGroup layout) {
        Intrinsics.j(layout, "layout");
        F1((RecyclerView) layout.findViewById(2131364964));
        B1();
    }

    @Override // com.kakao.talk.bubble.plusleverage.view.content.n
    public void y(ViewGroup layout) {
        Intrinsics.j(layout, "layout");
        View viewInflate = getInflater().inflate(2131558917, layout, false);
        if (viewInflate != null) {
            layout.addView(viewInflate);
        }
        Tp.a.i(this);
    }

    public final void z1() {
        final KakaoTVPlayerView kakaoTVPlayerViewFindViewById;
        final ImageView imageView;
        ImageView imageView2;
        ImageView imageView3;
        ConstraintLayout constraintLayoutFindViewById;
        PlusVideo video;
        RecyclerView.p layoutManager = D1().getLayoutManager();
        if (layoutManager == null) {
            return;
        }
        com.kakao.talk.db.model.chatlog.c chatLog = getChatLog();
        Intrinsics.h(chatLog, "null cannot be cast to non-null type com.kakao.talk.db.model.chatlog.PlusLeverageChatLog");
        int lastShowItemIndex = ((com.kakao.talk.db.model.chatlog.q) chatLog).getLastShowItemIndex();
        int itemCount = layoutManager.getItemCount();
        for (int i = 0; i < itemCount; i++) {
            RecyclerView.F fFindViewHolderForAdapterPosition = D1().findViewHolderForAdapterPosition(i);
            com.kakao.talk.bubble.plusleverage.view.content.c cVar = fFindViewHolderForAdapterPosition instanceof com.kakao.talk.bubble.plusleverage.view.content.c ? (com.kakao.talk.bubble.plusleverage.view.content.c) fFindViewHolderForAdapterPosition : null;
            if (cVar != null && (kakaoTVPlayerViewFindViewById = ((RecyclerView.F) cVar).itemView.findViewById(2131364603)) != null && (imageView = (ImageView) ((RecyclerView.F) cVar).itemView.findViewById(2131362446)) != null && (imageView2 = (ImageView) ((RecyclerView.F) cVar).itemView.findViewById(2131362455)) != null && (imageView3 = (ImageView) ((RecyclerView.F) cVar).itemView.findViewById(2131364575)) != null && (constraintLayoutFindViewById = ((RecyclerView.F) cVar).itemView.findViewById(2131364576)) != null) {
                imageView.setOnClickListener(new View.OnClickListener() { // from class: jn.c
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        com.kakao.talk.bubble.plusleverage.view.content.f.A1(this.C, kakaoTVPlayerViewFindViewById, imageView, view);
                    }
                });
                if (i == lastShowItemIndex) {
                    PlusContent plusContentQ0 = cVar.q0();
                    PlusFeedContent plusFeedContent = plusContentQ0 instanceof PlusFeedContent ? (PlusFeedContent) plusContentQ0 : null;
                    if (plusFeedContent != null && (video = plusFeedContent.getVideo()) != null) {
                        if (!kakaoTVPlayerViewFindViewById.n2()) {
                            C.g gVar = C.g.a;
                            com.kakao.talk.db.model.chatlog.c chatLog2 = getChatLog();
                            Intrinsics.h(chatLog2, "null cannot be cast to non-null type com.kakao.talk.db.model.chatlog.PlusLeverageChatLog");
                            gVar.g(((com.kakao.talk.db.model.chatlog.q) chatLog2).getUserId(), Intrinsics.e(video.getLive(), Boolean.TRUE), HU.f.a.g3(), false, getLeverageInfo().getServiceId(), getLeverageInfo().getDocId(), getLeverageInfo().p());
                        }
                        if (HU.f.a.g3() && !kakaoTVPlayerViewFindViewById.n2()) {
                            if (kakaoTVPlayerViewFindViewById.getHasPlayer() && FU.j.b(kakaoTVPlayerViewFindViewById)) {
                                kakaoTVPlayerViewFindViewById.start();
                            } else {
                                FU.j.g(kakaoTVPlayerViewFindViewById, cM.o.a.l(), Intrinsics.e(video.getLive(), Boolean.TRUE) ? 0 : 2, "talkch_ad_chatbubble", false, false, (KakaoTVEnums.CompletionMode) null, 56, (Object) null);
                                FU.j.e(kakaoTVPlayerViewFindViewById, video.f(), this.isVideoMute);
                            }
                            if (video.j()) {
                                kakaoTVPlayerViewFindViewById.setResizeMode(4);
                            } else {
                                kakaoTVPlayerViewFindViewById.setResizeMode(0);
                            }
                        }
                    }
                } else if (kakaoTVPlayerViewFindViewById.getHasPlayer()) {
                    KakaoTVPlayerView.K3(kakaoTVPlayerViewFindViewById, false, 1, (Object) null);
                    constraintLayoutFindViewById.setAlpha(1.0f);
                    s50.h.o(constraintLayoutFindViewById);
                    imageView3.setAlpha(1.0f);
                    s50.h.o(imageView3);
                    s50.h.e(imageView);
                    s50.h.o(imageView2);
                }
                imageView.setSelected(this.isVideoMute);
            }
        }
    }

    @tA0.l(threadMode = ThreadMode.MAIN)
    public final void onEvent(I event) {
        RecyclerView.p layoutManager;
        ImageView imageView;
        ImageView imageView2;
        PlusFriendPlayerNetworkAlertView plusFriendPlayerNetworkAlertViewFindViewById;
        Intrinsics.j(event, "event");
        if (Intrinsics.e(getContext(), com.kakao.talk.activity.b.d.a().g()) && event.getType() == 2 && (layoutManager = D1().getLayoutManager()) != null) {
            boolean zG3 = HU.f.a.g3();
            int itemCount = layoutManager.getItemCount();
            for (int i = 0; i < itemCount; i++) {
                View viewFindViewByPosition = layoutManager.findViewByPosition(i);
                if (viewFindViewByPosition != null && (imageView = (ImageView) viewFindViewByPosition.findViewById(2131362446)) != null && (imageView2 = (ImageView) viewFindViewByPosition.findViewById(2131362455)) != null && (plusFriendPlayerNetworkAlertViewFindViewById = viewFindViewByPosition.findViewById(2131365835)) != null) {
                    if (zG3) {
                        s50.h.o(imageView);
                        s50.h.e(imageView2);
                        s50.h.e(plusFriendPlayerNetworkAlertViewFindViewById);
                    } else {
                        s50.h.e(imageView);
                        s50.h.o(imageView2);
                        s50.h.o(plusFriendPlayerNetworkAlertViewFindViewById);
                    }
                }
            }
        }
    }
}
