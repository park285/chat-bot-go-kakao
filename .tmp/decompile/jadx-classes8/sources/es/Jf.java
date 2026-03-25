package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.kakao.talk.core.ui.widget.TdSwitch;

/* JADX INFO: compiled from: SettingSwitchBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Jf implements H5.a {
    public final TdSwitch a;
    public final TdSwitch b;

    public Jf(TdSwitch tdSwitch, TdSwitch tdSwitch2) {
        this.a = tdSwitch;
        this.b = tdSwitch2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Jf a(View view) {
        if (view == 0) {
            throw new NullPointerException("rootView");
        }
        TdSwitch tdSwitch = (TdSwitch) view;
        return new Jf(tdSwitch, tdSwitch);
    }

    public static Jf c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131561525, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public TdSwitch getRoot() {
        return this.a;
    }
}
