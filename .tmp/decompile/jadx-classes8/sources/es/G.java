package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.insets.ProtectionLayout;
import androidx.viewpager2.widget.ViewPager2;

/* JADX INFO: compiled from: ActivityProfileBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class G implements H5.a {
    public final ProtectionLayout a;
    public final ViewPager2 b;

    public G(ProtectionLayout protectionLayout, ViewPager2 viewPager2) {
        this.a = protectionLayout;
        this.b = viewPager2;
    }

    public static G a(View view) {
        ViewPager2 viewPager2A = H5.b.a(view, 2131367745);
        if (viewPager2A != null) {
            return new G((ProtectionLayout) view, viewPager2A);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(2131367745)));
    }

    public static G c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static G d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131558484, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ProtectionLayout getRoot() {
        return this.a;
    }
}
