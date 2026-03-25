package com.kakao.talk.commerce.util;

import IZ.a2;
import My0.o;
import Qy0.E0;
import Qy0.J0;
import Qy0.N;
import Qy0.T0;
import Qy0.Y0;
import Qy0.i0;
import android.net.Uri;
import com.kakao.talk.commerce.util.CommerceShopperTabBadgeHelper;
import eA.s;
import iq.EnumC2825b;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kp.InterfaceC2893a;
import ry0.A0;
import ry0.C0634p;
import ry0.C0710j;
import ry0.M;
import ry0.O;
import ry0.d0;
import ry0.i;
import sT.g;

/* JADX INFO: compiled from: CommerceShopperTabBadgeHelper.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001:\u0004.74QB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0006J\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\n \r*\u0004\u0018\u00010\n0\nH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J!\u0010\u001c\u001a\u00020\u00042\b\u0010\u001a\u001a\u0004\u0018\u00010\b2\u0006\u0010\u001b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b\u001f\u0010\u0003J\u000f\u0010 \u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010\u0003J!\u0010$\u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020!2\b\b\u0002\u0010#\u001a\u00020\u0012H\u0002¢\u0006\u0004\b$\u0010%J\u0015\u0010'\u001a\u00020\u001e2\u0006\u0010&\u001a\u00020\u0004¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b)\u0010*J\r\u0010+\u001a\u00020\u001e¢\u0006\u0004\b+\u0010\u0003J\r\u0010,\u001a\u00020\u001e¢\u0006\u0004\b,\u0010\u0003R\u001b\u00102\u001a\u00020-8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u001c\u00106\u001a\n \r*\u0004\u0018\u000103038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0014\u00109\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u001c\u0010=\u001a\n \r*\u0004\u0018\u00010:0:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u001e\u0010@\u001a\n \r*\u0004\u0018\u00010\n0\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0016\u0010C\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u0018\u0010G\u001a\u0004\u0018\u00010D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0016\u0010J\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u0016\u0010L\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010IR$\u0010P\u001a\u00020\u00042\u0006\u0010M\u001a\u00020\u00048\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bN\u0010I\u001a\u0004\bO\u0010\u0006¨\u0006R"}, d2 = {"Lcom/kakao/talk/commerce/util/CommerceShopperTabBadgeHelper;", "", "<init>", "()V", "", "v", "()Z", "w", "", "timeInfo", "Ljava/time/LocalDateTime;", "r", "(Ljava/lang/String;)Ljava/time/LocalDateTime;", "kotlin.jvm.PlatformType", "p", "()Ljava/time/LocalDateTime;", "start", "end", "", "t", "(Ljava/time/LocalDateTime;Ljava/time/LocalDateTime;)J", "startTime", "endTime", "now", "D", "(Ljava/time/LocalDateTime;Ljava/time/LocalDateTime;Ljava/time/LocalDateTime;)Z", "lastUpdateTime", "isCurrentSystemDarkTheme", "E", "(Ljava/lang/String;Z)Z", "", "F", "x", "Lcom/kakao/talk/commerce/util/CommerceShopperTabBadgeHelper$ShopperBadgeJsonData;", "badge", "delay", "B", "(Lcom/kakao/talk/commerce/util/CommerceShopperTabBadgeHelper$ShopperBadgeJsonData;J)V", "flag", "A", "(Z)V", "q", "()Ljava/lang/String;", "y", "o", "LEp/p;", "a", "Lkotlin/Lazy;", "s", "()LEp/p;", "preference", "Ljava/time/format/DateTimeFormatter;", "b", "Ljava/time/format/DateTimeFormatter;", "datetimeFormatter", "c", "J", "BADGE_RENEWAL_MINUTE", "Ljava/time/ZoneId;", "d", "Ljava/time/ZoneId;", "seoulZoneId", "e", "Ljava/time/LocalDateTime;", "lastTimeStamp", "f", "Lcom/kakao/talk/commerce/util/CommerceShopperTabBadgeHelper$ShopperBadgeJsonData;", "badgeJsonObject", "Lry0/A0;", "g", "Lry0/A0;", "job", "h", "Z", "isInit", "i", "isLastSystemDarkTheme", "value", "j", "u", "isBadgeClicked", "ShopperBadgeJsonData", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class CommerceShopperTabBadgeHelper {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Lazy preference = LazyKt__LazyJVMKt.b(new Function0() { // from class: Ep.q
        public final Object invoke() {
            return CommerceShopperTabBadgeHelper.z();
        }
    });

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final DateTimeFormatter datetimeFormatter = DateTimeFormatter.ofPattern("yyyyMMddHHmmss", Locale.KOREA);

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final long BADGE_RENEWAL_MINUTE;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final ZoneId seoulZoneId;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public LocalDateTime lastTimeStamp;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public ShopperBadgeJsonData badgeJsonObject;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public A0 job;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public boolean isInit;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public boolean isLastSystemDarkTheme;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public boolean isBadgeClicked;

    /* JADX INFO: compiled from: CommerceShopperTabBadgeHelper.kt */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u001c\b\u0087\b\u0018\u0000 <2\u00020\u0001:\u0002$<B[\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0004\u0012\u0006\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u000eBo\b\u0010\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\r\u0010\u0013J'\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\"\u0010#R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b$\u0010%\u0012\u0004\b(\u0010)\u001a\u0004\b&\u0010'R\"\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b*\u0010+\u0012\u0004\b,\u0010)\u001a\u0004\b$\u0010\u001dR\"\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b&\u0010+\u0012\u0004\b.\u0010)\u001a\u0004\b-\u0010\u001dR\"\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b/\u0010+\u0012\u0004\b1\u0010)\u001a\u0004\b0\u0010\u001dR\"\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b2\u0010+\u0012\u0004\b3\u0010)\u001a\u0004\b/\u0010\u001dR \u0010\t\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b0\u0010%\u0012\u0004\b5\u0010)\u001a\u0004\b4\u0010'R \u0010\n\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001a\u0010%\u0012\u0004\b7\u0010)\u001a\u0004\b6\u0010'R \u0010\u000b\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b8\u0010+\u0012\u0004\b9\u0010)\u001a\u0004\b2\u0010\u001dR \u0010\f\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b:\u0010+\u0012\u0004\b;\u0010)\u001a\u0004\b*\u0010\u001d¨\u0006="}, d2 = {"Lcom/kakao/talk/commerce/util/CommerceShopperTabBadgeHelper$ShopperBadgeJsonData;", "", "", "id", "", "dispType", "userType", "title", "landingUrl", "autoReloadyn", "reloadDurationSec", "startdtm", "enddtm", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJLjava/lang/String;Ljava/lang/String;)V", "", "seen0", "LQy0/T0;", "serializationConstructorMarker", "(IJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJLjava/lang/String;Ljava/lang/String;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "g", "(Lcom/kakao/talk/commerce/util/CommerceShopperTabBadgeHelper$ShopperBadgeJsonData;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "c", "()J", "getId$annotations", "()V", "b", "Ljava/lang/String;", "getDispType$annotations", "getUserType", "getUserType$annotations", "d", "f", "getTitle$annotations", "e", "getLandingUrl$annotations", "getAutoReloadyn", "getAutoReloadyn$annotations", "getReloadDurationSec", "getReloadDurationSec$annotations", "h", "getStartdtm$annotations", "i", "getEnddtm$annotations", "Companion", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @o
    public static final /* data */ class ShopperBadgeJsonData {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final long id;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final String dispType;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final String userType;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final String title;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public final String landingUrl;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
        public final long autoReloadyn;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
        public final long reloadDurationSec;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
        public final String startdtm;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
        public final String enddtm;

        /* JADX INFO: compiled from: CommerceShopperTabBadgeHelper.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/commerce/util/CommerceShopperTabBadgeHelper$ShopperBadgeJsonData$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/commerce/util/CommerceShopperTabBadgeHelper$ShopperBadgeJsonData;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            public Companion() {
            }

            public final KSerializer<ShopperBadgeJsonData> serializer() {
                return a.a;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        /* JADX INFO: compiled from: CommerceShopperTabBadgeHelper.kt */
        @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakao/talk/commerce/util/CommerceShopperTabBadgeHelper.ShopperBadgeJsonData.$serializer", "LQy0/N;", "Lcom/kakao/talk/commerce/util/CommerceShopperTabBadgeHelper$ShopperBadgeJsonData;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/commerce/util/CommerceShopperTabBadgeHelper$ShopperBadgeJsonData;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/commerce/util/CommerceShopperTabBadgeHelper$ShopperBadgeJsonData;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @Deprecated
        public /* synthetic */ class a implements N<ShopperBadgeJsonData> {
            public static final a a;
            public static final int b;
            private static final SerialDescriptor descriptor;

            static {
                a aVar = new a();
                a = aVar;
                b = 8;
                J0 j0 = new J0("com.kakao.talk.commerce.util.CommerceShopperTabBadgeHelper.ShopperBadgeJsonData", aVar, 9);
                j0.p("id", false);
                j0.p("dispType", false);
                j0.p("userType", false);
                j0.p("title", false);
                j0.p("landingUrl", false);
                j0.p("autoReloadyn", true);
                j0.p("reloadDurationSec", true);
                j0.p("startdtm", false);
                j0.p("enddtm", false);
                descriptor = j0;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final ShopperBadgeJsonData deserialize(Decoder decoder) throws UnknownFieldException {
                int i;
                String str;
                String str2;
                String str3;
                String str4;
                String strH;
                long j;
                long j2;
                String strH2;
                long j3;
                Intrinsics.j(decoder, "decoder");
                SerialDescriptor serialDescriptor = descriptor;
                Py0.c cVarB = decoder.b(serialDescriptor);
                int i2 = 7;
                String strH3 = null;
                if (cVarB.i()) {
                    long jD = cVarB.d(serialDescriptor, 0);
                    Y0 y0 = Y0.a;
                    String str5 = (String) cVarB.y(serialDescriptor, 1, y0, (Object) null);
                    String str6 = (String) cVarB.y(serialDescriptor, 2, y0, (Object) null);
                    String str7 = (String) cVarB.y(serialDescriptor, 3, y0, (Object) null);
                    String str8 = (String) cVarB.y(serialDescriptor, 4, y0, (Object) null);
                    long jD2 = cVarB.d(serialDescriptor, 5);
                    long jD3 = cVarB.d(serialDescriptor, 6);
                    str = str8;
                    strH = cVarB.h(serialDescriptor, 7);
                    j = jD3;
                    str2 = str7;
                    strH2 = cVarB.h(serialDescriptor, 8);
                    i = 511;
                    str3 = str6;
                    str4 = str5;
                    j2 = jD2;
                    j3 = jD;
                } else {
                    long jD4 = 0;
                    boolean z = true;
                    int i3 = 0;
                    String str9 = null;
                    String str10 = null;
                    String str11 = null;
                    String str12 = null;
                    String strH4 = null;
                    long jD5 = 0;
                    long jD6 = 0;
                    while (z) {
                        int iU = cVarB.u(serialDescriptor);
                        switch (iU) {
                            case -1:
                                z = false;
                                break;
                            case 0:
                                jD6 = cVarB.d(serialDescriptor, 0);
                                i3 |= 1;
                                i2 = 7;
                                break;
                            case 1:
                                str12 = (String) cVarB.y(serialDescriptor, 1, Y0.a, str12);
                                i3 |= 2;
                                i2 = 7;
                                break;
                            case 2:
                                str11 = (String) cVarB.y(serialDescriptor, 2, Y0.a, str11);
                                i3 |= 4;
                                i2 = 7;
                                break;
                            case 3:
                                str10 = (String) cVarB.y(serialDescriptor, 3, Y0.a, str10);
                                i3 |= 8;
                                i2 = 7;
                                break;
                            case 4:
                                str9 = (String) cVarB.y(serialDescriptor, 4, Y0.a, str9);
                                i3 |= 16;
                                i2 = 7;
                                break;
                            case 5:
                                jD5 = cVarB.d(serialDescriptor, 5);
                                i3 |= 32;
                                break;
                            case 6:
                                jD4 = cVarB.d(serialDescriptor, 6);
                                i3 |= 64;
                                break;
                            case 7:
                                strH3 = cVarB.h(serialDescriptor, i2);
                                i3 |= EnumC2825b.GCM_TAG_BITS_LENGTH;
                                break;
                            case 8:
                                strH4 = cVarB.h(serialDescriptor, 8);
                                i3 |= 256;
                                break;
                            default:
                                throw new UnknownFieldException(iU);
                        }
                    }
                    i = i3;
                    str = str9;
                    str2 = str10;
                    str3 = str11;
                    str4 = str12;
                    strH = strH3;
                    j = jD4;
                    j2 = jD5;
                    strH2 = strH4;
                    j3 = jD6;
                }
                cVarB.c(serialDescriptor);
                return new ShopperBadgeJsonData(i, j3, str4, str3, str2, str, j2, j, strH, strH2, null);
            }

            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final void serialize(Encoder encoder, ShopperBadgeJsonData value) {
                Intrinsics.j(encoder, "encoder");
                Intrinsics.j(value, "value");
                SerialDescriptor serialDescriptor = descriptor;
                Py0.d dVarB = encoder.b(serialDescriptor);
                ShopperBadgeJsonData.g(value, dVarB, serialDescriptor);
                dVarB.c(serialDescriptor);
            }

            public final KSerializer<?>[] childSerializers() {
                KSerializer<?> kSerializer = Y0.a;
                KSerializer<?> kSerializerU = Ny0.a.u(kSerializer);
                KSerializer<?> kSerializerU2 = Ny0.a.u(kSerializer);
                KSerializer<?> kSerializerU3 = Ny0.a.u(kSerializer);
                KSerializer<?> kSerializerU4 = Ny0.a.u(kSerializer);
                i0 i0Var = i0.a;
                return new KSerializer[]{i0Var, kSerializerU, kSerializerU2, kSerializerU3, kSerializerU4, i0Var, i0Var, kSerializer, kSerializer};
            }

            public final SerialDescriptor getDescriptor() {
                return descriptor;
            }
        }

        public /* synthetic */ ShopperBadgeJsonData(int i, long j, String str, String str2, String str3, String str4, long j2, long j3, String str5, String str6, T0 t0) {
            if (415 != (i & 415)) {
                E0.b(i, 415, a.a.getDescriptor());
            }
            this.id = j;
            this.dispType = str;
            this.userType = str2;
            this.title = str3;
            this.landingUrl = str4;
            if ((i & 32) == 0) {
                this.autoReloadyn = 0L;
            } else {
                this.autoReloadyn = j2;
            }
            if ((i & 64) == 0) {
                this.reloadDurationSec = 0L;
            } else {
                this.reloadDurationSec = j3;
            }
            this.startdtm = str5;
            this.enddtm = str6;
        }

        @JvmStatic
        public static final /* synthetic */ void g(ShopperBadgeJsonData self, Py0.d output, SerialDescriptor serialDesc) {
            output.s(serialDesc, 0, self.id);
            Y0 y0 = Y0.a;
            output.z(serialDesc, 1, y0, self.dispType);
            output.z(serialDesc, 2, y0, self.userType);
            output.z(serialDesc, 3, y0, self.title);
            output.z(serialDesc, 4, y0, self.landingUrl);
            if (output.o(serialDesc, 5) || self.autoReloadyn != 0) {
                output.s(serialDesc, 5, self.autoReloadyn);
            }
            if (output.o(serialDesc, 6) || self.reloadDurationSec != 0) {
                output.s(serialDesc, 6, self.reloadDurationSec);
            }
            output.n(serialDesc, 7, self.startdtm);
            output.n(serialDesc, 8, self.enddtm);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getDispType() {
            return this.dispType;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getEnddtm() {
            return this.enddtm;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final long getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getLandingUrl() {
            return this.landingUrl;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final String getStartdtm() {
            return this.startdtm;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ShopperBadgeJsonData)) {
                return false;
            }
            ShopperBadgeJsonData shopperBadgeJsonData = (ShopperBadgeJsonData) other;
            return this.id == shopperBadgeJsonData.id && Intrinsics.e(this.dispType, shopperBadgeJsonData.dispType) && Intrinsics.e(this.userType, shopperBadgeJsonData.userType) && Intrinsics.e(this.title, shopperBadgeJsonData.title) && Intrinsics.e(this.landingUrl, shopperBadgeJsonData.landingUrl) && this.autoReloadyn == shopperBadgeJsonData.autoReloadyn && this.reloadDurationSec == shopperBadgeJsonData.reloadDurationSec && Intrinsics.e(this.startdtm, shopperBadgeJsonData.startdtm) && Intrinsics.e(this.enddtm, shopperBadgeJsonData.enddtm);
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        public int hashCode() {
            int iHashCode = Long.hashCode(this.id) * 31;
            String str = this.dispType;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.userType;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.title;
            int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.landingUrl;
            return ((((((((iHashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31) + Long.hashCode(this.autoReloadyn)) * 31) + Long.hashCode(this.reloadDurationSec)) * 31) + this.startdtm.hashCode()) * 31) + this.enddtm.hashCode();
        }

        public String toString() {
            return "ShopperBadgeJsonData(id=" + this.id + ", dispType=" + this.dispType + ", userType=" + this.userType + ", title=" + this.title + ", landingUrl=" + this.landingUrl + ", autoReloadyn=" + this.autoReloadyn + ", reloadDurationSec=" + this.reloadDurationSec + ", startdtm=" + this.startdtm + ", enddtm=" + this.enddtm + ")";
        }

        public ShopperBadgeJsonData(long j, String str, String str2, String str3, String str4, long j2, long j3, String str5, String str6) {
            Intrinsics.j(str5, "startdtm");
            Intrinsics.j(str6, "enddtm");
            this.id = j;
            this.dispType = str;
            this.userType = str2;
            this.title = str3;
            this.landingUrl = str4;
            this.autoReloadyn = j2;
            this.reloadDurationSec = j3;
            this.startdtm = str5;
            this.enddtm = str6;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: CommerceShopperTabBadgeHelper.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/kakao/talk/commerce/util/CommerceShopperTabBadgeHelper$a;", "", "", "displayType", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getDisplayType", "()Ljava/lang/String;", "Companion", "a", "DOT", "TEXT", "UNKNOWN", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE;
        public static final a DOT = new a("DOT", 0, "R");
        public static final a TEXT = new a("TEXT", 1, "B");
        public static final a UNKNOWN = new a("UNKNOWN", 2, "");
        private final String displayType;

        /* JADX INFO: renamed from: com.kakao.talk.commerce.util.CommerceShopperTabBadgeHelper$a$a, reason: collision with other inner class name and from kotlin metadata */
        /* JADX INFO: compiled from: CommerceShopperTabBadgeHelper.kt */
        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/kakao/talk/commerce/util/CommerceShopperTabBadgeHelper$a$a;", "", "<init>", "()V", "", "type", "Lcom/kakao/talk/commerce/util/CommerceShopperTabBadgeHelper$a;", "a", "(Ljava/lang/String;)Lcom/kakao/talk/commerce/util/CommerceShopperTabBadgeHelper$a;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final a a(String type) {
                a aVar;
                a[] aVarArrValues = a.values();
                int length = aVarArrValues.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        aVar = null;
                        break;
                    }
                    aVar = aVarArrValues[i];
                    if (Intrinsics.e(aVar.getDisplayType(), type)) {
                        break;
                    }
                    i++;
                }
                return aVar == null ? a.UNKNOWN : aVar;
            }

            public Companion() {
            }
        }

        private static final /* synthetic */ a[] $values() {
            return new a[]{DOT, TEXT, UNKNOWN};
        }

        static {
            a[] aVarArr$values = $values();
            $VALUES = aVarArr$values;
            $ENTRIES = EnumEntriesKt.a(aVarArr$values);
            INSTANCE = new Companion(null);
        }

        private a(String str, int i, String str2) {
            this.displayType = str2;
        }

        public static EnumEntries<a> getEntries() {
            return $ENTRIES;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }

        public final String getDisplayType() {
            return this.displayType;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: CommerceShopperTabBadgeHelper.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/commerce/util/CommerceShopperTabBadgeHelper$c;", "", "<init>", "(Ljava/lang/String;I)V", "DOT", "TEXT", "CLEAR", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ c[] $VALUES;
        public static final c DOT = new c("DOT", 0);
        public static final c TEXT = new c("TEXT", 1);
        public static final c CLEAR = new c("CLEAR", 2);

        private static final /* synthetic */ c[] $values() {
            return new c[]{DOT, TEXT, CLEAR};
        }

        static {
            c[] cVarArr$values = $values();
            $VALUES = cVarArr$values;
            $ENTRIES = EnumEntriesKt.a(cVarArr$values);
        }

        private c(String str, int i) {
        }

        public static EnumEntries<c> getEntries() {
            return $ENTRIES;
        }

        public static c valueOf(String str) {
            return (c) Enum.valueOf(c.class, str);
        }

        public static c[] values() {
            return (c[]) $VALUES.clone();
        }
    }

    /* JADX INFO: compiled from: CommerceShopperTabBadgeHelper.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class d {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[a.values().length];
            try {
                iArr[a.DOT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[a.TEXT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[a.UNKNOWN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    /* JADX INFO: compiled from: CommerceShopperTabBadgeHelper.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.commerce.util.CommerceShopperTabBadgeHelper$launchBadgeJob$1", f = "CommerceShopperTabBadgeHelper.kt", l = {169}, m = "invokeSuspend")
    public static final class e extends SuspendLambda implements Function2<M, Continuation<? super Unit>, Object> {
        public int C;

        public e(Continuation<? super e> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CommerceShopperTabBadgeHelper.this.new e(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            int i;
            String str;
            LocalDateTime localDateTimeR;
            Object objF = rx0.a.f();
            int i2 = this.C;
            try {
                if (i2 == 0) {
                    ResultKt.b(obj);
                    if (!com.kakao.talk.activity.main.d.a.C()) {
                        return Unit.a;
                    }
                    String strE = CommerceShopperTabBadgeHelper.this.s().e();
                    boolean zC0 = a2.m.c().c0();
                    CommerceShopperTabBadgeHelper commerceShopperTabBadgeHelper = CommerceShopperTabBadgeHelper.this;
                    commerceShopperTabBadgeHelper.lastTimeStamp = commerceShopperTabBadgeHelper.p();
                    if (!CommerceShopperTabBadgeHelper.this.E(strE, zC0)) {
                        return Unit.a;
                    }
                    CommerceShopperTabBadgeHelper.this.s().k(CommerceShopperTabBadgeHelper.this.lastTimeStamp.format(CommerceShopperTabBadgeHelper.this.datetimeFormatter));
                    InterfaceC2893a interfaceC2893aV = g.a.v();
                    this.C = 1;
                    obj = interfaceC2893aV.a(this);
                    if (obj == objF) {
                        return objF;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.b(obj);
                }
                ShopperBadgeJsonData shopperBadgeJsonData = (ShopperBadgeJsonData) obj;
                i = 2;
                str = null;
                if (CommerceShopperTabBadgeHelper.this.badgeJsonObject.getId() != shopperBadgeJsonData.getId()) {
                    Tp.a.a.b(new s(8, new ShopperBadgeEventData(c.CLEAR, str, i, str)));
                }
                CommerceShopperTabBadgeHelper.this.badgeJsonObject = shopperBadgeJsonData;
                CommerceShopperTabBadgeHelper commerceShopperTabBadgeHelper2 = CommerceShopperTabBadgeHelper.this;
                localDateTimeR = commerceShopperTabBadgeHelper2.r(commerceShopperTabBadgeHelper2.badgeJsonObject.getStartdtm());
            } catch (Exception unused) {
            }
            if (localDateTimeR == null) {
                return Unit.a;
            }
            CommerceShopperTabBadgeHelper commerceShopperTabBadgeHelper3 = CommerceShopperTabBadgeHelper.this;
            LocalDateTime localDateTimeR2 = commerceShopperTabBadgeHelper3.r(commerceShopperTabBadgeHelper3.badgeJsonObject.getEnddtm());
            if (localDateTimeR2 == null) {
                return Unit.a;
            }
            if (CommerceShopperTabBadgeHelper.this.lastTimeStamp.isBefore(localDateTimeR)) {
                if (CommerceShopperTabBadgeHelper.this.lastTimeStamp.plusMinutes(CommerceShopperTabBadgeHelper.this.BADGE_RENEWAL_MINUTE).isBefore(localDateTimeR)) {
                    CommerceShopperTabBadgeHelper commerceShopperTabBadgeHelper4 = CommerceShopperTabBadgeHelper.this;
                    ShopperBadgeJsonData shopperBadgeJsonData2 = commerceShopperTabBadgeHelper4.badgeJsonObject;
                    CommerceShopperTabBadgeHelper commerceShopperTabBadgeHelper5 = CommerceShopperTabBadgeHelper.this;
                    LocalDateTime localDateTime = commerceShopperTabBadgeHelper5.lastTimeStamp;
                    Intrinsics.i(localDateTime, "access$getLastTimeStamp$p(...)");
                    commerceShopperTabBadgeHelper4.B(shopperBadgeJsonData2, commerceShopperTabBadgeHelper5.t(localDateTime, localDateTimeR));
                }
            } else if (CommerceShopperTabBadgeHelper.this.lastTimeStamp.isAfter(localDateTimeR2)) {
                if (CommerceShopperTabBadgeHelper.this.lastTimeStamp.plusMinutes(CommerceShopperTabBadgeHelper.this.BADGE_RENEWAL_MINUTE).isAfter(localDateTimeR2)) {
                    Tp.a aVar = Tp.a.a;
                    s sVar = new s(8, new ShopperBadgeEventData(c.CLEAR, str, i, str));
                    CommerceShopperTabBadgeHelper commerceShopperTabBadgeHelper6 = CommerceShopperTabBadgeHelper.this;
                    LocalDateTime localDateTime2 = commerceShopperTabBadgeHelper6.lastTimeStamp;
                    Intrinsics.i(localDateTime2, "access$getLastTimeStamp$p(...)");
                    aVar.c(sVar, commerceShopperTabBadgeHelper6.t(localDateTime2, localDateTimeR2));
                }
            } else if (!CommerceShopperTabBadgeHelper.this.v()) {
                CommerceShopperTabBadgeHelper commerceShopperTabBadgeHelper7 = CommerceShopperTabBadgeHelper.this;
                CommerceShopperTabBadgeHelper.C(commerceShopperTabBadgeHelper7, commerceShopperTabBadgeHelper7.badgeJsonObject, 0L, 2, null);
            }
            Tp.a aVar2 = Tp.a.a;
            s sVar2 = new s(8, new ShopperBadgeEventData(c.CLEAR, str, i, str));
            CommerceShopperTabBadgeHelper commerceShopperTabBadgeHelper8 = CommerceShopperTabBadgeHelper.this;
            LocalDateTime localDateTimeP = commerceShopperTabBadgeHelper8.p();
            Intrinsics.i(localDateTimeP, "access$getCurrentTime(...)");
            aVar2.c(sVar2, commerceShopperTabBadgeHelper8.t(localDateTimeP, localDateTimeR2));
            return Unit.a;
        }

        public final Object invoke(M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    public CommerceShopperTabBadgeHelper() {
        this.BADGE_RENEWAL_MINUTE = Kp.d.INSTANCE.a() == Kp.d.Sandbox ? 1L : 5L;
        ZoneId zoneIdOf = ZoneId.of("Asia/Seoul");
        this.seoulZoneId = zoneIdOf;
        this.lastTimeStamp = LocalDateTime.now(zoneIdOf);
        this.badgeJsonObject = new ShopperBadgeJsonData(-1L, "", "", "", "", -1L, -1L, "", "");
        this.isInit = true;
        this.isLastSystemDarkTheme = a2.m.c().c0();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static /* synthetic */ void C(CommerceShopperTabBadgeHelper commerceShopperTabBadgeHelper, ShopperBadgeJsonData shopperBadgeJsonData, long j, int i, Object obj) throws NoWhenBranchMatchedException {
        if ((i & 2) != 0) {
            j = 0;
        }
        commerceShopperTabBadgeHelper.B(shopperBadgeJsonData, j);
    }

    public static final C0634p z() {
        return new C0634p();
    }

    public final void A(boolean flag) {
        this.isBadgeClicked = flag;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void B(ShopperBadgeJsonData badge, long delay) throws NoWhenBranchMatchedException {
        int i = d.a[a.INSTANCE.a(badge.getDispType()).ordinal()];
        int i2 = 2;
        if (i == 1) {
            String str = null;
            Tp.a.a.c(new s(8, new ShopperBadgeEventData(c.DOT, str, i2, str)), delay);
        } else if (i == 2) {
            Tp.a.a.c(new s(8, new ShopperBadgeEventData(c.TEXT, badge.getTitle())), delay);
        } else if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
    }

    public final boolean D(LocalDateTime startTime, LocalDateTime endTime, LocalDateTime now) {
        return (now.isBefore(startTime) || now.isAfter(endTime) || v()) ? false : true;
    }

    public final boolean E(String lastUpdateTime, boolean isCurrentSystemDarkTheme) {
        LocalDateTime localDateTimePlusMinutes;
        if (this.isLastSystemDarkTheme != isCurrentSystemDarkTheme) {
            this.isLastSystemDarkTheme = isCurrentSystemDarkTheme;
            return true;
        }
        if (lastUpdateTime == null || this.isInit) {
            this.isInit = false;
            return true;
        }
        LocalDateTime localDateTimeR = r(lastUpdateTime);
        return (localDateTimeR == null || (localDateTimePlusMinutes = localDateTimeR.plusMinutes(this.BADGE_RENEWAL_MINUTE)) == null || !localDateTimePlusMinutes.isBefore(this.lastTimeStamp)) ? false : true;
    }

    public final void F() {
        s().j(this.badgeJsonObject.getId());
    }

    public final void o() {
        A0 a0 = this.job;
        if (a0 != null) {
            A0.a.a(a0, (CancellationException) null, 1, (Object) null);
        }
    }

    public final LocalDateTime p() {
        return LocalDateTime.now(this.seoulZoneId);
    }

    public final String q() {
        LocalDateTime localDateTimeR;
        if (this.badgeJsonObject.getId() >= 0 && this.isBadgeClicked) {
            this.isBadgeClicked = false;
            LocalDateTime localDateTimeR2 = r(this.badgeJsonObject.getStartdtm());
            if (localDateTimeR2 == null || (localDateTimeR = r(this.badgeJsonObject.getEnddtm())) == null) {
                return null;
            }
            LocalDateTime localDateTimeP = p();
            Intrinsics.i(localDateTimeP, "getCurrentTime(...)");
            if (D(localDateTimeR2, localDateTimeR, localDateTimeP)) {
                F();
                if (w()) {
                    return this.badgeJsonObject.getLandingUrl();
                }
                return null;
            }
            if (p().isAfter(localDateTimeR)) {
                F();
            }
        }
        return null;
    }

    public final LocalDateTime r(String timeInfo) {
        try {
            return LocalDateTime.parse(timeInfo, this.datetimeFormatter);
        } catch (Exception unused) {
            return null;
        }
    }

    public final C0634p s() {
        return (C0634p) this.preference.getValue();
    }

    public final long t(LocalDateTime start, LocalDateTime end) {
        return Duration.between(start, end).toMillis();
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final boolean getIsBadgeClicked() {
        return this.isBadgeClicked;
    }

    public final boolean v() {
        return this.badgeJsonObject.getId() == s().d();
    }

    public final boolean w() {
        Uri uri;
        String landingUrl = this.badgeJsonObject.getLandingUrl();
        return Intrinsics.e((landingUrl == null || (uri = Uri.parse(landingUrl)) == null) ? null : uri.getHost(), C0710j.b1);
    }

    public final void x() {
        A0 a0 = this.job;
        if (a0 != null) {
            A0.a.a(a0, (CancellationException) null, 1, (Object) null);
        }
        this.job = i.d(ry0.N.a(d0.b()), (CoroutineContext) null, (O) null, new e(null), 3, (Object) null);
    }

    public final void y() {
        x();
    }

    /* JADX INFO: renamed from: com.kakao.talk.commerce.util.CommerceShopperTabBadgeHelper$b, reason: from toString */
    /* JADX INFO: compiled from: CommerceShopperTabBadgeHelper.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/kakao/talk/commerce/util/CommerceShopperTabBadgeHelper$b;", "", "Lcom/kakao/talk/commerce/util/CommerceShopperTabBadgeHelper$c;", "eventType", "", "value", "<init>", "(Lcom/kakao/talk/commerce/util/CommerceShopperTabBadgeHelper$c;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/kakao/talk/commerce/util/CommerceShopperTabBadgeHelper$c;", "()Lcom/kakao/talk/commerce/util/CommerceShopperTabBadgeHelper$c;", "b", "Ljava/lang/String;", "getValue", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ShopperBadgeEventData {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final c eventType;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final String value;

        public ShopperBadgeEventData(c cVar, String str) {
            Intrinsics.j(cVar, "eventType");
            this.eventType = cVar;
            this.value = str;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final c getEventType() {
            return this.eventType;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ShopperBadgeEventData)) {
                return false;
            }
            ShopperBadgeEventData shopperBadgeEventData = (ShopperBadgeEventData) other;
            return this.eventType == shopperBadgeEventData.eventType && Intrinsics.e(this.value, shopperBadgeEventData.value);
        }

        public int hashCode() {
            int iHashCode = this.eventType.hashCode() * 31;
            String str = this.value;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "ShopperBadgeEventData(eventType=" + this.eventType + ", value=" + this.value + ")";
        }

        public /* synthetic */ ShopperBadgeEventData(c cVar, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(cVar, (i & 2) != 0 ? null : str);
        }
    }
}
