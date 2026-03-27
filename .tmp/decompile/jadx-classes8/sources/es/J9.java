package es;

import android.view.View;
import android.widget.HorizontalScrollView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.media.pickimage.MediaEditMenuButton;

/* JADX INFO: compiled from: MediaEditMainMenuLayoutBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class J9 implements H5.a {
    public final HorizontalScrollView a;
    public final MediaEditMenuButton b;
    public final MediaEditMenuButton c;
    public final MediaEditMenuButton d;
    public final MediaEditMenuButton e;
    public final ConstraintLayout f;
    public final MediaEditMenuButton g;
    public final MediaEditMenuButton h;
    public final MediaEditMenuButton i;
    public final MediaEditMenuButton j;

    public J9(HorizontalScrollView horizontalScrollView, MediaEditMenuButton mediaEditMenuButton, MediaEditMenuButton mediaEditMenuButton2, MediaEditMenuButton mediaEditMenuButton3, MediaEditMenuButton mediaEditMenuButton4, ConstraintLayout constraintLayout, MediaEditMenuButton mediaEditMenuButton5, MediaEditMenuButton mediaEditMenuButton6, MediaEditMenuButton mediaEditMenuButton7, MediaEditMenuButton mediaEditMenuButton8) {
        this.a = horizontalScrollView;
        this.b = mediaEditMenuButton;
        this.c = mediaEditMenuButton2;
        this.d = mediaEditMenuButton3;
        this.e = mediaEditMenuButton4;
        this.f = constraintLayout;
        this.g = mediaEditMenuButton5;
        this.h = mediaEditMenuButton6;
        this.i = mediaEditMenuButton7;
        this.j = mediaEditMenuButton8;
    }

    public static J9 a(View view) {
        int i = 2131363084;
        MediaEditMenuButton mediaEditMenuButtonA = H5.b.a(view, 2131363084);
        if (mediaEditMenuButtonA != null) {
            i = 2131363649;
            MediaEditMenuButton mediaEditMenuButtonA2 = H5.b.a(view, 2131363649);
            if (mediaEditMenuButtonA2 != null) {
                i = 2131363665;
                MediaEditMenuButton mediaEditMenuButtonA3 = H5.b.a(view, 2131363665);
                if (mediaEditMenuButtonA3 != null) {
                    i = 2131363905;
                    MediaEditMenuButton mediaEditMenuButtonA4 = H5.b.a(view, 2131363905);
                    if (mediaEditMenuButtonA4 != null) {
                        i = 2131363945;
                        ConstraintLayout constraintLayoutA = H5.b.a(view, 2131363945);
                        if (constraintLayoutA != null) {
                            i = 2131365399;
                            MediaEditMenuButton mediaEditMenuButtonA5 = H5.b.a(view, 2131365399);
                            if (mediaEditMenuButtonA5 != null) {
                                i = 2131366734;
                                MediaEditMenuButton mediaEditMenuButtonA6 = H5.b.a(view, 2131366734);
                                if (mediaEditMenuButtonA6 != null) {
                                    i = 2131367078;
                                    MediaEditMenuButton mediaEditMenuButtonA7 = H5.b.a(view, 2131367078);
                                    if (mediaEditMenuButtonA7 != null) {
                                        i = 2131367276;
                                        MediaEditMenuButton mediaEditMenuButtonA8 = H5.b.a(view, 2131367276);
                                        if (mediaEditMenuButtonA8 != null) {
                                            return new J9((HorizontalScrollView) view, mediaEditMenuButtonA, mediaEditMenuButtonA2, mediaEditMenuButtonA3, mediaEditMenuButtonA4, constraintLayoutA, mediaEditMenuButtonA5, mediaEditMenuButtonA6, mediaEditMenuButtonA7, mediaEditMenuButtonA8);
                                        }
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
    public HorizontalScrollView getRoot() {
        return this.a;
    }
}
