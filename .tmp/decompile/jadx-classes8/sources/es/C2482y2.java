package es;

import android.view.View;
import com.kakao.talk.activity.chatroom.inputbox.view.ChatRoomEditText;

/* JADX INFO: renamed from: es.y2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChatroomMessageEditTextBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2482y2 implements H5.a {
    public final ChatRoomEditText a;
    public final ChatRoomEditText b;

    public C2482y2(ChatRoomEditText chatRoomEditText, ChatRoomEditText chatRoomEditText2) {
        this.a = chatRoomEditText;
        this.b = chatRoomEditText2;
    }

    public static C2482y2 a(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        ChatRoomEditText chatRoomEditText = (ChatRoomEditText) view;
        return new C2482y2(chatRoomEditText, chatRoomEditText);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ChatRoomEditText getRoot() {
        return this.a;
    }
}
