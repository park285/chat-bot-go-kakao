package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.insets.ProtectionLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.kakao.talk.core.ui.widget.topshadow.TopShadow;
import com.kakao.talk.theme.widget.ThemeRelativeLayout;

/* JADX INFO: compiled from: PlusFriendActivityManagingListBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Ob implements H5.a {
    public final ProtectionLayout a;
    public final ThemeRelativeLayout b;
    public final RecyclerView c;
    public final TopShadow d;

    public Ob(ProtectionLayout protectionLayout, ThemeRelativeLayout themeRelativeLayout, RecyclerView recyclerView, TopShadow topShadow) {
        this.a = protectionLayout;
        this.b = themeRelativeLayout;
        this.c = recyclerView;
        this.d = topShadow;
    }

    public static Ob a(View view) {
        int i = 2131363984;
        ThemeRelativeLayout themeRelativeLayoutA = H5.b.a(view, 2131363984);
        if (themeRelativeLayoutA != null) {
            i = 2131366152;
            RecyclerView recyclerViewA = H5.b.a(view, 2131366152);
            if (recyclerViewA != null) {
                i = 2131367240;
                TopShadow topShadow = (TopShadow) H5.b.a(view, 2131367240);
                if (topShadow != null) {
                    return new Ob((ProtectionLayout) view, themeRelativeLayoutA, recyclerViewA, topShadow);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static Ob c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static Ob d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560657, viewGroup, false);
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
