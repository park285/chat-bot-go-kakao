package lq;

import com.kakao.talk.core.loco.protocol.job.LocoJob;
import cq.OpenLink;
import eq.Request;
import eq.Response;
import java.util.NoSuchElementException;
import jq.LocoBody;
import jq.k;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: renamed from: lq.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CreateLinkJob.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001BG\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t\u0012\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\t¢\u0006\u0004\b\u000e\u0010\u000fJ\u0013\u0010\u0011\u001a\u00020\u0010*\u00020\u0010H\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u0018\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\fH\u0094@¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0019\u001a\u00020\u00168TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Llq/m;", "Lcom/kakao/talk/core/loco/protocol/job/LocoJob;", "Leq/L;", "Leq/M;", "request", "Lqq/e;", "setting", "Lfq/g;", "client", "Lkotlin/Function1;", "Ljq/k;", "hookOnReq", "Ljq/l;", "hookOnRes", "<init>", "(Leq/L;Lqq/e;Lfq/g;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "Ljq/k$a;", "e", "(Ljq/k$a;)Ljq/k$a;", "response", "q", "(Ljq/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljq/d;", "h", "()Ljq/d;", "method", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C2915m extends LocoJob<Request, Response> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2915m(Request request, qq.e eVar, Kz0.g gVar, Function1<? super jq.k, jq.k> function1, Function1<? super jq.l, jq.l> function12) {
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
        aVar.h("ri", Long.valueOf(i().getRequestId()));
        String linkName = i().getLinkName();
        if (linkName != null && !StringsKt__StringsKt.z0(linkName)) {
            aVar.h("ln", i().getLinkName());
        }
        aVar.h("ptp", Integer.valueOf(i().getProfileType()));
        String nickName = i().getNickName();
        if (nickName != null && !StringsKt__StringsKt.z0(nickName)) {
            aVar.h("nn", i().getNickName());
        }
        String profileImagePath = i().getProfileImagePath();
        if (profileImagePath != null && !StringsKt__StringsKt.z0(profileImagePath)) {
            aVar.h("pp", i().getProfileImagePath());
        }
        if (i().getProfileLinkId() != null) {
            aVar.h("pli", i().getProfileLinkId());
        }
        String linkImagePath = i().getLinkImagePath();
        if (linkImagePath != null && !StringsKt__StringsKt.z0(linkImagePath)) {
            aVar.h("lip", i().getLinkImagePath());
        }
        aVar.h("lt", Integer.valueOf(i().getLinkType()));
        String verbose = i().getVerbose();
        if (verbose != null && !StringsKt__StringsKt.z0(verbose)) {
            aVar.h("v", i().getVerbose());
        }
        String referer = i().getReferer();
        if (referer != null && !StringsKt__StringsKt.z0(referer)) {
            aVar.h("ref", i().getReferer());
        }
        if (i().getDomainId() > 0) {
            aVar.h("did", Long.valueOf(i().getDomainId()));
        }
        aVar.h("aptp", Boolean.valueOf(i().getAllProfileTypeJoinable()));
        String description = i().getDescription();
        if (description == null) {
            description = "";
        }
        aVar.h("desc", description);
        aVar.h("sc", Boolean.valueOf(i().getSearchable()));
        if (i().getProfileContent() != null) {
            aVar.h("pfc", i().getProfileContent());
        }
        String joinRequirements = i().getJoinRequirements();
        if (joinRequirements != null && !StringsKt__StringsKt.z0(joinRequirements)) {
            aVar.h("jrs", i().getJoinRequirements());
        }
        if (i().getCategoryId() > -1) {
            aVar.h("categoryId", Long.valueOf(i().getCategoryId()));
        }
        if (!StringsKt__StringsKt.z0(i().getAdid())) {
            aVar.h("adid", i().getAdid());
        }
        return aVar;
    }

    @Override // com.kakao.talk.core.loco.protocol.job.LocoJob
    public jq.d h() {
        return jq.d.CREATELINK;
    }

    @Override // com.kakao.talk.core.loco.protocol.job.LocoJob
    public Object q(jq.l lVar, Continuation<? super Response> continuation) {
        LocoBody body = lVar.getBody();
        OpenLink openLinkB = pq.n.b(body, "ol");
        if (openLinkB != null) {
            return new Response(openLinkB, pq.g.b(body, "chatRoom"), pq.l.b(body, "category"));
        }
        throw new NoSuchElementException("ol not found");
    }
}
