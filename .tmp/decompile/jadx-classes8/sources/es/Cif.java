package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.kakao.talk.core.ui.widget.TdSquareButton;

/* JADX INFO: renamed from: es.if, reason: invalid class name */
/* JADX INFO: compiled from: ProfileZzngBadgeBottomSheetViewBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Cif implements H5.a {
    public final ConstraintLayout a;
    public final ImageButton b;
    public final TdSquareButton c;
    public final View d;
    public final ImageView e;
    public final RelativeLayout f;
    public final RecyclerView g;
    public final ConstraintLayout h;
    public final TextView i;
    public final TextView j;
    public final TextView k;
    public final TextView l;

    public Cif(ConstraintLayout constraintLayout, ImageButton imageButton, TdSquareButton tdSquareButton, View view, ImageView imageView, RelativeLayout relativeLayout, RecyclerView recyclerView, ConstraintLayout constraintLayout2, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        this.a = constraintLayout;
        this.b = imageButton;
        this.c = tdSquareButton;
        this.d = view;
        this.e = imageView;
        this.f = relativeLayout;
        this.g = recyclerView;
        this.h = constraintLayout2;
        this.i = textView;
        this.j = textView2;
        this.k = textView3;
        this.l = textView4;
    }

    public static Cif a(View view) {
        int i = 2131362428;
        ImageButton imageButton = (ImageButton) H5.b.a(view, 2131362428);
        if (imageButton != null) {
            i = 2131362498;
            TdSquareButton tdSquareButton = (TdSquareButton) H5.b.a(view, 2131362498);
            if (tdSquareButton != null) {
                i = 2131363264;
                View viewA = H5.b.a(view, 2131363264);
                if (viewA != null) {
                    i = 2131364338;
                    ImageView imageView = (ImageView) H5.b.a(view, 2131364338);
                    if (imageView != null) {
                        i = 2131364489;
                        RelativeLayout relativeLayout = (RelativeLayout) H5.b.a(view, 2131364489);
                        if (relativeLayout != null) {
                            i = 2131366119;
                            RecyclerView recyclerViewA = H5.b.a(view, 2131366119);
                            if (recyclerViewA != null) {
                                i = 2131367016;
                                ConstraintLayout constraintLayoutA = H5.b.a(view, 2131367016);
                                if (constraintLayoutA != null) {
                                    i = 2131367559;
                                    TextView textView = (TextView) H5.b.a(view, 2131367559);
                                    if (textView != null) {
                                        i = 2131367576;
                                        TextView textView2 = (TextView) H5.b.a(view, 2131367576);
                                        if (textView2 != null) {
                                            i = 2131367577;
                                            TextView textView3 = (TextView) H5.b.a(view, 2131367577);
                                            if (textView3 != null) {
                                                i = 2131367599;
                                                TextView textView4 = (TextView) H5.b.a(view, 2131367599);
                                                if (textView4 != null) {
                                                    return new Cif((ConstraintLayout) view, imageButton, tdSquareButton, viewA, imageView, relativeLayout, recyclerViewA, constraintLayoutA, textView, textView2, textView3, textView4);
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

    public static Cif c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static Cif d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560905, viewGroup, false);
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
