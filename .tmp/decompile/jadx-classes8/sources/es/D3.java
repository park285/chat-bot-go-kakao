package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.material.card.MaterialCardView;
import com.kakao.talk.core.ui.widget.TdRoundButton;

/* JADX INFO: compiled from: FolderChatEditorFolderViewHolderBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class D3 implements H5.a {
    public final FrameLayout a;
    public final TextView b;
    public final View c;
    public final View d;
    public final ImageView e;
    public final MaterialCardView f;
    public final TextView g;
    public final TdRoundButton h;
    public final ImageButton i;
    public final FrameLayout j;
    public final FrameLayout k;

    public D3(FrameLayout frameLayout, TextView textView, View view, View view2, ImageView imageView, MaterialCardView materialCardView, TextView textView2, TdRoundButton tdRoundButton, ImageButton imageButton, FrameLayout frameLayout2, FrameLayout frameLayout3) {
        this.a = frameLayout;
        this.b = textView;
        this.c = view;
        this.d = view2;
        this.e = imageView;
        this.f = materialCardView;
        this.g = textView2;
        this.h = tdRoundButton;
        this.i = imageButton;
        this.j = frameLayout2;
        this.k = frameLayout3;
    }

    public static D3 a(View view) {
        int i = 2131362653;
        TextView textView = (TextView) H5.b.a(view, 2131362653);
        if (textView != null) {
            i = 2131363264;
            View viewA = H5.b.a(view, 2131363264);
            if (viewA != null) {
                i = 2131363918;
                View viewA2 = H5.b.a(view, 2131363918);
                if (viewA2 != null) {
                    i = 2131363926;
                    ImageView imageView = (ImageView) H5.b.a(view, 2131363926);
                    if (imageView != null) {
                        i = 2131363927;
                        MaterialCardView materialCardViewA = H5.b.a(view, 2131363927);
                        if (materialCardViewA != null) {
                            i = 2131363928;
                            TextView textView2 = (TextView) H5.b.a(view, 2131363928);
                            if (textView2 != null) {
                                i = 2131363930;
                                TdRoundButton tdRoundButton = (TdRoundButton) H5.b.a(view, 2131363930);
                                if (tdRoundButton != null) {
                                    i = 2131364102;
                                    ImageButton imageButton = (ImageButton) H5.b.a(view, 2131364102);
                                    if (imageButton != null) {
                                        i = 2131364103;
                                        FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131364103);
                                        if (frameLayout != null) {
                                            FrameLayout frameLayout2 = (FrameLayout) view;
                                            return new D3(frameLayout2, textView, viewA, viewA2, imageView, materialCardViewA, textView2, tdRoundButton, imageButton, frameLayout, frameLayout2);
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

    public static D3 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559434, viewGroup, false);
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
