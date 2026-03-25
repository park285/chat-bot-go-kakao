package es;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import com.kakao.talk.media.pickimage.MediaEditMenuButton;

/* JADX INFO: compiled from: MediaEditSubMenuLayoutBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class L9 implements H5.a {
    public final FrameLayout a;
    public final ImageButton b;
    public final ImageButton c;
    public final LinearLayout d;
    public final MediaEditMenuButton e;
    public final MediaEditMenuButton f;

    public L9(FrameLayout frameLayout, ImageButton imageButton, ImageButton imageButton2, LinearLayout linearLayout, MediaEditMenuButton mediaEditMenuButton, MediaEditMenuButton mediaEditMenuButton2) {
        this.a = frameLayout;
        this.b = imageButton;
        this.c = imageButton2;
        this.d = linearLayout;
        this.e = mediaEditMenuButton;
        this.f = mediaEditMenuButton2;
    }

    public static L9 a(View view) {
        int i = 2131362090;
        ImageButton imageButton = (ImageButton) H5.b.a(view, 2131362090);
        if (imageButton != null) {
            i = 2131362853;
            ImageButton imageButton2 = (ImageButton) H5.b.a(view, 2131362853);
            if (imageButton2 != null) {
                i = 2131363354;
                LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131363354);
                if (linearLayout != null) {
                    i = 2131363904;
                    MediaEditMenuButton mediaEditMenuButtonA = H5.b.a(view, 2131363904);
                    if (mediaEditMenuButtonA != null) {
                        i = 2131366273;
                        MediaEditMenuButton mediaEditMenuButtonA2 = H5.b.a(view, 2131366273);
                        if (mediaEditMenuButtonA2 != null) {
                            return new L9((FrameLayout) view, imageButton, imageButton2, linearLayout, mediaEditMenuButtonA, mediaEditMenuButtonA2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FrameLayout getRoot() {
        return this.a;
    }
}
