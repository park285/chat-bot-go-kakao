package es;

import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.core.ui.widget.TdRoundButton;
import com.kakao.talk.widget.ProfileView;

/* JADX INFO: compiled from: ItemSettingChatRoomProfileEditBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class F7 implements H5.a {
    public final ConstraintLayout a;
    public final TdRoundButton b;
    public final ProfileView c;
    public final TextView d;

    public F7(ConstraintLayout constraintLayout, TdRoundButton tdRoundButton, ProfileView profileView, TextView textView) {
        this.a = constraintLayout;
        this.b = tdRoundButton;
        this.c = profileView;
        this.d = textView;
    }

    public static F7 a(View view) {
        int i = 2131365945;
        TdRoundButton tdRoundButton = (TdRoundButton) H5.b.a(view, 2131365945);
        if (tdRoundButton != null) {
            i = 2131365996;
            ProfileView profileViewA = H5.b.a(view, 2131365996);
            if (profileViewA != null) {
                i = 2131366023;
                TextView textView = (TextView) H5.b.a(view, 2131366023);
                if (textView != null) {
                    return new F7((ConstraintLayout) view, tdRoundButton, profileViewA, textView);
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
