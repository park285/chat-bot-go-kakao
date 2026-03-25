package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.core.ui.widget.SquircleImageView;
import com.kakao.talk.core.ui.widget.TdRoundButton;
import com.kakao.talk.friendv2.widget.FriendTabConstraintWrapLinearLayout;

/* JADX INFO: renamed from: es.f6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FriendTabEditFriendsFavoriteFriendViewHolderBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2146f6 implements H5.a {
    public final ConstraintLayout a;
    public final TextView b;
    public final ImageButton c;
    public final ImageView d;
    public final SquircleImageView e;
    public final FriendTabConstraintWrapLinearLayout f;
    public final TdRoundButton g;
    public final TextView h;
    public final ImageView i;

    public C2146f6(ConstraintLayout constraintLayout, TextView textView, ImageButton imageButton, ImageView imageView, SquircleImageView squircleImageView, FriendTabConstraintWrapLinearLayout friendTabConstraintWrapLinearLayout, TdRoundButton tdRoundButton, TextView textView2, ImageView imageView2) {
        this.a = constraintLayout;
        this.b = textView;
        this.c = imageButton;
        this.d = imageView;
        this.e = squircleImageView;
        this.f = friendTabConstraintWrapLinearLayout;
        this.g = tdRoundButton;
        this.h = textView2;
        this.i = imageView2;
    }

    public static C2146f6 a(View view) {
        int i = 2131363260;
        TextView textView = (TextView) H5.b.a(view, 2131363260);
        if (textView != null) {
            i = 2131363317;
            ImageButton imageButton = (ImageButton) H5.b.a(view, 2131363317);
            if (imageButton != null) {
                i = 2131365247;
                ImageView imageView = (ImageView) H5.b.a(view, 2131365247);
                if (imageView != null) {
                    i = 2131365996;
                    SquircleImageView squircleImageView = (SquircleImageView) H5.b.a(view, 2131365996);
                    if (squircleImageView != null) {
                        i = 2131366011;
                        FriendTabConstraintWrapLinearLayout friendTabConstraintWrapLinearLayoutA = H5.b.a(view, 2131366011);
                        if (friendTabConstraintWrapLinearLayoutA != null) {
                            i = 2131366183;
                            TdRoundButton tdRoundButton = (TdRoundButton) H5.b.a(view, 2131366183);
                            if (tdRoundButton != null) {
                                i = 2131366723;
                                TextView textView2 = (TextView) H5.b.a(view, 2131366723);
                                if (textView2 != null) {
                                    i = 2131367671;
                                    ImageView imageView2 = (ImageView) H5.b.a(view, 2131367671);
                                    if (imageView2 != null) {
                                        return new C2146f6((ConstraintLayout) view, textView, imageButton, imageView, squircleImageView, friendTabConstraintWrapLinearLayoutA, tdRoundButton, textView2, imageView2);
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

    public static C2146f6 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559591, viewGroup, false);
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
