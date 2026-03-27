package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.kakao.talk.plusfriend.view.AspectRatioRecyclingImageView;
import com.kakao.talk.widget.RoundedFrameLayout;

/* JADX INFO: compiled from: ChatRoomItemElementPlusLeverageCatalogItemContentBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class H1 implements H5.a {
    public final LinearLayout a;
    public final TextView b;
    public final AspectRatioRecyclingImageView c;
    public final RoundedFrameLayout d;
    public final TextView e;

    public H1(LinearLayout linearLayout, TextView textView, AspectRatioRecyclingImageView aspectRatioRecyclingImageView, RoundedFrameLayout roundedFrameLayout, TextView textView2) {
        this.a = linearLayout;
        this.b = textView;
        this.c = aspectRatioRecyclingImageView;
        this.d = roundedFrameLayout;
        this.e = textView2;
    }

    public static H1 a(View view) {
        int i = 2131363190;
        TextView textView = (TextView) H5.b.a(view, 2131363190);
        if (textView != null) {
            i = 2131367124;
            AspectRatioRecyclingImageView aspectRatioRecyclingImageViewA = H5.b.a(view, 2131367124);
            if (aspectRatioRecyclingImageViewA != null) {
                i = 2131367139;
                RoundedFrameLayout roundedFrameLayoutA = H5.b.a(view, 2131367139);
                if (roundedFrameLayoutA != null) {
                    i = 2131367154;
                    TextView textView2 = (TextView) H5.b.a(view, 2131367154);
                    if (textView2 != null) {
                        return new H1((LinearLayout) view, textView, aspectRatioRecyclingImageViewA, roundedFrameLayoutA, textView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static H1 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131558920, viewGroup, false);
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
