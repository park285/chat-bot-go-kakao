package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import com.kakao.talk.core.ui.widget.topshadow.TopShadow;

/* JADX INFO: renamed from: es.hd, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PlusHomeStoreHourInfoDialogLayoutBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2189hd implements H5.a {
    public final RelativeLayout a;
    public final RelativeLayout b;
    public final NestedScrollView c;
    public final TopShadow d;
    public final TextView e;

    public C2189hd(RelativeLayout relativeLayout, RelativeLayout relativeLayout2, NestedScrollView nestedScrollView, TopShadow topShadow, TextView textView) {
        this.a = relativeLayout;
        this.b = relativeLayout2;
        this.c = nestedScrollView;
        this.d = topShadow;
        this.e = textView;
    }

    public static C2189hd a(View view) {
        RelativeLayout relativeLayout = (RelativeLayout) view;
        int i = 2131366337;
        NestedScrollView nestedScrollViewA = H5.b.a(view, 2131366337);
        if (nestedScrollViewA != null) {
            i = 2131366507;
            TopShadow topShadow = (TopShadow) H5.b.a(view, 2131366507);
            if (topShadow != null) {
                i = 2131367331;
                TextView textView = (TextView) H5.b.a(view, 2131367331);
                if (textView != null) {
                    return new C2189hd(relativeLayout, relativeLayout, nestedScrollViewA, topShadow, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2189hd c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560763, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.a;
    }
}
