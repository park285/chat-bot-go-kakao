package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.widget.kspanwidget.KSpanTextView;

/* JADX INFO: renamed from: es.h9, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LayoutSimpleKspanTextViewBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2185h9 implements H5.a {
    public final ConstraintLayout a;
    public final KSpanTextView b;

    public C2185h9(ConstraintLayout constraintLayout, KSpanTextView kSpanTextView) {
        this.a = constraintLayout;
        this.b = kSpanTextView;
    }

    public static C2185h9 a(View view) {
        KSpanTextView kSpanTextViewA = H5.b.a(view, 2131366991);
        if (kSpanTextViewA != null) {
            return new C2185h9((ConstraintLayout) view, kSpanTextViewA);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(2131366991)));
    }

    public static C2185h9 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static C2185h9 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560324, viewGroup, false);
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
