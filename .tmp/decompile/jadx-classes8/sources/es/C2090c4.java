package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: renamed from: es.c4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FragmentChatBotServiceInformationBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2090c4 implements H5.a {
    public final ConstraintLayout a;
    public final TextView b;
    public final RecyclerView c;

    public C2090c4(ConstraintLayout constraintLayout, TextView textView, RecyclerView recyclerView) {
        this.a = constraintLayout;
        this.b = textView;
        this.c = recyclerView;
    }

    public static C2090c4 a(View view) {
        int i = 2131366481;
        TextView textView = (TextView) H5.b.a(view, 2131366481);
        if (textView != null) {
            i = 2131366482;
            RecyclerView recyclerViewA = H5.b.a(view, 2131366482);
            if (recyclerViewA != null) {
                return new C2090c4((ConstraintLayout) view, textView, recyclerViewA);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2090c4 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static C2090c4 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559465, viewGroup, false);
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
