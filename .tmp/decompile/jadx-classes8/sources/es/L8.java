package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.core.ui.widget.TdCheckBox;

/* JADX INFO: compiled from: LayoutMediaPickerFooterBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class L8 implements H5.a {
    public final ConstraintLayout a;
    public final ImageButton b;
    public final ImageButton c;
    public final TdCheckBox d;
    public final LinearLayout e;

    public L8(ConstraintLayout constraintLayout, ImageButton imageButton, ImageButton imageButton2, TdCheckBox tdCheckBox, LinearLayout linearLayout) {
        this.a = constraintLayout;
        this.b = imageButton;
        this.c = imageButton2;
        this.d = tdCheckBox;
        this.e = linearLayout;
    }

    public static L8 a(View view) {
        int i = 2131363365;
        ImageButton imageButton = (ImageButton) H5.b.a(view, 2131363365);
        if (imageButton != null) {
            i = 2131366072;
            ImageButton imageButton2 = (ImageButton) H5.b.a(view, 2131366072);
            if (imageButton2 != null) {
                i = 2131366446;
                TdCheckBox tdCheckBox = (TdCheckBox) H5.b.a(view, 2131366446);
                if (tdCheckBox != null) {
                    i = 2131366447;
                    LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131366447);
                    if (linearLayout != null) {
                        return new L8((ConstraintLayout) view, imageButton, imageButton2, tdCheckBox, linearLayout);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static L8 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560285, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.a;
    }
}
