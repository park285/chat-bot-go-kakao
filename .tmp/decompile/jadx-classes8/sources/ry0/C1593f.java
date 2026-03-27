package ry0;

import Kz0.b;
import Kz0.d;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.i;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import ry0.InterfaceC1595h;
import ty0.a;
import uy0.B;
import uy0.I;
import uy0.g;

/* JADX INFO: renamed from: aq.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LocoInspection.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 \u00132\u00020\u00012\u00020\u0002:\u0001\u0017B\u0015\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u0011\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0013\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0013\u0010\u0012J%\u0010\u0015\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\b0\u0003H\u0002¢\u0006\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001a\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u0019R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u001dR\u0014\u0010!\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\u001c0\"8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010#¨\u0006%"}, d2 = {"Laq/f;", "Laq/h;", "Laq/g;", "Lkotlin/Function0;", "Laq/h$b;", "levelResolver", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "", "b", "()V", "Lfq/d;", "endpoint", "Lfq/b;", "transport", "", "timestamp", "c", "(Lfq/d;Lfq/b;J)V", "d", "block", "h", "(Lfq/d;Lkotlin/jvm/functions/Function0;)V", "a", "Lkotlin/jvm/functions/Function0;", "Laq/h$b;", "_level", "Luy0/B;", "Laq/h$a;", "Luy0/B;", "_logs", "g", "()Laq/h$b;", "level", "Luy0/g;", "()Luy0/g;", "logs", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C1593f implements InterfaceC1595h, InterfaceC1594g {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Function0<InterfaceC1595h.b> levelResolver;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public InterfaceC1595h.b _level;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final B<InterfaceC1595h.a> _logs;

    /* JADX INFO: renamed from: aq.f$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: LocoInspection.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\t\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\b0\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Laq/f$a;", "", "<init>", "()V", "Laq/h$b;", "level", "", "Lkotlin/reflect/KClass;", "Lfq/d;", "c", "(Laq/h$b;)Ljava/util/List;", "endpoint", "", "d", "(Lfq/d;)Ljava/lang/String;", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: aq.f$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: LocoInspection.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class C0205a {
            public static final /* synthetic */ int[] a;

            static {
                int[] iArr = new int[InterfaceC1595h.b.values().length];
                try {
                    iArr[InterfaceC1595h.b.ALL.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[InterfaceC1595h.b.BOARDING.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                a = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final List<KClass<? extends d>> c(InterfaceC1595h.b level) throws NoWhenBranchMatchedException {
            List listCreateListBuilder = i.createListBuilder();
            int i = C0205a.a[level.ordinal()];
            if (i == 1) {
                listCreateListBuilder.add(Reflection.c(d.a.class));
                listCreateListBuilder.add(Reflection.c(d.Ticket.class));
                listCreateListBuilder.add(Reflection.c(d.Carriage.class));
                listCreateListBuilder.add(Reflection.c(d.TrailerUpload.class));
                listCreateListBuilder.add(Reflection.c(d.TrailerDownload.class));
            } else {
                if (i != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                listCreateListBuilder.add(Reflection.c(d.a.class));
                listCreateListBuilder.add(Reflection.c(d.Ticket.class));
                listCreateListBuilder.add(Reflection.c(d.Carriage.class));
            }
            return i.build(listCreateListBuilder);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final String d(d endpoint) throws NoWhenBranchMatchedException {
            if (endpoint instanceof d.a) {
                return "Booking";
            }
            if (endpoint instanceof d.Ticket) {
                return "Ticket";
            }
            if (endpoint instanceof d.Carriage) {
                return "Carriage";
            }
            if (endpoint instanceof d.TrailerUpload) {
                return "TrailerUpload";
            }
            if (endpoint instanceof d.TrailerDownload) {
                return "TrailerDownload";
            }
            throw new NoWhenBranchMatchedException();
        }

        public Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1593f(Function0<? extends InterfaceC1595h.b> function0) {
        Intrinsics.j(function0, "levelResolver");
        this.levelResolver = function0;
        this._level = (InterfaceC1595h.b) function0.invoke();
        this._logs = I.a(0, 64, a.DROP_OLDEST);
    }

    public static final Unit i(d dVar, b bVar, long j, C1593f c1593f) {
        c1593f._logs.d(new InterfaceC1595h.a.Failed(INSTANCE.d(dVar), dVar.getHostname(), dVar.getPort(), bVar.name(), j));
        return Unit.a;
    }

    public static final Unit j(d dVar, b bVar, long j, C1593f c1593f) {
        c1593f._logs.d(new InterfaceC1595h.a.Succeed(INSTANCE.d(dVar), dVar.getHostname(), dVar.getPort(), bVar.name(), j));
        return Unit.a;
    }

    @Override // ry0.InterfaceC1595h
    public g<InterfaceC1595h.a> a() {
        return uy0.i.c(this._logs);
    }

    @Override // ry0.InterfaceC1595h
    public void b() {
        this._level = (InterfaceC1595h.b) this.levelResolver.invoke();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // ry0.InterfaceC1594g
    public void c(final d endpoint, final b transport, final long timestamp) throws NoWhenBranchMatchedException {
        Intrinsics.j(endpoint, "endpoint");
        Intrinsics.j(transport, "transport");
        h(endpoint, new Function0() { // from class: aq.e
            public final Object invoke() {
                return C1593f.j(endpoint, transport, timestamp, this);
            }
        });
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // ry0.InterfaceC1594g
    public void d(final d endpoint, final b transport, final long timestamp) throws NoWhenBranchMatchedException {
        Intrinsics.j(endpoint, "endpoint");
        Intrinsics.j(transport, "transport");
        h(endpoint, new Function0() { // from class: aq.d
            public final Object invoke() {
                return C1593f.i(endpoint, transport, timestamp, this);
            }
        });
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public InterfaceC1595h.b get_level() {
        return this._level;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void h(d endpoint, Function0<Unit> block) throws NoWhenBranchMatchedException {
        List listC = INSTANCE.c(get_level());
        if ((listC instanceof Collection) && listC.isEmpty()) {
            return;
        }
        Iterator it = listC.iterator();
        while (it.hasNext()) {
            if (((KClass) it.next()).C(endpoint)) {
                try {
                    Result.Companion companion = Result.D;
                    block.invoke();
                    Result.b(Unit.a);
                    return;
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.D;
                    Result.b(ResultKt.a(th));
                    return;
                }
            }
        }
    }
}
