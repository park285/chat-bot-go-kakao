package ry0;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.RadioButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.core.ui.widget.ColorMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import nr.v;
import ry0.AbstractC3242f;

/* JADX INFO: renamed from: sr.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DialogListItem.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0017\u0018\u00002\u00020\u0001:\u0001\u0018B\u001d\u0012\b\b\u0003\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\r\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u000f\u001a\u0004\u0018\u00010\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0014\u001a\u0004\u0018\u00010\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0017\u001a\u0004\u0018\u00010\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0019"}, d2 = {"Lsr/k;", "Lsr/f;", "", "titleRes", "", "title", "<init>", "(ILjava/lang/String;)V", "", "onClick", "()V", "getViewType", "()I", "viewType", "", "isChecked", "()Ljava/lang/Boolean;", "Landroid/graphics/drawable/Drawable;", "getIcon", "()Landroid/graphics/drawable/Drawable;", "icon", "getIconResId", "()Ljava/lang/Integer;", "iconResId", "a", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class C3247k extends AbstractC3242f {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: sr.k$a */
    /* JADX INFO: compiled from: DialogListItem.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\f\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJM\u0010\u0015\u001a\u00020\u00132\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0014\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012H\u0014¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lsr/k$a;", "Lsr/f$a;", "Lsr/f;", "Landroid/content/Context;", "context", "Lnr/v;", "binding", "<init>", "(Landroid/content/Context;Lnr/v;)V", "item", "", "position", "", "isSelected", "Lsr/p;", "selectionType", "Lcom/kakao/talk/core/ui/widget/ColorMode;", "colorMode", "Lkotlin/Function1;", "", "onClickListener", "n0", "(Lsr/f;IZLsr/p;Lcom/kakao/talk/core/ui/widget/ColorMode;Lkotlin/jvm/functions/Function1;)V", "C", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "D", "Lnr/v;", "getBinding", "()Lnr/v;", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class a extends AbstractC3242f.a<AbstractC3242f> {

        /* JADX INFO: renamed from: C, reason: from kotlin metadata */
        public final Context context;

        /* JADX INFO: renamed from: D, reason: from kotlin metadata */
        public final v binding;

        /* JADX INFO: renamed from: sr.k$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DialogListItem.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class C0488a {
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

        /* JADX INFO: renamed from: sr.k$a$b */
        /* JADX INFO: compiled from: DialogListItem.kt */
        @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"sr/k$a$b", "Landroid/view/View$AccessibilityDelegate;", "Landroid/view/View;", "host", "Landroid/view/accessibility/AccessibilityNodeInfo;", "info", "", "onInitializeAccessibilityNodeInfo", "(Landroid/view/View;Landroid/view/accessibility/AccessibilityNodeInfo;)V", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class b extends View.AccessibilityDelegate {
            public final /* synthetic */ EnumC3252p a;
            public final /* synthetic */ String b;
            public final /* synthetic */ boolean c;

            /* JADX INFO: renamed from: sr.k$a$b$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: DialogListItem.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public /* synthetic */ class C0489a {
                public static final /* synthetic */ int[] a;

                static {
                    int[] iArr = new int[EnumC3252p.values().length];
                    try {
                        iArr[EnumC3252p.None.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[EnumC3252p.Check.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[EnumC3252p.Radio.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    a = iArr;
                }
            }

            public b(EnumC3252p enumC3252p, String str, boolean z) {
                this.a = enumC3252p;
                this.b = str;
                this.c = z;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // android.view.View.AccessibilityDelegate
            public void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfo info) throws NoWhenBranchMatchedException {
                String name;
                Intrinsics.j(host, "host");
                Intrinsics.j(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                int i = C0489a.a[this.a.ordinal()];
                if (i == 1) {
                    name = Button.class.getName();
                } else if (i == 2) {
                    name = CheckBox.class.getName();
                } else {
                    if (i != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    name = RadioButton.class.getName();
                }
                info.setClassName(name);
                info.setContentDescription(this.b);
                if (this.a != EnumC3252p.None) {
                    info.setSelected(this.c);
                }
            }
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public a(Context context, v vVar) {
            Intrinsics.j(context, "context");
            Intrinsics.j(vVar, "binding");
            ConstraintLayout root = vVar.getRoot();
            Intrinsics.i(root, "getRoot(...)");
            super(context, root);
            this.context = context;
            this.binding = vVar;
        }

        public static final void u0(Function1 function1, int i, View view) {
            if (function1 != null) {
                function1.invoke(Integer.valueOf(i));
            }
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Removed duplicated region for block: B:6:0x002e  */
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
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void n0(ry0.AbstractC3242f r8, final int r9, boolean r10, ry0.EnumC3252p r11, com.kakao.talk.core.ui.widget.ColorMode r12, final kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r13) throws kotlin.NoWhenBranchMatchedException {
            /*
                Method dump skipped, instruction units count: 305
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: ry0.C3247k.a.n0(sr.f, int, boolean, sr.p, com.kakao.talk.core.ui.widget.ColorMode, kotlin.jvm.functions.Function1):void");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C3247k() {
        String str = null;
        this(0, str, 3, str);
    }

    @Override // ry0.AbstractC3242f
    public Drawable getIcon() {
        return null;
    }

    @Override // ry0.AbstractC3242f
    public Integer getIconResId() {
        return null;
    }

    @Override // ry0.AbstractC3242f
    public int getViewType() {
        return EnumC3243g.Item.ordinal();
    }

    @Override // ry0.AbstractC3242f
    public Boolean isChecked() {
        return null;
    }

    public C3247k(int i, String str) {
        super(i, str, null);
    }

    public /* synthetic */ C3247k(int i, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0 : i, (i2 & 2) != 0 ? null : str);
    }

    @Override // S2.d
    public void onClick() {
    }
}
