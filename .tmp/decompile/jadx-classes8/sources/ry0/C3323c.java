package ry0;

import android.graphics.Color;
import androidx.appcompat.widget.AppCompatTextView;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: yn.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: TextStyleExtentions.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0005\u001a\u00020\u0004*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/appcompat/widget/AppCompatTextView;", "", "", "styleList", "", "a", "(Landroidx/appcompat/widget/AppCompatTextView;Ljava/util/List;)V", "app_realRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class C3323c {
    public static final void a(AppCompatTextView appCompatTextView, List<String> list) {
        Intrinsics.j(appCompatTextView, "<this>");
        Intrinsics.j(list, "styleList");
        boolean zContains = list.contains("bold");
        boolean zContains2 = list.contains("italic");
        boolean zContains3 = list.contains("strike");
        boolean zContains4 = list.contains("underline");
        boolean zContains5 = list.contains("shadow");
        appCompatTextView.setTypeface(appCompatTextView.getTypeface(), (zContains && zContains2) ? 3 : zContains ? 1 : zContains2 ? 2 : 0);
        if (zContains3) {
            appCompatTextView.setPaintFlags(appCompatTextView.getPaintFlags() | 16);
        }
        if (zContains4) {
            appCompatTextView.setPaintFlags(appCompatTextView.getPaintFlags() | 8);
        }
        if (zContains5) {
            appCompatTextView.setShadowLayer(2.0f, 0.0f, 0.0f, Color.parseColor("#99000000"));
        }
    }
}
