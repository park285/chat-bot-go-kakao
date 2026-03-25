package lq;

import com.kakao.talk.core.loco.protocol.job.LocoJob;
import cq.ChatData;
import eq.Request;
import eq.Response;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.List;
import java.util.NoSuchElementException;
import jq.LocoBody;
import jq.k;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import pq.C3060a;

/* JADX INFO: compiled from: LoginListJob.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001BG\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t\u0012\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\t¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u0013\u0010\u0016\u001a\u00020\u0015*\u00020\u0015H\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0018\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\fH\u0094@¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001e\u001a\u00020\u001b8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"Llq/O;", "Lcom/kakao/talk/core/loco/protocol/job/LocoJob;", "Leq/U0;", "Leq/V0;", "request", "Lqq/e;", "setting", "Lfq/g;", "client", "Lkotlin/Function1;", "Ljq/k;", "hookOnReq", "Ljq/l;", "hookOnRes", "<init>", "(Leq/U0;Lqq/e;Lfq/g;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "Ljq/m;", "status", "", "u", "(Ljq/m;)Z", "Ljq/k$a;", "e", "(Ljq/k$a;)Ljq/k$a;", "response", "q", "(Ljq/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljq/d;", "h", "()Ljq/d;", "method", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class O extends LocoJob<Request, Response> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O(Request request, qq.e eVar, Kz0.g gVar, Function1<? super jq.k, jq.k> function1, Function1<? super jq.l, jq.l> function12) {
        super(request, eVar, gVar, function1, function12);
        Intrinsics.j(request, "request");
        Intrinsics.j(eVar, "setting");
        Intrinsics.j(gVar, "client");
        Intrinsics.j(function1, "hookOnReq");
        Intrinsics.j(function12, "hookOnRes");
    }

    @Override // com.kakao.talk.core.loco.protocol.job.LocoJob
    public k.a e(k.a aVar) {
        Intrinsics.j(aVar, "<this>");
        short[] sArr = {i().getBlockRevision(), -1, i().getPlusBlockRevision()};
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(6).order(ByteOrder.LITTLE_ENDIAN);
        byteBufferOrder.asShortBuffer().put(sArr);
        byte[] bArrArray = byteBufferOrder.array();
        aVar.h("appVer", i().getAppVersion());
        aVar.h("prtVer", i().getProtocolVersion());
        aVar.h("os", i().getOs());
        aVar.h("lang", i().getLanguage());
        aVar.h("duuid", i().getDeviceUuid());
        aVar.h("ntype", Integer.valueOf(i().getNetworkType()));
        aVar.h("MCCMNC", i().getMccmnc());
        aVar.h("revision", Integer.valueOf(i().getRevision()));
        aVar.h("chatIds", i().d());
        aVar.h("maxIds", i().i());
        aVar.h("lastTokenId", Long.valueOf(i().getLastTokenId()));
        aVar.h("lbk", Integer.valueOf(i().getLastBlindTokenId()));
        aVar.h("rp", new kA0.c(bArrArray));
        aVar.h("bg", Boolean.valueOf(i().getIsBackground()));
        aVar.h("oauthToken", i().getAuthToken());
        return aVar;
    }

    @Override // com.kakao.talk.core.loco.protocol.job.LocoJob
    public jq.d h() {
        return jq.d.LOGINLIST;
    }

    @Override // com.kakao.talk.core.loco.protocol.job.LocoJob
    public Object q(jq.l lVar, Continuation<? super Response> continuation) {
        Long l;
        Integer num;
        String str;
        Integer num2;
        List listEmptyList;
        List listEmptyList2;
        Boolean bool;
        Long l2;
        Long l3;
        Long l4;
        Boolean bool2;
        Integer num3;
        Integer num4;
        Long l5;
        LocoBody body = lVar.getBody();
        if (Intrinsics.e(Reflection.c(Long.class), Reflection.c(LocoBody.class))) {
            Object obj = body.getBson().get("userId");
            dA0.g gVar = obj instanceof dA0.g ? (dA0.g) obj : null;
            l = (Long) (gVar != null ? new LocoBody(gVar) : null);
        } else {
            Object obj2 = body.getBson().get("userId");
            if (!(obj2 instanceof Long)) {
                obj2 = null;
            }
            l = (Long) obj2;
        }
        if (l == null) {
            throw new NoSuchElementException("\"userId\" not found");
        }
        long jLongValue = l.longValue();
        if (Intrinsics.e(Reflection.c(Integer.class), Reflection.c(LocoBody.class))) {
            Object obj3 = body.getBson().get("revision");
            dA0.g gVar2 = obj3 instanceof dA0.g ? (dA0.g) obj3 : null;
            num = (Integer) (gVar2 != null ? new LocoBody(gVar2) : null);
        } else {
            Object obj4 = body.getBson().get("revision");
            if (!(obj4 instanceof Integer)) {
                obj4 = null;
            }
            num = (Integer) obj4;
        }
        if (Intrinsics.e(Reflection.c(String.class), Reflection.c(LocoBody.class))) {
            Object obj5 = body.getBson().get("revisionInfo");
            dA0.g gVar3 = obj5 instanceof dA0.g ? (dA0.g) obj5 : null;
            str = (String) (gVar3 != null ? new LocoBody(gVar3) : null);
        } else {
            Object obj6 = body.getBson().get("revisionInfo");
            if (!(obj6 instanceof String)) {
                obj6 = null;
            }
            str = (String) obj6;
        }
        if (Intrinsics.e(Reflection.c(Integer.class), Reflection.c(LocoBody.class))) {
            Object obj7 = body.getBson().get("mcmRevision");
            dA0.g gVar4 = obj7 instanceof dA0.g ? (dA0.g) obj7 : null;
            num2 = (Integer) (gVar4 != null ? new LocoBody(gVar4) : null);
        } else {
            Object obj8 = body.getBson().get("mcmRevision");
            if (!(obj8 instanceof Integer)) {
                obj8 = null;
            }
            num2 = (Integer) obj8;
        }
        int iIntValue = num2 != null ? num2.intValue() : 0;
        List<ChatData> listB = C3060a.b(body, "chatDatas");
        if (listB == null) {
            listB = CollectionsKt.emptyList();
        }
        if (Intrinsics.e(Reflection.c(List.class), Reflection.c(LocoBody.class))) {
            Object obj9 = body.getBson().get("delChatIds");
            dA0.g gVar5 = obj9 instanceof dA0.g ? (dA0.g) obj9 : null;
            listEmptyList = (List) (gVar5 != null ? new LocoBody(gVar5) : null);
        } else {
            Object obj10 = body.getBson().get("delChatIds");
            if (!(obj10 instanceof List)) {
                obj10 = null;
            }
            listEmptyList = (List) obj10;
        }
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        if (Intrinsics.e(Reflection.c(List.class), Reflection.c(LocoBody.class))) {
            Object obj11 = body.getBson().get("kc");
            dA0.g gVar6 = obj11 instanceof dA0.g ? (dA0.g) obj11 : null;
            listEmptyList2 = (List) (gVar6 != null ? new LocoBody(gVar6) : null);
        } else {
            Object obj12 = body.getBson().get("kc");
            if (!(obj12 instanceof List)) {
                obj12 = null;
            }
            listEmptyList2 = (List) obj12;
        }
        if (listEmptyList2 == null) {
            listEmptyList2 = CollectionsKt.emptyList();
        }
        if (Intrinsics.e(Reflection.c(Boolean.class), Reflection.c(LocoBody.class))) {
            Object obj13 = body.getBson().get("eof");
            dA0.g gVar7 = obj13 instanceof dA0.g ? (dA0.g) obj13 : null;
            bool = (Boolean) (gVar7 != null ? new LocoBody(gVar7) : null);
        } else {
            Object obj14 = body.getBson().get("eof");
            if (!(obj14 instanceof Boolean)) {
                obj14 = null;
            }
            bool = (Boolean) obj14;
        }
        boolean zBooleanValue = bool != null ? bool.booleanValue() : true;
        if (Intrinsics.e(Reflection.c(Long.class), Reflection.c(LocoBody.class))) {
            Object obj15 = body.getBson().get("lastTokenId");
            dA0.g gVar8 = obj15 instanceof dA0.g ? (dA0.g) obj15 : null;
            l2 = (Long) (gVar8 != null ? new LocoBody(gVar8) : null);
        } else {
            Object obj16 = body.getBson().get("lastTokenId");
            if (!(obj16 instanceof Long)) {
                obj16 = null;
            }
            l2 = (Long) obj16;
        }
        long jLongValue2 = l2 != null ? l2.longValue() : 0L;
        if (Intrinsics.e(Reflection.c(Long.class), Reflection.c(LocoBody.class))) {
            Object obj17 = body.getBson().get("minLogId");
            dA0.g gVar9 = obj17 instanceof dA0.g ? (dA0.g) obj17 : null;
            l3 = (Long) (gVar9 != null ? new LocoBody(gVar9) : null);
        } else {
            Object obj18 = body.getBson().get("minLogId");
            if (!(obj18 instanceof Long)) {
                obj18 = null;
            }
            l3 = (Long) obj18;
        }
        long jLongValue3 = l3 != null ? l3.longValue() : 0L;
        if (Intrinsics.e(Reflection.c(Long.class), Reflection.c(LocoBody.class))) {
            Object obj19 = body.getBson().get("pkToken");
            dA0.g gVar10 = obj19 instanceof dA0.g ? (dA0.g) obj19 : null;
            l4 = (Long) (gVar10 != null ? new LocoBody(gVar10) : null);
        } else {
            Object obj20 = body.getBson().get("pkToken");
            if (!(obj20 instanceof Long)) {
                obj20 = null;
            }
            l4 = (Long) obj20;
        }
        if (Intrinsics.e(Reflection.c(Boolean.class), Reflection.c(LocoBody.class))) {
            Object obj21 = body.getBson().get("pkUpdate");
            dA0.g gVar11 = obj21 instanceof dA0.g ? (dA0.g) obj21 : null;
            bool2 = (Boolean) (gVar11 != null ? new LocoBody(gVar11) : null);
        } else {
            Object obj22 = body.getBson().get("pkUpdate");
            if (!(obj22 instanceof Boolean)) {
                obj22 = null;
            }
            bool2 = (Boolean) obj22;
        }
        boolean zBooleanValue2 = bool2 != null ? bool2.booleanValue() : false;
        if (Intrinsics.e(Reflection.c(Integer.class), Reflection.c(LocoBody.class))) {
            Object obj23 = body.getBson().get("ltk");
            dA0.g gVar12 = obj23 instanceof dA0.g ? (dA0.g) obj23 : null;
            num3 = (Integer) (gVar12 != null ? new LocoBody(gVar12) : null);
        } else {
            Object obj24 = body.getBson().get("ltk");
            if (!(obj24 instanceof Integer)) {
                obj24 = null;
            }
            num3 = (Integer) obj24;
        }
        int iIntValue2 = num3 != null ? num3.intValue() : -1;
        if (Intrinsics.e(Reflection.c(Integer.class), Reflection.c(LocoBody.class))) {
            Object obj25 = body.getBson().get("lbk");
            dA0.g gVar13 = obj25 instanceof dA0.g ? (dA0.g) obj25 : null;
            num4 = (Integer) (gVar13 != null ? new LocoBody(gVar13) : null);
        } else {
            Object obj26 = body.getBson().get("lbk");
            if (!(obj26 instanceof Integer)) {
                obj26 = null;
            }
            num4 = (Integer) obj26;
        }
        int iIntValue3 = num4 != null ? num4.intValue() : 0;
        if (Intrinsics.e(Reflection.c(Long.class), Reflection.c(LocoBody.class))) {
            Object obj27 = body.getBson().get("lastChatId");
            dA0.g gVar14 = obj27 instanceof dA0.g ? (dA0.g) obj27 : null;
            l5 = (Long) (gVar14 != null ? new LocoBody(gVar14) : null);
        } else {
            Object obj28 = body.getBson().get("lastChatId");
            if (!(obj28 instanceof Long)) {
                obj28 = null;
            }
            l5 = (Long) obj28;
        }
        return new Response(jLongValue, num, str, iIntValue, listB, listEmptyList, listEmptyList2, zBooleanValue, jLongValue2, jLongValue3, l4, zBooleanValue2, iIntValue2, iIntValue3, l5 != null ? l5.longValue() : 0L);
    }

    @Override // com.kakao.talk.core.loco.protocol.job.LocoJob
    public boolean u(jq.m status) {
        return super.u(status) || status == jq.m.SuccessLoginFailLChatList || status == jq.m.PartialFail;
    }
}
