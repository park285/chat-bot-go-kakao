package es;

import android.view.View;
import android.widget.Space;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.activity.chatroom.inputbox.view.ChatInputBoxActionButtonView;
import com.kakao.talk.activity.chatroom.inputbox.view.PlusChatInputBoxView;
import com.kakao.talk.theme.widget.ThemeConstraintLayout;
import com.kakao.talk.theme.widget.ThemeTextView;

/* JADX INFO: renamed from: es.e2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChatRoomPlusInputWindowBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2124e2 implements H5.a {
    public final PlusChatInputBoxView a;
    public final ThemeTextView b;
    public final ChatInputBoxActionButtonView c;
    public final ThemeConstraintLayout d;
    public final ChatInputBoxActionButtonView e;
    public final C2482y2 f;
    public final ChatInputBoxActionButtonView g;
    public final ConstraintLayout h;
    public final Space i;

    public C2124e2(PlusChatInputBoxView plusChatInputBoxView, ThemeTextView themeTextView, ChatInputBoxActionButtonView chatInputBoxActionButtonView, ThemeConstraintLayout themeConstraintLayout, ChatInputBoxActionButtonView chatInputBoxActionButtonView2, C2482y2 c2482y2, ChatInputBoxActionButtonView chatInputBoxActionButtonView3, ConstraintLayout constraintLayout, Space space) {
        this.a = plusChatInputBoxView;
        this.b = themeTextView;
        this.c = chatInputBoxActionButtonView;
        this.d = themeConstraintLayout;
        this.e = chatInputBoxActionButtonView2;
        this.f = c2482y2;
        this.g = chatInputBoxActionButtonView3;
        this.h = constraintLayout;
        this.i = space;
    }

    public static C2124e2 a(View view) {
        int i = 2131362665;
        ThemeTextView themeTextViewA = H5.b.a(view, 2131362665);
        if (themeTextViewA != null) {
            i = 2131364019;
            ChatInputBoxActionButtonView chatInputBoxActionButtonViewA = H5.b.a(view, 2131364019);
            if (chatInputBoxActionButtonViewA != null) {
                i = 2131364887;
                ThemeConstraintLayout themeConstraintLayoutA = H5.b.a(view, 2131364887);
                if (themeConstraintLayoutA != null) {
                    i = 2131365235;
                    ChatInputBoxActionButtonView chatInputBoxActionButtonViewA2 = H5.b.a(view, 2131365235);
                    if (chatInputBoxActionButtonViewA2 != null) {
                        i = 2131365282;
                        View viewA = H5.b.a(view, 2131365282);
                        if (viewA != null) {
                            C2482y2 c2482y2A = C2482y2.a(viewA);
                            i = 2131366449;
                            ChatInputBoxActionButtonView chatInputBoxActionButtonViewA3 = H5.b.a(view, 2131366449);
                            if (chatInputBoxActionButtonViewA3 != null) {
                                i = 2131366454;
                                ConstraintLayout constraintLayoutA = H5.b.a(view, 2131366454);
                                if (constraintLayoutA != null) {
                                    i = 2131366668;
                                    Space space = (Space) H5.b.a(view, 2131366668);
                                    if (space != null) {
                                        return new C2124e2((PlusChatInputBoxView) view, themeTextViewA, chatInputBoxActionButtonViewA, themeConstraintLayoutA, chatInputBoxActionButtonViewA2, c2482y2A, chatInputBoxActionButtonViewA3, constraintLayoutA, space);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public PlusChatInputBoxView getRoot() {
        return this.a;
    }
}
