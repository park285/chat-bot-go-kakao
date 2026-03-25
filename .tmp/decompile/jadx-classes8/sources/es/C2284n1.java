package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.kakao.talk.core.ui.widget.TdRoundButton;
import com.kakao.talk.core.ui.widget.emptyview.TdEmptyView;
import com.kakao.talk.theme.widget.ThemeTextView;

/* JADX INFO: renamed from: es.n1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChatLogReactionDetailDialogBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2284n1 implements H5.a {
    public final CoordinatorLayout a;
    public final RelativeLayout b;
    public final CoordinatorLayout c;
    public final View d;
    public final FrameLayout e;
    public final TextView f;
    public final ConstraintLayout g;
    public final ViewPager2 h;
    public final TdRoundButton i;
    public final RecyclerView j;
    public final FrameLayout k;
    public final TdEmptyView l;
    public final ThemeTextView m;
    public final View n;

    public C2284n1(CoordinatorLayout coordinatorLayout, RelativeLayout relativeLayout, CoordinatorLayout coordinatorLayout2, View view, FrameLayout frameLayout, TextView textView, ConstraintLayout constraintLayout, ViewPager2 viewPager2, TdRoundButton tdRoundButton, RecyclerView recyclerView, FrameLayout frameLayout2, TdEmptyView tdEmptyView, ThemeTextView themeTextView, View view2) {
        this.a = coordinatorLayout;
        this.b = relativeLayout;
        this.c = coordinatorLayout2;
        this.d = view;
        this.e = frameLayout;
        this.f = textView;
        this.g = constraintLayout;
        this.h = viewPager2;
        this.i = tdRoundButton;
        this.j = recyclerView;
        this.k = frameLayout2;
        this.l = tdEmptyView;
        this.m = themeTextView;
        this.n = view2;
    }

    public static C2284n1 a(View view) {
        int i = 2131362325;
        RelativeLayout relativeLayout = (RelativeLayout) H5.b.a(view, 2131362325);
        if (relativeLayout != null) {
            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) view;
            i = 2131363232;
            View viewA = H5.b.a(view, 2131363232);
            if (viewA != null) {
                i = 2131363233;
                FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131363233);
                if (frameLayout != null) {
                    i = 2131363469;
                    TextView textView = (TextView) H5.b.a(view, 2131363469);
                    if (textView != null) {
                        i = 2131363505;
                        ConstraintLayout constraintLayoutA = H5.b.a(view, 2131363505);
                        if (constraintLayoutA != null) {
                            i = 2131363976;
                            ViewPager2 viewPager2A = H5.b.a(view, 2131363976);
                            if (viewPager2A != null) {
                                i = 2131365255;
                                TdRoundButton tdRoundButton = (TdRoundButton) H5.b.a(view, 2131365255);
                                if (tdRoundButton != null) {
                                    i = 2131366131;
                                    RecyclerView recyclerViewA = H5.b.a(view, 2131366131);
                                    if (recyclerViewA != null) {
                                        i = 2131366133;
                                        FrameLayout frameLayout2 = (FrameLayout) H5.b.a(view, 2131366133);
                                        if (frameLayout2 != null) {
                                            i = 2131366168;
                                            TdEmptyView tdEmptyView = (TdEmptyView) H5.b.a(view, 2131366168);
                                            if (tdEmptyView != null) {
                                                i = 2131367154;
                                                ThemeTextView themeTextViewA = H5.b.a(view, 2131367154);
                                                if (themeTextViewA != null) {
                                                    i = 2131367609;
                                                    View viewA2 = H5.b.a(view, 2131367609);
                                                    if (viewA2 != null) {
                                                        return new C2284n1(coordinatorLayout, relativeLayout, coordinatorLayout, viewA, frameLayout, textView, constraintLayoutA, viewPager2A, tdRoundButton, recyclerViewA, frameLayout2, tdEmptyView, themeTextViewA, viewA2);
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

    public static C2284n1 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static C2284n1 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131558824, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public CoordinatorLayout getRoot() {
        return this.a;
    }
}
