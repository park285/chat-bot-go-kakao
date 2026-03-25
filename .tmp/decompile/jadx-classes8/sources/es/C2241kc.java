package es;

import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.theme.widget.ThemeImageView;
import com.kakao.talk.theme.widget.ThemeTextView;

/* JADX INFO: renamed from: es.kc, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PlusFriendEditInputLayoutBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2241kc implements H5.a {
    public final ConstraintLayout a;
    public final EditText b;
    public final ThemeImageView c;
    public final TextView d;
    public final ThemeTextView e;
    public final View f;

    public C2241kc(ConstraintLayout constraintLayout, EditText editText, ThemeImageView themeImageView, TextView textView, ThemeTextView themeTextView, View view) {
        this.a = constraintLayout;
        this.b = editText;
        this.c = themeImageView;
        this.d = textView;
        this.e = themeTextView;
        this.f = view;
    }

    public static C2241kc a(View view) {
        int i = 2131363512;
        EditText editText = (EditText) H5.b.a(view, 2131363512);
        if (editText != null) {
            i = 2131364538;
            ThemeImageView themeImageViewA = H5.b.a(view, 2131364538);
            if (themeImageViewA != null) {
                i = 2131365302;
                TextView textView = (TextView) H5.b.a(view, 2131365302);
                if (textView != null) {
                    i = 2131367334;
                    ThemeTextView themeTextViewA = H5.b.a(view, 2131367334);
                    if (themeTextViewA != null) {
                        i = 2131367658;
                        View viewA = H5.b.a(view, 2131367658);
                        if (viewA != null) {
                            return new C2241kc((ConstraintLayout) view, editText, themeImageViewA, textView, themeTextViewA, viewA);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.a;
    }
}
