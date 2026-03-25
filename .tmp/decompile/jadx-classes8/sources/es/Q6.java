package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.insets.ProtectionLayout;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: InvolvingChatRoomFragmentBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Q6 implements H5.a {
    public final ProtectionLayout a;
    public final TextView b;
    public final ImageView c;
    public final ProtectionLayout d;
    public final RecyclerView e;
    public final TextView f;
    public final LinearLayout g;
    public final ConstraintLayout h;

    public Q6(ProtectionLayout protectionLayout, TextView textView, ImageView imageView, ProtectionLayout protectionLayout2, RecyclerView recyclerView, TextView textView2, LinearLayout linearLayout, ConstraintLayout constraintLayout) {
        this.a = protectionLayout;
        this.b = textView;
        this.c = imageView;
        this.d = protectionLayout2;
        this.e = recyclerView;
        this.f = textView2;
        this.g = linearLayout;
        this.h = constraintLayout;
    }

    public static Q6 a(View view) {
        int i = 2131363024;
        TextView textView = (TextView) H5.b.a(view, 2131363024);
        if (textView != null) {
            i = 2131363232;
            ImageView imageView = (ImageView) H5.b.a(view, 2131363232);
            if (imageView != null) {
                ProtectionLayout protectionLayout = (ProtectionLayout) view;
                i = 2131366152;
                RecyclerView recyclerViewA = H5.b.a(view, 2131366152);
                if (recyclerViewA != null) {
                    i = 2131367154;
                    TextView textView2 = (TextView) H5.b.a(view, 2131367154);
                    if (textView2 != null) {
                        i = 2131367158;
                        LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131367158);
                        if (linearLayout != null) {
                            i = 2131367235;
                            ConstraintLayout constraintLayoutA = H5.b.a(view, 2131367235);
                            if (constraintLayoutA != null) {
                                return new Q6(protectionLayout, textView, imageView, protectionLayout, recyclerViewA, textView2, linearLayout, constraintLayoutA);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static Q6 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static Q6 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559943, viewGroup, false);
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
