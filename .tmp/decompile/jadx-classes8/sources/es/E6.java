package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import com.kakao.talk.widget.CustomEditText;

/* JADX INFO: compiled from: GlobalSearchEditTextViewBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class E6 implements H5.a {
    public final LinearLayout a;
    public final ImageButton b;
    public final LinearLayout c;
    public final CustomEditText d;
    public final ImageButton e;

    public E6(LinearLayout linearLayout, ImageButton imageButton, LinearLayout linearLayout2, CustomEditText customEditText, ImageButton imageButton2) {
        this.a = linearLayout;
        this.b = imageButton;
        this.c = linearLayout2;
        this.d = customEditText;
        this.e = imageButton2;
    }

    public static E6 a(View view) {
        int i = 2131362388;
        ImageButton imageButton = (ImageButton) H5.b.a(view, 2131362388);
        if (imageButton != null) {
            LinearLayout linearLayout = (LinearLayout) view;
            i = 2131363398;
            CustomEditText customEditTextA = H5.b.a(view, 2131363398);
            if (customEditTextA != null) {
                i = 2131366064;
                ImageButton imageButton2 = (ImageButton) H5.b.a(view, 2131366064);
                if (imageButton2 != null) {
                    return new E6(linearLayout, imageButton, linearLayout, customEditTextA, imageButton2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static E6 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559922, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.a;
    }
}
