package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: renamed from: es.s9, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LinkifyMultiEffectLayoutBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2381s9 implements H5.a {
    public final ConstraintLayout a;
    public final RecyclerView b;
    public final RelativeLayout c;
    public final TextView d;

    public C2381s9(ConstraintLayout constraintLayout, RecyclerView recyclerView, RelativeLayout relativeLayout, TextView textView) {
        this.a = constraintLayout;
        this.b = recyclerView;
        this.c = relativeLayout;
        this.d = textView;
    }

    public static C2381s9 a(View view) {
        int i = 2131366152;
        RecyclerView recyclerViewA = H5.b.a(view, 2131366152);
        if (recyclerViewA != null) {
            i = 2131367016;
            RelativeLayout relativeLayout = (RelativeLayout) H5.b.a(view, 2131367016);
            if (relativeLayout != null) {
                i = 2131367270;
                TextView textView = (TextView) H5.b.a(view, 2131367270);
                if (textView != null) {
                    return new C2381s9((ConstraintLayout) view, recyclerViewA, relativeLayout, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2381s9 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static C2381s9 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560375, viewGroup, false);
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
