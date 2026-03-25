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
import android.widget.LinearLayout;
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
import nr.z;
import tr.m;
import tr.s;

/* JADX INFO: compiled from: TdShortDateTimePickerDialog.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001:\u0001GB1\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0012\u0010\u000eJ\u000f\u0010\u0013\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0013\u0010\u000eJ\u0019\u0010\u0016\u001a\u00020\f2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u0019\u001a\u00020\u00182\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ+\u0010 \u001a\u00020\u001f2\u0006\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010$\u001a\u00020\f2\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b$\u0010%J\u001f\u0010(\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b(\u0010)R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b\u0005\u00100R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0016\u0010:\u001a\u0002078\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b8\u00109R$\u0010A\u001a\u00020;2\u0006\u0010<\u001a\u00020;8\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b=\u0010>\"\u0004\b?\u0010@R\u0014\u0010D\u001a\u00020&8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bB\u0010CR\u0014\u0010F\u001a\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bE\u0010-¨\u0006H"}, d2 = {"Ltr/x;", "Landroidx/fragment/app/l;", "LR40/e;", "day", "", "isStart", "Ltr/b;", "listener", "", "minuteInterval", "<init>", "(LR40/e;ZLtr/b;I)V", "", "Q3", "()V", "N3", "L3", "(LR40/e;)V", "onConfirm", "J3", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "Ljava/time/ZonedDateTime;", "time", "G3", "(LR40/e;Ljava/time/ZonedDateTime;)V", "C", "LR40/e;", "getDay", "()LR40/e;", "D", "Z", "()Z", "E", "Ltr/b;", "getListener", "()Ltr/b;", "F", "I", "Lnr/z;", "G", "Lnr/z;", "binding", "Ltr/x$a;", "value", "H", "Ltr/x$a;", "M3", "(Ltr/x$a;)V", "selectType", "E3", "()Ljava/time/ZonedDateTime;", "selectedDateTime", "F3", "ymSelectedDay", "a", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class x extends androidx.fragment.app.l {

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public final R40.e day;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public final boolean isStart;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public final InterfaceC3278b listener;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public final int minuteInterval;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    public z binding;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    public a selectType;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: TdShortDateTimePickerDialog.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Ltr/x$a;", "", "<init>", "(Ljava/lang/String;I)V", "DATE", "YM", "TIME", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;
        public static final a DATE = new a("DATE", 0);
        public static final a YM = new a("YM", 1);
        public static final a TIME = new a("TIME", 2);

        private static final /* synthetic */ a[] $values() {
            return new a[]{DATE, YM, TIME};
        }

        static {
            a[] aVarArr$values = $values();
            $VALUES = aVarArr$values;
            $ENTRIES = EnumEntriesKt.a(aVarArr$values);
        }

        private a(String str, int i) {
        }

        public static EnumEntries<a> getEntries() {
            return $ENTRIES;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }
    }

    /* JADX INFO: compiled from: TdShortDateTimePickerDialog.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[a.values().length];
            try {
                iArr[a.DATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[a.TIME.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[a.YM.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    /* JADX INFO: compiled from: TdShortDateTimePickerDialog.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class c extends FunctionReferenceImpl implements Function1<R40.e, Unit> {
        public c(Object obj) {
            super(1, obj, x.class, "onYMSelectComplete", "onYMSelectComplete(Lcom/kakao/talkx/calendar/TalkCalendarDay;)V", 0);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final void a(R40.e eVar) throws NoWhenBranchMatchedException {
            Intrinsics.j(eVar, "p0");
            ((x) ((CallableReference) this).receiver).L3(eVar);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public /* bridge */ /* synthetic */ Object invoke(Object obj) throws NoWhenBranchMatchedException {
            a((R40.e) obj);
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: View.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001JW\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"tr/x$d", "Landroid/view/View$OnLayoutChangeListener;", "Landroid/view/View;", "view", "", "left", "top", "right", "bottom", "oldLeft", "oldTop", "oldRight", "oldBottom", "", "onLayoutChange", "(Landroid/view/View;IIIIIIII)V", "core-ktx_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class d implements View.OnLayoutChangeListener {
        public final /* synthetic */ D D;

        public d(D d) {
            this.D = d;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int left, int top, int right, int bottom, int oldLeft, int oldTop, int oldRight, int oldBottom) {
            view.removeOnLayoutChangeListener(this);
            z zVar = x.this.binding;
            z zVar2 = null;
            if (zVar == null) {
                Intrinsics.B("binding");
                zVar = null;
            }
            int height = zVar.f.getHeight();
            z zVar3 = x.this.binding;
            if (zVar3 == null) {
                Intrinsics.B("binding");
            } else {
                zVar2 = zVar3;
            }
            if (height < zVar2.f.getChildAt(0).getHeight()) {
                this.D.l(true);
            }
        }
    }

    public x() {
        this(null, false, null, 0, 15, null);
    }

    private final ZonedDateTime E3() {
        z zVar = this.binding;
        z zVar2 = null;
        if (zVar == null) {
            Intrinsics.B("binding");
            zVar = null;
        }
        ZonedDateTime currentDate = zVar.h.getCurrentDate();
        z zVar3 = this.binding;
        if (zVar3 == null) {
            Intrinsics.B("binding");
        } else {
            zVar2 = zVar3;
        }
        ZonedDateTime zonedDateTimeWithMinute = ZonedDateTime.from((TemporalAccessor) zVar2.e.getSelectedDay().c()).withHour(currentDate.getHour()).withMinute(currentDate.getMinute());
        Intrinsics.i(zonedDateTimeWithMinute, "withMinute(...)");
        return zonedDateTimeWithMinute;
    }

    private final R40.e F3() {
        z zVar = this.binding;
        if (zVar == null) {
            Intrinsics.B("binding");
            zVar = null;
        }
        return zVar.k.getCurrentDay();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void H3(z zVar, x xVar, View view) throws NoWhenBranchMatchedException {
        TdYearMonthPicker tdYearMonthPicker = zVar.k;
        z zVar2 = xVar.binding;
        if (zVar2 == null) {
            Intrinsics.B("binding");
            zVar2 = null;
        }
        tdYearMonthPicker.i(zVar2.e.getCurrentDate(), false);
        xVar.M3(a.YM);
    }

    public static final void I3(x xVar, View view) {
        xVar.J3();
    }

    private final void J3() {
        InterfaceC3278b interfaceC3278b = this.listener;
        if (interfaceC3278b != null) {
            interfaceC3278b.onCanceled();
        }
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void L3(R40.e day) throws NoWhenBranchMatchedException {
        z zVar = this.binding;
        if (zVar == null) {
            Intrinsics.B("binding");
            zVar = null;
        }
        TalkCalendarView.q(zVar.e, day, false, 2, null);
        M3(a.DATE);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void N3() throws NoWhenBranchMatchedException {
        int i;
        z zVar = this.binding;
        z zVar2 = null;
        if (zVar == null) {
            Intrinsics.B("binding");
            zVar = null;
        }
        Button button = zVar.d.b;
        a aVar = this.selectType;
        int[] iArr = b.a;
        int i2 = iArr[aVar.ordinal()];
        button.setText(i2 != 1 ? i2 != 2 ? "" : button.getResources().getString(S2.o.a) : button.getResources().getString(S2.o.b));
        Intrinsics.g(button);
        s50.h.p(button, this.selectType != a.YM);
        button.setOnClickListener(new View.OnClickListener() { // from class: tr.v
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws NoWhenBranchMatchedException {
                x.O3(this.C, view);
            }
        });
        z zVar3 = this.binding;
        if (zVar3 == null) {
            Intrinsics.B("binding");
        } else {
            zVar2 = zVar3;
        }
        Button button2 = zVar2.d.d;
        Resources resources = button2.getResources();
        int i3 = iArr[this.selectType.ordinal()];
        if (i3 == 1) {
            i = S2.o.x;
        } else if (i3 == 2) {
            i = S2.o.d;
        } else {
            if (i3 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            i = S2.o.z;
        }
        button2.setText(resources.getString(i));
        button2.setOnClickListener(new View.OnClickListener() { // from class: tr.w
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws NoWhenBranchMatchedException {
                x.P3(this.C, view);
            }
        });
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void O3(x xVar, View view) throws NoWhenBranchMatchedException {
        int i = b.a[xVar.selectType.ordinal()];
        if (i == 1) {
            xVar.J3();
        } else {
            if (i != 2) {
                return;
            }
            xVar.M3(a.DATE);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void P3(x xVar, View view) throws NoWhenBranchMatchedException {
        int i = b.a[xVar.selectType.ordinal()];
        if (i == 1) {
            xVar.M3(a.TIME);
        } else if (i == 2) {
            xVar.onConfirm();
        } else {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            xVar.L3(xVar.F3());
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void Q3() throws NoWhenBranchMatchedException {
        z zVar = this.binding;
        if (zVar == null) {
            Intrinsics.B("binding");
            zVar = null;
        }
        TalkCalendarView talkCalendarView = zVar.e;
        Intrinsics.i(talkCalendarView, "calendar");
        s50.h.q(talkCalendarView, this.selectType == a.DATE);
        TdYearMonthPicker tdYearMonthPicker = zVar.k;
        Intrinsics.i(tdYearMonthPicker, "ymSelector");
        s50.h.q(tdYearMonthPicker, this.selectType == a.YM);
        LinearLayout linearLayout = zVar.i;
        Intrinsics.i(linearLayout, "timePickerContainer");
        s50.h.q(linearLayout, this.selectType == a.TIME);
        N3();
    }

    private final void onConfirm() {
        InterfaceC3278b interfaceC3278b = this.listener;
        if (interfaceC3278b != null) {
            interfaceC3278b.P3(E3(), this.isStart);
        }
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.dismiss();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void G3(R40.e day, ZonedDateTime time) throws NoWhenBranchMatchedException {
        final z zVar = this.binding;
        z zVar2 = null;
        if (zVar == null) {
            Intrinsics.B("binding");
            zVar = null;
        }
        zVar.e.setSelectedDay(day);
        zVar.e.setOnTitleClickListener(new View.OnClickListener() { // from class: tr.t
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws NoWhenBranchMatchedException {
                x.H3(zVar, this, view);
            }
        });
        zVar.k.setOnComplete(new c(this));
        zVar.j.setText(getString(this.isStart ? S2.o.q : S2.o.o));
        zVar.h.a(time, this.minuteInterval);
        zVar.getRoot().setOnClickListener(new View.OnClickListener() { // from class: tr.u
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                x.I3(this.C, view);
            }
        });
        Button button = zVar.d.d;
        Intrinsics.i(button, "btnPositive");
        button.setVisibility(0);
        Button button2 = zVar.d.b;
        Intrinsics.i(button2, "btnNegative");
        button2.setVisibility(0);
        Button button3 = zVar.d.c;
        Intrinsics.i(button3, "btnNeutral");
        button3.setVisibility(8);
        z zVar3 = this.binding;
        if (zVar3 == null) {
            Intrinsics.B("binding");
            zVar3 = null;
        }
        D d2 = new D(null, zVar3.c, 1, null);
        z zVar4 = this.binding;
        if (zVar4 == null) {
            Intrinsics.B("binding");
            zVar4 = null;
        }
        zVar4.f.setOnScrollChangeListener(d2);
        z zVar5 = this.binding;
        if (zVar5 == null) {
            Intrinsics.B("binding");
        } else {
            zVar2 = zVar5;
        }
        ScrollView scrollView = zVar2.f;
        Intrinsics.i(scrollView, "calendarContainer");
        scrollView.addOnLayoutChangeListener(new d(d2));
        Q3();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void M3(a aVar) throws NoWhenBranchMatchedException {
        this.selectType = aVar;
        Q3();
    }

    public void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.j(newConfig, "newConfig");
        super/*androidx.fragment.app.Fragment*/.onConfigurationChanged(newConfig);
        s.Companion companion = s.INSTANCE;
        Context contextRequireContext = requireContext();
        Intrinsics.i(contextRequireContext, "requireContext(...)");
        if (companion.a(contextRequireContext)) {
            dismiss();
            m.Companion companion2 = m.INSTANCE;
            Context contextRequireContext2 = requireContext();
            Intrinsics.i(contextRequireContext2, "requireContext(...)");
            companion2.b(contextRequireContext2, E3(), this.day.h(), false, this.isStart, this.listener, (64 & 64) != 0 ? 5 : 0).show(getParentFragmentManager(), "TalkCalendarSelector");
        }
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

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) throws NoWhenBranchMatchedException {
        Intrinsics.j(inflater, "inflater");
        this.binding = z.c(inflater.cloneInContext(new z.d(getActivity(), S2.p.s0)), container, false);
        R40.e eVar = this.day;
        G3(eVar, eVar.c());
        z zVar = this.binding;
        if (zVar == null) {
            Intrinsics.B("binding");
            zVar = null;
        }
        ConstraintLayout root = zVar.getRoot();
        Intrinsics.i(root, "getRoot(...)");
        return root;
    }

    public /* synthetic */ x(R40.e eVar, boolean z, InterfaceC3278b interfaceC3278b, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i2 & 1) != 0) {
            ZonedDateTime zonedDateTimeNow = ZonedDateTime.now();
            Intrinsics.i(zonedDateTimeNow, "now(...)");
            eVar = new R40.e(zonedDateTimeNow, false);
        }
        this(eVar, (i2 & 2) != 0 ? true : z, (i2 & 4) != 0 ? null : interfaceC3278b, (i2 & 8) != 0 ? 5 : i);
    }

    public x(R40.e eVar, boolean z, InterfaceC3278b interfaceC3278b, int i) {
        Intrinsics.j(eVar, "day");
        this.day = eVar;
        this.isStart = z;
        this.listener = interfaceC3278b;
        this.minuteInterval = i;
        this.selectType = a.DATE;
    }
}
