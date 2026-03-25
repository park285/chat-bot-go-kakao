package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.core.ui.widget.TdRoundButton;
import com.kakao.talk.widget.ProfileTextView;
import com.kakao.talk.widget.ProfileView;

/* JADX INFO: renamed from: es.g1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChatBotListRecommendedItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2159g1 implements H5.a {
    public final ConstraintLayout a;
    public final TextView b;
    public final ProfileTextView c;
    public final ProfileView d;
    public final TdRoundButton e;

    public C2159g1(ConstraintLayout constraintLayout, TextView textView, ProfileTextView profileTextView, ProfileView profileView, TdRoundButton tdRoundButton) {
        this.a = constraintLayout;
        this.b = textView;
        this.c = profileTextView;
        this.d = profileView;
        this.e = tdRoundButton;
    }

    public static C2159g1 a(View view) {
        int i = 2131362283;
        TextView textView = (TextView) H5.b.a(view, 2131362283);
        if (textView != null) {
            i = 2131362285;
            ProfileTextView profileTextViewA = H5.b.a(view, 2131362285);
            if (profileTextViewA != null) {
                i = 2131362286;
                ProfileView profileViewA = H5.b.a(view, 2131362286);
                if (profileViewA != null) {
                    i = 2131362628;
                    TdRoundButton tdRoundButton = (TdRoundButton) H5.b.a(view, 2131362628);
                    if (tdRoundButton != null) {
                        return new C2159g1((ConstraintLayout) view, textView, profileTextViewA, profileViewA, tdRoundButton);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2159g1 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131558816, viewGroup, false);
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
