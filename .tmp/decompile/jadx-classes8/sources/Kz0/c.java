package Kz0;

import Kz0.d;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import ry0.InterfaceC1601n;

/* JADX INFO: compiled from: ClientFactory.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a?\u0010\r\u001a\u00020\f2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lfq/b;", "transport", "Lfq/a;", "option", "Lfq/d;", "endpoint", "Lkotlin/time/Duration;", "timeout", "Lfq/p;", "locoSocket", "Laq/n;", "locoInspectionLogger", "Lfq/g;", "a", "(Lfq/b;Lfq/a;Lfq/d;JLfq/p;Laq/n;)Lfq/g;", "loco_realRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class c {
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final g a(b bVar, Option option, d dVar, long j, p pVar, InterfaceC1601n interfaceC1601n) throws NoWhenBranchMatchedException {
        Intrinsics.j(bVar, "transport");
        Intrinsics.j(option, "option");
        Intrinsics.j(dVar, "endpoint");
        Intrinsics.j(pVar, "locoSocket");
        Intrinsics.j(interfaceC1601n, "locoInspectionLogger");
        if (Intrinsics.e(dVar, d.a.a) || (dVar instanceof d.Ticket) || (dVar instanceof d.Carriage) || (dVar instanceof d.TrailerUpload) || (dVar instanceof d.TrailerDownload)) {
            return new g(bVar, option, dVar, j, pVar, interfaceC1601n, null, 64, null);
        }
        throw new NoWhenBranchMatchedException();
    }
}
