package in;

import an.C1582d;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.kakao.talk.bubble.plusleverage.model.component.PlusCatalogListItem;
import com.kakao.talk.bubble.plusleverage.model.component.PlusLink;
import es.F1;
import es.G1;
import es.H1;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PlusCatalogListAdapter.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010!\n\u0002\b\u0006\b\u0007\u0018\u0000 '2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001(B/\u0012\u001c\u0010\u0007\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u00060\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0010\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u001b\u001a\u00020\u00062\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0018¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001d\u0010\u001eR*\u0010\u0007\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u00060\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00190#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006)"}, d2 = {"Lin/a;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Lin/b;", "Lkotlin/Function2;", "Landroid/view/View;", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusLink;", "", "setClickListener", "Landroid/view/View$OnLongClickListener;", "onLongClickListener", "<init>", "(Lkotlin/jvm/functions/Function2;Landroid/view/View$OnLongClickListener;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "v", "(Landroid/view/ViewGroup;I)Lin/b;", "holder", "position", "u", "(Lin/b;I)V", "getItemViewType", "(I)I", "", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusCatalogListItem;", "newItems", "w", "(Ljava/util/List;)V", "getItemCount", "()I", "C", "Lkotlin/jvm/functions/Function2;", "D", "Landroid/view/View$OnLongClickListener;", "", "E", "Ljava/util/List;", "items", "F", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class a extends RecyclerView.h<in.b> {
    public static final int G = 8;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public final Function2<View, PlusLink, Unit> setClickListener;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public final View.OnLongClickListener onLongClickListener;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public final List<PlusCatalogListItem> items;

    /* JADX INFO: compiled from: PlusCatalogListAdapter.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[en.c.values().length];
            try {
                iArr[en.c.Commerce01.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[en.c.Commerce02.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[en.c.Content.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public a(Function2<? super View, ? super PlusLink, Unit> function2, View.OnLongClickListener onLongClickListener) {
        Intrinsics.j(function2, "setClickListener");
        this.setClickListener = function2;
        this.onLongClickListener = onLongClickListener;
        this.items = new ArrayList();
    }

    public int getItemCount() {
        return this.items.size();
    }

    public int getItemViewType(int position) {
        en.c type = this.items.get(position).getType();
        int i = type == null ? -1 : b.a[type.ordinal()];
        int i2 = 1;
        if (i != 1) {
            i2 = 2;
            if (i != 2) {
                if (i == 3) {
                    return 3;
                }
                throw new IllegalArgumentException("Unknown type: " + this.items.get(position).getType());
            }
        }
        return i2;
    }

    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(in.b holder, int position) {
        Intrinsics.j(holder, "holder");
        holder.u0(C1582d.a.CatalogListItem.value(position + 1));
        holder.n0(this.items.get(position), getItemCount() % 2 != 0 && position == 0);
    }

    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public in.b onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.j(parent, "parent");
        if (viewType == 1) {
            F1 f1C = F1.c(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.i(f1C, "inflate(...)");
            return new c(f1C, this.setClickListener, this.onLongClickListener);
        }
        if (viewType == 2) {
            G1 g1C = G1.c(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.i(g1C, "inflate(...)");
            return new d(g1C, this.setClickListener, this.onLongClickListener);
        }
        if (viewType == 3) {
            H1 h1C = H1.c(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.i(h1C, "inflate(...)");
            return new e(h1C, this.setClickListener, this.onLongClickListener);
        }
        throw new IllegalArgumentException("Unknown view type: " + viewType);
    }

    public final void w(List<PlusCatalogListItem> newItems) {
        if (newItems == null) {
            return;
        }
        this.items.clear();
        this.items.addAll(newItems);
        notifyDataSetChanged();
    }
}
