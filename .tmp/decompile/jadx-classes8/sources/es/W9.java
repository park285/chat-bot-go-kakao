package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.activity.chatroom.inputbox.view.ChatInputBoxActionButtonView;

/* JADX INFO: compiled from: MessagePreviewSendButtonBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class W9 implements H5.a {
    public final ConstraintLayout a;
    public final ChatInputBoxActionButtonView b;

    public W9(ConstraintLayout constraintLayout, ChatInputBoxActionButtonView chatInputBoxActionButtonView) {
        this.a = constraintLayout;
        this.b = chatInputBoxActionButtonView;
    }

    public static W9 a(View view) {
        ChatInputBoxActionButtonView chatInputBoxActionButtonViewA = H5.b.a(view, 2131366449);
        if (chatInputBoxActionButtonViewA != null) {
            return new W9((ConstraintLayout) view, chatInputBoxActionButtonViewA);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(2131366449)));
    }

    public static W9 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static W9 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560441, viewGroup, false);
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
