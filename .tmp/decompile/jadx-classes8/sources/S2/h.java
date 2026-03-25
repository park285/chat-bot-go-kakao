package S2;

import W2.a;
import androidx.core.view.insets.ProtectionLayout;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.i;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProtectionLayout.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a%\u0010\u0005\u001a\u00020\u0004*\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00012\b\b\u0003\u0010\u0003\u001a\u00020\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a%\u0010\u0007\u001a\u00020\u0004*\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00012\b\b\u0003\u0010\u0003\u001a\u00020\u0001¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"Landroidx/core/view/insets/ProtectionLayout;", "", "statusBarColor", "navigationBarColor", "", "c", "(Landroidx/core/view/insets/ProtectionLayout;II)V", "a", "ui_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class h {
    public static final void a(ProtectionLayout protectionLayout, int i, int i2) {
        Intrinsics.j(protectionLayout, "<this>");
        List listCreateListBuilder = i.createListBuilder();
        if (i != 0) {
            listCreateListBuilder.add(new a(2, i));
        }
        if (i2 != 0) {
            listCreateListBuilder.add(new a(8, i2));
        }
        protectionLayout.setProtections(i.build(listCreateListBuilder));
    }

    public static /* synthetic */ void b(ProtectionLayout protectionLayout, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = protectionLayout.getContext().getColor(j.u0);
        }
        if ((i3 & 2) != 0) {
            i2 = protectionLayout.getContext().getColor(j.u0);
        }
        a(protectionLayout, i, i2);
    }

    public static final void c(ProtectionLayout protectionLayout, int i, int i2) {
        Intrinsics.j(protectionLayout, "<this>");
        List listCreateListBuilder = i.createListBuilder();
        if (i != 0) {
            listCreateListBuilder.add(new androidx.core.view.insets.a(2, i));
        }
        if (i2 != 0) {
            listCreateListBuilder.add(new androidx.core.view.insets.a(8, i2));
        }
        protectionLayout.setProtections(i.build(listCreateListBuilder));
    }

    public static /* synthetic */ void d(ProtectionLayout protectionLayout, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = protectionLayout.getContext().getColor(j.u0);
        }
        c(protectionLayout, i, i2);
    }
}
