package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.material.card.MaterialCardView;
import com.kakao.talk.core.ui.widget.TdRoundButton;

/* JADX INFO: compiled from: FolderChatEditorRecommendFolderViewHolderBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class E3 implements H5.a {
    public final FrameLayout a;
    public final View b;
    public final TdRoundButton c;
    public final ImageView d;
    public final MaterialCardView e;
    public final TextView f;
    public final FrameLayout g;

    public E3(FrameLayout frameLayout, View view, TdRoundButton tdRoundButton, ImageView imageView, MaterialCardView materialCardView, TextView textView, FrameLayout frameLayout2) {
        this.a = frameLayout;
        this.b = view;
        this.c = tdRoundButton;
        this.d = imageView;
        this.e = materialCardView;
        this.f = textView;
        this.g = frameLayout2;
    }

    public static E3 a(View view) {
        int i = 2131363264;
        View viewA = H5.b.a(view, 2131363264);
        if (viewA != null) {
            i = 2131363925;
            TdRoundButton tdRoundButton = (TdRoundButton) H5.b.a(view, 2131363925);
            if (tdRoundButton != null) {
                i = 2131363926;
                ImageView imageView = (ImageView) H5.b.a(view, 2131363926);
                if (imageView != null) {
                    i = 2131363927;
                    MaterialCardView materialCardViewA = H5.b.a(view, 2131363927);
                    if (materialCardViewA != null) {
                        i = 2131363928;
                        TextView textView = (TextView) H5.b.a(view, 2131363928);
                        if (textView != null) {
                            FrameLayout frameLayout = (FrameLayout) view;
                            return new E3(frameLayout, viewA, tdRoundButton, imageView, materialCardViewA, textView, frameLayout);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static E3 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559435, viewGroup, false);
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
