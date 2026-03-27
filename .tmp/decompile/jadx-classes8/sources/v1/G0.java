package v1;

import D2.b;
import P40.a;
import android.content.Context;
import android.view.View;
import androidx.compose.runtime.l;
import androidx.compose.ui.d;
import com.kakao.talk.core.ui.widget.TdCheckBox;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ry0.AbstractC3097c;

/* JADX INFO: compiled from: TdlCheckBox.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a[\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00042\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tH\u0007¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Landroidx/compose/ui/d;", "modifier", "", "drawableRes", "", "isChecked", "isEnabled", "isCustomThemeAllow", "isTranslucent", "Lkotlin/Function0;", "", "onClick", "d", "(Landroidx/compose/ui/d;IZZZZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/l;II)V", "core_realRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class G0 {
    /* JADX WARN: Removed duplicated region for block: B:100:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:161:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0118  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void d(androidx.compose.ui.d r35, int r36, final boolean r37, boolean r38, boolean r39, boolean r40, kotlin.jvm.functions.Function0<kotlin.Unit> r41, androidx.compose.runtime.l r42, final int r43, final int r44) {
        /*
            Method dump skipped, instruction units count: 579
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: v1.G0.d(androidx.compose.ui.d, int, boolean, boolean, boolean, boolean, kotlin.jvm.functions.Function0, androidx.compose.runtime.l, int, int):void");
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [android.view.View, androidx.appcompat.widget.AppCompatCheckBox, com.kakao.talk.core.ui.widget.TdCheckBox] */
    public static final TdCheckBox e(int i, boolean z, Context context) {
        Intrinsics.j(context, "it");
        ?? tdCheckBox = new TdCheckBox(context, null, 2, null);
        tdCheckBox.setButtonDrawable(b.getDrawable(tdCheckBox.getContext(), i));
        tdCheckBox.setClickable(false);
        a.a.e((View) tdCheckBox);
        tdCheckBox.setImportantForAccessibility(2);
        AbstractC3097c.setCustomThemeAllow$default(tdCheckBox.getCustomThemeDelegate(), z, false, 2, null);
        return tdCheckBox;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit f(boolean z, boolean z2, boolean z3, TdCheckBox tdCheckBox) {
        Intrinsics.j(tdCheckBox, "checkBoxView");
        tdCheckBox.setChecked(z);
        tdCheckBox.setEnabled(z2);
        tdCheckBox.setTranslucentBackground(z3);
        return Unit.a;
    }

    public static final Unit g(d dVar, int i, boolean z, boolean z2, boolean z3, boolean z4, Function0 function0, int i2, int i3, l lVar, int i4) {
        d(dVar, i, z, z2, z3, z4, function0, lVar, androidx.compose.runtime.G0.a(i2 | 1), i3);
        return Unit.a;
    }
}
