package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.kakao.talk.activity.chatroom.inputbox.view.ChatInputBoxActionButtonView;
import com.kakao.talk.theme.widget.ThemeLinearLayout;
import com.kakao.talk.theme.widget.ThemeTextView;
import com.kakao.talk.util.view.FontSizeAdjustableThemeTextView;

/* JADX INFO: renamed from: es.w8, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LayoutChatToolAlbumHeaderBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2452w8 implements H5.a {
    public final View a;
    public final ThemeTextView b;
    public final ChatInputBoxActionButtonView c;
    public final ThemeTextView d;
    public final ThemeLinearLayout e;
    public final FontSizeAdjustableThemeTextView f;

    public C2452w8(View view, ThemeTextView themeTextView, ChatInputBoxActionButtonView chatInputBoxActionButtonView, ThemeTextView themeTextView2, ThemeLinearLayout themeLinearLayout, FontSizeAdjustableThemeTextView fontSizeAdjustableThemeTextView) {
        this.a = view;
        this.b = themeTextView;
        this.c = chatInputBoxActionButtonView;
        this.d = themeTextView2;
        this.e = themeLinearLayout;
        this.f = fontSizeAdjustableThemeTextView;
    }

    public static C2452w8 a(View view) {
        int i = 2131362546;
        ThemeTextView themeTextViewA = H5.b.a(view, 2131362546);
        if (themeTextViewA != null) {
            i = 2131362856;
            ChatInputBoxActionButtonView chatInputBoxActionButtonViewA = H5.b.a(view, 2131362856);
            if (chatInputBoxActionButtonViewA != null) {
                i = 2131366413;
                ThemeTextView themeTextViewA2 = H5.b.a(view, 2131366413);
                if (themeTextViewA2 != null) {
                    i = 2131366448;
                    ThemeLinearLayout themeLinearLayoutA = H5.b.a(view, 2131366448);
                    if (themeLinearLayoutA != null) {
                        i = 2131367154;
                        FontSizeAdjustableThemeTextView fontSizeAdjustableThemeTextViewA = H5.b.a(view, 2131367154);
                        if (fontSizeAdjustableThemeTextViewA != null) {
                            return new C2452w8(view, themeTextViewA, chatInputBoxActionButtonViewA, themeTextViewA2, themeLinearLayoutA, fontSizeAdjustableThemeTextViewA);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2452w8 b(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(2131560233, viewGroup);
        return a(viewGroup);
    }

    public View getRoot() {
        return this.a;
    }
}
