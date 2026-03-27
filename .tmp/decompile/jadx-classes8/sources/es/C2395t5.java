package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.material.button.MaterialButton;
import com.kakao.talk.core.ui.widget.SquircleImageView;

/* JADX INFO: renamed from: es.t5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FriendFeedChipSuggestRecommendUserViewHolderBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2395t5 implements H5.a {
    public final FrameLayout a;
    public final MaterialButton b;
    public final FrameLayout c;
    public final FrameLayout d;
    public final TextView e;
    public final ImageView f;
    public final SquircleImageView g;
    public final View h;

    public C2395t5(FrameLayout frameLayout, MaterialButton materialButton, FrameLayout frameLayout2, FrameLayout frameLayout3, TextView textView, ImageView imageView, SquircleImageView squircleImageView, View view) {
        this.a = frameLayout;
        this.b = materialButton;
        this.c = frameLayout2;
        this.d = frameLayout3;
        this.e = textView;
        this.f = imageView;
        this.g = squircleImageView;
        this.h = view;
    }

    public static C2395t5 a(View view) {
        int i = 2131361984;
        MaterialButton materialButtonA = H5.b.a(view, 2131361984);
        if (materialButtonA != null) {
            FrameLayout frameLayout = (FrameLayout) view;
            i = 2131363166;
            FrameLayout frameLayout2 = (FrameLayout) H5.b.a(view, 2131363166);
            if (frameLayout2 != null) {
                i = 2131363260;
                TextView textView = (TextView) H5.b.a(view, 2131363260);
                if (textView != null) {
                    i = 2131364182;
                    ImageView imageView = (ImageView) H5.b.a(view, 2131364182);
                    if (imageView != null) {
                        i = 2131365996;
                        SquircleImageView squircleImageView = (SquircleImageView) H5.b.a(view, 2131365996);
                        if (squircleImageView != null) {
                            i = 2131367672;
                            View viewA = H5.b.a(view, 2131367672);
                            if (viewA != null) {
                                return new C2395t5(frameLayout, materialButtonA, frameLayout, frameLayout2, textView, imageView, squircleImageView, viewA);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2395t5 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559548, viewGroup, false);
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
