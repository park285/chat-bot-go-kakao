package ry0;

import D2.b;
import android.content.Context;
import android.content.res.Resources;
import android.text.SpannableString;
import android.text.style.BulletSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import es.C2248l1;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: renamed from: So.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChatBotServiceInfoFragment.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001\u0017B\u0015\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0013\u001a\u00020\u00122\n\u0010\u0010\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0011\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"LSo/a;", "Landroidx/recyclerview/widget/RecyclerView$h;", "LSo/a$a;", "", "", "items", "<init>", "(Ljava/util/List;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "v", "(Landroid/view/ViewGroup;I)LSo/a$a;", "getItemCount", "()I", "holder", "position", "", "u", "(LSo/a$a;I)V", "C", "Ljava/util/List;", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C0998a extends RecyclerView.h<C0138a> {

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public final List<String> items;

    /* JADX INFO: renamed from: So.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ChatBotServiceInfoFragment.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"LSo/a$a;", "Landroidx/recyclerview/widget/RecyclerView$F;", "Landroid/view/View;", "view", "<init>", "(LSo/a;Landroid/view/View;)V", "", "text", "", "isLastItem", "", "n0", "(Ljava/lang/String;Z)V", "Landroid/content/Context;", "context", "Landroid/text/style/BulletSpan;", "p0", "(Landroid/content/Context;)Landroid/text/style/BulletSpan;", "Les/l1;", "C", "Les/l1;", "binding", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public final class C0138a extends RecyclerView.F {

        /* JADX INFO: renamed from: C, reason: from kotlin metadata */
        public final C2248l1 binding;
        public final /* synthetic */ C0998a D;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0138a(C0998a c0998a, View view) {
            super(view);
            Intrinsics.j(view, "view");
            this.D = c0998a;
            C2248l1 c2248l1A = C2248l1.a(view);
            Intrinsics.i(c2248l1A, "bind(...)");
            this.binding = c2248l1A;
        }

        public final void n0(String text, boolean isLastItem) {
            Intrinsics.j(text, "text");
            this.binding.b.setPadding(0, 0, 0, isLastItem ? 0 : (int) (10 * Resources.getSystem().getDisplayMetrics().density));
            TextView textView = this.binding.b;
            SpannableString spannableString = new SpannableString(text);
            Context context = this.binding.getRoot().getContext();
            Intrinsics.i(context, "getContext(...)");
            spannableString.setSpan(p0(context), 0, spannableString.length(), 33);
            textView.setText(spannableString);
        }

        public final BulletSpan p0(Context context) {
            return new BulletSpan((int) (12 * Resources.getSystem().getDisplayMetrics().density), b.getColor(context, 2131100107), (int) (2 * Resources.getSystem().getDisplayMetrics().density));
        }
    }

    public C0998a(List<String> list) {
        Intrinsics.j(list, "items");
        this.items = list;
    }

    public int getItemCount() {
        return this.items.size();
    }

    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(C0138a holder, int position) {
        Intrinsics.j(holder, "holder");
        holder.n0(this.items.get(position), position == this.items.size() - 1);
    }

    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public C0138a onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.j(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(2131558822, parent, false);
        Intrinsics.i(viewInflate, "inflate(...)");
        return new C0138a(this, viewInflate);
    }
}
