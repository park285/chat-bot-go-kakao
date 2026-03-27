package es;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: renamed from: es.t2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChatroomActionBottomTwoButtonLayoutBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2392t2 implements H5.a {
    public final LinearLayout a;
    public final ConstraintLayout b;
    public final ConstraintLayout c;
    public final LinearLayout d;
    public final TextView e;
    public final TextView f;
    public final TextView g;
    public final TextView h;
    public final View i;

    public C2392t2(LinearLayout linearLayout, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, LinearLayout linearLayout2, TextView textView, TextView textView2, TextView textView3, TextView textView4, View view) {
        this.a = linearLayout;
        this.b = constraintLayout;
        this.c = constraintLayout2;
        this.d = linearLayout2;
        this.e = textView;
        this.f = textView2;
        this.g = textView3;
        this.h = textView4;
        this.i = view;
    }

    public static C2392t2 a(View view) {
        int i = 2131361901;
        ConstraintLayout constraintLayoutA = H5.b.a(view, 2131361901);
        if (constraintLayoutA != null) {
            i = 2131361902;
            ConstraintLayout constraintLayoutA2 = H5.b.a(view, 2131361902);
            if (constraintLayoutA2 != null) {
                LinearLayout linearLayout = (LinearLayout) view;
                i = 2131361904;
                TextView textView = (TextView) H5.b.a(view, 2131361904);
                if (textView != null) {
                    i = 2131361936;
                    TextView textView2 = (TextView) H5.b.a(view, 2131361936);
                    if (textView2 != null) {
                        i = 2131366393;
                        TextView textView3 = (TextView) H5.b.a(view, 2131366393);
                        if (textView3 != null) {
                            i = 2131366394;
                            TextView textView4 = (TextView) H5.b.a(view, 2131366394);
                            if (textView4 != null) {
                                i = 2131367675;
                                View viewA = H5.b.a(view, 2131367675);
                                if (viewA != null) {
                                    return new C2392t2(linearLayout, constraintLayoutA, constraintLayoutA2, linearLayout, textView, textView2, textView3, textView4, viewA);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.a;
    }
}
