package tr;

import Br.D;
import android.R;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.ScrollView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.core.ui.widget.dialog.picker.TalkCalendarView;
import com.kakao.talk.core.ui.widget.dialog.picker.yearmonth.TdYearMonthPicker;
import java.time.ZonedDateTime;
import java.time.temporal.TemporalAccessor;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import nr.y;
import tr.m;

/* JADX INFO: compiled from: TdLongDateTimePickerDialog.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u0000 62\u00020\u0001:\u0002GHB1\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0010\u0010\u000eJ\u000f\u0010\u0011\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0011\u0010\u000eJ\u0019\u0010\u0014\u001a\u00020\f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0017\u001a\u00020\u00162\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J+\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020\f2\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b\"\u0010#J)\u0010&\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010%\u001a\u00020$2\b\b\u0002\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b&\u0010'J\u0017\u0010(\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b(\u0010)R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b\u0005\u00100R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0016\u0010:\u001a\u0002078\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b8\u00109R$\u0010A\u001a\u00020;2\u0006\u0010<\u001a\u00020;8\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b=\u0010>\"\u0004\b?\u0010@R\u0014\u0010D\u001a\u00020$8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bB\u0010CR\u0014\u0010F\u001a\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bE\u0010-¨\u0006I"}, d2 = {"Ltr/s;", "Landroidx/fragment/app/l;", "LR40/e;", "day", "", "isStart", "Ltr/b;", "listener", "", "minuteInterval", "<init>", "(LR40/e;ZLtr/b;I)V", "", "T3", "()V", "Q3", "onConfirm", "N3", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "Ljava/time/ZonedDateTime;", "time", "H3", "(LR40/e;Ljava/time/ZonedDateTime;I)V", "O3", "(LR40/e;)V", "C", "LR40/e;", "getDay", "()LR40/e;", "D", "Z", "()Z", "E", "Ltr/b;", "getListener", "()Ltr/b;", "F", "I", "Lnr/y;", "G", "Lnr/y;", "binding", "Ltr/s$b;", "value", "H", "Ltr/s$b;", "P3", "(Ltr/s$b;)V", "selectType", "F3", "()Ljava/time/ZonedDateTime;", "selectedDateTime", "G3", "ymSelectedDay", "a", "b", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class s extends androidx.fragment.app.l {

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int J = 8;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public final R40.e day;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public final boolean isStart;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public final InterfaceC3278b listener;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public final int minuteInterval;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    public y binding;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    public b selectType;

    /* JADX INFO: renamed from: tr.s$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: TdLongDateTimePickerDialog.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Ltr/s$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "a", "(Landroid/content/Context;)Z", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean a(Context context) {
            Intrinsics.j(context, "context");
            return r50.i.a.d(context) >= wx0.b.e(Resources.getSystem().getDisplayMetrics().density * 530.0f);
        }

        public Companion() {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: TdLongDateTimePickerDialog.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Ltr/s$b;", "", "<init>", "(Ljava/lang/String;I)V", "DATE_TIME", "YM", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ b[] $VALUES;
        public static final b DATE_TIME = new b("DATE_TIME", 0);
        public static final b YM = new b("YM", 1);

        private static final /* synthetic */ b[] $values() {
            return new b[]{DATE_TIME, YM};
        }

        static {
            b[] bVarArr$values = $values();
            $VALUES = bVarArr$values;
            $ENTRIES = EnumEntriesKt.a(bVarArr$values);
        }

        private b(String str, int i) {
        }

        public static EnumEntries<b> getEntries() {
            return $ENTRIES;
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) $VALUES.clone();
        }
    }

    /* JADX INFO: compiled from: TdLongDateTimePickerDialog.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class c {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[b.values().length];
            try {
                iArr[b.DATE_TIME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[b.YM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            a = iArr;
        }
    }

    /* JADX INFO: compiled from: TdLongDateTimePickerDialog.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class d extends FunctionReferenceImpl implements Function1<R40.e, Unit> {
        public d(Object obj) {
            super(1, obj, s.class, "onYMSelectComplete", "onYMSelectComplete(Lcom/kakao/talkx/calendar/TalkCalendarDay;)V", 0);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final void a(R40.e eVar) throws NoWhenBranchMatchedException {
            Intrinsics.j(eVar, "p0");
            ((s) ((CallableReference) this).receiver).O3(eVar);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public /* bridge */ /* synthetic */ Object invoke(Object obj) throws NoWhenBranchMatchedException {
            a((R40.e) obj);
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: View.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001JW\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"tr/s$e", "Landroid/view/View$OnLayoutChangeListener;", "Landroid/view/View;", "view", "", "left", "top", "right", "bottom", "oldLeft", "oldTop", "oldRight", "oldBottom", "", "onLayoutChange", "(Landroid/view/View;IIIIIIII)V", "core-ktx_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class e implements View.OnLayoutChangeListener {
        public final /* synthetic */ D D;

        public e(D d) {
            this.D = d;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int left, int top, int right, int bottom, int oldLeft, int oldTop, int oldRight, int oldBottom) {
            view.removeOnLayoutChangeListener(this);
            y yVar = s.this.binding;
            y yVar2 = null;
            if (yVar == null) {
                Intrinsics.B("binding");
                yVar = null;
            }
            int height = yVar.g.getHeight();
            y yVar3 = s.this.binding;
            if (yVar3 == null) {
                Intrinsics.B("binding");
            } else {
                yVar2 = yVar3;
            }
            if (height < yVar2.g.getChildAt(0).getHeight()) {
                this.D.l(true);
            }
        }
    }

    public s() {
        this(null, false, null, 0, 15, null);
    }

    private final ZonedDateTime F3() {
        y yVar = this.binding;
        y yVar2 = null;
        if (yVar == null) {
            Intrinsics.B("binding");
            yVar = null;
        }
        ZonedDateTime currentDate = yVar.h.getCurrentDate();
        y yVar3 = this.binding;
        if (yVar3 == null) {
            Intrinsics.B("binding");
        } else {
            yVar2 = yVar3;
        }
        ZonedDateTime zonedDateTimeWithMinute = ZonedDateTime.from((TemporalAccessor) yVar2.e.getSelectedDay().c()).withHour(currentDate.getHour()).withMinute(currentDate.getMinute());
        Intrinsics.i(zonedDateTimeWithMinute, "withMinute(...)");
        return zonedDateTimeWithMinute;
    }

    private final R40.e G3() {
        y yVar = this.binding;
        if (yVar == null) {
            Intrinsics.B("binding");
            yVar = null;
        }
        return yVar.i.getCurrentDay();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void I3(s sVar, View view) throws NoWhenBranchMatchedException {
        y yVar = sVar.binding;
        y yVar2 = null;
        if (yVar == null) {
            Intrinsics.B("binding");
            yVar = null;
        }
        TdYearMonthPicker tdYearMonthPicker = yVar.i;
        y yVar3 = sVar.binding;
        if (yVar3 == null) {
            Intrinsics.B("binding");
        } else {
            yVar2 = yVar3;
        }
        tdYearMonthPicker.i(yVar2.e.getCurrentDate(), true);
        sVar.P3(b.YM);
    }

    public static final void J3(s sVar, View view) {
        sVar.onConfirm();
    }

    public static final void L3(s sVar, View view) {
        sVar.N3();
    }

    public static final void M3(s sVar, View view) {
        sVar.N3();
    }

    private final void N3() {
        InterfaceC3278b interfaceC3278b = this.listener;
        if (interfaceC3278b != null) {
            interfaceC3278b.onCanceled();
        }
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.dismiss();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void Q3() throws NoWhenBranchMatchedException {
        int i;
        y yVar = this.binding;
        y yVar2 = null;
        if (yVar == null) {
            Intrinsics.B("binding");
            yVar = null;
        }
        Button button = yVar.d.d;
        Resources resources = button.getResources();
        int i2 = c.a[this.selectType.ordinal()];
        if (i2 == 1) {
            i = S2.o.d;
        } else {
            if (i2 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            i = S2.o.z;
        }
        button.setText(resources.getString(i));
        button.setOnClickListener(new View.OnClickListener() { // from class: tr.r
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws NoWhenBranchMatchedException {
                s.S3(this.C, view);
            }
        });
        y yVar3 = this.binding;
        if (yVar3 == null) {
            Intrinsics.B("binding");
        } else {
            yVar2 = yVar3;
        }
        Button button2 = yVar2.d.b;
        Intrinsics.i(button2, "btnNegative");
        s50.h.p(button2, this.selectType == b.DATE_TIME);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void S3(s sVar, View view) throws NoWhenBranchMatchedException {
        int i = c.a[sVar.selectType.ordinal()];
        if (i == 1) {
            sVar.onConfirm();
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            sVar.O3(sVar.G3());
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void T3() throws NoWhenBranchMatchedException {
        y yVar = this.binding;
        y yVar2 = null;
        if (yVar == null) {
            Intrinsics.B("binding");
            yVar = null;
        }
        ScrollView scrollView = yVar.g;
        Intrinsics.i(scrollView, "calendarTimeContainer");
        s50.h.q(scrollView, this.selectType == b.DATE_TIME);
        y yVar3 = this.binding;
        if (yVar3 == null) {
            Intrinsics.B("binding");
        } else {
            yVar2 = yVar3;
        }
        TdYearMonthPicker tdYearMonthPicker = yVar2.i;
        Intrinsics.i(tdYearMonthPicker, "ymSelector");
        s50.h.q(tdYearMonthPicker, this.selectType == b.YM);
        Q3();
    }

    private final void onConfirm() {
        InterfaceC3278b interfaceC3278b = this.listener;
        if (interfaceC3278b != null) {
            interfaceC3278b.P3(F3(), this.isStart);
        }
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.dismiss();
        }
    }

    public final void H3(R40.e day, ZonedDateTime time, int minuteInterval) {
        y yVar = this.binding;
        y yVar2 = null;
        if (yVar == null) {
            Intrinsics.B("binding");
            yVar = null;
        }
        TalkCalendarView talkCalendarView = yVar.e;
        talkCalendarView.setSelectedDay(day);
        talkCalendarView.setOnTitleClickListener(new View.OnClickListener() { // from class: tr.n
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws NoWhenBranchMatchedException {
                s.I3(this.C, view);
            }
        });
        y yVar3 = this.binding;
        if (yVar3 == null) {
            Intrinsics.B("binding");
            yVar3 = null;
        }
        Button button = yVar3.d.d;
        Intrinsics.i(button, "btnPositive");
        button.setVisibility(0);
        Button button2 = yVar3.d.b;
        Intrinsics.i(button2, "btnNegative");
        button2.setVisibility(0);
        Button button3 = yVar3.d.c;
        Intrinsics.i(button3, "btnNeutral");
        button3.setVisibility(8);
        yVar3.i.setOnComplete(new d(this));
        yVar3.d.d.setText(S2.o.d);
        yVar3.d.b.setText(S2.o.b);
        yVar3.d.d.setOnClickListener(new View.OnClickListener() { // from class: tr.o
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                s.J3(this.C, view);
            }
        });
        yVar3.d.b.setOnClickListener(new View.OnClickListener() { // from class: tr.p
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                s.L3(this.C, view);
            }
        });
        yVar3.h.a(time, minuteInterval);
        yVar3.getRoot().setOnClickListener(new View.OnClickListener() { // from class: tr.q
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                s.M3(this.C, view);
            }
        });
        y yVar4 = this.binding;
        if (yVar4 == null) {
            Intrinsics.B("binding");
            yVar4 = null;
        }
        D d2 = new D(null, yVar4.c, 1, null);
        y yVar5 = this.binding;
        if (yVar5 == null) {
            Intrinsics.B("binding");
            yVar5 = null;
        }
        yVar5.g.setOnScrollChangeListener(d2);
        y yVar6 = this.binding;
        if (yVar6 == null) {
            Intrinsics.B("binding");
        } else {
            yVar2 = yVar6;
        }
        ScrollView scrollView = yVar2.g;
        Intrinsics.i(scrollView, "calendarTimeContainer");
        scrollView.addOnLayoutChangeListener(new e(d2));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void O3(R40.e day) throws NoWhenBranchMatchedException {
        y yVar = this.binding;
        if (yVar == null) {
            Intrinsics.B("binding");
            yVar = null;
        }
        TalkCalendarView.q(yVar.e, day, false, 2, null);
        P3(b.DATE_TIME);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void P3(b bVar) throws NoWhenBranchMatchedException {
        this.selectType = bVar;
        T3();
    }

    public void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.j(newConfig, "newConfig");
        super/*androidx.fragment.app.Fragment*/.onConfigurationChanged(newConfig);
        Companion companion = INSTANCE;
        Context contextRequireContext = requireContext();
        Intrinsics.i(contextRequireContext, "requireContext(...)");
        if (companion.a(contextRequireContext)) {
            return;
        }
        dismiss();
        m.Companion companion2 = m.INSTANCE;
        Context contextRequireContext2 = requireContext();
        Intrinsics.i(contextRequireContext2, "requireContext(...)");
        companion2.b(contextRequireContext2, F3(), this.day.h(), false, this.isStart, this.listener, this.minuteInterval).show(getParentFragmentManager(), "TalkCalendarSelector");
    }

    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (savedInstanceState != null) {
            dismiss();
        }
    }

    public Dialog onCreateDialog(Bundle savedInstanceState) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(savedInstanceState);
        Intrinsics.i(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.requestWindowFeature(1);
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null) {
            window.setBackgroundDrawableResource(R.color.transparent);
        }
        return dialogOnCreateDialog;
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.j(inflater, "inflater");
        this.binding = y.c(inflater.cloneInContext(new z.d(getActivity(), S2.p.s0)), container, false);
        R40.e eVar = this.day;
        H3(eVar, eVar.c(), this.minuteInterval);
        y yVar = this.binding;
        if (yVar == null) {
            Intrinsics.B("binding");
            yVar = null;
        }
        ConstraintLayout root = yVar.getRoot();
        Intrinsics.i(root, "getRoot(...)");
        return root;
    }

    public /* synthetic */ s(R40.e eVar, boolean z, InterfaceC3278b interfaceC3278b, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i2 & 1) != 0) {
            ZonedDateTime zonedDateTimeNow = ZonedDateTime.now();
            Intrinsics.i(zonedDateTimeNow, "now(...)");
            eVar = new R40.e(zonedDateTimeNow, false);
        }
        this(eVar, (i2 & 2) != 0 ? true : z, (i2 & 4) != 0 ? null : interfaceC3278b, (i2 & 8) != 0 ? 5 : i);
    }

    public s(R40.e eVar, boolean z, InterfaceC3278b interfaceC3278b, int i) {
        Intrinsics.j(eVar, "day");
        this.day = eVar;
        this.isStart = z;
        this.listener = interfaceC3278b;
        this.minuteInterval = i;
        this.selectType = b.DATE_TIME;
    }
}
