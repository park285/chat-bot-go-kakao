package es;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.Space;
import com.kakao.talk.core.ui.widget.TdTextField;

/* JADX INFO: compiled from: ProfileNameEditViewBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Ze implements H5.a {
    public final LinearLayout a;
    public final Space b;
    public final TdTextField c;

    public Ze(LinearLayout linearLayout, Space space, TdTextField tdTextField) {
        this.a = linearLayout;
        this.b = space;
        this.c = tdTextField;
    }

    public static Ze a(View view) {
        int i = 2131364631;
        Space space = (Space) H5.b.a(view, 2131364631);
        if (space != null) {
            i = 2131365414;
            TdTextField tdTextField = (TdTextField) H5.b.a(view, 2131365414);
            if (tdTextField != null) {
                return new Ze((LinearLayout) view, space, tdTextField);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.a;
    }
}
