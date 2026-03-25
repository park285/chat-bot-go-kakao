package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

/* JADX INFO: compiled from: PlusFriendVisualizationInputFieldItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Zc implements H5.a {
    public final ConstraintLayout a;
    public final TextInputEditText b;
    public final TextInputLayout c;
    public final TextView d;

    public Zc(ConstraintLayout constraintLayout, TextInputEditText textInputEditText, TextInputLayout textInputLayout, TextView textView) {
        this.a = constraintLayout;
        this.b = textInputEditText;
        this.c = textInputLayout;
        this.d = textView;
    }

    public static Zc a(View view) {
        int i = 2131364483;
        TextInputEditText textInputEditTextA = H5.b.a(view, 2131364483);
        if (textInputEditTextA != null) {
            i = 2131364484;
            TextInputLayout textInputLayoutA = H5.b.a(view, 2131364484);
            if (textInputLayoutA != null) {
                i = 2131367379;
                TextView textView = (TextView) H5.b.a(view, 2131367379);
                if (textView != null) {
                    return new Zc((ConstraintLayout) view, textInputEditTextA, textInputLayoutA, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static Zc c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560755, viewGroup, false);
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
