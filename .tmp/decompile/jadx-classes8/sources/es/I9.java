package es;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.kakao.talk.widget.MediaFilterSeekBar;

/* JADX INFO: compiled from: MediaEditFilterLayoutBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class I9 implements H5.a {
    public final LinearLayout a;
    public final FrameLayout b;
    public final MediaFilterSeekBar c;
    public final LinearLayout d;
    public final RecyclerView e;

    public I9(LinearLayout linearLayout, FrameLayout frameLayout, MediaFilterSeekBar mediaFilterSeekBar, LinearLayout linearLayout2, RecyclerView recyclerView) {
        this.a = linearLayout;
        this.b = frameLayout;
        this.c = mediaFilterSeekBar;
        this.d = linearLayout2;
        this.e = recyclerView;
    }

    public static I9 a(View view) {
        int i = 2131363650;
        FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131363650);
        if (frameLayout != null) {
            i = 2131363651;
            MediaFilterSeekBar mediaFilterSeekBarA = H5.b.a(view, 2131363651);
            if (mediaFilterSeekBarA != null) {
                LinearLayout linearLayout = (LinearLayout) view;
                i = 2131363655;
                RecyclerView recyclerViewA = H5.b.a(view, 2131363655);
                if (recyclerViewA != null) {
                    return new I9(linearLayout, frameLayout, mediaFilterSeekBarA, linearLayout, recyclerViewA);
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
