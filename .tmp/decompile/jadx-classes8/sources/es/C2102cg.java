package es;

import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import com.kakao.talk.theme.widget.ThemeView;

/* JADX INFO: renamed from: es.cg, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SuggestSectionViewItemLayoutBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2102cg implements H5.a {
    public final ConstraintLayout a;
    public final ThemeView b;
    public final TextView c;
    public final TextView d;
    public final Guideline e;

    public C2102cg(ConstraintLayout constraintLayout, ThemeView themeView, TextView textView, TextView textView2, Guideline guideline) {
        this.a = constraintLayout;
        this.b = themeView;
        this.c = textView;
        this.d = textView2;
        this.e = guideline;
    }

    public static C2102cg a(View view) {
        int i = 2131363264;
        ThemeView themeViewA = H5.b.a(view, 2131363264);
        if (themeViewA != null) {
            i = 2131363460;
            TextView textView = (TextView) H5.b.a(view, 2131363460);
            if (textView != null) {
                i = 2131364054;
                TextView textView2 = (TextView) H5.b.a(view, 2131364054);
                if (textView2 != null) {
                    i = 2131367243;
                    Guideline guidelineA = H5.b.a(view, 2131367243);
                    if (guidelineA != null) {
                        return new C2102cg((ConstraintLayout) view, themeViewA, textView, textView2, guidelineA);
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
