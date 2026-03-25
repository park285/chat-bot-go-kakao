package es;

import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.widget.BubbleTextView;

/* JADX INFO: compiled from: ChatRoomItemWriteStatusSpinnerBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class M1 implements H5.a {
    public final ConstraintLayout a;
    public final ImageView b;
    public final BubbleTextView c;

    public M1(ConstraintLayout constraintLayout, ImageView imageView, BubbleTextView bubbleTextView) {
        this.a = constraintLayout;
        this.b = imageView;
        this.c = bubbleTextView;
    }

    public static M1 a(View view) {
        int i = 2131362502;
        ImageView imageView = (ImageView) H5.b.a(view, 2131362502);
        if (imageView != null) {
            i = 2131366972;
            BubbleTextView bubbleTextViewA = H5.b.a(view, 2131366972);
            if (bubbleTextViewA != null) {
                return new M1((ConstraintLayout) view, imageView, bubbleTextViewA);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.a;
    }
}
