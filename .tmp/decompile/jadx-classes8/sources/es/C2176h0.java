package es;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.kakao.talk.activity.chatroom.ConstraintLayoutWithShadow;
import com.kakao.talk.activity.chatroom.input.chatbot.BotModeToggle;

/* JADX INFO: renamed from: es.h0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AiChatBotMentionCommandLayoutBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2176h0 implements H5.a {
    public final ConstraintLayoutWithShadow a;
    public final BotModeToggle b;
    public final RecyclerView c;
    public final View d;

    public C2176h0(ConstraintLayoutWithShadow constraintLayoutWithShadow, BotModeToggle botModeToggle, RecyclerView recyclerView, View view) {
        this.a = constraintLayoutWithShadow;
        this.b = botModeToggle;
        this.c = recyclerView;
        this.d = view;
    }

    public static C2176h0 a(View view) {
        int i = 2131362284;
        BotModeToggle botModeToggleA = H5.b.a(view, 2131362284);
        if (botModeToggleA != null) {
            i = 2131362637;
            RecyclerView recyclerViewA = H5.b.a(view, 2131362637);
            if (recyclerViewA != null) {
                i = 2131363264;
                View viewA = H5.b.a(view, 2131363264);
                if (viewA != null) {
                    return new C2176h0((ConstraintLayoutWithShadow) view, botModeToggleA, recyclerViewA, viewA);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayoutWithShadow getRoot() {
        return this.a;
    }
}
