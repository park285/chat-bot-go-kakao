package es;

import android.opengl.GLSurfaceView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.core.ui.widget.TdAppBar;
import com.kakao.talk.media.pickimage.MediaEditMenuButton;
import com.kakao.talk.media.widget.PlayPauseButton;
import com.kakao.talk.social.editor.SocialVideoEditorPanelLayout;
import com.kakao.talk.widget.MediaFilterSeekBar;

/* JADX INFO: compiled from: FragmentSocialVideoEditorBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Q4 implements H5.a {
    public final ConstraintLayout a;
    public final TdAppBar b;
    public final ConstraintLayout c;
    public final SocialVideoEditorPanelLayout d;
    public final MediaEditMenuButton e;
    public final FrameLayout f;
    public final MediaFilterSeekBar g;
    public final MediaEditMenuButton h;
    public final GLSurfaceView i;
    public final MediaEditMenuButton j;
    public final PlayPauseButton k;
    public final CardView l;
    public final ImageView m;
    public final MediaEditMenuButton n;
    public final TextView o;
    public final TextView p;

    public Q4(ConstraintLayout constraintLayout, TdAppBar tdAppBar, ConstraintLayout constraintLayout2, SocialVideoEditorPanelLayout socialVideoEditorPanelLayout, MediaEditMenuButton mediaEditMenuButton, FrameLayout frameLayout, MediaFilterSeekBar mediaFilterSeekBar, MediaEditMenuButton mediaEditMenuButton2, GLSurfaceView gLSurfaceView, MediaEditMenuButton mediaEditMenuButton3, PlayPauseButton playPauseButton, CardView cardView, ImageView imageView, MediaEditMenuButton mediaEditMenuButton4, TextView textView, TextView textView2) {
        this.a = constraintLayout;
        this.b = tdAppBar;
        this.c = constraintLayout2;
        this.d = socialVideoEditorPanelLayout;
        this.e = mediaEditMenuButton;
        this.f = frameLayout;
        this.g = mediaFilterSeekBar;
        this.h = mediaEditMenuButton2;
        this.i = gLSurfaceView;
        this.j = mediaEditMenuButton3;
        this.k = playPauseButton;
        this.l = cardView;
        this.m = imageView;
        this.n = mediaEditMenuButton4;
        this.o = textView;
        this.p = textView2;
    }

    public static Q4 a(View view) {
        int i = 2131362077;
        TdAppBar tdAppBar = (TdAppBar) H5.b.a(view, 2131362077);
        if (tdAppBar != null) {
            i = 2131362298;
            ConstraintLayout constraintLayoutA = H5.b.a(view, 2131362298);
            if (constraintLayoutA != null) {
                i = 2131363385;
                SocialVideoEditorPanelLayout socialVideoEditorPanelLayoutA = H5.b.a(view, 2131363385);
                if (socialVideoEditorPanelLayoutA != null) {
                    i = 2131363643;
                    MediaEditMenuButton mediaEditMenuButtonA = H5.b.a(view, 2131363643);
                    if (mediaEditMenuButtonA != null) {
                        i = 2131363650;
                        FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131363650);
                        if (frameLayout != null) {
                            i = 2131363645;
                            MediaFilterSeekBar mediaFilterSeekBarA = H5.b.a(view, 2131363645);
                            if (mediaFilterSeekBarA != null) {
                                i = 2131363903;
                                MediaEditMenuButton mediaEditMenuButtonA2 = H5.b.a(view, 2131363903);
                                if (mediaEditMenuButtonA2 != null) {
                                    i = 2131364035;
                                    GLSurfaceView gLSurfaceView = (GLSurfaceView) H5.b.a(view, 2131364035);
                                    if (gLSurfaceView != null) {
                                        i = 2131365397;
                                        MediaEditMenuButton mediaEditMenuButtonA3 = H5.b.a(view, 2131365397);
                                        if (mediaEditMenuButtonA3 != null) {
                                            i = 2131365821;
                                            PlayPauseButton playPauseButtonA = H5.b.a(view, 2131365821);
                                            if (playPauseButtonA != null) {
                                                i = 2131365910;
                                                CardView cardViewA = H5.b.a(view, 2131365910);
                                                if (cardViewA != null) {
                                                    i = 2131367124;
                                                    ImageView imageView = (ImageView) H5.b.a(view, 2131367124);
                                                    if (imageView != null) {
                                                        i = 2131367271;
                                                        MediaEditMenuButton mediaEditMenuButtonA4 = H5.b.a(view, 2131367271);
                                                        if (mediaEditMenuButtonA4 != null) {
                                                            i = 2131367272;
                                                            TextView textView = (TextView) H5.b.a(view, 2131367272);
                                                            if (textView != null) {
                                                                i = 2131367273;
                                                                TextView textView2 = (TextView) H5.b.a(view, 2131367273);
                                                                if (textView2 != null) {
                                                                    return new Q4((ConstraintLayout) view, tdAppBar, constraintLayoutA, socialVideoEditorPanelLayoutA, mediaEditMenuButtonA, frameLayout, mediaFilterSeekBarA, mediaEditMenuButtonA2, gLSurfaceView, mediaEditMenuButtonA3, playPauseButtonA, cardViewA, imageView, mediaEditMenuButtonA4, textView, textView2);
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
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

    public static Q4 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559515, viewGroup, false);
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
