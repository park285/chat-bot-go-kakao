package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.kakao.talk.core.ui.widget.TdChip;
import com.kakao.talk.widget.MemberSearchInputBoxWidget;

/* JADX INFO: renamed from: es.f3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DrawerLocalSearchLayoutHeaderBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2143f3 implements H5.a {
    public final LinearLayout a;
    public final MemberSearchInputBoxWidget b;
    public final TdChip c;

    public C2143f3(LinearLayout linearLayout, MemberSearchInputBoxWidget memberSearchInputBoxWidget, TdChip tdChip) {
        this.a = linearLayout;
        this.b = memberSearchInputBoxWidget;
        this.c = tdChip;
    }

    public static C2143f3 a(View view) {
        int i = 2131363403;
        MemberSearchInputBoxWidget memberSearchInputBoxWidgetA = H5.b.a(view, 2131363403);
        if (memberSearchInputBoxWidgetA != null) {
            i = 2131366940;
            TdChip tdChip = (TdChip) H5.b.a(view, 2131366940);
            if (tdChip != null) {
                return new C2143f3((LinearLayout) view, memberSearchInputBoxWidgetA, tdChip);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2143f3 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559385, viewGroup, false);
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
