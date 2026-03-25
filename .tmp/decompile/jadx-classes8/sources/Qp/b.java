package Qp;

import android.view.View;
import android.widget.RelativeLayout;
import com.kakao.talk.core.ui.widget.TdCircleProgressIndicator;

/* JADX INFO: compiled from: CustomWaitingDialogBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class b implements H5.a {
    public final RelativeLayout a;
    public final RelativeLayout b;
    public final TdCircleProgressIndicator c;

    public b(RelativeLayout relativeLayout, RelativeLayout relativeLayout2, TdCircleProgressIndicator tdCircleProgressIndicator) {
        this.a = relativeLayout;
        this.b = relativeLayout2;
        this.c = tdCircleProgressIndicator;
    }

    public static b a(View view) {
        RelativeLayout relativeLayout = (RelativeLayout) view;
        int i = Kp.h.n;
        TdCircleProgressIndicator tdCircleProgressIndicator = (TdCircleProgressIndicator) H5.b.a(view, i);
        if (tdCircleProgressIndicator != null) {
            return new b(relativeLayout, relativeLayout, tdCircleProgressIndicator);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.a;
    }
}
