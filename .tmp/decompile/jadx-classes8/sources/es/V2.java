package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.kakao.talk.core.ui.widget.MaxSizeLinearLayout;
import com.prolificinteractive.materialcalendarview.MaterialCalendarView;

/* JADX INFO: compiled from: DialogCalendarBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class V2 implements H5.a {
    public final MaxSizeLinearLayout a;
    public final MaterialCalendarView b;
    public final ScrollView c;
    public final LinearLayout d;
    public final TextView e;
    public final RecyclerView f;

    public V2(MaxSizeLinearLayout maxSizeLinearLayout, MaterialCalendarView materialCalendarView, ScrollView scrollView, LinearLayout linearLayout, TextView textView, RecyclerView recyclerView) {
        this.a = maxSizeLinearLayout;
        this.b = materialCalendarView;
        this.c = scrollView;
        this.d = linearLayout;
        this.e = textView;
        this.f = recyclerView;
    }

    public static V2 a(View view) {
        int i = 2131362553;
        MaterialCalendarView materialCalendarViewA = H5.b.a(view, 2131362553);
        if (materialCalendarViewA != null) {
            i = 2131362555;
            ScrollView scrollView = (ScrollView) H5.b.a(view, 2131362555);
            if (scrollView != null) {
                i = 2131367875;
                LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131367875);
                if (linearLayout != null) {
                    i = 2131367876;
                    TextView textView = (TextView) H5.b.a(view, 2131367876);
                    if (textView != null) {
                        i = 2131367877;
                        RecyclerView recyclerViewA = H5.b.a(view, 2131367877);
                        if (recyclerViewA != null) {
                            return new V2((MaxSizeLinearLayout) view, materialCalendarViewA, scrollView, linearLayout, textView, recyclerViewA);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static V2 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559350, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MaxSizeLinearLayout getRoot() {
        return this.a;
    }
}
