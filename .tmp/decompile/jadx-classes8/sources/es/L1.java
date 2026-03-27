package es;

import android.view.View;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.Barrier;
import com.kakao.talk.activity.chatroom.chatlog.view.holder.WriteStatusNameView;
import com.kakao.talk.theme.widget.ThemeConstraintLayout;

/* JADX INFO: compiled from: ChatRoomItemWriteStatusBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class L1 implements H5.a {
    public final LinearLayout a;
    public final Barrier b;
    public final ThemeConstraintLayout c;
    public final M1 d;
    public final View e;
    public final WriteStatusNameView f;
    public final V0 g;
    public final LinearLayout h;

    public L1(LinearLayout linearLayout, Barrier barrier, ThemeConstraintLayout themeConstraintLayout, M1 m1, View view, WriteStatusNameView writeStatusNameView, V0 v0, LinearLayout linearLayout2) {
        this.a = linearLayout;
        this.b = barrier;
        this.c = themeConstraintLayout;
        this.d = m1;
        this.e = view;
        this.f = writeStatusNameView;
        this.g = v0;
        this.h = linearLayout2;
    }

    public static L1 a(View view) {
        int i = 2131362188;
        Barrier barrierA = H5.b.a(view, 2131362188);
        if (barrierA != null) {
            i = 2131362499;
            ThemeConstraintLayout themeConstraintLayoutA = H5.b.a(view, 2131362499);
            if (themeConstraintLayoutA != null) {
                i = 2131363161;
                View viewA = H5.b.a(view, 2131363161);
                if (viewA != null) {
                    M1 m1A = M1.a(viewA);
                    i = 2131364402;
                    View viewA2 = H5.b.a(view, 2131364402);
                    if (viewA2 != null) {
                        i = 2131365561;
                        WriteStatusNameView writeStatusNameViewA = H5.b.a(view, 2131365561);
                        if (writeStatusNameViewA != null) {
                            i = 2131366031;
                            View viewA3 = H5.b.a(view, 2131366031);
                            if (viewA3 != null) {
                                LinearLayout linearLayout = (LinearLayout) view;
                                return new L1(linearLayout, barrierA, themeConstraintLayoutA, m1A, viewA2, writeStatusNameViewA, V0.a(viewA3), linearLayout);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.a;
    }
}
