package nr;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.core.ui.widget.snackbar.StrokeTextView;

/* JADX INFO: compiled from: TdSnackbarBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class E implements H5.a {
    public final RelativeLayout a;
    public final StrokeTextView b;
    public final ConstraintLayout c;
    public final TextView d;

    public E(RelativeLayout relativeLayout, StrokeTextView strokeTextView, ConstraintLayout constraintLayout, TextView textView) {
        this.a = relativeLayout;
        this.b = strokeTextView;
        this.c = constraintLayout;
        this.d = textView;
    }

    public static E a(View view) {
        ConstraintLayout constraintLayoutA;
        int i = S2.m.m;
        StrokeTextView strokeTextView = (StrokeTextView) H5.b.a(view, i);
        if (strokeTextView != null && (constraintLayoutA = H5.b.a(view, (i = S2.m.B))) != null) {
            i = S2.m.Q0;
            TextView textView = (TextView) H5.b.a(view, i);
            if (textView != null) {
                return new E((RelativeLayout) view, strokeTextView, constraintLayoutA, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static E c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(S2.n.G, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.a;
    }
}
