package com.kakao.talk.core.loco;

import android.app.ActivityManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.PowerManager;
import android.telephony.TelephonyManager;
import com.kakao.talk.core.loco.b;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import ry0.C1301g;
import ry0.LocoStat;
import uy0.C;
import uy0.Q;
import uy0.T;

/* JADX INFO: compiled from: LocoContext.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 \u000e2\u00020\u00012\u00020\u0002:\u0003\n75B\u0011\b\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0096\u0001¢\u0006\u0004\b\n\u0010\u000bR\"\u0010\u0013\u001a\u00020\f8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001d\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00150\u00148\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\"\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\u001b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001b\u0010'\u001a\u00020\"8@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u001d\u0010+\u001a\b\u0012\u0004\u0012\u00020(0\u00148\u0006¢\u0006\f\n\u0004\b)\u0010\u0017\u001a\u0004\b*\u0010\u0019R\u001d\u0010/\u001a\b\u0012\u0004\u0012\u00020,0\u00148\u0006¢\u0006\f\n\u0004\b-\u0010\u0017\u001a\u0004\b.\u0010\u0019R\u0014\u00101\u001a\u00020\"8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b0\u0010&R\u0014\u00104\u001a\u00020\u00078@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b2\u00103R\u0014\u00106\u001a\u00020\u00078\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b5\u00103¨\u00068"}, d2 = {"Lcom/kakao/talk/core/loco/b;", "Landroid/content/ContextWrapper;", "Lcom/kakao/talk/core/loco/e;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "freeze", "", "a", "(Z)V", "Lkotlin/time/Duration;", "D", "J", "e", "()J", "j", "(J)V", "backgroundQuenchTime", "Luy0/Q;", "Lcom/kakao/talk/core/loco/b$a;", "E", "Luy0/Q;", "d", "()Luy0/Q;", "availability", "Luy0/C;", "Lcom/kakao/talk/core/loco/b$c;", "F", "Luy0/C;", "g", "()Luy0/C;", "sessionInfo", "", "G", "Lkotlin/Lazy;", "h", "()Ljava/lang/String;", "versionName", "LXp/g;", "H", "getConfig", "config", "LXp/D;", "I", "getStat", "stat", "f", "networkOperator", "i", "()Z", "isBackground", "b", "isFrozen", "c", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class b extends ContextWrapper implements e {
    public final /* synthetic */ e C;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public long backgroundQuenchTime;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public final Q<Availability> availability;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public final C<SessionInfo> sessionInfo;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    public final Lazy versionName;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    public final Q<C1301g> config;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    public final Q<LocoStat> stat;

    /* JADX INFO: renamed from: com.kakao.talk.core.loco.b$a, reason: from toString */
    /* JADX INFO: compiled from: LocoContext.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ:\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\u00022\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0019\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u001a\u0010\u0017R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0011\u0010\u001d\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0017¨\u0006\u001e"}, d2 = {"Lcom/kakao/talk/core/loco/b$a;", "", "", "needToUpdate", "blocked", "invalidUser", "Lkotlin/time/Duration;", "underMaintenanceAt", "<init>", "(ZZZLkotlin/time/Duration;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "a", "(ZZZLkotlin/time/Duration;)Lcom/kakao/talk/core/loco/b$a;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "e", "()Z", "b", "c", "d", "Lkotlin/time/Duration;", "f", "underMaintenance", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Availability {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final boolean needToUpdate;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final boolean blocked;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final boolean invalidUser;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final Duration underMaintenanceAt;

        public /* synthetic */ Availability(boolean z, boolean z2, boolean z3, Duration duration, DefaultConstructorMarker defaultConstructorMarker) {
            this(z, z2, z3, duration);
        }

        public static /* synthetic */ Availability b(Availability availability, boolean z, boolean z2, boolean z3, Duration duration, int i, Object obj) {
            if ((i & 1) != 0) {
                z = availability.needToUpdate;
            }
            if ((i & 2) != 0) {
                z2 = availability.blocked;
            }
            if ((i & 4) != 0) {
                z3 = availability.invalidUser;
            }
            if ((i & 8) != 0) {
                duration = availability.underMaintenanceAt;
            }
            return availability.a(z, z2, z3, duration);
        }

        public final Availability a(boolean needToUpdate, boolean blocked, boolean invalidUser, Duration underMaintenanceAt) {
            return new Availability(needToUpdate, blocked, invalidUser, underMaintenanceAt, null);
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final boolean getBlocked() {
            return this.blocked;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final boolean getInvalidUser() {
            return this.invalidUser;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final boolean getNeedToUpdate() {
            return this.needToUpdate;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Availability)) {
                return false;
            }
            Availability availability = (Availability) other;
            return this.needToUpdate == availability.needToUpdate && this.blocked == availability.blocked && this.invalidUser == availability.invalidUser && Intrinsics.e(this.underMaintenanceAt, availability.underMaintenanceAt);
        }

        public final boolean f() {
            Duration duration = this.underMaintenanceAt;
            if (duration != null) {
                long jW = duration.W();
                Duration.Companion companion = Duration.D;
                if (Duration.h(Duration.N(jW, DurationKt.s(1, DurationUnit.MINUTES)), DurationKt.t(System.currentTimeMillis(), DurationUnit.MILLISECONDS)) > 0) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            int iHashCode = ((((Boolean.hashCode(this.needToUpdate) * 31) + Boolean.hashCode(this.blocked)) * 31) + Boolean.hashCode(this.invalidUser)) * 31;
            Duration duration = this.underMaintenanceAt;
            return iHashCode + (duration == null ? 0 : Duration.A(duration.W()));
        }

        public String toString() {
            return "Availability(needToUpdate=" + this.needToUpdate + ", blocked=" + this.blocked + ", invalidUser=" + this.invalidUser + ", underMaintenanceAt=" + this.underMaintenanceAt + ")";
        }

        public Availability(boolean z, boolean z2, boolean z3, Duration duration) {
            this.needToUpdate = z;
            this.blocked = z2;
            this.invalidUser = z3;
            this.underMaintenanceAt = duration;
        }
    }

    /* JADX INFO: renamed from: com.kakao.talk.core.loco.b$c, reason: from toString */
    /* JADX INFO: compiled from: LocoContext.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\n\n\u0002\b\u001c\b\u0086\b\u0018\u00002\u00020\u0001B¡\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006\u0012\u0012\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u000b0\u0006\u0012\u0012\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u000b0\u0006\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0006\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0006\u0012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00110\u0006¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001b\u001a\u00020\u00072\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010\u0017R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b#\u0010%\u001a\u0004\b(\u0010'R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u00068\u0006¢\u0006\f\n\u0004\b)\u0010%\u001a\u0004\b\u001d\u0010'R#\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u000b0\u00068\u0006¢\u0006\f\n\u0004\b*\u0010%\u001a\u0004\b$\u0010'R#\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u000b0\u00068\u0006¢\u0006\f\n\u0004\b+\u0010%\u001a\u0004\b+\u0010'R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\u00068\u0006¢\u0006\f\n\u0004\b,\u0010%\u001a\u0004\b*\u0010'R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00068\u0006¢\u0006\f\n\u0004\b&\u0010%\u001a\u0004\b)\u0010'R\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00068\u0006¢\u0006\f\n\u0004\b\u001f\u0010%\u001a\u0004\b!\u0010'R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00110\u00068\u0006¢\u0006\f\n\u0004\b(\u0010%\u001a\u0004\b,\u0010'¨\u0006-"}, d2 = {"Lcom/kakao/talk/core/loco/b$c;", "", "", "userId", "", "deviceUuid", "Lkotlin/Function0;", "", "useSubDevice", "isBackground", "authToken", "", "chatIds", "maxIds", "lastTokenId", "", "lastBlindTokenId", "", "blockRevision", "plusBlockRevision", "<init>", "(JLjava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "J", "j", "()J", "b", "Ljava/lang/String;", "d", "c", "Lkotlin/jvm/functions/Function0;", "i", "()Lkotlin/jvm/functions/Function0;", "k", "e", "f", "g", "h", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class SessionInfo {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final long userId;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final String deviceUuid;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final Function0<Boolean> useSubDevice;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final Function0<Boolean> isBackground;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public final Function0<String> authToken;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
        public final Function0<List<Long>> chatIds;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
        public final Function0<List<Long>> maxIds;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
        public final Function0<Long> lastTokenId;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
        public final Function0<Integer> lastBlindTokenId;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
        public final Function0<Short> blockRevision;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
        public final Function0<Short> plusBlockRevision;

        /* JADX WARN: Multi-variable type inference failed */
        public SessionInfo(long j, String str, Function0<Boolean> function0, Function0<Boolean> function02, Function0<String> function03, Function0<? extends List<Long>> function04, Function0<? extends List<Long>> function05, Function0<Long> function06, Function0<Integer> function07, Function0<Short> function08, Function0<Short> function09) {
            Intrinsics.j(str, "deviceUuid");
            Intrinsics.j(function0, "useSubDevice");
            Intrinsics.j(function02, "isBackground");
            Intrinsics.j(function03, "authToken");
            Intrinsics.j(function04, "chatIds");
            Intrinsics.j(function05, "maxIds");
            Intrinsics.j(function06, "lastTokenId");
            Intrinsics.j(function07, "lastBlindTokenId");
            Intrinsics.j(function08, "blockRevision");
            Intrinsics.j(function09, "plusBlockRevision");
            this.userId = j;
            this.deviceUuid = str;
            this.useSubDevice = function0;
            this.isBackground = function02;
            this.authToken = function03;
            this.chatIds = function04;
            this.maxIds = function05;
            this.lastTokenId = function06;
            this.lastBlindTokenId = function07;
            this.blockRevision = function08;
            this.plusBlockRevision = function09;
        }

        public final Function0<String> a() {
            return this.authToken;
        }

        public final Function0<Short> b() {
            return this.blockRevision;
        }

        public final Function0<List<Long>> c() {
            return this.chatIds;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getDeviceUuid() {
            return this.deviceUuid;
        }

        public final Function0<Integer> e() {
            return this.lastBlindTokenId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SessionInfo)) {
                return false;
            }
            SessionInfo sessionInfo = (SessionInfo) other;
            return this.userId == sessionInfo.userId && Intrinsics.e(this.deviceUuid, sessionInfo.deviceUuid) && Intrinsics.e(this.useSubDevice, sessionInfo.useSubDevice) && Intrinsics.e(this.isBackground, sessionInfo.isBackground) && Intrinsics.e(this.authToken, sessionInfo.authToken) && Intrinsics.e(this.chatIds, sessionInfo.chatIds) && Intrinsics.e(this.maxIds, sessionInfo.maxIds) && Intrinsics.e(this.lastTokenId, sessionInfo.lastTokenId) && Intrinsics.e(this.lastBlindTokenId, sessionInfo.lastBlindTokenId) && Intrinsics.e(this.blockRevision, sessionInfo.blockRevision) && Intrinsics.e(this.plusBlockRevision, sessionInfo.plusBlockRevision);
        }

        public final Function0<Long> f() {
            return this.lastTokenId;
        }

        public final Function0<List<Long>> g() {
            return this.maxIds;
        }

        public final Function0<Short> h() {
            return this.plusBlockRevision;
        }

        public int hashCode() {
            return (((((((((((((((((((Long.hashCode(this.userId) * 31) + this.deviceUuid.hashCode()) * 31) + this.useSubDevice.hashCode()) * 31) + this.isBackground.hashCode()) * 31) + this.authToken.hashCode()) * 31) + this.chatIds.hashCode()) * 31) + this.maxIds.hashCode()) * 31) + this.lastTokenId.hashCode()) * 31) + this.lastBlindTokenId.hashCode()) * 31) + this.blockRevision.hashCode()) * 31) + this.plusBlockRevision.hashCode();
        }

        public final Function0<Boolean> i() {
            return this.useSubDevice;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final long getUserId() {
            return this.userId;
        }

        public final Function0<Boolean> k() {
            return this.isBackground;
        }

        public String toString() {
            return "SessionInfo(userId=" + this.userId + ", deviceUuid=" + this.deviceUuid + ", useSubDevice=" + this.useSubDevice + ", isBackground=" + this.isBackground + ", authToken=" + this.authToken + ", chatIds=" + this.chatIds + ", maxIds=" + this.maxIds + ", lastTokenId=" + this.lastTokenId + ", lastBlindTokenId=" + this.lastBlindTokenId + ", blockRevision=" + this.blockRevision + ", plusBlockRevision=" + this.plusBlockRevision + ")";
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(final Context context) {
        super(context);
        Intrinsics.j(context, "context");
        this.C = e.INSTANCE.a();
        this.backgroundQuenchTime = Duration.D.c();
        this.availability = T.a(new Availability(false, false, false, null, null));
        this.sessionInfo = T.a((Object) null);
        this.versionName = LazyKt__LazyJVMKt.b(new Function0() { // from class: Xp.r
            public final Object invoke() {
                return b.k(context);
            }
        });
        this.config = T.a(new C1301g());
        this.stat = T.a(new LocoStat(0L, 0L, 0L, 0L, 0L, 0L, 63, null));
        c.d().set(this);
    }

    public static final String k(Context context) {
        String str;
        try {
            str = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (Exception unused) {
            str = null;
        }
        return str == null ? "" : str;
    }

    @Override // com.kakao.talk.core.loco.e
    public void a(boolean freeze) {
        this.C.a(freeze);
    }

    @Override // com.kakao.talk.core.loco.e
    /* JADX INFO: renamed from: b */
    public boolean getFreeze() {
        return this.C.getFreeze();
    }

    public final Q<Availability> d() {
        return this.availability;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final long getBackgroundQuenchTime() {
        return this.backgroundQuenchTime;
    }

    public final String f() {
        String networkOperator;
        TelephonyManager telephonyManager = (TelephonyManager) D2.b.getSystemService(this, TelephonyManager.class);
        return (telephonyManager == null || (networkOperator = telephonyManager.getNetworkOperator()) == null) ? "" : networkOperator;
    }

    public final C<SessionInfo> g() {
        return this.sessionInfo;
    }

    public final String h() {
        return (String) this.versionName.getValue();
    }

    public final boolean i() {
        ActivityManager activityManager;
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        PowerManager powerManager = (PowerManager) D2.b.getSystemService(this, PowerManager.class);
        if (Intrinsics.e(powerManager != null ? Boolean.valueOf(powerManager.isInteractive()) : null, Boolean.TRUE) && (activityManager = (ActivityManager) D2.b.getSystemService(this, ActivityManager.class)) != null && (runningAppProcesses = activityManager.getRunningAppProcesses()) != null) {
            List<ActivityManager.RunningAppProcessInfo> list = runningAppProcesses;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : list) {
                    if (Intrinsics.e(runningAppProcessInfo.processName, getPackageName()) && runningAppProcessInfo.importance == 100) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public final void j(long j) {
        this.backgroundQuenchTime = j;
    }
}
