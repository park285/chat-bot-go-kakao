package lq;

import com.kakao.talk.core.loco.protocol.job.LocoJob;
import cq.ChatRoom;
import cq.OpenLink;
import cq.OpenLinkUser;
import eq.Request;
import eq.Response;
import java.util.Map;
import java.util.NoSuchElementException;
import jq.LocoBody;
import jq.k;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: JoinLinkJob.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001BG\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t\u0012\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\t¢\u0006\u0004\b\u000e\u0010\u000fJ\u0013\u0010\u0011\u001a\u00020\u0010*\u00020\u0010H\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u0018\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\fH\u0094@¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0019\u001a\u00020\u00168TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Llq/H;", "Lcom/kakao/talk/core/loco/protocol/job/LocoJob;", "Leq/D0;", "Leq/E0;", "request", "Lqq/e;", "setting", "Lfq/g;", "client", "Lkotlin/Function1;", "Ljq/k;", "hookOnReq", "Ljq/l;", "hookOnRes", "<init>", "(Leq/D0;Lqq/e;Lfq/g;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "Ljq/k$a;", "e", "(Ljq/k$a;)Ljq/k$a;", "response", "q", "(Ljq/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljq/d;", "h", "()Ljq/d;", "method", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class H extends LocoJob<Request, Response> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H(Request request, qq.e eVar, Kz0.g gVar, Function1<? super jq.k, jq.k> function1, Function1<? super jq.l, jq.l> function12) {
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
        aVar.h("li", Long.valueOf(i().getLinkId()));
        String referer = i().getReferer();
        if (referer != null && !StringsKt__StringsKt.z0(referer)) {
            aVar.h("ref", i().getReferer());
        }
        String ticket = i().getTicket();
        if (ticket != null && !StringsKt__StringsKt.z0(ticket)) {
            aVar.h("tk", i().getTicket());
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
        if (!StringsKt__StringsKt.z0(i().getAdid())) {
            aVar.h("adid", i().getAdid());
        }
        String params = i().getParams();
        if (params != null && !StringsKt__StringsKt.z0(params)) {
            aVar.h("params", i().getParams());
        }
        return aVar;
    }

    @Override // com.kakao.talk.core.loco.protocol.job.LocoJob
    public jq.d h() {
        return jq.d.JOINLINK;
    }

    @Override // com.kakao.talk.core.loco.protocol.job.LocoJob
    public Object q(jq.l lVar, Continuation<? super Response> continuation) {
        LocoBody body = lVar.getBody();
        Map map = body.getBson().toMap();
        Intrinsics.h(map, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any>");
        ChatRoom chatRoomB = pq.g.b(body, "chatRoom");
        if (chatRoomB == null) {
            throw new NoSuchElementException("chatRoom not found");
        }
        OpenLink openLinkB = pq.n.b(body, "ol");
        if (openLinkB == null) {
            throw new NoSuchElementException("ol not found");
        }
        OpenLinkUser openLinkUserB = pq.o.b(body, "olu");
        if (openLinkUserB != null) {
            return new Response(map, chatRoomB, openLinkB, openLinkUserB, pq.d.b(body, "chatLog"));
        }
        throw new NoSuchElementException("olu not found");
    }
}
