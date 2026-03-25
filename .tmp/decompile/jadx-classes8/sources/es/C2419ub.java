package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: renamed from: es.ub, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PickerSheetSectionHeaderItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2419ub implements H5.a {
    public final ConstraintLayout a;
    public final FrameLayout b;
    public final TextView c;

    public C2419ub(ConstraintLayout constraintLayout, FrameLayout frameLayout, TextView textView) {
        this.a = constraintLayout;
        this.b = frameLayout;
        this.c = textView;
    }

    public static C2419ub a(View view) {
        int i = 2131364950;
        FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131364950);
        if (frameLayout != null) {
            i = 2131367154;
            TextView textView = (TextView) H5.b.a(view, 2131367154);
            if (textView != null) {
                return new C2419ub((ConstraintLayout) view, frameLayout, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2419ub c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560624, viewGroup, false);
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
