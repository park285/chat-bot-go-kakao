package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatSeekBar;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: renamed from: es.p7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ItemProfileStickerEmpathyBarBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2326p7 implements H5.a {
    public final ConstraintLayout a;
    public final ConstraintLayout b;
    public final EditText c;
    public final AppCompatSeekBar d;
    public final ImageView e;

    public C2326p7(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, EditText editText, AppCompatSeekBar appCompatSeekBar, ImageView imageView) {
        this.a = constraintLayout;
        this.b = constraintLayout2;
        this.c = editText;
        this.d = appCompatSeekBar;
        this.e = imageView;
    }

    public static C2326p7 a(View view) {
        int i = 2131362995;
        ConstraintLayout constraintLayoutA = H5.b.a(view, 2131362995);
        if (constraintLayoutA != null) {
            i = 2131363409;
            EditText editText = (EditText) H5.b.a(view, 2131363409);
            if (editText != null) {
                i = 2131366404;
                AppCompatSeekBar appCompatSeekBarA = H5.b.a(view, 2131366404);
                if (appCompatSeekBarA != null) {
                    i = 2131366507;
                    ImageView imageView = (ImageView) H5.b.a(view, 2131366507);
                    if (imageView != null) {
                        return new C2326p7((ConstraintLayout) view, constraintLayoutA, editText, appCompatSeekBarA, imageView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2326p7 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560013, viewGroup, false);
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
