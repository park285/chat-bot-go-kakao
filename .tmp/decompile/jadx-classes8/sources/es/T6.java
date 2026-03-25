package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.kakao.talk.core.ui.widget.TdSquareButton;
import com.kakao.talk.theme.widget.ThemeImageView;
import com.kakao.talk.theme.widget.ThemeRelativeLayout;
import com.kakao.talk.theme.widget.ThemeTextView;
import com.kakao.talk.widget.ChatLogItemLayout;
import com.kakao.talk.widget.ProfileView;

/* JADX INFO: compiled from: ItemCallHistoryBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class T6 implements H5.a {
    public final ThemeRelativeLayout a;
    public final TdSquareButton b;
    public final TdSquareButton c;
    public final ThemeImageView d;
    public final ThemeImageView e;
    public final ChatLogItemLayout f;
    public final ProfileView g;
    public final ThemeTextView h;
    public final ThemeTextView i;
    public final ThemeTextView j;

    public T6(ThemeRelativeLayout themeRelativeLayout, TdSquareButton tdSquareButton, TdSquareButton tdSquareButton2, ThemeImageView themeImageView, ThemeImageView themeImageView2, ChatLogItemLayout chatLogItemLayout, ProfileView profileView, ThemeTextView themeTextView, ThemeTextView themeTextView2, ThemeTextView themeTextView3) {
        this.a = themeRelativeLayout;
        this.b = tdSquareButton;
        this.c = tdSquareButton2;
        this.d = themeImageView;
        this.e = themeImageView2;
        this.f = chatLogItemLayout;
        this.g = profileView;
        this.h = themeTextView;
        this.i = themeTextView2;
        this.j = themeTextView3;
    }

    public static T6 a(View view) {
        int i = 2131362414;
        TdSquareButton tdSquareButton = (TdSquareButton) H5.b.a(view, 2131362414);
        if (tdSquareButton != null) {
            i = 2131362495;
            TdSquareButton tdSquareButton2 = (TdSquareButton) H5.b.a(view, 2131362495);
            if (tdSquareButton2 != null) {
                i = 2131364511;
                ThemeImageView themeImageViewA = H5.b.a(view, 2131364511);
                if (themeImageViewA != null) {
                    i = 2131364515;
                    ThemeImageView themeImageViewA2 = H5.b.a(view, 2131364515);
                    if (themeImageViewA2 != null) {
                        i = 2131364927;
                        ChatLogItemLayout chatLogItemLayoutA = H5.b.a(view, 2131364927);
                        if (chatLogItemLayoutA != null) {
                            i = 2131366062;
                            ProfileView profileViewA = H5.b.a(view, 2131366062);
                            if (profileViewA != null) {
                                i = 2131367327;
                                ThemeTextView themeTextViewA = H5.b.a(view, 2131367327);
                                if (themeTextViewA != null) {
                                    i = 2131367328;
                                    ThemeTextView themeTextViewA2 = H5.b.a(view, 2131367328);
                                    if (themeTextViewA2 != null) {
                                        i = 2131367375;
                                        ThemeTextView themeTextViewA3 = H5.b.a(view, 2131367375);
                                        if (themeTextViewA3 != null) {
                                            return new T6((ThemeRelativeLayout) view, tdSquareButton, tdSquareButton2, themeImageViewA, themeImageViewA2, chatLogItemLayoutA, profileViewA, themeTextViewA, themeTextViewA2, themeTextViewA3);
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

    public static T6 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559974, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ThemeRelativeLayout getRoot() {
        return this.a;
    }
}
