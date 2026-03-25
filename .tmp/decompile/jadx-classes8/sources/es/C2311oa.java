package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.ComposeView;
import com.kakao.talk.moretab.ui.MoreTabTouchEventFrameLayout;

/* JADX INFO: renamed from: es.oa, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MoreTabSectionKakaoPayTestBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2311oa implements H5.a {
    public final MoreTabTouchEventFrameLayout a;
    public final ComposeView b;

    public C2311oa(MoreTabTouchEventFrameLayout moreTabTouchEventFrameLayout, ComposeView composeView) {
        this.a = moreTabTouchEventFrameLayout;
        this.b = composeView;
    }

    public static C2311oa a(View view) {
        ComposeView composeViewA = H5.b.a(view, 2131362924);
        if (composeViewA != null) {
            return new C2311oa((MoreTabTouchEventFrameLayout) view, composeViewA);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(2131362924)));
    }

    public static C2311oa c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560459, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MoreTabTouchEventFrameLayout getRoot() {
        return this.a;
    }
}
