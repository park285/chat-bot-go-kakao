package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ScrollView;
import com.kakao.talk.theme.widget.ThemeLinearLayout;
import com.kakao.talk.util.view.FontSizeAdjustableThemeTextView;

/* JADX INFO: renamed from: es.l2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChatRoomWarehouseInvitingPopupBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2249l2 implements H5.a {
    public final ScrollView a;
    public final ThemeLinearLayout b;
    public final ThemeLinearLayout c;
    public final ThemeLinearLayout d;
    public final ImageView e;
    public final FontSizeAdjustableThemeTextView f;

    public C2249l2(ScrollView scrollView, ThemeLinearLayout themeLinearLayout, ThemeLinearLayout themeLinearLayout2, ThemeLinearLayout themeLinearLayout3, ImageView imageView, FontSizeAdjustableThemeTextView fontSizeAdjustableThemeTextView) {
        this.a = scrollView;
        this.b = themeLinearLayout;
        this.c = themeLinearLayout2;
        this.d = themeLinearLayout3;
        this.e = imageView;
        this.f = fontSizeAdjustableThemeTextView;
    }

    public static C2249l2 a(View view) {
        int i = 2131364467;
        ThemeLinearLayout themeLinearLayoutA = H5.b.a(view, 2131364467);
        if (themeLinearLayoutA != null) {
            i = 2131364468;
            ThemeLinearLayout themeLinearLayoutA2 = H5.b.a(view, 2131364468);
            if (themeLinearLayoutA2 != null) {
                i = 2131364469;
                ThemeLinearLayout themeLinearLayoutA3 = H5.b.a(view, 2131364469);
                if (themeLinearLayoutA3 != null) {
                    i = 2131364470;
                    ImageView imageView = (ImageView) H5.b.a(view, 2131364470);
                    if (imageView != null) {
                        i = 2131364471;
                        FontSizeAdjustableThemeTextView fontSizeAdjustableThemeTextViewA = H5.b.a(view, 2131364471);
                        if (fontSizeAdjustableThemeTextViewA != null) {
                            return new C2249l2((ScrollView) view, themeLinearLayoutA, themeLinearLayoutA2, themeLinearLayoutA3, imageView, fontSizeAdjustableThemeTextViewA);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2249l2 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559173, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ScrollView getRoot() {
        return this.a;
    }
}
