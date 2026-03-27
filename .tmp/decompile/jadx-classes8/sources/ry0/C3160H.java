package ry0;

import androidx.lifecycle.i0;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import uy0.C;
import uy0.Q;
import uy0.T;
import uy0.g;
import uy0.i;

/* JADX INFO: renamed from: rr.H, reason: case insensitive filesystem */
/* JADX INFO: compiled from: TdBottomSheetViewModel.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\fJ\u0015\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b\u0010\u0010\fR\u001c\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\t0\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0013R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00178\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001f\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u001c8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020\t0\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010\u0013R\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\u00178\u0006¢\u0006\f\n\u0004\b$\u0010\u0019\u001a\u0004\b%\u0010\u001bR\u001f\u0010(\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u001c8\u0006¢\u0006\f\n\u0004\b&\u0010\u001e\u001a\u0004\b'\u0010 R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020\t0\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010\u0013R\u001f\u0010-\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u001c8\u0006¢\u0006\f\n\u0004\b+\u0010\u001e\u001a\u0004\b,\u0010 ¨\u0006."}, d2 = {"Lrr/H;", "Landroidx/lifecycle/i0;", "<init>", "()V", "LG2/b;", "insets", "", "i2", "(LG2/b;)V", "", "peekHeight", "h2", "(I)V", "maxHeight", "g2", "height", "f2", "Luy0/C;", "C", "Luy0/C;", "_windowInsets", "D", "_peekHeight", "Luy0/Q;", "E", "Luy0/Q;", "d2", "()Luy0/Q;", "Luy0/g;", "F", "Luy0/g;", "e2", "()Luy0/g;", "peekHeightWithInsets", "G", "_maxHeight", "H", "b2", "I", "c2", "maxHeightWithInsets", "J", "_containerHeight", "K", "a2", "containerHeightWithInsets", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C3160H extends i0 {

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public final C<G2.b> _windowInsets;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public final C<Integer> _peekHeight;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public final Q<Integer> peekHeight;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public final g<Integer> peekHeightWithInsets;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    public final C<Integer> _maxHeight;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    public final Q<Integer> maxHeight;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    public final g<Integer> maxHeightWithInsets;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    public final C<Integer> _containerHeight;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    public final g<Integer> containerHeightWithInsets;

    /* JADX INFO: renamed from: rr.H$a */
    /* JADX INFO: compiled from: TdBottomSheetViewModel.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "containerHeight", "LG2/b;", "insets", "<anonymous>", "(ILG2/b;)I"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.core.ui.widget.bottomsheet.TdBottomSheetViewModel$containerHeightWithInsets$1", f = "TdBottomSheetViewModel.kt", l = {}, m = "invokeSuspend")
    public static final class a extends SuspendLambda implements Function3<Integer, G2.b, Continuation<? super Integer>, Object> {
        public int C;
        public /* synthetic */ int D;
        public /* synthetic */ Object E;

        public a(Continuation<? super a> continuation) {
            super(3, continuation);
        }

        public final Object a(int i, G2.b bVar, Continuation<? super Integer> continuation) {
            a aVar = new a(continuation);
            aVar.D = i;
            aVar.E = bVar;
            return aVar.invokeSuspend(Unit.a);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return a(((Number) obj).intValue(), (G2.b) obj2, (Continuation) obj3);
        }

        public final Object invokeSuspend(Object obj) {
            rx0.a.f();
            if (this.C != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
            int i = this.D;
            G2.b bVar = (G2.b) this.E;
            if (bVar == null) {
                return null;
            }
            return i < 0 ? Boxing.d(i) : Boxing.d(i + bVar.d);
        }
    }

    /* JADX INFO: renamed from: rr.H$b */
    /* JADX INFO: compiled from: TdBottomSheetViewModel.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "maxHeight", "peekHeight", "LG2/b;", "insets", "<anonymous>", "(IILG2/b;)I"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.core.ui.widget.bottomsheet.TdBottomSheetViewModel$maxHeightWithInsets$1", f = "TdBottomSheetViewModel.kt", l = {}, m = "invokeSuspend")
    public static final class b extends SuspendLambda implements Function4<Integer, Integer, G2.b, Continuation<? super Integer>, Object> {
        public int C;
        public /* synthetic */ int D;
        public /* synthetic */ int E;
        public /* synthetic */ Object F;

        public b(Continuation<? super b> continuation) {
            super(4, continuation);
        }

        public final Object a(int i, int i2, G2.b bVar, Continuation<? super Integer> continuation) {
            b bVar2 = new b(continuation);
            bVar2.D = i;
            bVar2.E = i2;
            bVar2.F = bVar;
            return bVar2.invokeSuspend(Unit.a);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            return a(((Number) obj).intValue(), ((Number) obj2).intValue(), (G2.b) obj3, (Continuation) obj4);
        }

        public final Object invokeSuspend(Object obj) {
            rx0.a.f();
            if (this.C != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
            int i = this.D;
            int i2 = this.E;
            G2.b bVar = (G2.b) this.F;
            if (bVar == null) {
                return null;
            }
            return i < 0 ? Boxing.d(i) : Boxing.d(Math.max(i, i2) + bVar.d);
        }
    }

    /* JADX INFO: renamed from: rr.H$c */
    /* JADX INFO: compiled from: TdBottomSheetViewModel.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "peekHeight", "LG2/b;", "insets", "<anonymous>", "(ILG2/b;)I"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.core.ui.widget.bottomsheet.TdBottomSheetViewModel$peekHeightWithInsets$1", f = "TdBottomSheetViewModel.kt", l = {}, m = "invokeSuspend")
    public static final class c extends SuspendLambda implements Function3<Integer, G2.b, Continuation<? super Integer>, Object> {
        public int C;
        public /* synthetic */ int D;
        public /* synthetic */ Object E;

        public c(Continuation<? super c> continuation) {
            super(3, continuation);
        }

        public final Object a(int i, G2.b bVar, Continuation<? super Integer> continuation) {
            c cVar = new c(continuation);
            cVar.D = i;
            cVar.E = bVar;
            return cVar.invokeSuspend(Unit.a);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return a(((Number) obj).intValue(), (G2.b) obj2, (Continuation) obj3);
        }

        public final Object invokeSuspend(Object obj) {
            rx0.a.f();
            if (this.C != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
            int i = this.D;
            G2.b bVar = (G2.b) this.E;
            if (bVar == null) {
                return null;
            }
            return i < 0 ? Boxing.d(i) : Boxing.d(i + bVar.d);
        }
    }

    public C3160H() {
        C<G2.b> cA = T.a((Object) null);
        this._windowInsets = cA;
        C<Integer> cA2 = T.a(-1);
        this._peekHeight = cA2;
        this.peekHeight = cA2;
        this.peekHeightWithInsets = i.m(cA2, cA, new c(null));
        C<Integer> cA3 = T.a(-1);
        this._maxHeight = cA3;
        this.maxHeight = cA3;
        this.maxHeightWithInsets = i.n(cA3, cA2, cA, new b(null));
        C<Integer> cA4 = T.a(-1);
        this._containerHeight = cA4;
        this.containerHeightWithInsets = i.m(cA4, cA, new a(null));
    }

    public final g<Integer> a2() {
        return this.containerHeightWithInsets;
    }

    public final Q<Integer> b2() {
        return this.maxHeight;
    }

    public final g<Integer> c2() {
        return this.maxHeightWithInsets;
    }

    public final Q<Integer> d2() {
        return this.peekHeight;
    }

    public final g<Integer> e2() {
        return this.peekHeightWithInsets;
    }

    public final void f2(int height) {
        this._containerHeight.setValue(Integer.valueOf(height));
    }

    public final void g2(int maxHeight) {
        this._maxHeight.setValue(Integer.valueOf(maxHeight));
    }

    public final void h2(int peekHeight) {
        this._peekHeight.setValue(Integer.valueOf(peekHeight));
    }

    public final void i2(G2.b insets) {
        Intrinsics.j(insets, "insets");
        this._windowInsets.setValue(insets);
    }
}
