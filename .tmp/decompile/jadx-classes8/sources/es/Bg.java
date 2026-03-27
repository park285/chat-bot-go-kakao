package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.kakao.talk.core.ui.widget.TdTextButton;

/* JADX INFO: compiled from: TchRecommendationProfilesTemplateItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Bg implements H5.a {
    public final ConstraintLayout a;
    public final RecyclerView b;
    public final TdTextButton c;
    public final TextView d;

    public Bg(ConstraintLayout constraintLayout, RecyclerView recyclerView, TdTextButton tdTextButton, TextView textView) {
        this.a = constraintLayout;
        this.b = recyclerView;
        this.c = tdTextButton;
        this.d = textView;
    }

    public static Bg a(View view) {
        int i = 2131366298;
        RecyclerView recyclerViewA = H5.b.a(view, 2131366298);
        if (recyclerViewA != null) {
            i = 2131367054;
            TdTextButton tdTextButton = (TdTextButton) H5.b.a(view, 2131367054);
            if (tdTextButton != null) {
                i = 2131367088;
                TextView textView = (TextView) H5.b.a(view, 2131367088);
                if (textView != null) {
                    return new Bg((ConstraintLayout) view, recyclerViewA, tdTextButton, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static Bg c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131561601, viewGroup, false);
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
