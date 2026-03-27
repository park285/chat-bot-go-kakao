package tr;

import Br.D;
import android.R;
import android.app.Dialog;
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
import androidx.fragment.app.FragmentActivity;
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
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import nr.z;

/* JADX INFO: compiled from: TdDatePickerDialog.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001:\u0001BB!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tB\t\b\u0016¢\u0006\u0004\b\b\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\nJ\u000f\u0010\r\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\nJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\nJ\u0019\u0010\u0011\u001a\u00020\u000b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0014\u001a\u00020\u00132\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J+\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b!\u0010\"J\u0017\u0010#\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b#\u0010\"J\u000f\u0010$\u001a\u00020\u000bH\u0002¢\u0006\u0004\b$\u0010\nJ\u000f\u0010%\u001a\u00020\u000bH\u0002¢\u0006\u0004\b%\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b\u0005\u0010,R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u0016\u00104\u001a\u0002018\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b2\u00103R$\u0010;\u001a\u0002052\u0006\u00106\u001a\u0002058\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b7\u00108\"\u0004\b9\u0010:R\u0014\u0010?\u001a\u00020<8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b=\u0010>R\u0014\u0010A\u001a\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b@\u0010)¨\u0006C"}, d2 = {"Ltr/l;", "Landroidx/fragment/app/l;", "LR40/e;", "day", "", "isStart", "Ltr/b;", "listener", "<init>", "(LR40/e;ZLtr/b;)V", "()V", "", "U3", "S3", "onConfirm", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "H3", "(LR40/e;)V", "O3", "Q3", "M3", "C", "LR40/e;", "getDay", "()LR40/e;", "D", "Z", "()Z", "E", "Ltr/b;", "getListener", "()Ltr/b;", "Lnr/z;", "F", "Lnr/z;", "binding", "Ltr/l$a;", "value", "G", "Ltr/l$a;", "P3", "(Ltr/l$a;)V", "selectType", "Ljava/time/ZonedDateTime;", "F3", "()Ljava/time/ZonedDateTime;", "selectedDateTime", "G3", "ymSelectedDay", "a", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class l extends androidx.fragment.app.l {

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public final R40.e day;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public final boolean isStart;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public final InterfaceC3278b listener;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public z binding;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    public a selectType;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: TdDatePickerDialog.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Ltr/l$a;", "", "<init>", "(Ljava/lang/String;I)V", "DATE", "YM", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;
        public static final a DATE = new a("DATE", 0);
        public static final a YM = new a("YM", 1);

        private static final /* synthetic */ a[] $values() {
            return new a[]{DATE, YM};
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

    /* JADX INFO: compiled from: TdDatePickerDialog.kt */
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
                iArr[a.YM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            a = iArr;
        }
    }

    /* JADX INFO: compiled from: TdDatePickerDialog.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class c extends FunctionReferenceImpl implements Function1<R40.e, Unit> {
        public c(Object obj) {
            super(1, obj, l.class, "onYMSelectCompleted", "onYMSelectCompleted(Lcom/kakao/talkx/calendar/TalkCalendarDay;)V", 0);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final void a(R40.e eVar) throws NoWhenBranchMatchedException {
            Intrinsics.j(eVar, "p0");
            ((l) ((CallableReference) this).receiver).O3(eVar);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public /* bridge */ /* synthetic */ Object invoke(Object obj) throws NoWhenBranchMatchedException {
            a((R40.e) obj);
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: View.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001JW\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"tr/l$d", "Landroid/view/View$OnLayoutChangeListener;", "Landroid/view/View;", "view", "", "left", "top", "right", "bottom", "oldLeft", "oldTop", "oldRight", "oldBottom", "", "onLayoutChange", "(Landroid/view/View;IIIIIIII)V", "core-ktx_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class d implements View.OnLayoutChangeListener {
        public final /* synthetic */ D D;

        public d(D d) {
            this.D = d;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int left, int top, int right, int bottom, int oldLeft, int oldTop, int oldRight, int oldBottom) {
            view.removeOnLayoutChangeListener(this);
            z zVar = l.this.binding;
            z zVar2 = null;
            if (zVar == null) {
                Intrinsics.B("binding");
                zVar = null;
            }
            int height = zVar.f.getHeight();
            z zVar3 = l.this.binding;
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

    /* JADX INFO: compiled from: View.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001JW\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"tr/l$e", "Landroid/view/View$OnLayoutChangeListener;", "Landroid/view/View;", "view", "", "left", "top", "right", "bottom", "oldLeft", "oldTop", "oldRight", "oldBottom", "", "onLayoutChange", "(Landroid/view/View;IIIIIIII)V", "core-ktx_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class e implements View.OnLayoutChangeListener {
        public final /* synthetic */ D D;

        public e(D d) {
            this.D = d;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int left, int top, int right, int bottom, int oldLeft, int oldTop, int oldRight, int oldBottom) {
            view.removeOnLayoutChangeListener(this);
            z zVar = l.this.binding;
            z zVar2 = null;
            if (zVar == null) {
                Intrinsics.B("binding");
                zVar = null;
            }
            int height = zVar.f.getHeight();
            z zVar3 = l.this.binding;
            if (zVar3 == null) {
                Intrinsics.B("binding");
                zVar3 = null;
            }
            int scrollY = height + zVar3.f.getScrollY();
            z zVar4 = l.this.binding;
            if (zVar4 == null) {
                Intrinsics.B("binding");
            } else {
                zVar2 = zVar4;
            }
            if (scrollY < zVar2.f.getChildAt(0).getHeight()) {
                this.D.l(true);
            }
        }
    }

    public l(R40.e eVar, boolean z, InterfaceC3278b interfaceC3278b) {
        Intrinsics.j(eVar, "day");
        this.day = eVar;
        this.isStart = z;
        this.listener = interfaceC3278b;
        this.selectType = a.DATE;
    }

    public static final void I3(l lVar, View view) {
        lVar.M3();
    }

    public static final void J3(l lVar, View view) {
        lVar.M3();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void L3(l lVar, View view) throws NoWhenBranchMatchedException {
        lVar.Q3();
    }

    public static final void N3(l lVar) {
        r50.i iVar = r50.i.a;
        FragmentActivity fragmentActivityRequireActivity = lVar.requireActivity();
        Intrinsics.i(fragmentActivityRequireActivity, "requireActivity(...)");
        z zVar = null;
        int iG = r50.i.g(iVar, fragmentActivityRequireActivity, false, 2, (Object) null);
        int dimensionPixelSize = lVar.getResources().getDimensionPixelSize(S2.k.i) * 2;
        z zVar2 = lVar.binding;
        if (zVar2 == null) {
            Intrinsics.B("binding");
            zVar2 = null;
        }
        int measuredHeight = zVar2.b.getMeasuredHeight();
        z zVar3 = lVar.binding;
        if (zVar3 == null) {
            Intrinsics.B("binding");
            zVar3 = null;
        }
        int iMin = Math.min(zVar3.f.getChildAt(0).getMeasuredHeight() + measuredHeight, iG - dimensionPixelSize);
        z zVar4 = lVar.binding;
        if (zVar4 == null) {
            Intrinsics.B("binding");
            zVar4 = null;
        }
        ConstraintLayout constraintLayout = zVar4.g;
        Intrinsics.i(constraintLayout, "container");
        ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        }
        ConstraintLayout.b bVar = (ConstraintLayout.b) layoutParams;
        ((ViewGroup.MarginLayoutParams) bVar).height = iMin;
        constraintLayout.setLayoutParams(bVar);
        z zVar5 = lVar.binding;
        if (zVar5 == null) {
            Intrinsics.B("binding");
            zVar5 = null;
        }
        D d2 = new D(null, zVar5.c, 1, null);
        z zVar6 = lVar.binding;
        if (zVar6 == null) {
            Intrinsics.B("binding");
            zVar6 = null;
        }
        zVar6.f.setOnScrollChangeListener(d2);
        z zVar7 = lVar.binding;
        if (zVar7 == null) {
            Intrinsics.B("binding");
        } else {
            zVar = zVar7;
        }
        ScrollView scrollView = zVar.f;
        Intrinsics.i(scrollView, "calendarContainer");
        scrollView.addOnLayoutChangeListener(lVar.new e(d2));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void S3() throws NoWhenBranchMatchedException {
        int i;
        z zVar = this.binding;
        z zVar2 = null;
        if (zVar == null) {
            Intrinsics.B("binding");
            zVar = null;
        }
        Button button = zVar.d.d;
        Resources resources = button.getResources();
        int i2 = b.a[this.selectType.ordinal()];
        if (i2 == 1) {
            i = S2.o.d;
        } else {
            if (i2 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            i = S2.o.z;
        }
        button.setText(resources.getString(i));
        button.setOnClickListener(new View.OnClickListener() { // from class: tr.k
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws NoWhenBranchMatchedException {
                l.T3(this.C, view);
            }
        });
        z zVar3 = this.binding;
        if (zVar3 == null) {
            Intrinsics.B("binding");
        } else {
            zVar2 = zVar3;
        }
        Button button2 = zVar2.d.b;
        Intrinsics.i(button2, "btnNegative");
        button2.setVisibility(this.selectType == a.DATE ? 0 : 8);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void T3(l lVar, View view) throws NoWhenBranchMatchedException {
        int i = b.a[lVar.selectType.ordinal()];
        if (i == 1) {
            lVar.onConfirm();
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            lVar.O3(lVar.G3());
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void U3() throws NoWhenBranchMatchedException {
        z zVar = this.binding;
        z zVar2 = null;
        if (zVar == null) {
            Intrinsics.B("binding");
            zVar = null;
        }
        TalkCalendarView talkCalendarView = zVar.e;
        Intrinsics.i(talkCalendarView, "calendar");
        s50.h.q(talkCalendarView, this.selectType == a.DATE);
        z zVar3 = this.binding;
        if (zVar3 == null) {
            Intrinsics.B("binding");
        } else {
            zVar2 = zVar3;
        }
        TdYearMonthPicker tdYearMonthPicker = zVar2.k;
        Intrinsics.i(tdYearMonthPicker, "ymSelector");
        s50.h.q(tdYearMonthPicker, this.selectType == a.YM);
        S3();
    }

    private final void onConfirm() {
        InterfaceC3278b interfaceC3278b = this.listener;
        if (interfaceC3278b != null) {
            ZonedDateTime zonedDateTimeFrom = ZonedDateTime.from((TemporalAccessor) F3());
            Intrinsics.i(zonedDateTimeFrom, "from(...)");
            interfaceC3278b.P3(zonedDateTimeFrom, this.isStart);
        }
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.dismiss();
        }
    }

    public final ZonedDateTime F3() {
        z zVar = this.binding;
        if (zVar == null) {
            Intrinsics.B("binding");
            zVar = null;
        }
        ZonedDateTime zonedDateTimeC = zVar.e.getSelectedDay().c();
        ZonedDateTime zonedDateTimeWithDayOfYear = this.day.c().withYear(zonedDateTimeC.getYear()).withDayOfYear(zonedDateTimeC.getDayOfYear());
        Intrinsics.i(zonedDateTimeWithDayOfYear, "withDayOfYear(...)");
        return zonedDateTimeWithDayOfYear;
    }

    public final R40.e G3() {
        z zVar = this.binding;
        if (zVar == null) {
            Intrinsics.B("binding");
            zVar = null;
        }
        return zVar.k.getCurrentDay();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void H3(R40.e day) throws NoWhenBranchMatchedException {
        z zVar = this.binding;
        z zVar2 = null;
        if (zVar == null) {
            Intrinsics.B("binding");
            zVar = null;
        }
        TalkCalendarView talkCalendarView = zVar.e;
        talkCalendarView.setSelectedDay(day);
        talkCalendarView.setOnTitleClickListener(new View.OnClickListener() { // from class: tr.h
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws NoWhenBranchMatchedException {
                l.L3(this.C, view);
            }
        });
        z zVar3 = this.binding;
        if (zVar3 == null) {
            Intrinsics.B("binding");
            zVar3 = null;
        }
        LinearLayout linearLayout = zVar3.i;
        Intrinsics.i(linearLayout, "timePickerContainer");
        s50.h.e(linearLayout);
        zVar3.k.setOnComplete(new c(this));
        Button button = zVar3.d.d;
        Intrinsics.i(button, "btnPositive");
        button.setVisibility(0);
        Button button2 = zVar3.d.b;
        Intrinsics.i(button2, "btnNegative");
        button2.setVisibility(0);
        Button button3 = zVar3.d.c;
        Intrinsics.i(button3, "btnNeutral");
        button3.setVisibility(8);
        Button button4 = zVar3.d.b;
        button4.setText(button4.getResources().getText(S2.o.b));
        button4.setOnClickListener(new View.OnClickListener() { // from class: tr.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                l.I3(this.C, view);
            }
        });
        zVar3.getRoot().setOnClickListener(new View.OnClickListener() { // from class: tr.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                l.J3(this.C, view);
            }
        });
        z zVar4 = this.binding;
        if (zVar4 == null) {
            Intrinsics.B("binding");
            zVar4 = null;
        }
        D d2 = new D(null, zVar4.c, 1, null);
        z zVar5 = this.binding;
        if (zVar5 == null) {
            Intrinsics.B("binding");
            zVar5 = null;
        }
        zVar5.f.setOnScrollChangeListener(d2);
        z zVar6 = this.binding;
        if (zVar6 == null) {
            Intrinsics.B("binding");
        } else {
            zVar2 = zVar6;
        }
        ScrollView scrollView = zVar2.f;
        Intrinsics.i(scrollView, "calendarContainer");
        scrollView.addOnLayoutChangeListener(new d(d2));
        U3();
    }

    public final void M3() {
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
    public final void O3(R40.e day) throws NoWhenBranchMatchedException {
        z zVar = this.binding;
        if (zVar == null) {
            Intrinsics.B("binding");
            zVar = null;
        }
        TalkCalendarView.q(zVar.e, day, false, 2, null);
        P3(a.DATE);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void P3(a aVar) throws NoWhenBranchMatchedException {
        this.selectType = aVar;
        U3();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void Q3() throws NoWhenBranchMatchedException {
        z zVar = this.binding;
        z zVar2 = null;
        if (zVar == null) {
            Intrinsics.B("binding");
            zVar = null;
        }
        TdYearMonthPicker tdYearMonthPicker = zVar.k;
        z zVar3 = this.binding;
        if (zVar3 == null) {
            Intrinsics.B("binding");
        } else {
            zVar2 = zVar3;
        }
        tdYearMonthPicker.i(zVar2.e.getCurrentDate(), false);
        P3(a.YM);
    }

    public void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.j(newConfig, "newConfig");
        super/*androidx.fragment.app.Fragment*/.onConfigurationChanged(newConfig);
        z zVar = this.binding;
        if (zVar == null) {
            Intrinsics.B("binding");
            zVar = null;
        }
        zVar.g.postDelayed(new Runnable() { // from class: tr.g
            @Override // java.lang.Runnable
            public final void run() {
                l.N3(this.C);
            }
        }, 200L);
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
        this.binding = z.c(inflater, container, false);
        H3(this.day);
        z zVar = this.binding;
        if (zVar == null) {
            Intrinsics.B("binding");
            zVar = null;
        }
        ConstraintLayout root = zVar.getRoot();
        Intrinsics.i(root, "getRoot(...)");
        return root;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public l() {
        ZonedDateTime zonedDateTimeNow = ZonedDateTime.now();
        Intrinsics.i(zonedDateTimeNow, "now(...)");
        this(new R40.e(zonedDateTimeNow, false), false, null);
    }
}
