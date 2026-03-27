package es;

import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: renamed from: es.fc, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PlusFriendCouponInfoLayoutBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2152fc implements H5.a {
    public final ConstraintLayout a;
    public final ConstraintLayout b;
    public final TextView c;
    public final TextView d;
    public final TextView e;

    public C2152fc(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, TextView textView, TextView textView2, TextView textView3) {
        this.a = constraintLayout;
        this.b = constraintLayout2;
        this.c = textView;
        this.d = textView2;
        this.e = textView3;
    }

    public static C2152fc a(View view) {
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        int i = 2131367545;
        TextView textView = (TextView) H5.b.a(view, 2131367545);
        if (textView != null) {
            i = 2131367581;
            TextView textView2 = (TextView) H5.b.a(view, 2131367581);
            if (textView2 != null) {
                i = 2131367592;
                TextView textView3 = (TextView) H5.b.a(view, 2131367592);
                if (textView3 != null) {
                    return new C2152fc(constraintLayout, constraintLayout, textView, textView2, textView3);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.a;
    }
}
