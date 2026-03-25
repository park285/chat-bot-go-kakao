package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.kakao.talk.core.ui.widget.BaseToolbar;
import com.kakao.talk.core.ui.widget.TdCheckBox;

/* JADX INFO: renamed from: es.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ActivityBotImagePluginBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2139f implements H5.a {
    public final ConstraintLayout a;
    public final TdCheckBox b;
    public final LinearLayout c;
    public final ConstraintLayout d;
    public final LinearLayout e;
    public final RecyclerView f;
    public final TextView g;
    public final TextView h;
    public final BaseToolbar i;
    public final TextView j;
    public final L6 k;

    public C2139f(ConstraintLayout constraintLayout, TdCheckBox tdCheckBox, LinearLayout linearLayout, ConstraintLayout constraintLayout2, LinearLayout linearLayout2, RecyclerView recyclerView, TextView textView, TextView textView2, BaseToolbar baseToolbar, TextView textView3, L6 l6) {
        this.a = constraintLayout;
        this.b = tdCheckBox;
        this.c = linearLayout;
        this.d = constraintLayout2;
        this.e = linearLayout2;
        this.f = recyclerView;
        this.g = textView;
        this.h = textView2;
        this.i = baseToolbar;
        this.j = textView3;
        this.k = l6;
    }

    public static C2139f a(View view) {
        int i = 2131362698;
        TdCheckBox tdCheckBox = (TdCheckBox) H5.b.a(view, 2131362698);
        if (tdCheckBox != null) {
            i = 2131362700;
            LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131362700);
            if (linearLayout != null) {
                ConstraintLayout constraintLayout = (ConstraintLayout) view;
                i = 2131364124;
                LinearLayout linearLayout2 = (LinearLayout) H5.b.a(view, 2131364124);
                if (linearLayout2 != null) {
                    i = 2131366152;
                    RecyclerView recyclerViewA = H5.b.a(view, 2131366152);
                    if (recyclerViewA != null) {
                        i = 2131366453;
                        TextView textView = (TextView) H5.b.a(view, 2131366453);
                        if (textView != null) {
                            i = 2131366568;
                            TextView textView2 = (TextView) H5.b.a(view, 2131366568);
                            if (textView2 != null) {
                                i = 2131367184;
                                BaseToolbar baseToolbar = (BaseToolbar) H5.b.a(view, 2131367184);
                                if (baseToolbar != null) {
                                    i = 2131367531;
                                    TextView textView3 = (TextView) H5.b.a(view, 2131367531);
                                    if (textView3 != null) {
                                        i = 2131367633;
                                        View viewA = H5.b.a(view, 2131367633);
                                        if (viewA != null) {
                                            return new C2139f(constraintLayout, tdCheckBox, linearLayout, constraintLayout, linearLayout2, recyclerViewA, textView, textView2, baseToolbar, textView3, L6.a(viewA));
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

    public static C2139f c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static C2139f d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131558440, viewGroup, false);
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
