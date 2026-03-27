package nr;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.kakao.talk.core.ui.widget.TdTextField;

/* JADX INFO: compiled from: TdDialogContentEditBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class t implements H5.a {
    public final FrameLayout a;
    public final TdTextField b;

    public t(FrameLayout frameLayout, TdTextField tdTextField) {
        this.a = frameLayout;
        this.b = tdTextField;
    }

    public static t a(View view) {
        int i = S2.m.K0;
        TdTextField tdTextField = (TdTextField) H5.b.a(view, i);
        if (tdTextField != null) {
            return new t((FrameLayout) view, tdTextField);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static t c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static t d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(S2.n.v, viewGroup, false);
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
