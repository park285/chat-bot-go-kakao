package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.core.ui.widget.SquircleImageView;

/* JADX INFO: compiled from: FolderChatSetupAddRoomViewHolderBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class I3 implements H5.a {
    public final ConstraintLayout a;
    public final SquircleImageView b;
    public final ConstraintLayout c;
    public final TextView d;

    public I3(ConstraintLayout constraintLayout, SquircleImageView squircleImageView, ConstraintLayout constraintLayout2, TextView textView) {
        this.a = constraintLayout;
        this.b = squircleImageView;
        this.c = constraintLayout2;
        this.d = textView;
    }

    public static I3 a(View view) {
        int i = 2131361976;
        SquircleImageView squircleImageView = (SquircleImageView) H5.b.a(view, 2131361976);
        if (squircleImageView != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) view;
            TextView textView = (TextView) H5.b.a(view, 2131361978);
            if (textView != null) {
                return new I3(constraintLayout, squircleImageView, constraintLayout, textView);
            }
            i = 2131361978;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static I3 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559439, viewGroup, false);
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
