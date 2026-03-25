package ry0;

import Qo.c;
import Qo.d;
import Qo.g;
import Ro.e;
import Ro.i;
import Ro.j;
import Ro.k;
import Ro.l;
import Ro.m;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import es.C2141f1;
import es.C2159g1;
import es.C2177h1;
import es.C2195i1;
import es.C2212j1;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Po.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChatBotListAdapter.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\u000b\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R6\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00188\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u0006\""}, d2 = {"LPo/a;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Landroidx/recyclerview/widget/RecyclerView$F;", "LPo/b;", "listUiClickHandler", "<init>", "(LPo/b;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$F;", "position", "getItemViewType", "(I)I", "holder", "", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$F;I)V", "getItemCount", "()I", "C", "LPo/b;", "", "LRo/e;", "newValue", "D", "Ljava/util/List;", "getListUiModels", "()Ljava/util/List;", "u", "(Ljava/util/List;)V", "listUiModels", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C0880a extends RecyclerView.h<RecyclerView.F> {

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public final InterfaceC0881b listUiClickHandler;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public List<? extends e> listUiModels;

    public C0880a(InterfaceC0881b interfaceC0881b) {
        Intrinsics.j(interfaceC0881b, "listUiClickHandler");
        this.listUiClickHandler = interfaceC0881b;
        this.listUiModels = CollectionsKt.emptyList();
    }

    public int getItemCount() {
        return this.listUiModels.size();
    }

    public int getItemViewType(int position) {
        e eVar = this.listUiModels.get(position);
        return eVar instanceof m ? EnumC0882c.WelcomeMessage.ordinal() : eVar instanceof j ? EnumC0882c.Section.ordinal() : eVar instanceof i ? EnumC0882c.RecommendedChatBot.ordinal() : eVar instanceof l ? EnumC0882c.ChatBot.ordinal() : eVar instanceof k ? EnumC0882c.ServiceInfo.ordinal() : super.getItemViewType(position);
    }

    public void onBindViewHolder(RecyclerView.F holder, int position) {
        Intrinsics.j(holder, "holder");
        if (holder instanceof Qo.l) {
            e eVar = this.listUiModels.get(position);
            Intrinsics.h(eVar, "null cannot be cast to non-null type com.kakao.talk.chatbot.model.ChatBotWelcomeMessageUiModel");
            ((Qo.l) holder).p0((m) eVar);
            return;
        }
        if (holder instanceof d) {
            e eVar2 = this.listUiModels.get(position);
            Intrinsics.h(eVar2, "null cannot be cast to non-null type com.kakao.talk.chatbot.model.ChatBotSectionUiModel");
            ((d) holder).n0((j) eVar2);
            return;
        }
        if (holder instanceof c) {
            e eVar3 = this.listUiModels.get(position);
            Intrinsics.h(eVar3, "null cannot be cast to non-null type com.kakao.talk.chatbot.model.ChatBotRecommendedUiModel");
            ((c) holder).q0((i) eVar3);
        } else if (holder instanceof Qo.j) {
            e eVar4 = this.listUiModels.get(position);
            Intrinsics.h(eVar4, "null cannot be cast to non-null type com.kakao.talk.chatbot.model.ChatBotUiModel");
            ((Qo.j) holder).q0((l) eVar4);
        } else if (holder instanceof g) {
            e eVar5 = this.listUiModels.get(position);
            Intrinsics.h(eVar5, "null cannot be cast to non-null type com.kakao.talk.chatbot.model.ChatBotServiceInfoUiModel");
            ((g) holder).q0((k) eVar5);
        }
    }

    public RecyclerView.F onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.j(parent, "parent");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(parent.getContext());
        if (viewType == EnumC0882c.WelcomeMessage.ordinal()) {
            C2212j1 c2212j1C = C2212j1.c(layoutInflaterFrom, parent, false);
            Intrinsics.i(c2212j1C, "inflate(...)");
            return new Qo.l(c2212j1C);
        }
        if (viewType == EnumC0882c.Section.ordinal()) {
            C2177h1 c2177h1C = C2177h1.c(layoutInflaterFrom, parent, false);
            Intrinsics.i(c2177h1C, "inflate(...)");
            return new d(c2177h1C);
        }
        if (viewType == EnumC0882c.RecommendedChatBot.ordinal()) {
            C2159g1 c2159g1C = C2159g1.c(layoutInflaterFrom, parent, false);
            Intrinsics.i(c2159g1C, "inflate(...)");
            return new c(c2159g1C, this.listUiClickHandler);
        }
        if (viewType == EnumC0882c.ChatBot.ordinal()) {
            C2141f1 c2141f1C = C2141f1.c(layoutInflaterFrom, parent, false);
            Intrinsics.i(c2141f1C, "inflate(...)");
            return new Qo.j(c2141f1C, this.listUiClickHandler);
        }
        if (viewType == EnumC0882c.ServiceInfo.ordinal()) {
            C2195i1 c2195i1C = C2195i1.c(layoutInflaterFrom, parent, false);
            Intrinsics.i(c2195i1C, "inflate(...)");
            return new g(c2195i1C);
        }
        throw new IllegalArgumentException("Unknown viewType: " + viewType);
    }

    public final void u(List<? extends e> list) {
        Intrinsics.j(list, "newValue");
        this.listUiModels = list;
        notifyDataSetChanged();
    }
}
