package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.insets.ProtectionLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.kakao.talk.widget.InputBoxWidget;

/* JADX INFO: compiled from: BizpluginLocationSearchBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class M0 implements H5.a {
    public final ProtectionLayout a;
    public final ImageButton b;
    public final RecyclerView c;
    public final TextView d;
    public final InputBoxWidget e;
    public final LinearLayout f;
    public final RecyclerView g;
    public final RecyclerView h;

    public M0(ProtectionLayout protectionLayout, ImageButton imageButton, RecyclerView recyclerView, TextView textView, InputBoxWidget inputBoxWidget, LinearLayout linearLayout, RecyclerView recyclerView2, RecyclerView recyclerView3) {
        this.a = protectionLayout;
        this.b = imageButton;
        this.c = recyclerView;
        this.d = textView;
        this.e = inputBoxWidget;
        this.f = linearLayout;
        this.g = recyclerView2;
        this.h = recyclerView3;
    }

    public static M0 a(View view) {
        int i = 2131362567;
        ImageButton imageButton = (ImageButton) H5.b.a(view, 2131362567);
        if (imageButton != null) {
            i = 2131364142;
            RecyclerView recyclerViewA = H5.b.a(view, 2131364142);
            if (recyclerViewA != null) {
                i = 2131366221;
                TextView textView = (TextView) H5.b.a(view, 2131366221);
                if (textView != null) {
                    i = 2131366359;
                    InputBoxWidget inputBoxWidgetA = H5.b.a(view, 2131366359);
                    if (inputBoxWidgetA != null) {
                        i = 2131366371;
                        LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131366371);
                        if (linearLayout != null) {
                            i = 2131366380;
                            RecyclerView recyclerViewA2 = H5.b.a(view, 2131366380);
                            if (recyclerViewA2 != null) {
                                i = 2131366835;
                                RecyclerView recyclerViewA3 = H5.b.a(view, 2131366835);
                                if (recyclerViewA3 != null) {
                                    return new M0((ProtectionLayout) view, imageButton, recyclerViewA, textView, inputBoxWidgetA, linearLayout, recyclerViewA2, recyclerViewA3);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static M0 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131558574, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ProtectionLayout getRoot() {
        return this.a;
    }
}
