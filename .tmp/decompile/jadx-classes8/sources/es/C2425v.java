package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.kakao.talk.core.ui.widget.TdAppBar;
import com.kakao.talk.core.ui.widget.TdCheckBox;
import com.kakao.talk.core.ui.widget.TdRoundButton;

/* JADX INFO: renamed from: es.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ActivityMediaDetailViewBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2425v implements H5.a {
    public final RelativeLayout a;
    public final LinearLayout b;
    public final ConstraintLayout c;
    public final ImageView d;
    public final ImageView e;
    public final ImageView f;
    public final ImageView g;
    public final ImageView h;
    public final ImageView i;
    public final TdCheckBox j;
    public final FrameLayout k;
    public final LinearLayout l;
    public final RelativeLayout m;
    public final ImageView n;
    public final ViewPager2 o;
    public final RecyclerView p;
    public final TdRoundButton q;
    public final TdAppBar r;
    public final TextView s;

    public C2425v(RelativeLayout relativeLayout, LinearLayout linearLayout, ConstraintLayout constraintLayout, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, ImageView imageView5, ImageView imageView6, TdCheckBox tdCheckBox, FrameLayout frameLayout, LinearLayout linearLayout2, RelativeLayout relativeLayout2, ImageView imageView7, ViewPager2 viewPager2, RecyclerView recyclerView, TdRoundButton tdRoundButton, TdAppBar tdAppBar, TextView textView) {
        this.a = relativeLayout;
        this.b = linearLayout;
        this.c = constraintLayout;
        this.d = imageView;
        this.e = imageView2;
        this.f = imageView3;
        this.g = imageView4;
        this.h = imageView5;
        this.i = imageView6;
        this.j = tdCheckBox;
        this.k = frameLayout;
        this.l = linearLayout2;
        this.m = relativeLayout2;
        this.n = imageView7;
        this.o = viewPager2;
        this.p = recyclerView;
        this.q = tdRoundButton;
        this.r = tdAppBar;
        this.s = textView;
    }

    public static C2425v a(View view) {
        int i = 2131362302;
        LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131362302);
        if (linearLayout != null) {
            i = 2131362331;
            ConstraintLayout constraintLayoutA = H5.b.a(view, 2131362331);
            if (constraintLayoutA != null) {
                i = 2131362403;
                ImageView imageView = (ImageView) H5.b.a(view, 2131362403);
                if (imageView != null) {
                    i = 2131362406;
                    ImageView imageView2 = (ImageView) H5.b.a(view, 2131362406);
                    if (imageView2 != null) {
                        i = 2131362412;
                        ImageView imageView3 = (ImageView) H5.b.a(view, 2131362412);
                        if (imageView3 != null) {
                            i = 2131362422;
                            ImageView imageView4 = (ImageView) H5.b.a(view, 2131362422);
                            if (imageView4 != null) {
                                i = 2131362428;
                                ImageView imageView5 = (ImageView) H5.b.a(view, 2131362428);
                                if (imageView5 != null) {
                                    i = 2131362472;
                                    ImageView imageView6 = (ImageView) H5.b.a(view, 2131362472);
                                    if (imageView6 != null) {
                                        i = 2131362704;
                                        TdCheckBox tdCheckBox = (TdCheckBox) H5.b.a(view, 2131362704);
                                        if (tdCheckBox != null) {
                                            i = 2131364841;
                                            FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131364841);
                                            if (frameLayout != null) {
                                                i = 2131364890;
                                                LinearLayout linearLayout2 = (LinearLayout) H5.b.a(view, 2131364890);
                                                if (linearLayout2 != null) {
                                                    RelativeLayout relativeLayout = (RelativeLayout) view;
                                                    i = 2131365386;
                                                    ImageView imageView7 = (ImageView) H5.b.a(view, 2131365386);
                                                    if (imageView7 != null) {
                                                        i = 2131365670;
                                                        ViewPager2 viewPager2A = H5.b.a(view, 2131365670);
                                                        if (viewPager2A != null) {
                                                            i = 2131366294;
                                                            RecyclerView recyclerViewA = H5.b.a(view, 2131366294);
                                                            if (recyclerViewA != null) {
                                                                i = 2131366554;
                                                                TdRoundButton tdRoundButton = (TdRoundButton) H5.b.a(view, 2131366554);
                                                                if (tdRoundButton != null) {
                                                                    i = 2131367184;
                                                                    TdAppBar tdAppBar = (TdAppBar) H5.b.a(view, 2131367184);
                                                                    if (tdAppBar != null) {
                                                                        i = 2131367414;
                                                                        TextView textView = (TextView) H5.b.a(view, 2131367414);
                                                                        if (textView != null) {
                                                                            return new C2425v(relativeLayout, linearLayout, constraintLayoutA, imageView, imageView2, imageView3, imageView4, imageView5, imageView6, tdCheckBox, frameLayout, linearLayout2, relativeLayout, imageView7, viewPager2A, recyclerViewA, tdRoundButton, tdAppBar, textView);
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

    public static C2425v c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static C2425v d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131558469, viewGroup, false);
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
