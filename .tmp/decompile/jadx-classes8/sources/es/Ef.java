package es;

import android.view.View;
import android.widget.ImageView;
import com.kakao.talk.core.ui.widget.TdCheckBox;
import com.kakao.talk.theme.widget.ThemeRelativeLayout;
import com.kakao.talk.theme.widget.ThemeTextView;

/* JADX INFO: compiled from: SelectAllItemLayoutBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Ef implements H5.a {
    public final ThemeRelativeLayout a;
    public final TdCheckBox b;
    public final ImageView c;
    public final ThemeTextView d;

    public Ef(ThemeRelativeLayout themeRelativeLayout, TdCheckBox tdCheckBox, ImageView imageView, ThemeTextView themeTextView) {
        this.a = themeRelativeLayout;
        this.b = tdCheckBox;
        this.c = imageView;
        this.d = themeTextView;
    }

    public static Ef a(View view) {
        int i = 2131362680;
        TdCheckBox tdCheckBox = (TdCheckBox) H5.b.a(view, 2131362680);
        if (tdCheckBox != null) {
            i = 2131364516;
            ImageView imageView = (ImageView) H5.b.a(view, 2131364516);
            if (imageView != null) {
                i = 2131366409;
                ThemeTextView themeTextViewA = H5.b.a(view, 2131366409);
                if (themeTextViewA != null) {
                    return new Ef((ThemeRelativeLayout) view, tdCheckBox, imageView, themeTextViewA);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ThemeRelativeLayout getRoot() {
        return this.a;
    }
}
