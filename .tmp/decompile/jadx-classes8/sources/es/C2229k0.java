package es;

import android.view.View;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: renamed from: es.k0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AiSummaryBoostingChatRoomItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2229k0 implements H5.a {
    public final ConstraintLayout a;
    public final ImageButton b;
    public final ConstraintLayout c;
    public final ImageView d;
    public final TextView e;

    public C2229k0(ConstraintLayout constraintLayout, ImageButton imageButton, ConstraintLayout constraintLayout2, ImageView imageView, TextView textView) {
        this.a = constraintLayout;
        this.b = imageButton;
        this.c = constraintLayout2;
        this.d = imageView;
        this.e = textView;
    }

    public static C2229k0 a(View view) {
        int i = 2131362278;
        ImageButton imageButton = (ImageButton) H5.b.a(view, 2131362278);
        if (imageButton != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) view;
            i = 2131362280;
            ImageView imageView = (ImageView) H5.b.a(view, 2131362280);
            if (imageView != null) {
                i = 2131362281;
                TextView textView = (TextView) H5.b.a(view, 2131362281);
                if (textView != null) {
                    return new C2229k0(constraintLayout, imageButton, constraintLayout, imageView, textView);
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
