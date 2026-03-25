package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.kakao.talk.friendv2.screen.maintab.chip.friendlist.FriendListChipSideIndexView;
import com.kakao.talk.theme.widget.ThemeFrameLayout;

/* JADX INFO: compiled from: FriendListChipFragmentBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class O5 implements H5.a {
    public final ThemeFrameLayout a;
    public final RecyclerView b;
    public final FriendListChipSideIndexView c;

    public O5(ThemeFrameLayout themeFrameLayout, RecyclerView recyclerView, FriendListChipSideIndexView friendListChipSideIndexView) {
        this.a = themeFrameLayout;
        this.b = recyclerView;
        this.c = friendListChipSideIndexView;
    }

    public static O5 a(View view) {
        int i = 2131366152;
        RecyclerView recyclerViewA = H5.b.a(view, 2131366152);
        if (recyclerViewA != null) {
            i = 2131366576;
            FriendListChipSideIndexView friendListChipSideIndexViewA = H5.b.a(view, 2131366576);
            if (friendListChipSideIndexViewA != null) {
                return new O5((ThemeFrameLayout) view, recyclerViewA, friendListChipSideIndexViewA);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static O5 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559573, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ThemeFrameLayout getRoot() {
        return this.a;
    }
}
