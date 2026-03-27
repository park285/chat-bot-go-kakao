package yr;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: KeypadViewAdapter.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\f\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u00010B\u001f\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0003\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\r\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u001a\u001a\u00020\u00152\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00150\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u001b\u0010\u001e\u001a\u00020\u00152\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00150\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ%\u0010\"\u001a\u00020\u00152\b\b\u0001\u0010 \u001a\u00020\u00062\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00150\u001c¢\u0006\u0004\b\"\u0010#J\u001b\u0010$\u001a\u00020\u00152\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b$\u0010%R\u001c\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010&R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\"\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00150\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010)R\u001c\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00150\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0018\u0010/\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.¨\u00061"}, d2 = {"Lyr/h;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Landroidx/recyclerview/widget/RecyclerView$F;", "", "", "numbers", "", "deleteIconRes", "<init>", "(Ljava/util/List;I)V", "Landroid/view/ViewGroup;", "parent", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$F;", "getItemCount", "()I", "position", "getItemViewType", "(I)I", "holder", "", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$F;I)V", "Lkotlin/Function1;", "onNumberClick", "A", "(Lkotlin/jvm/functions/Function1;)V", "Lkotlin/Function0;", "onDeleteClick", "C", "(Lkotlin/jvm/functions/Function0;)V", "textResId", "onClick", "B", "(ILkotlin/jvm/functions/Function0;)V", "E", "(Ljava/util/List;)V", "Ljava/util/List;", "D", "I", "Lkotlin/jvm/functions/Function1;", "F", "Lkotlin/jvm/functions/Function0;", "Lyr/a;", "G", "Lyr/a;", "extraOptionItem", "a", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class h extends RecyclerView.h<RecyclerView.F> {
    public static final int H = 8;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public List<Character> numbers;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public final int deleteIconRes;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public Function1<? super Character, Unit> onNumberClick;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public Function0<Unit> onDeleteClick;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    public KeypadExtraOptionItem extraOptionItem;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: KeypadViewAdapter.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\n\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lyr/h$a;", "", "", "value", "<init>", "(Ljava/lang/String;II)V", "I", "getValue", "()I", "Number", "Delete", "ExtraOption", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;
        private final int value;
        public static final a Number = new a("Number", 0, 0);
        public static final a Delete = new a("Delete", 1, 2);
        public static final a ExtraOption = new a("ExtraOption", 2, 1);

        private static final /* synthetic */ a[] $values() {
            return new a[]{Number, Delete, ExtraOption};
        }

        static {
            a[] aVarArr$values = $values();
            $VALUES = aVarArr$values;
            $ENTRIES = EnumEntriesKt.a(aVarArr$values);
        }

        private a(String str, int i, int i2) {
            this.value = i2;
        }

        public static EnumEntries<a> getEntries() {
            return $ENTRIES;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }

        public final int getValue() {
            return this.value;
        }
    }

    public /* synthetic */ h(List list, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, (i2 & 2) != 0 ? Kp.g.b : i);
    }

    public static final Unit w() {
        return Unit.a;
    }

    public static final Unit x(char c) {
        return Unit.a;
    }

    public final void A(Function1<? super Character, Unit> onNumberClick) {
        Intrinsics.j(onNumberClick, "onNumberClick");
        this.onNumberClick = onNumberClick;
        notifyDataSetChanged();
    }

    public final void B(int textResId, Function0<Unit> onClick) {
        Intrinsics.j(onClick, "onClick");
        this.extraOptionItem = new KeypadExtraOptionItem(textResId, onClick);
        notifyItemChanged(9);
    }

    public final void C(Function0<Unit> onDeleteClick) {
        Intrinsics.j(onDeleteClick, "onDeleteClick");
        this.onDeleteClick = onDeleteClick;
        notifyItemChanged(11);
    }

    public final void E(List<Character> numbers) {
        Intrinsics.j(numbers, "numbers");
        this.numbers = numbers;
        notifyDataSetChanged();
    }

    public int getItemCount() {
        return 12;
    }

    public int getItemViewType(int position) {
        return (position != 9 ? position != 11 ? a.Number : a.Delete : a.ExtraOption).getValue();
    }

    public void onBindViewHolder(RecyclerView.F holder, int position) {
        Intrinsics.j(holder, "holder");
        if (holder instanceof e) {
            ((e) holder).p0(this.numbers, position, this.onNumberClick);
        } else if (holder instanceof x40.b) {
            ((x40.b) holder).q0(this.onDeleteClick);
        } else if (holder instanceof c) {
            ((c) holder).p0(this.extraOptionItem);
        }
    }

    public RecyclerView.F onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.j(parent, "parent");
        return viewType == a.ExtraOption.getValue() ? c.INSTANCE.a(parent) : viewType == a.Delete.getValue() ? x40.b.Companion.a(parent, this.deleteIconRes) : e.INSTANCE.a(parent);
    }

    public h(List<Character> list, int i) {
        Intrinsics.j(list, "numbers");
        this.numbers = list;
        this.deleteIconRes = i;
        this.onNumberClick = new Function1() { // from class: yr.f
            public final Object invoke(Object obj) {
                return h.x(((Character) obj).charValue());
            }
        };
        this.onDeleteClick = new Function0() { // from class: yr.g
            public final Object invoke() {
                return h.w();
            }
        };
    }
}
