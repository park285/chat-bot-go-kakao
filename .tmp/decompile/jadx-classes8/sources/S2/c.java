package S2;

import S2.Z0;
import S2.w0;
import android.app.Dialog;
import android.view.Window;
import androidx.fragment.app.l;
import i50.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EdgeToEdge.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a%\u0010\u0005\u001a\u00020\u0004*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a%\u0010\b\u001a\u00020\u0004*\u00020\u00072\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u0001¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Landroidx/fragment/app/l;", "", "statusBarIsDark", "navigationBarIsDark", "", "b", "(Landroidx/fragment/app/l;ZZ)V", "Landroid/view/Window;", "a", "(Landroid/view/Window;ZZ)V", "ui_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class c {
    public static final void a(Window window, boolean z, boolean z2) {
        Intrinsics.j(window, "<this>");
        window.getDecorView();
        w0.b(window, false);
        window.setStatusBarColor(0);
        window.setNavigationBarColor(0);
        window.getAttributes().layoutInDisplayCutoutMode = b.a.b() ? 3 : 1;
        window.setStatusBarContrastEnforced(false);
        window.setNavigationBarContrastEnforced(false);
        Z0 z0 = new Z0(window, window.getDecorView());
        z0.d(!z);
        z0.c(!z2);
    }

    public static final void b(l lVar, boolean z, boolean z2) {
        Window window;
        Intrinsics.j(lVar, "<this>");
        Dialog dialog = lVar.getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        a(window, z, z2);
    }

    public static /* synthetic */ void c(Window window, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = (window.getDecorView().getResources().getConfiguration().uiMode & 48) == 32;
        }
        if ((i & 2) != 0) {
            z2 = (window.getDecorView().getResources().getConfiguration().uiMode & 48) == 32;
        }
        a(window, z, z2);
    }

    public static /* synthetic */ void d(l lVar, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        if ((i & 2) != 0) {
            z2 = (lVar.getResources().getConfiguration().uiMode & 48) == 32;
        }
        b(lVar, z, z2);
    }
}
