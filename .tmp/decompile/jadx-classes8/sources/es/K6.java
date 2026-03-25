package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.Space;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.kakao.talk.core.ui.widget.fastscroll.FastScroller;
import com.kakao.talk.widget.CheckableLinearLayout;

/* JADX INFO: compiled from: ImageGalleryForMultiselectionLayoutBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class K6 implements H5.a {
    public final ConstraintLayout a;
    public final LinearLayout b;
    public final CheckableLinearLayout c;
    public final C2161g3 d;
    public final ImageButton e;
    public final FastScroller f;
    public final Space g;
    public final ConstraintLayout h;
    public final RecyclerView i;
    public final RecyclerView j;
    public final ViewStub k;
    public final ViewStub l;
    public final ImageButton m;
    public final LinearLayout n;

    public K6(ConstraintLayout constraintLayout, LinearLayout linearLayout, CheckableLinearLayout checkableLinearLayout, C2161g3 c2161g3, ImageButton imageButton, FastScroller fastScroller, Space space, ConstraintLayout constraintLayout2, RecyclerView recyclerView, RecyclerView recyclerView2, ViewStub viewStub, ViewStub viewStub2, ImageButton imageButton2, LinearLayout linearLayout2) {
        this.a = constraintLayout;
        this.b = linearLayout;
        this.c = checkableLinearLayout;
        this.d = c2161g3;
        this.e = imageButton;
        this.f = fastScroller;
        this.g = space;
        this.h = constraintLayout2;
        this.i = recyclerView;
        this.j = recyclerView2;
        this.k = viewStub;
        this.l = viewStub2;
        this.m = imageButton2;
        this.n = linearLayout2;
    }

    public static K6 a(View view) {
        int i = 2131362312;
        LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131362312);
        if (linearLayout != null) {
            i = 2131362443;
            CheckableLinearLayout checkableLinearLayoutA = H5.b.a(view, 2131362443);
            if (checkableLinearLayoutA != null) {
                i = 2131363320;
                View viewA = H5.b.a(view, 2131363320);
                if (viewA != null) {
                    C2161g3 c2161g3A = C2161g3.a(viewA);
                    i = 2131363345;
                    ImageButton imageButton = (ImageButton) H5.b.a(view, 2131363345);
                    if (imageButton != null) {
                        i = 2131363612;
                        FastScroller fastScroller = (FastScroller) H5.b.a(view, 2131363612);
                        if (fastScroller != null) {
                            i = 2131363614;
                            Space space = (Space) H5.b.a(view, 2131363614);
                            if (space != null) {
                                i = 2131364002;
                                ConstraintLayout constraintLayoutA = H5.b.a(view, 2131364002);
                                if (constraintLayoutA != null) {
                                    i = 2131364274;
                                    RecyclerView recyclerViewA = H5.b.a(view, 2131364274);
                                    if (recyclerViewA != null) {
                                        i = 2131364288;
                                        RecyclerView recyclerViewA2 = H5.b.a(view, 2131364288);
                                        if (recyclerViewA2 != null) {
                                            i = 2131366016;
                                            ViewStub viewStub = (ViewStub) H5.b.a(view, 2131366016);
                                            if (viewStub != null) {
                                                i = 2131366017;
                                                ViewStub viewStub2 = (ViewStub) H5.b.a(view, 2131366017);
                                                if (viewStub2 != null) {
                                                    i = 2131366073;
                                                    ImageButton imageButton2 = (ImageButton) H5.b.a(view, 2131366073);
                                                    if (imageButton2 != null) {
                                                        i = 2131366452;
                                                        LinearLayout linearLayout2 = (LinearLayout) H5.b.a(view, 2131366452);
                                                        if (linearLayout2 != null) {
                                                            return new K6((ConstraintLayout) view, linearLayout, checkableLinearLayoutA, c2161g3A, imageButton, fastScroller, space, constraintLayoutA, recyclerViewA, recyclerViewA2, viewStub, viewStub2, imageButton2, linearLayout2);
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

    public static K6 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static K6 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559933, viewGroup, false);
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
