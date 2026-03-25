package es;

import android.view.View;
import android.widget.TextView;
import com.kakao.talk.plusfriend.view.TchCouponLayout;

/* JADX INFO: renamed from: es.jc, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PlusFriendDialogCouponLayoutBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2223jc implements H5.a {
    public final TchCouponLayout a;
    public final TextView b;
    public final TextView c;

    public C2223jc(TchCouponLayout tchCouponLayout, TextView textView, TextView textView2) {
        this.a = tchCouponLayout;
        this.b = textView;
        this.c = textView2;
    }

    public static C2223jc a(View view) {
        int i = 2131367847;
        TextView textView = (TextView) H5.b.a(view, 2131367847);
        if (textView != null) {
            i = 2131367848;
            TextView textView2 = (TextView) H5.b.a(view, 2131367848);
            if (textView2 != null) {
                return new C2223jc((TchCouponLayout) view, textView, textView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public TchCouponLayout getRoot() {
        return this.a;
    }
}
