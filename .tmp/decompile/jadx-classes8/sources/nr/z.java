package nr;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.core.ui.widget.dialog.picker.TalkCalendarView;
import com.kakao.talk.core.ui.widget.dialog.picker.TdTimePicker;
import com.kakao.talk.core.ui.widget.dialog.picker.yearmonth.TdYearMonthPicker;
import com.kakao.talk.core.ui.widget.topshadow.TopShadow;

/* JADX INFO: compiled from: TdDialogShortDateTimePickerBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class z implements H5.a {
    public final ConstraintLayout a;
    public final LinearLayout b;
    public final TopShadow c;
    public final q d;
    public final TalkCalendarView e;
    public final ScrollView f;
    public final ConstraintLayout g;
    public final TdTimePicker h;
    public final LinearLayout i;
    public final TextView j;
    public final TdYearMonthPicker k;

    public z(ConstraintLayout constraintLayout, LinearLayout linearLayout, TopShadow topShadow, q qVar, TalkCalendarView talkCalendarView, ScrollView scrollView, ConstraintLayout constraintLayout2, TdTimePicker tdTimePicker, LinearLayout linearLayout2, TextView textView, TdYearMonthPicker tdYearMonthPicker) {
        this.a = constraintLayout;
        this.b = linearLayout;
        this.c = topShadow;
        this.d = qVar;
        this.e = talkCalendarView;
        this.f = scrollView;
        this.g = constraintLayout2;
        this.h = tdTimePicker;
        this.i = linearLayout2;
        this.j = textView;
        this.k = tdYearMonthPicker;
    }

    public static z a(View view) {
        View viewA;
        ConstraintLayout constraintLayoutA;
        int i = S2.m.h;
        LinearLayout linearLayout = (LinearLayout) H5.b.a(view, i);
        if (linearLayout != null) {
            i = S2.m.k;
            TopShadow topShadow = (TopShadow) H5.b.a(view, i);
            if (topShadow != null && (viewA = H5.b.a(view, (i = S2.m.t))) != null) {
                q qVarA = q.a(viewA);
                i = S2.m.u;
                TalkCalendarView talkCalendarView = (TalkCalendarView) H5.b.a(view, i);
                if (talkCalendarView != null) {
                    i = S2.m.v;
                    ScrollView scrollView = (ScrollView) H5.b.a(view, i);
                    if (scrollView != null && (constraintLayoutA = H5.b.a(view, (i = S2.m.B))) != null) {
                        i = S2.m.N0;
                        TdTimePicker tdTimePicker = (TdTimePicker) H5.b.a(view, i);
                        if (tdTimePicker != null) {
                            i = S2.m.O0;
                            LinearLayout linearLayout2 = (LinearLayout) H5.b.a(view, i);
                            if (linearLayout2 != null) {
                                i = S2.m.P0;
                                TextView textView = (TextView) H5.b.a(view, i);
                                if (textView != null) {
                                    i = S2.m.L1;
                                    TdYearMonthPicker tdYearMonthPicker = (TdYearMonthPicker) H5.b.a(view, i);
                                    if (tdYearMonthPicker != null) {
                                        return new z((ConstraintLayout) view, linearLayout, topShadow, qVarA, talkCalendarView, scrollView, constraintLayoutA, tdTimePicker, linearLayout2, textView, tdYearMonthPicker);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static z c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(S2.n.B, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.a;
    }
}
