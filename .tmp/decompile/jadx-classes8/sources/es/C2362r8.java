package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: renamed from: es.r8, reason: case insensitive filesystem */
/* JADX INFO: compiled from: KakaoMusicWidgetBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2362r8 implements H5.a {
    public final ConstraintLayout a;
    public final TextView b;
    public final View c;
    public final LinearLayout d;
    public final TextView e;
    public final View f;

    public C2362r8(ConstraintLayout constraintLayout, TextView textView, View view, LinearLayout linearLayout, TextView textView2, View view2) {
        this.a = constraintLayout;
        this.b = textView;
        this.c = view;
        this.d = linearLayout;
        this.e = textView2;
        this.f = view2;
    }

    public static C2362r8 a(View view) {
        int i = 2131362101;
        TextView textView = (TextView) H5.b.a(view, 2131362101);
        if (textView != null) {
            i = 2131362307;
            View viewA = H5.b.a(view, 2131362307);
            if (viewA != null) {
                i = 2131364595;
                LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131364595);
                if (linearLayout != null) {
                    i = 2131367154;
                    TextView textView2 = (TextView) H5.b.a(view, 2131367154);
                    if (textView2 != null) {
                        i = 2131367229;
                        View viewA2 = H5.b.a(view, 2131367229);
                        if (viewA2 != null) {
                            return new C2362r8((ConstraintLayout) view, textView, viewA, linearLayout, textView2, viewA2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2362r8 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560101, viewGroup, false);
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
