package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.kakao.talk.core.ui.widget.TdSquareButton;

/* JADX INFO: renamed from: es.e5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FriendFeedChipEndOfTimelineViewHolderBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2127e5 implements H5.a {
    public final LinearLayout a;
    public final TdSquareButton b;
    public final TextView c;

    public C2127e5(LinearLayout linearLayout, TdSquareButton tdSquareButton, TextView textView) {
        this.a = linearLayout;
        this.b = tdSquareButton;
        this.c = textView;
    }

    public static C2127e5 a(View view) {
        int i = 2131365426;
        TdSquareButton tdSquareButton = (TdSquareButton) H5.b.a(view, 2131365426);
        if (tdSquareButton != null) {
            i = 2131367154;
            TextView textView = (TextView) H5.b.a(view, 2131367154);
            if (textView != null) {
                return new C2127e5((LinearLayout) view, tdSquareButton, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2127e5 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559533, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.a;
    }
}
