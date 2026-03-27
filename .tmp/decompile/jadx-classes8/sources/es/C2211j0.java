package es;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.kakao.talk.activity.chatroom.ConstraintLayoutWithShadow;

/* JADX INFO: renamed from: es.j0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AiChatBotShortcutCommandLayoutBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2211j0 implements H5.a {
    public final ConstraintLayoutWithShadow a;
    public final RecyclerView b;

    public C2211j0(ConstraintLayoutWithShadow constraintLayoutWithShadow, RecyclerView recyclerView) {
        this.a = constraintLayoutWithShadow;
        this.b = recyclerView;
    }

    public static C2211j0 a(View view) {
        RecyclerView recyclerViewA = H5.b.a(view, 2131362894);
        if (recyclerViewA != null) {
            return new C2211j0((ConstraintLayoutWithShadow) view, recyclerViewA);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(2131362894)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayoutWithShadow getRoot() {
        return this.a;
    }
}
