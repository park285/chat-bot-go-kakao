package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.insets.ProtectionLayout;

/* JADX INFO: compiled from: PlusFriendBottomSlideChatLogStoreNoticeBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Ub implements H5.a {
    public final ProtectionLayout a;
    public final ConstraintLayout b;
    public final TextView c;

    public Ub(ProtectionLayout protectionLayout, ConstraintLayout constraintLayout, TextView textView) {
        this.a = protectionLayout;
        this.b = constraintLayout;
        this.c = textView;
    }

    public static Ub a(View view) {
        int i = 2131362831;
        ConstraintLayout constraintLayoutA = H5.b.a(view, 2131362831);
        if (constraintLayoutA != null) {
            i = 2131363190;
            TextView textView = (TextView) H5.b.a(view, 2131363190);
            if (textView != null) {
                return new Ub((ProtectionLayout) view, constraintLayoutA, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static Ub c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560664, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ProtectionLayout getRoot() {
        return this.a;
    }
}
