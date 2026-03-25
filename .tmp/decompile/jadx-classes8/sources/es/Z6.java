package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.kakao.talk.core.ui.widget.TdRoundButton;

/* JADX INFO: compiled from: ItemProfileDdayHeaderBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Z6 implements H5.a {
    public final LinearLayout a;
    public final TdRoundButton b;

    public Z6(LinearLayout linearLayout, TdRoundButton tdRoundButton) {
        this.a = linearLayout;
        this.b = tdRoundButton;
    }

    public static Z6 a(View view) {
        TdRoundButton tdRoundButton = (TdRoundButton) H5.b.a(view, 2131362366);
        if (tdRoundButton != null) {
            return new Z6((LinearLayout) view, tdRoundButton);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(2131362366)));
    }

    public static Z6 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559996, viewGroup, false);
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
