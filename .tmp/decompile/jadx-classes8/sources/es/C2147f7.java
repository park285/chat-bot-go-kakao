package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatSeekBar;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: renamed from: es.f7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ItemProfileReactionListEmpathyAverageBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2147f7 implements H5.a {
    public final ConstraintLayout a;
    public final AppCompatSeekBar b;
    public final AppCompatTextView c;

    public C2147f7(ConstraintLayout constraintLayout, AppCompatSeekBar appCompatSeekBar, AppCompatTextView appCompatTextView) {
        this.a = constraintLayout;
        this.b = appCompatSeekBar;
        this.c = appCompatTextView;
    }

    public static C2147f7 a(View view) {
        int i = 2131366404;
        AppCompatSeekBar appCompatSeekBarA = H5.b.a(view, 2131366404);
        if (appCompatSeekBarA != null) {
            i = 2131367532;
            AppCompatTextView appCompatTextViewA = H5.b.a(view, 2131367532);
            if (appCompatTextViewA != null) {
                return new C2147f7((ConstraintLayout) view, appCompatSeekBarA, appCompatTextViewA);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2147f7 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560002, viewGroup, false);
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
