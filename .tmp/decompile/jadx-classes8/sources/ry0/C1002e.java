package ry0;

import S2.L0;
import S2.i0;
import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.B;
import androidx.lifecycle.C;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import es.C2090c4;
import java.io.Serializable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import rx0.a;
import ry0.C3174n;
import ry0.O;
import ry0.i;
import s50.h;

/* JADX INFO: renamed from: So.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChatBotServiceInfoFragment.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 '2\u00020\u0001:\u0001(B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000e\u001a\u00020\r2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0017\u0010\u0003J\u000f\u0010\u0018\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0018\u0010\u0003J\u000f\u0010\u0019\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0019\u0010\u0003R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001b\u0010#\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0014\u0010&\u001a\u00020\u001a8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%¨\u0006)"}, d2 = {"LSo/e;", "Lrr/n;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "view", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "", "H5", "()Ljava/lang/String;", "L5", "N5", "M5", "Les/c4;", "V0", "Les/c4;", "_binding", "LSo/f;", "i1", "Lkotlin/Lazy;", "I5", "()LSo/f;", "type", "G5", "()Les/c4;", "binding", "x1", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C1002e extends C3174n {

    /* JADX INFO: renamed from: x1, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int y1 = 8;

    /* JADX INFO: renamed from: V0, reason: from kotlin metadata */
    public C2090c4 _binding;

    /* JADX INFO: renamed from: i1, reason: from kotlin metadata */
    public final Lazy type = LazyKt__LazyJVMKt.b(new Function0() { // from class: So.b
        public final Object invoke() {
            return C1002e.O5(this.C);
        }
    });

    /* JADX INFO: renamed from: So.e$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ChatBotServiceInfoFragment.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\u000b¨\u0006\r"}, d2 = {"LSo/e$a;", "", "<init>", "()V", "LSo/f;", "type", "LSo/e;", "a", "(LSo/f;)LSo/e;", "", "TAG", "Ljava/lang/String;", "EXTRA_TYPE", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final C1002e a(EnumC1003f type) {
            Intrinsics.j(type, "type");
            C1002e c1002e = new C1002e();
            Bundle bundle = new Bundle();
            bundle.putSerializable("type", type);
            c1002e.setArguments(bundle);
            return c1002e;
        }

        public Companion() {
        }
    }

    /* JADX INFO: renamed from: So.e$b */
    /* JADX INFO: compiled from: ChatBotServiceInfoFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[EnumC1003f.values().length];
            try {
                iArr[EnumC1003f.SERVICE_GUIDE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC1003f.OPERATION_POLICY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            a = iArr;
        }
    }

    /* JADX INFO: renamed from: So.e$c, reason: from Kotlin metadata */
    /* JADX INFO: compiled from: ChatBotServiceInfoFragment.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.chatbot.serviceinfo.ChatBotServiceInfoFragment$onViewCreated$1$1", f = "ChatBotServiceInfoFragment.kt", l = {}, m = "invokeSuspend")
    public static final class M extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;

        public M(Continuation<? super M> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C1002e.this.new M(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            a.f();
            if (this.C != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
            C1002e c1002e = C1002e.this;
            ConstraintLayout root = c1002e.G5().getRoot();
            Intrinsics.i(root, "getRoot(...)");
            c1002e.S3(root);
            C1002e c1002e2 = C1002e.this;
            c1002e2.d5(c1002e2.H5());
            C1002e.this.L5();
            C1002e.this.U4(true);
            C1002e.this.L4(true);
            return Unit.a;
        }

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    public static final Unit J5(final C1002e c1002e) {
        B viewLifecycleOwner = c1002e.getViewLifecycleOwner();
        Intrinsics.i(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        i.d(C.a(viewLifecycleOwner), (CoroutineContext) null, (O) null, c1002e.new M(null), 3, (Object) null);
        i0.H0(c1002e.G5().getRoot(), new S2.O() { // from class: So.d
            public final L0 a(View view, L0 l0) {
                return C1002e.K5(this.C, view, l0);
            }
        });
        return Unit.a;
    }

    public static final L0 K5(C1002e c1002e, View view, L0 l0) {
        Intrinsics.j(view, "view");
        Intrinsics.j(l0, "insets");
        G2.b bVarA = S2.L0.a(l0);
        ConstraintLayout root = c1002e.G5().getRoot();
        Intrinsics.i(root, "getRoot(...)");
        root.setPadding(root.getPaddingLeft(), root.getPaddingTop(), root.getPaddingRight(), bVarA.d);
        return l0;
    }

    public static final EnumC1003f O5(C1002e c1002e) {
        Serializable serializableA;
        Bundle arguments = c1002e.getArguments();
        EnumC1003f enumC1003f = null;
        if (arguments != null) {
            if (i50.b.a.d()) {
                serializableA = Ce.a.a(arguments, "type", EnumC1003f.class);
            } else {
                Serializable serializable = arguments.getSerializable("type");
                serializableA = (EnumC1003f) (serializable instanceof EnumC1003f ? serializable : null);
            }
            enumC1003f = (EnumC1003f) serializableA;
        }
        return enumC1003f == null ? EnumC1003f.SERVICE_GUIDE : enumC1003f;
    }

    public final C2090c4 G5() {
        C2090c4 c2090c4 = this._binding;
        Intrinsics.g(c2090c4);
        return c2090c4;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final String H5() throws NoWhenBranchMatchedException {
        int i = b.a[I5().ordinal()];
        if (i == 1) {
            String string = getString(2132017777);
            Intrinsics.g(string);
            return string;
        }
        if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        String string2 = getString(2132017781);
        Intrinsics.g(string2);
        return string2;
    }

    public final EnumC1003f I5() {
        return (EnumC1003f) this.type.getValue();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void L5() throws NoWhenBranchMatchedException {
        int i = b.a[I5().ordinal()];
        if (i == 1) {
            N5();
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            M5();
        }
    }

    public final void M5() {
        TextView textView = G5().b;
        Intrinsics.i(textView, "serviceDesc");
        h.o(textView);
        G5().b.setText(getString(2132017779));
        String string = getString(2132017780);
        Intrinsics.i(string, "getString(...)");
        G5().c.setAdapter(new C0998a(StringsKt__StringsKt.h1(string, new String[]{"\n"}, false, 0, 6, (Object) null)));
    }

    public final void N5() {
        TextView textView = G5().b;
        Intrinsics.i(textView, "serviceDesc");
        h.e(textView);
        String string = getString(2132017778);
        Intrinsics.i(string, "getString(...)");
        G5().c.setAdapter(new C0998a(StringsKt__StringsKt.h1(string, new String[]{"\n"}, false, 0, 6, (Object) null)));
    }

    @Override // ry0.C3174n
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(savedInstanceState);
        BottomSheetBehavior<?> bottomSheetBehaviorE4 = e4();
        if (bottomSheetBehaviorE4 != null) {
            bottomSheetBehaviorE4.x0(3);
        }
        return dialogOnCreateDialog;
    }

    @Override // ry0.C3174n
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.j(inflater, "inflater");
        this._binding = C2090c4.c(inflater);
        return super.onCreateView(inflater, container, savedInstanceState);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // ry0.C3174n
    public void onViewCreated(View view, Bundle savedInstanceState) throws NoWhenBranchMatchedException {
        Intrinsics.j(view, "view");
        super.onViewCreated(view, savedInstanceState);
        W4(new Function0() { // from class: So.c
            public final Object invoke() {
                return C1002e.J5(this.C);
            }
        });
    }
}
