package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.divider.MaterialDivider;
import com.kakao.talk.core.ui.widget.TdCircleProgressIndicator;
import com.kakao.talk.core.ui.widget.emptyview.TdEmptyView;
import com.kakao.talk.widget.InputBoxWidget;

/* JADX INFO: compiled from: FragmentPickerSheetBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class E4 implements H5.a {
    public final RelativeLayout a;
    public final FrameLayout b;
    public final fh c;
    public final MaterialDivider d;
    public final gh e;
    public final RecyclerView f;
    public final TdEmptyView g;
    public final hh h;
    public final RecyclerView i;
    public final FrameLayout j;
    public final TdCircleProgressIndicator k;
    public final ih l;
    public final FrameLayout m;
    public final LinearLayout n;
    public final MaterialDivider o;
    public final FrameLayout p;
    public final ImageView q;
    public final InputBoxWidget r;
    public final RecyclerView s;
    public final jh t;
    public final kh u;
    public final lh v;

    public E4(RelativeLayout relativeLayout, FrameLayout frameLayout, fh fhVar, MaterialDivider materialDivider, gh ghVar, RecyclerView recyclerView, TdEmptyView tdEmptyView, hh hhVar, RecyclerView recyclerView2, FrameLayout frameLayout2, TdCircleProgressIndicator tdCircleProgressIndicator, ih ihVar, FrameLayout frameLayout3, LinearLayout linearLayout, MaterialDivider materialDivider2, FrameLayout frameLayout4, ImageView imageView, InputBoxWidget inputBoxWidget, RecyclerView recyclerView3, jh jhVar, kh khVar, lh lhVar) {
        this.a = relativeLayout;
        this.b = frameLayout;
        this.c = fhVar;
        this.d = materialDivider;
        this.e = ghVar;
        this.f = recyclerView;
        this.g = tdEmptyView;
        this.h = hhVar;
        this.i = recyclerView2;
        this.j = frameLayout2;
        this.k = tdCircleProgressIndicator;
        this.l = ihVar;
        this.m = frameLayout3;
        this.n = linearLayout;
        this.o = materialDivider2;
        this.p = frameLayout4;
        this.q = imageView;
        this.r = inputBoxWidget;
        this.s = recyclerView3;
        this.t = jhVar;
        this.u = khVar;
        this.v = lhVar;
    }

    public static E4 a(View view) {
        int i = 2131362176;
        FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131362176);
        if (frameLayout != null) {
            i = 2131362331;
            View viewA = H5.b.a(view, 2131362331);
            if (viewA != null) {
                fh fhVarA = fh.a(viewA);
                i = 2131362332;
                MaterialDivider materialDividerA = H5.b.a(view, 2131362332);
                if (materialDividerA != null) {
                    i = 2131362521;
                    View viewA2 = H5.b.a(view, 2131362521);
                    if (viewA2 != null) {
                        gh ghVarA = gh.a(viewA2);
                        i = 2131362804;
                        RecyclerView recyclerViewA = H5.b.a(view, 2131362804);
                        if (recyclerViewA != null) {
                            i = 2131363469;
                            TdEmptyView tdEmptyView = (TdEmptyView) H5.b.a(view, 2131363469);
                            if (tdEmptyView != null) {
                                i = 2131363501;
                                View viewA3 = H5.b.a(view, 2131363501);
                                if (viewA3 != null) {
                                    hh hhVarA = hh.a(viewA3);
                                    i = 2131365077;
                                    RecyclerView recyclerViewA2 = H5.b.a(view, 2131365077);
                                    if (recyclerViewA2 != null) {
                                        i = 2131365084;
                                        FrameLayout frameLayout2 = (FrameLayout) H5.b.a(view, 2131365084);
                                        if (frameLayout2 != null) {
                                            i = 2131365109;
                                            TdCircleProgressIndicator tdCircleProgressIndicator = (TdCircleProgressIndicator) H5.b.a(view, 2131365109);
                                            if (tdCircleProgressIndicator != null) {
                                                i = 2131365111;
                                                View viewA4 = H5.b.a(view, 2131365111);
                                                if (viewA4 != null) {
                                                    ih ihVarA = ih.a(viewA4);
                                                    i = 2131365297;
                                                    FrameLayout frameLayout3 = (FrameLayout) H5.b.a(view, 2131365297);
                                                    if (frameLayout3 != null) {
                                                        i = 2131366348;
                                                        LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131366348);
                                                        if (linearLayout != null) {
                                                            i = 2131366354;
                                                            MaterialDivider materialDividerA2 = H5.b.a(view, 2131366354);
                                                            if (materialDividerA2 != null) {
                                                                i = 2131366358;
                                                                FrameLayout frameLayout4 = (FrameLayout) H5.b.a(view, 2131366358);
                                                                if (frameLayout4 != null) {
                                                                    i = 2131366366;
                                                                    ImageView imageView = (ImageView) H5.b.a(view, 2131366366);
                                                                    if (imageView != null) {
                                                                        i = 2131366369;
                                                                        InputBoxWidget inputBoxWidgetA = H5.b.a(view, 2131366369);
                                                                        if (inputBoxWidgetA != null) {
                                                                            i = 2131366373;
                                                                            RecyclerView recyclerViewA3 = H5.b.a(view, 2131366373);
                                                                            if (recyclerViewA3 != null) {
                                                                                i = 2131366864;
                                                                                View viewA5 = H5.b.a(view, 2131366864);
                                                                                if (viewA5 != null) {
                                                                                    jh jhVarA = jh.a(viewA5);
                                                                                    i = 2131367007;
                                                                                    View viewA6 = H5.b.a(view, 2131367007);
                                                                                    if (viewA6 != null) {
                                                                                        kh khVarA = kh.a(viewA6);
                                                                                        i = 2131367131;
                                                                                        View viewA7 = H5.b.a(view, 2131367131);
                                                                                        if (viewA7 != null) {
                                                                                            return new E4((RelativeLayout) view, frameLayout, fhVarA, materialDividerA, ghVarA, recyclerViewA, tdEmptyView, hhVarA, recyclerViewA2, frameLayout2, tdCircleProgressIndicator, ihVarA, frameLayout3, linearLayout, materialDividerA2, frameLayout4, imageView, inputBoxWidgetA, recyclerViewA3, jhVarA, khVarA, lh.a(viewA7));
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
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static E4 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559499, viewGroup, false);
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
