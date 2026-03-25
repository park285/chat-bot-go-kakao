package es;

import android.view.View;
import com.kakao.talk.activity.chatroom.inputbox.view.ChatInputBoxActionButtonView;
import com.kakao.talk.theme.widget.ThemeConstraintLayout;
import com.kakao.talk.theme.widget.ThemeImageView;

/* JADX INFO: compiled from: ChatRoomInputboxOpenlinkShoutModeBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class A1 implements H5.a {
    public final ThemeConstraintLayout a;
    public final ThemeConstraintLayout b;
    public final ChatInputBoxActionButtonView c;
    public final ChatInputBoxActionButtonView d;
    public final C2482y2 e;
    public final ThemeImageView f;

    public A1(ThemeConstraintLayout themeConstraintLayout, ThemeConstraintLayout themeConstraintLayout2, ChatInputBoxActionButtonView chatInputBoxActionButtonView, ChatInputBoxActionButtonView chatInputBoxActionButtonView2, C2482y2 c2482y2, ThemeImageView themeImageView) {
        this.a = themeConstraintLayout;
        this.b = themeConstraintLayout2;
        this.c = chatInputBoxActionButtonView;
        this.d = chatInputBoxActionButtonView2;
        this.e = c2482y2;
        this.f = themeImageView;
    }

    public static A1 a(View view) {
        int i = 2131364887;
        ThemeConstraintLayout themeConstraintLayoutA = H5.b.a(view, 2131364887);
        if (themeConstraintLayoutA != null) {
            i = 2131364917;
            ChatInputBoxActionButtonView chatInputBoxActionButtonViewA = H5.b.a(view, 2131364917);
            if (chatInputBoxActionButtonViewA != null) {
                i = 2131364918;
                ChatInputBoxActionButtonView chatInputBoxActionButtonViewA2 = H5.b.a(view, 2131364918);
                if (chatInputBoxActionButtonViewA2 != null) {
                    i = 2131365283;
                    View viewA = H5.b.a(view, 2131365283);
                    if (viewA != null) {
                        C2482y2 c2482y2A = C2482y2.a(viewA);
                        i = 2131366559;
                        ThemeImageView themeImageViewA = H5.b.a(view, 2131366559);
                        if (themeImageViewA != null) {
                            return new A1((ThemeConstraintLayout) view, themeConstraintLayoutA, chatInputBoxActionButtonViewA, chatInputBoxActionButtonViewA2, c2482y2A, themeImageViewA);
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
