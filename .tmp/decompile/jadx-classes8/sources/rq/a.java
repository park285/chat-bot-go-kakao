package rq;

import Kz0.d;
import android.os.SystemClock;
import com.kakao.talk.core.loco.model.protocol.GetConf;
import eq.Response;
import hq.LocoSocketAddress;
import java.net.Inet6Address;
import java.net.InetSocketAddress;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Deque;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.w;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import qq.e;

/* JADX INFO: compiled from: LocoAddressDataSourceImpl.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ%\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0012\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J%\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001a\u0010\u000fJ\u001f\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001b\u0010\u0016J\u000f\u0010\u001c\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001e\u0010\u0003J\u0019\u0010\u001f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001f\u0010\u0013J\u001f\u0010 \u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\rH\u0016¢\u0006\u0004\b \u0010\u0016J\u0017\u0010!\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b!\u0010\"R&\u0010&\u001a\u0014\u0012\u0004\u0012\u00020\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0$0#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010%R&\u0010'\u001a\u0014\u0012\u0004\u0012\u00020\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0$0#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010%R\"\u0010,\u001a\u0010\u0012\f\u0012\n **\u0004\u0018\u00010)0)0(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010+R\"\u0010.\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0006\u0012\u0004\u0018\u00010\r0-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010%¨\u0006/"}, d2 = {"Lrq/a;", "Lqq/a;", "<init>", "()V", "Lcom/kakao/talk/core/loco/model/protocol/GetConf$Response;", "response", "", "j", "(Lcom/kakao/talk/core/loco/model/protocol/GetConf$Response;)V", "", "isWifi", "isIpV6", "", "Lhq/a;", "e", "(ZZ)Ljava/util/List;", "Lqq/e$a;", "network", "f", "(Lqq/e$a;)Lhq/a;", "locoSocketAddress", "b", "(Lqq/e$a;Lhq/a;)V", "Leq/A;", "g", "(Leq/A;)V", "k", "c", "i", "()Z", "h", "a", "d", "l", "(Z)Lqq/e$a;", "", "Ljava/util/Deque;", "Ljava/util/Map;", "checkInAddress", "carriageAddress", "Ljava/util/concurrent/atomic/AtomicReference;", "Lkotlin/time/Duration;", "kotlin.jvm.PlatformType", "Ljava/util/concurrent/atomic/AtomicReference;", "carriageAddressExpiredAt", "", "lastConnectedCarriageAddress", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class a implements qq.a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Map<e.a, Deque<LocoSocketAddress>> checkInAddress;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Map<e.a, Deque<LocoSocketAddress>> carriageAddress;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final AtomicReference<Duration> carriageAddressExpiredAt;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Map<e.a, LocoSocketAddress> lastConnectedCarriageAddress;

    public a() {
        e.a aVar = e.a.Wifi;
        Pair pairA = TuplesKt.a(aVar, new LinkedList());
        e.a aVar2 = e.a.Cellular;
        this.checkInAddress = w.n(new Pair[]{pairA, TuplesKt.a(aVar2, new LinkedList())});
        this.carriageAddress = w.n(new Pair[]{TuplesKt.a(aVar, new LinkedList()), TuplesKt.a(aVar2, new LinkedList())});
        this.carriageAddressExpiredAt = new AtomicReference<>(Duration.f(Duration.D.c()));
        this.lastConnectedCarriageAddress = w.p(new Pair[]{TuplesKt.a(aVar, (Object) null), TuplesKt.a(aVar2, (Object) null)});
    }

    @Override // qq.a
    public LocoSocketAddress a(e.a network) {
        Intrinsics.j(network, "network");
        return this.lastConnectedCarriageAddress.get(network);
    }

    @Override // qq.a
    public void b(e.a network, LocoSocketAddress locoSocketAddress) {
        Intrinsics.j(network, "network");
        Intrinsics.j(locoSocketAddress, "locoSocketAddress");
        Deque deque = (Deque) w.k(this.checkInAddress, network);
        if (Intrinsics.e(deque.peekLast(), locoSocketAddress)) {
            deque.addFirst(deque.pollLast());
        }
    }

    @Override // qq.a
    public void c(e.a network, LocoSocketAddress locoSocketAddress) {
        Intrinsics.j(network, "network");
        Intrinsics.j(locoSocketAddress, "locoSocketAddress");
        ((Deque) w.k(this.carriageAddress, network)).addFirst(locoSocketAddress);
    }

    @Override // qq.a
    public void d(e.a network, LocoSocketAddress locoSocketAddress) {
        Intrinsics.j(network, "network");
        Intrinsics.j(locoSocketAddress, "locoSocketAddress");
        this.lastConnectedCarriageAddress.put(network, locoSocketAddress);
    }

    @Override // qq.a
    public List<LocoSocketAddress> e(boolean isWifi, boolean isIpV6) {
        e.a aVarL = l(isWifi);
        Deque deque = (Deque) w.k(this.checkInAddress, aVarL);
        if (aVarL == e.a.Wifi || isIpV6) {
            return CollectionsKt.toList(deque);
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : deque) {
            LocoSocketAddress locoSocketAddress = (LocoSocketAddress) obj;
            if (!(new InetSocketAddress(locoSocketAddress.c(), locoSocketAddress.d()).getAddress() instanceof Inet6Address)) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt.toList(arrayList);
    }

    @Override // qq.a
    public LocoSocketAddress f(e.a network) {
        LocoSocketAddress locoSocketAddress;
        Intrinsics.j(network, "network");
        Deque deque = (Deque) w.k(this.checkInAddress, network);
        if (network == e.a.Wifi || h50.b.a.j(d.a.a.getHostname())) {
            LocoSocketAddress locoSocketAddress2 = (LocoSocketAddress) deque.poll();
            if (locoSocketAddress2 == null) {
                return null;
            }
            deque.addLast(locoSocketAddress2);
            return locoSocketAddress2;
        }
        do {
            locoSocketAddress = (LocoSocketAddress) deque.poll();
            if (locoSocketAddress == null) {
                return null;
            }
            deque.addLast(locoSocketAddress);
        } while (new InetSocketAddress(locoSocketAddress.c(), locoSocketAddress.d()).getAddress() instanceof Inet6Address);
        return locoSocketAddress;
    }

    @Override // qq.a
    public void g(Response response) {
        Intrinsics.j(response, "response");
        Duration.Companion companion = Duration.D;
        this.carriageAddressExpiredAt.set(Duration.f(Duration.N(DurationKt.t(SystemClock.uptimeMillis(), DurationUnit.MILLISECONDS), DurationKt.s(response.getCacheExpire(), DurationUnit.SECONDS))));
        Collection collection = (Collection) w.k(this.carriageAddress, e.a.Wifi);
        List listListOf = kotlin.collections.i.listOf(new LocoSocketAddress(response.getHost(), response.getPort()));
        collection.clear();
        collection.addAll(listListOf);
        Collection collection2 = (Collection) w.k(this.carriageAddress, e.a.Cellular);
        List listCreateListBuilder = kotlin.collections.i.createListBuilder();
        listCreateListBuilder.add(new LocoSocketAddress(response.getHost6(), response.getPort()));
        listCreateListBuilder.add(new LocoSocketAddress(response.getHost(), response.getPort()));
        List listBuild = kotlin.collections.i.build(listCreateListBuilder);
        collection2.clear();
        collection2.addAll(listBuild);
    }

    @Override // qq.a
    public void h() {
        this.carriageAddressExpiredAt.set(Duration.f(Duration.D.c()));
        Iterator<T> it = this.carriageAddress.values().iterator();
        while (it.hasNext()) {
            ((Deque) it.next()).clear();
        }
    }

    @Override // qq.a
    public boolean i() {
        Duration.Companion companion = Duration.D;
        long jT = DurationKt.t(SystemClock.uptimeMillis(), DurationUnit.MILLISECONDS);
        Duration duration = this.carriageAddressExpiredAt.get();
        Intrinsics.i(duration, "get(...)");
        return Duration.h(jT, duration.W()) > 0;
    }

    @Override // qq.a
    public void j(GetConf.Response response) {
        Intrinsics.j(response, "response");
        Deque deque = (Deque) w.k(this.checkInAddress, e.a.Wifi);
        List<Integer> listJ = response.getConnInfoForWifi().j();
        deque.clear();
        Iterator<T> it = listJ.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            Iterator<T> it2 = response.getTicketInfo().b().iterator();
            while (it2.hasNext()) {
                deque.add(new LocoSocketAddress((String) it2.next(), iIntValue));
            }
        }
        Deque deque2 = (Deque) w.k(this.checkInAddress, e.a.Cellular);
        List<Integer> listJ2 = response.getConnInfoForCellular().j();
        deque2.clear();
        Iterator<T> it3 = listJ2.iterator();
        while (it3.hasNext()) {
            int iIntValue2 = ((Number) it3.next()).intValue();
            List listCreateListBuilder = kotlin.collections.i.createListBuilder();
            listCreateListBuilder.addAll(response.getTicketInfo().c());
            listCreateListBuilder.addAll(response.getTicketInfo().b());
            Iterator it4 = kotlin.collections.i.build(listCreateListBuilder).iterator();
            while (it4.hasNext()) {
                deque2.add(new LocoSocketAddress((String) it4.next(), iIntValue2));
            }
        }
    }

    @Override // qq.a
    public List<LocoSocketAddress> k(boolean isWifi, boolean isIpV6) {
        e.a aVarL = l(isWifi);
        Deque deque = (Deque) w.k(this.carriageAddress, aVarL);
        if (aVarL == e.a.Wifi || isIpV6) {
            return CollectionsKt.toList(deque);
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : deque) {
            LocoSocketAddress locoSocketAddress = (LocoSocketAddress) obj;
            if (!(new InetSocketAddress(locoSocketAddress.c(), locoSocketAddress.d()).getAddress() instanceof Inet6Address)) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt.toList(arrayList);
    }

    public final e.a l(boolean isWifi) {
        return isWifi ? e.a.Wifi : e.a.Cellular;
    }
}
