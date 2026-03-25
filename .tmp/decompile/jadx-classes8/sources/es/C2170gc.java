package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

/* JADX INFO: renamed from: es.gc, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PlusFriendCouponTryBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2170gc implements H5.a {
    public final LinearLayout a;
    public final Button b;
    public final C2152fc c;
    public final ImageView d;
    public final TextView e;

    public C2170gc(LinearLayout linearLayout, Button button, C2152fc c2152fc, ImageView imageView, TextView textView) {
        this.a = linearLayout;
        this.b = button;
        this.c = c2152fc;
        this.d = imageView;
        this.e = textView;
    }

    public static C2170gc a(View view) {
        int i = 2131362397;
        Button button = (Button) H5.b.a(view, 2131362397);
        if (button != null) {
            i = 2131363039;
            View viewA = H5.b.a(view, 2131363039);
            if (viewA != null) {
                C2152fc c2152fcA = C2152fc.a(viewA);
                i = 2131364266;
                ImageView imageView = (ImageView) H5.b.a(view, 2131364266);
                if (imageView != null) {
                    i = 2131367543;
                    TextView textView = (TextView) H5.b.a(view, 2131367543);
                    if (textView != null) {
                        return new C2170gc((LinearLayout) view, button, c2152fcA, imageView, textView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2170gc c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560687, viewGroup, false);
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
