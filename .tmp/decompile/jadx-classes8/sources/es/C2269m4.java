package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.profile.ui.feed.comment.FeedCommentInputBoxView;

/* JADX INFO: renamed from: es.m4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FragmentFeedCommentBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2269m4 implements H5.a {
    public final ConstraintLayout a;
    public final ImageView b;
    public final FeedCommentInputBoxView c;
    public final ComposeView d;
    public final FrameLayout e;
    public final ViewStub f;
    public final LinearLayout g;
    public final View h;
    public final LinearLayout i;
    public final View j;
    public final TextView k;
    public final ImageView l;
    public final ConstraintLayout m;
    public final TextView n;
    public final FrameLayout o;
    public final TextView p;

    public C2269m4(ConstraintLayout constraintLayout, ImageView imageView, FeedCommentInputBoxView feedCommentInputBoxView, ComposeView composeView, FrameLayout frameLayout, ViewStub viewStub, LinearLayout linearLayout, View view, LinearLayout linearLayout2, View view2, TextView textView, ImageView imageView2, ConstraintLayout constraintLayout2, TextView textView2, FrameLayout frameLayout2, TextView textView3) {
        this.a = constraintLayout;
        this.b = imageView;
        this.c = feedCommentInputBoxView;
        this.d = composeView;
        this.e = frameLayout;
        this.f = viewStub;
        this.g = linearLayout;
        this.h = view;
        this.i = linearLayout2;
        this.j = view2;
        this.k = textView;
        this.l = imageView2;
        this.m = constraintLayout2;
        this.n = textView2;
        this.o = frameLayout2;
        this.p = textView3;
    }

    public static C2269m4 a(View view) {
        int i = 2131362841;
        ImageView imageView = (ImageView) H5.b.a(view, 2131362841);
        if (imageView != null) {
            i = 2131362902;
            FeedCommentInputBoxView feedCommentInputBoxViewA = H5.b.a(view, 2131362902);
            if (feedCommentInputBoxViewA != null) {
                i = 2131362922;
                ComposeView composeViewA = H5.b.a(view, 2131362922);
                if (composeViewA != null) {
                    i = 2131363436;
                    FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131363436);
                    if (frameLayout != null) {
                        i = 2131363441;
                        ViewStub viewStub = (ViewStub) H5.b.a(view, 2131363441);
                        if (viewStub != null) {
                            i = 2131364429;
                            LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131364429);
                            if (linearLayout != null) {
                                i = 2131364430;
                                View viewA = H5.b.a(view, 2131364430);
                                if (viewA != null) {
                                    i = 2131364432;
                                    LinearLayout linearLayout2 = (LinearLayout) H5.b.a(view, 2131364432);
                                    if (linearLayout2 != null) {
                                        i = 2131364627;
                                        View viewA2 = H5.b.a(view, 2131364627);
                                        if (viewA2 != null) {
                                            i = 2131364632;
                                            TextView textView = (TextView) H5.b.a(view, 2131364632);
                                            if (textView != null) {
                                                i = 2131366186;
                                                ImageView imageView2 = (ImageView) H5.b.a(view, 2131366186);
                                                if (imageView2 != null) {
                                                    i = 2131366190;
                                                    ConstraintLayout constraintLayoutA = H5.b.a(view, 2131366190);
                                                    if (constraintLayoutA != null) {
                                                        i = 2131366191;
                                                        TextView textView2 = (TextView) H5.b.a(view, 2131366191);
                                                        if (textView2 != null) {
                                                            i = 2131366192;
                                                            FrameLayout frameLayout2 = (FrameLayout) H5.b.a(view, 2131366192);
                                                            if (frameLayout2 != null) {
                                                                i = 2131366199;
                                                                TextView textView3 = (TextView) H5.b.a(view, 2131366199);
                                                                if (textView3 != null) {
                                                                    return new C2269m4((ConstraintLayout) view, imageView, feedCommentInputBoxViewA, composeViewA, frameLayout, viewStub, linearLayout, viewA, linearLayout2, viewA2, textView, imageView2, constraintLayoutA, textView2, frameLayout2, textView3);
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
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2269m4 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static C2269m4 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559475, viewGroup, false);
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
