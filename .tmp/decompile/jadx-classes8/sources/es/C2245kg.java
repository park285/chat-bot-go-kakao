package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.insets.ProtectionLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.kakao.talk.core.ui.widget.emptyview.TdEmptyView;
import com.kakao.talk.core.ui.widget.topshadow.TopShadow;

/* JADX INFO: renamed from: es.kg, reason: case insensitive filesystem */
/* JADX INFO: compiled from: TchCommentListLayoutBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2245kg implements H5.a {
    public final ProtectionLayout a;
    public final ViewStub b;
    public final TdEmptyView c;
    public final TextView d;
    public final View e;
    public final FrameLayout f;
    public final TextView g;
    public final C2061ac h;
    public final FrameLayout i;
    public final FrameLayout j;
    public final ConstraintLayout k;
    public final ConstraintLayout l;
    public final ConstraintLayout m;
    public final RecyclerView n;
    public final TopShadow o;

    public C2245kg(ProtectionLayout protectionLayout, ViewStub viewStub, TdEmptyView tdEmptyView, TextView textView, View view, FrameLayout frameLayout, TextView textView2, C2061ac c2061ac, FrameLayout frameLayout2, FrameLayout frameLayout3, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, RecyclerView recyclerView, TopShadow topShadow) {
        this.a = protectionLayout;
        this.b = viewStub;
        this.c = tdEmptyView;
        this.d = textView;
        this.e = view;
        this.f = frameLayout;
        this.g = textView2;
        this.h = c2061ac;
        this.i = frameLayout2;
        this.j = frameLayout3;
        this.k = constraintLayout;
        this.l = constraintLayout2;
        this.m = constraintLayout3;
        this.n = recyclerView;
        this.o = topShadow;
    }

    public static C2245kg a(View view) {
        int i = 2131363441;
        ViewStub viewStub = (ViewStub) H5.b.a(view, 2131363441);
        if (viewStub != null) {
            i = 2131363468;
            TdEmptyView tdEmptyView = (TdEmptyView) H5.b.a(view, 2131363468);
            if (tdEmptyView != null) {
                i = 2131363679;
                TextView textView = (TextView) H5.b.a(view, 2131363679);
                if (textView != null) {
                    i = 2131364102;
                    View viewA = H5.b.a(view, 2131364102);
                    if (viewA != null) {
                        i = 2131364103;
                        FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131364103);
                        if (frameLayout != null) {
                            i = 2131364112;
                            TextView textView2 = (TextView) H5.b.a(view, 2131364112);
                            if (textView2 != null) {
                                i = 2131364431;
                                View viewA2 = H5.b.a(view, 2131364431);
                                if (viewA2 != null) {
                                    C2061ac c2061acA = C2061ac.a(viewA2);
                                    i = 2131364630;
                                    FrameLayout frameLayout2 = (FrameLayout) H5.b.a(view, 2131364630);
                                    if (frameLayout2 != null) {
                                        i = 2131364813;
                                        FrameLayout frameLayout3 = (FrameLayout) H5.b.a(view, 2131364813);
                                        if (frameLayout3 != null) {
                                            i = 2131364814;
                                            ConstraintLayout constraintLayoutA = H5.b.a(view, 2131364814);
                                            if (constraintLayoutA != null) {
                                                i = 2131364827;
                                                ConstraintLayout constraintLayoutA2 = H5.b.a(view, 2131364827);
                                                if (constraintLayoutA2 != null) {
                                                    i = 2131366041;
                                                    ConstraintLayout constraintLayoutA3 = H5.b.a(view, 2131366041);
                                                    if (constraintLayoutA3 != null) {
                                                        i = 2131366152;
                                                        RecyclerView recyclerViewA = H5.b.a(view, 2131366152);
                                                        if (recyclerViewA != null) {
                                                            i = 2131367240;
                                                            TopShadow topShadow = (TopShadow) H5.b.a(view, 2131367240);
                                                            if (topShadow != null) {
                                                                return new C2245kg((ProtectionLayout) view, viewStub, tdEmptyView, textView, viewA, frameLayout, textView2, c2061acA, frameLayout2, frameLayout3, constraintLayoutA, constraintLayoutA2, constraintLayoutA3, recyclerViewA, topShadow);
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

    public static C2245kg c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static C2245kg d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131561581, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ProtectionLayout getRoot() {
        return this.a;
    }
}
