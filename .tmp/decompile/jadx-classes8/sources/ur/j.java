package ur;

import R40.e;
import S2.m;
import S2.o;
import android.content.Context;
import android.text.format.DateFormat;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: YmViewHolder.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0004¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u0013\u0010\u0011\u001a\u00020\u0010*\u00020\u000bH\u0002¢\u0006\u0004\b\u0011\u0010\u0012R)\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001a\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001e\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010 \u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u001d¨\u0006!"}, d2 = {"Lur/j;", "Landroidx/recyclerview/widget/RecyclerView$F;", "Landroid/view/View;", "itemView", "Lkotlin/Function2;", "", "", "", "listener", "<init>", "(Landroid/view/View;Lkotlin/jvm/functions/Function2;)V", "Lur/h;", "item", "p0", "(Lur/h;)V", "v0", "LR40/e;", "u0", "(Lur/h;)LR40/e;", "C", "Lkotlin/jvm/functions/Function2;", "getListener", "()Lkotlin/jvm/functions/Function2;", "Landroid/widget/TextView;", "D", "Landroid/widget/TextView;", "yearView", "Ljava/text/SimpleDateFormat;", "E", "Ljava/text/SimpleDateFormat;", "yearSimpleDateFormat", "F", "monthSimpleDateFormat", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class j extends RecyclerView.F {

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public final Function2<Integer, Boolean, Unit> listener;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public final TextView yearView;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public final SimpleDateFormat yearSimpleDateFormat;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public final SimpleDateFormat monthSimpleDateFormat;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public j(View view, Function2<? super Integer, ? super Boolean, Unit> function2) {
        super(view);
        Intrinsics.j(view, "itemView");
        Intrinsics.j(function2, "listener");
        this.listener = function2;
        View viewFindViewById = view.findViewById(m.I1);
        Intrinsics.i(viewFindViewById, "findViewById(...)");
        this.yearView = (TextView) viewFindViewById;
        this.yearSimpleDateFormat = new SimpleDateFormat(DateFormat.getBestDateTimePattern(Locale.getDefault(), "y"), Locale.getDefault());
        this.monthSimpleDateFormat = new SimpleDateFormat(DateFormat.getBestDateTimePattern(Locale.getDefault(), "MMM"), Locale.getDefault());
    }

    public static final void q0(j jVar, YmPickerItem ymPickerItem, View view) {
        jVar.listener.invoke(Integer.valueOf(ymPickerItem.getYearItem() ? ymPickerItem.getYear() : ymPickerItem.getMonth()), Boolean.valueOf(ymPickerItem.getLeap()));
    }

    public final void p0(final YmPickerItem item) {
        String strValueOf;
        Intrinsics.j(item, "item");
        TextView textView = this.yearView;
        if (item.getYearItem()) {
            strValueOf = String.valueOf(item.getYear());
        } else if (item.getLunar() && item.getLeap()) {
            strValueOf = ((RecyclerView.F) this).itemView.getResources().getString(o.p) + item.getMonth();
        } else {
            strValueOf = String.valueOf(item.getMonth());
        }
        textView.setText(strValueOf);
        if (item.getSelected()) {
            ((RecyclerView.F) this).itemView.setOnClickListener(null);
        } else {
            ((RecyclerView.F) this).itemView.setOnClickListener(new View.OnClickListener() { // from class: ur.i
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    j.q0(this.C, item, view);
                }
            });
        }
        v0(item);
    }

    public final R40.e u0(YmPickerItem ymPickerItem) {
        R40.e eVarC = e.a.c(R40.e.F, false, 1, (Object) null);
        return ymPickerItem.getYearItem() ? eVarC.t(ymPickerItem.getYear()) : eVarC.s(ymPickerItem.getMonth(), false);
    }

    public final void v0(YmPickerItem item) {
        P40.a.p(P40.a.a, this.yearView, (String) null, 2, (Object) null);
        Context context = ((RecyclerView.F) this).itemView.getContext();
        TextView textView = this.yearView;
        ArrayList arrayList = new ArrayList();
        if (item.getSelected()) {
            String string = context.getString(o.g);
            Intrinsics.i(string, "getString(...)");
            arrayList.add(string);
        }
        if (item.getLunar() && item.getLeap()) {
            String string2 = ((RecyclerView.F) this).itemView.getResources().getString(o.p);
            Intrinsics.i(string2, "getString(...)");
            arrayList.add(string2);
        }
        SimpleDateFormat simpleDateFormat = item.getYearItem() ? this.yearSimpleDateFormat : this.monthSimpleDateFormat;
        R40.e eVarU0 = u0(item);
        Intrinsics.g(context);
        arrayList.add(eVarU0.a(context, simpleDateFormat).toString());
        textView.setContentDescription(CollectionsKt.joinToString$default(arrayList, ", ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null));
    }
}
