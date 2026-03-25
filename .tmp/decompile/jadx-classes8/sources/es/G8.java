package es;

import android.opengl.GLSurfaceView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.kakao.talk.media.widget.MediaThumbnailIndicatorView;
import com.kakao.talk.profile.ui.view.ProfileFocusAreaView;
import com.kakao.talk.theme.widget.ThemeTextView;
import com.kakao.talk.theme.widget.ThemeToolBar;

/* JADX INFO: compiled from: LayoutForProfileCropAndSelectThumbnailBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class G8 implements H5.a {
    public final RelativeLayout a;
    public final RelativeLayout b;
    public final GLSurfaceView c;
    public final ProfileFocusAreaView d;
    public final RelativeLayout e;
    public final ThemeTextView f;
    public final MediaThumbnailIndicatorView g;
    public final ThemeToolBar h;

    public G8(RelativeLayout relativeLayout, RelativeLayout relativeLayout2, GLSurfaceView gLSurfaceView, ProfileFocusAreaView profileFocusAreaView, RelativeLayout relativeLayout3, ThemeTextView themeTextView, MediaThumbnailIndicatorView mediaThumbnailIndicatorView, ThemeToolBar themeToolBar) {
        this.a = relativeLayout;
        this.b = relativeLayout2;
        this.c = gLSurfaceView;
        this.d = profileFocusAreaView;
        this.e = relativeLayout3;
        this.f = themeTextView;
        this.g = mediaThumbnailIndicatorView;
        this.h = themeToolBar;
    }

    public static G8 a(View view) {
        int i = 2131362947;
        RelativeLayout relativeLayout = (RelativeLayout) H5.b.a(view, 2131362947);
        if (relativeLayout != null) {
            i = 2131365829;
            GLSurfaceView gLSurfaceView = (GLSurfaceView) H5.b.a(view, 2131365829);
            if (gLSurfaceView != null) {
                i = 2131365988;
                ProfileFocusAreaView profileFocusAreaViewA = H5.b.a(view, 2131365988);
                if (profileFocusAreaViewA != null) {
                    i = 2131366257;
                    RelativeLayout relativeLayout2 = (RelativeLayout) H5.b.a(view, 2131366257);
                    if (relativeLayout2 != null) {
                        i = 2131366448;
                        ThemeTextView themeTextViewA = H5.b.a(view, 2131366448);
                        if (themeTextViewA != null) {
                            i = 2131367138;
                            MediaThumbnailIndicatorView mediaThumbnailIndicatorViewA = H5.b.a(view, 2131367138);
                            if (mediaThumbnailIndicatorViewA != null) {
                                i = 2131367184;
                                ThemeToolBar themeToolBarA = H5.b.a(view, 2131367184);
                                if (themeToolBarA != null) {
                                    return new G8((RelativeLayout) view, relativeLayout, gLSurfaceView, profileFocusAreaViewA, relativeLayout2, themeTextViewA, mediaThumbnailIndicatorViewA, themeToolBarA);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static G8 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static G8 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560278, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.a;
    }
}
