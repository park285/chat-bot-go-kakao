package ry0;

import S2.j;
import android.content.Context;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.core.ui.widget.ColorMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import nr.x;
import ry0.AbstractC3242f;

/* JADX INFO: renamed from: sr.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DialogListItem.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0017\u0018\u00002\u00020\u0001:\u0001\u0011B\u001d\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\r\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u000f\u001a\u00020\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lsr/o;", "Lsr/f;", "", "titleRes", "", "title", "<init>", "(ILjava/lang/String;)V", "", "onClick", "()V", "getViewType", "()I", "viewType", "", "isChecked", "()Ljava/lang/Boolean;", "a", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class C3251o extends AbstractC3242f {

    /* JADX INFO: renamed from: sr.o$a */
    /* JADX INFO: compiled from: DialogListItem.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\f\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJM\u0010\u0015\u001a\u00020\u00132\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0014\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012H\u0014¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lsr/o$a;", "Lsr/f$a;", "Lsr/f;", "Landroid/content/Context;", "context", "Lnr/x;", "binding", "<init>", "(Landroid/content/Context;Lnr/x;)V", "item", "", "position", "", "isSelected", "Lsr/p;", "selectionType", "Lcom/kakao/talk/core/ui/widget/ColorMode;", "colorMode", "Lkotlin/Function1;", "", "onClickListener", "n0", "(Lsr/f;IZLsr/p;Lcom/kakao/talk/core/ui/widget/ColorMode;Lkotlin/jvm/functions/Function1;)V", "C", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "D", "Lnr/x;", "getBinding", "()Lnr/x;", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a extends AbstractC3242f.a<AbstractC3242f> {

        /* JADX INFO: renamed from: C, reason: from kotlin metadata */
        public final Context context;

        /* JADX INFO: renamed from: D, reason: from kotlin metadata */
        public final x binding;

        /* JADX INFO: renamed from: sr.o$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DialogListItem.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class C0491a {
            public static final /* synthetic */ int[] a;

            static {
                int[] iArr = new int[ColorMode.values().length];
                try {
                    iArr[ColorMode.DayNight.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[ColorMode.DayOnly.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[ColorMode.NightOnly.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                a = iArr;
            }
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public a(Context context, x xVar) {
            Intrinsics.j(context, "context");
            Intrinsics.j(xVar, "binding");
            ConstraintLayout root = xVar.getRoot();
            Intrinsics.i(root, "getRoot(...)");
            super(context, root);
            this.context = context;
            this.binding = xVar;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        @Override // ry0.AbstractC3242f.a
        public void n0(AbstractC3242f item, int position, boolean isSelected, EnumC3252p selectionType, ColorMode colorMode, Function1<? super Integer, Unit> onClickListener) throws NoWhenBranchMatchedException {
            Intrinsics.j(item, "item");
            Intrinsics.j(selectionType, "selectionType");
            Intrinsics.j(colorMode, "colorMode");
            this.binding.b.setText(item.getName(this.context));
            this.binding.getRoot().setImportantForAccessibility(2);
            int i = C0491a.a[colorMode.ordinal()];
            if (i == 1) {
                this.binding.b.setTextColor(this.context.getColor(j.l0));
            } else if (i == 2) {
                this.binding.b.setTextColor(this.context.getColor(j.Y0));
            } else {
                if (i != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                this.binding.b.setTextColor(this.context.getColor(j.L1));
            }
        }
    }

    public C3251o(int i, String str) {
        super(i, str, null);
    }

    @Override // ry0.AbstractC3242f
    public int getViewType() {
        return EnumC3243g.Section.ordinal();
    }

    @Override // ry0.AbstractC3242f
    public Boolean isChecked() {
        return Boolean.FALSE;
    }

    public /* synthetic */ C3251o(int i, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0 : i, (i2 & 2) != 0 ? null : str);
    }

    @Override // S2.d
    public void onClick() {
    }
}
