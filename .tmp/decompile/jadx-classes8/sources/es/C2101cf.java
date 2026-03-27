package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: renamed from: es.cf, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ProfileSearchSettingsKeywordItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2101cf implements H5.a {
    public final ConstraintLayout a;
    public final TextView b;
    public final ImageButton c;

    public C2101cf(ConstraintLayout constraintLayout, TextView textView, ImageButton imageButton) {
        this.a = constraintLayout;
        this.b = textView;
        this.c = imageButton;
    }

    public static C2101cf a(View view) {
        int i = 2131364671;
        TextView textView = (TextView) H5.b.a(view, 2131364671);
        if (textView != null) {
            i = 2131366182;
            ImageButton imageButton = (ImageButton) H5.b.a(view, 2131366182);
            if (imageButton != null) {
                return new C2101cf((ConstraintLayout) view, textView, imageButton);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2101cf c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560896, viewGroup, false);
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
