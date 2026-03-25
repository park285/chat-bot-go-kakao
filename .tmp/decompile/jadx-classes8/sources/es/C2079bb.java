package es;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.friendv2.screen.maintab.widget.SectionExpandableButton;

/* JADX INFO: renamed from: es.bb, reason: case insensitive filesystem */
/* JADX INFO: compiled from: OpenChatLoadMoreItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2079bb implements H5.a {
    public final ConstraintLayout a;
    public final SectionExpandableButton b;
    public final View c;
    public final View d;

    public C2079bb(ConstraintLayout constraintLayout, SectionExpandableButton sectionExpandableButton, View view, View view2) {
        this.a = constraintLayout;
        this.b = sectionExpandableButton;
        this.c = view;
        this.d = view2;
    }

    public static C2079bb a(View view) {
        int i = 2131362439;
        SectionExpandableButton sectionExpandableButtonA = H5.b.a(view, 2131362439);
        if (sectionExpandableButtonA != null) {
            i = 2131363276;
            View viewA = H5.b.a(view, 2131363276);
            if (viewA != null) {
                i = 2131363280;
                View viewA2 = H5.b.a(view, 2131363280);
                if (viewA2 != null) {
                    return new C2079bb((ConstraintLayout) view, sectionExpandableButtonA, viewA, viewA2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.a;
    }
}
