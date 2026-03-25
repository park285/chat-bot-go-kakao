package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.compose.ui.platform.ComposeView;
import androidx.recyclerview.widget.RecyclerView;
import com.kakao.talk.core.ui.widget.topshadow.TopShadow;
import com.kakao.talk.theme.widget.ThemeTextView;

/* JADX INFO: renamed from: es.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ActivityDaumSendLocationBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2246l implements H5.a {
    public final LinearLayout a;
    public final ComposeView b;
    public final ImageButton c;
    public final LinearLayout d;
    public final E2 e;
    public final ImageView f;
    public final FrameLayout g;
    public final FrameLayout h;
    public final LinearLayout i;
    public final RecyclerView j;
    public final RecyclerView k;
    public final RelativeLayout l;
    public final TopShadow m;
    public final ThemeTextView n;

    public C2246l(LinearLayout linearLayout, ComposeView composeView, ImageButton imageButton, LinearLayout linearLayout2, E2 e2, ImageView imageView, FrameLayout frameLayout, FrameLayout frameLayout2, LinearLayout linearLayout3, RecyclerView recyclerView, RecyclerView recyclerView2, RelativeLayout relativeLayout, TopShadow topShadow, ThemeTextView themeTextView) {
        this.a = linearLayout;
        this.b = composeView;
        this.c = imageButton;
        this.d = linearLayout2;
        this.e = e2;
        this.f = imageView;
        this.g = frameLayout;
        this.h = frameLayout2;
        this.i = linearLayout3;
        this.j = recyclerView;
        this.k = recyclerView2;
        this.l = relativeLayout;
        this.m = topShadow;
        this.n = themeTextView;
    }

    public static C2246l a(View view) {
        int i = 2131362175;
        ComposeView composeViewA = H5.b.a(view, 2131362175);
        if (composeViewA != null) {
            i = 2131362447;
            ImageButton imageButton = (ImageButton) H5.b.a(view, 2131362447);
            if (imageButton != null) {
                i = 2131362474;
                LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131362474);
                if (linearLayout != null) {
                    i = 2131362976;
                    View viewA = H5.b.a(view, 2131362976);
                    if (viewA != null) {
                        E2 e2A = E2.a(viewA);
                        i = 2131364327;
                        ImageView imageView = (ImageView) H5.b.a(view, 2131364327);
                        if (imageView != null) {
                            i = 2131365182;
                            FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131365182);
                            if (frameLayout != null) {
                                i = 2131365188;
                                FrameLayout frameLayout2 = (FrameLayout) H5.b.a(view, 2131365188);
                                if (frameLayout2 != null) {
                                    LinearLayout linearLayout2 = (LinearLayout) view;
                                    i = 2131366380;
                                    RecyclerView recyclerViewA = H5.b.a(view, 2131366380);
                                    if (recyclerViewA != null) {
                                        i = 2131366835;
                                        RecyclerView recyclerViewA2 = H5.b.a(view, 2131366835);
                                        if (recyclerViewA2 != null) {
                                            i = 2131366836;
                                            RelativeLayout relativeLayout = (RelativeLayout) H5.b.a(view, 2131366836);
                                            if (relativeLayout != null) {
                                                i = 2131367240;
                                                TopShadow topShadow = (TopShadow) H5.b.a(view, 2131367240);
                                                if (topShadow != null) {
                                                    i = 2131367585;
                                                    ThemeTextView themeTextViewA = H5.b.a(view, 2131367585);
                                                    if (themeTextViewA != null) {
                                                        return new C2246l(linearLayout2, composeViewA, imageButton, linearLayout, e2A, imageView, frameLayout, frameLayout2, linearLayout2, recyclerViewA, recyclerViewA2, relativeLayout, topShadow, themeTextViewA);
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

    public static C2246l c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static C2246l d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131558453, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.a;
    }
}
