package es;

import android.view.View;
import android.widget.FrameLayout;
import com.kakao.talk.core.ui.widget.TdRoundButton;
import com.kakao.talk.imagekiller.RecyclingImageView;
import com.kakao.talk.theme.widget.ThemeLinearLayout;
import com.kakao.talk.theme.widget.ThemeTextView;

/* JADX INFO: compiled from: SettingListItemSubDeviceBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Hf implements H5.a {
    public final FrameLayout a;
    public final TdRoundButton b;
    public final ThemeLinearLayout c;
    public final View d;
    public final FrameLayout e;
    public final RecyclingImageView f;
    public final ThemeTextView g;
    public final ThemeTextView h;
    public final ThemeTextView i;

    public Hf(FrameLayout frameLayout, TdRoundButton tdRoundButton, ThemeLinearLayout themeLinearLayout, View view, FrameLayout frameLayout2, RecyclingImageView recyclingImageView, ThemeTextView themeTextView, ThemeTextView themeTextView2, ThemeTextView themeTextView3) {
        this.a = frameLayout;
        this.b = tdRoundButton;
        this.c = themeLinearLayout;
        this.d = view;
        this.e = frameLayout2;
        this.f = recyclingImageView;
        this.g = themeTextView;
        this.h = themeTextView2;
        this.i = themeTextView3;
    }

    public static Hf a(View view) {
        int i = 2131362436;
        TdRoundButton tdRoundButton = (TdRoundButton) H5.b.a(view, 2131362436);
        if (tdRoundButton != null) {
            i = 2131362947;
            ThemeLinearLayout themeLinearLayoutA = H5.b.a(view, 2131362947);
            if (themeLinearLayoutA != null) {
                i = 2131363262;
                View viewA = H5.b.a(view, 2131363262);
                if (viewA != null) {
                    FrameLayout frameLayout = (FrameLayout) view;
                    i = 2131364536;
                    RecyclingImageView recyclingImageViewA = H5.b.a(view, 2131364536);
                    if (recyclingImageViewA != null) {
                        i = 2131367343;
                        ThemeTextView themeTextViewA = H5.b.a(view, 2131367343);
                        if (themeTextViewA != null) {
                            i = 2131367364;
                            ThemeTextView themeTextViewA2 = H5.b.a(view, 2131367364);
                            if (themeTextViewA2 != null) {
                                i = 2131367415;
                                ThemeTextView themeTextViewA3 = H5.b.a(view, 2131367415);
                                if (themeTextViewA3 != null) {
                                    return new Hf(frameLayout, tdRoundButton, themeLinearLayoutA, viewA, frameLayout, recyclingImageViewA, themeTextViewA, themeTextViewA2, themeTextViewA3);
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
    public FrameLayout getRoot() {
        return this.a;
    }
}
