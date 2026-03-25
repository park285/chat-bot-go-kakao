package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.kakao.talk.core.ui.widget.TdRoundButton;
import com.kakao.talk.theme.widget.ThemeLinearLayout;
import com.kakao.talk.theme.widget.ThemeTextView;

/* JADX INFO: renamed from: es.l6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FriendsListDescriptionButtonBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2253l6 implements H5.a {
    public final ThemeLinearLayout a;
    public final TdRoundButton b;
    public final ThemeTextView c;
    public final ThemeTextView d;
    public final We e;

    public C2253l6(ThemeLinearLayout themeLinearLayout, TdRoundButton tdRoundButton, ThemeTextView themeTextView, ThemeTextView themeTextView2, We we) {
        this.a = themeLinearLayout;
        this.b = tdRoundButton;
        this.c = themeTextView;
        this.d = themeTextView2;
        this.e = we;
    }

    public static C2253l6 a(View view) {
        int i = 2131362514;
        TdRoundButton tdRoundButton = (TdRoundButton) H5.b.a(view, 2131362514);
        if (tdRoundButton != null) {
            i = 2131363190;
            ThemeTextView themeTextViewA = H5.b.a(view, 2131363190);
            if (themeTextViewA != null) {
                i = 2131365411;
                ThemeTextView themeTextViewA2 = H5.b.a(view, 2131365411);
                if (themeTextViewA2 != null) {
                    i = 2131366006;
                    View viewA = H5.b.a(view, 2131366006);
                    if (viewA != null) {
                        return new C2253l6((ThemeLinearLayout) view, tdRoundButton, themeTextViewA, themeTextViewA2, We.a(viewA));
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2253l6 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559600, viewGroup, false);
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
