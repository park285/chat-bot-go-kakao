package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.kakao.talk.core.ui.widget.SquircleImageView;

/* JADX INFO: compiled from: FriendListChipUpdatedFriendViewHolderBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class W5 implements H5.a {
    public final LinearLayout a;
    public final TextView b;
    public final RelativeLayout c;
    public final SquircleImageView d;
    public final View e;

    public W5(LinearLayout linearLayout, TextView textView, RelativeLayout relativeLayout, SquircleImageView squircleImageView, View view) {
        this.a = linearLayout;
        this.b = textView;
        this.c = relativeLayout;
        this.d = squircleImageView;
        this.e = view;
    }

    public static W5 a(View view) {
        int i = 2131363260;
        TextView textView = (TextView) H5.b.a(view, 2131363260);
        if (textView != null) {
            i = 2131365943;
            RelativeLayout relativeLayout = (RelativeLayout) H5.b.a(view, 2131365943);
            if (relativeLayout != null) {
                i = 2131365996;
                SquircleImageView squircleImageView = (SquircleImageView) H5.b.a(view, 2131365996);
                if (squircleImageView != null) {
                    i = 2131366158;
                    View viewA = H5.b.a(view, 2131366158);
                    if (viewA != null) {
                        return new W5((LinearLayout) view, textView, relativeLayout, squircleImageView, viewA);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static W5 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559581, viewGroup, false);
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
