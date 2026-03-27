package es;

import android.view.View;
import com.kakao.talk.activity.chatroom.inputbox.view.ChatRoomSharpEditText;

/* JADX INFO: compiled from: ChatroomSharpSearchEditTextBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class A2 implements H5.a {
    public final ChatRoomSharpEditText a;
    public final ChatRoomSharpEditText b;

    public A2(ChatRoomSharpEditText chatRoomSharpEditText, ChatRoomSharpEditText chatRoomSharpEditText2) {
        this.a = chatRoomSharpEditText;
        this.b = chatRoomSharpEditText2;
    }

    public static A2 a(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        ChatRoomSharpEditText chatRoomSharpEditText = (ChatRoomSharpEditText) view;
        return new A2(chatRoomSharpEditText, chatRoomSharpEditText);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ChatRoomSharpEditText getRoot() {
        return this.a;
    }
}
