package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.kakao.talk.widget.RoundedFrameLayout;

/* JADX INFO: renamed from: es.d3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DialogWalkthroughBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2107d3 implements H5.a {
    public final ConstraintLayout a;
    public final RoundedFrameLayout b;
    public final ConstraintLayout c;
    public final ConstraintLayout d;
    public final LinearLayout e;
    public final Button f;
    public final ViewPager2 g;
    public final ViewPager2 h;
    public final Button i;

    public C2107d3(ConstraintLayout constraintLayout, RoundedFrameLayout roundedFrameLayout, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, LinearLayout linearLayout, Button button, ViewPager2 viewPager2, ViewPager2 viewPager22, Button button2) {
        this.a = constraintLayout;
        this.b = roundedFrameLayout;
        this.c = constraintLayout2;
        this.d = constraintLayout3;
        this.e = linearLayout;
        this.f = button;
        this.g = viewPager2;
        this.h = viewPager22;
        this.i = button2;
    }

    public static C2107d3 a(View view) {
        int i = 2131362947;
        RoundedFrameLayout roundedFrameLayoutA = H5.b.a(view, 2131362947);
        if (roundedFrameLayoutA != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) view;
            i = 2131364394;
            ConstraintLayout constraintLayoutA = H5.b.a(view, 2131364394);
            if (constraintLayoutA != null) {
                LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131364401);
                i = 2131365453;
                Button button = (Button) H5.b.a(view, 2131365453);
                if (button != null) {
                    i = 2131365670;
                    ViewPager2 viewPager2A = H5.b.a(view, 2131365670);
                    if (viewPager2A != null) {
                        ViewPager2 viewPager2A2 = H5.b.a(view, 2131365673);
                        i = 2131366608;
                        Button button2 = (Button) H5.b.a(view, 2131366608);
                        if (button2 != null) {
                            return new C2107d3(constraintLayout, roundedFrameLayoutA, constraintLayout, constraintLayoutA, linearLayout, button, viewPager2A, viewPager2A2, button2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2107d3 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559376, viewGroup, false);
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
