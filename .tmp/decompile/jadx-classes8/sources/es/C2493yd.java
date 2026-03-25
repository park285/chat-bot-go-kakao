package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.plusfriend.cardsystem.module.view.TchImageModuleView;
import com.kakao.talk.plusfriend.cardsystem.module.view.TchTextModuleView;
import com.kakao.talk.widget.RoundedFrameLayout;

/* JADX INFO: renamed from: es.yd, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PlusPostBTemplateItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2493yd implements H5.a {
    public final ConstraintLayout a;
    public final TchImageModuleView b;
    public final ImageView c;
    public final RoundedFrameLayout d;
    public final TchTextModuleView e;
    public final TextView f;
    public final TchTextModuleView g;

    public C2493yd(ConstraintLayout constraintLayout, TchImageModuleView tchImageModuleView, ImageView imageView, RoundedFrameLayout roundedFrameLayout, TchTextModuleView tchTextModuleView, TextView textView, TchTextModuleView tchTextModuleView2) {
        this.a = constraintLayout;
        this.b = tchImageModuleView;
        this.c = imageView;
        this.d = roundedFrameLayout;
        this.e = tchTextModuleView;
        this.f = textView;
        this.g = tchTextModuleView2;
    }

    public static C2493yd a(View view) {
        int i = 2131364230;
        TchImageModuleView tchImageModuleViewA = H5.b.a(view, 2131364230);
        if (tchImageModuleViewA != null) {
            i = 2131364510;
            ImageView imageView = (ImageView) H5.b.a(view, 2131364510);
            if (imageView != null) {
                i = 2131364829;
                RoundedFrameLayout roundedFrameLayoutA = H5.b.a(view, 2131364829);
                if (roundedFrameLayoutA != null) {
                    i = 2131367364;
                    TchTextModuleView tchTextModuleViewA = H5.b.a(view, 2131367364);
                    if (tchTextModuleViewA != null) {
                        i = 2131367503;
                        TextView textView = (TextView) H5.b.a(view, 2131367503);
                        if (textView != null) {
                            i = 2131367504;
                            TchTextModuleView tchTextModuleViewA2 = H5.b.a(view, 2131367504);
                            if (tchTextModuleViewA2 != null) {
                                return new C2493yd((ConstraintLayout) view, tchImageModuleViewA, imageView, roundedFrameLayoutA, tchTextModuleViewA, textView, tchTextModuleViewA2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2493yd c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560784, viewGroup, false);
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
