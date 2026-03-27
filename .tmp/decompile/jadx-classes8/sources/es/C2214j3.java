package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import androidx.recyclerview.widget.RecyclerView;
import com.kakao.talk.theme.widget.ThemeLinearLayout;

/* JADX INFO: renamed from: es.j3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: EditChatRoomListBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2214j3 implements H5.a {
    public final ThemeLinearLayout a;
    public final LinearLayout b;
    public final ThemeLinearLayout c;
    public final Button d;
    public final Button e;
    public final ProgressBar f;
    public final RecyclerView g;

    public C2214j3(ThemeLinearLayout themeLinearLayout, LinearLayout linearLayout, ThemeLinearLayout themeLinearLayout2, Button button, Button button2, ProgressBar progressBar, RecyclerView recyclerView) {
        this.a = themeLinearLayout;
        this.b = linearLayout;
        this.c = themeLinearLayout2;
        this.d = button;
        this.e = button2;
        this.f = progressBar;
        this.g = recyclerView;
    }

    public static C2214j3 a(View view) {
        int i = 2131362516;
        LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131362516);
        if (linearLayout != null) {
            ThemeLinearLayout themeLinearLayout = (ThemeLinearLayout) view;
            i = 2131364937;
            Button button = (Button) H5.b.a(view, 2131364937);
            if (button != null) {
                i = 2131365190;
                Button button2 = (Button) H5.b.a(view, 2131365190);
                if (button2 != null) {
                    i = 2131366038;
                    ProgressBar progressBar = (ProgressBar) H5.b.a(view, 2131366038);
                    if (progressBar != null) {
                        i = 2131366152;
                        RecyclerView recyclerViewA = H5.b.a(view, 2131366152);
                        if (recyclerViewA != null) {
                            return new C2214j3(themeLinearLayout, linearLayout, themeLinearLayout, button, button2, progressBar, recyclerViewA);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2214j3 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static C2214j3 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559389, viewGroup, false);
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
