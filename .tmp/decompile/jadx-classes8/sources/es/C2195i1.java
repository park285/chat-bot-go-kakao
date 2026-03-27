package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.core.ui.widget.TdTextButton;

/* JADX INFO: renamed from: es.i1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChatBotListServiceInfoBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2195i1 implements H5.a {
    public final ConstraintLayout a;
    public final View b;
    public final TdTextButton c;
    public final TdTextButton d;

    public C2195i1(ConstraintLayout constraintLayout, View view, TdTextButton tdTextButton, TdTextButton tdTextButton2) {
        this.a = constraintLayout;
        this.b = view;
        this.c = tdTextButton;
        this.d = tdTextButton2;
    }

    public static C2195i1 a(View view) {
        int i = 2131363265;
        View viewA = H5.b.a(view, 2131363265);
        if (viewA != null) {
            i = 2131365687;
            TdTextButton tdTextButton = (TdTextButton) H5.b.a(view, 2131365687);
            if (tdTextButton != null) {
                i = 2131366479;
                TdTextButton tdTextButton2 = (TdTextButton) H5.b.a(view, 2131366479);
                if (tdTextButton2 != null) {
                    return new C2195i1((ConstraintLayout) view, viewA, tdTextButton, tdTextButton2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2195i1 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131558818, viewGroup, false);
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
