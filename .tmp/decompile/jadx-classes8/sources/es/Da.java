package es;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.kakao.talk.core.ui.widget.topshadow.TopShadow;
import com.kakao.talk.widget.ViewPager2ChildScrollHostView;

/* JADX INFO: compiled from: MultiProfileChatMemberFriendsItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Da implements H5.a {
    public final ViewPager2ChildScrollHostView a;
    public final RecyclerView b;
    public final TopShadow c;

    public Da(ViewPager2ChildScrollHostView viewPager2ChildScrollHostView, RecyclerView recyclerView, TopShadow topShadow) {
        this.a = viewPager2ChildScrollHostView;
        this.b = recyclerView;
        this.c = topShadow;
    }

    public static Da a(View view) {
        int i = 2131366288;
        RecyclerView recyclerViewA = H5.b.a(view, 2131366288);
        if (recyclerViewA != null) {
            i = 2131367240;
            TopShadow topShadow = (TopShadow) H5.b.a(view, 2131367240);
            if (topShadow != null) {
                return new Da((ViewPager2ChildScrollHostView) view, recyclerViewA, topShadow);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ViewPager2ChildScrollHostView getRoot() {
        return this.a;
    }
}
