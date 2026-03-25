package Ym;

import Cf.y;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.kakao.talk.bubble.leverage.model.Content;
import com.kakao.talk.bubble.leverage.model.LeverageInfo;
import com.kakao.talk.bubble.leverage.model.component.CarouselHead;
import com.kakao.talk.bubble.leverage.model.component.CarouselTail;
import com.kakao.talk.bubble.leverage.model.content.CarouselChildContent;
import com.kakao.talk.bubble.leverage.model.content.CarouselContent;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ry0.C2730t;

/* JADX INFO: compiled from: CarouselCardRecyclerAdapter.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BA\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u001f2\u0006\u0010\u001b\u001a\u00020\u000fH\u0002¢\u0006\u0004\b \u0010!J'\u0010$\u001a\u0012\u0012\u0004\u0012\u00020\u001f0\"j\b\u0012\u0004\u0012\u00020\u001f`#2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b$\u0010%R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\"\u0010\u0010\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010\u0019\"\u0004\b=\u0010>R\u0016\u0010A\u001a\u0004\u0018\u00010?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010@R\u001a\u0010E\u001a\b\u0012\u0004\u0012\u00020\u001f0B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\u0014\u0010H\u001a\u00020F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u00102R\u0014\u0010L\u001a\u00020I8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR$\u0010T\u001a\u0004\u0018\u00010M8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bN\u0010O\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010S¨\u0006U"}, d2 = {"LYm/b;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Landroidx/recyclerview/widget/RecyclerView$F;", "Landroid/content/Context;", "context", "Lhp/t;", "chatRoom", "Lcom/kakao/talk/db/model/chatlog/c;", "chatLog", "Lcom/kakao/talk/bubble/leverage/model/LeverageInfo;", "info", "Lcom/kakao/talk/bubble/leverage/model/content/CarouselContent;", "carouselContent", "Lcom/kakao/talk/imagekiller/h;", "imageHttpWorker", "", "maxHeight", "<init>", "(Landroid/content/Context;Lhp/t;Lcom/kakao/talk/db/model/chatlog/c;Lcom/kakao/talk/bubble/leverage/model/LeverageInfo;Lcom/kakao/talk/bubble/leverage/model/content/CarouselContent;Lcom/kakao/talk/imagekiller/h;I)V", "Landroid/view/ViewGroup;", "parent", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$F;", "getItemCount", "()I", "holder", "position", "", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$F;I)V", "Lcom/kakao/talk/bubble/leverage/model/Content;", "u", "(I)Lcom/kakao/talk/bubble/leverage/model/Content;", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "v", "(Lcom/kakao/talk/bubble/leverage/model/content/CarouselContent;)Ljava/util/ArrayList;", "C", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "D", "Lhp/t;", "getChatRoom", "()Lhp/t;", "E", "Lcom/kakao/talk/db/model/chatlog/c;", "getChatLog", "()Lcom/kakao/talk/db/model/chatlog/c;", "F", "Lcom/kakao/talk/bubble/leverage/model/LeverageInfo;", "getInfo", "()Lcom/kakao/talk/bubble/leverage/model/LeverageInfo;", "G", "Lcom/kakao/talk/imagekiller/h;", "getImageHttpWorker", "()Lcom/kakao/talk/imagekiller/h;", "H", "I", "w", "x", "(I)V", "", "Ljava/lang/String;", "itemType", "", "J", "Ljava/util/List;", "itemList", "", "K", "aspectRatio", "", "L", "Z", "showFixedAmount", "LBf/n;", "M", "LBf/n;", "getRecyclerItem", "()LBf/n;", "A", "(LBf/n;)V", "recyclerItem", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class b extends RecyclerView.h<RecyclerView.F> {

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public final C2730t chatRoom;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public final com.kakao.talk.db.model.chatlog.c chatLog;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public final LeverageInfo info;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    public final com.kakao.talk.imagekiller.h imageHttpWorker;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    public int maxHeight;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    public final String itemType;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    public final List<Content> itemList;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    public final float aspectRatio;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    public final boolean showFixedAmount;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    public Bf.n recyclerItem;

    public b(Context context, C2730t c2730t, com.kakao.talk.db.model.chatlog.c cVar, LeverageInfo leverageInfo, CarouselContent carouselContent, com.kakao.talk.imagekiller.h hVar, int i) {
        Intrinsics.j(context, "context");
        Intrinsics.j(c2730t, "chatRoom");
        Intrinsics.j(leverageInfo, "info");
        Intrinsics.j(carouselContent, "carouselContent");
        Intrinsics.j(hVar, "imageHttpWorker");
        this.context = context;
        this.chatRoom = c2730t;
        this.chatLog = cVar;
        this.info = leverageInfo;
        this.imageHttpWorker = hVar;
        this.maxHeight = i;
        this.itemType = carouselContent.getType();
        this.itemList = v(carouselContent);
        this.aspectRatio = carouselContent.k();
        this.showFixedAmount = carouselContent.w();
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
        com.kakao.talk.bubble.leverage.view.content.c cVar = (com.kakao.talk.bubble.leverage.view.content.c) holder;
        float f = this.aspectRatio;
        String type = this.itemType;
        if (type == null) {
            type = Rm.a.UPDATE.getType();
        }
        String str = type;
        Content contentU = u(position);
        boolean z = this.showFixedAmount;
        Bf.n nVar = this.recyclerItem;
        cVar.n0(f, str, contentU, position, z, nVar != null ? nVar.N() : false);
        if (u(position) instanceof CarouselHead) {
            aVarA = y.a.a.LEVERAGE_CAROUSEL_HEAD;
        } else {
            y.a.a.a aVar = y.a.a.Companion;
            String str2 = this.itemType;
            if (str2 != null) {
                Locale locale = Locale.getDefault();
                Intrinsics.i(locale, "getDefault(...)");
                lowerCase = str2.toLowerCase(locale);
                Intrinsics.i(lowerCase, "toLowerCase(...)");
            } else {
                lowerCase = null;
            }
            aVarA = aVar.a(lowerCase);
        }
        y.a.a aVar2 = aVarA;
        Bf.n nVar2 = this.recyclerItem;
        if (nVar2 == null || nVar2.t() == null) {
            return;
        }
        y.a aVar3 = y.a;
        View view = holder.itemView;
        Intrinsics.i(view, "itemView");
        Bf.n nVar3 = this.recyclerItem;
        Intrinsics.g(nVar3);
        y.a.c(aVar3, view, nVar3, (String) null, aVar2, 4, (Object) null);
    }

    public RecyclerView.F onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.j(parent, "parent");
        View viewInflate = LayoutInflater.from(this.context).inflate(2131558798, parent, false);
        Intrinsics.g(viewInflate);
        return new com.kakao.talk.bubble.leverage.view.content.c(viewInflate, this.chatRoom, this.chatLog, this.info, this.imageHttpWorker);
    }

    public final Content u(int position) {
        return this.itemList.get(position);
    }

    public final ArrayList<Content> v(CarouselContent carouselContent) {
        ArrayList<Content> arrayList = new ArrayList<>();
        CarouselHead carouselHeadN = carouselContent.n();
        if (carouselHeadN != null && carouselHeadN.e()) {
            arrayList.add(carouselHeadN);
        }
        List<CarouselChildContent> listP = carouselContent.p();
        if (listP != null) {
            arrayList.addAll(listP);
        }
        CarouselTail carouselTailR = carouselContent.r();
        if (carouselTailR != null && carouselTailR.e()) {
            arrayList.add(carouselTailR);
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
