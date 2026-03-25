package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.kakao.talk.core.ui.widget.emptyview.TdEmptyView;
import com.kakao.talk.core.ui.widget.topshadow.TopShadow;

/* JADX INFO: renamed from: es.e6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FriendTabEditFriendsActivityBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2128e6 implements H5.a {
    public final ConstraintLayout a;
    public final Button b;
    public final LinearLayout c;
    public final TdEmptyView d;
    public final Button e;
    public final Button f;
    public final RecyclerView g;
    public final TopShadow h;

    public C2128e6(ConstraintLayout constraintLayout, Button button, LinearLayout linearLayout, TdEmptyView tdEmptyView, Button button2, Button button3, RecyclerView recyclerView, TopShadow topShadow) {
        this.a = constraintLayout;
        this.b = button;
        this.c = linearLayout;
        this.d = tdEmptyView;
        this.e = button2;
        this.f = button3;
        this.g = recyclerView;
        this.h = topShadow;
    }

    public static C2128e6 a(View view) {
        int i = 2131362252;
        Button button = (Button) H5.b.a(view, 2131362252);
        if (button != null) {
            i = 2131363356;
            LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131363356);
            if (linearLayout != null) {
                i = 2131363469;
                TdEmptyView tdEmptyView = (TdEmptyView) H5.b.a(view, 2131363469);
                if (tdEmptyView != null) {
                    i = 2131364131;
                    Button button2 = (Button) H5.b.a(view, 2131364131);
                    if (button2 != null) {
                        i = 2131366060;
                        Button button3 = (Button) H5.b.a(view, 2131366060);
                        if (button3 != null) {
                            i = 2131366152;
                            RecyclerView recyclerViewA = H5.b.a(view, 2131366152);
                            if (recyclerViewA != null) {
                                i = 2131367240;
                                TopShadow topShadow = (TopShadow) H5.b.a(view, 2131367240);
                                if (topShadow != null) {
                                    return new C2128e6((ConstraintLayout) view, button, linearLayout, tdEmptyView, button2, button3, recyclerViewA, topShadow);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2128e6 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static C2128e6 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559590, viewGroup, false);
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
