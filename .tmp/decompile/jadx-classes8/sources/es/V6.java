package es;

import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.widget.ProfileView;

/* JADX INFO: compiled from: ItemKeyboardToolbarChatbotRankingBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class V6 implements H5.a {
    public final ConstraintLayout a;
    public final TextView b;
    public final TextView c;
    public final ProfileView d;
    public final TextView e;

    public V6(ConstraintLayout constraintLayout, TextView textView, TextView textView2, ProfileView profileView, TextView textView3) {
        this.a = constraintLayout;
        this.b = textView;
        this.c = textView2;
        this.d = profileView;
        this.e = textView3;
    }

    public static V6 a(View view) {
        int i = 2131362289;
        TextView textView = (TextView) H5.b.a(view, 2131362289);
        if (textView != null) {
            i = 2131362290;
            TextView textView2 = (TextView) H5.b.a(view, 2131362290);
            if (textView2 != null) {
                i = 2131362286;
                ProfileView profileViewA = H5.b.a(view, 2131362286);
                if (profileViewA != null) {
                    i = 2131366114;
                    TextView textView3 = (TextView) H5.b.a(view, 2131366114);
                    if (textView3 != null) {
                        return new V6((ConstraintLayout) view, textView, textView2, profileViewA, textView3);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.a;
    }
}
