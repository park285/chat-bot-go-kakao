package es;

import android.view.View;
import com.kakao.talk.widget.BubbleTextView;

/* JADX INFO: compiled from: ChatRoomItemElementTextNonlinkBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class I1 implements H5.a {
    public final BubbleTextView a;

    public I1(BubbleTextView bubbleTextView) {
        this.a = bubbleTextView;
    }

    public static I1 a(View view) {
        if (view != null) {
            return new I1((BubbleTextView) view);
        }
        throw new NullPointerException("rootView");
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public BubbleTextView getRoot() {
        return this.a;
    }
}
