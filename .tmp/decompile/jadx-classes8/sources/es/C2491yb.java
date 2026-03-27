package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.core.ui.widget.TdCheckBox;

/* JADX INFO: renamed from: es.yb, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PickerSheetUserItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2491yb implements H5.a {
    public final ConstraintLayout a;
    public final TdCheckBox b;
    public final ConstraintLayout c;
    public final ImageView d;
    public final TextView e;
    public final We f;

    public C2491yb(ConstraintLayout constraintLayout, TdCheckBox tdCheckBox, ConstraintLayout constraintLayout2, ImageView imageView, TextView textView, We we) {
        this.a = constraintLayout;
        this.b = tdCheckBox;
        this.c = constraintLayout2;
        this.d = imageView;
        this.e = textView;
        this.f = we;
    }

    public static C2491yb a(View view) {
        int i = 2131362680;
        TdCheckBox tdCheckBox = (TdCheckBox) H5.b.a(view, 2131362680);
        if (tdCheckBox != null) {
            i = 2131363139;
            ConstraintLayout constraintLayoutA = H5.b.a(view, 2131363139);
            if (constraintLayoutA != null) {
                i = 2131364480;
                ImageView imageView = (ImageView) H5.b.a(view, 2131364480);
                if (imageView != null) {
                    i = 2131365411;
                    TextView textView = (TextView) H5.b.a(view, 2131365411);
                    if (textView != null) {
                        i = 2131366028;
                        View viewA = H5.b.a(view, 2131366028);
                        if (viewA != null) {
                            return new C2491yb((ConstraintLayout) view, tdCheckBox, constraintLayoutA, imageView, textView, We.a(viewA));
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2491yb c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560628, viewGroup, false);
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
