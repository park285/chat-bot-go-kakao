package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.kakao.talk.media.pickimage.MediaEditMenuButton;
import com.kakao.talk.theme.widget.ThemeImageView;
import com.kakao.talk.widget.CropPinchZoomImageView;
import com.kakao.talk.widget.CropZoneView;

/* JADX INFO: compiled from: ImageCropActivityBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class I6 implements H5.a {
    public final LinearLayout a;
    public final ThemeImageView b;
    public final RecyclerView c;
    public final MediaEditMenuButton d;
    public final ImageView e;
    public final CropPinchZoomImageView f;
    public final CropZoneView g;
    public final LinearLayout h;
    public final MediaEditMenuButton i;
    public final ThemeImageView j;

    public I6(LinearLayout linearLayout, ThemeImageView themeImageView, RecyclerView recyclerView, MediaEditMenuButton mediaEditMenuButton, ImageView imageView, CropPinchZoomImageView cropPinchZoomImageView, CropZoneView cropZoneView, LinearLayout linearLayout2, MediaEditMenuButton mediaEditMenuButton2, ThemeImageView themeImageView2) {
        this.a = linearLayout;
        this.b = themeImageView;
        this.c = recyclerView;
        this.d = mediaEditMenuButton;
        this.e = imageView;
        this.f = cropPinchZoomImageView;
        this.g = cropZoneView;
        this.h = linearLayout2;
        this.i = mediaEditMenuButton2;
        this.j = themeImageView2;
    }

    public static I6 a(View view) {
        int i = 2131362567;
        ThemeImageView themeImageViewA = H5.b.a(view, 2131362567);
        if (themeImageViewA != null) {
            i = 2131363086;
            RecyclerView recyclerViewA = H5.b.a(view, 2131363086);
            if (recyclerViewA != null) {
                i = 2131363904;
                MediaEditMenuButton mediaEditMenuButtonA = H5.b.a(view, 2131363904);
                if (mediaEditMenuButtonA != null) {
                    i = 2131364034;
                    ImageView imageView = (ImageView) H5.b.a(view, 2131364034);
                    if (imageView != null) {
                        i = 2131365790;
                        CropPinchZoomImageView cropPinchZoomImageViewA = H5.b.a(view, 2131365790);
                        if (cropPinchZoomImageViewA != null) {
                            i = 2131366055;
                            CropZoneView cropZoneViewA = H5.b.a(view, 2131366055);
                            if (cropZoneViewA != null) {
                                LinearLayout linearLayout = (LinearLayout) view;
                                i = 2131366273;
                                MediaEditMenuButton mediaEditMenuButtonA2 = H5.b.a(view, 2131366273);
                                if (mediaEditMenuButtonA2 != null) {
                                    i = 2131366308;
                                    ThemeImageView themeImageViewA2 = H5.b.a(view, 2131366308);
                                    if (themeImageViewA2 != null) {
                                        return new I6(linearLayout, themeImageViewA, recyclerViewA, mediaEditMenuButtonA, imageView, cropPinchZoomImageViewA, cropZoneViewA, linearLayout, mediaEditMenuButtonA2, themeImageViewA2);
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

    public static I6 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static I6 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559930, viewGroup, false);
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
