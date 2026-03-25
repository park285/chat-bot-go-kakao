package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.core.ui.widget.SquircleImageView;
import com.kakao.talk.core.ui.widget.TdCheckBox;
import com.kakao.talk.friendv2.widget.FriendTabConstraintWrapLinearLayout;

/* JADX INFO: renamed from: es.g6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FriendTabEditFriendsFriendViewHolderBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2164g6 implements H5.a {
    public final ConstraintLayout a;
    public final TdCheckBox b;
    public final ImageView c;
    public final TextView d;
    public final ImageView e;
    public final SquircleImageView f;
    public final FriendTabConstraintWrapLinearLayout g;
    public final TextView h;

    public C2164g6(ConstraintLayout constraintLayout, TdCheckBox tdCheckBox, ImageView imageView, TextView textView, ImageView imageView2, SquircleImageView squircleImageView, FriendTabConstraintWrapLinearLayout friendTabConstraintWrapLinearLayout, TextView textView2) {
        this.a = constraintLayout;
        this.b = tdCheckBox;
        this.c = imageView;
        this.d = textView;
        this.e = imageView2;
        this.f = squircleImageView;
        this.g = friendTabConstraintWrapLinearLayout;
        this.h = textView2;
    }

    public static C2164g6 a(View view) {
        int i = 2131362686;
        TdCheckBox tdCheckBox = (TdCheckBox) H5.b.a(view, 2131362686);
        if (tdCheckBox != null) {
            i = 2131363083;
            ImageView imageView = (ImageView) H5.b.a(view, 2131363083);
            if (imageView != null) {
                i = 2131363260;
                TextView textView = (TextView) H5.b.a(view, 2131363260);
                if (textView != null) {
                    i = 2131365247;
                    ImageView imageView2 = (ImageView) H5.b.a(view, 2131365247);
                    if (imageView2 != null) {
                        i = 2131365996;
                        SquircleImageView squircleImageView = (SquircleImageView) H5.b.a(view, 2131365996);
                        if (squircleImageView != null) {
                            i = 2131366011;
                            FriendTabConstraintWrapLinearLayout friendTabConstraintWrapLinearLayoutA = H5.b.a(view, 2131366011);
                            if (friendTabConstraintWrapLinearLayoutA != null) {
                                i = 2131366723;
                                TextView textView2 = (TextView) H5.b.a(view, 2131366723);
                                if (textView2 != null) {
                                    return new C2164g6((ConstraintLayout) view, tdCheckBox, imageView, textView, imageView2, squircleImageView, friendTabConstraintWrapLinearLayoutA, textView2);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2164g6 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559592, viewGroup, false);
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
