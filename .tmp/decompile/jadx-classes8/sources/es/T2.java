package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.DatePicker;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import com.kakao.talk.core.ui.widget.TdCheckBox;

/* JADX INFO: compiled from: DialogBirthdayDatePickerBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class T2 implements H5.a {
    public final ScrollView a;
    public final LinearLayout b;
    public final DatePicker c;
    public final TdCheckBox d;

    public T2(ScrollView scrollView, LinearLayout linearLayout, DatePicker datePicker, TdCheckBox tdCheckBox) {
        this.a = scrollView;
        this.b = linearLayout;
        this.c = datePicker;
        this.d = tdCheckBox;
    }

    public static T2 a(View view) {
        int i = 2131362700;
        LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131362700);
        if (linearLayout != null) {
            i = 2131363125;
            DatePicker datePicker = (DatePicker) H5.b.a(view, 2131363125);
            if (datePicker != null) {
                i = 2131367874;
                TdCheckBox tdCheckBox = (TdCheckBox) H5.b.a(view, 2131367874);
                if (tdCheckBox != null) {
                    return new T2((ScrollView) view, linearLayout, datePicker, tdCheckBox);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static T2 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static T2 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559347, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ScrollView getRoot() {
        return this.a;
    }
}
