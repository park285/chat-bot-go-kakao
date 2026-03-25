package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.plusfriend.cardsystem.module.view.TchIconModuleView;
import com.kakao.talk.plusfriend.cardsystem.module.view.TchTextModuleView;
import com.kakao.talk.widget.ProfileView;

/* JADX INFO: renamed from: es.vg, reason: case insensitive filesystem */
/* JADX INFO: compiled from: TchProfileBTemplateItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2442vg implements H5.a {
    public final ConstraintLayout a;
    public final ConstraintLayout b;
    public final TchIconModuleView c;
    public final ImageView d;
    public final ProfileView e;
    public final TchTextModuleView f;
    public final TchTextModuleView g;

    public C2442vg(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, TchIconModuleView tchIconModuleView, ImageView imageView, ProfileView profileView, TchTextModuleView tchTextModuleView, TchTextModuleView tchTextModuleView2) {
        this.a = constraintLayout;
        this.b = constraintLayout2;
        this.c = tchIconModuleView;
        this.d = imageView;
        this.e = profileView;
        this.f = tchTextModuleView;
        this.g = tchTextModuleView2;
    }

    public static C2442vg a(View view) {
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        int i = 2131364504;
        TchIconModuleView tchIconModuleViewA = H5.b.a(view, 2131364504);
        if (tchIconModuleViewA != null) {
            i = 2131364563;
            ImageView imageView = (ImageView) H5.b.a(view, 2131364563);
            if (imageView != null) {
                i = 2131366028;
                ProfileView profileViewA = H5.b.a(view, 2131366028);
                if (profileViewA != null) {
                    i = 2131367488;
                    TchTextModuleView tchTextModuleViewA = H5.b.a(view, 2131367488);
                    if (tchTextModuleViewA != null) {
                        i = 2131367504;
                        TchTextModuleView tchTextModuleViewA2 = H5.b.a(view, 2131367504);
                        if (tchTextModuleViewA2 != null) {
                            return new C2442vg(constraintLayout, constraintLayout, tchIconModuleViewA, imageView, profileViewA, tchTextModuleViewA, tchTextModuleViewA2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2442vg c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131561595, viewGroup, false);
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
