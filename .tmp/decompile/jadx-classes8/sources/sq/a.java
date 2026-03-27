package sq;

import com.kakao.talk.core.loco.model.proto.LocoGetConf;
import com.kakao.talk.core.loco.model.proto.a;
import com.kakao.talk.core.loco.model.proto.b;
import com.kakao.talk.core.loco.model.proto.c;
import com.kakao.talk.core.loco.model.proto.d;
import com.kakao.talk.core.loco.model.proto.e;
import com.kakao.talk.core.loco.model.proto.f;
import com.kakao.talk.core.loco.model.protocol.GetConf;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LocoGetConfMapper.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0004\u001a\u00020\u0000*\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/kakao/talk/core/loco/model/protocol/GetConf$Response;", "Lcom/kakao/talk/core/loco/model/proto/LocoGetConf;", "b", "(Lcom/kakao/talk/core/loco/model/protocol/GetConf$Response;)Lcom/kakao/talk/core/loco/model/proto/LocoGetConf;", "a", "(Lcom/kakao/talk/core/loco/model/proto/LocoGetConf;)Lcom/kakao/talk/core/loco/model/protocol/GetConf$Response;", "loco_realRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class a {
    public static final GetConf.Response a(LocoGetConf locoGetConf) {
        Intrinsics.j(locoGetConf, "<this>");
        int revision = locoGetConf.getRevision();
        List<String> lslList = locoGetConf.getTicket().getLslList();
        Intrinsics.i(lslList, "getLslList(...)");
        List<String> lsl6List = locoGetConf.getTicket().getLsl6List();
        Intrinsics.i(lsl6List, "getLsl6List(...)");
        GetConf.Response.TicketInfo ticketInfo = new GetConf.Response.TicketInfo(lslList, lsl6List);
        int bgKeepItv = locoGetConf.getConnInfoForCellular().getBgKeepItv();
        int bgReconnItv = locoGetConf.getConnInfoForCellular().getBgReconnItv();
        int bgPingItv = locoGetConf.getConnInfoForCellular().getBgPingItv();
        int fgPingItv = locoGetConf.getConnInfoForCellular().getFgPingItv();
        int connTimeout = locoGetConf.getConnInfoForCellular().getConnTimeout();
        int recvHeaderTimeout = locoGetConf.getConnInfoForCellular().getRecvHeaderTimeout();
        int inSegTimeout = locoGetConf.getConnInfoForCellular().getInSegTimeout();
        int outSegTimeout = locoGetConf.getConnInfoForCellular().getOutSegTimeout();
        List<Integer> portsList = locoGetConf.getConnInfoForCellular().getPortsList();
        Intrinsics.i(portsList, "getPortsList(...)");
        GetConf.Response.ConnInfo connInfo = new GetConf.Response.ConnInfo(bgKeepItv, bgReconnItv, bgPingItv, fgPingItv, connTimeout, recvHeaderTimeout, inSegTimeout, outSegTimeout, portsList, locoGetConf.getConnInfoForCellular().getBlockSendBufSize());
        int bgKeepItv2 = locoGetConf.getConnInfoForWifi().getBgKeepItv();
        int bgReconnItv2 = locoGetConf.getConnInfoForWifi().getBgReconnItv();
        int bgPingItv2 = locoGetConf.getConnInfoForWifi().getBgPingItv();
        int fgPingItv2 = locoGetConf.getConnInfoForWifi().getFgPingItv();
        int connTimeout2 = locoGetConf.getConnInfoForWifi().getConnTimeout();
        int recvHeaderTimeout2 = locoGetConf.getConnInfoForWifi().getRecvHeaderTimeout();
        int inSegTimeout2 = locoGetConf.getConnInfoForWifi().getInSegTimeout();
        int outSegTimeout2 = locoGetConf.getConnInfoForWifi().getOutSegTimeout();
        List<Integer> portsList2 = locoGetConf.getConnInfoForWifi().getPortsList();
        Intrinsics.i(portsList2, "getPortsList(...)");
        GetConf.Response.ConnInfo connInfo2 = new GetConf.Response.ConnInfo(bgKeepItv2, bgReconnItv2, bgPingItv2, fgPingItv2, connTimeout2, recvHeaderTimeout2, inSegTimeout2, outSegTimeout2, portsList2, locoGetConf.getConnInfoForWifi().getBlockSendBufSize());
        GetConf.Response.TrailerInfo trailerInfo = new GetConf.Response.TrailerInfo(locoGetConf.getTrailerInfo().getTokenExpireTime(), locoGetConf.getTrailerInfo().getResolution(), locoGetConf.getTrailerInfo().getCompRatio(), locoGetConf.getTrailerInfo().getResolutionHd(), locoGetConf.getTrailerInfo().getCompRatioHd(), locoGetConf.getTrailerInfo().getConcurrentDownLimit(), locoGetConf.getTrailerInfo().getConcurrentUpLimit(), locoGetConf.getTrailerInfo().getMaxRelaySize(), locoGetConf.getTrailerInfo().getDownCheckSize(), locoGetConf.getTrailerInfo().getUpMaxSize(), locoGetConf.getTrailerInfo().getVideoUpMaxSize(), locoGetConf.getTrailerInfo().getVideoTranscodingBitrate(), locoGetConf.getTrailerInfo().getVideoTranscodingResolution(), locoGetConf.getTrailerInfo().getContentExpireTime());
        int writeRetryTimeout = locoGetConf.getEtc().getWriteRetryTimeout();
        int wakeLockTimeout = locoGetConf.getEtc().getWakeLockTimeout();
        List<String> traceRouteHostList = locoGetConf.getEtc().getTraceRouteHostList();
        Intrinsics.i(traceRouteHostList, "getTraceRouteHostList(...)");
        List<String> traceRouteHost6List = locoGetConf.getEtc().getTraceRouteHost6List();
        Intrinsics.i(traceRouteHost6List, "getTraceRouteHost6List(...)");
        String connectivityCheckUrl = locoGetConf.getEtc().getConnectivityCheckUrl();
        Intrinsics.i(connectivityCheckUrl, "getConnectivityCheckUrl(...)");
        return new GetConf.Response(revision, ticketInfo, connInfo, connInfo2, trailerInfo, new GetConf.Response.TrailerHighInfo(locoGetConf.getTrailerHighInfo().getVideoTranscodingBitrate(), locoGetConf.getTrailerHighInfo().getVideoTranscodingResolution()), new GetConf.Response.EtcInfo(writeRetryTimeout, wakeLockTimeout, traceRouteHostList, traceRouteHost6List, connectivityCheckUrl));
    }

    public static final LocoGetConf b(GetConf.Response response) {
        Intrinsics.j(response, "<this>");
        b.a.Companion companion = b.a.INSTANCE;
        LocoGetConf.b bVarNewBuilder = LocoGetConf.newBuilder();
        Intrinsics.i(bVarNewBuilder, "newBuilder(...)");
        b.a aVarA = companion.a(bVarNewBuilder);
        aVarA.e(response.getRevision());
        b bVar = b.a;
        d.Companion companion2 = d.INSTANCE;
        LocoGetConf.TicketInfo.a aVarNewBuilder = LocoGetConf.TicketInfo.newBuilder();
        Intrinsics.i(aVarNewBuilder, "newBuilder(...)");
        d dVarA = companion2.a(aVarNewBuilder);
        dVarA.b(dVarA.d(), response.getTicketInfo().b());
        dVarA.c(dVarA.e(), response.getTicketInfo().c());
        aVarA.f(dVarA.a());
        a.Companion companion3 = com.kakao.talk.core.loco.model.proto.a.INSTANCE;
        LocoGetConf.ConnInfo.a aVarNewBuilder2 = LocoGetConf.ConnInfo.newBuilder();
        Intrinsics.i(aVarNewBuilder2, "newBuilder(...)");
        com.kakao.talk.core.loco.model.proto.a aVarA2 = companion3.a(aVarNewBuilder2);
        GetConf.Response.ConnInfo connInfoForCellular = response.getConnInfoForCellular();
        aVarA2.d(connInfoForCellular.getBgKeepItv());
        aVarA2.f(connInfoForCellular.getBgReconnItv());
        aVarA2.e(connInfoForCellular.getBgPingItv());
        aVarA2.i(connInfoForCellular.getFgPingItv());
        aVarA2.h(connInfoForCellular.getConnTimeout());
        aVarA2.l(connInfoForCellular.getRecvHeaderTimeout());
        aVarA2.j(connInfoForCellular.getInSegTimeout());
        aVarA2.k(connInfoForCellular.getOutSegTimeout());
        aVarA2.b(aVarA2.c(), connInfoForCellular.j());
        aVarA2.g(connInfoForCellular.getBlockSendBufSize());
        aVarA.b(aVarA2.a());
        LocoGetConf.ConnInfo.a aVarNewBuilder3 = LocoGetConf.ConnInfo.newBuilder();
        Intrinsics.i(aVarNewBuilder3, "newBuilder(...)");
        com.kakao.talk.core.loco.model.proto.a aVarA3 = companion3.a(aVarNewBuilder3);
        GetConf.Response.ConnInfo connInfoForWifi = response.getConnInfoForWifi();
        aVarA3.d(connInfoForWifi.getBgKeepItv());
        aVarA3.f(connInfoForWifi.getBgReconnItv());
        aVarA3.e(connInfoForWifi.getBgPingItv());
        aVarA3.i(connInfoForWifi.getFgPingItv());
        aVarA3.h(connInfoForWifi.getConnTimeout());
        aVarA3.l(connInfoForWifi.getRecvHeaderTimeout());
        aVarA3.j(connInfoForWifi.getInSegTimeout());
        aVarA3.k(connInfoForWifi.getOutSegTimeout());
        aVarA3.b(aVarA3.c(), connInfoForWifi.j());
        aVarA3.g(connInfoForWifi.getBlockSendBufSize());
        aVarA.c(aVarA3.a());
        f.Companion companion4 = f.INSTANCE;
        LocoGetConf.TrailerInfo.a aVarNewBuilder4 = LocoGetConf.TrailerInfo.newBuilder();
        Intrinsics.i(aVarNewBuilder4, "newBuilder(...)");
        f fVarA = companion4.a(aVarNewBuilder4);
        GetConf.Response.TrailerInfo trailerInfo = response.getTrailerInfo();
        fVarA.k(trailerInfo.getTokenExpireTime());
        fVarA.i(trailerInfo.getResolution());
        fVarA.b(trailerInfo.getCompRatio());
        fVarA.j(trailerInfo.getResolutionHD());
        fVarA.c(trailerInfo.getCompRatioHD());
        fVarA.d(trailerInfo.getConcurrentDownLimit());
        fVarA.e(trailerInfo.getConcurrentUpLimit());
        fVarA.h(trailerInfo.getMaxRelaySize());
        fVarA.g(trailerInfo.getDownCheckSize());
        fVarA.l(trailerInfo.getUpMaxSize());
        fVarA.o(trailerInfo.getVideoUpMaxSize());
        fVarA.m(trailerInfo.getVideoTranscodingBitrate());
        fVarA.n(trailerInfo.getVideoTranscodingResolution());
        fVarA.f(trailerInfo.getContentExpireTime());
        aVarA.h(fVarA.a());
        c.Companion companion5 = c.INSTANCE;
        LocoGetConf.EtcInfo.a aVarNewBuilder5 = LocoGetConf.EtcInfo.newBuilder();
        Intrinsics.i(aVarNewBuilder5, "newBuilder(...)");
        c cVarA = companion5.a(aVarNewBuilder5);
        GetConf.Response.EtcInfo etcInfo = response.getEtcInfo();
        cVarA.h(etcInfo.getWriteRetryTimeout());
        cVarA.g(etcInfo.getWakeLockTimeout());
        cVarA.b(cVarA.d(), etcInfo.c());
        cVarA.c(cVarA.e(), etcInfo.d());
        String connectivityCheckUrl = etcInfo.getConnectivityCheckUrl();
        if (connectivityCheckUrl == null) {
            connectivityCheckUrl = "";
        }
        cVarA.f(connectivityCheckUrl);
        aVarA.d(cVarA.a());
        e.Companion companion6 = e.INSTANCE;
        LocoGetConf.TrailerHighInfo.a aVarNewBuilder6 = LocoGetConf.TrailerHighInfo.newBuilder();
        Intrinsics.i(aVarNewBuilder6, "newBuilder(...)");
        e eVarA = companion6.a(aVarNewBuilder6);
        eVarA.b(response.getTrailerHighInfo().getVideoTranscodingBitrate());
        eVarA.c(response.getTrailerHighInfo().getVideoTranscodingResolution());
        aVarA.g(eVarA.a());
        return aVarA.a();
    }
}
