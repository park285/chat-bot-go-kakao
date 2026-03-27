package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.core.ui.widget.TdCheckBox;
import com.kakao.talk.theme.widget.ThemeTextView;

/* JADX INFO: renamed from: es.c2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChatRoomPickerSelectAllSearchResultItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2088c2 implements H5.a {
    public final ConstraintLayout a;
    public final TdCheckBox b;
    public final ThemeTextView c;

    public C2088c2(ConstraintLayout constraintLayout, TdCheckBox tdCheckBox, ThemeTextView themeTextView) {
        this.a = constraintLayout;
        this.b = tdCheckBox;
        this.c = themeTextView;
    }

    public static C2088c2 a(View view) {
        int i = 2131362686;
        TdCheckBox tdCheckBox = (TdCheckBox) H5.b.a(view, 2131362686);
        if (tdCheckBox != null) {
            i = 2131366411;
            ThemeTextView themeTextViewA = H5.b.a(view, 2131366411);
            if (themeTextViewA != null) {
                return new C2088c2((ConstraintLayout) view, tdCheckBox, themeTextViewA);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2088c2 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559160, viewGroup, false);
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
