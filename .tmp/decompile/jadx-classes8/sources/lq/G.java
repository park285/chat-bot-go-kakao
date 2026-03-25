package lq;

import com.kakao.talk.core.loco.protocol.job.LocoJob;
import cq.OpenLink;
import cq.OpenLinkCategory;
import eq.Request;
import eq.Response;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import jq.LocoBody;
import jq.k;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: JoinInfoJob.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001BG\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t\u0012\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\t¢\u0006\u0004\b\u000e\u0010\u000fJ\u0013\u0010\u0011\u001a\u00020\u0010*\u00020\u0010H\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u0018\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\fH\u0094@¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0019\u001a\u00020\u00168TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Llq/G;", "Lcom/kakao/talk/core/loco/protocol/job/LocoJob;", "Leq/B0;", "Leq/C0;", "request", "Lqq/e;", "setting", "Lfq/g;", "client", "Lkotlin/Function1;", "Ljq/k;", "hookOnReq", "Ljq/l;", "hookOnRes", "<init>", "(Leq/B0;Lqq/e;Lfq/g;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "Ljq/k$a;", "e", "(Ljq/k$a;)Ljq/k$a;", "response", "q", "(Ljq/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljq/d;", "h", "()Ljq/d;", "method", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class G extends LocoJob<Request, Response> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G(Request request, qq.e eVar, Kz0.g gVar, Function1<? super jq.k, jq.k> function1, Function1<? super jq.l, jq.l> function12) {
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
        Long linkId = i().getLinkId();
        if (linkId != null) {
            aVar.h("li", Long.valueOf(linkId.longValue()));
        }
        Object encodedLinkId = i().getEncodedLinkId();
        if (encodedLinkId != null) {
            aVar.h("ei", encodedLinkId);
        }
        Object linkUrl = i().getLinkUrl();
        if (linkUrl != null) {
            aVar.h("lu", linkUrl);
        }
        String referer = i().getReferer();
        if (referer != null) {
            if (referer.length() <= 0) {
                referer = null;
            }
            if (referer != null) {
                aVar.h("ref", referer);
            }
        }
        Integer channelNumber = i().getChannelNumber();
        if (channelNumber != null) {
            aVar.h("cn", Integer.valueOf(channelNumber.intValue()));
        }
        Long memberId = i().getMemberId();
        if (memberId != null) {
            aVar.h("mid", Long.valueOf(memberId.longValue()));
        }
        Object verbose = i().getVerbose();
        if (verbose != null) {
            aVar.h("v", verbose);
        }
        String adid = i().getAdid();
        if (adid != null) {
            if (StringsKt__StringsKt.z0(adid)) {
                adid = null;
            }
            if (adid != null) {
                aVar.h("adid", adid);
            }
        }
        String params = i().getParams();
        if (params != null) {
            Object obj = StringsKt__StringsKt.z0(params) ? null : params;
            if (obj != null) {
                aVar.h("params", obj);
            }
        }
        return aVar;
    }

    @Override // com.kakao.talk.core.loco.protocol.job.LocoJob
    public jq.d h() {
        return jq.d.JOININFO;
    }

    @Override // com.kakao.talk.core.loco.protocol.job.LocoJob
    public Object q(jq.l lVar, Continuation<? super Response> continuation) {
        Integer num;
        Integer num2;
        Long l;
        List listEmptyList;
        Boolean bool;
        LocoBody body = lVar.getBody();
        OpenLink openLinkB = pq.n.b(body, "ol");
        if (openLinkB == null) {
            throw new NoSuchElementException("ol not found");
        }
        OpenLinkCategory openLinkCategoryB = pq.l.b(body, "category");
        if (Intrinsics.e(Reflection.c(Integer.class), Reflection.c(LocoBody.class))) {
            Object obj = body.getBson().get("mcnt");
            dA0.g gVar = obj instanceof dA0.g ? (dA0.g) obj : null;
            num = (Integer) (gVar != null ? new LocoBody(gVar) : null);
        } else {
            Object obj2 = body.getBson().get("mcnt");
            if (!(obj2 instanceof Integer)) {
                obj2 = null;
            }
            num = (Integer) obj2;
        }
        int iIntValue = num != null ? num.intValue() : -1;
        if (Intrinsics.e(Reflection.c(Integer.class), Reflection.c(LocoBody.class))) {
            Object obj3 = body.getBson().get("rt");
            dA0.g gVar2 = obj3 instanceof dA0.g ? (dA0.g) obj3 : null;
            num2 = (Integer) (gVar2 != null ? new LocoBody(gVar2) : null);
        } else {
            Object obj4 = body.getBson().get("rt");
            if (!(obj4 instanceof Integer)) {
                obj4 = null;
            }
            num2 = (Integer) obj4;
        }
        if (Intrinsics.e(Reflection.c(Long.class), Reflection.c(LocoBody.class))) {
            Object obj5 = body.getBson().get("rc");
            dA0.g gVar3 = obj5 instanceof dA0.g ? (dA0.g) obj5 : null;
            l = (Long) (gVar3 != null ? new LocoBody(gVar3) : null);
        } else {
            Object obj6 = body.getBson().get("rc");
            if (!(obj6 instanceof Long)) {
                obj6 = null;
            }
            l = (Long) obj6;
        }
        long jLongValue = l != null ? l.longValue() : 0L;
        Object obj7 = body.getBson().get("jrds");
        List list = obj7 instanceof List ? (List) obj7 : null;
        if (list == null) {
            listEmptyList = null;
            break;
        }
        List list2 = list;
        listEmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        for (Object obj8 : list2) {
            if (!(obj8 instanceof String)) {
                obj8 = null;
            }
            String str = (String) obj8;
            if (str == null) {
                listEmptyList = null;
                break;
            }
            listEmptyList.add(str);
        }
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        if (Intrinsics.e(Reflection.c(Boolean.class), Reflection.c(LocoBody.class))) {
            Object obj9 = body.getBson().get("uechk");
            dA0.g gVar4 = obj9 instanceof dA0.g ? (dA0.g) obj9 : null;
            bool = (Boolean) (gVar4 != null ? new LocoBody(gVar4) : null);
        } else {
            Object obj10 = body.getBson().get("uechk");
            bool = (Boolean) (obj10 instanceof Boolean ? obj10 : null);
        }
        return new Response(openLinkB, openLinkCategoryB, iIntValue, num2, jLongValue, listEmptyList, bool != null ? bool.booleanValue() : false, pq.r.b(body, "vr"));
    }
}
