package es;

import android.view.View;
import android.widget.TextView;
import com.kakao.talk.activity.chatroom.ConstraintLayoutWithShadow;

/* JADX INFO: compiled from: ChatRoomNotificationOffButtonBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class X1 implements H5.a {
    public final ConstraintLayoutWithShadow a;
    public final TextView b;

    public X1(ConstraintLayoutWithShadow constraintLayoutWithShadow, TextView textView) {
        this.a = constraintLayoutWithShadow;
        this.b = textView;
    }

    public static X1 a(View view) {
        TextView textView = (TextView) H5.b.a(view, 2131366972);
        if (textView != null) {
            return new X1((ConstraintLayoutWithShadow) view, textView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(2131366972)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayoutWithShadow getRoot() {
        return this.a;
    }
}
