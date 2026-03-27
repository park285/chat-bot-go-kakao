package com.kakao.talk.core.ui.widget.dialog.picker.yearmonth;

import P40.a;
import R40.e;
import S2.o;
import android.content.Context;
import android.content.res.Resources;
import android.text.format.DateFormat;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.kakao.talk.core.ui.widget.dialog.picker.yearmonth.TdYearMonthPicker;
import java.text.SimpleDateFormat;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import nr.B;
import ur.g;
import wx0.b;

/* JADX INFO: compiled from: TdYearMonthPicker.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007B#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0006\u0010\nJ\u001d\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 R?\u0010*\u001a\u001f\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\u000f\u0018\u00010!8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R$\u00100\u001a\u00020\u000b2\u0006\u0010+\u001a\u00020\u000b8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u0014\u00104\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u00108\u001a\u0002058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0014\u0010<\u001a\u0002098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0014\u0010>\u001a\u0002098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010;R\u0014\u0010A\u001a\u00020\r8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b?\u0010@¨\u0006B"}, d2 = {"Lcom/kakao/talk/core/ui/widget/dialog/picker/yearmonth/TdYearMonthPicker;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "LR40/e;", "day", "", "longSelector", "", "i", "(LR40/e;Z)V", "j", "()V", "year", "h", "(I)V", "month", "leaf", "g", "(IZ)V", "k", "(LR40/e;)V", "", "yearMonthTitle", "l", "(Ljava/lang/String;)V", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "C", "Lkotlin/jvm/functions/Function1;", "getOnComplete", "()Lkotlin/jvm/functions/Function1;", "setOnComplete", "(Lkotlin/jvm/functions/Function1;)V", "onComplete", "value", "D", "LR40/e;", "getCurrentDay", "()LR40/e;", "currentDay", "Lnr/B;", "E", "Lnr/B;", "binding", "Ljava/text/SimpleDateFormat;", "F", "Ljava/text/SimpleDateFormat;", "titleFormatter", "Lur/g;", "G", "Lur/g;", "yearAdapter", "H", "monthAdapter", "getLunar", "()Z", "lunar", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class TdYearMonthPicker extends FrameLayout {

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public Function1<? super e, Unit> onComplete;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public e currentDay;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public final B binding;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public final SimpleDateFormat titleFormatter;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    public final g yearAdapter;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    public final g monthAdapter;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TdYearMonthPicker(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.j(context, "context");
    }

    public static final Unit d(TdYearMonthPicker tdYearMonthPicker, int i, boolean z) {
        tdYearMonthPicker.h(i);
        return Unit.a;
    }

    public static final Unit e(TdYearMonthPicker tdYearMonthPicker, int i, boolean z) {
        tdYearMonthPicker.g(i, z);
        return Unit.a;
    }

    public static final void f(TdYearMonthPicker tdYearMonthPicker, View view) {
        Function1<? super e, Unit> function1 = tdYearMonthPicker.onComplete;
        if (function1 != null) {
            function1.invoke(tdYearMonthPicker.currentDay);
        }
    }

    private final boolean getLunar() {
        return this.currentDay.h();
    }

    public final void g(int month, boolean leaf) {
        e eVarS = this.currentDay.s(month, leaf);
        this.currentDay = eVarS;
        k(eVarS);
        this.monthAdapter.H(e.m(this.currentDay, false, 1, (Object) null), e.j(this.currentDay, false, 1, (Object) null), getLunar(), leaf, true);
    }

    public final e getCurrentDay() {
        return this.currentDay;
    }

    public final Function1<e, Unit> getOnComplete() {
        return this.onComplete;
    }

    public final void h(int year) {
        e eVarT = this.currentDay.t(year);
        this.currentDay = eVarT;
        k(eVarT);
        int iM = e.m(this.currentDay, false, 1, (Object) null);
        this.yearAdapter.I(iM, getLunar(), true);
        this.monthAdapter.H(iM, e.j(this.currentDay, false, 1, (Object) null), getLunar(), false, true);
    }

    public final void i(e day, boolean longSelector) {
        Intrinsics.j(day, "day");
        int iE = b.e((longSelector ? 147.0f : 60.0f) * Resources.getSystem().getDisplayMetrics().density);
        this.monthAdapter.C(iE);
        this.yearAdapter.C(iE);
        this.currentDay = day;
        k(day);
        int iM = e.m(day, false, 1, (Object) null);
        this.yearAdapter.I(iM, getLunar(), true);
        this.monthAdapter.H(iM, e.j(day, false, 1, (Object) null), getLunar(), day.g(), true);
    }

    public final void j() {
        a aVar = a.a;
        LinearLayout linearLayout = this.binding.e;
        Intrinsics.i(linearLayout, "titleContainer");
        a.p(aVar, linearLayout, (String) null, 2, (Object) null);
    }

    public final void k(e day) {
        Context context = getContext();
        Intrinsics.i(context, "getContext(...)");
        CharSequence charSequenceA = day.a(context, this.titleFormatter);
        this.binding.h.setText(charSequenceA);
        l(charSequenceA.toString());
    }

    public final void l(String yearMonthTitle) {
        LinearLayout linearLayout = this.binding.e;
        ArrayList arrayList = new ArrayList();
        arrayList.add(yearMonthTitle);
        String string = getContext().getString(o.e);
        Intrinsics.i(string, "getString(...)");
        arrayList.add(string);
        String string2 = getContext().getString(o.f);
        Intrinsics.i(string2, "getString(...)");
        arrayList.add(string2);
        linearLayout.setContentDescription(CollectionsKt.joinToString$default(arrayList, ", ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null));
    }

    public final void setOnComplete(Function1<? super e, Unit> function1) {
        this.onComplete = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TdYearMonthPicker(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.j(context, "context");
        ZonedDateTime zonedDateTimeNow = ZonedDateTime.now();
        Intrinsics.i(zonedDateTimeNow, "now(...)");
        this.currentDay = new e(zonedDateTimeNow, false);
        B bC = B.c(LayoutInflater.from(getContext()), this, true);
        Intrinsics.i(bC, "inflate(...)");
        this.binding = bC;
        this.titleFormatter = new SimpleDateFormat(DateFormat.getBestDateTimePattern(Locale.getDefault(), "MMMMy"), Locale.getDefault());
        g gVar = new g(new Function2() { // from class: ur.a
            public final Object invoke(Object obj, Object obj2) {
                return TdYearMonthPicker.d(this.C, ((Integer) obj).intValue(), ((Boolean) obj2).booleanValue());
            }
        });
        this.yearAdapter = gVar;
        g gVar2 = new g(new Function2() { // from class: ur.b
            public final Object invoke(Object obj, Object obj2) {
                return TdYearMonthPicker.e(this.C, ((Integer) obj).intValue(), ((Boolean) obj2).booleanValue());
            }
        });
        this.monthAdapter = gVar2;
        bC.e.setOnClickListener(new View.OnClickListener() { // from class: ur.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TdYearMonthPicker.f(this.C, view);
            }
        });
        bC.g.setAdapter(gVar);
        bC.d.setAdapter(gVar2);
        j();
    }
}
