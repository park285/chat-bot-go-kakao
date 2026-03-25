package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.kakao.talk.core.ui.widget.topshadow.TopShadow;

/* JADX INFO: compiled from: FriendTabBirthdayFriendsActivityBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Z5 implements H5.a {
    public final FrameLayout a;
    public final RecyclerView b;
    public final TopShadow c;

    public Z5(FrameLayout frameLayout, RecyclerView recyclerView, TopShadow topShadow) {
        this.a = frameLayout;
        this.b = recyclerView;
        this.c = topShadow;
    }

    public static Z5 a(View view) {
        int i = 2131366152;
        RecyclerView recyclerViewA = H5.b.a(view, 2131366152);
        if (recyclerViewA != null) {
            i = 2131367240;
            TopShadow topShadow = (TopShadow) H5.b.a(view, 2131367240);
            if (topShadow != null) {
                return new Z5((FrameLayout) view, recyclerViewA, topShadow);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static Z5 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static Z5 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559585, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FrameLayout getRoot() {
        return this.a;
    }
}
