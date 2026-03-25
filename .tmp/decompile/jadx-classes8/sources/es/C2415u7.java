package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: renamed from: es.u7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ItemProfileStickerViewcountBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2415u7 implements H5.a {
    public final ConstraintLayout a;
    public final FrameLayout b;
    public final ConstraintLayout c;
    public final View d;
    public final LinearLayout e;
    public final TextView f;
    public final TextView g;

    public C2415u7(ConstraintLayout constraintLayout, FrameLayout frameLayout, ConstraintLayout constraintLayout2, View view, LinearLayout linearLayout, TextView textView, TextView textView2) {
        this.a = constraintLayout;
        this.b = frameLayout;
        this.c = constraintLayout2;
        this.d = view;
        this.e = linearLayout;
        this.f = textView;
        this.g = textView2;
    }

    public static C2415u7 a(View view) {
        int i = 2131362995;
        FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131362995);
        if (frameLayout != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) view;
            i = 2131366507;
            View viewA = H5.b.a(view, 2131366507);
            if (viewA != null) {
                i = 2131367762;
                LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131367762);
                if (linearLayout != null) {
                    i = 2131367763;
                    TextView textView = (TextView) H5.b.a(view, 2131367763);
                    if (textView != null) {
                        i = 2131367764;
                        TextView textView2 = (TextView) H5.b.a(view, 2131367764);
                        if (textView2 != null) {
                            return new C2415u7(constraintLayout, frameLayout, constraintLayout, viewA, linearLayout, textView, textView2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2415u7 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560018, viewGroup, false);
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
