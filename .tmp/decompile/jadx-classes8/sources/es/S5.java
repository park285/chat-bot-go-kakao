package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.core.ui.widget.SquircleImageView;

/* JADX INFO: compiled from: FriendListChipTalkChannelFriendViewHolderBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class S5 implements H5.a {
    public final ConstraintLayout a;
    public final TextView b;
    public final SquircleImageView c;
    public final ImageView d;
    public final TextView e;
    public final ImageView f;

    public S5(ConstraintLayout constraintLayout, TextView textView, SquircleImageView squircleImageView, ImageView imageView, TextView textView2, ImageView imageView2) {
        this.a = constraintLayout;
        this.b = textView;
        this.c = squircleImageView;
        this.d = imageView;
        this.e = textView2;
        this.f = imageView2;
    }

    public static S5 a(View view) {
        int i = 2131363260;
        TextView textView = (TextView) H5.b.a(view, 2131363260);
        if (textView != null) {
            i = 2131365996;
            SquircleImageView squircleImageView = (SquircleImageView) H5.b.a(view, 2131365996);
            if (squircleImageView != null) {
                i = 2131366158;
                ImageView imageView = (ImageView) H5.b.a(view, 2131366158);
                if (imageView != null) {
                    i = 2131366723;
                    TextView textView2 = (TextView) H5.b.a(view, 2131366723);
                    if (textView2 != null) {
                        i = 2131367669;
                        ImageView imageView2 = (ImageView) H5.b.a(view, 2131367669);
                        if (imageView2 != null) {
                            return new S5((ConstraintLayout) view, textView, squircleImageView, imageView, textView2, imageView2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static S5 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559577, viewGroup, false);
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
