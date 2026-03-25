package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.kakao.talk.theme.widget.ThemeImageView;
import com.kakao.talk.widget.StickerView;
import com.kakao.talk.widget.pager.WrapContentHeightViewPager;

/* JADX INFO: compiled from: StickerEditorLayoutBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Uf implements H5.a {
    public final FrameLayout a;
    public final ImageView b;
    public final ThemeImageView c;
    public final StickerView d;
    public final ImageView e;
    public final ImageView f;
    public final RelativeLayout g;
    public final ThemeImageView h;
    public final WrapContentHeightViewPager i;
    public final RecyclerView j;

    public Uf(FrameLayout frameLayout, ImageView imageView, ThemeImageView themeImageView, StickerView stickerView, ImageView imageView2, ImageView imageView3, RelativeLayout relativeLayout, ThemeImageView themeImageView2, WrapContentHeightViewPager wrapContentHeightViewPager, RecyclerView recyclerView) {
        this.a = frameLayout;
        this.b = imageView;
        this.c = themeImageView;
        this.d = stickerView;
        this.e = imageView2;
        this.f = imageView3;
        this.g = relativeLayout;
        this.h = themeImageView2;
        this.i = wrapContentHeightViewPager;
        this.j = recyclerView;
    }

    public static Uf a(View view) {
        int i = 2131362404;
        ImageView imageView = (ImageView) H5.b.a(view, 2131362404);
        if (imageView != null) {
            i = 2131362567;
            ThemeImageView themeImageViewA = H5.b.a(view, 2131362567);
            if (themeImageViewA != null) {
                i = 2131363101;
                StickerView stickerViewA = H5.b.a(view, 2131363101);
                if (stickerViewA != null) {
                    i = 2131363666;
                    ImageView imageView2 = (ImageView) H5.b.a(view, 2131363666);
                    if (imageView2 != null) {
                        i = 2131365909;
                        ImageView imageView3 = (ImageView) H5.b.a(view, 2131365909);
                        if (imageView3 != null) {
                            i = 2131365914;
                            RelativeLayout relativeLayout = (RelativeLayout) H5.b.a(view, 2131365914);
                            if (relativeLayout != null) {
                                i = 2131366308;
                                ThemeImageView themeImageViewA2 = H5.b.a(view, 2131366308);
                                if (themeImageViewA2 != null) {
                                    i = 2131366745;
                                    WrapContentHeightViewPager wrapContentHeightViewPagerA = H5.b.a(view, 2131366745);
                                    if (wrapContentHeightViewPagerA != null) {
                                        i = 2131366751;
                                        RecyclerView recyclerViewA = H5.b.a(view, 2131366751);
                                        if (recyclerViewA != null) {
                                            return new Uf((FrameLayout) view, imageView, themeImageViewA, stickerViewA, imageView2, imageView3, relativeLayout, themeImageViewA2, wrapContentHeightViewPagerA, recyclerViewA);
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

    public static Uf c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static Uf d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131561559, viewGroup, false);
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
