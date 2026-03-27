package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.google.android.material.imageview.ShapeableImageView;
import com.kakao.talk.widget.SearchWidget;

/* JADX INFO: compiled from: CommonSearchWidgetBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class E2 implements H5.a {
    public final RelativeLayout a;
    public final SearchWidget b;
    public final RelativeLayout c;
    public final ShapeableImageView d;

    public E2(RelativeLayout relativeLayout, SearchWidget searchWidget, RelativeLayout relativeLayout2, ShapeableImageView shapeableImageView) {
        this.a = relativeLayout;
        this.b = searchWidget;
        this.c = relativeLayout2;
        this.d = shapeableImageView;
    }

    public static E2 a(View view) {
        int i = 2131366348;
        SearchWidget searchWidgetA = H5.b.a(view, 2131366348);
        if (searchWidgetA != null) {
            RelativeLayout relativeLayout = (RelativeLayout) view;
            ShapeableImageView shapeableImageViewA = H5.b.a(view, 2131367650);
            if (shapeableImageViewA != null) {
                return new E2(relativeLayout, searchWidgetA, relativeLayout, shapeableImageViewA);
            }
            i = 2131367650;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static E2 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559284, viewGroup, false);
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
