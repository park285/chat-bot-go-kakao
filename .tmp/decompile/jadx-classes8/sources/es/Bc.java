package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.FragmentContainerView;
import com.kakao.talk.core.ui.widget.emptyview.TdEmptyView;
import com.kakao.talk.plusfriend.view.TchCardSystemToolbar;
import com.kakao.talk.theme.widget.ThemeImageView;
import com.kakao.talk.theme.widget.ThemeTextView;
import com.kakao.talk.widget.PlusSwipeRefreshLayout;

/* JADX INFO: compiled from: PlusFriendHomeFragmentBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Bc implements H5.a {
    public final CoordinatorLayout a;
    public final TdEmptyView b;
    public final ThemeImageView c;
    public final ThemeTextView d;
    public final LinearLayout e;
    public final FragmentContainerView f;
    public final PlusSwipeRefreshLayout g;
    public final TchCardSystemToolbar h;

    public Bc(CoordinatorLayout coordinatorLayout, TdEmptyView tdEmptyView, ThemeImageView themeImageView, ThemeTextView themeTextView, LinearLayout linearLayout, FragmentContainerView fragmentContainerView, PlusSwipeRefreshLayout plusSwipeRefreshLayout, TchCardSystemToolbar tchCardSystemToolbar) {
        this.a = coordinatorLayout;
        this.b = tdEmptyView;
        this.c = themeImageView;
        this.d = themeTextView;
        this.e = linearLayout;
        this.f = fragmentContainerView;
        this.g = plusSwipeRefreshLayout;
        this.h = tchCardSystemToolbar;
    }

    public static Bc a(View view) {
        int i = 2131363511;
        TdEmptyView tdEmptyView = (TdEmptyView) H5.b.a(view, 2131363511);
        if (tdEmptyView != null) {
            i = 2131363907;
            ThemeImageView themeImageViewA = H5.b.a(view, 2131363907);
            if (themeImageViewA != null) {
                i = 2131363908;
                ThemeTextView themeTextViewA = H5.b.a(view, 2131363908);
                if (themeTextViewA != null) {
                    i = 2131363909;
                    LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131363909);
                    if (linearLayout != null) {
                        i = 2131364151;
                        FragmentContainerView fragmentContainerViewA = H5.b.a(view, 2131364151);
                        if (fragmentContainerViewA != null) {
                            i = 2131366859;
                            PlusSwipeRefreshLayout plusSwipeRefreshLayoutA = H5.b.a(view, 2131366859);
                            if (plusSwipeRefreshLayoutA != null) {
                                i = 2131367184;
                                TchCardSystemToolbar tchCardSystemToolbarA = H5.b.a(view, 2131367184);
                                if (tchCardSystemToolbarA != null) {
                                    return new Bc((CoordinatorLayout) view, tdEmptyView, themeImageViewA, themeTextViewA, linearLayout, fragmentContainerViewA, plusSwipeRefreshLayoutA, tchCardSystemToolbarA);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static Bc c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560712, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public CoordinatorLayout getRoot() {
        return this.a;
    }
}
