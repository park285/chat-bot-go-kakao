package com.kakao.talk.core.loco.model.protocol;

import Kp.d;
import com.kakao.talk.core.loco.model.protocol.GetConf;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.collections.i;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;

/* JADX INFO: compiled from: GetConf.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0018\u0010\u0004\u001a\u00020\u0001*\u00020\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003\"\u0018\u0010\u0004\u001a\u00020\u0006*\u00020\u00058@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b\"\u0018\u0010\r\u001a\u00020\n*\u00020\t8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f\"\u0018\u0010\u000f\u001a\u00020\n*\u00020\t8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\f\"\u0018\u0010\u0004\u001a\u00020\u0011*\u00020\u00108@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013\"\u0018\u0010\u0004\u001a\u00020\u0015*\u00020\u00148@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017\"\u0018\u0010\u0004\u001a\u00020\u0019*\u00020\u00188@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/kakao/talk/core/loco/model/protocol/GetConf$Response$Companion;", "Lcom/kakao/talk/core/loco/model/protocol/GetConf$Response;", "e", "(Lcom/kakao/talk/core/loco/model/protocol/GetConf$Response$Companion;)Lcom/kakao/talk/core/loco/model/protocol/GetConf$Response;", "Default", "Lcom/kakao/talk/core/loco/model/protocol/GetConf$Response$TicketInfo$Companion;", "Lcom/kakao/talk/core/loco/model/protocol/GetConf$Response$TicketInfo;", "b", "(Lcom/kakao/talk/core/loco/model/protocol/GetConf$Response$TicketInfo$Companion;)Lcom/kakao/talk/core/loco/model/protocol/GetConf$Response$TicketInfo;", "Lcom/kakao/talk/core/loco/model/protocol/GetConf$Response$ConnInfo$Companion;", "Lcom/kakao/talk/core/loco/model/protocol/GetConf$Response$ConnInfo;", "f", "(Lcom/kakao/talk/core/loco/model/protocol/GetConf$Response$ConnInfo$Companion;)Lcom/kakao/talk/core/loco/model/protocol/GetConf$Response$ConnInfo;", "DefaultForCellular", "g", "DefaultForWifi", "Lcom/kakao/talk/core/loco/model/protocol/GetConf$Response$TrailerInfo$Companion;", "Lcom/kakao/talk/core/loco/model/protocol/GetConf$Response$TrailerInfo;", "d", "(Lcom/kakao/talk/core/loco/model/protocol/GetConf$Response$TrailerInfo$Companion;)Lcom/kakao/talk/core/loco/model/protocol/GetConf$Response$TrailerInfo;", "Lcom/kakao/talk/core/loco/model/protocol/GetConf$Response$TrailerHighInfo$Companion;", "Lcom/kakao/talk/core/loco/model/protocol/GetConf$Response$TrailerHighInfo;", "c", "(Lcom/kakao/talk/core/loco/model/protocol/GetConf$Response$TrailerHighInfo$Companion;)Lcom/kakao/talk/core/loco/model/protocol/GetConf$Response$TrailerHighInfo;", "Lcom/kakao/talk/core/loco/model/protocol/GetConf$Response$EtcInfo$Companion;", "Lcom/kakao/talk/core/loco/model/protocol/GetConf$Response$EtcInfo;", "a", "(Lcom/kakao/talk/core/loco/model/protocol/GetConf$Response$EtcInfo$Companion;)Lcom/kakao/talk/core/loco/model/protocol/GetConf$Response$EtcInfo;", "loco_realRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class a {

    /* JADX INFO: renamed from: com.kakao.talk.core.loco.model.protocol.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: GetConf.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class C0276a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[d.values().length];
            try {
                iArr[d.Sandbox.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[d.Alpha.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[d.Beta.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[d.Cbt.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[d.Real.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            a = iArr;
        }
    }

    public static final GetConf.Response.EtcInfo a(GetConf.Response.EtcInfo.Companion companion) {
        Intrinsics.j(companion, "<this>");
        Duration.Companion companion2 = Duration.D;
        DurationUnit durationUnit = DurationUnit.SECONDS;
        return new GetConf.Response.EtcInfo(Duration.R(DurationKt.s(7200, durationUnit), durationUnit), Duration.R(DurationKt.s(10, durationUnit), durationUnit), i.listOf("nettest.kakao.com"), i.listOf("nettest.kakao.com"), "");
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final GetConf.Response.TicketInfo b(GetConf.Response.TicketInfo.Companion companion) throws NoWhenBranchMatchedException {
        List listListOf;
        List listListOf2;
        Intrinsics.j(companion, "<this>");
        d.Companion companion2 = d.INSTANCE;
        d dVarA = companion2.a();
        int[] iArr = C0276a.a;
        int i = iArr[dVarA.ordinal()];
        if (i == 1) {
            listListOf = i.listOf("ticket-sandbox.kakao.com");
        } else if (i == 2) {
            listListOf = i.listOf("ticket-alpha.devel.kakao.com");
        } else if (i == 3) {
            listListOf = i.listOf("ticket-beta.devel.kakao.com");
        } else if (i == 4) {
            listListOf = i.listOf("ticket-cbt.kakao.com");
        } else {
            if (i != 5) {
                throw new NoWhenBranchMatchedException();
            }
            listListOf = i.listOf("ticket-loco.kakao.com");
        }
        int i2 = iArr[companion2.a().ordinal()];
        if (i2 == 1) {
            listListOf2 = i.listOf("ticket-sandbox.kakao.com");
        } else if (i2 == 2) {
            listListOf2 = i.listOf("ticket-alpha.devel.kakao.com");
        } else if (i2 == 3) {
            listListOf2 = i.listOf("ticket-beta.devel.kakao.com");
        } else if (i2 == 4) {
            listListOf2 = i.listOf("ticket-cbt.kakao.com");
        } else {
            if (i2 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            listListOf2 = i.listOf("ticket-loco.kakao.com");
        }
        return new GetConf.Response.TicketInfo(listListOf, listListOf2);
    }

    public static final GetConf.Response.TrailerHighInfo c(GetConf.Response.TrailerHighInfo.Companion companion) {
        Intrinsics.j(companion, "<this>");
        return new GetConf.Response.TrailerHighInfo(8196000, 1080);
    }

    public static final GetConf.Response.TrailerInfo d(GetConf.Response.TrailerInfo.Companion companion) {
        Intrinsics.j(companion, "<this>");
        Duration.Companion companion2 = Duration.D;
        DurationUnit durationUnit = DurationUnit.SECONDS;
        return new GetConf.Response.TrailerInfo(Duration.R(DurationKt.s(7200, durationUnit), durationUnit), 960, 40, 1280, 90, 2, 2, 512000, 3145728, 15728640, 314572800, 2457600, 480, Duration.R(DurationKt.s(14, DurationUnit.DAYS), durationUnit));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final GetConf.Response e(GetConf.Response.Companion companion) throws NoWhenBranchMatchedException {
        Intrinsics.j(companion, "<this>");
        GetConf.Response.TicketInfo ticketInfoB = b(GetConf.Response.TicketInfo.INSTANCE);
        GetConf.Response.ConnInfo.Companion companion2 = GetConf.Response.ConnInfo.INSTANCE;
        return new GetConf.Response(0, ticketInfoB, f(companion2), g(companion2), d(GetConf.Response.TrailerInfo.INSTANCE), c(GetConf.Response.TrailerHighInfo.INSTANCE), a(GetConf.Response.EtcInfo.INSTANCE));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final GetConf.Response.ConnInfo f(GetConf.Response.ConnInfo.Companion companion) throws NoWhenBranchMatchedException {
        List listListOf;
        Intrinsics.j(companion, "<this>");
        Duration.Companion companion2 = Duration.D;
        DurationUnit durationUnit = DurationUnit.SECONDS;
        int iR = Duration.R(DurationKt.s(300, durationUnit), durationUnit);
        int iR2 = Duration.R(DurationKt.s(1200, durationUnit), durationUnit);
        int iR3 = Duration.R(DurationKt.s(180, durationUnit), durationUnit);
        int iR4 = Duration.R(DurationKt.s(15, durationUnit), durationUnit);
        int iR5 = Duration.R(DurationKt.s(20, durationUnit), durationUnit);
        int iR6 = Duration.R(DurationKt.s(10, durationUnit), durationUnit);
        int iR7 = Duration.R(DurationKt.s(10, durationUnit), durationUnit);
        int i = C0276a.a[d.INSTANCE.a().ordinal()];
        if (i == 1) {
            listListOf = i.listOf(9290);
        } else if (i == 2) {
            listListOf = CollectionsKt.listOf(new Integer[]{5555, 6666});
        } else if (i == 3) {
            listListOf = i.listOf(8080);
        } else if (i == 4) {
            listListOf = CollectionsKt.listOf(new Integer[]{995, 8080, 5223, 5228, 9282, 5242, 10009});
        } else {
            if (i != 5) {
                throw new NoWhenBranchMatchedException();
            }
            listListOf = CollectionsKt.listOf(new Integer[]{995, 8080, 5223, 5228, 9282, 5242, 10009});
        }
        return new GetConf.Response.ConnInfo(-1, iR, iR2, iR3, iR4, iR5, iR6, iR7, listListOf, 2048);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final GetConf.Response.ConnInfo g(GetConf.Response.ConnInfo.Companion companion) throws NoWhenBranchMatchedException {
        List listListOf;
        Intrinsics.j(companion, "<this>");
        Duration.Companion companion2 = Duration.D;
        DurationUnit durationUnit = DurationUnit.SECONDS;
        int iR = Duration.R(DurationKt.s(180, durationUnit), durationUnit);
        int iR2 = Duration.R(DurationKt.s(600, durationUnit), durationUnit);
        int iR3 = Duration.R(DurationKt.s(180, durationUnit), durationUnit);
        int iR4 = Duration.R(DurationKt.s(15, durationUnit), durationUnit);
        int iR5 = Duration.R(DurationKt.s(20, durationUnit), durationUnit);
        int iR6 = Duration.R(DurationKt.s(10, durationUnit), durationUnit);
        int iR7 = Duration.R(DurationKt.s(10, durationUnit), durationUnit);
        int i = C0276a.a[d.INSTANCE.a().ordinal()];
        if (i == 1) {
            listListOf = i.listOf(9290);
        } else if (i == 2) {
            listListOf = CollectionsKt.listOf(new Integer[]{5555, 6666});
        } else if (i == 3) {
            listListOf = i.listOf(8080);
        } else if (i == 4) {
            listListOf = CollectionsKt.listOf(new Integer[]{995, 8080, 5223, 5228, 9282, 5242, 10009});
        } else {
            if (i != 5) {
                throw new NoWhenBranchMatchedException();
            }
            listListOf = CollectionsKt.listOf(new Integer[]{995, 8080, 5223, 5228, 9282, 5242, 10009});
        }
        return new GetConf.Response.ConnInfo(-1, iR, iR2, iR3, iR4, iR5, iR6, iR7, listListOf, 2048);
    }
}
