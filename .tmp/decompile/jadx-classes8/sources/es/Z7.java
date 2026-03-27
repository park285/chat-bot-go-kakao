package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.google.android.material.imageview.ShapeableImageView;
import com.kakao.talk.activity.setting.theme.adapter.ThemeSelectListActionButton;
import com.kakao.talk.theme.widget.ThemeTextView;

/* JADX INFO: compiled from: ItemSettingThemeBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Z7 implements H5.a {
    public final RelativeLayout a;
    public final ThemeSelectListActionButton b;
    public final ImageView c;
    public final ShapeableImageView d;
    public final TextView e;
    public final ThemeTextView f;
    public final ThemeTextView g;

    public Z7(RelativeLayout relativeLayout, ThemeSelectListActionButton themeSelectListActionButton, ImageView imageView, ShapeableImageView shapeableImageView, TextView textView, ThemeTextView themeTextView, ThemeTextView themeTextView2) {
        this.a = relativeLayout;
        this.b = themeSelectListActionButton;
        this.c = imageView;
        this.d = shapeableImageView;
        this.e = textView;
        this.f = themeTextView;
        this.g = themeTextView2;
    }

    public static Z7 a(View view) {
        int i = 2131361905;
        ThemeSelectListActionButton themeSelectListActionButtonA = H5.b.a(view, 2131361905);
        if (themeSelectListActionButtonA != null) {
            i = 2131364547;
            ImageView imageView = (ImageView) H5.b.a(view, 2131364547);
            if (imageView != null) {
                i = 2131364571;
                ShapeableImageView shapeableImageViewA = H5.b.a(view, 2131364571);
                if (shapeableImageViewA != null) {
                    i = 2131367305;
                    TextView textView = (TextView) H5.b.a(view, 2131367305);
                    if (textView != null) {
                        i = 2131367504;
                        ThemeTextView themeTextViewA = H5.b.a(view, 2131367504);
                        if (themeTextViewA != null) {
                            i = 2131367512;
                            ThemeTextView themeTextViewA2 = H5.b.a(view, 2131367512);
                            if (themeTextViewA2 != null) {
                                return new Z7((RelativeLayout) view, themeSelectListActionButtonA, imageView, shapeableImageViewA, textView, themeTextViewA, themeTextViewA2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static Z7 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560072, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.a;
    }
}
