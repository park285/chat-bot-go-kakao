package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.theme.widget.ThemeTextView;

/* JADX INFO: compiled from: MessagePreviewActionItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class U9 implements H5.a {
    public final ConstraintLayout a;
    public final AppCompatTextView b;
    public final ThemeTextView c;

    public U9(ConstraintLayout constraintLayout, AppCompatTextView appCompatTextView, ThemeTextView themeTextView) {
        this.a = constraintLayout;
        this.b = appCompatTextView;
        this.c = themeTextView;
    }

    public static U9 a(View view) {
        int i = 2131367544;
        AppCompatTextView appCompatTextViewA = H5.b.a(view, 2131367544);
        if (appCompatTextViewA != null) {
            i = 2131367592;
            ThemeTextView themeTextViewA = H5.b.a(view, 2131367592);
            if (themeTextViewA != null) {
                return new U9((ConstraintLayout) view, appCompatTextViewA, themeTextViewA);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static U9 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560439, viewGroup, false);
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
