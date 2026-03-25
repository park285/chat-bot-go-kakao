package es;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.kakao.talk.activity.chatroom.inputbox.view.ChatInputBoxActionButtonView;
import com.kakao.talk.theme.widget.ThemeConstraintLayout;
import com.kakao.talk.util.view.FontSizeAdjustableThemeTextView;

/* JADX INFO: compiled from: ChatRoomInputboxSearchBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class B1 implements H5.a {
    public final ThemeConstraintLayout a;
    public final ImageView b;
    public final ImageView c;
    public final ImageView d;
    public final FontSizeAdjustableThemeTextView e;
    public final FontSizeAdjustableThemeTextView f;
    public final FontSizeAdjustableThemeTextView g;
    public final LinearLayout h;
    public final ChatInputBoxActionButtonView i;
    public final ChatInputBoxActionButtonView j;

    public B1(ThemeConstraintLayout themeConstraintLayout, ImageView imageView, ImageView imageView2, ImageView imageView3, FontSizeAdjustableThemeTextView fontSizeAdjustableThemeTextView, FontSizeAdjustableThemeTextView fontSizeAdjustableThemeTextView2, FontSizeAdjustableThemeTextView fontSizeAdjustableThemeTextView3, LinearLayout linearLayout, ChatInputBoxActionButtonView chatInputBoxActionButtonView, ChatInputBoxActionButtonView chatInputBoxActionButtonView2) {
        this.a = themeConstraintLayout;
        this.b = imageView;
        this.c = imageView2;
        this.d = imageView3;
        this.e = fontSizeAdjustableThemeTextView;
        this.f = fontSizeAdjustableThemeTextView2;
        this.g = fontSizeAdjustableThemeTextView3;
        this.h = linearLayout;
        this.i = chatInputBoxActionButtonView;
        this.j = chatInputBoxActionButtonView2;
    }

    public static B1 a(View view) {
        int i = 2131364452;
        ImageView imageView = (ImageView) H5.b.a(view, 2131364452);
        if (imageView != null) {
            i = 2131364453;
            ImageView imageView2 = (ImageView) H5.b.a(view, 2131364453);
            if (imageView2 != null) {
                i = 2131364454;
                ImageView imageView3 = (ImageView) H5.b.a(view, 2131364454);
                if (imageView3 != null) {
                    i = 2131364455;
                    FontSizeAdjustableThemeTextView fontSizeAdjustableThemeTextViewA = H5.b.a(view, 2131364455);
                    if (fontSizeAdjustableThemeTextViewA != null) {
                        i = 2131364456;
                        FontSizeAdjustableThemeTextView fontSizeAdjustableThemeTextViewA2 = H5.b.a(view, 2131364456);
                        if (fontSizeAdjustableThemeTextViewA2 != null) {
                            i = 2131364457;
                            FontSizeAdjustableThemeTextView fontSizeAdjustableThemeTextViewA3 = H5.b.a(view, 2131364457);
                            if (fontSizeAdjustableThemeTextViewA3 != null) {
                                i = 2131364877;
                                LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131364877);
                                if (linearLayout != null) {
                                    i = 2131364914;
                                    ChatInputBoxActionButtonView chatInputBoxActionButtonViewA = H5.b.a(view, 2131364914);
                                    if (chatInputBoxActionButtonViewA != null) {
                                        i = 2131364915;
                                        ChatInputBoxActionButtonView chatInputBoxActionButtonViewA2 = H5.b.a(view, 2131364915);
                                        if (chatInputBoxActionButtonViewA2 != null) {
                                            return new B1((ThemeConstraintLayout) view, imageView, imageView2, imageView3, fontSizeAdjustableThemeTextViewA, fontSizeAdjustableThemeTextViewA2, fontSizeAdjustableThemeTextViewA3, linearLayout, chatInputBoxActionButtonViewA, chatInputBoxActionButtonViewA2);
                                        }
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
    public ThemeConstraintLayout getRoot() {
        return this.a;
    }
}
