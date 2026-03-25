package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: renamed from: es.s7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ItemProfileStickerPollBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2379s7 implements H5.a {
    public final ConstraintLayout a;
    public final ConstraintLayout b;
    public final ImageView c;
    public final TextView d;
    public final LinearLayout e;
    public final EditText f;
    public final C2397t7 g;
    public final C2397t7 h;
    public final C2397t7 i;
    public final C2397t7 j;
    public final ImageView k;
    public final ImageView l;

    public C2379s7(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ImageView imageView, TextView textView, LinearLayout linearLayout, EditText editText, C2397t7 c2397t7, C2397t7 c2397t72, C2397t7 c2397t73, C2397t7 c2397t74, ImageView imageView2, ImageView imageView3) {
        this.a = constraintLayout;
        this.b = constraintLayout2;
        this.c = imageView;
        this.d = textView;
        this.e = linearLayout;
        this.f = editText;
        this.g = c2397t7;
        this.h = c2397t72;
        this.i = c2397t73;
        this.j = c2397t74;
        this.k = imageView2;
        this.l = imageView3;
    }

    public static C2379s7 a(View view) {
        int i = 2131361975;
        ConstraintLayout constraintLayoutA = H5.b.a(view, 2131361975);
        if (constraintLayoutA != null) {
            i = 2131361987;
            ImageView imageView = (ImageView) H5.b.a(view, 2131361987);
            if (imageView != null) {
                i = 2131361988;
                TextView textView = (TextView) H5.b.a(view, 2131361988);
                if (textView != null) {
                    i = 2131362995;
                    LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131362995);
                    if (linearLayout != null) {
                        i = 2131363408;
                        EditText editText = (EditText) H5.b.a(view, 2131363408);
                        if (editText != null) {
                            i = 2131365863;
                            View viewA = H5.b.a(view, 2131365863);
                            if (viewA != null) {
                                C2397t7 c2397t7A = C2397t7.a(viewA);
                                i = 2131365864;
                                View viewA2 = H5.b.a(view, 2131365864);
                                if (viewA2 != null) {
                                    C2397t7 c2397t7A2 = C2397t7.a(viewA2);
                                    i = 2131365865;
                                    View viewA3 = H5.b.a(view, 2131365865);
                                    if (viewA3 != null) {
                                        C2397t7 c2397t7A3 = C2397t7.a(viewA3);
                                        i = 2131365866;
                                        View viewA4 = H5.b.a(view, 2131365866);
                                        if (viewA4 != null) {
                                            C2397t7 c2397t7A4 = C2397t7.a(viewA4);
                                            i = 2131366158;
                                            ImageView imageView2 = (ImageView) H5.b.a(view, 2131366158);
                                            if (imageView2 != null) {
                                                i = 2131366507;
                                                ImageView imageView3 = (ImageView) H5.b.a(view, 2131366507);
                                                if (imageView3 != null) {
                                                    return new C2379s7((ConstraintLayout) view, constraintLayoutA, imageView, textView, linearLayout, editText, c2397t7A, c2397t7A2, c2397t7A3, c2397t7A4, imageView2, imageView3);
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

    public static C2379s7 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560016, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.a;
    }
}
