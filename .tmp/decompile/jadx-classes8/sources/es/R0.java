package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.kakao.talk.core.ui.widget.TdCheckBox;

/* JADX INFO: compiled from: BizpluginSecureImagesBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class R0 implements H5.a {
    public final LinearLayout a;
    public final TextView b;
    public final Button c;
    public final TdCheckBox d;
    public final Button e;
    public final TextView f;
    public final ImageButton g;
    public final TextView h;
    public final ConstraintLayout i;
    public final TextView j;
    public final RecyclerView k;
    public final LinearLayout l;
    public final Button m;
    public final LinearLayout n;
    public final LinearLayout o;
    public final TextView p;
    public final LinearLayout q;
    public final ProgressBar r;
    public final LinearLayout s;
    public final TextView t;

    public R0(LinearLayout linearLayout, TextView textView, Button button, TdCheckBox tdCheckBox, Button button2, TextView textView2, ImageButton imageButton, TextView textView3, ConstraintLayout constraintLayout, TextView textView4, RecyclerView recyclerView, LinearLayout linearLayout2, Button button3, LinearLayout linearLayout3, LinearLayout linearLayout4, TextView textView5, LinearLayout linearLayout5, ProgressBar progressBar, LinearLayout linearLayout6, TextView textView6) {
        this.a = linearLayout;
        this.b = textView;
        this.c = button;
        this.d = tdCheckBox;
        this.e = button2;
        this.f = textView2;
        this.g = imageButton;
        this.h = textView3;
        this.i = constraintLayout;
        this.j = textView4;
        this.k = recyclerView;
        this.l = linearLayout2;
        this.m = button3;
        this.n = linearLayout3;
        this.o = linearLayout4;
        this.p = textView5;
        this.q = linearLayout5;
        this.r = progressBar;
        this.s = linearLayout6;
        this.t = textView6;
    }

    public static R0 a(View view) {
        int i = 2131362021;
        TextView textView = (TextView) H5.b.a(view, 2131362021);
        if (textView != null) {
            i = 2131362569;
            Button button = (Button) H5.b.a(view, 2131362569);
            if (button != null) {
                i = 2131362696;
                TdCheckBox tdCheckBox = (TdCheckBox) H5.b.a(view, 2131362696);
                if (tdCheckBox != null) {
                    i = 2131362930;
                    Button button2 = (Button) H5.b.a(view, 2131362930);
                    if (button2 != null) {
                        i = 2131362986;
                        TextView textView2 = (TextView) H5.b.a(view, 2131362986);
                        if (textView2 != null) {
                            i = 2131363229;
                            ImageButton imageButton = (ImageButton) H5.b.a(view, 2131363229);
                            if (imageButton != null) {
                                i = 2131364263;
                                TextView textView3 = (TextView) H5.b.a(view, 2131364263);
                                if (textView3 != null) {
                                    i = 2131365572;
                                    ConstraintLayout constraintLayoutA = H5.b.a(view, 2131365572);
                                    if (constraintLayoutA != null) {
                                        i = 2131365573;
                                        TextView textView4 = (TextView) H5.b.a(view, 2131365573);
                                        if (textView4 != null) {
                                            i = 2131366152;
                                            RecyclerView recyclerViewA = H5.b.a(view, 2131366152);
                                            if (recyclerViewA != null) {
                                                LinearLayout linearLayout = (LinearLayout) view;
                                                i = 2131366442;
                                                Button button3 = (Button) H5.b.a(view, 2131366442);
                                                if (button3 != null) {
                                                    i = 2131366965;
                                                    LinearLayout linearLayout2 = (LinearLayout) H5.b.a(view, 2131366965);
                                                    if (linearLayout2 != null) {
                                                        i = 2131366967;
                                                        LinearLayout linearLayout3 = (LinearLayout) H5.b.a(view, 2131366967);
                                                        if (linearLayout3 != null) {
                                                            i = 2131367154;
                                                            TextView textView5 = (TextView) H5.b.a(view, 2131367154);
                                                            if (textView5 != null) {
                                                                i = 2131367634;
                                                                LinearLayout linearLayout4 = (LinearLayout) H5.b.a(view, 2131367634);
                                                                if (linearLayout4 != null) {
                                                                    i = 2131367636;
                                                                    ProgressBar progressBar = (ProgressBar) H5.b.a(view, 2131367636);
                                                                    if (progressBar != null) {
                                                                        i = 2131367637;
                                                                        LinearLayout linearLayout5 = (LinearLayout) H5.b.a(view, 2131367637);
                                                                        if (linearLayout5 != null) {
                                                                            i = 2131367638;
                                                                            TextView textView6 = (TextView) H5.b.a(view, 2131367638);
                                                                            if (textView6 != null) {
                                                                                return new R0(linearLayout, textView, button, tdCheckBox, button2, textView2, imageButton, textView3, constraintLayoutA, textView4, recyclerViewA, linearLayout, button3, linearLayout2, linearLayout3, textView5, linearLayout4, progressBar, linearLayout5, textView6);
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static R0 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131558581, viewGroup, false);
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
