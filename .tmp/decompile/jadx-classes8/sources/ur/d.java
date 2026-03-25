package ur;

import androidx.recyclerview.widget.j;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: YmDiffCallback.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\n\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\t¨\u0006\u000b"}, d2 = {"Lur/d;", "Landroidx/recyclerview/widget/j$f;", "Lur/h;", "<init>", "()V", "oldItem", "newItem", "", "b", "(Lur/h;Lur/h;)Z", "a", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class d extends j.f<YmPickerItem> {
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public boolean areContentsTheSame(YmPickerItem oldItem, YmPickerItem newItem) {
        Intrinsics.j(oldItem, "oldItem");
        Intrinsics.j(newItem, "newItem");
        return oldItem.getYear() == newItem.getYear() && oldItem.getMonth() == newItem.getMonth() && oldItem.getYearItem() == newItem.getYearItem() && oldItem.getSelected() == newItem.getSelected() && oldItem.getLunar() == newItem.getLunar() && oldItem.getLeap() == newItem.getLeap();
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public boolean areItemsTheSame(YmPickerItem oldItem, YmPickerItem newItem) {
        Intrinsics.j(oldItem, "oldItem");
        Intrinsics.j(newItem, "newItem");
        return (oldItem.getYearItem() == newItem.getYearItem() && oldItem.getYearItem()) ? oldItem.getYear() == newItem.getYear() : oldItem.getMonth() == newItem.getMonth() && oldItem.getLeap() == newItem.getLeap();
    }
}
