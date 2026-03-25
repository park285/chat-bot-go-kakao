package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.kakao.talk.theme.widget.ThemeRelativeLayout;

/* JADX INFO: renamed from: es.k4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FragmentCommerceShopperTabNoWebviewBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2233k4 implements H5.a {
    public final ThemeRelativeLayout a;
    public final TextView b;

    public C2233k4(ThemeRelativeLayout themeRelativeLayout, TextView textView) {
        this.a = themeRelativeLayout;
        this.b = textView;
    }

    public static C2233k4 a(View view) {
        TextView textView = (TextView) H5.b.a(view, 2131366991);
        if (textView != null) {
            return new C2233k4((ThemeRelativeLayout) view, textView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(2131366991)));
    }

    public static C2233k4 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static C2233k4 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559473, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ThemeRelativeLayout getRoot() {
        return this.a;
    }
}
