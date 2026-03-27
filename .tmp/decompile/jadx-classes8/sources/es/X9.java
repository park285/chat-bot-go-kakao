package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentContainerView;
import com.kakao.talk.activity.chatroom.input.modality.widget.ModalityForceTouchInterceptLayout;
import com.kakao.talk.activity.chatroom.input.modality.widget.ModalityTouchMediatorLayout;

/* JADX INFO: compiled from: ModalityPanelLayoutBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class X9 implements H5.a {
    public final View a;
    public final FrameLayout b;
    public final ConstraintLayout c;
    public final ModalityForceTouchInterceptLayout d;
    public final ModalityTouchMediatorLayout e;
    public final FragmentContainerView f;
    public final AppCompatImageView g;

    public X9(View view, FrameLayout frameLayout, ConstraintLayout constraintLayout, ModalityForceTouchInterceptLayout modalityForceTouchInterceptLayout, ModalityTouchMediatorLayout modalityTouchMediatorLayout, FragmentContainerView fragmentContainerView, AppCompatImageView appCompatImageView) {
        this.a = view;
        this.b = frameLayout;
        this.c = constraintLayout;
        this.d = modalityForceTouchInterceptLayout;
        this.e = modalityTouchMediatorLayout;
        this.f = fragmentContainerView;
        this.g = appCompatImageView;
    }

    public static X9 a(View view) {
        int i = 2131362158;
        FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131362158);
        if (frameLayout != null) {
            i = 2131362325;
            ConstraintLayout constraintLayoutA = H5.b.a(view, 2131362325);
            if (constraintLayoutA != null) {
                i = 2131363110;
                ModalityForceTouchInterceptLayout modalityForceTouchInterceptLayoutA = H5.b.a(view, 2131363110);
                if (modalityForceTouchInterceptLayoutA != null) {
                    i = 2131365305;
                    ModalityTouchMediatorLayout modalityTouchMediatorLayoutA = H5.b.a(view, 2131365305);
                    if (modalityTouchMediatorLayoutA != null) {
                        i = 2131365676;
                        FragmentContainerView fragmentContainerViewA = H5.b.a(view, 2131365676);
                        if (fragmentContainerViewA != null) {
                            i = 2131367239;
                            AppCompatImageView appCompatImageViewA = H5.b.a(view, 2131367239);
                            if (appCompatImageViewA != null) {
                                return new X9(view, frameLayout, constraintLayoutA, modalityForceTouchInterceptLayoutA, modalityTouchMediatorLayoutA, fragmentContainerViewA, appCompatImageViewA);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static X9 b(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(2131560442, viewGroup);
        return a(viewGroup);
    }

    public View getRoot() {
        return this.a;
    }
}
