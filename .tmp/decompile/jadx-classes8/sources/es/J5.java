package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.kakao.talk.core.ui.widget.SquircleImageView;

/* JADX INFO: compiled from: FriendFeedToolbarTitleBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class J5 implements H5.a {
    public final LinearLayout a;
    public final TextView b;
    public final SquircleImageView c;

    public J5(LinearLayout linearLayout, TextView textView, SquircleImageView squircleImageView) {
        this.a = linearLayout;
        this.b = textView;
        this.c = squircleImageView;
    }

    public static J5 a(View view) {
        int i = 2131365407;
        TextView textView = (TextView) H5.b.a(view, 2131365407);
        if (textView != null) {
            i = 2131365408;
            SquircleImageView squircleImageView = (SquircleImageView) H5.b.a(view, 2131365408);
            if (squircleImageView != null) {
                return new J5((LinearLayout) view, textView, squircleImageView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static J5 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static J5 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559568, viewGroup, false);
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
