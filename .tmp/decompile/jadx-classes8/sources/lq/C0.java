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
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: UpdateLinkJob.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001BG\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t\u0012\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\t¢\u0006\u0004\b\u000e\u0010\u000fJ\u0013\u0010\u0011\u001a\u00020\u0010*\u00020\u0010H\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u0018\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\fH\u0094@¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0019\u001a\u00020\u00168TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Llq/C0;", "Lcom/kakao/talk/core/loco/protocol/job/LocoJob;", "Leq/L2;", "Leq/M2;", "request", "Lqq/e;", "setting", "Lfq/g;", "client", "Lkotlin/Function1;", "Ljq/k;", "hookOnReq", "Ljq/l;", "hookOnRes", "<init>", "(Leq/L2;Lqq/e;Lfq/g;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "Ljq/k$a;", "e", "(Ljq/k$a;)Ljq/k$a;", "response", "q", "(Ljq/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljq/d;", "h", "()Ljq/d;", "method", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C0 extends LocoJob<Request, Response> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0(Request request, qq.e eVar, Kz0.g gVar, Function1<? super jq.k, jq.k> function1, Function1<? super jq.l, jq.l> function12) {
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
        aVar.h("li", i().getLinkId());
        String linkName = i().getLinkName();
        if (linkName != null && !StringsKt__StringsKt.z0(linkName)) {
            aVar.h("ln", i().getLinkName());
        }
        Object linkImagePath = i().getLinkImagePath();
        if (linkImagePath != null) {
            aVar.h("lip", linkImagePath);
        }
        Object pushAlert = i().getPushAlert();
        if (pushAlert != null) {
            aVar.h("pa", pushAlert);
        }
        Integer multiChatMemberLimit = i().getMultiChatMemberLimit();
        if ((multiChatMemberLimit == null || multiChatMemberLimit.intValue() != -1) && i().getMultiChatMemberLimit() != null) {
            aVar.h("ml", i().getMultiChatMemberLimit());
        }
        Integer directChatLimit = i().getDirectChatLimit();
        if ((directChatLimit == null || directChatLimit.intValue() != -1) && i().getDirectChatLimit() != null) {
            aVar.h("dcl", i().getDirectChatLimit());
        }
        Object active = i().getActive();
        if (active != null) {
            aVar.h("ac", active);
        }
        String passcode = i().getPasscode();
        if (passcode != null) {
            if (StringsKt__StringsKt.z0(passcode)) {
                passcode = "";
            }
            aVar.h("pc", passcode);
        }
        Object description = i().getDescription();
        if (description != null) {
            aVar.h("desc", description);
        }
        Object searchable = i().getSearchable();
        if (searchable != null) {
            aVar.h("sc", searchable);
        }
        if (!StringsKt__StringsKt.z0(i().getAdid())) {
            aVar.h("adid", i().getAdid());
        }
        Object cardContent = i().getCardContent();
        if (cardContent != null) {
            aVar.h("cc", cardContent);
        }
        String cardId = i().getCardId();
        if (cardId != null && !StringsKt__StringsKt.z0(cardId)) {
            aVar.h("ci", i().getCardId());
        }
        Object profileContent = i().getProfileContent();
        if (profileContent != null) {
            aVar.h("pfc", profileContent);
        }
        Object guestVoiceRoom = i().getGuestVoiceRoom();
        if (guestVoiceRoom != null) {
            aVar.h("gvr", guestVoiceRoom);
        }
        Long categoryId = i().getCategoryId();
        if (categoryId == null || categoryId.longValue() != -1) {
            aVar.h("categoryId", i().getCategoryId());
        }
        Object linkWritable = i().getLinkWritable();
        if (linkWritable != null) {
            aVar.h("linkWritable", linkWritable);
        }
        Object disabledStaffAllMention = i().getDisabledStaffAllMention();
        if (disabledStaffAllMention != null) {
            aVar.h("disabledStaffAllMention", disabledStaffAllMention);
        }
        Object disabledAutoHide = i().getDisabledAutoHide();
        if (disabledAutoHide != null) {
            aVar.h("disabledAutoHide", disabledAutoHide);
        }
        Object guestUrlAccess = i().getGuestUrlAccess();
        if (guestUrlAccess != null) {
            aVar.h("guestUrlAccess", guestUrlAccess);
        }
        return aVar;
    }

    @Override // com.kakao.talk.core.loco.protocol.job.LocoJob
    public jq.d h() {
        return jq.d.UPDATELINK;
    }

    @Override // com.kakao.talk.core.loco.protocol.job.LocoJob
    public Object q(jq.l lVar, Continuation<? super Response> continuation) {
        LocoBody body = lVar.getBody();
        OpenLink openLinkB = pq.n.b(body, "ol");
        if (openLinkB != null) {
            return new Response(openLinkB, pq.l.b(body, "category"));
        }
        throw new NoSuchElementException("ol not found");
    }
}
