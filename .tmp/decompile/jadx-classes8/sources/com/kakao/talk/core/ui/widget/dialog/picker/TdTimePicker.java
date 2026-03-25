package com.kakao.talk.core.ui.widget.dialog.picker;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import android.widget.NumberPicker;
import java.text.DateFormatSymbols;
import java.time.ZonedDateTime;
import java.time.temporal.TemporalAccessor;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import nr.C3002A;

/* JADX INFO: compiled from: TdTimePicker.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u001b\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tB#\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\b\u0010\fJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\r¢\u0006\u0004\b\u0014\u0010\u0015J)\u0010\u001a\u001a\u00020\u00102\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ!\u0010\u001e\u001a\u00020\u00102\b\u0010\u001c\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u001d\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010 \u001a\u00020\r¢\u0006\u0004\b \u0010!J\u001f\u0010$\u001a\u00020\u00102\u0006\u0010\"\u001a\u00020\n2\u0006\u0010#\u001a\u00020\nH\u0002¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u0010H\u0002¢\u0006\u0004\b&\u0010'J\u0017\u0010)\u001a\u00020\u00102\u0006\u0010(\u001a\u00020\rH\u0002¢\u0006\u0004\b)\u0010\u0015J\u000f\u0010*\u001a\u00020\u0010H\u0002¢\u0006\u0004\b*\u0010'R\u0016\u0010-\u001a\u00020\r8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u0010/\u001a\u00020\r8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b.\u0010,R\u0016\u00101\u001a\u00020\r8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b0\u0010,R\u0016\u00105\u001a\u0002028\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b3\u00104R\u0016\u00108\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0016\u0010\"\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u00107R\u0016\u0010#\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u00107R\u001a\u0010?\u001a\b\u0012\u0004\u0012\u00020<0;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u0016\u0010\u001d\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010:¨\u0006A"}, d2 = {"Lcom/kakao/talk/core/ui/widget/dialog/picker/TdTimePicker;", "Landroid/widget/FrameLayout;", "Landroid/widget/NumberPicker$OnValueChangeListener;", "Landroid/widget/NumberPicker$OnScrollListener;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Ljava/time/ZonedDateTime;", "cur", "minuteInterval", "", "a", "(Ljava/time/ZonedDateTime;I)V", "dateTime", "setDate", "(Ljava/time/ZonedDateTime;)V", "Landroid/widget/NumberPicker;", "picker", "oldVal", "newVal", "onValueChange", "(Landroid/widget/NumberPicker;II)V", "view", "scrollState", "onScrollStateChange", "(Landroid/widget/NumberPicker;I)V", "getCurrentDate", "()Ljava/time/ZonedDateTime;", "hour", "minute", "d", "(II)V", "e", "()V", "dt", "c", "b", "C", "Ljava/time/ZonedDateTime;", "displayDate", "D", "tempDate", "E", "currentDate", "Ljava/text/DateFormatSymbols;", "F", "Ljava/text/DateFormatSymbols;", "dateFormatSymbols", "G", "Landroid/widget/NumberPicker;", "ampm", "H", "I", "", "", "J", "[Ljava/lang/String;", "hourDisplay", "K", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TdTimePicker extends FrameLayout implements NumberPicker.OnValueChangeListener, NumberPicker.OnScrollListener {

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public ZonedDateTime displayDate;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public ZonedDateTime tempDate;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public ZonedDateTime currentDate;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public DateFormatSymbols dateFormatSymbols;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    public NumberPicker ampm;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    public NumberPicker hour;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    public NumberPicker minute;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    public final String[] hourDisplay;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    public int scrollState;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TdTimePicker(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.j(context, "context");
    }

    public final void a(ZonedDateTime cur, int minuteInterval) {
        Intrinsics.j(cur, "cur");
        this.currentDate = cur;
        this.displayDate = ZonedDateTime.from((TemporalAccessor) cur);
        this.tempDate = ZonedDateTime.from((TemporalAccessor) cur);
        this.dateFormatSymbols = new DateFormatSymbols();
        NumberPicker numberPicker = this.ampm;
        numberPicker.setMinValue(0);
        numberPicker.setMaxValue(1);
        DateFormatSymbols dateFormatSymbols = this.dateFormatSymbols;
        ZonedDateTime zonedDateTime = null;
        if (dateFormatSymbols == null) {
            Intrinsics.B("dateFormatSymbols");
            dateFormatSymbols = null;
        }
        numberPicker.setDisplayedValues(dateFormatSymbols.getAmPmStrings());
        NumberPicker numberPicker2 = this.hour;
        numberPicker2.setMinValue(0);
        numberPicker2.setMaxValue(23);
        numberPicker2.setDisplayedValues(this.hourDisplay);
        ZonedDateTime zonedDateTime2 = this.currentDate;
        if (zonedDateTime2 == null) {
            Intrinsics.B("currentDate");
            zonedDateTime2 = null;
        }
        numberPicker2.setValue(zonedDateTime2.getHour());
        numberPicker2.setWrapSelectorWheel(true);
        int i = 60 / minuteInterval;
        String[] strArr = new String[i];
        for (int i2 = 0; i2 < i; i2++) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.a;
            String str = String.format("%02d", Arrays.copyOf(new Object[]{Integer.valueOf(minuteInterval * i2)}, 1));
            Intrinsics.i(str, "format(...)");
            strArr[i2] = str;
        }
        NumberPicker numberPicker3 = this.minute;
        numberPicker3.setMinValue(0);
        numberPicker3.setMaxValue(i - 1);
        numberPicker3.setDisplayedValues(strArr);
        ZonedDateTime zonedDateTime3 = this.currentDate;
        if (zonedDateTime3 == null) {
            Intrinsics.B("currentDate");
            zonedDateTime3 = null;
        }
        numberPicker3.setValue(zonedDateTime3.getMinute() / minuteInterval);
        ZonedDateTime zonedDateTime4 = this.currentDate;
        if (zonedDateTime4 == null) {
            Intrinsics.B("currentDate");
            zonedDateTime4 = null;
        }
        d(zonedDateTime4.getHour(), zonedDateTime4.getMinute());
        ZonedDateTime zonedDateTime5 = this.currentDate;
        if (zonedDateTime5 == null) {
            Intrinsics.B("currentDate");
        } else {
            zonedDateTime = zonedDateTime5;
        }
        c(zonedDateTime);
    }

    public final void b() {
        sendAccessibilityEvent(4);
    }

    public final void c(ZonedDateTime dt) {
        setDate(dt);
        b();
    }

    public final void d(int hour, int minute) {
        ZonedDateTime zonedDateTime = this.currentDate;
        if (zonedDateTime == null) {
            Intrinsics.B("currentDate");
            zonedDateTime = null;
        }
        this.currentDate = zonedDateTime.withHour(hour).withMinute(minute);
    }

    public final void e() {
        ZonedDateTime zonedDateTime = this.currentDate;
        ZonedDateTime zonedDateTime2 = null;
        if (zonedDateTime == null) {
            Intrinsics.B("currentDate");
            zonedDateTime = null;
        }
        ZonedDateTime zonedDateTimeFrom = ZonedDateTime.from((TemporalAccessor) zonedDateTime);
        this.displayDate = zonedDateTimeFrom;
        NumberPicker numberPicker = this.ampm;
        if (zonedDateTimeFrom == null) {
            Intrinsics.B("displayDate");
        } else {
            zonedDateTime2 = zonedDateTimeFrom;
        }
        numberPicker.setValue(zonedDateTime2.getHour() > 11 ? 1 : 0);
    }

    public final ZonedDateTime getCurrentDate() {
        ZonedDateTime zonedDateTime = this.currentDate;
        if (zonedDateTime == null) {
            Intrinsics.B("currentDate");
            zonedDateTime = null;
        }
        String str = this.minute.getDisplayedValues()[this.minute.getValue()];
        Intrinsics.i(str, "get(...)");
        ZonedDateTime zonedDateTimeWithMinute = zonedDateTime.withMinute(Integer.parseInt(str));
        Intrinsics.i(zonedDateTimeWithMinute, "withMinute(...)");
        return zonedDateTimeWithMinute;
    }

    @Override // android.widget.NumberPicker.OnScrollListener
    public void onScrollStateChange(NumberPicker view, int scrollState) {
        this.scrollState = scrollState;
        ZonedDateTime zonedDateTime = this.currentDate;
        if (zonedDateTime == null) {
            Intrinsics.B("currentDate");
            zonedDateTime = null;
        }
        c(zonedDateTime);
    }

    @Override // android.widget.NumberPicker.OnValueChangeListener
    public void onValueChange(NumberPicker picker, int oldVal, int newVal) {
        ZonedDateTime zonedDateTimePlusHours;
        ZonedDateTime zonedDateTimePlusHours2;
        ZonedDateTime zonedDateTime = this.currentDate;
        ZonedDateTime zonedDateTime2 = null;
        if (zonedDateTime == null) {
            Intrinsics.B("currentDate");
            zonedDateTime = null;
        }
        this.tempDate = ZonedDateTime.from((TemporalAccessor) zonedDateTime);
        if (Intrinsics.e(picker, this.hour)) {
            if (oldVal == 23 && newVal == 1) {
                ZonedDateTime zonedDateTime3 = this.tempDate;
                if (zonedDateTime3 == null) {
                    Intrinsics.B("tempDate");
                    zonedDateTime3 = null;
                }
                zonedDateTimePlusHours2 = zonedDateTime3.plusHours(-23L);
            } else if (oldVal == 1 && newVal == 23) {
                ZonedDateTime zonedDateTime4 = this.tempDate;
                if (zonedDateTime4 == null) {
                    Intrinsics.B("tempDate");
                    zonedDateTime4 = null;
                }
                zonedDateTimePlusHours2 = zonedDateTime4.plusHours(11L);
            } else {
                ZonedDateTime zonedDateTime5 = this.tempDate;
                if (zonedDateTime5 == null) {
                    Intrinsics.B("tempDate");
                    zonedDateTime5 = null;
                }
                zonedDateTimePlusHours2 = zonedDateTime5.plusHours(newVal - oldVal);
            }
            this.tempDate = zonedDateTimePlusHours2;
        } else if (Intrinsics.e(picker, this.ampm)) {
            if (oldVal == 0 && newVal == 1) {
                ZonedDateTime zonedDateTime6 = this.tempDate;
                if (zonedDateTime6 == null) {
                    Intrinsics.B("tempDate");
                    zonedDateTime6 = null;
                }
                zonedDateTimePlusHours = zonedDateTime6.plusHours(12L);
            } else if (oldVal == 1 && newVal == 0) {
                ZonedDateTime zonedDateTime7 = this.tempDate;
                if (zonedDateTime7 == null) {
                    Intrinsics.B("tempDate");
                    zonedDateTime7 = null;
                }
                zonedDateTimePlusHours = zonedDateTime7.plusHours(-12L);
            } else {
                ZonedDateTime zonedDateTime8 = this.tempDate;
                if (zonedDateTime8 == null) {
                    Intrinsics.B("tempDate");
                    zonedDateTime8 = null;
                }
                zonedDateTimePlusHours = zonedDateTime8.plusHours(0L);
            }
            this.tempDate = zonedDateTimePlusHours;
        }
        ZonedDateTime zonedDateTime9 = this.tempDate;
        if (zonedDateTime9 == null) {
            Intrinsics.B("tempDate");
        } else {
            zonedDateTime2 = zonedDateTime9;
        }
        c(zonedDateTime2);
    }

    public final void setDate(ZonedDateTime dateTime) {
        Intrinsics.j(dateTime, "dateTime");
        d(dateTime.getHour(), dateTime.getMinute());
        e();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TdTimePicker(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.j(context, "context");
        this.hourDisplay = new String[]{"12", " 1 ", "2", "3", "4", "5", "6", "7", "8", "9", "10", "11", "12", " 1 ", "2", "3", "4", "5", "6", "7", "8", "9", "10", "11"};
        C3002A c3002aC = C3002A.c(LayoutInflater.from(context), this, true);
        Intrinsics.i(c3002aC, "inflate(...)");
        this.ampm = c3002aC.b;
        TdNumberPicker tdNumberPicker = c3002aC.c;
        this.hour = tdNumberPicker;
        this.minute = c3002aC.d;
        tdNumberPicker.setOnValueChangedListener(this);
        this.minute.setOnValueChangedListener(this);
        this.ampm.setOnValueChangedListener(this);
        this.hour.setOnScrollListener(this);
        this.minute.setOnScrollListener(this);
    }
}
