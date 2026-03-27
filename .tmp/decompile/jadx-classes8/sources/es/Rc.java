package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: compiled from: PlusFriendStoreMenuItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Rc implements H5.a {
    public final ConstraintLayout a;
    public final View b;
    public final TextView c;
    public final TextView d;

    public Rc(ConstraintLayout constraintLayout, View view, TextView textView, TextView textView2) {
        this.a = constraintLayout;
        this.b = view;
        this.c = textView;
        this.d = textView2;
    }

    public static Rc a(View view) {
        int i = 2131362615;
        View viewA = H5.b.a(view, 2131362615);
        if (viewA != null) {
            i = 2131365411;
            TextView textView = (TextView) H5.b.a(view, 2131365411);
            if (textView != null) {
                i = 2131365920;
                TextView textView2 = (TextView) H5.b.a(view, 2131365920);
                if (textView2 != null) {
                    return new Rc((ConstraintLayout) view, viewA, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static Rc c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560747, viewGroup, false);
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
