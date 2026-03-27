package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.insets.ProtectionLayout;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.kakao.talk.core.ui.widget.TdTextButton;
import com.kakao.talk.core.ui.widget.emptyview.TdEmptyView;

/* JADX INFO: renamed from: es.r4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FragmentKeyboardToolbarChatbotBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2358r4 implements H5.a {
    public final ProtectionLayout a;
    public final ImageView b;
    public final RecyclerView c;
    public final TextView d;
    public final View e;
    public final TdEmptyView f;
    public final TdTextButton g;
    public final ImageView h;
    public final RecyclerView i;
    public final TextView j;
    public final NestedScrollView k;
    public final TdTextButton l;
    public final ConstraintLayout m;

    public C2358r4(ProtectionLayout protectionLayout, ImageView imageView, RecyclerView recyclerView, TextView textView, View view, TdEmptyView tdEmptyView, TdTextButton tdTextButton, ImageView imageView2, RecyclerView recyclerView2, TextView textView2, NestedScrollView nestedScrollView, TdTextButton tdTextButton2, ConstraintLayout constraintLayout) {
        this.a = protectionLayout;
        this.b = imageView;
        this.c = recyclerView;
        this.d = textView;
        this.e = view;
        this.f = tdEmptyView;
        this.g = tdTextButton;
        this.h = imageView2;
        this.i = recyclerView2;
        this.j = textView2;
        this.k = nestedScrollView;
        this.l = tdTextButton2;
        this.m = constraintLayout;
    }

    public static C2358r4 a(View view) {
        int i = 2131362140;
        ImageView imageView = (ImageView) H5.b.a(view, 2131362140);
        if (imageView != null) {
            i = 2131362671;
            RecyclerView recyclerViewA = H5.b.a(view, 2131362671);
            if (recyclerViewA != null) {
                i = 2131362672;
                TextView textView = (TextView) H5.b.a(view, 2131362672);
                if (textView != null) {
                    i = 2131363265;
                    View viewA = H5.b.a(view, 2131363265);
                    if (viewA != null) {
                        i = 2131363469;
                        TdEmptyView tdEmptyView = (TdEmptyView) H5.b.a(view, 2131363469);
                        if (tdEmptyView != null) {
                            i = 2131365687;
                            TdTextButton tdTextButton = (TdTextButton) H5.b.a(view, 2131365687);
                            if (tdTextButton != null) {
                                i = 2131366137;
                                ImageView imageView2 = (ImageView) H5.b.a(view, 2131366137);
                                if (imageView2 != null) {
                                    i = 2131366138;
                                    RecyclerView recyclerViewA2 = H5.b.a(view, 2131366138);
                                    if (recyclerViewA2 != null) {
                                        i = 2131366139;
                                        TextView textView2 = (TextView) H5.b.a(view, 2131366139);
                                        if (textView2 != null) {
                                            i = 2131366337;
                                            NestedScrollView nestedScrollViewA = H5.b.a(view, 2131366337);
                                            if (nestedScrollViewA != null) {
                                                i = 2131366479;
                                                TdTextButton tdTextButton2 = (TdTextButton) H5.b.a(view, 2131366479);
                                                if (tdTextButton2 != null) {
                                                    i = 2131367184;
                                                    ConstraintLayout constraintLayoutA = H5.b.a(view, 2131367184);
                                                    if (constraintLayoutA != null) {
                                                        return new C2358r4((ProtectionLayout) view, imageView, recyclerViewA, textView, viewA, tdEmptyView, tdTextButton, imageView2, recyclerViewA2, textView2, nestedScrollViewA, tdTextButton2, constraintLayoutA);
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

    public static C2358r4 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static C2358r4 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559482, viewGroup, false);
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
