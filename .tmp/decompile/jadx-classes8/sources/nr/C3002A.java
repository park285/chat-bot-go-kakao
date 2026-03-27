package nr;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.kakao.talk.core.ui.widget.dialog.picker.TdNumberPicker;

/* JADX INFO: renamed from: nr.A, reason: case insensitive filesystem */
/* JADX INFO: compiled from: TdDialogTimePickerBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C3002A implements H5.a {
    public final FrameLayout a;
    public final TdNumberPicker b;
    public final TdNumberPicker c;
    public final TdNumberPicker d;

    public C3002A(FrameLayout frameLayout, TdNumberPicker tdNumberPicker, TdNumberPicker tdNumberPicker2, TdNumberPicker tdNumberPicker3) {
        this.a = frameLayout;
        this.b = tdNumberPicker;
        this.c = tdNumberPicker2;
        this.d = tdNumberPicker3;
    }

    public static C3002A a(View view) {
        int i = S2.m.c;
        TdNumberPicker tdNumberPicker = (TdNumberPicker) H5.b.a(view, i);
        if (tdNumberPicker != null) {
            i = S2.m.W;
            TdNumberPicker tdNumberPicker2 = (TdNumberPicker) H5.b.a(view, i);
            if (tdNumberPicker2 != null) {
                i = S2.m.l0;
                TdNumberPicker tdNumberPicker3 = (TdNumberPicker) H5.b.a(view, i);
                if (tdNumberPicker3 != null) {
                    return new C3002A((FrameLayout) view, tdNumberPicker, tdNumberPicker2, tdNumberPicker3);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C3002A c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(S2.n.C, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FrameLayout getRoot() {
        return this.a;
    }
}
