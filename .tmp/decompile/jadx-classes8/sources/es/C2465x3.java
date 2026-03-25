package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.kakao.fingerdraw.FingerDrawView;
import com.kakao.talk.core.ui.widget.ColorPickerPointer2;
import com.kakao.talk.core.ui.widget.VerticalSeekBar2;
import com.kakao.talk.media.pickimage.MediaEditMenuButton;
import com.kakao.talk.theme.widget.ThemeImageView;

/* JADX INFO: renamed from: es.x3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FingerDrawLayoutBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2465x3 implements H5.a {
    public final LinearLayout a;
    public final MediaEditMenuButton b;
    public final MediaEditMenuButton c;
    public final MediaEditMenuButton d;
    public final MediaEditMenuButton e;
    public final ImageButton f;
    public final ImageButton g;
    public final ThemeImageView h;
    public final ColorPickerPointer2 i;
    public final FrameLayout j;
    public final FingerDrawView k;
    public final VerticalSeekBar2 l;
    public final RecyclerView m;
    public final ThemeImageView n;
    public final ImageButton o;

    public C2465x3(LinearLayout linearLayout, MediaEditMenuButton mediaEditMenuButton, MediaEditMenuButton mediaEditMenuButton2, MediaEditMenuButton mediaEditMenuButton3, MediaEditMenuButton mediaEditMenuButton4, ImageButton imageButton, ImageButton imageButton2, ThemeImageView themeImageView, ColorPickerPointer2 colorPickerPointer2, FrameLayout frameLayout, FingerDrawView fingerDrawView, VerticalSeekBar2 verticalSeekBar2, RecyclerView recyclerView, ThemeImageView themeImageView2, ImageButton imageButton3) {
        this.a = linearLayout;
        this.b = mediaEditMenuButton;
        this.c = mediaEditMenuButton2;
        this.d = mediaEditMenuButton3;
        this.e = mediaEditMenuButton4;
        this.f = imageButton;
        this.g = imageButton2;
        this.h = themeImageView;
        this.i = colorPickerPointer2;
        this.j = frameLayout;
        this.k = fingerDrawView;
        this.l = verticalSeekBar2;
        this.m = recyclerView;
        this.n = themeImageView2;
        this.o = imageButton3;
    }

    public static C2465x3 a(View view) {
        int i = 2131362370;
        MediaEditMenuButton mediaEditMenuButtonA = H5.b.a(view, 2131362370);
        if (mediaEditMenuButtonA != null) {
            i = 2131362409;
            MediaEditMenuButton mediaEditMenuButtonA2 = H5.b.a(view, 2131362409);
            if (mediaEditMenuButtonA2 != null) {
                i = 2131362441;
                MediaEditMenuButton mediaEditMenuButtonA3 = H5.b.a(view, 2131362441);
                if (mediaEditMenuButtonA3 != null) {
                    i = 2131362453;
                    MediaEditMenuButton mediaEditMenuButtonA4 = H5.b.a(view, 2131362453);
                    if (mediaEditMenuButtonA4 != null) {
                        i = 2131362466;
                        ImageButton imageButton = (ImageButton) H5.b.a(view, 2131362466);
                        if (imageButton != null) {
                            i = 2131362491;
                            ImageButton imageButton2 = (ImageButton) H5.b.a(view, 2131362491);
                            if (imageButton2 != null) {
                                i = 2131362567;
                                ThemeImageView themeImageViewA = H5.b.a(view, 2131362567);
                                if (themeImageViewA != null) {
                                    i = 2131362884;
                                    ColorPickerPointer2 colorPickerPointer2 = (ColorPickerPointer2) H5.b.a(view, 2131362884);
                                    if (colorPickerPointer2 != null) {
                                        i = 2131362885;
                                        FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131362885);
                                        if (frameLayout != null) {
                                            i = 2131363667;
                                            FingerDrawView fingerDrawViewA = H5.b.a(view, 2131363667);
                                            if (fingerDrawViewA != null) {
                                                i = 2131365758;
                                                VerticalSeekBar2 verticalSeekBar2 = (VerticalSeekBar2) H5.b.a(view, 2131365758);
                                                if (verticalSeekBar2 != null) {
                                                    i = 2131366286;
                                                    RecyclerView recyclerViewA = H5.b.a(view, 2131366286);
                                                    if (recyclerViewA != null) {
                                                        i = 2131366308;
                                                        ThemeImageView themeImageViewA2 = H5.b.a(view, 2131366308);
                                                        if (themeImageViewA2 != null) {
                                                            i = 2131367455;
                                                            ImageButton imageButton3 = (ImageButton) H5.b.a(view, 2131367455);
                                                            if (imageButton3 != null) {
                                                                return new C2465x3((LinearLayout) view, mediaEditMenuButtonA, mediaEditMenuButtonA2, mediaEditMenuButtonA3, mediaEditMenuButtonA4, imageButton, imageButton2, themeImageViewA, colorPickerPointer2, frameLayout, fingerDrawViewA, verticalSeekBar2, recyclerViewA, themeImageViewA2, imageButton3);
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

    public static C2465x3 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static C2465x3 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559423, viewGroup, false);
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
