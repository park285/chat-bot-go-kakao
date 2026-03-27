package es;

import android.view.View;
import android.widget.LinearLayout;
import com.kakao.talk.activity.chatroom.chatlog.view.BubbleCircleDownloadView;

/* JADX INFO: compiled from: ChatRoomItemElementImageNoThumbnailBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class E1 implements H5.a {
    public final LinearLayout a;
    public final BubbleCircleDownloadView b;

    public E1(LinearLayout linearLayout, BubbleCircleDownloadView bubbleCircleDownloadView) {
        this.a = linearLayout;
        this.b = bubbleCircleDownloadView;
    }

    public static E1 a(View view) {
        BubbleCircleDownloadView bubbleCircleDownloadViewA = H5.b.a(view, 2131362828);
        if (bubbleCircleDownloadViewA != null) {
            return new E1((LinearLayout) view, bubbleCircleDownloadViewA);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(2131362828)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.a;
    }
}
