package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import com.kakao.talk.core.ui.widget.SquircleImageView;
import com.kakao.talk.plusfriend.cardsystem.module.view.TchTextModuleView;
import com.kakao.talk.plusfriend.view.ContentsView;
import com.kakao.talk.widget.ProfileView;

/* JADX INFO: compiled from: PlusPostCommentTemplateItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Bd implements H5.a {
    public final ConstraintLayout a;
    public final Barrier b;
    public final TchTextModuleView c;
    public final ContentsView d;
    public final TchTextModuleView e;
    public final Guideline f;
    public final SquircleImageView g;
    public final ImageView h;
    public final TchTextModuleView i;
    public final ProfileView j;
    public final ConstraintLayout k;
    public final TchTextModuleView l;

    public Bd(ConstraintLayout constraintLayout, Barrier barrier, TchTextModuleView tchTextModuleView, ContentsView contentsView, TchTextModuleView tchTextModuleView2, Guideline guideline, SquircleImageView squircleImageView, ImageView imageView, TchTextModuleView tchTextModuleView3, ProfileView profileView, ConstraintLayout constraintLayout2, TchTextModuleView tchTextModuleView4) {
        this.a = constraintLayout;
        this.b = barrier;
        this.c = tchTextModuleView;
        this.d = contentsView;
        this.e = tchTextModuleView2;
        this.f = guideline;
        this.g = squircleImageView;
        this.h = imageView;
        this.i = tchTextModuleView3;
        this.j = profileView;
        this.k = constraintLayout2;
        this.l = tchTextModuleView4;
    }

    public static Bd a(View view) {
        int i = 2131362187;
        Barrier barrierA = H5.b.a(view, 2131362187);
        if (barrierA != null) {
            i = 2131362254;
            TchTextModuleView tchTextModuleViewA = H5.b.a(view, 2131362254);
            if (tchTextModuleViewA != null) {
                i = 2131363009;
                ContentsView contentsViewA = H5.b.a(view, 2131363009);
                if (contentsViewA != null) {
                    i = 2131363128;
                    TchTextModuleView tchTextModuleViewA2 = H5.b.a(view, 2131363128);
                    if (tchTextModuleViewA2 != null) {
                        i = 2131364085;
                        Guideline guidelineA = H5.b.a(view, 2131364085);
                        if (guidelineA != null) {
                            i = 2131364135;
                            SquircleImageView squircleImageView = (SquircleImageView) H5.b.a(view, 2131364135);
                            if (squircleImageView != null) {
                                i = 2131365338;
                                ImageView imageView = (ImageView) H5.b.a(view, 2131365338);
                                if (imageView != null) {
                                    i = 2131365411;
                                    TchTextModuleView tchTextModuleViewA3 = H5.b.a(view, 2131365411);
                                    if (tchTextModuleViewA3 != null) {
                                        i = 2131365925;
                                        ProfileView profileViewA = H5.b.a(view, 2131365925);
                                        if (profileViewA != null) {
                                            ConstraintLayout constraintLayout = (ConstraintLayout) view;
                                            i = 2131366963;
                                            TchTextModuleView tchTextModuleViewA4 = H5.b.a(view, 2131366963);
                                            if (tchTextModuleViewA4 != null) {
                                                return new Bd(constraintLayout, barrierA, tchTextModuleViewA, contentsViewA, tchTextModuleViewA2, guidelineA, squircleImageView, imageView, tchTextModuleViewA3, profileViewA, constraintLayout, tchTextModuleViewA4);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static Bd c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560787, viewGroup, false);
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
