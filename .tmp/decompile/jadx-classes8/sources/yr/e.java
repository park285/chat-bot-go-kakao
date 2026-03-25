package yr;

import S2.j;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import r50.i;

/* JADX INFO: compiled from: KeypadNumberItemHolder.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000  2\u00020\u0001:\u0001!B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0003\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ7\u0010\u0015\u001a\u00020\n2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0012\u001a\u00020\b2\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\n0\u0013¢\u0006\u0004\b\u0015\u0010\u0016R\u001c\u0010\u001b\u001a\n \u0018*\u0004\u0018\u00010\u00170\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001f\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006\""}, d2 = {"Lyr/e;", "Landroidx/recyclerview/widget/RecyclerView$F;", "LQp/h;", "binding", "<init>", "(LQp/h;)V", "", "size", "", "colorResId", "", "v0", "(FI)V", "u0", "()V", "", "", "numberSource", "position", "Lkotlin/Function1;", "onClick", "p0", "(Ljava/util/List;ILkotlin/jvm/functions/Function1;)V", "Landroid/content/Context;", "kotlin.jvm.PlatformType", "C", "Landroid/content/Context;", "context", "Landroid/widget/TextView;", "D", "Landroid/widget/TextView;", "textView", "E", "a", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class e extends RecyclerView.F {

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int F = 8;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public final TextView textView;

    /* JADX INFO: renamed from: yr.e$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: KeypadNumberItemHolder.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lyr/e$a;", "", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "Landroidx/recyclerview/widget/RecyclerView$F;", "a", "(Landroid/view/ViewGroup;)Landroidx/recyclerview/widget/RecyclerView$F;", "", "POSITION_LAST_NUMBER", "I", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final RecyclerView.F a(ViewGroup parent) {
            Intrinsics.j(parent, "parent");
            Qp.h hVarC = Qp.h.c(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.i(hVarC, "inflate(...)");
            return new e(hVarC);
        }

        public Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(Qp.h hVar) {
        super(hVar.getRoot());
        Intrinsics.j(hVar, "binding");
        this.context = hVar.getRoot().getContext();
        TextView textView = hVar.b;
        Intrinsics.i(textView, "text");
        this.textView = textView;
        u0();
        P40.a aVar = P40.a.a;
        View view = ((RecyclerView.F) this).itemView;
        Intrinsics.i(view, "itemView");
        P40.a.p(aVar, view, (String) null, 2, (Object) null);
    }

    public static final void q0(Function1 function1, char c, View view) {
        function1.invoke(Character.valueOf(c));
    }

    private final void u0() {
        i iVar = i.a;
        Intrinsics.i(this.context, "context");
        int iE = wx0.b.e((iVar.l(r1) / 3.0f) * 0.47f);
        int dimensionPixelSize = this.context.getResources().getDimensionPixelSize(Kp.f.b);
        ViewGroup.LayoutParams layoutParams = this.textView.getLayoutParams();
        if (layoutParams != null) {
            if (iE > dimensionPixelSize) {
                iE = dimensionPixelSize;
            }
            layoutParams.height = iE;
        }
    }

    private final void v0(float size, int colorResId) {
        this.textView.setTextSize(2, size);
        this.textView.setTextColor(D2.b.getColor(this.context, colorResId));
    }

    public static /* synthetic */ void w0(e eVar, float f, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = j.l0;
        }
        eVar.v0(f, i);
    }

    public final void p0(List<Character> numberSource, int position, final Function1<? super Character, Unit> onClick) {
        Intrinsics.j(numberSource, "numberSource");
        Intrinsics.j(onClick, "onClick");
        if (position == 10) {
            position--;
        }
        final char cCharValue = numberSource.get(position).charValue();
        w0(this, 22.0f, 0, 2, null);
        this.textView.setText(String.valueOf(cCharValue));
        this.textView.setOnClickListener(new View.OnClickListener() { // from class: yr.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                e.q0(onClick, cCharValue, view);
            }
        });
        TextView textView = this.textView;
        Context context = this.context;
        Intrinsics.i(context, "context");
        textView.setBackground(W40.d.f(context, Kp.g.a));
    }
}
