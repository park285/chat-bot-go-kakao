package nr;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.core.ui.widget.dialog.picker.TalkCalendarView;
import com.kakao.talk.core.ui.widget.dialog.picker.TdTimePicker;
import com.kakao.talk.core.ui.widget.dialog.picker.yearmonth.TdYearMonthPicker;
import com.kakao.talk.core.ui.widget.topshadow.TopShadow;

/* JADX INFO: compiled from: TdDialogLongDateTimePickerBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class y implements H5.a {
    public final ConstraintLayout a;
    public final LinearLayout b;
    public final TopShadow c;
    public final q d;
    public final TalkCalendarView e;
    public final FrameLayout f;
    public final ScrollView g;
    public final TdTimePicker h;
    public final TdYearMonthPicker i;

    public y(ConstraintLayout constraintLayout, LinearLayout linearLayout, TopShadow topShadow, q qVar, TalkCalendarView talkCalendarView, FrameLayout frameLayout, ScrollView scrollView, TdTimePicker tdTimePicker, TdYearMonthPicker tdYearMonthPicker) {
        this.a = constraintLayout;
        this.b = linearLayout;
        this.c = topShadow;
        this.d = qVar;
        this.e = talkCalendarView;
        this.f = frameLayout;
        this.g = scrollView;
        this.h = tdTimePicker;
        this.i = tdYearMonthPicker;
    }

    public static y a(View view) {
        View viewA;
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
                    FrameLayout frameLayout = (FrameLayout) H5.b.a(view, i);
                    if (frameLayout != null) {
                        i = S2.m.w;
                        ScrollView scrollView = (ScrollView) H5.b.a(view, i);
                        if (scrollView != null) {
                            i = S2.m.N0;
                            TdTimePicker tdTimePicker = (TdTimePicker) H5.b.a(view, i);
                            if (tdTimePicker != null) {
                                i = S2.m.L1;
                                TdYearMonthPicker tdYearMonthPicker = (TdYearMonthPicker) H5.b.a(view, i);
                                if (tdYearMonthPicker != null) {
                                    return new y((ConstraintLayout) view, linearLayout, topShadow, qVarA, talkCalendarView, frameLayout, scrollView, tdTimePicker, tdYearMonthPicker);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static y c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(S2.n.A, viewGroup, false);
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
