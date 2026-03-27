package es;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.kakao.talk.core.ui.widget.SquircleImageView;
import com.kakao.talk.plusfriend.view.PlusChatRoomEditText;
import com.kakao.talk.widget.ProfileView;

/* JADX INFO: renamed from: es.ac, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PlusFriendCommentInputBarBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2061ac implements H5.a {
    public final LinearLayout a;
    public final PlusChatRoomEditText b;
    public final ImageButton c;
    public final FrameLayout d;
    public final FrameLayout e;
    public final SquircleImageView f;
    public final ProfileView g;
    public final TextView h;
    public final ImageView i;

    public C2061ac(LinearLayout linearLayout, PlusChatRoomEditText plusChatRoomEditText, ImageButton imageButton, FrameLayout frameLayout, FrameLayout frameLayout2, SquircleImageView squircleImageView, ProfileView profileView, TextView textView, ImageView imageView) {
        this.a = linearLayout;
        this.b = plusChatRoomEditText;
        this.c = imageButton;
        this.d = frameLayout;
        this.e = frameLayout2;
        this.f = squircleImageView;
        this.g = profileView;
        this.h = textView;
        this.i = imageView;
    }

    public static C2061ac a(View view) {
        int i = 2131362900;
        PlusChatRoomEditText plusChatRoomEditTextA = H5.b.a(view, 2131362900);
        if (plusChatRoomEditTextA != null) {
            i = 2131363426;
            ImageButton imageButton = (ImageButton) H5.b.a(view, 2131363426);
            if (imageButton != null) {
                i = 2131363437;
                FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131363437);
                if (frameLayout != null) {
                    i = 2131363890;
                    FrameLayout frameLayout2 = (FrameLayout) H5.b.a(view, 2131363890);
                    if (frameLayout2 != null) {
                        i = 2131364135;
                        SquircleImageView squircleImageView = (SquircleImageView) H5.b.a(view, 2131364135);
                        if (squircleImageView != null) {
                            i = 2131365925;
                            ProfileView profileViewA = H5.b.a(view, 2131365925);
                            if (profileViewA != null) {
                                i = 2131366445;
                                TextView textView = (TextView) H5.b.a(view, 2131366445);
                                if (textView != null) {
                                    i = 2131367628;
                                    ImageView imageView = (ImageView) H5.b.a(view, 2131367628);
                                    if (imageView != null) {
                                        return new C2061ac((LinearLayout) view, plusChatRoomEditTextA, imageButton, frameLayout, frameLayout2, squircleImageView, profileViewA, textView, imageView);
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

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.a;
    }
}
