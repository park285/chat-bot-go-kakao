package es;

import android.view.View;
import com.kakao.talk.activity.chatroom.ConstraintLayoutWithShadow;
import com.kakao.talk.theme.widget.ThemeTextView;

/* JADX INFO: renamed from: es.f0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AiChatBotDescriptionLayoutBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2140f0 implements H5.a {
    public final ConstraintLayoutWithShadow a;
    public final ThemeTextView b;

    public C2140f0(ConstraintLayoutWithShadow constraintLayoutWithShadow, ThemeTextView themeTextView) {
        this.a = constraintLayoutWithShadow;
        this.b = themeTextView;
    }

    public static C2140f0 a(View view) {
        ThemeTextView themeTextViewA = H5.b.a(view, 2131362023);
        if (themeTextViewA != null) {
            return new C2140f0((ConstraintLayoutWithShadow) view, themeTextViewA);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(2131362023)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayoutWithShadow getRoot() {
        return this.a;
    }
}
