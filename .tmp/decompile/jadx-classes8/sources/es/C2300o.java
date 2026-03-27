package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import com.kakao.talk.core.ui.widget.TdTextField;

/* JADX INFO: renamed from: es.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ActivityFriendInformationBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2300o implements H5.a {
    public final ScrollView a;
    public final TdTextField b;
    public final LinearLayout c;
    public final TdTextField d;

    public C2300o(ScrollView scrollView, TdTextField tdTextField, LinearLayout linearLayout, TdTextField tdTextField2) {
        this.a = scrollView;
        this.b = tdTextField;
        this.c = linearLayout;
        this.d = tdTextField2;
    }

    public static C2300o a(View view) {
        int i = 2131363371;
        TdTextField tdTextField = (TdTextField) H5.b.a(view, 2131363371);
        if (tdTextField != null) {
            i = 2131363974;
            LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131363974);
            if (linearLayout != null) {
                i = 2131364436;
                TdTextField tdTextField2 = (TdTextField) H5.b.a(view, 2131364436);
                if (tdTextField2 != null) {
                    return new C2300o((ScrollView) view, tdTextField, linearLayout, tdTextField2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2300o c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static C2300o d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131558460, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ScrollView getRoot() {
        return this.a;
    }
}
