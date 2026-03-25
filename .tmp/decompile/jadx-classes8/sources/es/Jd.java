package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: compiled from: PlusStoreInquiryMenuInputBottomSheetBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Jd implements H5.a {
    public final RelativeLayout a;
    public final TextView b;
    public final EditText c;
    public final Dd d;
    public final ConstraintLayout e;
    public final ConstraintLayout f;
    public final TextView g;
    public final View h;
    public final FrameLayout i;
    public final View j;

    public Jd(RelativeLayout relativeLayout, TextView textView, EditText editText, Dd dd, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, TextView textView2, View view, FrameLayout frameLayout, View view2) {
        this.a = relativeLayout;
        this.b = textView;
        this.c = editText;
        this.d = dd;
        this.e = constraintLayout;
        this.f = constraintLayout2;
        this.g = textView2;
        this.h = view;
        this.i = frameLayout;
        this.j = view2;
    }

    public static Jd a(View view) {
        int i = 2131362394;
        TextView textView = (TextView) H5.b.a(view, 2131362394);
        if (textView != null) {
            i = 2131363514;
            EditText editText = (EditText) H5.b.a(view, 2131363514);
            if (editText != null) {
                i = 2131364391;
                View viewA = H5.b.a(view, 2131364391);
                if (viewA != null) {
                    Dd ddA = Dd.a(viewA);
                    i = 2131364866;
                    ConstraintLayout constraintLayoutA = H5.b.a(view, 2131364866);
                    if (constraintLayoutA != null) {
                        i = 2131364908;
                        ConstraintLayout constraintLayoutA2 = H5.b.a(view, 2131364908);
                        if (constraintLayoutA2 != null) {
                            i = 2131367504;
                            TextView textView2 = (TextView) H5.b.a(view, 2131367504);
                            if (textView2 != null) {
                                i = 2131367654;
                                View viewA2 = H5.b.a(view, 2131367654);
                                if (viewA2 != null) {
                                    i = 2131367657;
                                    FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131367657);
                                    if (frameLayout != null) {
                                        i = 2131367660;
                                        View viewA3 = H5.b.a(view, 2131367660);
                                        if (viewA3 != null) {
                                            return new Jd((RelativeLayout) view, textView, editText, ddA, constraintLayoutA, constraintLayoutA2, textView2, viewA2, frameLayout, viewA3);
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

    public static Jd c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static Jd d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560797, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.a;
    }
}
