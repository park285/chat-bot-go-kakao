package aw;

import androidx.lifecycle.B;
import androidx.lifecycle.M;
import androidx.lifecycle.N;
import aw.b;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WarehouseEvent.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Law/b;", "", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class b {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final M<f50.a<Companion.AbstractC0212a>> b = new M<>();

    /* JADX INFO: renamed from: aw.b$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: WarehouseEvent.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0001\u0015B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ8\u0010\u000f\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2!\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u0005\u0012\u0004\u0012\u00020\u00060\u000b¢\u0006\u0004\b\u000f\u0010\u0010R \u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00120\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Law/b$a;", "", "<init>", "()V", "Law/b$a$a;", "event", "", "d", "(Law/b$a$a;)V", "Landroidx/lifecycle/B;", "owner", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "onChanged", "b", "(Landroidx/lifecycle/B;Lkotlin/jvm/functions/Function1;)V", "Landroidx/lifecycle/M;", "Lf50/a;", "bus", "Landroidx/lifecycle/M;", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: aw.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: WarehouseEvent.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"Law/b$a$a;", "", "<init>", "()V", "a", "Law/b$a$a$a;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static abstract class AbstractC0212a {

            /* JADX INFO: renamed from: aw.b$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: WarehouseEvent.kt */
            @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Law/b$a$a$a;", "Law/b$a$a;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
            public static final /* data */ class C0213a extends AbstractC0212a {
                public static final C0213a a = new C0213a();

                public C0213a() {
                    super(null);
                }

                public boolean equals(Object other) {
                    return this == other || (other instanceof C0213a);
                }

                public int hashCode() {
                    return 2048100576;
                }

                public String toString() {
                    return "DeleteWarehouse";
                }
            }

            public /* synthetic */ AbstractC0212a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public AbstractC0212a() {
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static final Unit c(Function1 function1, f50.a aVar) {
            AbstractC0212a abstractC0212a = (AbstractC0212a) aVar.a();
            if (abstractC0212a != null) {
                function1.invoke(abstractC0212a);
            }
            return Unit.a;
        }

        public final void b(B owner, final Function1<? super AbstractC0212a, Unit> onChanged) {
            Intrinsics.j(owner, "owner");
            Intrinsics.j(onChanged, "onChanged");
            b.b.j(owner, new C0214b(new Function1() { // from class: aw.a
                public final Object invoke(Object obj) {
                    return b.Companion.c(onChanged, (f50.a) obj);
                }
            }));
        }

        public final void d(AbstractC0212a event) {
            Intrinsics.j(event, "event");
            b.b.n(new f50.a(event));
        }

        public Companion() {
        }
    }

    /* JADX INFO: renamed from: aw.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: WarehouseEvent.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class C0214b implements N, FunctionAdapter {
        public final /* synthetic */ Function1 C;

        public C0214b(Function1 function1) {
            Intrinsics.j(function1, "function");
            this.C = function1;
        }

        public final Function<?> b() {
            return this.C;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof N) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.e(b(), ((FunctionAdapter) obj).b());
            }
            return false;
        }

        public final int hashCode() {
            return b().hashCode();
        }

        public final /* synthetic */ void onChanged(Object obj) {
            this.C.invoke(obj);
        }
    }
}
