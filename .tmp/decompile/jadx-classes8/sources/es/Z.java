package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.kakao.talk.theme.widget.ThemeImageView;
import com.kakao.talk.widget.StickerView;

/* JADX INFO: compiled from: ActivityTextStickerEditorBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Z implements H5.a {
    public final FrameLayout a;
    public final ImageView b;
    public final ImageView c;
    public final ThemeImageView d;
    public final StickerView e;
    public final ImageView f;
    public final StickerView g;
    public final ImageView h;
    public final RelativeLayout i;
    public final ThemeImageView j;
    public final Og k;
    public final RelativeLayout l;

    public Z(FrameLayout frameLayout, ImageView imageView, ImageView imageView2, ThemeImageView themeImageView, StickerView stickerView, ImageView imageView3, StickerView stickerView2, ImageView imageView4, RelativeLayout relativeLayout, ThemeImageView themeImageView2, Og og, RelativeLayout relativeLayout2) {
        this.a = frameLayout;
        this.b = imageView;
        this.c = imageView2;
        this.d = themeImageView;
        this.e = stickerView;
        this.f = imageView3;
        this.g = stickerView2;
        this.h = imageView4;
        this.i = relativeLayout;
        this.j = themeImageView2;
        this.k = og;
        this.l = relativeLayout2;
    }

    public static Z a(View view) {
        int i = 2131362368;
        ImageView imageView = (ImageView) H5.b.a(view, 2131362368);
        if (imageView != null) {
            i = 2131362404;
            ImageView imageView2 = (ImageView) H5.b.a(view, 2131362404);
            if (imageView2 != null) {
                i = 2131362567;
                ThemeImageView themeImageViewA = H5.b.a(view, 2131362567);
                if (themeImageViewA != null) {
                    i = 2131363102;
                    StickerView stickerViewA = H5.b.a(view, 2131363102);
                    if (stickerViewA != null) {
                        i = 2131363666;
                        ImageView imageView3 = (ImageView) H5.b.a(view, 2131363666);
                        if (imageView3 != null) {
                            i = 2131364291;
                            StickerView stickerViewA2 = H5.b.a(view, 2131364291);
                            if (stickerViewA2 != null) {
                                i = 2131365909;
                                ImageView imageView4 = (ImageView) H5.b.a(view, 2131365909);
                                if (imageView4 != null) {
                                    i = 2131365914;
                                    RelativeLayout relativeLayout = (RelativeLayout) H5.b.a(view, 2131365914);
                                    if (relativeLayout != null) {
                                        i = 2131366308;
                                        ThemeImageView themeImageViewA2 = H5.b.a(view, 2131366308);
                                        if (themeImageViewA2 != null) {
                                            i = 2131367079;
                                            View viewA = H5.b.a(view, 2131367079);
                                            if (viewA != null) {
                                                Og ogA = Og.a(viewA);
                                                i = 2131367606;
                                                RelativeLayout relativeLayout2 = (RelativeLayout) H5.b.a(view, 2131367606);
                                                if (relativeLayout2 != null) {
                                                    return new Z((FrameLayout) view, imageView, imageView2, themeImageViewA, stickerViewA, imageView3, stickerViewA2, imageView4, relativeLayout, themeImageViewA2, ogA, relativeLayout2);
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

    public static Z c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static Z d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131558507, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FrameLayout getRoot() {
        return this.a;
    }
}
