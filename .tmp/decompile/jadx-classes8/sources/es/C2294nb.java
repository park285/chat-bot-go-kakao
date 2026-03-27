package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.theme.widget.ThemeTextView;

/* JADX INFO: renamed from: es.nb, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PickerSheetAddableNonFriendItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2294nb implements H5.a {
    public final ConstraintLayout a;
    public final ThemeTextView b;
    public final We c;
    public final ImageButton d;

    public C2294nb(ConstraintLayout constraintLayout, ThemeTextView themeTextView, We we, ImageButton imageButton) {
        this.a = constraintLayout;
        this.b = themeTextView;
        this.c = we;
        this.d = imageButton;
    }

    public static C2294nb a(View view) {
        int i = 2131365411;
        ThemeTextView themeTextViewA = H5.b.a(view, 2131365411);
        if (themeTextViewA != null) {
            i = 2131366028;
            View viewA = H5.b.a(view, 2131366028);
            if (viewA != null) {
                We weA = We.a(viewA);
                ImageButton imageButton = (ImageButton) H5.b.a(view, 2131366819);
                if (imageButton != null) {
                    return new C2294nb((ConstraintLayout) view, themeTextViewA, weA, imageButton);
                }
                i = 2131366819;
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2294nb c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560617, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.a;
    }
}
