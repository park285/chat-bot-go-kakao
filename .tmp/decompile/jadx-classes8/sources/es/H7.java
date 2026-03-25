package es;

import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: compiled from: ItemSettingDdayBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class H7 implements H5.a {
    public final ConstraintLayout a;
    public final ConstraintLayout b;
    public final ConstraintLayout c;
    public final View d;
    public final View e;
    public final AppCompatImageButton f;
    public final TextView g;
    public final TextView h;
    public final TextView i;
    public final TextView j;
    public final TextView k;

    public H7(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, View view, View view2, AppCompatImageButton appCompatImageButton, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5) {
        this.a = constraintLayout;
        this.b = constraintLayout2;
        this.c = constraintLayout3;
        this.d = view;
        this.e = view2;
        this.f = appCompatImageButton;
        this.g = textView;
        this.h = textView2;
        this.i = textView3;
        this.j = textView4;
        this.k = textView5;
    }

    public static H7 a(View view) {
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        int i = 2131362995;
        ConstraintLayout constraintLayoutA = H5.b.a(view, 2131362995);
        if (constraintLayoutA != null) {
            i = 2131363264;
            View viewA = H5.b.a(view, 2131363264);
            if (viewA != null) {
                i = 2131363266;
                View viewA2 = H5.b.a(view, 2131363266);
                if (viewA2 != null) {
                    i = 2131363317;
                    AppCompatImageButton appCompatImageButtonA = H5.b.a(view, 2131363317);
                    if (appCompatImageButtonA != null) {
                        i = 2131367322;
                        TextView textView = (TextView) H5.b.a(view, 2131367322);
                        if (textView != null) {
                            i = 2131367343;
                            TextView textView2 = (TextView) H5.b.a(view, 2131367343);
                            if (textView2 != null) {
                                i = 2131367348;
                                TextView textView3 = (TextView) H5.b.a(view, 2131367348);
                                if (textView3 != null) {
                                    i = 2131367452;
                                    TextView textView4 = (TextView) H5.b.a(view, 2131367452);
                                    if (textView4 != null) {
                                        i = 2131367486;
                                        TextView textView5 = (TextView) H5.b.a(view, 2131367486);
                                        if (textView5 != null) {
                                            return new H7(constraintLayout, constraintLayout, constraintLayoutA, viewA, viewA2, appCompatImageButtonA, textView, textView2, textView3, textView4, textView5);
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

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.a;
    }
}
