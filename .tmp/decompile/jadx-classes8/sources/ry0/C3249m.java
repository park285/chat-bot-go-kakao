package ry0;

import S2.j;
import android.content.Context;
import android.view.View;
import android.widget.CheckBox;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.core.ui.widget.ColorMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import nr.w;
import ry0.AbstractC3242f;
import ry0.C3249m;

/* JADX INFO: renamed from: sr.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DialogListItem.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0017\u0018\u00002\u00020\u0001:\u0001\u000eB\u001d\u0012\b\b\u0003\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0014\u0010\f\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Lsr/m;", "Lsr/f;", "", "titleResId", "", "title", "<init>", "(ILjava/lang/String;)V", "getViewType", "()I", "viewType", "", "isChecked", "()Ljava/lang/Boolean;", "a", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class C3249m extends AbstractC3242f {

    /* JADX INFO: renamed from: sr.m$a */
    /* JADX INFO: compiled from: DialogListItem.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\f\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJM\u0010\u0015\u001a\u00020\u00132\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0014\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012H\u0014¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lsr/m$a;", "Lsr/f$a;", "Lsr/f;", "Landroid/content/Context;", "context", "Lnr/w;", "binding", "<init>", "(Landroid/content/Context;Lnr/w;)V", "item", "", "position", "", "isSelected", "Lsr/p;", "selectionType", "Lcom/kakao/talk/core/ui/widget/ColorMode;", "colorMode", "Lkotlin/Function1;", "", "onClickListener", "n0", "(Lsr/f;IZLsr/p;Lcom/kakao/talk/core/ui/widget/ColorMode;Lkotlin/jvm/functions/Function1;)V", "C", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "D", "Lnr/w;", "getBinding", "()Lnr/w;", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class a extends AbstractC3242f.a<AbstractC3242f> {

        /* JADX INFO: renamed from: C, reason: from kotlin metadata */
        public final Context context;

        /* JADX INFO: renamed from: D, reason: from kotlin metadata */
        public final w binding;

        /* JADX INFO: renamed from: sr.m$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DialogListItem.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class C0490a {
            public static final /* synthetic */ int[] a;
            public static final /* synthetic */ int[] b;

            static {
                int[] iArr = new int[EnumC3252p.values().length];
                try {
                    iArr[EnumC3252p.Check.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC3252p.Radio.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                a = iArr;
                int[] iArr2 = new int[ColorMode.values().length];
                try {
                    iArr2[ColorMode.DayNight.ordinal()] = 1;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr2[ColorMode.DayOnly.ordinal()] = 2;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr2[ColorMode.NightOnly.ordinal()] = 3;
                } catch (NoSuchFieldError unused5) {
                }
                b = iArr2;
            }
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public a(Context context, w wVar) {
            Intrinsics.j(context, "context");
            Intrinsics.j(wVar, "binding");
            ConstraintLayout root = wVar.getRoot();
            Intrinsics.i(root, "getRoot(...)");
            super(context, root);
            this.context = context;
            this.binding = wVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void u0(Function1 function1, int i, View view) {
            if (function1 != null) {
                function1.invoke(Integer.valueOf(i));
            }
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        @Override // ry0.AbstractC3242f.a
        public void n0(AbstractC3242f item, final int position, boolean isSelected, EnumC3252p selectionType, ColorMode colorMode, final Function1<? super Integer, Unit> onClickListener) throws NoWhenBranchMatchedException {
            Intrinsics.j(item, "item");
            Intrinsics.j(selectionType, "selectionType");
            Intrinsics.j(colorMode, "colorMode");
            this.binding.c.setText(item.getName(this.context));
            int i = C0490a.a[selectionType.ordinal()];
            if (i == 1 || i == 2) {
                CheckBox checkBox = this.binding.b;
                Intrinsics.i(checkBox, "check");
                checkBox.setVisibility(0);
            } else {
                CheckBox checkBox2 = this.binding.b;
                Intrinsics.i(checkBox2, "check");
                checkBox2.setVisibility(8);
            }
            this.binding.b.setChecked(isSelected);
            this.binding.getRoot().setOnClickListener(new View.OnClickListener() { // from class: sr.l
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    C3249m.a.u0(onClickListener, position, view);
                }
            });
            int i2 = C0490a.b[colorMode.ordinal()];
            if (i2 == 1) {
                this.binding.c.setTextColor(this.context.getColor(j.l0));
            } else if (i2 == 2) {
                this.binding.c.setTextColor(this.context.getColor(j.Y0));
            } else {
                if (i2 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                this.binding.c.setTextColor(this.context.getColor(j.L1));
            }
        }
    }

    public /* synthetic */ C3249m(int i, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0 : i, (i2 & 2) != 0 ? null : str);
    }

    @Override // ry0.AbstractC3242f
    public int getViewType() {
        return EnumC3243g.Melon.ordinal();
    }

    @Override // ry0.AbstractC3242f
    public Boolean isChecked() {
        return Boolean.FALSE;
    }

    public C3249m(int i, String str) {
        super(i, str, null);
    }
}
