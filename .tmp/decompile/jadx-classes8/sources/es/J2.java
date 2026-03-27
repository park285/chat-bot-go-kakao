package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.kakao.talk.widget.EditTextForDialog;

/* JADX INFO: compiled from: CountryCodesBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class J2 implements H5.a {
    public final LinearLayout a;
    public final RecyclerView b;
    public final LinearLayout c;
    public final EditTextForDialog d;

    public J2(LinearLayout linearLayout, RecyclerView recyclerView, LinearLayout linearLayout2, EditTextForDialog editTextForDialog) {
        this.a = linearLayout;
        this.b = recyclerView;
        this.c = linearLayout2;
        this.d = editTextForDialog;
    }

    public static J2 a(View view) {
        int i = 2131363520;
        RecyclerView recyclerViewA = H5.b.a(view, 2131363520);
        if (recyclerViewA != null) {
            LinearLayout linearLayout = (LinearLayout) view;
            EditTextForDialog editTextForDialogA = H5.b.a(view, 2131366388);
            if (editTextForDialogA != null) {
                return new J2(linearLayout, recyclerViewA, linearLayout, editTextForDialogA);
            }
            i = 2131366388;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static J2 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static J2 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559308, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.a;
    }
}
