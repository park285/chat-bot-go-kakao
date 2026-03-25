package es;

import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.core.ui.widget.TdRoundButton;

/* JADX INFO: compiled from: StoryCtaBannerLayoutBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Vf implements H5.a {
    public final ConstraintLayout a;
    public final TdRoundButton b;
    public final TextView c;

    public Vf(ConstraintLayout constraintLayout, TdRoundButton tdRoundButton, TextView textView) {
        this.a = constraintLayout;
        this.b = tdRoundButton;
        this.c = textView;
    }

    public static Vf a(View view) {
        int i = 2131362457;
        TdRoundButton tdRoundButton = (TdRoundButton) H5.b.a(view, 2131362457);
        if (tdRoundButton != null) {
            i = 2131367411;
            TextView textView = (TextView) H5.b.a(view, 2131367411);
            if (textView != null) {
                return new Vf((ConstraintLayout) view, tdRoundButton, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.a;
    }
}
