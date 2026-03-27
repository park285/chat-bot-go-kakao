package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.kakao.talk.core.ui.widget.dialog.picker.TdNumberPicker;

/* JADX INFO: renamed from: es.a3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DialogNumberPickerBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2052a3 implements H5.a {
    public final LinearLayout a;
    public final TdNumberPicker b;

    public C2052a3(LinearLayout linearLayout, TdNumberPicker tdNumberPicker) {
        this.a = linearLayout;
        this.b = tdNumberPicker;
    }

    public static C2052a3 a(View view) {
        TdNumberPicker tdNumberPicker = (TdNumberPicker) H5.b.a(view, 2131365605);
        if (tdNumberPicker != null) {
            return new C2052a3((LinearLayout) view, tdNumberPicker);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(2131365605)));
    }

    public static C2052a3 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static C2052a3 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559364, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.a;
    }
}
