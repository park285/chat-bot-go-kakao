package com.kakao.talk.bubble.plusleverage.view.content;

import Ry0.C2534m;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import cT.e0;
import cn.EnumC1821a;
import com.kakao.talk.application.App;
import com.kakao.talk.bubble.plusleverage.model.PlusContent;
import com.kakao.talk.bubble.plusleverage.model.PlusLeverageInfo;
import com.kakao.talk.bubble.plusleverage.model.component.PlusCarouselHead;
import com.kakao.talk.bubble.plusleverage.model.component.PlusCarouselTail;
import com.kakao.talk.bubble.plusleverage.view.content.a;
import jn.EnumC2830a;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ry0.C2730t;

/* JADX INFO: compiled from: PlusCarouselCardItemViewHolder.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b.\n\u0002\u0018\u0002\n\u0002\b\u0017\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B1\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J=\u0010 \u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001d¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\u0012¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020\u00122\u0006\u0010$\u001a\u00020\u0004H\u0016¢\u0006\u0004\b%\u0010&J\u0017\u0010'\u001a\u00020\u001d2\u0006\u0010$\u001a\u00020\u0004H\u0016¢\u0006\u0004\b'\u0010(R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R$\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\"\u0010\u000b\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>R\"\u0010\u0016\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b?\u0010;\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\"\u0010\u001f\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bD\u0010E\u001a\u0004\b\u001f\u0010F\"\u0004\bG\u0010HR\"\u0010\u001e\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bI\u0010E\u001a\u0004\bJ\u0010F\"\u0004\bK\u0010HR\u0016\u0010O\u001a\u00020L8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bM\u0010NR\"\u0010\u0018\u001a\u00020\u00178\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR\"\u0010\\\u001a\u00020\u00198\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bV\u0010W\u001a\u0004\bX\u0010Y\"\u0004\bZ\u0010[R\"\u0010b\u001a\u00020\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b]\u0010I\u001a\u0004\b^\u0010_\"\u0004\b`\u0010a¨\u0006c"}, d2 = {"Lcom/kakao/talk/bubble/plusleverage/view/content/c;", "Landroidx/recyclerview/widget/RecyclerView$F;", "Landroid/view/View$OnClickListener;", "Landroid/view/View$OnLongClickListener;", "Landroid/view/View;", "itemView", "Lhp/t;", "chatRoom", "Lcom/kakao/talk/db/model/chatlog/c;", "chatLog", "Lcom/kakao/talk/bubble/plusleverage/model/PlusLeverageInfo;", "info", "Lcom/kakao/talk/imagekiller/h;", "imageHttpWorker", "<init>", "(Landroid/view/View;Lhp/t;Lcom/kakao/talk/db/model/chatlog/c;Lcom/kakao/talk/bubble/plusleverage/model/PlusLeverageInfo;Lcom/kakao/talk/imagekiller/h;)V", "Landroid/widget/LinearLayout;", "layout", "", "v0", "(Landroid/widget/LinearLayout;)V", "", "aspectRatio", "", "itemType", "Lcom/kakao/talk/bubble/plusleverage/model/PlusContent;", "cardItem", "", "position", "", "showFixedAmount", "isFixedRatio", "n0", "(FLjava/lang/String;Lcom/kakao/talk/bubble/plusleverage/model/PlusContent;IZZ)V", "p0", "()V", "v", "onClick", "(Landroid/view/View;)V", "onLongClick", "(Landroid/view/View;)Z", "C", "Lhp/t;", "getChatRoom", "()Lhp/t;", "setChatRoom", "(Lhp/t;)V", "D", "Lcom/kakao/talk/db/model/chatlog/c;", "getChatLog", "()Lcom/kakao/talk/db/model/chatlog/c;", "setChatLog", "(Lcom/kakao/talk/db/model/chatlog/c;)V", "E", "Lcom/kakao/talk/bubble/plusleverage/model/PlusLeverageInfo;", "getInfo", "()Lcom/kakao/talk/bubble/plusleverage/model/PlusLeverageInfo;", "setInfo", "(Lcom/kakao/talk/bubble/plusleverage/model/PlusLeverageInfo;)V", "F", "Lcom/kakao/talk/imagekiller/h;", "getImageHttpWorker", "()Lcom/kakao/talk/imagekiller/h;", "G", "getAspectRatio", "()F", "setAspectRatio", "(F)V", "H", "Z", "()Z", "setFixedRatio", "(Z)V", "I", "getShowFixedAmount", "setShowFixedAmount", "Ljn/a;", "J", "Ljn/a;", "cardViewCategory", "K", "Ljava/lang/String;", "u0", "()Ljava/lang/String;", "x0", "(Ljava/lang/String;)V", "L", "Lcom/kakao/talk/bubble/plusleverage/model/PlusContent;", "q0", "()Lcom/kakao/talk/bubble/plusleverage/model/PlusContent;", "w0", "(Lcom/kakao/talk/bubble/plusleverage/model/PlusContent;)V", "item", "M", "getPos", "()I", "setPos", "(I)V", "pos", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class c extends RecyclerView.F implements View.OnClickListener, View.OnLongClickListener {

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public C2730t chatRoom;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public com.kakao.talk.db.model.chatlog.c chatLog;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public PlusLeverageInfo info;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public final com.kakao.talk.imagekiller.h imageHttpWorker;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    public float aspectRatio;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    public boolean isFixedRatio;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    public boolean showFixedAmount;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    public EnumC2830a cardViewCategory;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    public String itemType;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    public PlusContent item;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    public int pos;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(View view, C2730t c2730t, com.kakao.talk.db.model.chatlog.c cVar, PlusLeverageInfo plusLeverageInfo, com.kakao.talk.imagekiller.h hVar) {
        super(view);
        Intrinsics.j(view, "itemView");
        Intrinsics.j(c2730t, "chatRoom");
        Intrinsics.j(plusLeverageInfo, "info");
        Intrinsics.j(hVar, "imageHttpWorker");
        this.chatRoom = c2730t;
        this.chatLog = cVar;
        this.info = plusLeverageInfo;
        this.imageHttpWorker = hVar;
        view.setOnClickListener(this);
        view.setOnLongClickListener(this);
    }

    private final void v0(LinearLayout layout) {
        Resources resources = App.I.a().getResources();
        if (!(q0() instanceof PlusCarouselTail)) {
            layout.getLayoutParams().width = resources.getDimensionPixelSize(2131165350);
            layout.setBackgroundResource(2131231442);
        } else {
            ViewGroup.LayoutParams layoutParams = layout.getLayoutParams();
            a.Companion companion = a.INSTANCE;
            Context context = ((RecyclerView.F) this).itemView.getContext();
            Intrinsics.i(context, "getContext(...)");
            layoutParams.width = companion.b(context) - ((int) resources.getDimension(2131166191));
            layout.setBackgroundColor(0);
        }
    }

    public final void n0(float aspectRatio, String itemType, PlusContent cardItem, int position, boolean showFixedAmount, boolean isFixedRatio) {
        Intrinsics.j(itemType, "itemType");
        Intrinsics.j(cardItem, "cardItem");
        this.aspectRatio = aspectRatio;
        x0(itemType);
        w0(cardItem);
        this.pos = position;
        this.showFixedAmount = showFixedAmount;
        this.isFixedRatio = isFixedRatio;
        p0();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        Intrinsics.j(v, "v");
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View v) {
        Intrinsics.j(v, "v");
        if (q0() instanceof PlusCarouselTail) {
            return true;
        }
        Context context = v.getContext();
        Intrinsics.i(context, "getContext(...)");
        FragmentActivity fragmentActivityD = W40.d.d(context);
        cL.e.o(fragmentActivityD instanceof FragmentActivity ? fragmentActivityD : null, this.chatRoom, this.chatLog, false, false, (e0) null, 48, (Object) null);
        return true;
    }

    public final void p0() {
        e dVar;
        Op.c cVarV;
        PlusContent plusContentQ0 = q0();
        if (plusContentQ0 instanceof PlusCarouselHead) {
            Context context = ((RecyclerView.F) this).itemView.getContext();
            Intrinsics.i(context, "getContext(...)");
            PlusLeverageInfo plusLeverageInfo = this.info;
            PlusContent plusContentQ02 = q0();
            Intrinsics.h(plusContentQ02, "null cannot be cast to non-null type com.kakao.talk.bubble.plusleverage.model.component.PlusCarouselHead");
            dVar = new b(context, plusLeverageInfo, (PlusCarouselHead) plusContentQ02);
            this.cardViewCategory = EnumC2830a.CAROUSEL_CARD_CATEGORY_HEAD;
        } else if (plusContentQ0 instanceof PlusCarouselTail) {
            Context context2 = ((RecyclerView.F) this).itemView.getContext();
            Intrinsics.i(context2, "getContext(...)");
            PlusLeverageInfo plusLeverageInfo2 = this.info;
            PlusContent plusContentQ03 = q0();
            Intrinsics.h(plusContentQ03, "null cannot be cast to non-null type com.kakao.talk.bubble.plusleverage.model.component.PlusCarouselTail");
            dVar = new d(context2, plusLeverageInfo2, (PlusCarouselTail) plusContentQ03);
            this.cardViewCategory = EnumC2830a.CAROUSEL_CARD_CATEGORY_TAIL;
        } else {
            EnumC1821a.Companion companion = EnumC1821a.INSTANCE;
            Context context3 = ((RecyclerView.F) this).itemView.getContext();
            Intrinsics.i(context3, "getContext(...)");
            n nVarB = companion.b(context3, C2534m.h(u0(), this.info, q0()));
            Intrinsics.h(nVarB, "null cannot be cast to non-null type com.kakao.talk.bubble.plusleverage.view.content.PlusCarouselCardViewItem");
            dVar = (e) nVarB;
            this.cardViewCategory = EnumC2830a.CAROUSEL_CARD_CATEGORY_ITEM;
        }
        e eVar = dVar;
        com.kakao.talk.db.model.chatlog.c cVar = this.chatLog;
        boolean zF = cVar != null ? cVar.f() : false;
        com.kakao.talk.db.model.chatlog.c cVar2 = this.chatLog;
        if (cVar2 == null || (cVarV = cVar2.v()) == null) {
            cVarV = Op.c.UNDEFINED;
        }
        eVar.U0(this.chatRoom, this.chatLog, zF, cVarV);
        eVar.a1(this);
        n.W0(eVar, ((RecyclerView.F) this).itemView, this.info.getLink(), false, 4, null);
        eVar.v1(this.pos + 1);
        LinearLayout linearLayout = (LinearLayout) ((RecyclerView.F) this).itemView.findViewById(2131362947);
        linearLayout.removeAllViews();
        Intrinsics.g(linearLayout);
        v0(linearLayout);
        eVar.t1(linearLayout);
        eVar.w1(this.aspectRatio, this.showFixedAmount, this.isFixedRatio);
        eVar.q1(linearLayout);
    }

    public final PlusContent q0() {
        PlusContent plusContent = this.item;
        if (plusContent != null) {
            return plusContent;
        }
        Intrinsics.B("item");
        return null;
    }

    public final String u0() {
        String str = this.itemType;
        if (str != null) {
            return str;
        }
        Intrinsics.B("itemType");
        return null;
    }

    public final void w0(PlusContent plusContent) {
        Intrinsics.j(plusContent, "<set-?>");
        this.item = plusContent;
    }

    public final void x0(String str) {
        Intrinsics.j(str, "<set-?>");
        this.itemType = str;
    }
}
