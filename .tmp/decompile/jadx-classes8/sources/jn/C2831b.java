package jn;

import Cf.y;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import cn.EnumC1821a;
import com.kakao.talk.bubble.plusleverage.model.PlusContent;
import com.kakao.talk.bubble.plusleverage.model.PlusLeverageInfo;
import com.kakao.talk.bubble.plusleverage.model.component.PlusCarouselHead;
import com.kakao.talk.bubble.plusleverage.model.component.PlusCarouselTail;
import com.kakao.talk.bubble.plusleverage.model.content.PlusCarouselChildContent;
import com.kakao.talk.bubble.plusleverage.model.content.PlusCarouselContent;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ry0.C2730t;

/* JADX INFO: renamed from: jn.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PlusCarouselCardRecyclerAdapter.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BA\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u001f2\u0006\u0010\u001b\u001a\u00020\u000fH\u0002¢\u0006\u0004\b \u0010!J'\u0010$\u001a\u0012\u0012\u0004\u0012\u00020\u001f0\"j\b\u0012\u0004\u0012\u00020\u001f`#2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b$\u0010%R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\"\u0010\u0010\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010\u0019\"\u0004\b=\u0010>R\u0016\u0010A\u001a\u0004\u0018\u00010?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010@R\u001a\u0010E\u001a\b\u0012\u0004\u0012\u00020\u001f0B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\u0014\u0010H\u001a\u00020F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u00102R\u0014\u0010L\u001a\u00020I8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR\u0014\u0010N\u001a\u00020I8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010KR$\u0010V\u001a\u0004\u0018\u00010O8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010S\"\u0004\bT\u0010U¨\u0006W"}, d2 = {"Ljn/b;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Landroidx/recyclerview/widget/RecyclerView$F;", "Landroid/content/Context;", "context", "Lhp/t;", "chatRoom", "Lcom/kakao/talk/db/model/chatlog/c;", "chatLog", "Lcom/kakao/talk/bubble/plusleverage/model/PlusLeverageInfo;", "info", "Lcom/kakao/talk/bubble/plusleverage/model/content/PlusCarouselContent;", "carouselContent", "Lcom/kakao/talk/imagekiller/h;", "imageHttpWorker", "", "maxHeight", "<init>", "(Landroid/content/Context;Lhp/t;Lcom/kakao/talk/db/model/chatlog/c;Lcom/kakao/talk/bubble/plusleverage/model/PlusLeverageInfo;Lcom/kakao/talk/bubble/plusleverage/model/content/PlusCarouselContent;Lcom/kakao/talk/imagekiller/h;I)V", "Landroid/view/ViewGroup;", "parent", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$F;", "getItemCount", "()I", "holder", "position", "", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$F;I)V", "Lcom/kakao/talk/bubble/plusleverage/model/PlusContent;", "u", "(I)Lcom/kakao/talk/bubble/plusleverage/model/PlusContent;", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "v", "(Lcom/kakao/talk/bubble/plusleverage/model/content/PlusCarouselContent;)Ljava/util/ArrayList;", "C", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "D", "Lhp/t;", "getChatRoom", "()Lhp/t;", "E", "Lcom/kakao/talk/db/model/chatlog/c;", "getChatLog", "()Lcom/kakao/talk/db/model/chatlog/c;", "F", "Lcom/kakao/talk/bubble/plusleverage/model/PlusLeverageInfo;", "getInfo", "()Lcom/kakao/talk/bubble/plusleverage/model/PlusLeverageInfo;", "G", "Lcom/kakao/talk/imagekiller/h;", "getImageHttpWorker", "()Lcom/kakao/talk/imagekiller/h;", "H", "I", "w", "x", "(I)V", "", "Ljava/lang/String;", "itemType", "", "J", "Ljava/util/List;", "itemList", "", "K", "aspectRatio", "", "L", "Z", "isFixedRatio", "M", "showFixedAmount", "LBf/n;", "N", "LBf/n;", "getRecyclerItem", "()LBf/n;", "A", "(LBf/n;)V", "recyclerItem", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C2831b extends RecyclerView.h<RecyclerView.F> {

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public final C2730t chatRoom;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public final com.kakao.talk.db.model.chatlog.c chatLog;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public final PlusLeverageInfo info;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    public final com.kakao.talk.imagekiller.h imageHttpWorker;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    public int maxHeight;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    public final String itemType;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    public final List<PlusContent> itemList;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    public final float aspectRatio;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    public final boolean isFixedRatio;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    public final boolean showFixedAmount;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    public Bf.n recyclerItem;

    public C2831b(Context context, C2730t c2730t, com.kakao.talk.db.model.chatlog.c cVar, PlusLeverageInfo plusLeverageInfo, PlusCarouselContent plusCarouselContent, com.kakao.talk.imagekiller.h hVar, int i) {
        Intrinsics.j(context, "context");
        Intrinsics.j(c2730t, "chatRoom");
        Intrinsics.j(plusLeverageInfo, "info");
        Intrinsics.j(plusCarouselContent, "carouselContent");
        Intrinsics.j(hVar, "imageHttpWorker");
        this.context = context;
        this.chatRoom = c2730t;
        this.chatLog = cVar;
        this.info = plusLeverageInfo;
        this.imageHttpWorker = hVar;
        this.maxHeight = i;
        this.itemType = plusCarouselContent.getType();
        this.itemList = v(plusCarouselContent);
        this.aspectRatio = plusCarouselContent.k();
        this.isFixedRatio = plusCarouselContent.w();
        this.showFixedAmount = plusCarouselContent.x();
    }

    public final void A(Bf.n nVar) {
        this.recyclerItem = nVar;
    }

    public int getItemCount() {
        return this.itemList.size();
    }

    public void onBindViewHolder(RecyclerView.F holder, int position) {
        String lowerCase;
        y.a.a aVarA;
        Intrinsics.j(holder, "holder");
        int i = holder.itemView.getLayoutParams().height;
        int i2 = this.maxHeight;
        if (i2 > 0 && i != i2) {
            holder.itemView.getLayoutParams().height = this.maxHeight;
        }
        com.kakao.talk.bubble.plusleverage.view.content.c cVar = (com.kakao.talk.bubble.plusleverage.view.content.c) holder;
        float f = this.aspectRatio;
        String type = this.itemType;
        if (type == null) {
            type = EnumC1821a.UPDATE.getType();
        }
        cVar.n0(f, type, u(position), position, this.showFixedAmount, this.isFixedRatio);
        if (u(position) instanceof PlusCarouselHead) {
            aVarA = y.a.a.LEVERAGE_CAROUSEL_HEAD;
        } else {
            y.a.a.a aVar = y.a.a.Companion;
            String str = this.itemType;
            if (str != null) {
                Locale locale = Locale.getDefault();
                Intrinsics.i(locale, "getDefault(...)");
                lowerCase = str.toLowerCase(locale);
                Intrinsics.i(lowerCase, "toLowerCase(...)");
            } else {
                lowerCase = null;
            }
            aVarA = aVar.a(lowerCase);
        }
        y.a.a aVar2 = aVarA;
        Bf.n nVar = this.recyclerItem;
        if (nVar == null || nVar.t() == null) {
            return;
        }
        y.a aVar3 = Cf.y.a;
        View view = holder.itemView;
        Intrinsics.i(view, "itemView");
        Bf.n nVar2 = this.recyclerItem;
        Intrinsics.g(nVar2);
        y.a.c(aVar3, view, nVar2, (String) null, aVar2, 4, (Object) null);
    }

    public RecyclerView.F onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.j(parent, "parent");
        View viewInflate = LayoutInflater.from(this.context).inflate(2131560777, parent, false);
        Intrinsics.g(viewInflate);
        return new com.kakao.talk.bubble.plusleverage.view.content.c(viewInflate, this.chatRoom, this.chatLog, this.info, this.imageHttpWorker);
    }

    public final PlusContent u(int position) {
        return this.itemList.get(position);
    }

    public final ArrayList<PlusContent> v(PlusCarouselContent carouselContent) {
        ArrayList<PlusContent> arrayList = new ArrayList<>();
        PlusCarouselHead plusCarouselHeadN = carouselContent.n();
        if (plusCarouselHeadN != null && plusCarouselHeadN.e()) {
            arrayList.add(plusCarouselHeadN);
        }
        List<PlusCarouselChildContent> listP = carouselContent.p();
        if (listP != null) {
            arrayList.addAll(listP);
        }
        PlusCarouselTail plusCarouselTailR = carouselContent.r();
        if (plusCarouselTailR != null && plusCarouselTailR.e()) {
            arrayList.add(plusCarouselTailR);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public final int getMaxHeight() {
        return this.maxHeight;
    }

    public final void x(int i) {
        this.maxHeight = i;
    }
}
