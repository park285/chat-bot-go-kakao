package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.kakao.talk.theme.widget.ThemeTextView;

/* JADX INFO: renamed from: es.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ActivityGoogleSendLocationBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2336q implements H5.a {
    public final LinearLayout a;
    public final ImageButton b;
    public final LinearLayout c;
    public final E2 d;
    public final ImageView e;
    public final FrameLayout f;
    public final FrameLayout g;
    public final LinearLayout h;
    public final RecyclerView i;
    public final ThemeTextView j;

    public C2336q(LinearLayout linearLayout, ImageButton imageButton, LinearLayout linearLayout2, E2 e2, ImageView imageView, FrameLayout frameLayout, FrameLayout frameLayout2, LinearLayout linearLayout3, RecyclerView recyclerView, ThemeTextView themeTextView) {
        this.a = linearLayout;
        this.b = imageButton;
        this.c = linearLayout2;
        this.d = e2;
        this.e = imageView;
        this.f = frameLayout;
        this.g = frameLayout2;
        this.h = linearLayout3;
        this.i = recyclerView;
        this.j = themeTextView;
    }

    public static C2336q a(View view) {
        int i = 2131362447;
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
                                    i = 2131367585;
                                    ThemeTextView themeTextViewA = H5.b.a(view, 2131367585);
                                    if (themeTextViewA != null) {
                                        return new C2336q(linearLayout2, imageButton, linearLayout, e2A, imageView, frameLayout, frameLayout2, linearLayout2, recyclerViewA, themeTextViewA);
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

    public static C2336q c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static C2336q d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131558462, viewGroup, false);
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
