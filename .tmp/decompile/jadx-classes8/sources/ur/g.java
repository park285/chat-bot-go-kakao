package ur;

import S2.n;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.t;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: YmPickerAdapter.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b)\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0017\u0018\u0000 A2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001BB!\u0012\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0004¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J9\u0010\u001f\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u00062\b\b\u0002\u0010\u001d\u001a\u00020\u00062\b\b\u0002\u0010\u001e\u001a\u00020\u0006¢\u0006\u0004\b\u001f\u0010 J_\u0010&\u001a\u00020\u00072\u0006\u0010!\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\u00062\u0006\u0010$\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u00062\u0006\u0010%\u001a\u00020\u0005H\u0004¢\u0006\u0004\b&\u0010'J'\u0010)\u001a\u00020\u00072\u0006\u0010(\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u00062\b\b\u0002\u0010\u001e\u001a\u00020\u0006¢\u0006\u0004\b)\u0010*J7\u0010-\u001a\u00020\u00072\u0006\u0010+\u001a\u00020\u00052\u0006\u0010,\u001a\u00020\u00052\u0006\u0010(\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u00062\u0006\u0010%\u001a\u00020\u0005H\u0004¢\u0006\u0004\b-\u0010.R,\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00048\u0004X\u0084\u0004¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\"\u0010\f\u001a\u00020\u000b8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u0010\u000eR\"\u0010;\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b7\u0010)\u001a\u0004\b8\u00109\"\u0004\b/\u0010:R\u001a\u0010@\u001a\u00020<8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b&\u0010=\u001a\u0004\b>\u0010?¨\u0006C"}, d2 = {"Lur/g;", "Landroidx/recyclerview/widget/t;", "Lur/h;", "Lur/j;", "Lkotlin/Function2;", "", "", "", "clickAction", "<init>", "(Lkotlin/jvm/functions/Function2;)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "onAttachedToRecyclerView", "(Landroidx/recyclerview/widget/RecyclerView;)V", "position", "getItemViewType", "(I)I", "Landroid/view/ViewGroup;", "parent", "viewType", "B", "(Landroid/view/ViewGroup;I)Lur/j;", "holder", "A", "(Lur/j;I)V", "year", "selectedMonth", "lunar", "leapSelected", "withScroll", "H", "(IIZZZ)V", "minMonth", "maxMonth", "hasLeap", "leapMonth", "selectedPosition", "F", "(IIIZIZZIZI)V", "selectedYear", "I", "(IZZ)V", "minYear", "maxYear", "J", "(IIIZI)V", "C", "Lkotlin/jvm/functions/Function2;", "getClickAction", "()Lkotlin/jvm/functions/Function2;", "D", "Landroidx/recyclerview/widget/RecyclerView;", "x", "()Landroidx/recyclerview/widget/RecyclerView;", "E", "getAutoScrollOffset", "()I", "(I)V", "autoScrollOffset", "LR40/c;", "LR40/c;", "w", "()LR40/c;", "lunarCal", "G", "a", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public class g extends t<YmPickerItem, j> {
    public static final int H = 8;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public final Function2<Integer, Boolean, Unit> clickAction;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public RecyclerView recyclerView;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public int autoScrollOffset;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public final R40.c lunarCal;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public g(Function2<? super Integer, ? super Boolean, Unit> function2) {
        super(new d());
        Intrinsics.j(function2, "clickAction");
        this.clickAction = function2;
        this.lunarCal = R40.c.a;
    }

    public static final void G(boolean z, g gVar, int i) {
        if (z) {
            LinearLayoutManager layoutManager = gVar.x().getLayoutManager();
            LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? layoutManager : null;
            if (linearLayoutManager != null) {
                linearLayoutManager.scrollToPositionWithOffset(i, gVar.autoScrollOffset);
            }
        }
    }

    public static final void L(boolean z, g gVar, int i) {
        if (z) {
            LinearLayoutManager layoutManager = gVar.x().getLayoutManager();
            LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? layoutManager : null;
            if (linearLayoutManager != null) {
                linearLayoutManager.scrollToPositionWithOffset(i, gVar.autoScrollOffset);
            }
        }
    }

    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(j holder, int position) {
        Intrinsics.j(holder, "holder");
        Object item = getItem(position);
        Intrinsics.i(item, "getItem(...)");
        holder.p0((YmPickerItem) item);
    }

    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public j onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.j(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(viewType == 1 ? n.c : n.b, parent, false);
        Intrinsics.g(viewInflate);
        return new j(viewInflate, this.clickAction);
    }

    public final void C(int i) {
        this.autoScrollOffset = i;
    }

    public final void E(RecyclerView recyclerView) {
        Intrinsics.j(recyclerView, "<set-?>");
        this.recyclerView = recyclerView;
    }

    public final void F(int minMonth, int maxMonth, int year, boolean leapSelected, int selectedMonth, boolean lunar, boolean hasLeap, int leapMonth, final boolean withScroll, final int selectedPosition) {
        IntRange intRange = new IntRange(minMonth, maxMonth);
        List arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRange, 10));
        IntIterator it = intRange.iterator();
        while (it.hasNext()) {
            int iA = it.a();
            arrayList.add(new YmPickerItem(year, iA, false, !leapSelected && iA == selectedMonth, lunar, false, 32, null));
        }
        if (hasLeap) {
            List mutableList = CollectionsKt.toMutableList(arrayList);
            mutableList.add(leapMonth, new YmPickerItem(year, leapMonth, false, leapSelected, lunar, true));
            arrayList = CollectionsKt.toList(mutableList);
        }
        submitList(arrayList, new Runnable() { // from class: ur.e
            @Override // java.lang.Runnable
            public final void run() {
                g.G(withScroll, this, selectedPosition);
            }
        });
    }

    public final void H(int year, int selectedMonth, boolean lunar, boolean leapSelected, boolean withScroll) {
        int iN = lunar ? this.lunarCal.n(year) : -1;
        int i = 0;
        boolean z = lunar && iN != -1;
        int i2 = selectedMonth - 1;
        if (z && (leapSelected || selectedMonth > iN)) {
            i = 1;
        }
        F(1, 12, year, leapSelected, selectedMonth, lunar, z, iN, withScroll, i2 + i);
    }

    public final void I(int selectedYear, boolean lunar, boolean withScroll) {
        int i = lunar ? 1899 : 1900;
        J(i, 2050, selectedYear, withScroll, selectedYear - i);
    }

    public final void J(int minYear, int maxYear, int selectedYear, final boolean withScroll, final int selectedPosition) {
        IntRange intRange = new IntRange(minYear, maxYear);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRange, 10));
        IntIterator it = intRange.iterator();
        while (it.hasNext()) {
            int iA = it.a();
            arrayList.add(new YmPickerItem(iA, -1, true, iA == selectedYear, false, false, 48, null));
        }
        submitList(arrayList, new Runnable() { // from class: ur.f
            @Override // java.lang.Runnable
            public final void run() {
                g.L(withScroll, this, selectedPosition);
            }
        });
    }

    public int getItemViewType(int position) {
        return ((YmPickerItem) getItem(position)).getSelected() ? 1 : 0;
    }

    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.j(recyclerView, "recyclerView");
        super/*androidx.recyclerview.widget.RecyclerView.h*/.onAttachedToRecyclerView(recyclerView);
        E(recyclerView);
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public final R40.c getLunarCal() {
        return this.lunarCal;
    }

    public final RecyclerView x() {
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView != null) {
            return recyclerView;
        }
        Intrinsics.B("recyclerView");
        return null;
    }
}
