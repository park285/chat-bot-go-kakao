package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.theme.widget.ThemeImageView;
import com.kakao.talk.theme.widget.ThemeTextView;

/* JADX INFO: renamed from: es.q2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChatToolGridItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2339q2 implements H5.a {
    public final ConstraintLayout a;
    public final ThemeImageView b;
    public final ThemeTextView c;

    public C2339q2(ConstraintLayout constraintLayout, ThemeImageView themeImageView, ThemeTextView themeTextView) {
        this.a = constraintLayout;
        this.b = themeImageView;
        this.c = themeTextView;
    }

    public static C2339q2 a(View view) {
        int i = 2131364536;
        ThemeImageView themeImageViewA = H5.b.a(view, 2131364536);
        if (themeImageViewA != null) {
            i = 2131367397;
            ThemeTextView themeTextViewA = H5.b.a(view, 2131367397);
            if (themeTextViewA != null) {
                return new C2339q2((ConstraintLayout) view, themeImageViewA, themeTextViewA);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2339q2 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559181, viewGroup, false);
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
