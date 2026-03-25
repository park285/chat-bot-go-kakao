package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.view.insets.ProtectionLayout;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: renamed from: es.B, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ActivityPlusFriendPostWriteSettingsBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2045B implements H5.a {
    public final ProtectionLayout a;
    public final View b;
    public final View c;
    public final View d;
    public final U8 e;
    public final U8 f;
    public final U8 g;
    public final FrameLayout h;
    public final RecyclerView i;
    public final TextView j;

    public C2045B(ProtectionLayout protectionLayout, View view, View view2, View view3, U8 u8, U8 u82, U8 u83, FrameLayout frameLayout, RecyclerView recyclerView, TextView textView) {
        this.a = protectionLayout;
        this.b = view;
        this.c = view2;
        this.d = view3;
        this.e = u8;
        this.f = u82;
        this.g = u83;
        this.h = frameLayout;
        this.i = recyclerView;
        this.j = textView;
    }

    public static C2045B a(View view) {
        int i = 2131363269;
        View viewA = H5.b.a(view, 2131363269);
        if (viewA != null) {
            i = 2131363282;
            View viewA2 = H5.b.a(view, 2131363282);
            if (viewA2 != null) {
                i = 2131363283;
                View viewA3 = H5.b.a(view, 2131363283);
                if (viewA3 != null) {
                    i = 2131364820;
                    View viewA4 = H5.b.a(view, 2131364820);
                    if (viewA4 != null) {
                        U8 u8A = U8.a(viewA4);
                        i = 2131364831;
                        View viewA5 = H5.b.a(view, 2131364831);
                        if (viewA5 != null) {
                            U8 u8A2 = U8.a(viewA5);
                            i = 2131364834;
                            View viewA6 = H5.b.a(view, 2131364834);
                            if (viewA6 != null) {
                                U8 u8A3 = U8.a(viewA6);
                                i = 2131364909;
                                FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131364909);
                                if (frameLayout != null) {
                                    i = 2131366493;
                                    RecyclerView recyclerViewA = H5.b.a(view, 2131366493);
                                    if (recyclerViewA != null) {
                                        i = 2131367444;
                                        TextView textView = (TextView) H5.b.a(view, 2131367444);
                                        if (textView != null) {
                                            return new C2045B((ProtectionLayout) view, viewA, viewA2, viewA3, u8A, u8A2, u8A3, frameLayout, recyclerViewA, textView);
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

    public static C2045B c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static C2045B d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131558478, viewGroup, false);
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
