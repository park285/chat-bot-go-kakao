package com.kakao.talk.core.ui.widget.dialog.picker;

import R40.e;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatCheckedTextView;
import androidx.appcompat.widget.AppCompatTextView;
import java.time.DayOfWeek;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import tr.f;

/* JADX INFO: compiled from: TalkCalendarPagerView.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0011\n\u0002\u0010\u001e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0017\u0018\u0000 O2\u00020\u00012\u00020\u00022\u00020\u0003:\u00032:4B#\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\fH\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0016\u0010\u0010J\u0017\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0017\u0010\u0010J\u0017\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0019\u0010\u0010J!\u0010\u001c\u001a\u00020\u000e2\b\u0010\u001a\u001a\u0004\u0018\u00010\u00062\b\u0010\u001b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u001e\u0010\u001fJ\u001b\u0010\"\u001a\u00020\u000e2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00060 ¢\u0006\u0004\b\"\u0010#J\u0019\u0010&\u001a\u00020\u000e2\b\u0010%\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\b&\u0010'J\u0019\u0010)\u001a\u00020(2\b\u0010%\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\b)\u0010*J7\u00100\u001a\u00020\u000e2\u0006\u0010+\u001a\u00020(2\u0006\u0010,\u001a\u00020\f2\u0006\u0010-\u001a\u00020\f2\u0006\u0010.\u001a\u00020\f2\u0006\u0010/\u001a\u00020\fH\u0014¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020\u000eH\u0002¢\u0006\u0004\b2\u0010\u001fJ\u0017\u00104\u001a\u00020\u000e2\u0006\u00103\u001a\u00020\u0006H\u0002¢\u0006\u0004\b4\u00105J%\u0010:\u001a\u00020\u000e2\f\u00108\u001a\b\u0012\u0004\u0012\u000207062\u0006\u00109\u001a\u00020\u0006H\u0002¢\u0006\u0004\b:\u0010;J\u0019\u0010=\u001a\u00020(2\b\u0010<\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b=\u0010>R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u0018\u0010D\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010@R\u0018\u0010F\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010@R\u001a\u00108\u001a\b\u0012\u0004\u0012\u000207068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010HR\u001a\u0010K\u001a\b\u0012\u0004\u0012\u00020I068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010HR\u001c\u0010N\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\f\n\u0004\bL\u0010L\u0012\u0004\bM\u0010\u001f¨\u0006P"}, d2 = {"Lcom/kakao/talk/core/ui/widget/dialog/picker/b;", "Landroid/view/ViewGroup;", "Landroid/view/View$OnClickListener;", "Landroid/view/View$OnLongClickListener;", "Landroid/content/Context;", "context", "LR40/e;", "firstViewDay", "Lcom/kakao/talk/core/ui/widget/dialog/picker/b$c;", "onDateClickListener", "<init>", "(Landroid/content/Context;LR40/e;Lcom/kakao/talk/core/ui/widget/dialog/picker/b$c;)V", "", "color", "", "setSelectionColor", "(I)V", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "taId", "setWeekDayTextAppearance", "setDateTextAppearance", "showFlags", "setShowOtherDates", "min", "max", "e", "(LR40/e;LR40/e;)V", "f", "()V", "", "dates", "setSelectedDates", "(Ljava/util/Collection;)V", "Landroid/view/View;", "v", "onClick", "(Landroid/view/View;)V", "", "onLongClick", "(Landroid/view/View;)Z", "changed", "left", "top", "right", "bottom", "onLayout", "(ZIIII)V", "c", "calendar", "b", "(LR40/e;)V", "", "Lcom/kakao/talk/core/ui/widget/dialog/picker/c;", "dayViews", "temp", "a", "(Ljava/util/List;LR40/e;)V", "day", "d", "(LR40/e;)Z", "C", "LR40/e;", "D", "Lcom/kakao/talk/core/ui/widget/dialog/picker/b$c;", "E", "minDate", "F", "maxDate", "G", "Ljava/util/List;", "Ltr/f;", "H", "weekDayViews", "I", "getShowOtherDates$annotations", "showOtherDates", "J", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public class b extends ViewGroup implements View.OnClickListener, View.OnLongClickListener {
    public static final int K = 8;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public final e firstViewDay;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public final c onDateClickListener;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public e minDate;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public e maxDate;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    public final List<com.kakao.talk.core.ui.widget.dialog.picker.c> dayViews;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    public final List<f> weekDayViews;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    public int showOtherDates;

    /* JADX INFO: renamed from: com.kakao.talk.core.ui.widget.dialog.picker.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: TalkCalendarPagerView.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/kakao/talk/core/ui/widget/dialog/picker/b$b;", "Landroid/view/ViewGroup$MarginLayoutParams;", "<init>", "()V", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class C0291b extends ViewGroup.MarginLayoutParams {
        public C0291b() {
            super(-2, -2);
        }
    }

    /* JADX INFO: compiled from: TalkCalendarPagerView.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/core/ui/widget/dialog/picker/b$c;", "", "Lcom/kakao/talk/core/ui/widget/dialog/picker/c;", "dayView", "", "a", "(Lcom/kakao/talk/core/ui/widget/dialog/picker/c;)V", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface c {
        void a(com.kakao.talk.core.ui.widget.dialog.picker.c dayView);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Context context, e eVar, c cVar) {
        super(context);
        Intrinsics.j(context, "context");
        Intrinsics.j(eVar, "firstViewDay");
        this.firstViewDay = eVar;
        this.onDateClickListener = cVar;
        this.dayViews = new ArrayList();
        this.weekDayViews = new ArrayList();
        this.showOtherDates = 4;
        setClipChildren(false);
        setClipToPadding(false);
        c();
        b(eVar.f());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(List<com.kakao.talk.core.ui.widget.dialog.picker.c> dayViews, e temp) {
        e eVarA = e.F.a(temp);
        Context context = getContext();
        Intrinsics.i(context, "getContext(...)");
        AppCompatCheckedTextView cVar = new com.kakao.talk.core.ui.widget.dialog.picker.c(context, eVarA);
        cVar.setOnClickListener(this);
        cVar.setOnLongClickListener(this);
        dayViews.add(cVar);
        addView((View) cVar, new C0291b());
    }

    public final void b(e calendar) {
        for (int i = 0; i < 6; i++) {
            for (int i2 = 0; i2 < 7; i2++) {
                a(this.dayViews, calendar);
                calendar = calendar.r(1L);
            }
        }
    }

    public final void c() {
        ZonedDateTime zonedDateTimePlusDays = ZonedDateTime.now().plusDays(7 - r0.getDayOfWeek().getValue());
        for (int i = 0; i < 7; i++) {
            Context context = getContext();
            Intrinsics.i(context, "getContext(...)");
            DayOfWeek dayOfWeek = zonedDateTimePlusDays.getDayOfWeek();
            Intrinsics.i(dayOfWeek, "getDayOfWeek(...)");
            AppCompatTextView fVar = new f(context, dayOfWeek);
            fVar.setImportantForAccessibility(2);
            this.weekDayViews.add((f) fVar);
            addView(fVar);
            zonedDateTimePlusDays = zonedDateTimePlusDays.plusDays(1L);
        }
    }

    public final boolean d(e day) {
        if ((day != null ? e.e(day, false, 1, (Object) null) : 0) >= 1 && day != null) {
            return day.q(this.firstViewDay);
        }
        return false;
    }

    public final void e(e min, e max) {
        this.minDate = min;
        this.maxDate = max;
        f();
    }

    public void f() {
        for (com.kakao.talk.core.ui.widget.dialog.picker.c cVar : this.dayViews) {
            e date = cVar.getDate();
            cVar.d(this.showOtherDates, date.p(this.minDate, this.maxDate), d(date));
        }
        postInvalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        c cVar;
        com.kakao.talk.core.ui.widget.dialog.picker.c cVar2 = v instanceof com.kakao.talk.core.ui.widget.dialog.picker.c ? (com.kakao.talk.core.ui.widget.dialog.picker.c) v : null;
        if (cVar2 == null || (cVar = this.onDateClickListener) == null) {
            return;
        }
        cVar.a(cVar2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean changed, int left, int top, int right, int bottom) {
        int childCount = getChildCount();
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            int measuredWidth = childAt.getMeasuredWidth() + i;
            int measuredHeight = childAt.getMeasuredHeight() + i2;
            childAt.layout(i, i2, measuredWidth, measuredHeight);
            if (i3 % 7 == 6) {
                i = 0;
                i2 = measuredHeight;
            } else {
                i = measuredWidth;
            }
        }
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View v) {
        return false;
    }

    @Override // android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int size = View.MeasureSpec.getSize(widthMeasureSpec);
        int mode = View.MeasureSpec.getMode(widthMeasureSpec);
        int size2 = View.MeasureSpec.getSize(heightMeasureSpec);
        if (View.MeasureSpec.getMode(heightMeasureSpec) == 0 || mode == 0) {
            throw new IllegalStateException("CalendarPagerView should never be left to decide it's size");
        }
        int i = size / 7;
        int i2 = size2 / 7;
        setMeasuredDimension(size, size2);
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            getChildAt(i3).measure(View.MeasureSpec.makeMeasureSpec(i, 1073741824), View.MeasureSpec.makeMeasureSpec(i2, 1073741824));
        }
    }

    public void setDateTextAppearance(int taId) {
        Iterator<com.kakao.talk.core.ui.widget.dialog.picker.c> it = this.dayViews.iterator();
        while (it.hasNext()) {
            it.next().setTextAppearance(getContext(), taId);
        }
    }

    /* JADX WARN: Type inference failed for: r1v5, types: [android.widget.CheckedTextView, android.widget.TextView, com.kakao.talk.core.ui.widget.dialog.picker.c] */
    public final void setSelectedDates(Collection<e> dates) {
        Intrinsics.j(dates, "dates");
        Collection<e> collection = dates;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(collection, 10));
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(p50.c.n(((e) it.next()).c()).toString());
        }
        for (com.kakao.talk.core.ui.widget.dialog.picker.c cVar : this.dayViews) {
            boolean zContains = arrayList.contains(p50.c.n(cVar.getDate().c()).toString());
            cVar.setChecked(zContains);
            s50.c.d(cVar, zContains ? 1 : 0);
        }
        postInvalidate();
    }

    public final void setSelectionColor(int color) {
        Iterator<com.kakao.talk.core.ui.widget.dialog.picker.c> it = this.dayViews.iterator();
        while (it.hasNext()) {
            it.next().setSelectionColor(color);
        }
    }

    public void setShowOtherDates(int showFlags) {
        this.showOtherDates = showFlags;
        f();
    }

    public void setWeekDayTextAppearance(int taId) {
        Iterator<f> it = this.weekDayViews.iterator();
        while (it.hasNext()) {
            it.next().setTextAppearance(getContext(), taId);
        }
    }

    private static /* synthetic */ void getShowOtherDates$annotations() {
    }
}
