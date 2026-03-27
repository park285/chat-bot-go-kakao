package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.core.ui.widget.TdCircleProgressIndicator;
import com.kakao.talk.core.ui.widget.TdSquareButton;
import com.kakao.talk.core.ui.widget.TdTextButton;
import com.kakao.talk.core.ui.widget.emptyview.TdEmptyView;

/* JADX INFO: renamed from: es.u4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FragmentKeyboardToolbarTextEditorBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2412u4 implements H5.a {
    public final ConstraintLayout a;
    public final ImageView b;
    public final ScrollView c;
    public final TdEmptyView d;
    public final TdSquareButton e;
    public final TdCircleProgressIndicator f;
    public final TextView g;
    public final TdTextButton h;
    public final ConstraintLayout i;
    public final HorizontalScrollView j;
    public final HorizontalScrollView k;
    public final LinearLayout l;
    public final View m;
    public final TextView n;
    public final TextView o;

    public C2412u4(ConstraintLayout constraintLayout, ImageView imageView, ScrollView scrollView, TdEmptyView tdEmptyView, TdSquareButton tdSquareButton, TdCircleProgressIndicator tdCircleProgressIndicator, TextView textView, TdTextButton tdTextButton, ConstraintLayout constraintLayout2, HorizontalScrollView horizontalScrollView, HorizontalScrollView horizontalScrollView2, LinearLayout linearLayout, View view, TextView textView2, TextView textView3) {
        this.a = constraintLayout;
        this.b = imageView;
        this.c = scrollView;
        this.d = tdEmptyView;
        this.e = tdSquareButton;
        this.f = tdCircleProgressIndicator;
        this.g = textView;
        this.h = tdTextButton;
        this.i = constraintLayout2;
        this.j = horizontalScrollView;
        this.k = horizontalScrollView2;
        this.l = linearLayout;
        this.m = view;
        this.n = textView2;
        this.o = textView3;
    }

    public static C2412u4 a(View view) {
        int i = 2131362140;
        ImageView imageView = (ImageView) H5.b.a(view, 2131362140);
        if (imageView != null) {
            i = 2131362986;
            ScrollView scrollView = (ScrollView) H5.b.a(view, 2131362986);
            if (scrollView != null) {
                i = 2131363448;
                TdEmptyView tdEmptyView = (TdEmptyView) H5.b.a(view, 2131363448);
                if (tdEmptyView != null) {
                    i = 2131364460;
                    TdSquareButton tdSquareButton = (TdSquareButton) H5.b.a(view, 2131364460);
                    if (tdSquareButton != null) {
                        i = 2131366033;
                        TdCircleProgressIndicator tdCircleProgressIndicator = (TdCircleProgressIndicator) H5.b.a(view, 2131366033);
                        if (tdCircleProgressIndicator != null) {
                            i = 2131366218;
                            TextView textView = (TextView) H5.b.a(view, 2131366218);
                            if (textView != null) {
                                i = 2131366450;
                                TdTextButton tdTextButton = (TdTextButton) H5.b.a(view, 2131366450);
                                if (tdTextButton != null) {
                                    i = 2131367184;
                                    ConstraintLayout constraintLayoutA = H5.b.a(view, 2131367184);
                                    if (constraintLayoutA != null) {
                                        i = 2131367196;
                                        HorizontalScrollView horizontalScrollView = (HorizontalScrollView) H5.b.a(view, 2131367196);
                                        if (horizontalScrollView != null) {
                                            i = 2131367208;
                                            HorizontalScrollView horizontalScrollView2 = (HorizontalScrollView) H5.b.a(view, 2131367208);
                                            if (horizontalScrollView2 != null) {
                                                i = 2131367209;
                                                LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131367209);
                                                if (linearLayout != null) {
                                                    i = 2131367218;
                                                    View viewA = H5.b.a(view, 2131367218);
                                                    if (viewA != null) {
                                                        i = 2131367267;
                                                        TextView textView2 = (TextView) H5.b.a(view, 2131367267);
                                                        if (textView2 != null) {
                                                            i = 2131367268;
                                                            TextView textView3 = (TextView) H5.b.a(view, 2131367268);
                                                            if (textView3 != null) {
                                                                return new C2412u4((ConstraintLayout) view, imageView, scrollView, tdEmptyView, tdSquareButton, tdCircleProgressIndicator, textView, tdTextButton, constraintLayoutA, horizontalScrollView, horizontalScrollView2, linearLayout, viewA, textView2, textView3);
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

    public static C2412u4 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static C2412u4 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559485, viewGroup, false);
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
