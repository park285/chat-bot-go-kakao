package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.kakao.talk.core.ui.widget.emptyview.TdEmptyView;
import com.kakao.talk.theme.widget.ThemeButton;
import com.kakao.talk.theme.widget.ThemeImageView;
import com.kakao.talk.theme.widget.ThemeTextView;
import com.kakao.talk.widget.ProfileView;

/* JADX INFO: renamed from: es.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ActivityChatroomEnterOptionBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2193i implements H5.a {
    public final RelativeLayout a;
    public final LinearLayout b;
    public final ThemeImageView c;
    public final View d;
    public final TdEmptyView e;
    public final ThemeButton f;
    public final ThemeButton g;
    public final ThemeTextView h;
    public final ProfileView i;
    public final LinearLayout j;
    public final RecyclerView k;
    public final NestedScrollView l;
    public final ThemeTextView m;
    public final RelativeLayout n;

    public C2193i(RelativeLayout relativeLayout, LinearLayout linearLayout, ThemeImageView themeImageView, View view, TdEmptyView tdEmptyView, ThemeButton themeButton, ThemeButton themeButton2, ThemeTextView themeTextView, ProfileView profileView, LinearLayout linearLayout2, RecyclerView recyclerView, NestedScrollView nestedScrollView, ThemeTextView themeTextView2, RelativeLayout relativeLayout2) {
        this.a = relativeLayout;
        this.b = linearLayout;
        this.c = themeImageView;
        this.d = view;
        this.e = tdEmptyView;
        this.f = themeButton;
        this.g = themeButton2;
        this.h = themeTextView;
        this.i = profileView;
        this.j = linearLayout2;
        this.k = recyclerView;
        this.l = nestedScrollView;
        this.m = themeTextView2;
        this.n = relativeLayout2;
    }

    public static C2193i a(View view) {
        int i = 2131362533;
        LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131362533);
        if (linearLayout != null) {
            i = 2131362852;
            ThemeImageView themeImageViewA = H5.b.a(view, 2131362852);
            if (themeImageViewA != null) {
                i = 2131363264;
                View viewA = H5.b.a(view, 2131363264);
                if (viewA != null) {
                    i = 2131363468;
                    TdEmptyView tdEmptyView = (TdEmptyView) H5.b.a(view, 2131363468);
                    if (tdEmptyView != null) {
                        i = 2131363492;
                        ThemeButton themeButtonA = H5.b.a(view, 2131363492);
                        if (themeButtonA != null) {
                            i = 2131364937;
                            ThemeButton themeButtonA2 = H5.b.a(view, 2131364937);
                            if (themeButtonA2 != null) {
                                i = 2131365411;
                                ThemeTextView themeTextViewA = H5.b.a(view, 2131365411);
                                if (themeTextViewA != null) {
                                    i = 2131365925;
                                    ProfileView profileViewA = H5.b.a(view, 2131365925);
                                    if (profileViewA != null) {
                                        i = 2131366006;
                                        LinearLayout linearLayout2 = (LinearLayout) H5.b.a(view, 2131366006);
                                        if (linearLayout2 != null) {
                                            i = 2131366152;
                                            RecyclerView recyclerViewA = H5.b.a(view, 2131366152);
                                            if (recyclerViewA != null) {
                                                i = 2131366337;
                                                NestedScrollView nestedScrollViewA = H5.b.a(view, 2131366337);
                                                if (nestedScrollViewA != null) {
                                                    i = 2131367154;
                                                    ThemeTextView themeTextViewA2 = H5.b.a(view, 2131367154);
                                                    if (themeTextViewA2 != null) {
                                                        i = 2131367182;
                                                        RelativeLayout relativeLayout = (RelativeLayout) H5.b.a(view, 2131367182);
                                                        if (relativeLayout != null) {
                                                            return new C2193i((RelativeLayout) view, linearLayout, themeImageViewA, viewA, tdEmptyView, themeButtonA, themeButtonA2, themeTextViewA, profileViewA, linearLayout2, recyclerViewA, nestedScrollViewA, themeTextViewA2, relativeLayout);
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
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2193i c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static C2193i d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131558444, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.a;
    }
}
