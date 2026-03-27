package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.core.ui.widget.SquircleImageView;
import com.kakao.talk.core.ui.widget.TdRoundButton;
import com.kakao.talk.widget.ProfileView;

/* JADX INFO: compiled from: FolderChatSetupRoomItemViewHolderBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class J3 implements H5.a {
    public final ConstraintLayout a;
    public final ConstraintLayout b;
    public final ConstraintLayout c;
    public final TextView d;
    public final FrameLayout e;
    public final ProfileView f;
    public final SquircleImageView g;
    public final TextView h;
    public final ImageView i;
    public final TdRoundButton j;

    public J3(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, TextView textView, FrameLayout frameLayout, ProfileView profileView, SquircleImageView squircleImageView, TextView textView2, ImageView imageView, TdRoundButton tdRoundButton) {
        this.a = constraintLayout;
        this.b = constraintLayout2;
        this.c = constraintLayout3;
        this.d = textView;
        this.e = frameLayout;
        this.f = profileView;
        this.g = squircleImageView;
        this.h = textView2;
        this.i = imageView;
        this.j = tdRoundButton;
    }

    public static J3 a(View view) {
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        int i = 2131364927;
        ConstraintLayout constraintLayoutA = H5.b.a(view, 2131364927);
        if (constraintLayoutA != null) {
            i = 2131365242;
            TextView textView = (TextView) H5.b.a(view, 2131365242);
            if (textView != null) {
                i = 2131365925;
                FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131365925);
                if (frameLayout != null) {
                    i = 2131365989;
                    ProfileView profileViewA = H5.b.a(view, 2131365989);
                    if (profileViewA != null) {
                        i = 2131365990;
                        SquircleImageView squircleImageView = (SquircleImageView) H5.b.a(view, 2131365990);
                        if (squircleImageView != null) {
                            i = 2131367154;
                            TextView textView2 = (TextView) H5.b.a(view, 2131367154);
                            if (textView2 != null) {
                                i = 2131367600;
                                ImageView imageView = (ImageView) H5.b.a(view, 2131367600);
                                if (imageView != null) {
                                    i = 2131367625;
                                    TdRoundButton tdRoundButton = (TdRoundButton) H5.b.a(view, 2131367625);
                                    if (tdRoundButton != null) {
                                        return new J3(constraintLayout, constraintLayout, constraintLayoutA, textView, frameLayout, profileViewA, squircleImageView, textView2, imageView, tdRoundButton);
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

    public static J3 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559440, viewGroup, false);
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
