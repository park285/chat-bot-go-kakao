package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.widget.CameraSurfaceView;

/* JADX INFO: renamed from: es.of, reason: case insensitive filesystem */
/* JADX INFO: compiled from: QrScannerFragmentBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2316of implements H5.a {
    public final FrameLayout a;
    public final ImageView b;
    public final TextView c;
    public final ImageView d;
    public final ConstraintLayout e;
    public final CameraSurfaceView f;
    public final FrameLayout g;
    public final TextView h;

    public C2316of(FrameLayout frameLayout, ImageView imageView, TextView textView, ImageView imageView2, ConstraintLayout constraintLayout, CameraSurfaceView cameraSurfaceView, FrameLayout frameLayout2, TextView textView2) {
        this.a = frameLayout;
        this.b = imageView;
        this.c = textView;
        this.d = imageView2;
        this.e = constraintLayout;
        this.f = cameraSurfaceView;
        this.g = frameLayout2;
        this.h = textView2;
    }

    public static C2316of a(View view) {
        int i = 2131362028;
        ImageView imageView = (ImageView) H5.b.a(view, 2131362028);
        if (imageView != null) {
            i = 2131362030;
            TextView textView = (TextView) H5.b.a(view, 2131362030);
            if (textView != null) {
                i = 2131362420;
                ImageView imageView2 = (ImageView) H5.b.a(view, 2131362420);
                if (imageView2 != null) {
                    i = 2131362473;
                    ConstraintLayout constraintLayoutA = H5.b.a(view, 2131362473);
                    if (constraintLayoutA != null) {
                        i = 2131362566;
                        CameraSurfaceView cameraSurfaceViewA = H5.b.a(view, 2131362566);
                        if (cameraSurfaceViewA != null) {
                            i = 2131366320;
                            FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131366320);
                            if (frameLayout != null) {
                                i = 2131367393;
                                TextView textView2 = (TextView) H5.b.a(view, 2131367393);
                                if (textView2 != null) {
                                    return new C2316of((FrameLayout) view, imageView, textView, imageView2, constraintLayoutA, cameraSurfaceViewA, frameLayout, textView2);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2316of c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static C2316of d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560918, viewGroup, false);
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
