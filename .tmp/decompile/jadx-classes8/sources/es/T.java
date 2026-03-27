package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.kakao.talk.core.ui.widget.topshadow.TopShadow;
import com.kakao.talk.theme.widget.ThemeLinearLayout;

/* JADX INFO: compiled from: ActivitySilentChatroomEditorBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class T implements H5.a {
    public final ThemeLinearLayout a;
    public final LinearLayout b;
    public final ThemeLinearLayout c;
    public final Button d;
    public final Button e;
    public final Button f;
    public final ConstraintLayout g;
    public final RecyclerView h;
    public final TopShadow i;

    public T(ThemeLinearLayout themeLinearLayout, LinearLayout linearLayout, ThemeLinearLayout themeLinearLayout2, Button button, Button button2, Button button3, ConstraintLayout constraintLayout, RecyclerView recyclerView, TopShadow topShadow) {
        this.a = themeLinearLayout;
        this.b = linearLayout;
        this.c = themeLinearLayout2;
        this.d = button;
        this.e = button2;
        this.f = button3;
        this.g = constraintLayout;
        this.h = recyclerView;
        this.i = topShadow;
    }

    public static T a(View view) {
        int i = 2131362516;
        LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131362516);
        if (linearLayout != null) {
            ThemeLinearLayout themeLinearLayout = (ThemeLinearLayout) view;
            i = 2131364938;
            Button button = (Button) H5.b.a(view, 2131364938);
            if (button != null) {
                i = 2131364939;
                Button button2 = (Button) H5.b.a(view, 2131364939);
                if (button2 != null) {
                    i = 2131366134;
                    Button button3 = (Button) H5.b.a(view, 2131366134);
                    if (button3 != null) {
                        i = 2131366151;
                        ConstraintLayout constraintLayoutA = H5.b.a(view, 2131366151);
                        if (constraintLayoutA != null) {
                            i = 2131366152;
                            RecyclerView recyclerViewA = H5.b.a(view, 2131366152);
                            if (recyclerViewA != null) {
                                i = 2131367240;
                                TopShadow topShadow = (TopShadow) H5.b.a(view, 2131367240);
                                if (topShadow != null) {
                                    return new T(themeLinearLayout, linearLayout, themeLinearLayout, button, button2, button3, constraintLayoutA, recyclerViewA, topShadow);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static T c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static T d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131558499, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ThemeLinearLayout getRoot() {
        return this.a;
    }
}
