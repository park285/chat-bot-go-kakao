package es;

import android.view.View;
import com.kakao.talk.activity.chatroom.inputbox.view.ChatInputBoxActionButtonView;
import com.kakao.talk.theme.widget.ThemeConstraintLayout;
import com.kakao.talk.theme.widget.ThemeImageView;

/* JADX INFO: compiled from: ChatRoomInputboxSharpBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C1 implements H5.a {
    public final ThemeConstraintLayout a;
    public final A2 b;
    public final ThemeConstraintLayout c;
    public final ChatInputBoxActionButtonView d;
    public final ChatInputBoxActionButtonView e;
    public final ThemeImageView f;

    public C1(ThemeConstraintLayout themeConstraintLayout, A2 a2, ThemeConstraintLayout themeConstraintLayout2, ChatInputBoxActionButtonView chatInputBoxActionButtonView, ChatInputBoxActionButtonView chatInputBoxActionButtonView2, ThemeImageView themeImageView) {
        this.a = themeConstraintLayout;
        this.b = a2;
        this.c = themeConstraintLayout2;
        this.d = chatInputBoxActionButtonView;
        this.e = chatInputBoxActionButtonView2;
        this.f = themeImageView;
    }

    public static C1 a(View view) {
        int i = 2131364670;
        View viewA = H5.b.a(view, 2131364670);
        if (viewA != null) {
            A2 a2A = A2.a(viewA);
            i = 2131364887;
            ThemeConstraintLayout themeConstraintLayoutA = H5.b.a(view, 2131364887);
            if (themeConstraintLayoutA != null) {
                i = 2131364912;
                ChatInputBoxActionButtonView chatInputBoxActionButtonViewA = H5.b.a(view, 2131364912);
                if (chatInputBoxActionButtonViewA != null) {
                    i = 2131364913;
                    ChatInputBoxActionButtonView chatInputBoxActionButtonViewA2 = H5.b.a(view, 2131364913);
                    if (chatInputBoxActionButtonViewA2 != null) {
                        i = 2131366524;
                        ThemeImageView themeImageViewA = H5.b.a(view, 2131366524);
                        if (themeImageViewA != null) {
                            return new C1((ThemeConstraintLayout) view, a2A, themeConstraintLayoutA, chatInputBoxActionButtonViewA, chatInputBoxActionButtonViewA2, themeImageViewA);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ThemeConstraintLayout getRoot() {
        return this.a;
    }
}
