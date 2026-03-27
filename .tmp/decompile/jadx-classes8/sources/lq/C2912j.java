package lq;

import com.kakao.talk.core.loco.protocol.job.LocoJob;
import cq.InviteInfo;
import cq.Member;
import cq.OpenLinkUser;
import cq.PubKeyInfo;
import cq.SKeyInfo;
import eq.Request;
import eq.Response;
import java.util.List;
import java.util.NoSuchElementException;
import jq.LocoBody;
import jq.k;
import jq.v;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: renamed from: lq.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChatOnRoomJob.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001BG\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t\u0012\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\t¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u0013\u0010\u0014\u001a\u00020\u0013*\u00020\u0013H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u0018\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\fH\u0094@¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001c\u001a\u00020\u00198TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Llq/j;", "Lcom/kakao/talk/core/loco/protocol/job/LocoJob;", "Leq/x;", "Leq/y;", "request", "Lqq/e;", "setting", "Lfq/g;", "client", "Lkotlin/Function1;", "Ljq/k;", "hookOnReq", "Ljq/l;", "hookOnRes", "<init>", "(Leq/x;Lqq/e;Lfq/g;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "Ljq/v;", "d", "()Ljq/v;", "Ljq/k$a;", "e", "(Ljq/k$a;)Ljq/k$a;", "response", "q", "(Ljq/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljq/d;", "h", "()Ljq/d;", "method", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C2912j extends LocoJob<Request, Response> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2912j(Request request, qq.e eVar, Kz0.g gVar, Function1<? super jq.k, jq.k> function1, Function1<? super jq.l, jq.l> function12) {
        super(request, eVar, gVar, function1, function12);
        Intrinsics.j(request, "request");
        Intrinsics.j(eVar, "setting");
        Intrinsics.j(gVar, "client");
        Intrinsics.j(function1, "hookOnReq");
        Intrinsics.j(function12, "hookOnRes");
    }

    @Override // com.kakao.talk.core.loco.protocol.job.LocoJob
    /* JADX INFO: renamed from: d */
    public jq.v getCollapsing() {
        return new v.CollapsedBy((((h().hashCode() * 31) + Long.hashCode(i().getChatId())) * 31) + Long.hashCode(i().getToken()));
    }

    @Override // com.kakao.talk.core.loco.protocol.job.LocoJob
    public k.a e(k.a aVar) {
        Intrinsics.j(aVar, "<this>");
        aVar.h("chatId", Long.valueOf(i().getChatId()));
        aVar.h("token", Long.valueOf(i().getToken()));
        if (i().getSKeyToken() != null) {
            aVar.h("st", i().getSKeyToken());
        }
        if (i().getSChatToken() != null) {
            aVar.h("sc", i().getSChatToken());
        }
        if (i().getOpenlinkProfileToken() != null) {
            aVar.h("opt", i().getOpenlinkProfileToken());
        }
        return aVar;
    }

    @Override // com.kakao.talk.core.loco.protocol.job.LocoJob
    public jq.d h() {
        return jq.d.CHATONROOM;
    }

    @Override // com.kakao.talk.core.loco.protocol.job.LocoJob
    public Object q(jq.l lVar, Continuation<? super Response> continuation) {
        Long l;
        List listEmptyList;
        List listEmptyList2;
        Long l2;
        String str;
        String str2;
        String str3;
        Long l3;
        List listEmptyList3;
        List listEmptyList4;
        Long l4;
        Boolean bool;
        String str4;
        Long l5;
        Integer num;
        Boolean bool2;
        Boolean bool3;
        Integer num2;
        String str5;
        Long l6;
        Long l7;
        Boolean bool4;
        Boolean bool5;
        Long l8;
        Integer num3;
        Integer num4;
        Long l9;
        Long l10;
        LocoBody body = lVar.getBody();
        if (Intrinsics.e(Reflection.c(Long.class), Reflection.c(LocoBody.class))) {
            Object obj = body.getBson().get("c");
            dA0.g gVar = obj instanceof dA0.g ? (dA0.g) obj : null;
            l = (Long) (gVar != null ? new LocoBody(gVar) : null);
        } else {
            Object obj2 = body.getBson().get("c");
            if (!(obj2 instanceof Long)) {
                obj2 = null;
            }
            l = (Long) obj2;
        }
        if (l == null) {
            throw new NoSuchElementException("\"c\" not found");
        }
        long jLongValue = l.longValue();
        if (Intrinsics.e(Reflection.c(List.class), Reflection.c(LocoBody.class))) {
            Object obj3 = body.getBson().get("cbi");
            dA0.g gVar2 = obj3 instanceof dA0.g ? (dA0.g) obj3 : null;
            listEmptyList = (List) (gVar2 != null ? new LocoBody(gVar2) : null);
        } else {
            Object obj4 = body.getBson().get("cbi");
            if (!(obj4 instanceof List)) {
                obj4 = null;
            }
            listEmptyList = (List) obj4;
        }
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        List<Member> listB = pq.j.b(body, "m");
        if (listB == null) {
            listB = CollectionsKt.emptyList();
        }
        if (Intrinsics.e(Reflection.c(List.class), Reflection.c(LocoBody.class))) {
            Object obj5 = body.getBson().get("mi");
            dA0.g gVar3 = obj5 instanceof dA0.g ? (dA0.g) obj5 : null;
            listEmptyList2 = (List) (gVar3 != null ? new LocoBody(gVar3) : null);
        } else {
            Object obj6 = body.getBson().get("mi");
            if (!(obj6 instanceof List)) {
                obj6 = null;
            }
            listEmptyList2 = (List) obj6;
        }
        if (listEmptyList2 == null) {
            listEmptyList2 = CollectionsKt.emptyList();
        }
        if (Intrinsics.e(Reflection.c(Long.class), Reflection.c(LocoBody.class))) {
            Object obj7 = body.getBson().get("l");
            dA0.g gVar4 = obj7 instanceof dA0.g ? (dA0.g) obj7 : null;
            l2 = (Long) (gVar4 != null ? new LocoBody(gVar4) : null);
        } else {
            Object obj8 = body.getBson().get("l");
            if (!(obj8 instanceof Long)) {
                obj8 = null;
            }
            l2 = (Long) obj8;
        }
        long jLongValue2 = l2 != null ? l2.longValue() : 0L;
        if (Intrinsics.e(Reflection.c(String.class), Reflection.c(LocoBody.class))) {
            Object obj9 = body.getBson().get("t");
            dA0.g gVar5 = obj9 instanceof dA0.g ? (dA0.g) obj9 : null;
            str = (String) (gVar5 != null ? new LocoBody(gVar5) : null);
        } else {
            Object obj10 = body.getBson().get("t");
            if (!(obj10 instanceof String)) {
                obj10 = null;
            }
            str = (String) obj10;
        }
        if (Intrinsics.e(Reflection.c(String.class), Reflection.c(LocoBody.class))) {
            Object obj11 = body.getBson().get("r");
            dA0.g gVar6 = obj11 instanceof dA0.g ? (dA0.g) obj11 : null;
            str2 = (String) (gVar6 != null ? new LocoBody(gVar6) : null);
        } else {
            Object obj12 = body.getBson().get("r");
            if (!(obj12 instanceof String)) {
                obj12 = null;
            }
            str2 = (String) obj12;
        }
        if (Intrinsics.e(Reflection.c(String.class), Reflection.c(LocoBody.class))) {
            Object obj13 = body.getBson().get("mr");
            dA0.g gVar7 = obj13 instanceof dA0.g ? (dA0.g) obj13 : null;
            str3 = (String) (gVar7 != null ? new LocoBody(gVar7) : null);
        } else {
            Object obj14 = body.getBson().get("mr");
            if (!(obj14 instanceof String)) {
                obj14 = null;
            }
            str3 = (String) obj14;
        }
        if (Intrinsics.e(Reflection.c(Long.class), Reflection.c(LocoBody.class))) {
            Object obj15 = body.getBson().get("msr");
            dA0.g gVar8 = obj15 instanceof dA0.g ? (dA0.g) obj15 : null;
            l3 = (Long) (gVar8 != null ? new LocoBody(gVar8) : null);
        } else {
            Object obj16 = body.getBson().get("msr");
            if (!(obj16 instanceof Long)) {
                obj16 = null;
            }
            l3 = (Long) obj16;
        }
        long jLongValue3 = l3 != null ? l3.longValue() : 0L;
        if (Intrinsics.e(Reflection.c(List.class), Reflection.c(LocoBody.class))) {
            Object obj17 = body.getBson().get("a");
            dA0.g gVar9 = obj17 instanceof dA0.g ? (dA0.g) obj17 : null;
            listEmptyList3 = (List) (gVar9 != null ? new LocoBody(gVar9) : null);
        } else {
            Object obj18 = body.getBson().get("a");
            if (!(obj18 instanceof List)) {
                obj18 = null;
            }
            listEmptyList3 = (List) obj18;
        }
        if (listEmptyList3 == null) {
            listEmptyList3 = CollectionsKt.emptyList();
        }
        if (Intrinsics.e(Reflection.c(List.class), Reflection.c(LocoBody.class))) {
            Object obj19 = body.getBson().get("w");
            dA0.g gVar10 = obj19 instanceof dA0.g ? (dA0.g) obj19 : null;
            listEmptyList4 = (List) (gVar10 != null ? new LocoBody(gVar10) : null);
        } else {
            Object obj20 = body.getBson().get("w");
            if (!(obj20 instanceof List)) {
                obj20 = null;
            }
            listEmptyList4 = (List) obj20;
        }
        if (listEmptyList4 == null) {
            listEmptyList4 = CollectionsKt.emptyList();
        }
        if (Intrinsics.e(Reflection.c(Long.class), Reflection.c(LocoBody.class))) {
            Object obj21 = body.getBson().get("o");
            dA0.g gVar11 = obj21 instanceof dA0.g ? (dA0.g) obj21 : null;
            l4 = (Long) (gVar11 != null ? new LocoBody(gVar11) : null);
        } else {
            Object obj22 = body.getBson().get("o");
            if (!(obj22 instanceof Long)) {
                obj22 = null;
            }
            l4 = (Long) obj22;
        }
        long jLongValue4 = l4 != null ? l4.longValue() : 0L;
        if (Intrinsics.e(Reflection.c(Boolean.class), Reflection.c(LocoBody.class))) {
            Object obj23 = body.getBson().get("f");
            dA0.g gVar12 = obj23 instanceof dA0.g ? (dA0.g) obj23 : null;
            bool = (Boolean) (gVar12 != null ? new LocoBody(gVar12) : null);
        } else {
            Object obj24 = body.getBson().get("f");
            if (!(obj24 instanceof Boolean)) {
                obj24 = null;
            }
            bool = (Boolean) obj24;
        }
        boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
        if (Intrinsics.e(Reflection.c(String.class), Reflection.c(LocoBody.class))) {
            Object obj25 = body.getBson().get("pct");
            dA0.g gVar13 = obj25 instanceof dA0.g ? (dA0.g) obj25 : null;
            str4 = (String) (gVar13 != null ? new LocoBody(gVar13) : null);
        } else {
            Object obj26 = body.getBson().get("pct");
            if (!(obj26 instanceof String)) {
                obj26 = null;
            }
            str4 = (String) obj26;
        }
        String str6 = str4;
        if (Intrinsics.e(Reflection.c(Long.class), Reflection.c(LocoBody.class))) {
            Object obj27 = body.getBson().get("sc");
            dA0.g gVar14 = obj27 instanceof dA0.g ? (dA0.g) obj27 : null;
            l5 = (Long) (gVar14 != null ? new LocoBody(gVar14) : null);
        } else {
            Object obj28 = body.getBson().get("sc");
            if (!(obj28 instanceof Long)) {
                obj28 = null;
            }
            l5 = (Long) obj28;
        }
        long jLongValue5 = l5 != null ? l5.longValue() : 0L;
        SKeyInfo sKeyInfoB = pq.q.b(body, "si");
        List<PubKeyInfo> listB2 = pq.p.b(body, "pi");
        if (listB2 == null) {
            listB2 = CollectionsKt.emptyList();
        }
        OpenLinkUser openLinkUserB = pq.o.b(body, "olu");
        List<PubKeyInfo> list = listB2;
        if (Intrinsics.e(Reflection.c(Integer.class), Reflection.c(LocoBody.class))) {
            Object obj29 = body.getBson().get("otk");
            dA0.g gVar15 = obj29 instanceof dA0.g ? (dA0.g) obj29 : null;
            num = (Integer) (gVar15 != null ? new LocoBody(gVar15) : null);
        } else {
            Object obj30 = body.getBson().get("otk");
            if (!(obj30 instanceof Integer)) {
                obj30 = null;
            }
            num = (Integer) obj30;
        }
        int iIntValue = num != null ? num.intValue() : 0;
        if (Intrinsics.e(Reflection.c(Boolean.class), Reflection.c(LocoBody.class))) {
            Object obj31 = body.getBson().get("notiRead");
            dA0.g gVar16 = obj31 instanceof dA0.g ? (dA0.g) obj31 : null;
            bool2 = (Boolean) (gVar16 != null ? new LocoBody(gVar16) : null);
        } else {
            Object obj32 = body.getBson().get("notiRead");
            if (!(obj32 instanceof Boolean)) {
                obj32 = null;
            }
            bool2 = (Boolean) obj32;
        }
        boolean zBooleanValue2 = bool2 != null ? bool2.booleanValue() : true;
        if (Intrinsics.e(Reflection.c(Boolean.class), Reflection.c(LocoBody.class))) {
            Object obj33 = body.getBson().get("ef");
            dA0.g gVar17 = obj33 instanceof dA0.g ? (dA0.g) obj33 : null;
            bool3 = (Boolean) (gVar17 != null ? new LocoBody(gVar17) : null);
        } else {
            Object obj34 = body.getBson().get("ef");
            if (!(obj34 instanceof Boolean)) {
                obj34 = null;
            }
            bool3 = (Boolean) obj34;
        }
        boolean zBooleanValue3 = bool3 != null ? bool3.booleanValue() : true;
        List<InviteInfo> listB3 = pq.h.b(body, "ii");
        if (listB3 == null) {
            listB3 = CollectionsKt.emptyList();
        }
        boolean z = zBooleanValue3;
        if (Intrinsics.e(Reflection.c(Integer.class), Reflection.c(LocoBody.class))) {
            Object obj35 = body.getBson().get("mt");
            dA0.g gVar18 = obj35 instanceof dA0.g ? (dA0.g) obj35 : null;
            num2 = (Integer) (gVar18 != null ? new LocoBody(gVar18) : null);
        } else {
            Object obj36 = body.getBson().get("mt");
            if (!(obj36 instanceof Integer)) {
                obj36 = null;
            }
            num2 = (Integer) obj36;
        }
        int iIntValue2 = num2 != null ? num2.intValue() : 0;
        if (Intrinsics.e(Reflection.c(String.class), Reflection.c(LocoBody.class))) {
            Object obj37 = body.getBson().get("cs");
            dA0.g gVar19 = obj37 instanceof dA0.g ? (dA0.g) obj37 : null;
            str5 = (String) (gVar19 != null ? new LocoBody(gVar19) : null);
        } else {
            Object obj38 = body.getBson().get("cs");
            if (!(obj38 instanceof String)) {
                obj38 = null;
            }
            str5 = (String) obj38;
        }
        int i = iIntValue2;
        if (Intrinsics.e(Reflection.c(Long.class), Reflection.c(LocoBody.class))) {
            Object obj39 = body.getBson().get("csr");
            dA0.g gVar20 = obj39 instanceof dA0.g ? (dA0.g) obj39 : null;
            l6 = (Long) (gVar20 != null ? new LocoBody(gVar20) : null);
        } else {
            Object obj40 = body.getBson().get("csr");
            if (!(obj40 instanceof Long)) {
                obj40 = null;
            }
            l6 = (Long) obj40;
        }
        long jLongValue6 = l6 != null ? l6.longValue() : 0L;
        if (Intrinsics.e(Reflection.c(Long.class), Reflection.c(LocoBody.class))) {
            Object obj41 = body.getBson().get("sui");
            dA0.g gVar21 = obj41 instanceof dA0.g ? (dA0.g) obj41 : null;
            l7 = (Long) (gVar21 != null ? new LocoBody(gVar21) : null);
        } else {
            Object obj42 = body.getBson().get("sui");
            if (!(obj42 instanceof Long)) {
                obj42 = null;
            }
            l7 = (Long) obj42;
        }
        long jLongValue7 = l7 != null ? l7.longValue() : 0L;
        if (Intrinsics.e(Reflection.c(Boolean.class), Reflection.c(LocoBody.class))) {
            Object obj43 = body.getBson().get("dlm");
            dA0.g gVar22 = obj43 instanceof dA0.g ? (dA0.g) obj43 : null;
            bool4 = (Boolean) (gVar22 != null ? new LocoBody(gVar22) : null);
        } else {
            Object obj44 = body.getBson().get("dlm");
            if (!(obj44 instanceof Boolean)) {
                obj44 = null;
            }
            bool4 = (Boolean) obj44;
        }
        boolean zBooleanValue4 = bool4 != null ? bool4.booleanValue() : false;
        if (Intrinsics.e(Reflection.c(Boolean.class), Reflection.c(LocoBody.class))) {
            Object obj45 = body.getBson().get("adOn");
            dA0.g gVar23 = obj45 instanceof dA0.g ? (dA0.g) obj45 : null;
            bool5 = (Boolean) (gVar23 != null ? new LocoBody(gVar23) : null);
        } else {
            Object obj46 = body.getBson().get("adOn");
            if (!(obj46 instanceof Boolean)) {
                obj46 = null;
            }
            bool5 = (Boolean) obj46;
        }
        boolean zBooleanValue5 = bool5 != null ? bool5.booleanValue() : false;
        if (Intrinsics.e(Reflection.c(Long.class), Reflection.c(LocoBody.class))) {
            Object obj47 = body.getBson().get("updateFeedLogId");
            dA0.g gVar24 = obj47 instanceof dA0.g ? (dA0.g) obj47 : null;
            l8 = (Long) (gVar24 != null ? new LocoBody(gVar24) : null);
        } else {
            Object obj48 = body.getBson().get("updateFeedLogId");
            if (!(obj48 instanceof Long)) {
                obj48 = null;
            }
            l8 = (Long) obj48;
        }
        long jLongValue8 = l8 != null ? l8.longValue() : 0L;
        if (Intrinsics.e(Reflection.c(Integer.class), Reflection.c(LocoBody.class))) {
            Object obj49 = body.getBson().get("msgTtl");
            dA0.g gVar25 = obj49 instanceof dA0.g ? (dA0.g) obj49 : null;
            num3 = (Integer) (gVar25 != null ? new LocoBody(gVar25) : null);
        } else {
            Object obj50 = body.getBson().get("msgTtl");
            if (!(obj50 instanceof Integer)) {
                obj50 = null;
            }
            num3 = (Integer) obj50;
        }
        Integer num5 = num3;
        if (Intrinsics.e(Reflection.c(Integer.class), Reflection.c(LocoBody.class))) {
            Object obj51 = body.getBson().get("ti");
            dA0.g gVar26 = obj51 instanceof dA0.g ? (dA0.g) obj51 : null;
            num4 = (Integer) (gVar26 != null ? new LocoBody(gVar26) : null);
        } else {
            Object obj52 = body.getBson().get("ti");
            if (!(obj52 instanceof Integer)) {
                obj52 = null;
            }
            num4 = (Integer) obj52;
        }
        int iIntValue3 = num4 != null ? num4.intValue() : 0;
        if (Intrinsics.e(Reflection.c(Long.class), Reflection.c(LocoBody.class))) {
            Object obj53 = body.getBson().get("ca");
            dA0.g gVar27 = obj53 instanceof dA0.g ? (dA0.g) obj53 : null;
            l9 = (Long) (gVar27 != null ? new LocoBody(gVar27) : null);
        } else {
            Object obj54 = body.getBson().get("ca");
            if (!(obj54 instanceof Long)) {
                obj54 = null;
            }
            l9 = (Long) obj54;
        }
        if (Intrinsics.e(Reflection.c(Long.class), Reflection.c(LocoBody.class))) {
            Object obj55 = body.getBson().get("u");
            dA0.g gVar28 = obj55 instanceof dA0.g ? (dA0.g) obj55 : null;
            l10 = (Long) (gVar28 != null ? new LocoBody(gVar28) : null);
        } else {
            Object obj56 = body.getBson().get("u");
            if (!(obj56 instanceof Long)) {
                obj56 = null;
            }
            l10 = (Long) obj56;
        }
        return new Response(jLongValue, listEmptyList, listB, listEmptyList2, jLongValue2, str, str2, str3, jLongValue3, listEmptyList3, listEmptyList4, jLongValue4, zBooleanValue, str6, jLongValue5, sKeyInfoB, list, openLinkUserB, iIntValue, zBooleanValue2, z, listB3, i, str5, jLongValue6, jLongValue7, zBooleanValue4, zBooleanValue5, jLongValue8, num5, iIntValue3, l9, l10);
    }
}
