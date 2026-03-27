package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.profile.ui.view.decoration.inticker.InterceptableTouchEventConstraintLayout;

/* JADX INFO: renamed from: es.l7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ItemProfileStickerCongratsBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2254l7 implements H5.a {
    public final ConstraintLayout a;
    public final TextView b;
    public final ConstraintLayout c;
    public final View d;
    public final AppCompatEditText e;
    public final View f;
    public final InterceptableTouchEventConstraintLayout g;

    public C2254l7(ConstraintLayout constraintLayout, TextView textView, ConstraintLayout constraintLayout2, View view, AppCompatEditText appCompatEditText, View view2, InterceptableTouchEventConstraintLayout interceptableTouchEventConstraintLayout) {
        this.a = constraintLayout;
        this.b = textView;
        this.c = constraintLayout2;
        this.d = view;
        this.e = appCompatEditText;
        this.f = view2;
        this.g = interceptableTouchEventConstraintLayout;
    }

    public static C2254l7 a(View view) {
        int i = 2131362463;
        TextView textView = (TextView) H5.b.a(view, 2131362463);
        if (textView != null) {
            i = 2131362995;
            ConstraintLayout constraintLayoutA = H5.b.a(view, 2131362995);
            if (constraintLayoutA != null) {
                i = 2131363262;
                View viewA = H5.b.a(view, 2131363262);
                if (viewA != null) {
                    i = 2131363409;
                    AppCompatEditText appCompatEditTextA = H5.b.a(view, 2131363409);
                    if (appCompatEditTextA != null) {
                        i = 2131366507;
                        View viewA2 = H5.b.a(view, 2131366507);
                        if (viewA2 != null) {
                            i = 2131367162;
                            InterceptableTouchEventConstraintLayout interceptableTouchEventConstraintLayoutA = H5.b.a(view, 2131367162);
                            if (interceptableTouchEventConstraintLayoutA != null) {
                                return new C2254l7((ConstraintLayout) view, textView, constraintLayoutA, viewA, appCompatEditTextA, viewA2, interceptableTouchEventConstraintLayoutA);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2254l7 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560009, viewGroup, false);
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
