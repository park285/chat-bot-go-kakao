package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.plusfriend.view.LeverageTabFooterView;

/* JADX INFO: compiled from: PlusFooterTemplateItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Mb implements H5.a {
    public final ConstraintLayout a;
    public final LeverageTabFooterView b;

    public Mb(ConstraintLayout constraintLayout, LeverageTabFooterView leverageTabFooterView) {
        this.a = constraintLayout;
        this.b = leverageTabFooterView;
    }

    public static Mb a(View view) {
        LeverageTabFooterView leverageTabFooterViewA = H5.b.a(view, 2131363944);
        if (leverageTabFooterViewA != null) {
            return new Mb((ConstraintLayout) view, leverageTabFooterViewA);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(2131363944)));
    }

    public static Mb c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560654, viewGroup, false);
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
