package in;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.kakao.talk.bubble.plusleverage.model.component.PlusCatalogListItem;
import com.kakao.talk.bubble.plusleverage.model.component.PlusLink;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PlusCatalogListAdapter.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\b'\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u001c\u0010\b\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\u00070\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H&¢\u0006\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0003\u001a\u00020\u00028\u0014X\u0094\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR0\u0010\b\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\u00070\u00048\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"¨\u0006#"}, d2 = {"Lin/b;", "Landroidx/recyclerview/widget/RecyclerView$F;", "LH5/a;", "binding", "Lkotlin/Function2;", "Landroid/view/View;", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusLink;", "", "setClickListener", "Landroid/view/View$OnLongClickListener;", "onLongClickListener", "<init>", "(LH5/a;Lkotlin/jvm/functions/Function2;Landroid/view/View$OnLongClickListener;)V", "", "tag", "u0", "(Ljava/lang/String;)V", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusCatalogListItem;", "item", "", "needToResize", "n0", "(Lcom/kakao/talk/bubble/plusleverage/model/component/PlusCatalogListItem;Z)V", "C", "LH5/a;", "getBinding", "()LH5/a;", "D", "Lkotlin/jvm/functions/Function2;", "q0", "()Lkotlin/jvm/functions/Function2;", "E", "Landroid/view/View$OnLongClickListener;", "p0", "()Landroid/view/View$OnLongClickListener;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class b extends RecyclerView.F {

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public final H5.a binding;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public final Function2<View, PlusLink, Unit> setClickListener;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public final View.OnLongClickListener onLongClickListener;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public b(H5.a aVar, Function2<? super View, ? super PlusLink, Unit> function2, View.OnLongClickListener onLongClickListener) {
        super(aVar.getRoot());
        Intrinsics.j(aVar, "binding");
        Intrinsics.j(function2, "setClickListener");
        this.binding = aVar;
        this.setClickListener = function2;
        this.onLongClickListener = onLongClickListener;
    }

    public abstract void n0(PlusCatalogListItem item, boolean needToResize);

    /* JADX INFO: renamed from: p0, reason: from getter */
    public final View.OnLongClickListener getOnLongClickListener() {
        return this.onLongClickListener;
    }

    public final Function2<View, PlusLink, Unit> q0() {
        return this.setClickListener;
    }

    public final void u0(String tag) {
        Intrinsics.j(tag, "tag");
        ((RecyclerView.F) this).itemView.setTag(com.kakao.talk.bubble.plusleverage.view.content.n.INSTANCE.a(), tag);
    }
}
