package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.kakao.talk.core.ui.widget.TdRadioButton;
import com.kakao.talk.core.ui.widget.TdRoundButton;

/* JADX INFO: compiled from: SettingsThemeListActionButtonLayoutBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Kf implements H5.a {
    public final FrameLayout a;
    public final ImageView b;
    public final TdRadioButton c;
    public final TdRoundButton d;

    public Kf(FrameLayout frameLayout, ImageView imageView, TdRadioButton tdRadioButton, TdRoundButton tdRoundButton) {
        this.a = frameLayout;
        this.b = imageView;
        this.c = tdRadioButton;
        this.d = tdRoundButton;
    }

    public static Kf a(View view) {
        int i = 2131364312;
        ImageView imageView = (ImageView) H5.b.a(view, 2131364312);
        if (imageView != null) {
            i = 2131366097;
            TdRadioButton tdRadioButton = (TdRadioButton) H5.b.a(view, 2131366097);
            if (tdRadioButton != null) {
                i = 2131366275;
                TdRoundButton tdRoundButton = (TdRoundButton) H5.b.a(view, 2131366275);
                if (tdRoundButton != null) {
                    return new Kf((FrameLayout) view, imageView, tdRadioButton, tdRoundButton);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static Kf c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131561527, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FrameLayout getRoot() {
        return this.a;
    }
}
