package es;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: renamed from: es.n2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChatSideCloneRoomDialogItemLayoutBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2285n2 implements H5.a {
    public final ConstraintLayout a;
    public final ConstraintLayout b;
    public final TextView c;
    public final ImageView d;
    public final TextView e;

    public C2285n2(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, TextView textView, ImageView imageView, TextView textView2) {
        this.a = constraintLayout;
        this.b = constraintLayout2;
        this.c = textView;
        this.d = imageView;
        this.e = textView2;
    }

    public static C2285n2 a(View view) {
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        int i = 2131363190;
        TextView textView = (TextView) H5.b.a(view, 2131363190);
        if (textView != null) {
            i = 2131364182;
            ImageView imageView = (ImageView) H5.b.a(view, 2131364182);
            if (imageView != null) {
                i = 2131367154;
                TextView textView2 = (TextView) H5.b.a(view, 2131367154);
                if (textView2 != null) {
                    return new C2285n2(constraintLayout, constraintLayout, textView, imageView, textView2);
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
