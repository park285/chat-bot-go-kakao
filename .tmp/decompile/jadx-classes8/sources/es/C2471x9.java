package es;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.kakao.talk.core.ui.widget.TdCheckBox;
import com.kakao.talk.theme.widget.ThemeRelativeLayout;
import com.kakao.talk.theme.widget.ThemeTextView;

/* JADX INFO: renamed from: es.x9, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ListItemFriendPickerSelectAllBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2471x9 implements H5.a {
    public final FrameLayout a;
    public final TdCheckBox b;
    public final ImageView c;
    public final ThemeTextView d;
    public final ThemeRelativeLayout e;

    public C2471x9(FrameLayout frameLayout, TdCheckBox tdCheckBox, ImageView imageView, ThemeTextView themeTextView, ThemeRelativeLayout themeRelativeLayout) {
        this.a = frameLayout;
        this.b = tdCheckBox;
        this.c = imageView;
        this.d = themeTextView;
        this.e = themeRelativeLayout;
    }

    public static C2471x9 a(View view) {
        int i = 2131362680;
        TdCheckBox tdCheckBox = (TdCheckBox) H5.b.a(view, 2131362680);
        if (tdCheckBox != null) {
            i = 2131364516;
            ImageView imageView = (ImageView) H5.b.a(view, 2131364516);
            if (imageView != null) {
                i = 2131366409;
                ThemeTextView themeTextViewA = H5.b.a(view, 2131366409);
                if (themeTextViewA != null) {
                    i = 2131366410;
                    ThemeRelativeLayout themeRelativeLayoutA = H5.b.a(view, 2131366410);
                    if (themeRelativeLayoutA != null) {
                        return new C2471x9((FrameLayout) view, tdCheckBox, imageView, themeTextViewA, themeRelativeLayoutA);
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
