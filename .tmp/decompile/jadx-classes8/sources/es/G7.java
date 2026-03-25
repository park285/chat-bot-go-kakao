package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.kakao.talk.core.ui.widget.TdRadioButton;

/* JADX INFO: compiled from: ItemSettingDaynightModeBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class G7 implements H5.a {
    public final RelativeLayout a;
    public final ImageView b;
    public final TdRadioButton c;
    public final TextView d;
    public final TextView e;

    public G7(RelativeLayout relativeLayout, ImageView imageView, TdRadioButton tdRadioButton, TextView textView, TextView textView2) {
        this.a = relativeLayout;
        this.b = imageView;
        this.c = tdRadioButton;
        this.d = textView;
        this.e = textView2;
    }

    public static G7 a(View view) {
        int i = 2131364526;
        ImageView imageView = (ImageView) H5.b.a(view, 2131364526);
        if (imageView != null) {
            i = 2131366117;
            TdRadioButton tdRadioButton = (TdRadioButton) H5.b.a(view, 2131366117);
            if (tdRadioButton != null) {
                i = 2131367352;
                TextView textView = (TextView) H5.b.a(view, 2131367352);
                if (textView != null) {
                    i = 2131367353;
                    TextView textView2 = (TextView) H5.b.a(view, 2131367353);
                    if (textView2 != null) {
                        return new G7((RelativeLayout) view, imageView, tdRadioButton, textView, textView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static G7 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560039, viewGroup, false);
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
