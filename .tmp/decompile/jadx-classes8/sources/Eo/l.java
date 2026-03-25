package Eo;

import Eo.g;
import Fo.AiChatBotMentionViewHolder;
import Fo.AllMentionViewHolder;
import Fo.MemberMentionViewHolder;
import IZ.O;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;
import com.kakao.talk.db.model.Friend;
import com.kakao.talk.openlink.db.model.OpenLink;
import eA.C1938i;
import es.C2265m0;
import es.C2355r1;
import fO.e;
import hN.q;
import iy0.s;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import jp.EnumC2843a;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.text.StringsKt__StringsKt;
import mf.O3;
import ry0.C0989d;
import ry0.C2730t;
import ry0.C3093Z;
import ry0.EnumC1925a;

/* JADX INFO: compiled from: MentionItemListAdapter.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010#\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B#\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0015\u0010\u0014J\u001f\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001a\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u001a\u0010\u000eJ\u001f\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u001e\u0010\u0014J\u001d\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u001f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b \u0010\u0014J\u000f\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b\"\u0010#J\u0017\u0010&\u001a\u00020!2\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b&\u0010'J\u000f\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b)\u0010*J\u0017\u0010+\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0016\u001a\u00020\u000b¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020$H\u0016¢\u0006\u0004\b-\u0010.J\u0017\u00100\u001a\u00020$2\u0006\u0010/\u001a\u00020$H\u0016¢\u0006\u0004\b0\u00101J)\u00106\u001a\u0002022\u0006\u0010/\u001a\u00020$2\b\u00103\u001a\u0004\u0018\u0001022\u0006\u00105\u001a\u000204H\u0016¢\u0006\u0004\b6\u00107J\u0017\u00108\u001a\u00020\u00122\u0006\u0010/\u001a\u00020$H\u0016¢\u0006\u0004\b8\u00109J\u0017\u0010;\u001a\u00020:2\u0006\u0010/\u001a\u00020$H\u0016¢\u0006\u0004\b;\u0010<J\u000f\u0010=\u001a\u00020$H\u0016¢\u0006\u0004\b=\u0010.R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u0016\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\u001a\u0010G\u001a\b\u0012\u0004\u0012\u00020:0D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR0\u0010M\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\f\u0010H\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\bI\u0010J\"\u0004\bK\u0010L¨\u0006N"}, d2 = {"LEo/l;", "Landroid/widget/BaseAdapter;", "Landroid/widget/Filterable;", "Lhp/t;", "chatroom", "", "isThreadDetail", "LEo/i;", "mentionAdapterDelegate", "<init>", "(Lhp/t;ZLEo/i;)V", "", "keyword", "k", "(Ljava/lang/CharSequence;)Z", "l", "()Z", "", "LEo/j;", "q", "(Ljava/lang/CharSequence;)Ljava/util/List;", "n", "userName", "mentionItem", "u", "(Ljava/lang/CharSequence;LEo/j;)Z", "m", "chatRoom", "j", "(Lhp/t;Z)Z", "o", "query", "r", "", "v", "()V", "", "mentionCount", "w", "(I)V", "Landroid/widget/Filter;", "getFilter", "()Landroid/widget/Filter;", "s", "(Ljava/lang/CharSequence;)LEo/j;", "getViewTypeCount", "()I", "position", "getItemViewType", "(I)I", "Landroid/view/View;", "convertView", "Landroid/view/ViewGroup;", "parent", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "p", "(I)LEo/j;", "", "getItemId", "(I)J", "getCount", "C", "Lhp/t;", "D", "Z", "E", "LEo/i;", "", "F", "Ljava/util/Set;", "alreadyAddedMentionSet", "value", "G", "Ljava/util/List;", "x", "(Ljava/util/List;)V", "mentionItems", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class l extends BaseAdapter implements Filterable {

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public final C2730t chatroom;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public final boolean isThreadDetail;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public final i mentionAdapterDelegate;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public final Set<Long> alreadyAddedMentionSet;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    public List<? extends j> mentionItems;

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class a<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            j jVar = (j) t;
            int i = 2;
            Integer numValueOf = Integer.valueOf(jVar instanceof Eo.b ? 0 : jVar instanceof AiChatBotMentionItem ? 1 : 2);
            j jVar2 = (j) t2;
            if (jVar2 instanceof Eo.b) {
                i = 0;
            } else if (jVar2 instanceof AiChatBotMentionItem) {
                i = 1;
            }
            return px0.c.e(numValueOf, Integer.valueOf(i));
        }
    }

    /* JADX INFO: compiled from: MentionItemListAdapter.kt */
    @Metadata(d1 = {"\u0000/\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\t\u0010\nJ!\u0010\r\u001a\u00020\f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000b\u001a\u00020\bH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u0013\u0010\u0010\u001a\u00020\b*\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Eo/l$b", "Landroid/widget/Filter;", "", "resultValue", "", "convertResultToString", "(Ljava/lang/Object;)Ljava/lang/CharSequence;", "constraint", "Landroid/widget/Filter$FilterResults;", "performFiltering", "(Ljava/lang/CharSequence;)Landroid/widget/Filter$FilterResults;", "results", "", "publishResults", "(Ljava/lang/CharSequence;Landroid/widget/Filter$FilterResults;)V", "LEo/g;", "a", "(LEo/g;)Landroid/widget/Filter$FilterResults;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class b extends Filter {
        public b() {
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Filter.FilterResults a(g gVar) throws NoWhenBranchMatchedException {
            int size;
            Filter.FilterResults filterResults = new Filter.FilterResults();
            filterResults.values = gVar;
            if (gVar instanceof g.FilteredMentions) {
                size = ((g.FilteredMentions) gVar).a().size();
            } else {
                if (!Intrinsics.e(gVar, g.b.a)) {
                    throw new NoWhenBranchMatchedException();
                }
                size = 0;
            }
            filterResults.count = size;
            return filterResults;
        }

        @Override // android.widget.Filter
        public CharSequence convertResultToString(Object resultValue) {
            Intrinsics.j(resultValue, "resultValue");
            return ((j) resultValue).a();
        }

        @Override // android.widget.Filter
        public Filter.FilterResults performFiltering(CharSequence constraint) {
            i iVar = l.this.mentionAdapterDelegate;
            if (iVar != null && iVar.b()) {
                Filter.FilterResults filterResults = new Filter.FilterResults();
                filterResults.values = CollectionsKt.emptyList();
                filterResults.count = 0;
                return filterResults;
            }
            if (constraint == null || constraint.length() == 0 || !StringsKt__StringsKt.q1(constraint, "@", false, 2, (Object) null)) {
                return a(new g.FilteredMentions(l.this.mentionItems));
            }
            CharSequence charSequenceSubSequence = constraint.subSequence(1, constraint.length());
            return !l.this.k(charSequenceSubSequence) ? a(g.b.a) : a(new g.FilteredMentions(l.this.n(charSequenceSubSequence)));
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        @Override // android.widget.Filter
        public void publishResults(CharSequence constraint, Filter.FilterResults results) throws NoWhenBranchMatchedException {
            List<j> listA;
            List<Long> listD;
            Set set;
            Intrinsics.j(results, "results");
            Object obj = results.values;
            g gVar = obj instanceof g ? (g) obj : null;
            if (gVar == null) {
                return;
            }
            Set set2 = l.this.alreadyAddedMentionSet;
            l lVar = l.this;
            set2.clear();
            i iVar = lVar.mentionAdapterDelegate;
            if (iVar != null && (listD = iVar.d()) != null && (set = CollectionsKt.toSet(listD)) != null) {
                set2.addAll(set);
            }
            l lVar2 = l.this;
            if (gVar instanceof g.b) {
                if (constraint != null && constraint.length() == 1) {
                    l.this.v();
                }
                listA = CollectionsKt.emptyList();
            } else {
                if (!(gVar instanceof g.FilteredMentions)) {
                    throw new NoWhenBranchMatchedException();
                }
                if (constraint != null && constraint.length() == 1) {
                    l.this.w(((g.FilteredMentions) gVar).a().size());
                }
                listA = ((g.FilteredMentions) gVar).a();
            }
            lVar2.x(listA);
        }
    }

    public /* synthetic */ l(C2730t c2730t, boolean z, i iVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(c2730t, z, (i & 4) != 0 ? null : iVar);
    }

    public static final boolean t(l lVar, CharSequence charSequence, j jVar) {
        Intrinsics.j(jVar, "mentionItem");
        return lVar.u(charSequence, jVar);
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.mentionItems.size();
    }

    @Override // android.widget.Filterable
    public Filter getFilter() {
        return new b();
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int position) throws NoWhenBranchMatchedException {
        j jVar = this.mentionItems.get(position);
        if (jVar instanceof MemberMentionItem) {
            return Fo.e.MEMBER.ordinal();
        }
        if (jVar instanceof AiChatBotMentionItem) {
            return Fo.e.AI_CHAT_BOT.ordinal();
        }
        if (Intrinsics.e(jVar, Eo.b.a)) {
            return Fo.e.ALL.ordinal();
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) throws NoWhenBranchMatchedException {
        Fo.d allMentionViewHolder;
        View root;
        Intrinsics.j(parent, "parent");
        int itemViewType = getItemViewType(position);
        if (convertView == null) {
            if (itemViewType == Fo.e.MEMBER.ordinal()) {
                C2355r1 c2355r1C = C2355r1.c(LayoutInflater.from(parent.getContext()), parent, false);
                root = c2355r1C.getRoot();
                Intrinsics.g(c2355r1C);
                allMentionViewHolder = new MemberMentionViewHolder(c2355r1C);
                Intrinsics.g(c2355r1C);
            } else if (itemViewType == Fo.e.AI_CHAT_BOT.ordinal()) {
                C2355r1 c2355r1C2 = C2355r1.c(LayoutInflater.from(parent.getContext()), parent, false);
                root = c2355r1C2.getRoot();
                Intrinsics.g(c2355r1C2);
                allMentionViewHolder = new AiChatBotMentionViewHolder(c2355r1C2);
                Intrinsics.g(c2355r1C2);
            } else {
                if (itemViewType != Fo.e.ALL.ordinal()) {
                    throw new IllegalStateException("Invalid viewType: " + itemViewType);
                }
                C2265m0 c2265m0C = C2265m0.c(LayoutInflater.from(parent.getContext()), parent, false);
                root = c2265m0C.getRoot();
                Intrinsics.g(c2265m0C);
                allMentionViewHolder = new AllMentionViewHolder(c2265m0C);
                Intrinsics.g(c2265m0C);
            }
            convertView = root;
            convertView.setTag(allMentionViewHolder);
        } else {
            Object tag = convertView.getTag();
            Intrinsics.h(tag, "null cannot be cast to non-null type com.kakao.talk.chat.mention.viewholder.MentionViewHolder<*>");
            allMentionViewHolder = (Fo.d) tag;
        }
        if (allMentionViewHolder instanceof MemberMentionViewHolder) {
            j item = getItem(position);
            Intrinsics.h(item, "null cannot be cast to non-null type com.kakao.talk.chat.mention.MemberMentionItem");
            MemberMentionItem memberMentionItem = (MemberMentionItem) item;
            ((MemberMentionViewHolder) allMentionViewHolder).b(memberMentionItem, this.alreadyAddedMentionSet.contains(Long.valueOf(memberMentionItem.getMember().getId())), this.chatroom);
        } else if (allMentionViewHolder instanceof AiChatBotMentionViewHolder) {
            j item2 = getItem(position);
            Intrinsics.h(item2, "null cannot be cast to non-null type com.kakao.talk.chat.mention.AiChatBotMentionItem");
            AiChatBotMentionItem aiChatBotMentionItem = (AiChatBotMentionItem) item2;
            ((AiChatBotMentionViewHolder) allMentionViewHolder).b(aiChatBotMentionItem, this.alreadyAddedMentionSet.contains(Long.valueOf(aiChatBotMentionItem.getBot().getId())), this.chatroom);
        } else {
            if (!(allMentionViewHolder instanceof AllMentionViewHolder)) {
                throw new NoWhenBranchMatchedException();
            }
            j item3 = getItem(position);
            Intrinsics.h(item3, "null cannot be cast to non-null type com.kakao.talk.chat.mention.AllMentionItem");
            ((AllMentionViewHolder) allMentionViewHolder).a((Eo.b) item3);
        }
        int dimension = (int) convertView.getContext().getResources().getDimension(2131165493);
        convertView.setPadding(convertView.getPaddingLeft(), position == 0 ? dimension : 0, convertView.getPaddingRight(), position == getCount() + (-1) ? dimension : 0);
        ViewGroup.LayoutParams layoutParams = convertView.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        }
        layoutParams.height = (int) (convertView.getContext().getResources().getDimension(2131165492) + convertView.getPaddingTop() + convertView.getPaddingBottom());
        convertView.setLayoutParams(layoutParams);
        return convertView;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getViewTypeCount() {
        return Fo.e.getEntries().size();
    }

    public final boolean j(C2730t chatRoom, boolean isThreadDetail) {
        if (isThreadDetail) {
            return false;
        }
        i iVar = this.mentionAdapterDelegate;
        boolean z = iVar != null && iVar.c(chatRoom);
        i iVar2 = this.mentionAdapterDelegate;
        return (z || (iVar2 != null && iVar2.a())) ? false : true;
    }

    public final boolean k(CharSequence keyword) {
        if (l()) {
            return true;
        }
        return m(keyword);
    }

    public final boolean l() {
        List<Long> listD;
        i iVar = this.mentionAdapterDelegate;
        return ((iVar == null || (listD = iVar.d()) == null) ? 0 : listD.size()) < 15;
    }

    public final boolean m(CharSequence keyword) {
        i iVar = this.mentionAdapterDelegate;
        if ((iVar == null || !iVar.e()) && this.chatroom.G()) {
            return keyword == null || keyword.length() == 0;
        }
        return false;
    }

    public final List<j> n(CharSequence keyword) {
        if (keyword.length() > 0 && StringsKt__StringsKt.z0(keyword)) {
            return CollectionsKt.emptyList();
        }
        List listCreateListBuilder = kotlin.collections.i.createListBuilder();
        if (m(keyword)) {
            listCreateListBuilder.add(Eo.b.a);
        }
        if (l()) {
            if (O3.q(this.chatroom)) {
                listCreateListBuilder.addAll(r(keyword));
            } else if (Cg.e.g.a(this.chatroom)) {
                listCreateListBuilder.addAll(q(keyword));
            }
            if (j(this.chatroom, this.isThreadDetail)) {
                listCreateListBuilder.addAll(o(keyword));
            }
        }
        return CollectionsKt.sortedWith(kotlin.collections.i.build(listCreateListBuilder), new a());
    }

    public final List<j> o(CharSequence keyword) {
        List<Long> listV = this.chatroom.V();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listV.iterator();
        while (it.hasNext()) {
            long jLongValue = ((Number) it.next()).longValue();
            Friend friendD = O3.q(this.chatroom) ? fO.e.a.d(jLongValue, this.chatroom.getLinkId()) : fO.e.a.b(this.chatroom.getId(), jLongValue);
            if (friendD != null) {
                arrayList.add(friendD);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (StringsKt__StringsKt.d0(((Friend) obj).b(), keyword == null ? "" : keyword, true)) {
                arrayList2.add(obj);
            }
        }
        O.a.i(arrayList2);
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            arrayList3.add(new AiChatBotMentionItem((Friend) it2.next(), keyword));
        }
        return arrayList3;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public j getItem(int position) {
        return this.mentionItems.get(position);
    }

    public final List<j> q(CharSequence keyword) {
        List listCreateListBuilder = kotlin.collections.i.createListBuilder();
        e.a aVar = fO.e.a;
        long id = this.chatroom.getId();
        Kp.b bVar = Kp.b.a;
        Friend friendB = aVar.b(id, C0989d.a(bVar).getUserId());
        if (StringsKt__StringsKt.d0(aVar.b(this.chatroom.getId(), C0989d.a(bVar).getUserId()).b(), keyword, true)) {
            listCreateListBuilder.add(new MemberMentionItem(friendB, keyword));
        }
        List listS1 = ArraysKt___ArraysKt.S1(this.chatroom.U0().j());
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listS1, 10));
        Iterator it = listS1.iterator();
        while (it.hasNext()) {
            arrayList.add(fO.e.a.b(this.chatroom.getId(), ((Number) it.next()).longValue()));
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            Friend friend = (Friend) obj;
            if (friend.getUserType() == Lp.d.NORMAL && StringsKt__StringsKt.d0(friend.b(), keyword, true)) {
                arrayList2.add(obj);
            }
        }
        O.a.i(arrayList2);
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            arrayList3.add(new MemberMentionItem((Friend) it2.next(), keyword));
        }
        listCreateListBuilder.addAll(arrayList3);
        return kotlin.collections.i.build(listCreateListBuilder);
    }

    public final List<j> r(CharSequence query) {
        String strB;
        List listCreateListBuilder = kotlin.collections.i.createListBuilder();
        if (!O3.q(this.chatroom)) {
            return CollectionsKt.emptyList();
        }
        Friend friendD = fO.e.a.d(C0989d.a(Kp.b.a).getUserId(), this.chatroom.getLinkId());
        if (friendD != null && (strB = friendD.b()) != null && StringsKt__StringsKt.d0(strB, query, true)) {
            listCreateListBuilder.add(new MemberMentionItem(friendD, query));
        }
        List listS1 = ArraysKt___ArraysKt.S1(this.chatroom.U0().j());
        ArrayList arrayList = new ArrayList();
        Iterator it = listS1.iterator();
        while (it.hasNext()) {
            Friend friendD2 = fO.e.a.d(((Number) it.next()).longValue(), this.chatroom.getLinkId());
            if (friendD2 != null) {
                arrayList.add(friendD2);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            Friend friend = (Friend) obj;
            if (friend.getUserType() == Lp.d.NORMAL && (!this.isThreadDetail || !friend.R0())) {
                if (StringsKt__StringsKt.d0(friend.b(), query, true)) {
                    arrayList2.add(obj);
                }
            }
        }
        O.a.i(arrayList2);
        OpenLink openLinkC = q.y().c(this.chatroom.getLinkId());
        Collections.sort(arrayList2, q.D().m(openLinkC != null ? openLinkC.L() : 0L));
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            arrayList3.add(new MemberMentionItem((Friend) it2.next(), query));
        }
        listCreateListBuilder.addAll(arrayList3);
        return kotlin.collections.i.build(listCreateListBuilder);
    }

    public final j s(final CharSequence userName) {
        Intrinsics.j(userName, "userName");
        List listS0 = SequencesKt___SequencesKt.s0(SequencesKt___SequencesKt.R(CollectionsKt.asSequence(this.mentionItems), new Function1() { // from class: Eo.k
            public final Object invoke(Object obj) {
                return Boolean.valueOf(l.t(this.C, userName, (j) obj));
            }
        }));
        if (listS0.size() > 1) {
            return null;
        }
        return (j) CollectionsKt.firstOrNull(listS0);
    }

    public final boolean u(CharSequence userName, j mentionItem) {
        String strB;
        if (mentionItem instanceof MemberMentionItem) {
            strB = ((MemberMentionItem) mentionItem).getMember().b();
        } else {
            if (!(mentionItem instanceof AiChatBotMentionItem)) {
                return false;
            }
            strB = ((AiChatBotMentionItem) mentionItem).getBot().b();
        }
        return s.J(strB, userName.toString(), true);
    }

    public final void v() {
        EnumC1925a.C002.action(325).e("ct", EnumC2843a.INSTANCE.d(this.chatroom)).h();
        C3093Z.g(2132021094, 0, null, 0L, 14, null);
    }

    public final void w(int mentionCount) {
        EnumC1925a.C002.action(326).e("ct", EnumC2843a.INSTANCE.d(this.chatroom)).e("v", this.isThreadDetail ? "th" : "c").h();
        Tp.a.a.b(new C1938i(76, Integer.valueOf(mentionCount)));
    }

    public final void x(List<? extends j> list) {
        this.mentionItems = list;
        notifyDataSetChanged();
    }

    public l(C2730t c2730t, boolean z, i iVar) {
        Intrinsics.j(c2730t, "chatroom");
        this.chatroom = c2730t;
        this.isThreadDetail = z;
        this.mentionAdapterDelegate = iVar;
        this.alreadyAddedMentionSet = new LinkedHashSet();
        this.mentionItems = CollectionsKt.emptyList();
    }
}
