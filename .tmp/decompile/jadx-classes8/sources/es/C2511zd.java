package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.plusfriend.cardsystem.module.view.TchTextModuleView;
import com.kakao.talk.widget.ProfileView;

/* JADX INFO: renamed from: es.zd, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PlusPostCommentBottomTemplateItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2511zd implements H5.a {
    public final ConstraintLayout a;
    public final TchTextModuleView b;
    public final ProfileView c;
    public final View d;

    public C2511zd(ConstraintLayout constraintLayout, TchTextModuleView tchTextModuleView, ProfileView profileView, View view) {
        this.a = constraintLayout;
        this.b = tchTextModuleView;
        this.c = profileView;
        this.d = view;
    }

    public static C2511zd a(View view) {
        int i = 2131363190;
        TchTextModuleView tchTextModuleViewA = H5.b.a(view, 2131363190);
        if (tchTextModuleViewA != null) {
            i = 2131365925;
            ProfileView profileViewA = H5.b.a(view, 2131365925);
            if (profileViewA != null) {
                i = 2131367237;
                View viewA = H5.b.a(view, 2131367237);
                if (viewA != null) {
                    return new C2511zd((ConstraintLayout) view, tchTextModuleViewA, profileViewA, viewA);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2511zd c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560785, viewGroup, false);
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
