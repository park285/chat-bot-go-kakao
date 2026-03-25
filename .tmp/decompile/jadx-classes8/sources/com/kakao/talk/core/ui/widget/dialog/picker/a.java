package com.kakao.talk.core.ui.widget.dialog.picker;

import R40.e;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.kakao.talk.core.ui.widget.dialog.picker.b;
import java.time.ZonedDateTime;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* JADX INFO: compiled from: TalkCalendarPagerAdapter.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0017\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J/\u0010\f\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J'\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\u001a¢\u0006\u0004\b\u001d\u0010\u001eJ\u001d\u0010\"\u001a\u00020\u001a2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\t¢\u0006\u0004\b\"\u0010#J\u0015\u0010%\u001a\u00020\u001a2\u0006\u0010$\u001a\u00020\u0006¢\u0006\u0004\b%\u0010&J\u0015\u0010(\u001a\u00020\u001a2\u0006\u0010'\u001a\u00020\u0006¢\u0006\u0004\b(\u0010&J\u0015\u0010)\u001a\u00020\u001a2\u0006\u0010'\u001a\u00020\u0006¢\u0006\u0004\b)\u0010&J\u0015\u0010+\u001a\u00020\u001a2\u0006\u0010*\u001a\u00020\u0006¢\u0006\u0004\b+\u0010&J\u001f\u0010-\u001a\u00020\u001f2\u0006\u0010,\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b-\u0010.J\u001f\u00102\u001a\u00020\t2\u0006\u00100\u001a\u00020/2\u0006\u00101\u001a\u00020\u0011H\u0016¢\u0006\u0004\b2\u00103J\u0017\u00104\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0011H\u0016¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\u0006H\u0016¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00020\u001aH\u0002¢\u0006\u0004\b8\u0010\u001eR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u001d\u00109\u001a\u0004\b:\u0010;R \u0010@\u001a\b\u0012\u0004\u0012\u00020\u00160<8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0017\u0010=\u001a\u0004\b>\u0010?R$\u0010D\u001a\u0012\u0012\u0004\u0012\u00020\u001f0Aj\b\u0012\u0004\u0012\u00020\u001f`B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010CR\u0018\u0010$\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0018\u0010G\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010FR\u0018\u0010H\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010FR\u0014\u0010L\u001a\u00020I8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR*\u0010R\u001a\u00020\u001f2\u0006\u0010M\u001a\u00020\u001f8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b8\u0010N\u001a\u0004\bE\u0010O\"\u0004\bP\u0010QR\u001c\u0010U\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\f\n\u0004\bP\u0010S\u0012\u0004\bT\u0010\u001eR\u0013\u0010V\u001a\u0004\u0018\u00010\u001f8F¢\u0006\u0006\u001a\u0004\bJ\u0010O¨\u0006W"}, d2 = {"Lcom/kakao/talk/core/ui/widget/dialog/picker/a;", "Landroidx/viewpager/widget/a;", "Lcom/kakao/talk/core/ui/widget/dialog/picker/b$c;", "onDateClickListener", "<init>", "(Lcom/kakao/talk/core/ui/widget/dialog/picker/b$c;)V", "", "year", "month", "", "lunar", "leaf", "f", "(IIZZ)I", "Landroid/view/ViewGroup;", "container", "position", "", "instantiateItem", "(Landroid/view/ViewGroup;I)Ljava/lang/Object;", "Landroid/content/Context;", "context", "Lcom/kakao/talk/core/ui/widget/dialog/picker/b;", "b", "(Landroid/content/Context;I)Lcom/kakao/talk/core/ui/widget/dialog/picker/b;", "obj", "", "destroyItem", "(Landroid/view/ViewGroup;ILjava/lang/Object;)V", "a", "()V", "LR40/e;", "day", "selected", "j", "(LR40/e;Z)V", "color", "l", "(I)V", "taId", "k", "n", "showFlags", "m", "index", "c", "(IZ)LR40/e;", "Landroid/view/View;", "paramView", "paramObject", "isViewFromObject", "(Landroid/view/View;Ljava/lang/Object;)Z", "getItemPosition", "(Ljava/lang/Object;)I", "getCount", "()I", "h", "Lcom/kakao/talk/core/ui/widget/dialog/picker/b$c;", "getOnDateClickListener", "()Lcom/kakao/talk/core/ui/widget/dialog/picker/b$c;", "Ljava/util/ArrayDeque;", "Ljava/util/ArrayDeque;", "e", "()Ljava/util/ArrayDeque;", "currentViews", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "Ljava/util/ArrayList;", "selectedDates", "d", "Ljava/lang/Integer;", "dateTextAppearance", "weekDayTextAppearance", "LR40/c;", "g", "LR40/c;", "lunarCal", "value", "LR40/e;", "()LR40/e;", "i", "(LR40/e;)V", "currentDay", "I", "getShowOtherDates$annotations", "showOtherDates", "selectedDay", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class a extends androidx.viewpager.widget.a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final b.c onDateClickListener;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public Integer color;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public Integer dateTextAppearance;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public Integer weekDayTextAppearance;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final ArrayDeque<b> currentViews = new ArrayDeque<>();

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final ArrayList<e> selectedDates = new ArrayList<>();

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final R40.c lunarCal = R40.c.a;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public e currentDay = e.a.c(e.F, false, 1, (Object) null);

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public int showOtherDates = 4;

    public a(b.c cVar) {
        this.onDateClickListener = cVar;
    }

    public final void a() {
        this.selectedDates.clear();
        h();
    }

    public b b(Context context, int position) {
        Intrinsics.j(context, "context");
        return new b(context, c(position, this.currentDay.h()), this.onDateClickListener);
    }

    public e c(int index, boolean lunar) {
        if (!lunar) {
            return this.currentDay.t((index / 12) + 1900).s((index % 12) + 1, false);
        }
        ZonedDateTime zonedDateTimeP = this.lunarCal.p(this.lunarCal.f(index));
        if (zonedDateTimeP != null) {
            return new e(zonedDateTimeP, lunar);
        }
        throw new IllegalStateException("Invalid lunar date");
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final e getCurrentDay() {
        return this.currentDay;
    }

    public void destroyItem(ViewGroup container, int position, Object obj) {
        Intrinsics.j(container, "container");
        Intrinsics.j(obj, "obj");
        container.removeView((View) obj);
        TypeIntrinsics.a(this.currentViews).remove(obj);
    }

    public final ArrayDeque<b> e() {
        return this.currentViews;
    }

    public int f(int year, int month, boolean lunar, boolean leaf) {
        return lunar ? this.lunarCal.h(year, month, leaf) : ((year - 1900) * 12) + (month - 1);
    }

    public final e g() {
        if (this.selectedDates.isEmpty()) {
            return null;
        }
        return this.selectedDates.get(0);
    }

    public int getCount() {
        if (this.currentDay.h()) {
            return this.lunarCal.i();
        }
        return 1812;
    }

    public int getItemPosition(Object obj) {
        Intrinsics.j(obj, "obj");
        return -2;
    }

    public final void h() {
        Iterator<b> it = this.currentViews.iterator();
        Intrinsics.i(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().setSelectedDates(this.selectedDates);
        }
    }

    public final void i(e eVar) {
        Intrinsics.j(eVar, "value");
        boolean z = eVar.h() != this.currentDay.h();
        this.currentDay = eVar;
        if (z) {
            notifyDataSetChanged();
        }
    }

    public Object instantiateItem(ViewGroup container, int position) {
        Intrinsics.j(container, "container");
        Context context = container.getContext();
        Intrinsics.i(context, "getContext(...)");
        b bVarB = b(context, position);
        Integer num = this.color;
        if (num != null) {
            bVarB.setSelectionColor(num.intValue());
        }
        Integer num2 = this.dateTextAppearance;
        if (num2 != null) {
            bVarB.setDateTextAppearance(num2.intValue());
        }
        bVarB.setShowOtherDates(this.showOtherDates);
        bVarB.setSelectedDates(this.selectedDates);
        container.addView(bVarB);
        this.currentViews.add(bVarB);
        return bVarB;
    }

    public boolean isViewFromObject(View paramView, Object paramObject) {
        Intrinsics.j(paramView, "paramView");
        Intrinsics.j(paramObject, "paramObject");
        return paramView == paramObject;
    }

    public final void j(e day, boolean selected) {
        Intrinsics.j(day, "day");
        if (selected) {
            if (this.selectedDates.contains(day)) {
                return;
            }
            this.selectedDates.add(day);
            h();
            return;
        }
        if (this.selectedDates.contains(day)) {
            this.selectedDates.remove(day);
            h();
        }
    }

    public final void k(int taId) {
        if (taId == 0) {
            return;
        }
        this.dateTextAppearance = Integer.valueOf(taId);
        Iterator<b> it = this.currentViews.iterator();
        Intrinsics.i(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().setDateTextAppearance(taId);
        }
    }

    public final void l(int color) {
        this.color = Integer.valueOf(color);
        Iterator<b> it = this.currentViews.iterator();
        Intrinsics.i(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().setSelectionColor(color);
        }
    }

    public final void m(int showFlags) {
        this.showOtherDates = showFlags;
        Iterator<b> it = this.currentViews.iterator();
        Intrinsics.i(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().setShowOtherDates(showFlags);
        }
    }

    public final void n(int taId) {
        if (taId == 0) {
            return;
        }
        this.weekDayTextAppearance = Integer.valueOf(taId);
        Iterator<b> it = this.currentViews.iterator();
        Intrinsics.i(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().setWeekDayTextAppearance(taId);
        }
    }
}
