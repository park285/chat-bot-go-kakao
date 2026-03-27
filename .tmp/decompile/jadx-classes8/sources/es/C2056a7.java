package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.kakao.talk.theme.widget.ThemeTextView;

/* JADX INFO: renamed from: es.a7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ItemProfileDdaySectionBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2056a7 implements H5.a {
    public final LinearLayout a;
    public final View b;
    public final ThemeTextView c;

    public C2056a7(LinearLayout linearLayout, View view, ThemeTextView themeTextView) {
        this.a = linearLayout;
        this.b = view;
        this.c = themeTextView;
    }

    public static C2056a7 a(View view) {
        int i = 2131363262;
        View viewA = H5.b.a(view, 2131363262);
        if (viewA != null) {
            i = 2131367154;
            ThemeTextView themeTextViewA = H5.b.a(view, 2131367154);
            if (themeTextViewA != null) {
                return new C2056a7((LinearLayout) view, viewA, themeTextViewA);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2056a7 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559997, viewGroup, false);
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
