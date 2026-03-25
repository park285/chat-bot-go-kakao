package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.theme.widget.ThemeTextView;
import com.kakao.talk.util.view.ImageEditorPreviewContainer;
import com.kakao.talk.widget.AnimatedRotationImageView;
import com.kakao.talk.widget.StickerView;

/* JADX INFO: renamed from: es.l3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: EditedImagePreviewLayoutBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2250l3 implements H5.a {
    public final RelativeLayout a;
    public final View b;
    public final ImageView c;
    public final AnimatedRotationImageView d;
    public final ConstraintLayout e;
    public final StickerView f;
    public final View g;
    public final View h;
    public final AnimatedRotationImageView i;
    public final ImageEditorPreviewContainer j;
    public final Qp.b k;
    public final ThemeTextView l;
    public final View m;
    public final RelativeLayout n;
    public final FrameLayout o;
    public final StickerView p;
    public final View q;

    public C2250l3(RelativeLayout relativeLayout, View view, ImageView imageView, AnimatedRotationImageView animatedRotationImageView, ConstraintLayout constraintLayout, StickerView stickerView, View view2, View view3, AnimatedRotationImageView animatedRotationImageView2, ImageEditorPreviewContainer imageEditorPreviewContainer, Qp.b bVar, ThemeTextView themeTextView, View view4, RelativeLayout relativeLayout2, FrameLayout frameLayout, StickerView stickerView2, View view5) {
        this.a = relativeLayout;
        this.b = view;
        this.c = imageView;
        this.d = animatedRotationImageView;
        this.e = constraintLayout;
        this.f = stickerView;
        this.g = view2;
        this.h = view3;
        this.i = animatedRotationImageView2;
        this.j = imageEditorPreviewContainer;
        this.k = bVar;
        this.l = themeTextView;
        this.m = view4;
        this.n = relativeLayout2;
        this.o = frameLayout;
        this.p = stickerView2;
        this.q = view5;
    }

    public static C2250l3 a(View view) {
        int i = 2131362291;
        View viewA = H5.b.a(view, 2131362291);
        if (viewA != null) {
            i = 2131363511;
            ImageView imageView = (ImageView) H5.b.a(view, 2131363511);
            if (imageView != null) {
                i = 2131363666;
                AnimatedRotationImageView animatedRotationImageViewA = H5.b.a(view, 2131363666);
                if (animatedRotationImageViewA != null) {
                    i = 2131364133;
                    ConstraintLayout constraintLayoutA = H5.b.a(view, 2131364133);
                    if (constraintLayoutA != null) {
                        i = 2131364291;
                        StickerView stickerViewA = H5.b.a(view, 2131364291);
                        if (stickerViewA != null) {
                            i = 2131364940;
                            View viewA2 = H5.b.a(view, 2131364940);
                            if (viewA2 != null) {
                                i = 2131365296;
                                View viewA3 = H5.b.a(view, 2131365296);
                                if (viewA3 != null) {
                                    i = 2131365909;
                                    AnimatedRotationImageView animatedRotationImageViewA2 = H5.b.a(view, 2131365909);
                                    if (animatedRotationImageViewA2 != null) {
                                        i = 2131365911;
                                        ImageEditorPreviewContainer imageEditorPreviewContainerA = H5.b.a(view, 2131365911);
                                        if (imageEditorPreviewContainerA != null) {
                                            i = 2131365916;
                                            View viewA4 = H5.b.a(view, 2131365916);
                                            if (viewA4 != null) {
                                                Qp.b bVarA = Qp.b.a(viewA4);
                                                i = 2131366211;
                                                ThemeTextView themeTextViewA = H5.b.a(view, 2131366211);
                                                if (themeTextViewA != null) {
                                                    i = 2131366230;
                                                    View viewA5 = H5.b.a(view, 2131366230);
                                                    if (viewA5 != null) {
                                                        RelativeLayout relativeLayout = (RelativeLayout) view;
                                                        i = 2131366746;
                                                        FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131366746);
                                                        if (frameLayout != null) {
                                                            i = 2131367081;
                                                            StickerView stickerViewA2 = H5.b.a(view, 2131367081);
                                                            if (stickerViewA2 != null) {
                                                                i = 2131367213;
                                                                View viewA6 = H5.b.a(view, 2131367213);
                                                                if (viewA6 != null) {
                                                                    return new C2250l3(relativeLayout, viewA, imageView, animatedRotationImageViewA, constraintLayoutA, stickerViewA, viewA2, viewA3, animatedRotationImageViewA2, imageEditorPreviewContainerA, bVarA, themeTextViewA, viewA5, relativeLayout, frameLayout, stickerViewA2, viewA6);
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

    public static C2250l3 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559392, viewGroup, false);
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
