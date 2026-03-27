package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.insets.ProtectionLayout;
import com.kakao.talk.plusfriend.home.leverage.view.PlusEmbeddedPostView;

/* JADX INFO: renamed from: es.zc, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PlusFriendHomeBottomSlideNewsBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2510zc implements H5.a {
    public final ProtectionLayout a;
    public final LinearLayout b;
    public final View c;
    public final PlusEmbeddedPostView d;
    public final TextView e;

    public C2510zc(ProtectionLayout protectionLayout, LinearLayout linearLayout, View view, PlusEmbeddedPostView plusEmbeddedPostView, TextView textView) {
        this.a = protectionLayout;
        this.b = linearLayout;
        this.c = view;
        this.d = plusEmbeddedPostView;
        this.e = textView;
    }

    public static C2510zc a(View view) {
        int i = 2131363008;
        LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131363008);
        if (linearLayout != null) {
            i = 2131364102;
            View viewA = H5.b.a(view, 2131364102);
            if (viewA != null) {
                i = 2131365894;
                PlusEmbeddedPostView plusEmbeddedPostViewA = H5.b.a(view, 2131365894);
                if (plusEmbeddedPostViewA != null) {
                    i = 2131365895;
                    TextView textView = (TextView) H5.b.a(view, 2131365895);
                    if (textView != null) {
                        return new C2510zc((ProtectionLayout) view, linearLayout, viewA, plusEmbeddedPostViewA, textView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2510zc c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static C2510zc d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560710, viewGroup, false);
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
