package lv;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.kakao.talk.theme.widget.ThemeTextView;
import es.L7;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lv.b;
import nk.g;
import nk.p1;
import s50.h;

/* JADX INFO: compiled from: DrawerSettingItem.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\b\u0017\u0018\u00002\u00020\u0001:\u0001\u001dB\u001d\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\r\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\u000bJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\t\"\u0004\b\u0016\u0010\u0017R\"\u0010\u0005\u001a\u00020\u00048\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u000b\"\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Llv/b;", "Lnk/p1;", "", "title", "", "enableDivider", "<init>", "(Ljava/lang/CharSequence;Z)V", "n", "()Ljava/lang/CharSequence;", "y", "()Z", "C", "A", "Landroid/content/Context;", "context", "", "J", "(Landroid/content/Context;)V", "O", "Ljava/lang/CharSequence;", "q", "setTitle", "(Ljava/lang/CharSequence;)V", "P", "Z", "m", "setEnableDivider", "(Z)V", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class b extends p1 {

    /* JADX INFO: renamed from: O, reason: from kotlin metadata */
    public CharSequence title;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    public boolean enableDivider;

    /* JADX INFO: compiled from: DrawerSettingItem.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0010\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0017\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Llv/b$a;", "Lnk/g$a;", "Llv/b;", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "s", "", "w0", "(Llv/b;)V", "Les/L7;", "D", "Les/L7;", "getBinding", "()Les/L7;", "binding", "Landroid/widget/TextView;", "E", "Landroid/widget/TextView;", "titleView", "F", "Landroid/view/View;", "redDot", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class a extends g.a<b> {

        /* JADX INFO: renamed from: D, reason: from kotlin metadata */
        public final L7 binding;

        /* JADX INFO: renamed from: E, reason: from kotlin metadata */
        public final TextView titleView;

        /* JADX INFO: renamed from: F, reason: from kotlin metadata */
        public final View redDot;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(View view) {
            super(view);
            Intrinsics.j(view, "itemView");
            L7 l7A = L7.a(view);
            Intrinsics.i(l7A, "bind(...)");
            this.binding = l7A;
            ThemeTextView themeTextView = l7A.c;
            Intrinsics.i(themeTextView, "title");
            this.titleView = themeTextView;
            ImageView imageView = l7A.b;
            Intrinsics.i(imageView, "redDot");
            this.redDot = imageView;
        }

        public static final Unit x0(b bVar, View view) {
            Intrinsics.j(view, "it");
            Context context = view.getContext();
            Intrinsics.i(context, "getContext(...)");
            bVar.J(context);
            return Unit.a;
        }

        /* JADX INFO: renamed from: w0, reason: merged with bridge method [inline-methods] */
        public void n0(final b s) {
            String strValueOf;
            Intrinsics.j(s, "s");
            boolean zC = s.C();
            u0(s.getEnableDivider());
            View view = ((RecyclerView.F) this).itemView;
            view.setEnabled(zC);
            if (s.A()) {
                Intrinsics.g(view);
                h.m(view, 0L, new Function1() { // from class: lv.a
                    public final Object invoke(Object obj) {
                        return b.a.x0(s, (View) obj);
                    }
                }, 1, (Object) null);
            } else {
                Intrinsics.g(view);
                h.m(view, 0L, (Function1) null, 1, (Object) null);
            }
            view.setClickable(s.A());
            view.setFocusable(true);
            if (s.y()) {
                CharSequence title = s.getTitle();
                FrameLayout root = this.binding.getRoot();
                Intrinsics.i(root, "getRoot(...)");
                strValueOf = ((Object) title) + " " + h.c(root, 2132025710);
            } else {
                strValueOf = String.valueOf(s.getTitle());
            }
            view.setContentDescription(strValueOf);
            P40.a aVar = P40.a.a;
            View view2 = ((RecyclerView.F) this).itemView;
            Intrinsics.i(view2, "itemView");
            P40.a.p(aVar, view2, (String) null, 2, (Object) null);
            TextView textView = this.titleView;
            textView.setText(s.getTitle());
            textView.setCompoundDrawablePadding(0);
            textView.setTextColor(D2.b.getColor(((RecyclerView.F) this).itemView.getContext(), zC ? 2131102375 : 2131100104));
            this.redDot.setVisibility(s.y() ? 0 : 8);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public b() {
        CharSequence charSequence = null;
        this(charSequence, false, 3, charSequence);
    }

    public boolean A() {
        return true;
    }

    public boolean C() {
        return true;
    }

    public void J(Context context) {
        Intrinsics.j(context, "context");
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public boolean getEnableDivider() {
        return this.enableDivider;
    }

    public CharSequence n() {
        return null;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public CharSequence getTitle() {
        return this.title;
    }

    public boolean y() {
        return false;
    }

    public /* synthetic */ b(String str, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? true : z);
    }

    public b(CharSequence charSequence, boolean z) {
        super(charSequence, (String) null, z, 0, false, 26, (DefaultConstructorMarker) null);
        this.title = charSequence;
        this.enableDivider = z;
    }
}
