package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.kakao.talk.activity.main.chatroom.folderchat.ui.setup.NoInterceptNestedScrollView;
import com.kakao.talk.core.ui.widget.TdRoundButton;
import com.kakao.talk.core.ui.widget.TdSquareButton;
import com.kakao.talk.core.ui.widget.TdTextField;

/* JADX INFO: renamed from: es.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ActivityFolderChatSetupBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2282n implements H5.a {
    public final ConstraintLayout a;
    public final ConstraintLayout b;
    public final TextView c;
    public final RecyclerView d;
    public final TextView e;
    public final View f;
    public final TextView g;
    public final ConstraintLayout h;
    public final ImageView i;
    public final RecyclerView j;
    public final TdTextField k;
    public final ConstraintLayout l;
    public final NoInterceptNestedScrollView m;
    public final FrameLayout n;
    public final TdSquareButton o;
    public final TdRoundButton p;

    public C2282n(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, TextView textView, RecyclerView recyclerView, TextView textView2, View view, TextView textView3, ConstraintLayout constraintLayout3, ImageView imageView, RecyclerView recyclerView2, TdTextField tdTextField, ConstraintLayout constraintLayout4, NoInterceptNestedScrollView noInterceptNestedScrollView, FrameLayout frameLayout, TdSquareButton tdSquareButton, TdRoundButton tdRoundButton) {
        this.a = constraintLayout;
        this.b = constraintLayout2;
        this.c = textView;
        this.d = recyclerView;
        this.e = textView2;
        this.f = view;
        this.g = textView3;
        this.h = constraintLayout3;
        this.i = imageView;
        this.j = recyclerView2;
        this.k = tdTextField;
        this.l = constraintLayout4;
        this.m = noInterceptNestedScrollView;
        this.n = frameLayout;
        this.o = tdSquareButton;
        this.p = tdRoundButton;
    }

    public static C2282n a(View view) {
        int i = 2131362643;
        ConstraintLayout constraintLayoutA = H5.b.a(view, 2131362643);
        if (constraintLayoutA != null) {
            i = 2131362644;
            TextView textView = (TextView) H5.b.a(view, 2131362644);
            if (textView != null) {
                i = 2131362678;
                RecyclerView recyclerViewA = H5.b.a(view, 2131362678);
                if (recyclerViewA != null) {
                    i = 2131363027;
                    TextView textView2 = (TextView) H5.b.a(view, 2131363027);
                    if (textView2 != null) {
                        i = 2131363264;
                        View viewA = H5.b.a(view, 2131363264);
                        if (viewA != null) {
                            i = 2131363921;
                            TextView textView3 = (TextView) H5.b.a(view, 2131363921);
                            if (textView3 != null) {
                                i = 2131363922;
                                ConstraintLayout constraintLayoutA2 = H5.b.a(view, 2131363922);
                                if (constraintLayoutA2 != null) {
                                    i = 2131363923;
                                    ImageView imageView = (ImageView) H5.b.a(view, 2131363923);
                                    if (imageView != null) {
                                        i = 2131363924;
                                        RecyclerView recyclerViewA2 = H5.b.a(view, 2131363924);
                                        if (recyclerViewA2 != null) {
                                            i = 2131363929;
                                            TdTextField tdTextField = (TdTextField) H5.b.a(view, 2131363929);
                                            if (tdTextField != null) {
                                                ConstraintLayout constraintLayout = (ConstraintLayout) view;
                                                i = 2131365440;
                                                NoInterceptNestedScrollView noInterceptNestedScrollViewA = H5.b.a(view, 2131365440);
                                                if (noInterceptNestedScrollViewA != null) {
                                                    i = 2131366033;
                                                    FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131366033);
                                                    if (frameLayout != null) {
                                                        i = 2131366184;
                                                        TdSquareButton tdSquareButton = (TdSquareButton) H5.b.a(view, 2131366184);
                                                        if (tdSquareButton != null) {
                                                            i = 2131367626;
                                                            TdRoundButton tdRoundButton = (TdRoundButton) H5.b.a(view, 2131367626);
                                                            if (tdRoundButton != null) {
                                                                return new C2282n(constraintLayout, constraintLayoutA, textView, recyclerViewA, textView2, viewA, textView3, constraintLayoutA2, imageView, recyclerViewA2, tdTextField, constraintLayout, noInterceptNestedScrollViewA, frameLayout, tdSquareButton, tdRoundButton);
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

    public static C2282n c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static C2282n d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131558459, viewGroup, false);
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
