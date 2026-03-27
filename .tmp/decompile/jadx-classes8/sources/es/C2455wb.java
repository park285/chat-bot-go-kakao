package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.widget.ProfileView;

/* JADX INFO: renamed from: es.wb, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PickerSheetTopSelectedItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2455wb implements H5.a {
    public final ConstraintLayout a;
    public final TextView b;
    public final ProfileView c;

    public C2455wb(ConstraintLayout constraintLayout, TextView textView, ProfileView profileView) {
        this.a = constraintLayout;
        this.b = textView;
        this.c = profileView;
    }

    public static C2455wb a(View view) {
        int i = 2131365416;
        TextView textView = (TextView) H5.b.a(view, 2131365416);
        if (textView != null) {
            i = 2131366028;
            ProfileView profileViewA = H5.b.a(view, 2131366028);
            if (profileViewA != null) {
                return new C2455wb((ConstraintLayout) view, textView, profileViewA);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2455wb c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560626, viewGroup, false);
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
