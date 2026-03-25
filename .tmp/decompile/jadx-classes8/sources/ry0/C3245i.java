package ry0;

import S2.j;
import S2.o;
import android.content.Context;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.core.ui.widget.ColorMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import nr.C3008f;
import ry0.AbstractC3242f;
import ry0.C3245i;

/* JADX INFO: renamed from: sr.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DialogListItem.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001:\u0001\rB-\u0012\b\b\u0003\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\"\u0010\u0019\u001a\u00020\u00048F@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u000e\u001a\u0004\b\u0016\u0010\u0010\"\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001b\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0014R\u0014\u0010\u001d\u001a\u00020\u001c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lsr/i;", "Lsr/f;", "", "titleResId", "", "title", "name", "count", "<init>", "(ILjava/lang/String;Ljava/lang/String;I)V", "", "onClick", "()V", "a", "Ljava/lang/String;", "f", "()Ljava/lang/String;", "b", "I", "d", "()I", "c", "e", "g", "(Ljava/lang/String;)V", "extraContentDescription", "getViewType", "viewType", "", "isChecked", "()Ljava/lang/Boolean;", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class C3245i extends AbstractC3242f {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final String name;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final int count;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public String extraContentDescription;

    /* JADX INFO: renamed from: sr.i$a */
    /* JADX INFO: compiled from: DialogListItem.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\f\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJM\u0010\u0015\u001a\u00020\u00132\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0014\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012H\u0014¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lsr/i$a;", "Lsr/f$a;", "Lsr/f;", "Landroid/content/Context;", "context", "Lnr/f;", "binding", "<init>", "(Landroid/content/Context;Lnr/f;)V", "item", "", "position", "", "isSelected", "Lsr/p;", "selectionType", "Lcom/kakao/talk/core/ui/widget/ColorMode;", "colorMode", "Lkotlin/Function1;", "", "onClickListener", "n0", "(Lsr/f;IZLsr/p;Lcom/kakao/talk/core/ui/widget/ColorMode;Lkotlin/jvm/functions/Function1;)V", "C", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "D", "Lnr/f;", "getBinding", "()Lnr/f;", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a extends AbstractC3242f.a<AbstractC3242f> {

        /* JADX INFO: renamed from: C, reason: from kotlin metadata */
        public final Context context;

        /* JADX INFO: renamed from: D, reason: from kotlin metadata */
        public final C3008f binding;

        /* JADX INFO: renamed from: sr.i$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DialogListItem.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class C0487a {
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
        public a(Context context, C3008f c3008f) {
            Intrinsics.j(context, "context");
            Intrinsics.j(c3008f, "binding");
            ConstraintLayout root = c3008f.getRoot();
            Intrinsics.i(root, "getRoot(...)");
            super(context, root);
            this.context = context;
            this.binding = c3008f;
        }

        public static final void u0(Function1 function1, int i, View view) {
            if (function1 != null) {
                function1.invoke(Integer.valueOf(i));
            }
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // ry0.AbstractC3242f.a
        public void n0(AbstractC3242f item, final int position, boolean isSelected, EnumC3252p selectionType, ColorMode colorMode, final Function1<? super Integer, Unit> onClickListener) throws NoWhenBranchMatchedException {
            Intrinsics.j(item, "item");
            Intrinsics.j(selectionType, "selectionType");
            Intrinsics.j(colorMode, "colorMode");
            C3245i c3245i = (C3245i) item;
            this.binding.e.setChecked(isSelected);
            this.binding.f.setText(c3245i.getTitle());
            this.binding.b.setText(c3245i.getName());
            this.binding.d.setText(String.valueOf(c3245i.getCount()));
            ConstraintLayout root = this.binding.getRoot();
            StringBuilder sb = new StringBuilder();
            sb.append(((Object) this.binding.f.getText()) + ", ");
            sb.append(((Object) this.binding.d.getText()) + ", ");
            sb.append(((Object) this.binding.b.getText()) + ", ");
            sb.append(this.context.getString(isSelected ? o.s : o.t));
            sb.append(", ");
            sb.append(this.context.getString(o.y));
            sb.append(", " + (position + 1) + "/" + c3245i.e());
            root.setContentDescription(sb);
            this.binding.getRoot().setOnClickListener(new View.OnClickListener() { // from class: sr.h
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    C3245i.a.u0(onClickListener, position, view);
                }
            });
            int i = C0487a.a[colorMode.ordinal()];
            if (i == 1) {
                this.binding.f.setTextColor(this.context.getColor(j.l0));
                this.binding.d.setTextColor(this.context.getColor(j.O));
                this.binding.b.setTextColor(this.context.getColor(j.i0));
            } else if (i == 2) {
                this.binding.f.setTextColor(this.context.getColor(j.Y0));
                this.binding.d.setTextColor(this.context.getColor(j.A0));
                this.binding.b.setTextColor(this.context.getColor(j.V0));
            } else {
                if (i != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                this.binding.f.setTextColor(this.context.getColor(j.L1));
                this.binding.d.setTextColor(this.context.getColor(j.n1));
                this.binding.b.setTextColor(this.context.getColor(j.I1));
            }
        }
    }

    public /* synthetic */ C3245i(int i, String str, String str2, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 0 : i, (i3 & 2) != 0 ? null : str, str2, i2);
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final int getCount() {
        return this.count;
    }

    public final String e() {
        return "";
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getName() {
        return this.name;
    }

    public final void g(String str) {
        Intrinsics.j(str, "<set-?>");
        this.extraContentDescription = str;
    }

    @Override // ry0.AbstractC3242f
    public int getViewType() {
        return EnumC3243g.Drawer.ordinal();
    }

    @Override // ry0.AbstractC3242f
    public Boolean isChecked() {
        return Boolean.FALSE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3245i(int i, String str, String str2, int i2) {
        super(i, str, null);
        Intrinsics.j(str2, "name");
        this.name = str2;
        this.count = i2;
        this.extraContentDescription = "";
    }

    @Override // S2.d
    public void onClick() {
    }
}
